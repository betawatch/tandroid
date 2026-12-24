// default package

import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.SparseArray;
import android.webkit.MimeTypeMap;
import j$.util.Map;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_ephemeral_getCallbackAnswer;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addPollAnswer;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_getBotCallbackAnswer;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_messages_sendReaction;
import org.telegram.tlgen.TLMethod_messages_sendScreenshotNotification;
import org.telegram.tlgen.TLMethod_messages_sendVote;
import org.telegram.tlgen.TLMethod_messages_uploadImportedMedia;
import org.telegram.tlgen.TLMethod_messages_uploadMedia;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getPaymentReceipt;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eqa extends li0 implements f38 {
    public static final pv3 M = new pv3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile eqa[] O;
    public final mv6 H;
    public final HashMap I;
    public final HashMap J;
    public final fr K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final mv6 f;
    public final mv6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final mv6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new eqa[4];
    }

    public eqa(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new mv6();
        this.h = new mv6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new mv6();
        this.y = new HashMap();
        this.H = new mv6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new fr(new dw8(this, (byte) 16));
        this.L = new HashMap();
        cn.g3(new fka(this, (byte) 7));
    }

    public static void A0(TLRPC.Message message, SerializedData serializedData) {
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia == null) {
            new TLRPC.TL_messageMediaEmpty().serializeToStream(serializedData);
        } else {
            messageMedia.serializeToStream(serializedData);
        }
        String str = message.message;
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        String str2 = message.attachPath;
        serializedData.writeString(str2 != null ? str2 : "");
        int size = message.entities.size();
        serializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            message.entities.get(i).serializeToStream(serializedData);
        }
    }

    public static eqa B(int i) {
        eqa eqaVar;
        eqa eqaVar2 = O[i];
        if (eqaVar2 != null) {
            return eqaVar2;
        }
        synchronized (eqa.class) {
            eqaVar = O[i];
            if (eqaVar == null) {
                eqa[] eqaVarArr = O;
                eqa eqaVar3 = new eqa(i);
                eqaVarArr[i] = eqaVar3;
                eqaVar = eqaVar3;
            }
        }
        return eqaVar;
    }

    public static String C(k5 k5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF V1 = eg2.V1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                ok4.I(k5Var.a);
                File M2 = ok4.M(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(M2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / V1.x, options.outHeight / V1.y);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = (int) max;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                FileInputStream fileInputStream2 = new FileInputStream(M2);
                bitmapArr[0] = BitmapFactory.decodeStream(fileInputStream2, null, options);
                fileInputStream2.close();
            } catch (Throwable unused) {
            }
        }
        return String.format(Locale.US, z ? "%d_%d@%d_%d_b" : "%d_%d@%d_%d", Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (V1.x / cn.p)), Integer.valueOf((int) (V1.y / cn.p)));
    }

    public static long D() {
        long j = 0;
        while (j == 0) {
            j = Utilities.b.nextLong();
        }
        return j;
    }

    public static TLRPC.PhotoSize F(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoPathSize) && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && photoSize.location != null) {
                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                    return photoSize;
                }
                TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
                tL_photoSize_layer127.type = photoSize.type;
                tL_photoSize_layer127.w = photoSize.w;
                tL_photoSize_layer127.h = photoSize.h;
                tL_photoSize_layer127.size = photoSize.size;
                byte[] bArr = photoSize.bytes;
                tL_photoSize_layer127.bytes = bArr;
                if (bArr == null) {
                    tL_photoSize_layer127.bytes = new byte[0];
                }
                TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                tL_photoSize_layer127.location = tL_fileLocation_layer82;
                TLRPC.FileLocation fileLocation = photoSize.location;
                tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                tL_fileLocation_layer82.local_id = fileLocation.local_id;
                tL_fileLocation_layer82.secret = fileLocation.secret;
                return tL_photoSize_layer127;
            }
        }
        return null;
    }

    public static CharSequence G(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        CharSequence q1 = cn.q1(charSequence);
        if (q1.length() == 0) {
            return q1;
        }
        while (charSequence.length() > 0 && charSequence.charAt(0) == '\n') {
            charSequence = charSequence.subSequence(1, charSequence.length());
        }
        while (charSequence.length() > 0 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            charSequence = charSequence.subSequence(0, charSequence.length() - 1);
        }
        return charSequence;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x01d5, code lost:
    
        if (w0(r9.a, null) != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01eb, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01df, code lost:
    
        if (android.text.TextUtils.isEmpty(r9.d) != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0662, code lost:
    
        if (r8 == (r51 - 1)) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0a95, code lost:
    
        if (r1 == (r60 - 1)) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0a57, code lost:
    
        if (r86.size() == r15) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x07bb, code lost:
    
        if (r3 == null) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0183, code lost:
    
        if (r4 != false) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x046a A[Catch: Exception -> 0x04a2, TryCatch #20 {Exception -> 0x04a2, blocks: (B:205:0x0457, B:191:0x0460, B:193:0x046a, B:195:0x0481, B:198:0x048b, B:200:0x0491, B:201:0x049e, B:203:0x0474), top: B:204:0x0457 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0481 A[Catch: Exception -> 0x04a2, TryCatch #20 {Exception -> 0x04a2, blocks: (B:205:0x0457, B:191:0x0460, B:193:0x046a, B:195:0x0481, B:198:0x048b, B:200:0x0491, B:201:0x049e, B:203:0x0474), top: B:204:0x0457 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0474 A[Catch: Exception -> 0x04a2, TryCatch #20 {Exception -> 0x04a2, blocks: (B:205:0x0457, B:191:0x0460, B:193:0x046a, B:195:0x0481, B:198:0x048b, B:200:0x0491, B:201:0x049e, B:203:0x0474), top: B:204:0x0457 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x07b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0b63  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0e2a  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0e32  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0e45  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0ecc  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0ef4  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0f52  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x1065  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x1072  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x1081  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x108c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x1096  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x10a4  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x10a7  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x10e1  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x10f4  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x10fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x112a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:699:0x1167 A[LOOP:5: B:697:0x115f->B:699:0x1167, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0fa5  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0f43  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0ea9  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0e2f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x0fba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x11de  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x11fb  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x0b65  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0286  */
    /* JADX WARN: Type inference failed for: r0v154 */
    /* JADX WARN: Type inference failed for: r0v155, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v167 */
    /* JADX WARN: Type inference failed for: r3v116 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v95, types: [org.telegram.tgnet.TLRPC$TL_photo] */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v70, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void J(ArrayList arrayList, final long j, boolean z, boolean z2, boolean z3, final k5 k5Var, long j2, final fi7 fi7Var, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final fi7 fi7Var2, final fi7 fi7Var3, final boolean z4, final int i, final int i2, final TL_stories.StoryItem storyItem, final nx1 nx1Var, final pna pnaVar, final long j3, final boolean z5, final long j4, final long j5, final uk7 uk7Var, final lz8 lz8Var, boolean z6, oo4 oo4Var, final boolean z7) {
        String str;
        String str2;
        ?? r5;
        String str3;
        String str4;
        HashMap hashMap;
        byte b;
        boolean z8;
        int i3;
        long j6;
        long j7;
        e27 e27Var;
        int i4;
        ArrayList arrayList2;
        HashMap hashMap2;
        int i5;
        String str5;
        String str6;
        String str7;
        HashMap hashMap3;
        long j8;
        boolean z9;
        String str8;
        int i6;
        n0d n0dVar;
        int i7;
        String str9;
        String str10;
        ArrayList arrayList3;
        long j9;
        boolean z10;
        k5 k5Var2;
        String str11;
        String str12;
        String str13;
        File file;
        String str14;
        Object obj;
        String str15;
        Object obj2;
        n0d n0dVar2;
        long j10;
        String str16;
        boolean z11;
        TLRPC.TL_document tL_document;
        String str17;
        String str18;
        dqa dqaVar;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        String str19;
        int i8;
        String str20;
        String str21;
        final n0d n0dVar3;
        String str22;
        Bitmap bitmap;
        int i9;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize m;
        final HashMap hashMap4;
        int i10;
        long j11;
        ArrayList arrayList4;
        int i11;
        int size;
        int i12;
        Object obj9;
        Object obj10;
        String str23;
        Bitmap decodeFile;
        dqa dqaVar2;
        int i13;
        int i14;
        TLRPC.PhotoSize photoSize2;
        String str24;
        TLRPC.TL_document tL_document2;
        n0d n0dVar4;
        n0d n0dVar5;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        int i15;
        int i16;
        TLRPC.FileLocation fileLocation;
        Bitmap decodeFile2;
        e27 e27Var2;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        boolean z12;
        String str34;
        String str35;
        String str36;
        Object obj11;
        Object obj12;
        Object obj13;
        String str37;
        int i17;
        String str38;
        Object obj14;
        String str39;
        TLRPC.TL_photo tL_photo;
        String str40;
        final TLRPC.TL_photo tL_photo2;
        int i18;
        String str41;
        Object[] g0;
        Object obj15;
        String str42;
        ArrayList arrayList5;
        int i19;
        int i20;
        long j12;
        TLRPC.TL_photo tL_photo3;
        ArrayList arrayList6;
        Uri uri;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        Uri uri2;
        Uri uri3;
        boolean z13;
        int i21;
        File file2;
        TLRPC.TL_document tL_document3;
        String str43;
        File file3;
        TLRPC.TL_document tL_document4;
        File file4;
        int i22;
        Bitmap H;
        String str44;
        String str45;
        int i23;
        String str46;
        boolean z14;
        boolean z15;
        String str47;
        String str48;
        dqa dqaVar3;
        boolean z16;
        TLRPC.TL_photo tL_photo4;
        String str49;
        int i24;
        Object[] g02;
        String str50;
        ?? r3;
        Object[] g03;
        Object obj16;
        Uri uri4;
        Uri uri5;
        Bitmap decodeFile3;
        ArrayList arrayList7 = arrayList;
        k5 k5Var3 = k5Var;
        long currentTimeMillis = System.currentTimeMillis();
        int size2 = arrayList7.size();
        int i25 = 0;
        while (true) {
            str = ".jpeg";
            str2 = "-2147483648_";
            r5 = 1;
            if (i25 >= size2) {
                break;
            }
            dqa dqaVar4 = (dqa) arrayList7.get(i25);
            if (dqaVar4.c != null && dqaVar4.p && dqaVar4.q) {
                File file5 = new File(dqaVar4.c);
                File file6 = new File(ok4.B(4), "-2147483648_" + yxa.p() + ".jpeg");
                long j13 = dqaVar4.z;
                try {
                    if (TextUtils.isEmpty(dqaVar4.b)) {
                        m(0L, j13, file5, file6);
                        dqaVar4.c = file6.getAbsolutePath();
                        Pair N0 = cn.N0(file6);
                        if (((Integer) N0.first).intValue() != 0 && (decodeFile3 = BitmapFactory.decodeFile(file6.getAbsolutePath())) != null) {
                            int intValue = ((Integer) N0.second).intValue();
                            Matrix matrix = new Matrix();
                            matrix.postScale(intValue == 1 ? -1.0f : 1.0f, intValue == 2 ? -1.0f : 1.0f, decodeFile3.getWidth() / 2.0f, decodeFile3.getHeight() / 2.0f);
                            matrix.postRotate(((Integer) N0.first).intValue());
                            Bitmap createBitmap = Bitmap.createBitmap(decodeFile3, 0, 0, decodeFile3.getWidth(), decodeFile3.getHeight(), matrix, true);
                            File file7 = new File(ok4.B(4), "-2147483648_" + yxa.p() + ".jpeg");
                            createBitmap.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file7));
                            dqaVar4.c = file7.getAbsolutePath();
                            file6.delete();
                        }
                    } else {
                        dqaVar4.c = dqaVar4.b;
                    }
                    dqaVar4.k = null;
                    dqaVar4.o = false;
                    dqaVar4.p = false;
                } catch (Exception e) {
                    tk4.f(e);
                }
            }
            i25++;
        }
        boolean B = km3.B(j);
        String str51 = ".gif";
        String str52 = "_";
        if (z || !z2) {
            str3 = ".gif";
            str4 = "_";
            hashMap = null;
        } else {
            HashMap hashMap5 = new HashMap();
            int i26 = 0;
            while (i26 < size2) {
                dqa dqaVar5 = (dqa) arrayList7.get(i26);
                if (dqaVar5.l == null && !dqaVar5.o && dqaVar5.k == null) {
                    a27 a27Var = dqaVar5.y;
                    if (a27Var != null && dqaVar5.x) {
                        a27Var.l();
                        String str53 = dqaVar5.y.h;
                        if (str53 != null) {
                            dqaVar5.c = str53;
                        }
                    }
                    String str54 = dqaVar5.c;
                    if (str54 != null || (uri5 = dqaVar5.a) == null) {
                        str46 = str54;
                    } else {
                        str54 = cn.V0(uri5);
                        str46 = dqaVar5.a.toString();
                    }
                    if (str54 == null || dqaVar5.h > 0) {
                        z14 = B;
                        z15 = false;
                    } else {
                        if (str54.endsWith(str51)) {
                            z15 = false;
                            z14 = B;
                        } else {
                            z15 = str54.endsWith(".webp");
                            z14 = B;
                        }
                        if (arrayList7.size() > r5 || ((z15 && !w0(null, str54)) || !TextUtils.isEmpty(dqaVar5.d))) {
                            dqaVar5.s = r5;
                            str47 = null;
                            if (str54 != null) {
                                File file8 = new File(str54);
                                StringBuilder s = rl4.s(str46);
                                s.append(file8.length());
                                s.append(str52);
                                s.append(file8.lastModified());
                                str48 = s.toString();
                            } else {
                                str48 = str47;
                            }
                            if (z14 && dqaVar5.h == 0 && !z3) {
                                boolean z17 = dqaVar5.x;
                                int i27 = z17 ? !z14 ? 6 : 7 : !z14 ? 0 : 3;
                                if (dqaVar5.q) {
                                    i24 = z17 ? 6 : 0;
                                } else {
                                    if (dqaVar5.p) {
                                        if (z17) {
                                            i24 = 8;
                                        } else {
                                            i27 = 2;
                                        }
                                    }
                                    g02 = et7.a0(k5Var3.a).g0(i27, str48);
                                    if (g02 != null) {
                                        Object obj17 = g02[0];
                                        if (obj17 instanceof TLRPC.TL_photo) {
                                            TLRPC.TL_photo tL_photo5 = (TLRPC.TL_photo) obj17;
                                            str50 = (String) g02[1];
                                            r3 = tL_photo5;
                                            if (r3 == 0 && dqaVar5.a != null && (g03 = et7.a0(k5Var3.a).g0(i27, cn.V0(dqaVar5.a))) != null) {
                                                obj16 = g03[0];
                                                if (obj16 instanceof TLRPC.TL_photo) {
                                                    r3 = (TLRPC.TL_photo) obj16;
                                                    str50 = (String) g03[1];
                                                }
                                            }
                                            tL_photo4 = r3;
                                            str49 = str50;
                                            str44 = str51;
                                            z16 = z14;
                                            str45 = str52;
                                            i23 = i26;
                                            dqaVar3 = dqaVar5;
                                            v(k5Var3, z16, tL_photo4, dqaVar5.c, dqaVar5.a, 0L, dqaVar5.x);
                                        }
                                    }
                                    String str55 = str47;
                                    str50 = str55;
                                    r3 = str55;
                                    if (r3 == 0) {
                                        obj16 = g03[0];
                                        if (obj16 instanceof TLRPC.TL_photo) {
                                        }
                                    }
                                    tL_photo4 = r3;
                                    str49 = str50;
                                    str44 = str51;
                                    z16 = z14;
                                    str45 = str52;
                                    i23 = i26;
                                    dqaVar3 = dqaVar5;
                                    v(k5Var3, z16, tL_photo4, dqaVar5.c, dqaVar5.a, 0L, dqaVar5.x);
                                }
                                i27 = i24;
                                g02 = et7.a0(k5Var3.a).g0(i27, str48);
                                if (g02 != null) {
                                }
                                String str552 = str47;
                                str50 = str552;
                                r3 = str552;
                                if (r3 == 0) {
                                }
                                tL_photo4 = r3;
                                str49 = str50;
                                str44 = str51;
                                z16 = z14;
                                str45 = str52;
                                i23 = i26;
                                dqaVar3 = dqaVar5;
                                v(k5Var3, z16, tL_photo4, dqaVar5.c, dqaVar5.a, 0L, dqaVar5.x);
                            } else {
                                str44 = str51;
                                str45 = str52;
                                dqaVar3 = dqaVar5;
                                z16 = z14;
                                i23 = i26;
                                tL_photo4 = null;
                                str49 = null;
                            }
                            boolean z18 = z16;
                            bqa bqaVar = new bqa();
                            hashMap5.put(dqaVar3, bqaVar);
                            if (tL_photo4 != null) {
                                bqaVar.b = str49;
                                bqaVar.a = tL_photo4;
                                k5Var3 = k5Var;
                                B = z18;
                            } else {
                                bqaVar.c = new CountDownLatch(1);
                                ThreadPoolExecutor threadPoolExecutor = N;
                                sp7 sp7Var = new sp7((Object) bqaVar, (Object) k5Var, (Object) dqaVar3, z18, (byte) 14);
                                k5Var3 = k5Var;
                                B = z18;
                                threadPoolExecutor.execute(sp7Var);
                            }
                            i26 = i23 + 1;
                            str51 = str44;
                            str52 = str45;
                            r5 = 1;
                        }
                        str44 = str51;
                        str45 = str52;
                        B = z14;
                    }
                    if (!wz5.Z(dqaVar5.a, dqaVar5.c)) {
                        if (str54 == null && (uri4 = dqaVar5.a) != null && (MediaController.F(uri4) || (z15 = MediaController.L(dqaVar5.a)))) {
                            boolean z19 = true;
                            if (arrayList7.size() > 1) {
                                str47 = null;
                            } else if (z15) {
                                str47 = null;
                            } else {
                                str47 = null;
                            }
                            dqaVar5.s = z19;
                            if (str54 != null) {
                            }
                            if (z14) {
                            }
                            str44 = str51;
                            str45 = str52;
                            dqaVar3 = dqaVar5;
                            z16 = z14;
                            i23 = i26;
                            tL_photo4 = null;
                            str49 = null;
                            boolean z182 = z16;
                            bqa bqaVar2 = new bqa();
                            hashMap5.put(dqaVar3, bqaVar2);
                            if (tL_photo4 != null) {
                            }
                            i26 = i23 + 1;
                            str51 = str44;
                            str52 = str45;
                            r5 = 1;
                        }
                        str47 = null;
                        if (str54 != null) {
                        }
                        if (z14) {
                        }
                        str44 = str51;
                        str45 = str52;
                        dqaVar3 = dqaVar5;
                        z16 = z14;
                        i23 = i26;
                        tL_photo4 = null;
                        str49 = null;
                        boolean z1822 = z16;
                        bqa bqaVar22 = new bqa();
                        hashMap5.put(dqaVar3, bqaVar22);
                        if (tL_photo4 != null) {
                        }
                        i26 = i23 + 1;
                        str51 = str44;
                        str52 = str45;
                        r5 = 1;
                    }
                    str44 = str51;
                    str45 = str52;
                    B = z14;
                } else {
                    str44 = str51;
                    str45 = str52;
                }
                i23 = i26;
                i26 = i23 + 1;
                str51 = str44;
                str52 = str45;
                r5 = 1;
            }
            str3 = str51;
            str4 = str52;
            hashMap = hashMap5;
        }
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        String str56 = ".webp";
        int i28 = 0;
        int i29 = 0;
        ArrayList arrayList8 = null;
        ArrayList arrayList9 = null;
        ArrayList arrayList10 = null;
        ArrayList arrayList11 = null;
        ArrayList arrayList12 = null;
        String str57 = null;
        while (true) {
            b = 20;
            if (i29 >= size2) {
                break;
            }
            final dqa dqaVar6 = (dqa) arrayList7.get(i29);
            boolean z20 = i28 == 0;
            if (j2 != j14) {
                j6 = j2;
                j7 = j6;
            } else if (z2 && size2 > 1 && i28 % 10 == 0) {
                j7 = Utilities.b.nextLong();
                j6 = j7;
            } else {
                i3 = i28;
                j6 = j16;
                j7 = j15;
                e27Var = dqaVar6.l;
                i4 = i29;
                arrayList2 = arrayList8;
                ArrayList arrayList13 = arrayList9;
                hashMap2 = hashMap;
                i5 = size2;
                ArrayList arrayList14 = arrayList10;
                if (e27Var == null && dqaVar6.k == null) {
                    ArrayList arrayList15 = arrayList11;
                    String str58 = str;
                    if (e27Var.H) {
                        HashMap hashMap6 = new HashMap();
                        TLRPC.Document document = dqaVar6.l.J;
                        if (document instanceof TLRPC.TL_document) {
                            tL_document3 = (TLRPC.TL_document) document;
                            ok4.I(k5Var3.a);
                            file2 = ok4.N(tL_document3, true);
                        } else {
                            file2 = new File(ok4.B(4), Utilities.a(dqaVar6.l.C) + "." + wz5.x(dqaVar6.l.C, "jpg"));
                            tL_document3 = null;
                        }
                        if (tL_document3 == null) {
                            TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                            str43 = str2;
                            tL_document5.id = 0L;
                            tL_document5.file_reference = new byte[0];
                            tL_document5.date = ConnectionsManager.getInstance(k5Var3.a).getCurrentTime();
                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                            tL_documentAttributeFilename.file_name = "animation.gif";
                            tL_document5.attributes.add(tL_documentAttributeFilename);
                            tL_document5.size = dqaVar6.l.G;
                            tL_document5.dc_id = 0;
                            if (z || !file2.toString().endsWith("mp4")) {
                                tL_document5.mime_type = "image/gif";
                            } else {
                                tL_document5.mime_type = "video/mp4";
                                tL_document5.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                            }
                            if (file2.exists()) {
                                file3 = file2;
                            } else {
                                file3 = null;
                                file2 = null;
                            }
                            if (file2 == null) {
                                file4 = new File(ok4.B(4), Utilities.a(dqaVar6.l.D) + "." + wz5.x(dqaVar6.l.D, "jpg"));
                                if (!file4.exists()) {
                                    file4 = null;
                                }
                            } else {
                                file4 = file2;
                            }
                            if (file4 != null) {
                                if (!B) {
                                    try {
                                        if (dqaVar6.h == 0) {
                                            i22 = j38.q5;
                                            if (file4.getAbsolutePath().endsWith("mp4")) {
                                                String absolutePath = file4.getAbsolutePath();
                                                float f = i22;
                                                H = wz5.H(absolutePath, null, f, f, true);
                                            } else {
                                                H = q(1, file4.getAbsolutePath());
                                            }
                                            if (H != null) {
                                                float f2 = i22;
                                                TLRPC.PhotoSize V = wz5.V(H, f2, f2, i22 > 90 ? 80 : 55, B);
                                                if (V != null) {
                                                    tL_document5.thumbs.add(V);
                                                    tL_document5.flags |= 1;
                                                }
                                                H.recycle();
                                            }
                                        }
                                    } catch (Exception e2) {
                                        tk4.f(e2);
                                    }
                                }
                                i22 = 90;
                                if (file4.getAbsolutePath().endsWith("mp4")) {
                                }
                                if (H != null) {
                                }
                            }
                            if (tL_document5.thumbs.isEmpty()) {
                                TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                e27 e27Var3 = dqaVar6.l;
                                tL_photoSize.w = e27Var3.E;
                                tL_photoSize.h = e27Var3.F;
                                tL_photoSize.size = 0;
                                tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                                tL_photoSize.type = "x";
                                tL_document5.thumbs.add(tL_photoSize);
                                tL_document5.flags |= 1;
                            }
                            tL_document4 = tL_document5;
                        } else {
                            str43 = str2;
                            file3 = file2;
                            tL_document4 = tL_document3;
                        }
                        String str59 = dqaVar6.l.C;
                        if (file3 != null) {
                            str59 = file3.toString();
                        }
                        String str60 = str59;
                        String str61 = dqaVar6.l.C;
                        if (str61 != null) {
                            hashMap6.put("originalPath", str61);
                        }
                        str9 = str43;
                        str7 = str56;
                        i6 = i4;
                        hashMap3 = hashMap2;
                        str5 = str58;
                        j8 = 0;
                        z9 = B;
                        k5Var3 = k5Var;
                        cn.g3(new uoa(fi7Var, tL_inputPollAnswer, k5Var, tL_document4, str60, hashMap6, dqaVar6, j, fi7Var2, fi7Var3, z4, i, i2, storyItem, nx1Var, pnaVar, z20, j3, z5, j4, j5, uk7Var, lz8Var));
                        i28 = i3;
                        arrayList8 = arrayList2;
                        arrayList9 = arrayList13;
                        arrayList10 = arrayList14;
                        arrayList11 = arrayList15;
                        i7 = i5;
                        str10 = str4;
                    } else {
                        str9 = str2;
                        str7 = str56;
                        hashMap3 = hashMap2;
                        str5 = str58;
                        j8 = 0;
                        z9 = B;
                        TLRPC.Photo photo = e27Var.K;
                        TLRPC.TL_photo tL_photo6 = photo instanceof TLRPC.TL_photo ? (TLRPC.TL_photo) photo : null;
                        if (tL_photo6 == null) {
                            File file9 = new File(ok4.B(4), Utilities.a(dqaVar6.l.C) + "." + wz5.x(dqaVar6.l.C, "jpg"));
                            if (!file9.exists() || file9.length() == 0) {
                                uri3 = null;
                            } else {
                                eqa B2 = B(k5Var3.a);
                                String file10 = file9.toString();
                                uri3 = null;
                                tL_photo6 = B2.z(file10, null, false);
                                if (tL_photo6 != null) {
                                    z13 = false;
                                    if (tL_photo6 == null) {
                                        File file11 = new File(ok4.B(4), Utilities.a(dqaVar6.l.D) + "." + wz5.x(dqaVar6.l.D, "jpg"));
                                        if (file11.exists()) {
                                            tL_photo6 = B(k5Var3.a).z(file11.toString(), uri3, false);
                                        }
                                        if (tL_photo6 == null) {
                                            tL_photo6 = new TLRPC.TL_photo();
                                            tL_photo6.date = ConnectionsManager.getInstance(k5Var3.a).getCurrentTime();
                                            tL_photo6.file_reference = new byte[0];
                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                            e27 e27Var4 = dqaVar6.l;
                                            tL_photoSize2.w = e27Var4.E;
                                            tL_photoSize2.h = e27Var4.F;
                                            tL_photoSize2.size = 0;
                                            tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                                            tL_photoSize2.type = "x";
                                            tL_photo6.sizes.add(tL_photoSize2);
                                        }
                                    }
                                }
                            }
                            z13 = true;
                            if (tL_photo6 == null) {
                            }
                        } else {
                            uri3 = null;
                            z13 = true;
                        }
                        final HashMap hashMap7 = new HashMap();
                        String str62 = dqaVar6.l.C;
                        if (str62 != null) {
                            hashMap7.put("originalPath", str62);
                        }
                        if (z2) {
                            int i30 = i3 + 1;
                            hashMap7.put("groupId", String.valueOf(j7));
                            if (z6) {
                                i21 = i4;
                            } else {
                                if (lz8Var == null && i30 == 10) {
                                    i21 = i4;
                                } else {
                                    i21 = i4;
                                }
                                hashMap7.put("final", "1");
                                i3 = i30;
                                j6 = 0;
                            }
                            i3 = i30;
                        } else {
                            i21 = i4;
                        }
                        final TLRPC.TL_photo tL_photo7 = tL_photo6;
                        int i31 = i21;
                        final boolean z21 = z13;
                        k5Var3 = k5Var;
                        cn.g3(new Runnable() { // from class: voa
                            @Override // java.lang.Runnable
                            public final void run() {
                                fi7 fi7Var4 = fi7.this;
                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                k5 k5Var4 = k5Var;
                                TLRPC.TL_photo tL_photo8 = tL_photo7;
                                boolean z22 = z21;
                                dqa dqaVar7 = dqaVar6;
                                HashMap hashMap8 = hashMap7;
                                if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                    eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, tL_photo8, null, null, z22 ? dqaVar7.l.C : null, null, hashMap8, false, dqaVar7.u, null);
                                    return;
                                }
                                cqa c = cqa.c(null, dqaVar7.d, null, tL_photo8, null, null, null, null, null, null, j, z22 ? dqaVar7.l.C : null, fi7Var2, fi7Var3, null, true, null, dqaVar7.i, null, hashMap8, z4, i, i2, dqaVar7.h, null, null, false, dqaVar7.u);
                                c.H = storyItem;
                                c.J = nx1Var;
                                c.K = pnaVar;
                                c.Q = j3;
                                c.L = z5;
                                c.S = j4;
                                c.T = j5;
                                c.V = uk7Var;
                                c.k = dqaVar7.B;
                                c.j = lz8Var;
                                eqa.B(k5Var4.a).q0(c);
                            }
                        });
                        i28 = i3;
                        arrayList8 = arrayList2;
                        str10 = str4;
                        arrayList9 = arrayList13;
                        arrayList10 = arrayList14;
                        arrayList11 = arrayList15;
                        i7 = i5;
                        i6 = i31;
                    }
                } else {
                    ArrayList arrayList16 = arrayList11;
                    str5 = str;
                    str6 = str2;
                    str7 = str56;
                    hashMap3 = hashMap2;
                    j8 = 0;
                    z9 = B;
                    if ((dqaVar6.o && dqaVar6.k == null) || (dqaVar6.p && dqaVar6.q)) {
                        String str63 = dqaVar6.c;
                        if (str63 != null || (uri2 = dqaVar6.a) == null) {
                            str25 = str63;
                            str26 = str25;
                        } else {
                            str26 = (Build.VERSION.SDK_INT < 30 || !"content".equals(uri2.getScheme())) ? cn.V0(dqaVar6.a) : null;
                            str25 = dqaVar6.a.toString();
                        }
                        if (oo4Var == null || dqaVar6.a == null || !oo4Var.o().hasMimeType("image/png")) {
                            str27 = "";
                            str28 = str25;
                            str29 = str7;
                            str30 = str6;
                        } else {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                InputStream openInputStream = a.b.getContentResolver().openInputStream(dqaVar6.a);
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                                    StringBuilder sb = new StringBuilder();
                                    str30 = str6;
                                    try {
                                        sb.append(str30);
                                        sb.append(yxa.p());
                                        str29 = str7;
                                        try {
                                            sb.append(str29);
                                            str27 = "";
                                            try {
                                                str28 = str25;
                                                try {
                                                    File file12 = new File(ok4.B(4), sb.toString());
                                                    fileOutputStream = new FileOutputStream(file12);
                                                    try {
                                                        decodeStream.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
                                                        yxa.z();
                                                        dqaVar6.a = Uri.fromFile(file12);
                                                        if (openInputStream != null) {
                                                            try {
                                                                openInputStream.close();
                                                            } catch (Exception unused) {
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        inputStream = openInputStream;
                                                        try {
                                                            tk4.f(th);
                                                            if (inputStream != null) {
                                                                try {
                                                                    inputStream.close();
                                                                } catch (Exception unused2) {
                                                                }
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    inputStream = openInputStream;
                                                    fileOutputStream = null;
                                                    tk4.f(th);
                                                    if (inputStream != null) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str28 = str25;
                                                inputStream = openInputStream;
                                                fileOutputStream = null;
                                                tk4.f(th);
                                                if (inputStream != null) {
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            str27 = "";
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        str27 = "";
                                        str28 = str25;
                                        str29 = str7;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    str27 = "";
                                    str28 = str25;
                                    str29 = str7;
                                    str30 = str6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str27 = "";
                                str28 = str25;
                                str29 = str7;
                                str30 = str6;
                                fileOutputStream = null;
                                inputStream = null;
                            }
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (!z) {
                            if (!wz5.Z(dqaVar6.a, dqaVar6.c)) {
                                if (dqaVar6.s || str26 == null) {
                                    str31 = str3;
                                } else {
                                    str31 = str3;
                                    if ((str26.endsWith(str31) || str26.endsWith(str29)) && dqaVar6.h <= 0) {
                                        str57 = str26.endsWith(str31) ? "gif" : "webp";
                                        str7 = str29;
                                        str32 = str26;
                                        str33 = str28;
                                        z12 = true;
                                        if (z12) {
                                            if (arrayList2 == null) {
                                                arrayList8 = new ArrayList();
                                                arrayList9 = new ArrayList();
                                                arrayList11 = new ArrayList();
                                                arrayList12 = new ArrayList();
                                                arrayList6 = new ArrayList();
                                            } else {
                                                arrayList8 = arrayList2;
                                                arrayList9 = arrayList13;
                                                arrayList6 = arrayList14;
                                                arrayList11 = arrayList16;
                                            }
                                            ArrayList arrayList17 = arrayList12;
                                            arrayList8.add(str32);
                                            arrayList9.add(str33);
                                            arrayList6.add(dqaVar6.a);
                                            arrayList11.add(dqaVar6.d);
                                            arrayList17.add(dqaVar6.i);
                                            arrayList10 = arrayList6;
                                            arrayList12 = arrayList17;
                                            str3 = str31;
                                            str9 = str30;
                                            i28 = i3;
                                            str10 = str4;
                                            i7 = i5;
                                            i6 = i4;
                                        } else {
                                            if (str32 != null) {
                                                File file13 = new File(str32);
                                                StringBuilder s2 = rl4.s(str33);
                                                s2.append(file13.length());
                                                str34 = str4;
                                                s2.append(str34);
                                                s2.append(file13.lastModified());
                                                str35 = s2.toString();
                                            } else {
                                                str34 = str4;
                                                str35 = null;
                                            }
                                            if (hashMap3 != null) {
                                                bqa bqaVar3 = (bqa) hashMap3.get(dqaVar6);
                                                TLRPC.TL_photo tL_photo8 = bqaVar3.a;
                                                String str64 = bqaVar3.b;
                                                if (tL_photo8 == null) {
                                                    try {
                                                        bqaVar3.c.await();
                                                    } catch (Exception e3) {
                                                        tk4.f(e3);
                                                    }
                                                    tL_photo3 = bqaVar3.a;
                                                    str40 = bqaVar3.b;
                                                } else {
                                                    str40 = str64;
                                                    tL_photo3 = tL_photo8;
                                                }
                                                str36 = str32;
                                                hashMap3 = hashMap3;
                                                obj11 = "1";
                                                obj12 = "final";
                                                obj13 = "groupId";
                                                str3 = str31;
                                                str37 = str34;
                                                str9 = str30;
                                                i17 = 1;
                                                tL_photo2 = tL_photo3;
                                                str38 = str35;
                                                obj14 = "originalPath";
                                            } else {
                                                if (z9 || dqaVar6.h != 0 || z3) {
                                                    str36 = str32;
                                                    hashMap3 = hashMap3;
                                                    obj11 = "1";
                                                    obj12 = "final";
                                                    obj13 = "groupId";
                                                    str3 = str31;
                                                    str37 = str34;
                                                    str9 = str30;
                                                    i17 = 1;
                                                    str38 = str35;
                                                    obj14 = "originalPath";
                                                    str39 = null;
                                                    tL_photo = null;
                                                } else {
                                                    int i32 = dqaVar6.x ? !z9 ? 6 : 7 : !z9 ? 0 : 3;
                                                    Object[] g04 = et7.a0(k5Var3.a).g0(i32, str35);
                                                    String str65 = str35;
                                                    if (g04 != null) {
                                                        Object obj18 = g04[0];
                                                        hashMap3 = hashMap3;
                                                        if (obj18 instanceof TLRPC.TL_photo) {
                                                            tL_photo = (TLRPC.TL_photo) obj18;
                                                            i18 = 1;
                                                            str41 = (String) g04[1];
                                                            if (tL_photo == null && dqaVar6.a != null && (g0 = et7.a0(k5Var3.a).g0(i32, cn.V0(dqaVar6.a))) != null) {
                                                                obj15 = g0[0];
                                                                if (obj15 instanceof TLRPC.TL_photo) {
                                                                    tL_photo = (TLRPC.TL_photo) obj15;
                                                                    str39 = (String) g0[i18];
                                                                    String str66 = dqaVar6.c;
                                                                    Uri uri6 = dqaVar6.a;
                                                                    str3 = str31;
                                                                    str37 = str34;
                                                                    str9 = str30;
                                                                    str38 = str65;
                                                                    obj14 = "originalPath";
                                                                    i17 = i18;
                                                                    str36 = str32;
                                                                    obj11 = "1";
                                                                    obj13 = "groupId";
                                                                    k5Var3 = k5Var;
                                                                    obj12 = "final";
                                                                    v(k5Var3, z9, tL_photo, str66, uri6, 0L, false);
                                                                }
                                                            }
                                                            str39 = str41;
                                                            String str662 = dqaVar6.c;
                                                            Uri uri62 = dqaVar6.a;
                                                            str3 = str31;
                                                            str37 = str34;
                                                            str9 = str30;
                                                            str38 = str65;
                                                            obj14 = "originalPath";
                                                            i17 = i18;
                                                            str36 = str32;
                                                            obj11 = "1";
                                                            obj13 = "groupId";
                                                            k5Var3 = k5Var;
                                                            obj12 = "final";
                                                            v(k5Var3, z9, tL_photo, str662, uri62, 0L, false);
                                                        }
                                                    } else {
                                                        hashMap3 = hashMap3;
                                                    }
                                                    i18 = 1;
                                                    str41 = null;
                                                    tL_photo = null;
                                                    if (tL_photo == null) {
                                                        obj15 = g0[0];
                                                        if (obj15 instanceof TLRPC.TL_photo) {
                                                        }
                                                    }
                                                    str39 = str41;
                                                    String str6622 = dqaVar6.c;
                                                    Uri uri622 = dqaVar6.a;
                                                    str3 = str31;
                                                    str37 = str34;
                                                    str9 = str30;
                                                    str38 = str65;
                                                    obj14 = "originalPath";
                                                    i17 = i18;
                                                    str36 = str32;
                                                    obj11 = "1";
                                                    obj13 = "groupId";
                                                    k5Var3 = k5Var;
                                                    obj12 = "final";
                                                    v(k5Var3, z9, tL_photo, str6622, uri622, 0L, false);
                                                }
                                                if (tL_photo == null) {
                                                    TLRPC.TL_photo z22 = B(k5Var3.a).z(dqaVar6.c, dqaVar6.a, false);
                                                    if (z9 && dqaVar6.r) {
                                                        new File(dqaVar6.c).delete();
                                                    }
                                                    str40 = str39;
                                                    tL_photo2 = z22;
                                                } else {
                                                    str40 = str39;
                                                    tL_photo2 = tL_photo;
                                                }
                                            }
                                            if (tL_photo2 != null) {
                                                final HashMap hashMap8 = new HashMap();
                                                final Bitmap[] bitmapArr = new Bitmap[i17];
                                                final String[] strArr = new String[i17];
                                                ArrayList arrayList18 = dqaVar6.j;
                                                ?? r0 = (arrayList18 == null || arrayList18.isEmpty()) ? 0 : i17;
                                                tL_photo2.has_stickers = r0;
                                                if (r0 != 0) {
                                                    SerializedData serializedData = new SerializedData((dqaVar6.j.size() * 20) + 4);
                                                    serializedData.writeInt32(dqaVar6.j.size());
                                                    for (int i33 = 0; i33 < dqaVar6.j.size(); i33++) {
                                                        ((TLRPC.InputDocument) dqaVar6.j.get(i33)).serializeToStream(serializedData);
                                                    }
                                                    hashMap8.put("masks", Utilities.f(serializedData.toByteArray()));
                                                    serializedData.cleanup();
                                                }
                                                if (str38 != null) {
                                                    hashMap8.put(obj14, str38);
                                                }
                                                if (str40 != null) {
                                                    hashMap8.put("parentObject", str40);
                                                }
                                                if (z2) {
                                                    try {
                                                    } catch (Exception e4) {
                                                        tk4.f(e4);
                                                    }
                                                }
                                                TLRPC.PhotoSize w = ok4.w(cn.b1(dqaVar6.x), tL_photo2.sizes);
                                                if (w != null) {
                                                    strArr[0] = C(k5Var3, w, bitmapArr, false, false);
                                                }
                                                if (z2) {
                                                    i28 = i3 + 1;
                                                    hashMap8.put(obj13, String.valueOf(j7));
                                                    if (z6) {
                                                        i19 = i5;
                                                        i20 = i4;
                                                    } else {
                                                        if (lz8Var == null && i28 == 10) {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        } else {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        }
                                                        hashMap8.put(obj12, obj11);
                                                        j12 = 0;
                                                        final boolean z23 = dqaVar6.x;
                                                        i6 = i20;
                                                        final String str67 = str40;
                                                        str42 = str37;
                                                        k5Var3 = k5Var;
                                                        cn.g3(new Runnable() { // from class: xoa
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                Bitmap[] bitmapArr2 = bitmapArr;
                                                                if (bitmapArr2[0] != null) {
                                                                    String[] strArr2 = strArr;
                                                                    if (strArr2[0] != null) {
                                                                        wz5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                                    }
                                                                }
                                                                fi7 fi7Var4 = fi7Var;
                                                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                k5 k5Var4 = k5Var;
                                                                TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                                HashMap hashMap9 = hashMap8;
                                                                dqa dqaVar7 = dqaVar6;
                                                                String str68 = str67;
                                                                if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                    eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, tL_photo9, null, null, null, null, hashMap9, false, dqaVar7.u, str68);
                                                                    return;
                                                                }
                                                                cqa c = cqa.c(null, dqaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, fi7Var2, fi7Var3, null, true, null, dqaVar7.i, null, hashMap9, z4, i, i2, dqaVar7.h, str68, null, z7, dqaVar7.u);
                                                                c.H = storyItem;
                                                                c.J = nx1Var;
                                                                c.K = pnaVar;
                                                                c.Q = j3;
                                                                c.L = z5;
                                                                c.R = dqaVar7.w;
                                                                c.k = dqaVar7.B;
                                                                c.S = j4;
                                                                c.T = j5;
                                                                c.V = uk7Var;
                                                                c.U = z23;
                                                                c.j = lz8Var;
                                                                eqa.B(k5Var4.a).q0(c);
                                                            }
                                                        });
                                                        arrayList8 = arrayList2;
                                                        j6 = j12;
                                                        arrayList9 = arrayList13;
                                                        arrayList10 = arrayList14;
                                                        arrayList11 = arrayList16;
                                                        i7 = i19;
                                                    }
                                                } else {
                                                    i19 = i5;
                                                    i20 = i4;
                                                    i28 = i3;
                                                }
                                                j12 = j6;
                                                final boolean z232 = dqaVar6.x;
                                                i6 = i20;
                                                final String str672 = str40;
                                                str42 = str37;
                                                k5Var3 = k5Var;
                                                cn.g3(new Runnable() { // from class: xoa
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Bitmap[] bitmapArr2 = bitmapArr;
                                                        if (bitmapArr2[0] != null) {
                                                            String[] strArr2 = strArr;
                                                            if (strArr2[0] != null) {
                                                                wz5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                            }
                                                        }
                                                        fi7 fi7Var4 = fi7Var;
                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                        k5 k5Var4 = k5Var;
                                                        TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                        HashMap hashMap9 = hashMap8;
                                                        dqa dqaVar7 = dqaVar6;
                                                        String str68 = str672;
                                                        if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                                            eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, tL_photo9, null, null, null, null, hashMap9, false, dqaVar7.u, str68);
                                                            return;
                                                        }
                                                        cqa c = cqa.c(null, dqaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, fi7Var2, fi7Var3, null, true, null, dqaVar7.i, null, hashMap9, z4, i, i2, dqaVar7.h, str68, null, z7, dqaVar7.u);
                                                        c.H = storyItem;
                                                        c.J = nx1Var;
                                                        c.K = pnaVar;
                                                        c.Q = j3;
                                                        c.L = z5;
                                                        c.R = dqaVar7.w;
                                                        c.k = dqaVar7.B;
                                                        c.S = j4;
                                                        c.T = j5;
                                                        c.V = uk7Var;
                                                        c.U = z232;
                                                        c.j = lz8Var;
                                                        eqa.B(k5Var4.a).q0(c);
                                                    }
                                                });
                                                arrayList8 = arrayList2;
                                                j6 = j12;
                                                arrayList9 = arrayList13;
                                                arrayList10 = arrayList14;
                                                arrayList11 = arrayList16;
                                                i7 = i19;
                                            } else {
                                                str42 = str37;
                                                String str68 = str9;
                                                i6 = i4;
                                                if (arrayList2 == null) {
                                                    arrayList8 = new ArrayList();
                                                    arrayList9 = new ArrayList();
                                                    arrayList11 = new ArrayList();
                                                    arrayList12 = new ArrayList();
                                                    arrayList5 = new ArrayList();
                                                } else {
                                                    arrayList8 = arrayList2;
                                                    arrayList9 = arrayList13;
                                                    arrayList5 = arrayList14;
                                                    arrayList11 = arrayList16;
                                                }
                                                ArrayList arrayList19 = arrayList12;
                                                arrayList8.add(str36);
                                                arrayList9.add(str38);
                                                arrayList5.add(dqaVar6.a);
                                                arrayList11.add(dqaVar6.d);
                                                arrayList19.add(dqaVar6.i);
                                                arrayList10 = arrayList5;
                                                arrayList12 = arrayList19;
                                                i28 = i3;
                                                i7 = i5;
                                                str9 = str68;
                                            }
                                            str10 = str42;
                                        }
                                    }
                                }
                                if (dqaVar6.s || str26 != null || (uri = dqaVar6.a) == null) {
                                    str7 = str29;
                                } else {
                                    boolean F = MediaController.F(uri);
                                    Uri uri7 = dqaVar6.a;
                                    str7 = str29;
                                    if (F) {
                                        String uri8 = uri7.toString();
                                        str57 = "gif";
                                        str32 = MediaController.o(-1L, dqaVar6.a, "gif");
                                        z12 = true;
                                        str33 = uri8;
                                        if (z12) {
                                        }
                                    } else if (MediaController.L(uri7)) {
                                        str33 = dqaVar6.a.toString();
                                        str57 = "webp";
                                        str32 = MediaController.o(-1L, dqaVar6.a, "webp");
                                        z12 = true;
                                        if (z12) {
                                        }
                                    }
                                }
                                str32 = str26;
                                str33 = str28;
                                z12 = false;
                                if (z12) {
                                }
                            }
                        }
                        str7 = str29;
                        str31 = str3;
                        str57 = str26 != null ? ok4.F(new File(str26)) : str27;
                        str32 = str26;
                        str33 = str28;
                        z12 = true;
                        if (z12) {
                        }
                    } else {
                        str8 = str4;
                        i6 = i4;
                        if (z) {
                            n0d n0dVar6 = dqaVar6.k;
                            if (n0dVar6 == null) {
                                n0dVar6 = n(dqaVar6.z, dqaVar6.c);
                            }
                            n0dVar = n0dVar6;
                        } else {
                            n0dVar = null;
                        }
                        if ((!z || (n0dVar == null && !dqaVar6.c.endsWith("mp4"))) && !dqaVar6.p) {
                            i7 = i5;
                            str9 = str6;
                            str10 = str8;
                            if (arrayList2 != null) {
                                ArrayList arrayList20 = new ArrayList();
                                arrayList9 = new ArrayList();
                                arrayList11 = new ArrayList();
                                arrayList12 = new ArrayList();
                                arrayList3 = new ArrayList();
                                arrayList8 = arrayList20;
                            } else {
                                arrayList8 = arrayList2;
                                arrayList9 = arrayList13;
                                arrayList3 = arrayList14;
                                arrayList11 = arrayList16;
                            }
                            ArrayList arrayList21 = arrayList12;
                            arrayList8.add(dqaVar6.c);
                            arrayList9.add(dqaVar6.c);
                            arrayList3.add(dqaVar6.a);
                            arrayList11.add(dqaVar6.d);
                            arrayList21.add(dqaVar6.i);
                            arrayList12 = arrayList21;
                            arrayList10 = arrayList3;
                        } else {
                            String str69 = dqaVar6.c;
                            if (str69 == null && (e27Var2 = dqaVar6.l) != null) {
                                if (e27Var2.K instanceof TLRPC.TL_photo) {
                                    ok4.I(k5Var3.a);
                                    str69 = ok4.N(dqaVar6.l.K, true).getAbsolutePath();
                                    dqaVar6.c = str69;
                                } else {
                                    str69 = new File(ok4.B(4), Utilities.a(dqaVar6.l.C) + "." + wz5.x(dqaVar6.l.C, "jpg")).getAbsolutePath();
                                    dqaVar6.c = str69;
                                }
                            }
                            String str70 = str69;
                            File file14 = new File(str70);
                            StringBuilder s3 = rl4.s(str70);
                            s3.append(file14.length());
                            s3.append(str8);
                            s3.append(file14.lastModified());
                            String sb2 = s3.toString();
                            if (n0dVar != null) {
                                boolean z24 = n0dVar.u;
                                StringBuilder sb3 = new StringBuilder(sb2);
                                sb3.append(n0dVar.r);
                                sb3.append(str8);
                                sb3.append(n0dVar.a);
                                sb3.append(str8);
                                sb3.append(n0dVar.b);
                                sb3.append(n0dVar.u ? "_m" : "");
                                sb2 = sb3.toString();
                                if (n0dVar.k != n0dVar.h) {
                                    StringBuilder l = y50.l(sb2, str8);
                                    l.append(n0dVar.k);
                                    sb2 = l.toString();
                                }
                                long j17 = n0dVar.a;
                                if (j17 < 0) {
                                    j17 = 0;
                                }
                                j9 = j17;
                                z10 = z24;
                            } else {
                                j9 = 0;
                                z10 = false;
                            }
                            String str71 = sb2;
                            if (z9 || dqaVar6.h != 0 || z3 || !(n0dVar == null || (n0dVar.B == null && n0dVar.C == null && n0dVar.H == null && n0dVar.I == null))) {
                                k5Var2 = k5Var;
                            } else {
                                k5Var2 = k5Var;
                                Object[] g05 = et7.a0(k5Var2.a).g0(!z9 ? 2 : 5, str71);
                                if (g05 != null) {
                                    Object obj19 = g05[0];
                                    if (obj19 instanceof TLRPC.TL_document) {
                                        String str72 = (String) g05[1];
                                        String str73 = dqaVar6.c;
                                        str11 = str71;
                                        str14 = ".";
                                        str13 = "video/mp4";
                                        obj = "1";
                                        file = file14;
                                        str15 = str8;
                                        str12 = str70;
                                        tL_document = (TLRPC.TL_document) obj19;
                                        obj2 = "originalPath";
                                        n0dVar2 = n0dVar;
                                        j10 = j9;
                                        str16 = "mp4";
                                        z11 = z9;
                                        v(k5Var2, z11, tL_document, str73, null, j10, false);
                                        str17 = str72;
                                        if (tL_document != null) {
                                            if (dqaVar6.c == null || !dqaVar6.p) {
                                                z9 = z11;
                                                str18 = str17;
                                                obj9 = "parentObject";
                                                obj10 = "masks";
                                                str20 = str5;
                                                str21 = str6;
                                            } else {
                                                File file15 = new File(dqaVar6.c);
                                                File B3 = ok4.B(4);
                                                z9 = z11;
                                                str21 = str6;
                                                StringBuilder sb4 = new StringBuilder(str21);
                                                sb4.append(yxa.p());
                                                str18 = str17;
                                                str20 = str5;
                                                sb4.append(str20);
                                                File file16 = new File(B3, sb4.toString());
                                                File file17 = new File(ok4.B(4), str21 + yxa.p() + ".mp4");
                                                long j18 = dqaVar6.z;
                                                try {
                                                    m(j18, file15.length(), file15, file17);
                                                    str23 = file17.getAbsolutePath();
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    obj9 = "parentObject";
                                                }
                                                try {
                                                    dqaVar6.c = str23;
                                                    if (TextUtils.isEmpty(dqaVar6.b)) {
                                                        m(0L, j18, file15, file16);
                                                        dqaVar6.f = file16.getAbsolutePath();
                                                        Pair N02 = cn.N0(file16);
                                                        if (((Integer) N02.first).intValue() != 0 && (decodeFile2 = BitmapFactory.decodeFile(file16.getAbsolutePath())) != null) {
                                                            int intValue2 = ((Integer) N02.second).intValue();
                                                            Matrix matrix2 = new Matrix();
                                                            str12 = str23;
                                                            obj9 = "parentObject";
                                                            try {
                                                                obj10 = "masks";
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                obj10 = "masks";
                                                                str23 = str12;
                                                                tk4.f(e);
                                                                String str74 = dqaVar6.e;
                                                                if (str74 == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                str24 = null;
                                                                tL_document2 = new TLRPC.TL_document();
                                                                tL_document2.file_reference = new byte[i14];
                                                                if (photoSize2 != null) {
                                                                }
                                                                n0dVar4 = dqaVar2.k;
                                                                if (n0dVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                k5Var2.e().u(false);
                                                                n0dVar5 = dqaVar2.k;
                                                                if (n0dVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(tL_documentAttributeVideo);
                                                                if (n0dVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(dqaVar2.c, tL_documentAttributeVideo, null);
                                                                str12 = str23;
                                                                dqaVar = dqaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = wz5.m(dqaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (n0dVar3 != null) {
                                                                }
                                                                if (n0dVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (dqaVar.p) {
                                                                }
                                                                final String str75 = str18;
                                                                if (str18 != null) {
                                                                }
                                                                if (z10) {
                                                                }
                                                                i10 = i3;
                                                                j11 = j6;
                                                                if (!z9) {
                                                                }
                                                                final TLRPC.PhotoSize photoSize3 = m;
                                                                str9 = str21;
                                                                str5 = str20;
                                                                i6 = i8;
                                                                final Bitmap bitmap2 = bitmap;
                                                                final dqa dqaVar7 = dqaVar;
                                                                final TLRPC.TL_document tL_document6 = tL_document;
                                                                final String str76 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str77 = str12;
                                                                k5Var3 = k5Var;
                                                                cn.g3(new Runnable() { // from class: woa
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap2;
                                                                        if (bitmap3 != null && (str78 = str76) != null) {
                                                                            wz5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        fi7 fi7Var4 = fi7Var;
                                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                        k5 k5Var4 = k5Var;
                                                                        n0d n0dVar7 = n0dVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document6;
                                                                        String str79 = str77;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        dqa dqaVar8 = dqaVar7;
                                                                        String str80 = str75;
                                                                        if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                            eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, null, n0dVar7, tL_document7, str79, null, hashMap9, false, dqaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        cqa e7 = cqa.e(tL_document7, n0dVar7, str79, j, fi7Var2, fi7Var3, dqaVar8.d, dqaVar8.i, hashMap9, z4, i, i2, dqaVar8.h, str80, dqaVar8.u);
                                                                        e7.H = storyItem;
                                                                        e7.J = nx1Var;
                                                                        e7.K = pnaVar;
                                                                        e7.Q = j3;
                                                                        e7.L = z5;
                                                                        e7.R = dqaVar8.w;
                                                                        e7.k = dqaVar8.B;
                                                                        e7.o = photoSize3;
                                                                        e7.S = j4;
                                                                        e7.T = j5;
                                                                        e7.V = uk7Var;
                                                                        e7.W = dqaVar8.p;
                                                                        e7.X = dqaVar8.A / 1000;
                                                                        e7.j = lz8Var;
                                                                        eqa.B(k5Var4.a).q0(e7);
                                                                    }
                                                                });
                                                                arrayList8 = arrayList2;
                                                                j6 = j11;
                                                                i3 = i10;
                                                                arrayList9 = arrayList13;
                                                                arrayList10 = arrayList14;
                                                                arrayList11 = arrayList16;
                                                                i28 = i3;
                                                                i29 = i6 + 1;
                                                                size2 = i7;
                                                                j15 = j7;
                                                                j14 = j8;
                                                                B = z9;
                                                                str4 = str10;
                                                                hashMap = hashMap3;
                                                                str56 = str7;
                                                                str = str5;
                                                                str2 = str9;
                                                                arrayList7 = arrayList;
                                                                j16 = j6;
                                                            }
                                                            try {
                                                                matrix2.postScale(intValue2 == 1 ? -1.0f : 1.0f, intValue2 == 2 ? -1.0f : 1.0f, decodeFile2.getWidth() / 2.0f, decodeFile2.getHeight() / 2.0f);
                                                                matrix2.postRotate(((Integer) N02.first).intValue());
                                                                Bitmap createBitmap2 = Bitmap.createBitmap(decodeFile2, 0, 0, decodeFile2.getWidth(), decodeFile2.getHeight(), matrix2, true);
                                                                File file18 = new File(ok4.B(4), str21 + yxa.p() + str20);
                                                                createBitmap2.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file18));
                                                                dqaVar6.f = file18.getAbsolutePath();
                                                                file16.delete();
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                str23 = str12;
                                                                tk4.f(e);
                                                                String str742 = dqaVar6.e;
                                                                if (str742 == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                str24 = null;
                                                                tL_document2 = new TLRPC.TL_document();
                                                                tL_document2.file_reference = new byte[i14];
                                                                if (photoSize2 != null) {
                                                                }
                                                                n0dVar4 = dqaVar2.k;
                                                                if (n0dVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                k5Var2.e().u(false);
                                                                n0dVar5 = dqaVar2.k;
                                                                if (n0dVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(tL_documentAttributeVideo);
                                                                if (n0dVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(dqaVar2.c, tL_documentAttributeVideo, null);
                                                                str12 = str23;
                                                                dqaVar = dqaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = wz5.m(dqaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (n0dVar3 != null) {
                                                                }
                                                                if (n0dVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (dqaVar.p) {
                                                                }
                                                                final String str752 = str18;
                                                                if (str18 != null) {
                                                                }
                                                                if (z10) {
                                                                }
                                                                i10 = i3;
                                                                j11 = j6;
                                                                if (!z9) {
                                                                }
                                                                final TLRPC.PhotoSize photoSize32 = m;
                                                                str9 = str21;
                                                                str5 = str20;
                                                                i6 = i8;
                                                                final Bitmap bitmap22 = bitmap;
                                                                final dqa dqaVar72 = dqaVar;
                                                                final TLRPC.TL_document tL_document62 = tL_document;
                                                                final String str762 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str772 = str12;
                                                                k5Var3 = k5Var;
                                                                cn.g3(new Runnable() { // from class: woa
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap22;
                                                                        if (bitmap3 != null && (str78 = str762) != null) {
                                                                            wz5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        fi7 fi7Var4 = fi7Var;
                                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                        k5 k5Var4 = k5Var;
                                                                        n0d n0dVar7 = n0dVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document62;
                                                                        String str79 = str772;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        dqa dqaVar8 = dqaVar72;
                                                                        String str80 = str752;
                                                                        if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                            eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, null, n0dVar7, tL_document7, str79, null, hashMap9, false, dqaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        cqa e72 = cqa.e(tL_document7, n0dVar7, str79, j, fi7Var2, fi7Var3, dqaVar8.d, dqaVar8.i, hashMap9, z4, i, i2, dqaVar8.h, str80, dqaVar8.u);
                                                                        e72.H = storyItem;
                                                                        e72.J = nx1Var;
                                                                        e72.K = pnaVar;
                                                                        e72.Q = j3;
                                                                        e72.L = z5;
                                                                        e72.R = dqaVar8.w;
                                                                        e72.k = dqaVar8.B;
                                                                        e72.o = photoSize32;
                                                                        e72.S = j4;
                                                                        e72.T = j5;
                                                                        e72.V = uk7Var;
                                                                        e72.W = dqaVar8.p;
                                                                        e72.X = dqaVar8.A / 1000;
                                                                        e72.j = lz8Var;
                                                                        eqa.B(k5Var4.a).q0(e72);
                                                                    }
                                                                });
                                                                arrayList8 = arrayList2;
                                                                j6 = j11;
                                                                i3 = i10;
                                                                arrayList9 = arrayList13;
                                                                arrayList10 = arrayList14;
                                                                arrayList11 = arrayList16;
                                                                i28 = i3;
                                                                i29 = i6 + 1;
                                                                size2 = i7;
                                                                j15 = j7;
                                                                j14 = j8;
                                                                B = z9;
                                                                str4 = str10;
                                                                hashMap = hashMap3;
                                                                str56 = str7;
                                                                str = str5;
                                                                str2 = str9;
                                                                arrayList7 = arrayList;
                                                                j16 = j6;
                                                            }
                                                        }
                                                    } else {
                                                        dqaVar6.f = dqaVar6.b;
                                                    }
                                                    str12 = str23;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                    tk4.f(e);
                                                    String str7422 = dqaVar6.e;
                                                    if (str7422 == null) {
                                                    }
                                                    if (decodeFile == null) {
                                                        decodeFile = q(1, dqaVar6.c);
                                                    }
                                                    if (decodeFile == null) {
                                                    }
                                                    str24 = null;
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                    }
                                                    n0dVar4 = dqaVar2.k;
                                                    if (n0dVar4 == null) {
                                                    }
                                                    tL_document2.mime_type = str13;
                                                    k5Var2.e().u(false);
                                                    n0dVar5 = dqaVar2.k;
                                                    if (n0dVar5 != null) {
                                                    }
                                                    if (z9) {
                                                    }
                                                    tL_document2.attributes.add(tL_documentAttributeVideo);
                                                    if (n0dVar3 != null) {
                                                    }
                                                    if (file.exists()) {
                                                    }
                                                    w(dqaVar2.c, tL_documentAttributeVideo, null);
                                                    str12 = str23;
                                                    dqaVar = dqaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                    m = wz5.m(dqaVar.f);
                                                    if (m == null) {
                                                    }
                                                    if (n0dVar3 != null) {
                                                    }
                                                    if (n0dVar3 != null) {
                                                    }
                                                    hashMap4 = new HashMap();
                                                    hashMap4.put(obj8, str11);
                                                    if (dqaVar.p) {
                                                    }
                                                    final String str7522 = str18;
                                                    if (str18 != null) {
                                                    }
                                                    if (z10) {
                                                    }
                                                    i10 = i3;
                                                    j11 = j6;
                                                    if (!z9) {
                                                    }
                                                    final TLRPC.PhotoSize photoSize322 = m;
                                                    str9 = str21;
                                                    str5 = str20;
                                                    i6 = i8;
                                                    final Bitmap bitmap222 = bitmap;
                                                    final dqa dqaVar722 = dqaVar;
                                                    final TLRPC.TL_document tL_document622 = tL_document;
                                                    final String str7622 = str22;
                                                    i7 = i5;
                                                    str10 = str15;
                                                    final String str7722 = str12;
                                                    k5Var3 = k5Var;
                                                    cn.g3(new Runnable() { // from class: woa
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            String str78;
                                                            Bitmap bitmap3 = bitmap222;
                                                            if (bitmap3 != null && (str78 = str7622) != null) {
                                                                wz5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                            }
                                                            fi7 fi7Var4 = fi7Var;
                                                            TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                            k5 k5Var4 = k5Var;
                                                            n0d n0dVar7 = n0dVar3;
                                                            TLRPC.TL_document tL_document7 = tL_document622;
                                                            String str79 = str7722;
                                                            HashMap hashMap9 = hashMap4;
                                                            dqa dqaVar8 = dqaVar722;
                                                            String str80 = str7522;
                                                            if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, null, n0dVar7, tL_document7, str79, null, hashMap9, false, dqaVar8.u, str80);
                                                                return;
                                                            }
                                                            cqa e72 = cqa.e(tL_document7, n0dVar7, str79, j, fi7Var2, fi7Var3, dqaVar8.d, dqaVar8.i, hashMap9, z4, i, i2, dqaVar8.h, str80, dqaVar8.u);
                                                            e72.H = storyItem;
                                                            e72.J = nx1Var;
                                                            e72.K = pnaVar;
                                                            e72.Q = j3;
                                                            e72.L = z5;
                                                            e72.R = dqaVar8.w;
                                                            e72.k = dqaVar8.B;
                                                            e72.o = photoSize322;
                                                            e72.S = j4;
                                                            e72.T = j5;
                                                            e72.V = uk7Var;
                                                            e72.W = dqaVar8.p;
                                                            e72.X = dqaVar8.A / 1000;
                                                            e72.j = lz8Var;
                                                            eqa.B(k5Var4.a).q0(e72);
                                                        }
                                                    });
                                                    arrayList8 = arrayList2;
                                                    j6 = j11;
                                                    i3 = i10;
                                                    arrayList9 = arrayList13;
                                                    arrayList10 = arrayList14;
                                                    arrayList11 = arrayList16;
                                                    i28 = i3;
                                                    i29 = i6 + 1;
                                                    size2 = i7;
                                                    j15 = j7;
                                                    j14 = j8;
                                                    B = z9;
                                                    str4 = str10;
                                                    hashMap = hashMap3;
                                                    str56 = str7;
                                                    str = str5;
                                                    str2 = str9;
                                                    arrayList7 = arrayList;
                                                    j16 = j6;
                                                }
                                            }
                                            str23 = str12;
                                            String str74222 = dqaVar6.e;
                                            decodeFile = str74222 == null ? BitmapFactory.decodeFile(str74222) : null;
                                            if (decodeFile == null && (decodeFile = r(dqaVar6.c, j10, null, false)) == null) {
                                                decodeFile = q(1, dqaVar6.c);
                                            }
                                            if (decodeFile == null) {
                                                int max = (z9 || dqaVar6.h != 0) ? 90 : Math.max(decodeFile.getWidth(), decodeFile.getHeight());
                                                Bitmap.CompressFormat compressFormat = (n0dVar2 == null || !n0dVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP;
                                                float f3 = max;
                                                int i34 = max > 90 ? 80 : 55;
                                                str19 = str16;
                                                i13 = 90;
                                                n0dVar3 = n0dVar2;
                                                obj6 = obj;
                                                obj7 = "final";
                                                obj8 = obj2;
                                                obj5 = "groupId";
                                                obj3 = obj9;
                                                obj4 = obj10;
                                                i8 = i6;
                                                Bitmap.CompressFormat compressFormat2 = compressFormat;
                                                dqaVar2 = dqaVar6;
                                                bitmap = decodeFile;
                                                photoSize2 = wz5.X(null, bitmap, compressFormat2, f3, f3, i34, z9, 0, 0, false);
                                                if (photoSize2 == null || photoSize2.location == null) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = 0;
                                                    str24 = C(k5Var2, photoSize2, null, true, false);
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                        tL_document2.thumbs.add(photoSize2);
                                                        tL_document2.flags |= 1;
                                                    }
                                                    n0dVar4 = dqaVar2.k;
                                                    if (n0dVar4 == null && n0dVar4.O) {
                                                        tL_document2.mime_type = "video/webm";
                                                    } else {
                                                        tL_document2.mime_type = str13;
                                                    }
                                                    k5Var2.e().u(false);
                                                    n0dVar5 = dqaVar2.k;
                                                    if (n0dVar5 != null && n0dVar5.O) {
                                                        tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                        TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                                                        tL_documentAttributeSticker.alt = "👍";
                                                        tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                                                        tL_document2.attributes.add(tL_documentAttributeSticker);
                                                        if (photoSize2 != null && (fileLocation = photoSize2.location) != null) {
                                                            Locale locale = Locale.US;
                                                            str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                        }
                                                    }
                                                    if (z9) {
                                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo_layer159();
                                                    } else {
                                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                                        tL_documentAttributeVideo.supports_streaming = true;
                                                    }
                                                    tL_document2.attributes.add(tL_documentAttributeVideo);
                                                    if (n0dVar3 != null || (!n0dVar3.b() && dqaVar2.o)) {
                                                        if (file.exists()) {
                                                            tL_document2.size = (int) file.length();
                                                        }
                                                        w(dqaVar2.c, tL_documentAttributeVideo, null);
                                                    } else {
                                                        if (dqaVar2.o && n0dVar3.u) {
                                                            w(dqaVar2.c, tL_documentAttributeVideo, n0dVar3);
                                                            n0dVar3.h = tL_documentAttributeVideo.w;
                                                            n0dVar3.i = tL_documentAttributeVideo.h;
                                                        } else {
                                                            tL_documentAttributeVideo.duration = (int) (n0dVar3.r / 1000);
                                                        }
                                                        int i35 = n0dVar3.g;
                                                        s17 s17Var = n0dVar3.I;
                                                        if (s17Var != null) {
                                                            i15 = s17Var.i;
                                                            i16 = s17Var.j;
                                                        } else {
                                                            i15 = n0dVar3.k;
                                                            i16 = n0dVar3.l;
                                                        }
                                                        if (i35 == i13 || i35 == 270) {
                                                            tL_documentAttributeVideo.w = i16;
                                                            tL_documentAttributeVideo.h = i15;
                                                        } else {
                                                            tL_documentAttributeVideo.w = i15;
                                                            tL_documentAttributeVideo.h = i16;
                                                        }
                                                        tL_document2.size = n0dVar3.q;
                                                    }
                                                    str12 = str23;
                                                    dqaVar = dqaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                }
                                            } else {
                                                n0dVar3 = n0dVar2;
                                                dqaVar2 = dqaVar6;
                                                obj5 = "groupId";
                                                obj6 = obj;
                                                obj7 = "final";
                                                obj8 = obj2;
                                                str19 = str16;
                                                obj3 = obj9;
                                                obj4 = obj10;
                                                i8 = i6;
                                                i13 = 90;
                                                i14 = 0;
                                                bitmap = decodeFile;
                                                photoSize2 = null;
                                            }
                                            str24 = null;
                                            tL_document2 = new TLRPC.TL_document();
                                            tL_document2.file_reference = new byte[i14];
                                            if (photoSize2 != null) {
                                            }
                                            n0dVar4 = dqaVar2.k;
                                            if (n0dVar4 == null) {
                                            }
                                            tL_document2.mime_type = str13;
                                            k5Var2.e().u(false);
                                            n0dVar5 = dqaVar2.k;
                                            if (n0dVar5 != null) {
                                                tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker2 = new TLRPC.TL_documentAttributeSticker();
                                                tL_documentAttributeSticker2.alt = "👍";
                                                tL_documentAttributeSticker2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                                                tL_document2.attributes.add(tL_documentAttributeSticker2);
                                                if (photoSize2 != null) {
                                                    Locale locale2 = Locale.US;
                                                    str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                }
                                            }
                                            if (z9) {
                                            }
                                            tL_document2.attributes.add(tL_documentAttributeVideo);
                                            if (n0dVar3 != null) {
                                            }
                                            if (file.exists()) {
                                            }
                                            w(dqaVar2.c, tL_documentAttributeVideo, null);
                                            str12 = str23;
                                            dqaVar = dqaVar2;
                                            tL_document = tL_document2;
                                            str22 = str24;
                                        } else {
                                            z9 = z11;
                                            str18 = str17;
                                            dqaVar = dqaVar6;
                                            obj3 = "parentObject";
                                            obj4 = "masks";
                                            obj5 = "groupId";
                                            obj6 = obj;
                                            obj7 = "final";
                                            obj8 = obj2;
                                            str19 = str16;
                                            i8 = i6;
                                            str20 = str5;
                                            str21 = str6;
                                            if (tL_document.thumbs.isEmpty()) {
                                                n0dVar3 = n0dVar2;
                                                str22 = null;
                                                bitmap = null;
                                            } else {
                                                String str78 = dqaVar.e;
                                                Bitmap decodeFile4 = str78 != null ? BitmapFactory.decodeFile(str78) : null;
                                                if (decodeFile4 == null && (decodeFile4 = r(dqaVar.c, j10, null, false)) == null) {
                                                    decodeFile4 = q(1, dqaVar.c);
                                                }
                                                bitmap = decodeFile4;
                                                if (bitmap != null) {
                                                    int max2 = (z9 || dqaVar.h != 0) ? 90 : Math.max(bitmap.getWidth(), bitmap.getHeight());
                                                    float f4 = max2;
                                                    n0dVar3 = n0dVar2;
                                                    photoSize = wz5.X(null, bitmap, (n0dVar2 == null || !n0dVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP, f4, f4, max2 > 90 ? 80 : 55, z9, 0, 0, false);
                                                    if (photoSize == null || photoSize.location == null) {
                                                        i9 = 1;
                                                        str22 = null;
                                                    } else {
                                                        i9 = 1;
                                                        str22 = C(k5Var2, photoSize, null, true, false);
                                                    }
                                                } else {
                                                    n0dVar3 = n0dVar2;
                                                    i9 = 1;
                                                    photoSize = null;
                                                    str22 = null;
                                                }
                                                if (photoSize != null) {
                                                    tL_document.thumbs.add(photoSize);
                                                    tL_document.flags |= i9;
                                                }
                                            }
                                        }
                                        m = wz5.m(dqaVar.f);
                                        if (m == null && dqaVar.g != null) {
                                            m = new tz5(dqaVar.g);
                                        }
                                        if (n0dVar3 != null && n0dVar3.u) {
                                            size = tL_document.attributes.size();
                                            i12 = 0;
                                            while (true) {
                                                ArrayList<TLRPC.DocumentAttribute> arrayList22 = tL_document.attributes;
                                                if (i12 < size) {
                                                    arrayList22.add(new TLRPC.TL_documentAttributeAnimated());
                                                    break;
                                                } else if (arrayList22.get(i12) instanceof TLRPC.TL_documentAttributeAnimated) {
                                                    break;
                                                } else {
                                                    i12++;
                                                }
                                            }
                                        }
                                        if (n0dVar3 != null && (n0dVar3.b() || !dqaVar.o)) {
                                            File file19 = new File(ok4.B(4), str21 + yxa.p() + str14 + (!n0dVar3.O ? "webm" : str19));
                                            yxa.z();
                                            str12 = file19.getAbsolutePath();
                                        }
                                        hashMap4 = new HashMap();
                                        hashMap4.put(obj8, str11);
                                        if (dqaVar.p && !TextUtils.isEmpty(dqaVar.f)) {
                                            hashMap4.put("imagePath", dqaVar.f);
                                        }
                                        final String str75222 = str18;
                                        if (str18 != null) {
                                            hashMap4.put(obj3, str75222);
                                        }
                                        if (z10 && z2) {
                                            int i36 = i3 + 1;
                                            hashMap4.put(obj5, String.valueOf(j7));
                                            if (z6 || !((lz8Var == null && i36 == 10) || i8 == i5 - 1)) {
                                                i10 = i36;
                                            } else {
                                                hashMap4.put(obj7, obj6);
                                                i10 = i36;
                                                j11 = 0;
                                                if (!z9 && ((n0dVar3 == null || !n0dVar3.O) && (arrayList4 = dqaVar.j) != null && !arrayList4.isEmpty())) {
                                                    tL_document.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                                                    SerializedData serializedData2 = new SerializedData((dqaVar.j.size() * 20) + 4);
                                                    serializedData2.writeInt32(dqaVar.j.size());
                                                    for (i11 = 0; i11 < dqaVar.j.size(); i11++) {
                                                        ((TLRPC.InputDocument) dqaVar.j.get(i11)).serializeToStream(serializedData2);
                                                    }
                                                    hashMap4.put(obj4, Utilities.f(serializedData2.toByteArray()));
                                                    serializedData2.cleanup();
                                                }
                                                final TLRPC.PhotoSize photoSize3222 = m;
                                                str9 = str21;
                                                str5 = str20;
                                                i6 = i8;
                                                final Bitmap bitmap2222 = bitmap;
                                                final dqa dqaVar7222 = dqaVar;
                                                final TLRPC.TL_document tL_document6222 = tL_document;
                                                final String str76222 = str22;
                                                i7 = i5;
                                                str10 = str15;
                                                final String str77222 = str12;
                                                k5Var3 = k5Var;
                                                cn.g3(new Runnable() { // from class: woa
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        String str782;
                                                        Bitmap bitmap3 = bitmap2222;
                                                        if (bitmap3 != null && (str782 = str76222) != null) {
                                                            wz5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                        }
                                                        fi7 fi7Var4 = fi7Var;
                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                        k5 k5Var4 = k5Var;
                                                        n0d n0dVar7 = n0dVar3;
                                                        TLRPC.TL_document tL_document7 = tL_document6222;
                                                        String str79 = str77222;
                                                        HashMap hashMap9 = hashMap4;
                                                        dqa dqaVar8 = dqaVar7222;
                                                        String str80 = str75222;
                                                        if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                                            eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, null, n0dVar7, tL_document7, str79, null, hashMap9, false, dqaVar8.u, str80);
                                                            return;
                                                        }
                                                        cqa e72 = cqa.e(tL_document7, n0dVar7, str79, j, fi7Var2, fi7Var3, dqaVar8.d, dqaVar8.i, hashMap9, z4, i, i2, dqaVar8.h, str80, dqaVar8.u);
                                                        e72.H = storyItem;
                                                        e72.J = nx1Var;
                                                        e72.K = pnaVar;
                                                        e72.Q = j3;
                                                        e72.L = z5;
                                                        e72.R = dqaVar8.w;
                                                        e72.k = dqaVar8.B;
                                                        e72.o = photoSize3222;
                                                        e72.S = j4;
                                                        e72.T = j5;
                                                        e72.V = uk7Var;
                                                        e72.W = dqaVar8.p;
                                                        e72.X = dqaVar8.A / 1000;
                                                        e72.j = lz8Var;
                                                        eqa.B(k5Var4.a).q0(e72);
                                                    }
                                                });
                                                arrayList8 = arrayList2;
                                                j6 = j11;
                                                i3 = i10;
                                                arrayList9 = arrayList13;
                                                arrayList10 = arrayList14;
                                                arrayList11 = arrayList16;
                                            }
                                        } else {
                                            i10 = i3;
                                        }
                                        j11 = j6;
                                        if (!z9) {
                                            tL_document.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                                            SerializedData serializedData22 = new SerializedData((dqaVar.j.size() * 20) + 4);
                                            serializedData22.writeInt32(dqaVar.j.size());
                                            while (i11 < dqaVar.j.size()) {
                                            }
                                            hashMap4.put(obj4, Utilities.f(serializedData22.toByteArray()));
                                            serializedData22.cleanup();
                                        }
                                        final TLRPC.PhotoSize photoSize32222 = m;
                                        str9 = str21;
                                        str5 = str20;
                                        i6 = i8;
                                        final Bitmap bitmap22222 = bitmap;
                                        final dqa dqaVar72222 = dqaVar;
                                        final TLRPC.TL_document tL_document62222 = tL_document;
                                        final String str762222 = str22;
                                        i7 = i5;
                                        str10 = str15;
                                        final String str772222 = str12;
                                        k5Var3 = k5Var;
                                        cn.g3(new Runnable() { // from class: woa
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str782;
                                                Bitmap bitmap3 = bitmap22222;
                                                if (bitmap3 != null && (str782 = str762222) != null) {
                                                    wz5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                }
                                                fi7 fi7Var4 = fi7Var;
                                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                k5 k5Var4 = k5Var;
                                                n0d n0dVar7 = n0dVar3;
                                                TLRPC.TL_document tL_document7 = tL_document62222;
                                                String str79 = str772222;
                                                HashMap hashMap9 = hashMap4;
                                                dqa dqaVar8 = dqaVar72222;
                                                String str80 = str75222;
                                                if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                                    eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, null, n0dVar7, tL_document7, str79, null, hashMap9, false, dqaVar8.u, str80);
                                                    return;
                                                }
                                                cqa e72 = cqa.e(tL_document7, n0dVar7, str79, j, fi7Var2, fi7Var3, dqaVar8.d, dqaVar8.i, hashMap9, z4, i, i2, dqaVar8.h, str80, dqaVar8.u);
                                                e72.H = storyItem;
                                                e72.J = nx1Var;
                                                e72.K = pnaVar;
                                                e72.Q = j3;
                                                e72.L = z5;
                                                e72.R = dqaVar8.w;
                                                e72.k = dqaVar8.B;
                                                e72.o = photoSize32222;
                                                e72.S = j4;
                                                e72.T = j5;
                                                e72.V = uk7Var;
                                                e72.W = dqaVar8.p;
                                                e72.X = dqaVar8.A / 1000;
                                                e72.j = lz8Var;
                                                eqa.B(k5Var4.a).q0(e72);
                                            }
                                        });
                                        arrayList8 = arrayList2;
                                        j6 = j11;
                                        i3 = i10;
                                        arrayList9 = arrayList13;
                                        arrayList10 = arrayList14;
                                        arrayList11 = arrayList16;
                                    }
                                }
                            }
                            str11 = str71;
                            str12 = str70;
                            str13 = "video/mp4";
                            file = file14;
                            str14 = ".";
                            obj = "1";
                            str15 = str8;
                            obj2 = "originalPath";
                            n0dVar2 = n0dVar;
                            j10 = j9;
                            str16 = "mp4";
                            z11 = z9;
                            tL_document = null;
                            str17 = null;
                            if (tL_document != null) {
                            }
                            m = wz5.m(dqaVar.f);
                            if (m == null) {
                                m = new tz5(dqaVar.g);
                            }
                            if (n0dVar3 != null) {
                                size = tL_document.attributes.size();
                                i12 = 0;
                                while (true) {
                                    ArrayList<TLRPC.DocumentAttribute> arrayList222 = tL_document.attributes;
                                    if (i12 < size) {
                                    }
                                    i12++;
                                }
                            }
                            if (n0dVar3 != null) {
                                if (!n0dVar3.O) {
                                }
                                File file192 = new File(ok4.B(4), str21 + yxa.p() + str14 + (!n0dVar3.O ? "webm" : str19));
                                yxa.z();
                                str12 = file192.getAbsolutePath();
                            }
                            hashMap4 = new HashMap();
                            hashMap4.put(obj8, str11);
                            if (dqaVar.p) {
                                hashMap4.put("imagePath", dqaVar.f);
                            }
                            final String str752222 = str18;
                            if (str18 != null) {
                            }
                            if (z10) {
                            }
                            i10 = i3;
                            j11 = j6;
                            if (!z9) {
                            }
                            final TLRPC.PhotoSize photoSize322222 = m;
                            str9 = str21;
                            str5 = str20;
                            i6 = i8;
                            final Bitmap bitmap222222 = bitmap;
                            final dqa dqaVar722222 = dqaVar;
                            final TLRPC.TL_document tL_document622222 = tL_document;
                            final String str7622222 = str22;
                            i7 = i5;
                            str10 = str15;
                            final String str7722222 = str12;
                            k5Var3 = k5Var;
                            cn.g3(new Runnable() { // from class: woa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str782;
                                    Bitmap bitmap3 = bitmap222222;
                                    if (bitmap3 != null && (str782 = str7622222) != null) {
                                        wz5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                    }
                                    fi7 fi7Var4 = fi7Var;
                                    TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                    k5 k5Var4 = k5Var;
                                    n0d n0dVar7 = n0dVar3;
                                    TLRPC.TL_document tL_document7 = tL_document622222;
                                    String str79 = str7722222;
                                    HashMap hashMap9 = hashMap4;
                                    dqa dqaVar8 = dqaVar722222;
                                    String str80 = str752222;
                                    if (fi7Var4 != null || tL_inputPollAnswer2 != null) {
                                        eqa.B(k5Var4.a).s(fi7Var4, tL_inputPollAnswer2, null, n0dVar7, tL_document7, str79, null, hashMap9, false, dqaVar8.u, str80);
                                        return;
                                    }
                                    cqa e72 = cqa.e(tL_document7, n0dVar7, str79, j, fi7Var2, fi7Var3, dqaVar8.d, dqaVar8.i, hashMap9, z4, i, i2, dqaVar8.h, str80, dqaVar8.u);
                                    e72.H = storyItem;
                                    e72.J = nx1Var;
                                    e72.K = pnaVar;
                                    e72.Q = j3;
                                    e72.L = z5;
                                    e72.R = dqaVar8.w;
                                    e72.k = dqaVar8.B;
                                    e72.o = photoSize322222;
                                    e72.S = j4;
                                    e72.T = j5;
                                    e72.V = uk7Var;
                                    e72.W = dqaVar8.p;
                                    e72.X = dqaVar8.A / 1000;
                                    e72.j = lz8Var;
                                    eqa.B(k5Var4.a).q0(e72);
                                }
                            });
                            arrayList8 = arrayList2;
                            j6 = j11;
                            i3 = i10;
                            arrayList9 = arrayList13;
                            arrayList10 = arrayList14;
                            arrayList11 = arrayList16;
                        }
                        i28 = i3;
                    }
                }
                i29 = i6 + 1;
                size2 = i7;
                j15 = j7;
                j14 = j8;
                B = z9;
                str4 = str10;
                hashMap = hashMap3;
                str56 = str7;
                str = str5;
                str2 = str9;
                arrayList7 = arrayList;
                j16 = j6;
            }
            i3 = 0;
            e27Var = dqaVar6.l;
            i4 = i29;
            arrayList2 = arrayList8;
            ArrayList arrayList132 = arrayList9;
            hashMap2 = hashMap;
            i5 = size2;
            ArrayList arrayList142 = arrayList10;
            if (e27Var == null) {
            }
            ArrayList arrayList162 = arrayList11;
            str5 = str;
            str6 = str2;
            str7 = str56;
            hashMap3 = hashMap2;
            j8 = 0;
            z9 = B;
            if (dqaVar6.o) {
            }
            str8 = str4;
            i6 = i4;
            if (z) {
            }
            if (z) {
            }
            i7 = i5;
            str9 = str6;
            str10 = str8;
            if (arrayList2 != null) {
            }
            ArrayList arrayList212 = arrayList12;
            arrayList8.add(dqaVar6.c);
            arrayList9.add(dqaVar6.c);
            arrayList3.add(dqaVar6.a);
            arrayList11.add(dqaVar6.d);
            arrayList212.add(dqaVar6.i);
            arrayList12 = arrayList212;
            arrayList10 = arrayList3;
            i28 = i3;
            i29 = i6 + 1;
            size2 = i7;
            j15 = j7;
            j14 = j8;
            B = z9;
            str4 = str10;
            hashMap = hashMap3;
            str56 = str7;
            str = str5;
            str2 = str9;
            arrayList7 = arrayList;
            j16 = j6;
        }
        boolean z25 = B;
        ArrayList arrayList23 = arrayList8;
        ArrayList arrayList24 = arrayList9;
        int i37 = size2;
        ArrayList arrayList25 = arrayList10;
        ArrayList arrayList26 = arrayList11;
        long j19 = j16;
        int i38 = 10;
        if (j19 != j14 && !z6) {
            y(k5Var3, j19, i);
        }
        if (oo4Var != null) {
            ((w26) oo4Var.b).h();
        }
        if (arrayList23 != null && !arrayList23.isEmpty()) {
            int i39 = 1;
            long[] jArr = new long[1];
            int size3 = arrayList23.size();
            int i40 = i28;
            int i41 = 0;
            while (i41 < size3) {
                if (!z || z25 || i37 <= i39 || i40 % 10 != 0) {
                    z8 = false;
                } else {
                    z8 = false;
                    jArr[0] = Utilities.b.nextLong();
                    i40 = 0;
                }
                int i42 = i40 + 1;
                ArrayList arrayList27 = arrayList23;
                String str79 = (String) arrayList27.get(i41);
                ArrayList arrayList28 = arrayList24;
                String str80 = (String) arrayList28.get(i41);
                ArrayList arrayList29 = arrayList25;
                Uri uri9 = (Uri) arrayList29.get(i41);
                ArrayList arrayList30 = arrayList12;
                ArrayList arrayList31 = (ArrayList) arrayList30.get(i41);
                boolean z26 = (i42 == i38 || i41 == size3 + (-1)) ? true : z8;
                ArrayList arrayList32 = arrayList26;
                int i43 = i37;
                int i44 = size3;
                int i45 = i38;
                arrayList25 = arrayList29;
                arrayList12 = arrayList30;
                byte b2 = b;
                String str81 = str57;
                int T = T(k5Var3, str79, str80, uri9, str81, j, fi7Var2, fi7Var3, storyItem, nx1Var, arrayList31, fi7Var, jArr, z26, (CharSequence) arrayList32.get(i41), z4, i, null, z, pnaVar, j3, z5, j4, j5, uk7Var, null, -1);
                if (T != 0) {
                    cn.g3(new ds7(T, k5Var3, b2));
                }
                i41++;
                b = b2;
                str57 = str81;
                arrayList23 = arrayList27;
                size3 = i44;
                i40 = i42;
                arrayList24 = arrayList28;
                arrayList26 = arrayList32;
                i37 = i43;
                i39 = 1;
                i38 = i45;
            }
        }
        if (g41.a) {
            tk4.b("total send time = " + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    public static void Q(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, fi7 fi7Var, fi7 fi7Var2, nx1 nx1Var, boolean z, int i, int i2, pna pnaVar, long j2, long j3, long j4) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        int i3 = 0;
        richMessage.rtl = false;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                richMessage.blocks.add(pageBlock);
            }
        }
        if (richMessage.blocks.isEmpty()) {
            return;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            richMessage.photos.addAll(arrayList2);
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            richMessage.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
        int size2 = arrayList5.size();
        while (i3 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i3);
            i3++;
            j(pageBlock2, identityHashMap);
        }
        cqa c = cqa.c(null, null, null, null, null, null, null, null, null, null, j, null, fi7Var, fi7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
        c.a0 = richMessage;
        c.b0 = arrayList4;
        c.J = nx1Var;
        c.K = pnaVar;
        c.Q = j2;
        c.T = j3;
        c.S = j4;
        B(k5Var.a).q0(c);
    }

    public static void R(final int i, final long j, final long j2, final long j3, final k5 k5Var, final nx1 nx1Var, final fi7 fi7Var, final fi7 fi7Var2, final pna pnaVar, final HashMap hashMap, final TLRPC.BotInlineResult botInlineResult, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        cqa d;
        TLRPC.TL_webPagePending tL_webPagePending;
        if (botInlineResult != null) {
            TLRPC.BotInlineMessage botInlineMessage = botInlineResult.send_message;
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaAuto) {
                new Thread(new Runnable() { // from class: dpa
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code restructure failed: missing block: B:207:0x021c, code lost:
                    
                        if (r0.equals("file") == false) goto L100;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x04f0  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x052e  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0581  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x058e  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x0574  */
                    /* JADX WARN: Type inference failed for: r1v1 */
                    /* JADX WARN: Type inference failed for: r1v43 */
                    /* JADX WARN: Type inference failed for: r1v44 */
                    /* JADX WARN: Type inference failed for: r1v45 */
                    /* JADX WARN: Type inference failed for: r1v46, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$Document] */
                    /* JADX WARN: Type inference failed for: r1v57 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        final String absolutePath;
                        char c;
                        boolean z2;
                        long j4;
                        TLRPC.TL_photo tL_photo;
                        TLRPC.TL_game tL_game;
                        dpa dpaVar;
                        ?? r1;
                        Bitmap H;
                        int i2;
                        final HashMap hashMap2;
                        Bitmap[] bitmapArr;
                        TLRPC.TL_document tL_document;
                        String[] strArr;
                        long j5;
                        TLRPC.InputPeer inputPeer;
                        long j6;
                        TLRPC.InputPeer inputPeer2;
                        Bitmap[] bitmapArr2;
                        boolean z3;
                        int i3;
                        TLRPC.WebDocument webDocument;
                        long j7 = j;
                        boolean B = km3.B(j7);
                        final TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        boolean equals = "game".equals(botInlineResult2.type);
                        final k5 k5Var2 = k5Var;
                        if (!equals) {
                            if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                                TLRPC.Document document = botInlineResult2.document;
                                if (document == null) {
                                    TLRPC.Photo photo = botInlineResult2.photo;
                                    if (photo != null && (photo instanceof TLRPC.TL_photo)) {
                                        tL_photo = (TLRPC.TL_photo) photo;
                                        j4 = j7;
                                        z2 = B;
                                        tL_game = null;
                                        absolutePath = null;
                                    }
                                } else if (document instanceof TLRPC.TL_document) {
                                    j4 = j7;
                                    z2 = B;
                                    tL_game = null;
                                    absolutePath = null;
                                    dpaVar = this;
                                    r1 = (TLRPC.TL_document) document;
                                    tL_photo = null;
                                }
                                j4 = j7;
                                z2 = B;
                                tL_photo = null;
                                r1 = 0;
                                tL_game = null;
                                absolutePath = null;
                                dpaVar = this;
                            } else {
                                TLRPC.WebDocument webDocument2 = botInlineResult2.content;
                                if (webDocument2 != null) {
                                    String str = webDocument2.url;
                                    ThreadLocal threadLocal = wz5.I;
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    try {
                                        URL url = new URL(str);
                                        String protocol = url.getProtocol();
                                        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
                                            if (!TextUtils.isEmpty(url.getHost())) {
                                                String x = wz5.x(botInlineResult2.content.url, null);
                                                File file = new File(ok4.B(4), Utilities.a(botInlineResult2.content.url) + (TextUtils.isEmpty(x) ? ok4.E(botInlineResult2.content.mime_type) : y50.i(".", x)));
                                                absolutePath = file.exists() ? file.getAbsolutePath() : botInlineResult2.content.url;
                                                String str2 = botInlineResult2.type;
                                                str2.getClass();
                                                char c2 = 2;
                                                switch (str2.hashCode()) {
                                                    case -1890252483:
                                                        if (str2.equals("sticker")) {
                                                            c = 0;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 102340:
                                                        if (str2.equals("gif")) {
                                                            c = 1;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 3143036:
                                                        if (str2.equals("file")) {
                                                            c = 2;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 93166550:
                                                        if (str2.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                            c = 3;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 106642994:
                                                        if (str2.equals("photo")) {
                                                            c = 4;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 112202875:
                                                        if (str2.equals(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                                                            c = 5;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 112386354:
                                                        if (str2.equals("voice")) {
                                                            c = 6;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    default:
                                                        c = 65535;
                                                        break;
                                                }
                                                switch (c) {
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 5:
                                                    case 6:
                                                        z2 = B;
                                                        TLRPC.TL_document tL_document2 = new TLRPC.TL_document();
                                                        j4 = j7;
                                                        tL_document2.id = 0L;
                                                        tL_document2.size = 0L;
                                                        tL_document2.dc_id = 0;
                                                        tL_document2.mime_type = botInlineResult2.content.mime_type;
                                                        tL_document2.file_reference = new byte[0];
                                                        tL_document2.date = ConnectionsManager.getInstance(k5Var2.a).getCurrentTime();
                                                        TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                                        tL_document2.attributes.add(tL_documentAttributeFilename);
                                                        String str3 = botInlineResult2.type;
                                                        str3.getClass();
                                                        switch (str3.hashCode()) {
                                                            case -1890252483:
                                                                if (str3.equals("sticker")) {
                                                                    c2 = 0;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 102340:
                                                                if (str3.equals("gif")) {
                                                                    c2 = 1;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 3143036:
                                                                break;
                                                            case 93166550:
                                                                if (str3.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    c2 = 3;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 112202875:
                                                                if (str3.equals(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                                                                    c2 = 4;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 112386354:
                                                                if (str3.equals("voice")) {
                                                                    c2 = 5;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            default:
                                                                c2 = 65535;
                                                                break;
                                                        }
                                                        switch (c2) {
                                                            case 0:
                                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                                                                tL_documentAttributeSticker.alt = "";
                                                                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                                                                tL_document2.attributes.add(tL_documentAttributeSticker);
                                                                TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                                                int[] k1 = fi7.k1(botInlineResult2);
                                                                tL_documentAttributeImageSize.w = k1[0];
                                                                tL_documentAttributeImageSize.h = k1[1];
                                                                tL_document2.attributes.add(tL_documentAttributeImageSize);
                                                                tL_documentAttributeFilename.file_name = "sticker.webp";
                                                                try {
                                                                    if (botInlineResult2.thumb != null) {
                                                                        Bitmap H2 = wz5.H(new File(ok4.B(4), Utilities.a(botInlineResult2.thumb.url) + "." + wz5.x(botInlineResult2.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H2 != null) {
                                                                            TLRPC.PhotoSize V = wz5.V(H2, 90.0f, 90.0f, 55, false);
                                                                            if (V != null) {
                                                                                tL_document2.thumbs.add(V);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H2.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th) {
                                                                    tk4.g(th, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                tL_documentAttributeFilename.file_name = "animation.gif";
                                                                if (absolutePath.endsWith("mp4")) {
                                                                    tL_document2.mime_type = "video/mp4";
                                                                    tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                                } else {
                                                                    tL_document2.mime_type = "image/gif";
                                                                }
                                                                int i4 = z2 ? 90 : j38.q5;
                                                                try {
                                                                    if (absolutePath.endsWith("mp4")) {
                                                                        H = eqa.q(1, absolutePath);
                                                                        if (H == null) {
                                                                            TLRPC.WebDocument webDocument3 = botInlineResult2.thumb;
                                                                            if ((webDocument3 instanceof TLRPC.TL_webDocument) && "video/mp4".equals(webDocument3.mime_type)) {
                                                                                String x2 = wz5.x(botInlineResult2.thumb.url, null);
                                                                                H = eqa.q(1, new File(ok4.B(4), Utilities.a(botInlineResult2.thumb.url) + (TextUtils.isEmpty(x2) ? ok4.E(botInlineResult2.thumb.mime_type) : "." + x2)).getAbsolutePath());
                                                                            }
                                                                        }
                                                                    } else {
                                                                        float f = i4;
                                                                        H = wz5.H(absolutePath, null, f, f, true);
                                                                    }
                                                                    if (H != null) {
                                                                        float f2 = i4;
                                                                        TLRPC.PhotoSize V2 = wz5.V(H, f2, f2, i4 > 90 ? 80 : 55, false);
                                                                        if (V2 != null) {
                                                                            tL_document2.thumbs.add(V2);
                                                                            tL_document2.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        break;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    tk4.g(th2, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 2:
                                                                int lastIndexOf = botInlineResult2.content.mime_type.lastIndexOf(47);
                                                                if (lastIndexOf != -1) {
                                                                    tL_documentAttributeFilename.file_name = "file.".concat(botInlineResult2.content.mime_type.substring(lastIndexOf + 1));
                                                                    break;
                                                                } else {
                                                                    tL_documentAttributeFilename.file_name = "file";
                                                                    break;
                                                                }
                                                            case 3:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio.duration = fi7.j1(botInlineResult2);
                                                                tL_documentAttributeAudio.title = botInlineResult2.title;
                                                                int i5 = tL_documentAttributeAudio.flags;
                                                                tL_documentAttributeAudio.flags = i5 | 1;
                                                                String str4 = botInlineResult2.description;
                                                                if (str4 != null) {
                                                                    tL_documentAttributeAudio.performer = str4;
                                                                    tL_documentAttributeAudio.flags = i5 | 3;
                                                                }
                                                                tL_documentAttributeFilename.file_name = "audio.mp3";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio);
                                                                break;
                                                            case 4:
                                                                tL_documentAttributeFilename.file_name = "video.mp4";
                                                                TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                                                int[] k12 = fi7.k1(botInlineResult2);
                                                                tL_documentAttributeVideo.w = k12[0];
                                                                tL_documentAttributeVideo.h = k12[1];
                                                                tL_documentAttributeVideo.duration = fi7.j1(botInlineResult2);
                                                                tL_documentAttributeVideo.supports_streaming = true;
                                                                tL_document2.attributes.add(tL_documentAttributeVideo);
                                                                try {
                                                                    if (botInlineResult2.thumb != null) {
                                                                        Bitmap H3 = wz5.H(new File(ok4.B(4), Utilities.a(botInlineResult2.thumb.url) + "." + wz5.x(botInlineResult2.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H3 != null) {
                                                                            TLRPC.PhotoSize V3 = wz5.V(H3, 90.0f, 90.0f, 55, false);
                                                                            if (V3 != null) {
                                                                                tL_document2.thumbs.add(V3);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H3.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    tk4.g(th3, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 5:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio2.duration = fi7.j1(botInlineResult2);
                                                                tL_documentAttributeAudio2.voice = true;
                                                                tL_documentAttributeFilename.file_name = "audio.ogg";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio2);
                                                                break;
                                                        }
                                                        if (tL_documentAttributeFilename.file_name == null) {
                                                            tL_documentAttributeFilename.file_name = "file";
                                                        }
                                                        if (tL_document2.mime_type == null) {
                                                            tL_document2.mime_type = "application/octet-stream";
                                                        }
                                                        if (tL_document2.thumbs.isEmpty()) {
                                                            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                                            int[] k13 = fi7.k1(botInlineResult2);
                                                            tL_photoSize.w = k13[0];
                                                            tL_photoSize.h = k13[1];
                                                            tL_photoSize.size = 0;
                                                            tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize.type = "x";
                                                            tL_document2.thumbs.add(tL_photoSize);
                                                            tL_document2.flags |= 1;
                                                        }
                                                        tL_photo = null;
                                                        tL_game = null;
                                                        dpaVar = this;
                                                        r1 = tL_document2;
                                                        break;
                                                    case 4:
                                                        if (file.exists()) {
                                                            i2 = 0;
                                                            tL_photo = eqa.B(k5Var2.a).z(absolutePath, null, false);
                                                        } else {
                                                            i2 = 0;
                                                            tL_photo = null;
                                                        }
                                                        if (tL_photo == null) {
                                                            tL_photo = new TLRPC.TL_photo();
                                                            tL_photo.date = ConnectionsManager.getInstance(k5Var2.a).getCurrentTime();
                                                            tL_photo.file_reference = new byte[i2];
                                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                                            int[] k14 = fi7.k1(botInlineResult2);
                                                            tL_photoSize2.w = k14[i2];
                                                            tL_photoSize2.h = k14[1];
                                                            tL_photoSize2.size = 1;
                                                            tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize2.type = "x";
                                                            tL_photo.sizes.add(tL_photoSize2);
                                                        }
                                                        j4 = j7;
                                                        z2 = B;
                                                        tL_game = null;
                                                        dpaVar = this;
                                                        r1 = 0;
                                                        break;
                                                    default:
                                                        j4 = j7;
                                                        z2 = B;
                                                        tL_photo = null;
                                                        tL_game = null;
                                                        dpaVar = this;
                                                        r1 = 0;
                                                        break;
                                                }
                                            } else {
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                j4 = j7;
                                z2 = B;
                                tL_photo = null;
                                r1 = 0;
                                tL_game = null;
                                absolutePath = null;
                                dpaVar = this;
                            }
                            hashMap2 = hashMap;
                            if (hashMap2 != null && (webDocument = botInlineResult2.content) != null) {
                                hashMap2.put("originalPath", webDocument.url);
                            }
                            bitmapArr = new Bitmap[1];
                            final TLRPC.TL_game tL_game2 = tL_game;
                            String[] strArr2 = new String[1];
                            if (z2 && r1 != 0) {
                                for (i3 = 0; i3 < r1.attributes.size(); i3++) {
                                    if (r1.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                                        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo2 = (TLRPC.TL_documentAttributeVideo) r1.attributes.get(i3);
                                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                                        tL_documentAttributeVideo_layer159.flags = tL_documentAttributeVideo2.flags;
                                        tL_documentAttributeVideo_layer159.round_message = tL_documentAttributeVideo2.round_message;
                                        tL_documentAttributeVideo_layer159.supports_streaming = tL_documentAttributeVideo2.supports_streaming;
                                        tL_documentAttributeVideo_layer159.duration = tL_documentAttributeVideo2.duration;
                                        tL_documentAttributeVideo_layer159.w = tL_documentAttributeVideo2.w;
                                        tL_documentAttributeVideo_layer159.h = tL_documentAttributeVideo2.h;
                                        r1.attributes.set(i3, tL_documentAttributeVideo_layer159);
                                    }
                                }
                            }
                            if (fi7.E3(r1, false)) {
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                inputPeer = null;
                            } else {
                                TLRPC.PhotoSize y = ok4.y(r1.thumbs, j38.q5, false, null, false);
                                ok4.I(k5Var2.a);
                                File L = ok4.L(r1);
                                if (L.exists()) {
                                    z3 = true;
                                } else {
                                    ok4.I(k5Var2.a);
                                    z3 = true;
                                    L = ok4.M(r1, null, true, true);
                                }
                                String absolutePath2 = L.getAbsolutePath();
                                boolean z4 = z3;
                                inputPeer = null;
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                eqa.v(k5Var2, z2, tL_document, absolutePath2, null, 0L, false);
                                strArr[0] = eqa.C(k5Var2, y, bitmapArr, z4, z4);
                            }
                            if (km3.B(j4)) {
                                j6 = j4;
                                inputPeer2 = pq7.v1(k5Var2.a).m1(j6);
                            } else {
                                j6 = j4;
                                inputPeer2 = inputPeer;
                            }
                            final TLRPC.TL_photo tL_photo2 = tL_photo;
                            if (inputPeer2 != null || inputPeer2.user_id == j5) {
                                bitmapArr2 = bitmapArr;
                            } else {
                                bitmapArr2 = bitmapArr;
                                if (pq7.v1(k5Var2.a).b2(inputPeer2.user_id) != null && pq7.v1(k5Var2.a).b2(inputPeer2.user_id).voice_messages_forbidden && tL_document != null) {
                                    boolean c5 = fi7.c5(tL_document);
                                    e eVar2 = eVar;
                                    if (c5) {
                                        cn.g3(new o99(eVar2, (byte) 5));
                                        return;
                                    } else if (fi7.t4(tL_document)) {
                                        cn.g3(new o99(eVar2, (byte) 6));
                                        return;
                                    }
                                }
                            }
                            final fi7 fi7Var3 = fi7Var;
                            final Bitmap[] bitmapArr3 = bitmapArr2;
                            final fi7 fi7Var4 = fi7Var2;
                            final long j8 = j6;
                            final boolean z5 = z;
                            final int i6 = i;
                            final TLRPC.TL_document tL_document3 = tL_document;
                            final pna pnaVar2 = pnaVar;
                            final TL_stories.StoryItem storyItem2 = storyItem;
                            final nx1 nx1Var2 = nx1Var;
                            final long j9 = j2;
                            final long j10 = j3;
                            final String[] strArr3 = strArr;
                            cn.g3(new Runnable() { // from class: npa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    cqa cqaVar;
                                    TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                    long j11 = j8;
                                    fi7 fi7Var5 = fi7Var3;
                                    fi7 fi7Var6 = fi7Var4;
                                    TLRPC.BotInlineResult botInlineResult3 = botInlineResult2;
                                    HashMap hashMap3 = hashMap2;
                                    boolean z6 = z5;
                                    int i7 = i6;
                                    if (tL_document4 != null) {
                                        Bitmap[] bitmapArr4 = bitmapArr3;
                                        if (bitmapArr4[0] != null) {
                                            String[] strArr4 = strArr3;
                                            if (strArr4[0] != null) {
                                                wz5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                            }
                                        }
                                        TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult3.send_message;
                                        cqaVar = cqa.f(tL_document4, null, absolutePath, j11, fi7Var5, fi7Var6, botInlineMessage2.message, botInlineMessage2.entities, botInlineMessage2.reply_markup, hashMap3, z6, i7, 0, 0, botInlineResult3, null, false);
                                        if (botInlineResult3.transcribed && (fi7.c5(tL_document4) || fi7.t4(tL_document4))) {
                                            cqaVar.M = true;
                                            cqaVar.N = botInlineResult3.transcription_timestamps;
                                        }
                                    } else {
                                        TLRPC.TL_photo tL_photo3 = tL_photo2;
                                        cqaVar = null;
                                        if (tL_photo3 != null) {
                                            TLRPC.WebDocument webDocument4 = botInlineResult3.content;
                                            String str5 = webDocument4 != null ? webDocument4.url : null;
                                            TLRPC.BotInlineMessage botInlineMessage3 = botInlineResult3.send_message;
                                            cqaVar = cqa.c(null, botInlineMessage3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, fi7Var5, fi7Var6, null, true, null, botInlineMessage3.entities, botInlineMessage3.reply_markup, hashMap3, z6, i7, 0, 0, botInlineResult3, null, false, false);
                                        } else {
                                            TLRPC.TL_game tL_game3 = tL_game2;
                                            if (tL_game3 != null) {
                                                cqaVar = cqa.c(null, null, null, null, null, null, null, tL_game3, null, null, j11, null, fi7Var5, fi7Var6, null, true, null, null, botInlineResult3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                            }
                                        }
                                    }
                                    if (cqaVar != null) {
                                        cqaVar.K = pnaVar2;
                                        cqaVar.H = storyItem2;
                                        cqaVar.J = nx1Var2;
                                        cqaVar.S = j9;
                                        cqaVar.T = j10;
                                        eqa.B(k5Var2.a).q0(cqaVar);
                                    }
                                }
                            });
                        }
                        if (B) {
                            return;
                        }
                        TLRPC.TL_game tL_game3 = new TLRPC.TL_game();
                        tL_game3.title = botInlineResult2.title;
                        tL_game3.description = botInlineResult2.description;
                        tL_game3.short_name = botInlineResult2.id;
                        TLRPC.Photo photo2 = botInlineResult2.photo;
                        tL_game3.photo = photo2;
                        if (photo2 == null) {
                            tL_game3.photo = new TLRPC.TL_photoEmpty();
                        }
                        TLRPC.Document document2 = botInlineResult2.document;
                        if (document2 instanceof TLRPC.TL_document) {
                            tL_game3.document = document2;
                            tL_game3.flags |= 1;
                        }
                        tL_game = tL_game3;
                        j4 = j7;
                        z2 = B;
                        tL_photo = null;
                        absolutePath = null;
                        dpaVar = this;
                        r1 = absolutePath;
                        hashMap2 = hashMap;
                        if (hashMap2 != null) {
                            hashMap2.put("originalPath", webDocument.url);
                        }
                        bitmapArr = new Bitmap[1];
                        final TLRPC.TL_game tL_game22 = tL_game;
                        String[] strArr22 = new String[1];
                        if (z2) {
                            while (i3 < r1.attributes.size()) {
                            }
                        }
                        if (fi7.E3(r1, false)) {
                        }
                        if (km3.B(j4)) {
                        }
                        final TLRPC.TL_photo tL_photo22 = tL_photo;
                        if (inputPeer2 != null) {
                        }
                        bitmapArr2 = bitmapArr;
                        final fi7 fi7Var32 = fi7Var;
                        final Bitmap[] bitmapArr32 = bitmapArr2;
                        final fi7 fi7Var42 = fi7Var2;
                        final long j82 = j6;
                        final boolean z52 = z;
                        final int i62 = i;
                        final TLRPC.TL_document tL_document32 = tL_document;
                        final pna pnaVar22 = pnaVar;
                        final TL_stories.StoryItem storyItem22 = storyItem;
                        final nx1 nx1Var22 = nx1Var;
                        final long j92 = j2;
                        final long j102 = j3;
                        final String[] strArr32 = strArr;
                        cn.g3(new Runnable() { // from class: npa
                            @Override // java.lang.Runnable
                            public final void run() {
                                cqa cqaVar;
                                TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                long j11 = j82;
                                fi7 fi7Var5 = fi7Var32;
                                fi7 fi7Var6 = fi7Var42;
                                TLRPC.BotInlineResult botInlineResult3 = botInlineResult2;
                                HashMap hashMap3 = hashMap2;
                                boolean z6 = z52;
                                int i7 = i62;
                                if (tL_document4 != null) {
                                    Bitmap[] bitmapArr4 = bitmapArr32;
                                    if (bitmapArr4[0] != null) {
                                        String[] strArr4 = strArr32;
                                        if (strArr4[0] != null) {
                                            wz5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                        }
                                    }
                                    TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult3.send_message;
                                    cqaVar = cqa.f(tL_document4, null, absolutePath, j11, fi7Var5, fi7Var6, botInlineMessage2.message, botInlineMessage2.entities, botInlineMessage2.reply_markup, hashMap3, z6, i7, 0, 0, botInlineResult3, null, false);
                                    if (botInlineResult3.transcribed && (fi7.c5(tL_document4) || fi7.t4(tL_document4))) {
                                        cqaVar.M = true;
                                        cqaVar.N = botInlineResult3.transcription_timestamps;
                                    }
                                } else {
                                    TLRPC.TL_photo tL_photo3 = tL_photo22;
                                    cqaVar = null;
                                    if (tL_photo3 != null) {
                                        TLRPC.WebDocument webDocument4 = botInlineResult3.content;
                                        String str5 = webDocument4 != null ? webDocument4.url : null;
                                        TLRPC.BotInlineMessage botInlineMessage3 = botInlineResult3.send_message;
                                        cqaVar = cqa.c(null, botInlineMessage3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, fi7Var5, fi7Var6, null, true, null, botInlineMessage3.entities, botInlineMessage3.reply_markup, hashMap3, z6, i7, 0, 0, botInlineResult3, null, false, false);
                                    } else {
                                        TLRPC.TL_game tL_game32 = tL_game22;
                                        if (tL_game32 != null) {
                                            cqaVar = cqa.c(null, null, null, null, null, null, null, tL_game32, null, null, j11, null, fi7Var5, fi7Var6, null, true, null, null, botInlineResult3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                        }
                                    }
                                }
                                if (cqaVar != null) {
                                    cqaVar.K = pnaVar22;
                                    cqaVar.H = storyItem22;
                                    cqaVar.J = nx1Var22;
                                    cqaVar.S = j92;
                                    cqaVar.T = j102;
                                    eqa.B(k5Var2.a).q0(cqaVar);
                                }
                            }
                        });
                    }
                }).run();
                return;
            }
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageText) {
                if (km3.B(j)) {
                    for (int i2 = 0; i2 < botInlineResult.send_message.entities.size(); i2++) {
                        TLRPC.MessageEntity messageEntity = botInlineResult.send_message.entities.get(i2);
                        if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                            tL_webPagePending = new TLRPC.TL_webPagePending();
                            String str = botInlineResult.send_message.message;
                            int i3 = messageEntity.offset;
                            tL_webPagePending.url = str.substring(i3, messageEntity.length + i3);
                            break;
                        }
                    }
                }
                tL_webPagePending = null;
                TLRPC.TL_webPagePending tL_webPagePending2 = tL_webPagePending;
                TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                cqa b = cqa.b(botInlineMessage2.message, j, fi7Var, fi7Var2, tL_webPagePending2, !botInlineMessage2.no_webpage, botInlineMessage2.entities, botInlineMessage2.reply_markup, hashMap, z, i, 0, null, false);
                b.K = pnaVar;
                b.J = nx1Var;
                b.S = j2;
                b.T = j3;
                B(k5Var.a).q0(b);
                return;
            }
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageRichMessage) {
                TL_iv.RichMessage richMessage = botInlineMessage.rich_message;
                cqa c = cqa.c(null, null, null, null, null, null, null, null, null, null, j, null, fi7Var, fi7Var2, null, true, null, null, botInlineMessage.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c.a0 = richMessage;
                c.K = pnaVar;
                c.J = nx1Var;
                c.S = j2;
                c.T = j3;
                B(k5Var.a).q0(c);
                return;
            }
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageWidget) {
                TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineMessage;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = tL_botInlineMessageWidget.width;
                tL_messageMediaWidget.height = tL_botInlineMessageWidget.height;
                tL_messageMediaWidget.payload = tL_botInlineMessageWidget.payload;
                tL_messageMediaWidget.public_data = tL_botInlineMessageWidget.public_data;
                tL_messageMediaWidget.public_data_hash = tL_botInlineMessageWidget.public_data_hash;
                tL_messageMediaWidget.chat_data = tL_botInlineMessageWidget.chat_data;
                tL_messageMediaWidget.widget_id = tL_botInlineMessageWidget.widget_id;
                cqa d2 = cqa.d(tL_messageMediaWidget, j, fi7Var, fi7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i);
                d2.b = tL_botInlineMessageWidget.message;
                d2.w = tL_botInlineMessageWidget.entities;
                d2.L = tL_botInlineMessageWidget.invert_media;
                d2.K = pnaVar;
                d2.J = nx1Var;
                d2.S = j2;
                d2.T = j3;
                B(k5Var.a).q0(d2);
                return;
            }
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                TLRPC.BotInlineMessage botInlineMessage3 = botInlineResult.send_message;
                tL_messageMediaVenue.geo = botInlineMessage3.geo;
                tL_messageMediaVenue.address = botInlineMessage3.address;
                tL_messageMediaVenue.title = botInlineMessage3.title;
                tL_messageMediaVenue.provider = botInlineMessage3.provider;
                String str2 = botInlineMessage3.venue_type;
                tL_messageMediaVenue.venue_id = str2;
                tL_messageMediaVenue.venue_type = str2;
                if (str2 == null) {
                    tL_messageMediaVenue.venue_type = "";
                }
                cqa d3 = cqa.d(tL_messageMediaVenue, j, fi7Var, fi7Var2, botInlineMessage3.reply_markup, hashMap, z, i);
                d3.K = pnaVar;
                d3.J = nx1Var;
                d3.S = j2;
                d3.T = j3;
                B(k5Var.a).q0(d3);
                return;
            }
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) {
                if (botInlineMessage.period == 0 && botInlineMessage.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.BotInlineMessage botInlineMessage4 = botInlineResult.send_message;
                    tL_messageMediaGeo.geo = botInlineMessage4.geo;
                    tL_messageMediaGeo.heading = botInlineMessage4.heading;
                    d = cqa.d(tL_messageMediaGeo, j, fi7Var, fi7Var2, botInlineMessage4.reply_markup, hashMap, z, i);
                } else {
                    TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                    TLRPC.BotInlineMessage botInlineMessage5 = botInlineResult.send_message;
                    int i4 = botInlineMessage5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    tL_messageMediaGeoLive.period = i4;
                    tL_messageMediaGeoLive.geo = botInlineMessage5.geo;
                    tL_messageMediaGeoLive.heading = botInlineMessage5.heading;
                    tL_messageMediaGeoLive.proximity_notification_radius = botInlineMessage5.proximity_notification_radius;
                    d = cqa.d(tL_messageMediaGeoLive, j, fi7Var, fi7Var2, botInlineMessage5.reply_markup, hashMap, z, i);
                }
                d.K = pnaVar;
                d.J = nx1Var;
                d.S = j2;
                d.T = j3;
                B(k5Var.a).q0(d);
                return;
            }
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaContact) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                TLRPC.BotInlineMessage botInlineMessage6 = botInlineResult.send_message;
                tL_user.phone = botInlineMessage6.phone_number;
                tL_user.first_name = botInlineMessage6.first_name;
                tL_user.last_name = botInlineMessage6.last_name;
                TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                restrictionReason.text = botInlineResult.send_message.vcard;
                restrictionReason.platform = "";
                restrictionReason.reason = "";
                tL_user.restriction_reason.add(restrictionReason);
                cqa g = cqa.g(tL_user, j, fi7Var, fi7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i, 0);
                g.K = pnaVar;
                g.J = nx1Var;
                g.S = j2;
                g.T = j3;
                B(k5Var.a).q0(g);
                return;
            }
            if (!(botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaInvoice)) {
                if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage) {
                    TLRPC.TL_webPagePending tL_webPagePending3 = new TLRPC.TL_webPagePending();
                    tL_webPagePending3.url = ((TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage).url;
                    TLRPC.BotInlineMessage botInlineMessage7 = botInlineResult.send_message;
                    cqa b2 = cqa.b(botInlineMessage7.message, j, fi7Var, fi7Var2, tL_webPagePending3, !botInlineMessage7.no_webpage, botInlineMessage7.entities, botInlineMessage7.reply_markup, hashMap, z, i, 0, null, false);
                    b2.K = pnaVar;
                    b2.J = nx1Var;
                    b2.S = j2;
                    b2.T = j3;
                    b2.L = botInlineResult.send_message.invert_media;
                    B(k5Var.a).q0(b2);
                    return;
                }
                return;
            }
            if (km3.B(j)) {
                return;
            }
            TLRPC.TL_botInlineMessageMediaInvoice tL_botInlineMessageMediaInvoice = (TLRPC.TL_botInlineMessageMediaInvoice) botInlineResult.send_message;
            TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
            tL_messageMediaInvoice.shipping_address_requested = tL_botInlineMessageMediaInvoice.shipping_address_requested;
            tL_messageMediaInvoice.test = tL_botInlineMessageMediaInvoice.test;
            tL_messageMediaInvoice.title = tL_botInlineMessageMediaInvoice.title;
            tL_messageMediaInvoice.description = tL_botInlineMessageMediaInvoice.description;
            TLRPC.WebDocument webDocument = tL_botInlineMessageMediaInvoice.photo;
            if (webDocument != null) {
                tL_messageMediaInvoice.webPhoto = webDocument;
                tL_messageMediaInvoice.flags |= 1;
            }
            tL_messageMediaInvoice.currency = tL_botInlineMessageMediaInvoice.currency;
            tL_messageMediaInvoice.total_amount = tL_botInlineMessageMediaInvoice.total_amount;
            tL_messageMediaInvoice.start_param = "";
            cqa c2 = cqa.c(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, fi7Var, fi7Var2, null, true, null, null, botInlineResult.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
            c2.K = pnaVar;
            c2.J = nx1Var;
            c2.S = j2;
            c2.T = j3;
            B(k5Var.a).q0(c2);
        }
    }

    public static void S(k5 k5Var, String str, String str2, Uri uri, String str3, String str4, long j, fi7 fi7Var, fi7 fi7Var2, TL_stories.StoryItem storyItem, nx1 nx1Var, boolean z, oo4 oo4Var, pna pnaVar) {
        ArrayList arrayList;
        if ((str == null || str2 == null) && uri == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (uri != null) {
            arrayList = new ArrayList();
            arrayList.add(uri);
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = arrayList;
        if (str != null) {
            arrayList2.add(str);
            arrayList3.add(str2);
        }
        U(0, j, 0L, 0L, 0L, k5Var, nx1Var, oo4Var, fi7Var, fi7Var2, null, null, null, pnaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:284|285|(7:287|288|289|290|291|292|293)(1:340)|(3:303|304|(3:306|307|(5:309|296|297|298|299)))|295|296|297|298|299) */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x01f5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x01f6, code lost:
    
        r29 = r3;
        tk4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x056c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x023f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:339:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e0 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int T(k5 k5Var, String str, String str2, Uri uri, String str3, final long j, final fi7 fi7Var, final fi7 fi7Var2, final TL_stories.StoryItem storyItem, final nx1 nx1Var, final ArrayList arrayList, final fi7 fi7Var3, long[] jArr, boolean z, CharSequence charSequence, final boolean z2, int i, Integer[] numArr, boolean z3, final pna pnaVar, final long j2, final boolean z4, final long j3, final long j4, final uk7 uk7Var, final lz8 lz8Var, final int i2) {
        MimeTypeMap mimeTypeMap;
        int i3;
        int i4;
        long j5;
        int i5;
        final String str4;
        String str5;
        int i6;
        File file;
        String str6;
        String lowerCase;
        String str7;
        Object obj;
        Object obj2;
        File file2;
        y20 a;
        Bitmap bitmap;
        String str8;
        String str9;
        int i7;
        Bitmap bitmap2;
        String str10;
        boolean z5;
        String str11;
        int i8;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        boolean z6;
        String str12;
        Integer num;
        long j6;
        Object obj3;
        Object obj4;
        Bitmap bitmap3;
        boolean z7;
        int i9;
        String str13;
        String str14;
        MimeTypeMap mimeTypeMap2;
        Object obj5;
        String str15;
        TLRPC.TL_document tL_document;
        boolean z8;
        String str16;
        String str17;
        final HashMap hashMap;
        String str18;
        final String str19;
        int i10;
        Integer num2;
        final k5 k5Var2;
        final int i11;
        boolean z9;
        int i12;
        BitmapFactory.Options options;
        int i13;
        int i14;
        TLRPC.PhotoSize X;
        Bitmap H;
        String str20;
        int i15;
        String str21;
        TLRPC.TL_document tL_document2;
        String str22;
        String str23;
        String sb;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap bitmap4;
        boolean z10;
        MediaMetadataRetriever mediaMetadataRetriever2;
        String str24;
        Throwable th2;
        String str25;
        boolean z11;
        long j7;
        int i16;
        boolean z12;
        k5 k5Var3 = k5Var;
        String str26 = str;
        String str27 = str2;
        long j8 = lz8Var != null ? lz8Var.c : 0L;
        if (((str26 == null || str26.length() == 0) && uri == null) || ((uri != null && cn.K1(uri, 0)) || (str26 != null && cn.K1(Uri.fromFile(new File(str26)), 0)))) {
            return 1;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        if (uri != null && str26 == null) {
            try {
                AssetFileDescriptor openAssetFileDescriptor = a.b.getContentResolver().openAssetFileDescriptor(uri, "r", null);
                if (openAssetFileDescriptor != null) {
                    try {
                        j7 = openAssetFileDescriptor.getLength();
                    } catch (Exception e) {
                        e = e;
                        mimeTypeMap = singleton;
                        i3 = 2;
                        z11 = 1;
                        j7 = 0;
                        j5 = 0;
                        tk4.g(e, z11);
                        i16 = z11;
                        if (ok4.o(k5Var3.a, j7)) {
                        }
                        return i3;
                    }
                } else {
                    j7 = 0;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    mimeTypeMap = singleton;
                    i3 = 2;
                }
                try {
                    mimeTypeMap = singleton;
                    i3 = 2;
                    z11 = 1;
                    i16 = 1;
                    j5 = 0;
                    try {
                        Cursor query = a.b.getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
                        int columnIndex = query.getColumnIndex("_size");
                        query.moveToFirst();
                        j7 = query.getLong(columnIndex);
                        query.close();
                    } catch (Exception e3) {
                        e = e3;
                        tk4.g(e, z11);
                        i16 = z11;
                        if (ok4.o(k5Var3.a, j7)) {
                        }
                        return i3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i3 = 2;
                    mimeTypeMap = singleton;
                    z11 = 1;
                    j5 = 0;
                    tk4.g(e, z11);
                    i16 = z11;
                    if (ok4.o(k5Var3.a, j7)) {
                    }
                    return i3;
                }
            } catch (Exception e5) {
                e = e5;
                mimeTypeMap = singleton;
                i3 = 2;
                z11 = 1;
                j5 = 0;
                j7 = 0;
            }
            if (ok4.o(k5Var3.a, j7)) {
                str5 = str3 != null ? mimeTypeMap.getExtensionFromMimeType(str3) : null;
                if (str5 == null) {
                    str5 = "txt";
                    z12 = false;
                } else {
                    z12 = i16 == true ? 1 : 0;
                }
                str26 = MediaController.o(-1L, uri, str5);
                i4 = i16;
                i5 = i16;
                if (str26 != null) {
                    if (z12) {
                        str4 = str26;
                        i6 = i16;
                        file = new File(str4);
                        i5 = i6;
                        if (file.exists()) {
                            i5 = i6;
                            if (file.length() != j5) {
                                if (ok4.o(k5Var3.a, file.length())) {
                                    boolean B = km3.B(j);
                                    String name = file.getName();
                                    if (str5 == null) {
                                        int lastIndexOf = str4.lastIndexOf(46);
                                        if (lastIndexOf == -1) {
                                            str6 = "";
                                            lowerCase = str6.toLowerCase();
                                            if (lowerCase.equals("mp3") && !lowerCase.equals("m4a")) {
                                                if (lowerCase.equals("opus") || lowerCase.equals("ogg") || lowerCase.equals("flac")) {
                                                    str7 = name;
                                                    try {
                                                        MediaMetadataRetriever mediaMetadataRetriever3 = new MediaMetadataRetriever();
                                                        try {
                                                            try {
                                                                mediaMetadataRetriever3.setDataSource(file.getAbsolutePath());
                                                                if (mediaMetadataRetriever3.extractMetadata(9) != null) {
                                                                    obj2 = "opus";
                                                                    file2 = file;
                                                                    try {
                                                                        try {
                                                                            i7 = (int) Math.ceil(Long.parseLong(r0) / 1000.0f);
                                                                            try {
                                                                                str10 = mediaMetadataRetriever3.extractMetadata(7);
                                                                                obj = "flac";
                                                                                try {
                                                                                    str25 = mediaMetadataRetriever3.extractMetadata(2);
                                                                                } catch (Exception e6) {
                                                                                    e = e6;
                                                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                                    bitmap4 = null;
                                                                                    z10 = true;
                                                                                    str24 = null;
                                                                                    tk4.g(e, z10);
                                                                                    if (mediaMetadataRetriever2 != null) {
                                                                                    }
                                                                                    bitmap2 = bitmap4;
                                                                                    str8 = str24;
                                                                                    z5 = false;
                                                                                    if (i7 != 0) {
                                                                                    }
                                                                                    if (str27 != null) {
                                                                                    }
                                                                                    z6 = false;
                                                                                    if (lz8Var == null) {
                                                                                    }
                                                                                    if (z6) {
                                                                                    }
                                                                                    str12 = str27;
                                                                                    num = 0;
                                                                                    j6 = j8;
                                                                                    obj3 = obj2;
                                                                                    obj4 = obj;
                                                                                    bitmap3 = bitmap2;
                                                                                    z7 = B;
                                                                                    i9 = -1;
                                                                                    str13 = str7;
                                                                                    str14 = "";
                                                                                    mimeTypeMap2 = mimeTypeMap;
                                                                                    obj5 = "mp3";
                                                                                    str15 = null;
                                                                                    tL_document = null;
                                                                                    if (tL_document != null) {
                                                                                    }
                                                                                    str17 = str14;
                                                                                    if (charSequence != null) {
                                                                                    }
                                                                                    hashMap = new HashMap();
                                                                                    str18 = str12;
                                                                                    if (str18 != null) {
                                                                                    }
                                                                                    if (z3) {
                                                                                    }
                                                                                    if (str16 != null) {
                                                                                    }
                                                                                    int i17 = 0;
                                                                                    if (numArr != null) {
                                                                                    }
                                                                                    if (z8) {
                                                                                    }
                                                                                    k5Var2 = k5Var;
                                                                                    i11 = i;
                                                                                    if (j6 != 0) {
                                                                                    }
                                                                                    final TLRPC.TL_document tL_document3 = tL_document;
                                                                                    int i18 = i17;
                                                                                    cn.g3(new Runnable() { // from class: toa
                                                                                        @Override // java.lang.Runnable
                                                                                        public final void run() {
                                                                                            fi7 fi7Var4 = fi7.this;
                                                                                            k5 k5Var4 = k5Var2;
                                                                                            TLRPC.TL_document tL_document4 = tL_document3;
                                                                                            String str28 = str4;
                                                                                            HashMap hashMap2 = hashMap;
                                                                                            String str29 = str19;
                                                                                            if (fi7Var4 != null) {
                                                                                                eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                                return;
                                                                                            }
                                                                                            cqa f = cqa.f(tL_document4, null, str28, j, fi7Var, fi7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                            f.H = storyItem;
                                                                                            f.J = nx1Var;
                                                                                            f.K = pnaVar;
                                                                                            f.Q = j2;
                                                                                            f.L = z4;
                                                                                            f.S = j3;
                                                                                            f.T = j4;
                                                                                            f.V = uk7Var;
                                                                                            f.k = i2;
                                                                                            f.j = lz8Var;
                                                                                            eqa.B(k5Var4.a).q0(f);
                                                                                        }
                                                                                    });
                                                                                    return i18;
                                                                                }
                                                                            } catch (Exception e7) {
                                                                                e = e7;
                                                                                obj = "flac";
                                                                                mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                                bitmap4 = null;
                                                                                z10 = true;
                                                                                str10 = null;
                                                                                str24 = null;
                                                                                tk4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                bitmap2 = bitmap4;
                                                                                str8 = str24;
                                                                                z5 = false;
                                                                                if (i7 != 0) {
                                                                                }
                                                                                if (str27 != null) {
                                                                                }
                                                                                z6 = false;
                                                                                if (lz8Var == null) {
                                                                                }
                                                                                if (z6) {
                                                                                }
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                obj5 = "mp3";
                                                                                str15 = null;
                                                                                tL_document = null;
                                                                                if (tL_document != null) {
                                                                                }
                                                                                str17 = str14;
                                                                                if (charSequence != null) {
                                                                                }
                                                                                hashMap = new HashMap();
                                                                                str18 = str12;
                                                                                if (str18 != null) {
                                                                                }
                                                                                if (z3) {
                                                                                }
                                                                                if (str16 != null) {
                                                                                }
                                                                                int i172 = 0;
                                                                                if (numArr != null) {
                                                                                }
                                                                                if (z8) {
                                                                                }
                                                                                k5Var2 = k5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32 = tL_document;
                                                                                int i182 = i172;
                                                                                cn.g3(new Runnable() { // from class: toa
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        fi7 fi7Var4 = fi7.this;
                                                                                        k5 k5Var4 = k5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (fi7Var4 != null) {
                                                                                            eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        cqa f = cqa.f(tL_document4, null, str28, j, fi7Var, fi7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        f.H = storyItem;
                                                                                        f.J = nx1Var;
                                                                                        f.K = pnaVar;
                                                                                        f.Q = j2;
                                                                                        f.L = z4;
                                                                                        f.S = j3;
                                                                                        f.T = j4;
                                                                                        f.V = uk7Var;
                                                                                        f.k = i2;
                                                                                        f.j = lz8Var;
                                                                                        eqa.B(k5Var4.a).q0(f);
                                                                                    }
                                                                                });
                                                                                return i182;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            mediaMetadataRetriever = mediaMetadataRetriever3;
                                                                            if (mediaMetadataRetriever == null) {
                                                                                throw th;
                                                                            }
                                                                            try {
                                                                                mediaMetadataRetriever.release();
                                                                                throw th;
                                                                            } catch (Exception e8) {
                                                                                tk4.g(e8, true);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Exception e9) {
                                                                        e = e9;
                                                                        obj = "flac";
                                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                        bitmap4 = null;
                                                                        z10 = true;
                                                                        i7 = 0;
                                                                        str10 = null;
                                                                        str24 = null;
                                                                        tk4.g(e, z10);
                                                                        if (mediaMetadataRetriever2 != null) {
                                                                        }
                                                                        bitmap2 = bitmap4;
                                                                        str8 = str24;
                                                                        z5 = false;
                                                                        if (i7 != 0) {
                                                                        }
                                                                        if (str27 != null) {
                                                                        }
                                                                        z6 = false;
                                                                        if (lz8Var == null) {
                                                                        }
                                                                        if (z6) {
                                                                        }
                                                                        str12 = str27;
                                                                        num = 0;
                                                                        j6 = j8;
                                                                        obj3 = obj2;
                                                                        obj4 = obj;
                                                                        bitmap3 = bitmap2;
                                                                        z7 = B;
                                                                        i9 = -1;
                                                                        str13 = str7;
                                                                        str14 = "";
                                                                        mimeTypeMap2 = mimeTypeMap;
                                                                        obj5 = "mp3";
                                                                        str15 = null;
                                                                        tL_document = null;
                                                                        if (tL_document != null) {
                                                                        }
                                                                        str17 = str14;
                                                                        if (charSequence != null) {
                                                                        }
                                                                        hashMap = new HashMap();
                                                                        str18 = str12;
                                                                        if (str18 != null) {
                                                                        }
                                                                        if (z3) {
                                                                        }
                                                                        if (str16 != null) {
                                                                        }
                                                                        int i1722 = 0;
                                                                        if (numArr != null) {
                                                                        }
                                                                        if (z8) {
                                                                        }
                                                                        k5Var2 = k5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document322 = tL_document;
                                                                        int i1822 = i1722;
                                                                        cn.g3(new Runnable() { // from class: toa
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                fi7 fi7Var4 = fi7.this;
                                                                                k5 k5Var4 = k5Var2;
                                                                                TLRPC.TL_document tL_document4 = tL_document322;
                                                                                String str28 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (fi7Var4 != null) {
                                                                                    eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                cqa f = cqa.f(tL_document4, null, str28, j, fi7Var, fi7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                f.H = storyItem;
                                                                                f.J = nx1Var;
                                                                                f.K = pnaVar;
                                                                                f.Q = j2;
                                                                                f.L = z4;
                                                                                f.S = j3;
                                                                                f.T = j4;
                                                                                f.V = uk7Var;
                                                                                f.k = i2;
                                                                                f.j = lz8Var;
                                                                                eqa.B(k5Var4.a).q0(f);
                                                                            }
                                                                        });
                                                                        return i1822;
                                                                    }
                                                                } else {
                                                                    obj = "flac";
                                                                    obj2 = "opus";
                                                                    file2 = file;
                                                                    str25 = null;
                                                                    i7 = 0;
                                                                    str10 = null;
                                                                }
                                                                try {
                                                                    byte[] embeddedPicture = mediaMetadataRetriever3.getEmbeddedPicture();
                                                                    if (embeddedPicture != null) {
                                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                        try {
                                                                            try {
                                                                                str24 = str25;
                                                                            } catch (Exception e10) {
                                                                                e = e10;
                                                                                str24 = str25;
                                                                                bitmap4 = null;
                                                                                z10 = true;
                                                                                tk4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                    try {
                                                                                        mediaMetadataRetriever2.release();
                                                                                    } catch (Exception e11) {
                                                                                        tk4.g(e11, z10);
                                                                                    }
                                                                                }
                                                                                bitmap2 = bitmap4;
                                                                                str8 = str24;
                                                                                z5 = false;
                                                                                if (i7 != 0) {
                                                                                }
                                                                                if (str27 != null) {
                                                                                }
                                                                                z6 = false;
                                                                                if (lz8Var == null) {
                                                                                }
                                                                                if (z6) {
                                                                                }
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                obj5 = "mp3";
                                                                                str15 = null;
                                                                                tL_document = null;
                                                                                if (tL_document != null) {
                                                                                }
                                                                                str17 = str14;
                                                                                if (charSequence != null) {
                                                                                }
                                                                                hashMap = new HashMap();
                                                                                str18 = str12;
                                                                                if (str18 != null) {
                                                                                }
                                                                                if (z3) {
                                                                                }
                                                                                if (str16 != null) {
                                                                                }
                                                                                int i17222 = 0;
                                                                                if (numArr != null) {
                                                                                }
                                                                                if (z8) {
                                                                                }
                                                                                k5Var2 = k5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document3222 = tL_document;
                                                                                int i18222 = i17222;
                                                                                cn.g3(new Runnable() { // from class: toa
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        fi7 fi7Var4 = fi7.this;
                                                                                        k5 k5Var4 = k5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document3222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (fi7Var4 != null) {
                                                                                            eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        cqa f = cqa.f(tL_document4, null, str28, j, fi7Var, fi7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        f.H = storyItem;
                                                                                        f.J = nx1Var;
                                                                                        f.K = pnaVar;
                                                                                        f.Q = j2;
                                                                                        f.L = z4;
                                                                                        f.S = j3;
                                                                                        f.T = j4;
                                                                                        f.V = uk7Var;
                                                                                        f.k = i2;
                                                                                        f.j = lz8Var;
                                                                                        eqa.B(k5Var4.a).q0(f);
                                                                                    }
                                                                                });
                                                                                return i18222;
                                                                            }
                                                                            try {
                                                                                bitmap4 = BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length);
                                                                            } catch (Exception e12) {
                                                                                e = e12;
                                                                                bitmap4 = null;
                                                                                z10 = true;
                                                                                tk4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                bitmap2 = bitmap4;
                                                                                str8 = str24;
                                                                                z5 = false;
                                                                                if (i7 != 0) {
                                                                                }
                                                                                if (str27 != null) {
                                                                                }
                                                                                z6 = false;
                                                                                if (lz8Var == null) {
                                                                                }
                                                                                if (z6) {
                                                                                }
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                obj5 = "mp3";
                                                                                str15 = null;
                                                                                tL_document = null;
                                                                                if (tL_document != null) {
                                                                                }
                                                                                str17 = str14;
                                                                                if (charSequence != null) {
                                                                                }
                                                                                hashMap = new HashMap();
                                                                                str18 = str12;
                                                                                if (str18 != null) {
                                                                                }
                                                                                if (z3) {
                                                                                }
                                                                                if (str16 != null) {
                                                                                }
                                                                                int i172222 = 0;
                                                                                if (numArr != null) {
                                                                                }
                                                                                if (z8) {
                                                                                }
                                                                                k5Var2 = k5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32222 = tL_document;
                                                                                int i182222 = i172222;
                                                                                cn.g3(new Runnable() { // from class: toa
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        fi7 fi7Var4 = fi7.this;
                                                                                        k5 k5Var4 = k5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (fi7Var4 != null) {
                                                                                            eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        cqa f = cqa.f(tL_document4, null, str28, j, fi7Var, fi7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        f.H = storyItem;
                                                                                        f.J = nx1Var;
                                                                                        f.K = pnaVar;
                                                                                        f.Q = j2;
                                                                                        f.L = z4;
                                                                                        f.S = j3;
                                                                                        f.T = j4;
                                                                                        f.V = uk7Var;
                                                                                        f.k = i2;
                                                                                        f.j = lz8Var;
                                                                                        eqa.B(k5Var4.a).q0(f);
                                                                                    }
                                                                                });
                                                                                return i182222;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th2 = th4;
                                                                            th = th2;
                                                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                                                            if (mediaMetadataRetriever == null) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                        str24 = str25;
                                                                        bitmap4 = null;
                                                                    }
                                                                    if (fi7Var3 == null) {
                                                                        try {
                                                                            if (lowerCase.equals("ogg")) {
                                                                                if (MediaController.isOpusFile(file2.getAbsolutePath()) == 1) {
                                                                                    z5 = true;
                                                                                    mediaMetadataRetriever2.release();
                                                                                    bitmap2 = bitmap4;
                                                                                    str8 = str24;
                                                                                }
                                                                            }
                                                                        } catch (Exception e13) {
                                                                            e = e13;
                                                                            z10 = true;
                                                                            tk4.g(e, z10);
                                                                            if (mediaMetadataRetriever2 != null) {
                                                                            }
                                                                            bitmap2 = bitmap4;
                                                                            str8 = str24;
                                                                            z5 = false;
                                                                            if (i7 != 0) {
                                                                            }
                                                                            if (str27 != null) {
                                                                            }
                                                                            z6 = false;
                                                                            if (lz8Var == null) {
                                                                            }
                                                                            if (z6) {
                                                                            }
                                                                            str12 = str27;
                                                                            num = 0;
                                                                            j6 = j8;
                                                                            obj3 = obj2;
                                                                            obj4 = obj;
                                                                            bitmap3 = bitmap2;
                                                                            z7 = B;
                                                                            i9 = -1;
                                                                            str13 = str7;
                                                                            str14 = "";
                                                                            mimeTypeMap2 = mimeTypeMap;
                                                                            obj5 = "mp3";
                                                                            str15 = null;
                                                                            tL_document = null;
                                                                            if (tL_document != null) {
                                                                            }
                                                                            str17 = str14;
                                                                            if (charSequence != null) {
                                                                            }
                                                                            hashMap = new HashMap();
                                                                            str18 = str12;
                                                                            if (str18 != null) {
                                                                            }
                                                                            if (z3) {
                                                                            }
                                                                            if (str16 != null) {
                                                                            }
                                                                            int i1722222 = 0;
                                                                            if (numArr != null) {
                                                                            }
                                                                            if (z8) {
                                                                            }
                                                                            k5Var2 = k5Var;
                                                                            i11 = i;
                                                                            if (j6 != 0) {
                                                                            }
                                                                            final TLRPC.TL_document tL_document322222 = tL_document;
                                                                            int i1822222 = i1722222;
                                                                            cn.g3(new Runnable() { // from class: toa
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    fi7 fi7Var4 = fi7.this;
                                                                                    k5 k5Var4 = k5Var2;
                                                                                    TLRPC.TL_document tL_document4 = tL_document322222;
                                                                                    String str28 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str29 = str19;
                                                                                    if (fi7Var4 != null) {
                                                                                        eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                        return;
                                                                                    }
                                                                                    cqa f = cqa.f(tL_document4, null, str28, j, fi7Var, fi7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                    f.H = storyItem;
                                                                                    f.J = nx1Var;
                                                                                    f.K = pnaVar;
                                                                                    f.Q = j2;
                                                                                    f.L = z4;
                                                                                    f.S = j3;
                                                                                    f.T = j4;
                                                                                    f.V = uk7Var;
                                                                                    f.k = i2;
                                                                                    f.j = lz8Var;
                                                                                    eqa.B(k5Var4.a).q0(f);
                                                                                }
                                                                            });
                                                                            return i1822222;
                                                                        }
                                                                    }
                                                                    z5 = false;
                                                                    mediaMetadataRetriever2.release();
                                                                    bitmap2 = bitmap4;
                                                                    str8 = str24;
                                                                } catch (Exception e14) {
                                                                    e = e14;
                                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th2 = th5;
                                                                mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                th = th2;
                                                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                                                if (mediaMetadataRetriever == null) {
                                                                }
                                                            }
                                                        } catch (Exception e15) {
                                                            e = e15;
                                                            mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                            obj = "flac";
                                                            obj2 = "opus";
                                                            file2 = file;
                                                        }
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        obj = "flac";
                                                        obj2 = "opus";
                                                        file2 = file;
                                                        bitmap4 = null;
                                                        z10 = true;
                                                        i7 = 0;
                                                        str10 = null;
                                                        mediaMetadataRetriever2 = null;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        mediaMetadataRetriever = null;
                                                    }
                                                } else {
                                                    str7 = name;
                                                    obj = "flac";
                                                    obj2 = "opus";
                                                    file2 = file;
                                                    str8 = null;
                                                    z5 = false;
                                                    i7 = 0;
                                                    str10 = null;
                                                    bitmap2 = null;
                                                }
                                                if (i7 != 0) {
                                                    i8 = 3;
                                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                                                    str11 = lowerCase;
                                                    tL_documentAttributeAudio2.duration = i7;
                                                    tL_documentAttributeAudio2.title = str10;
                                                    tL_documentAttributeAudio2.performer = str8;
                                                    if (str10 == null) {
                                                        tL_documentAttributeAudio2.title = "";
                                                    }
                                                    int i19 = tL_documentAttributeAudio2.flags;
                                                    tL_documentAttributeAudio2.flags = i19 | 1;
                                                    if (str8 == null) {
                                                        tL_documentAttributeAudio2.performer = "";
                                                    }
                                                    tL_documentAttributeAudio2.flags = i19 | 3;
                                                    if (z5) {
                                                        tL_documentAttributeAudio2.voice = true;
                                                    }
                                                    tL_documentAttributeAudio = tL_documentAttributeAudio2;
                                                } else {
                                                    str11 = lowerCase;
                                                    i8 = 3;
                                                    tL_documentAttributeAudio = null;
                                                }
                                                if (str27 != null) {
                                                    if (str27.endsWith("attheme")) {
                                                        z6 = true;
                                                        boolean z13 = lz8Var == null;
                                                        if (!z6 || B || z13) {
                                                            str12 = str27;
                                                            num = 0;
                                                            j6 = j8;
                                                            obj3 = obj2;
                                                            obj4 = obj;
                                                            bitmap3 = bitmap2;
                                                            z7 = B;
                                                            i9 = -1;
                                                            str13 = str7;
                                                            str14 = "";
                                                            mimeTypeMap2 = mimeTypeMap;
                                                            obj5 = "mp3";
                                                            str15 = null;
                                                            tL_document = null;
                                                        } else {
                                                            Object[] g0 = et7.a0(k5Var3.a).g0(!B ? 1 : 4, str27);
                                                            if (g0 != null) {
                                                                Object obj6 = g0[0];
                                                                if (obj6 instanceof TLRPC.TL_document) {
                                                                    tL_document2 = (TLRPC.TL_document) obj6;
                                                                    str21 = (String) g0[1];
                                                                    if (tL_document2 == null || str4.equals(str27) || B) {
                                                                        str22 = str21;
                                                                    } else {
                                                                        et7 a0 = et7.a0(k5Var3.a);
                                                                        StringBuilder sb2 = new StringBuilder(str4);
                                                                        str22 = str21;
                                                                        sb2.append(file2.length());
                                                                        Object[] g02 = a0.g0(!B ? 1 : 4, sb2.toString());
                                                                        if (g02 != null) {
                                                                            Object obj7 = g02[0];
                                                                            if (obj7 instanceof TLRPC.TL_document) {
                                                                                tL_document2 = (TLRPC.TL_document) obj7;
                                                                                str23 = (String) g02[1];
                                                                                TLRPC.TL_document tL_document4 = tL_document2;
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                k5Var3 = k5Var;
                                                                                obj5 = "mp3";
                                                                                v(k5Var3, z7, tL_document4, str4, null, 0L, false);
                                                                                str15 = str23;
                                                                                tL_document = tL_document4;
                                                                            }
                                                                        }
                                                                    }
                                                                    str23 = str22;
                                                                    TLRPC.TL_document tL_document42 = tL_document2;
                                                                    str12 = str27;
                                                                    num = 0;
                                                                    j6 = j8;
                                                                    obj3 = obj2;
                                                                    obj4 = obj;
                                                                    bitmap3 = bitmap2;
                                                                    z7 = B;
                                                                    i9 = -1;
                                                                    str13 = str7;
                                                                    str14 = "";
                                                                    mimeTypeMap2 = mimeTypeMap;
                                                                    k5Var3 = k5Var;
                                                                    obj5 = "mp3";
                                                                    v(k5Var3, z7, tL_document42, str4, null, 0L, false);
                                                                    str15 = str23;
                                                                    tL_document = tL_document42;
                                                                }
                                                            }
                                                            str21 = null;
                                                            tL_document2 = null;
                                                            if (tL_document2 == null) {
                                                            }
                                                            str22 = str21;
                                                            str23 = str22;
                                                            TLRPC.TL_document tL_document422 = tL_document2;
                                                            str12 = str27;
                                                            num = 0;
                                                            j6 = j8;
                                                            obj3 = obj2;
                                                            obj4 = obj;
                                                            bitmap3 = bitmap2;
                                                            z7 = B;
                                                            i9 = -1;
                                                            str13 = str7;
                                                            str14 = "";
                                                            mimeTypeMap2 = mimeTypeMap;
                                                            k5Var3 = k5Var;
                                                            obj5 = "mp3";
                                                            v(k5Var3, z7, tL_document422, str4, null, 0L, false);
                                                            str15 = str23;
                                                            tL_document = tL_document422;
                                                        }
                                                        if (tL_document != null) {
                                                            tL_document = new TLRPC.TL_document();
                                                            str16 = str15;
                                                            tL_document.id = j5;
                                                            tL_document.date = ConnectionsManager.getInstance(k5Var3.a).getCurrentTime();
                                                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                                            tL_documentAttributeFilename.file_name = str13;
                                                            tL_document.file_reference = new byte[0];
                                                            tL_document.attributes.add(tL_documentAttributeFilename);
                                                            boolean z14 = z7;
                                                            tL_document.size = file2.length();
                                                            tL_document.dc_id = 0;
                                                            if (tL_documentAttributeAudio != null) {
                                                                tL_document.attributes.add(tL_documentAttributeAudio);
                                                            }
                                                            String str28 = "application/octet-stream";
                                                            if (str6.length() != 0) {
                                                                switch (str11.hashCode()) {
                                                                    case 106458:
                                                                        str20 = str11;
                                                                        if (str20.equals("m4a")) {
                                                                            i15 = 0;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 108272:
                                                                        str20 = str11;
                                                                        if (str20.equals(obj5)) {
                                                                            i15 = 1;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 109967:
                                                                        str20 = str11;
                                                                        if (str20.equals("ogg")) {
                                                                            i15 = 2;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 3145576:
                                                                        str20 = str11;
                                                                        if (str20.equals(obj4)) {
                                                                            i15 = i8;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 3418175:
                                                                        str20 = str11;
                                                                        if (str20.equals(obj3)) {
                                                                            i15 = 4;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 3645340:
                                                                        str20 = str11;
                                                                        if (str20.equals("webp")) {
                                                                            i15 = 5;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    default:
                                                                        str20 = str11;
                                                                        i15 = i9;
                                                                        break;
                                                                }
                                                                switch (i15) {
                                                                    case 0:
                                                                        str28 = "audio/m4a";
                                                                        tL_document.mime_type = "audio/m4a";
                                                                        break;
                                                                    case 1:
                                                                        str28 = "audio/mpeg";
                                                                        tL_document.mime_type = "audio/mpeg";
                                                                        break;
                                                                    case 2:
                                                                        str28 = "audio/ogg";
                                                                        tL_document.mime_type = "audio/ogg";
                                                                        break;
                                                                    case 3:
                                                                        str28 = "audio/flac";
                                                                        tL_document.mime_type = "audio/flac";
                                                                        break;
                                                                    case 4:
                                                                        str28 = "audio/opus";
                                                                        tL_document.mime_type = "audio/opus";
                                                                        break;
                                                                    case 5:
                                                                        tL_document.mime_type = "image/webp";
                                                                        str28 = "image/webp";
                                                                        break;
                                                                    default:
                                                                        String mimeTypeFromExtension = mimeTypeMap2.getMimeTypeFromExtension(str20);
                                                                        if (mimeTypeFromExtension == null) {
                                                                            tL_document.mime_type = "application/octet-stream";
                                                                            break;
                                                                        } else {
                                                                            tL_document.mime_type = mimeTypeFromExtension;
                                                                            str28 = mimeTypeFromExtension;
                                                                            break;
                                                                        }
                                                                }
                                                            } else {
                                                                tL_document.mime_type = "application/octet-stream";
                                                            }
                                                            if (!z3 && str28.equals("image/gif") && (fi7Var3 == null || fi7Var3.h1() == 0)) {
                                                                try {
                                                                    H = wz5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                } catch (Exception e17) {
                                                                    e = e17;
                                                                    z9 = z14;
                                                                }
                                                                if (H != null) {
                                                                    tL_documentAttributeFilename.file_name = "animation.gif";
                                                                    tL_document.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                                    z9 = z14;
                                                                    try {
                                                                        TLRPC.PhotoSize V = wz5.V(H, 90.0f, 90.0f, 55, z9);
                                                                        if (V != null) {
                                                                            tL_document.thumbs.add(V);
                                                                            tL_document.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        i12 = 1;
                                                                    } catch (Exception e18) {
                                                                        e = e18;
                                                                        i12 = 1;
                                                                        tk4.g(e, true);
                                                                        if (bitmap3 != null) {
                                                                        }
                                                                        if (tL_document.mime_type.equals("image/webp")) {
                                                                        }
                                                                        z8 = z9;
                                                                        str17 = str14;
                                                                        if (charSequence != null) {
                                                                        }
                                                                        hashMap = new HashMap();
                                                                        str18 = str12;
                                                                        if (str18 != null) {
                                                                        }
                                                                        if (z3) {
                                                                        }
                                                                        if (str16 != null) {
                                                                        }
                                                                        int i17222222 = 0;
                                                                        if (numArr != null) {
                                                                        }
                                                                        if (z8) {
                                                                        }
                                                                        k5Var2 = k5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document3222222 = tL_document;
                                                                        int i18222222 = i17222222;
                                                                        cn.g3(new Runnable() { // from class: toa
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                fi7 fi7Var4 = fi7.this;
                                                                                k5 k5Var4 = k5Var2;
                                                                                TLRPC.TL_document tL_document43 = tL_document3222222;
                                                                                String str282 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (fi7Var4 != null) {
                                                                                    eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                cqa f = cqa.f(tL_document43, null, str282, j, fi7Var, fi7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                f.H = storyItem;
                                                                                f.J = nx1Var;
                                                                                f.K = pnaVar;
                                                                                f.Q = j2;
                                                                                f.L = z4;
                                                                                f.S = j3;
                                                                                f.T = j4;
                                                                                f.V = uk7Var;
                                                                                f.k = i2;
                                                                                f.j = lz8Var;
                                                                                eqa.B(k5Var4.a).q0(f);
                                                                            }
                                                                        });
                                                                        return i18222222;
                                                                    }
                                                                    if (bitmap3 != null) {
                                                                        Bitmap bitmap5 = bitmap3;
                                                                        TLRPC.PhotoSize V2 = wz5.V(bitmap5, 132.0f, 132.0f, 55, z9);
                                                                        if (V2 != null) {
                                                                            tL_document.thumbs.add(V2);
                                                                            tL_document.flags |= i12;
                                                                        }
                                                                        bitmap5.recycle();
                                                                    }
                                                                    if (tL_document.mime_type.equals("image/webp") && fi7Var3 == null) {
                                                                        options = new BitmapFactory.Options();
                                                                        try {
                                                                            options.inJustDecodeBounds = true;
                                                                            BitmapFactory.decodeFile(str4, options);
                                                                        } catch (Exception e19) {
                                                                            tk4.g(e19, true);
                                                                        }
                                                                        i13 = options.outWidth;
                                                                        if (i13 != 0 && (i14 = options.outHeight) != 0 && i13 <= 800 && i14 <= 800) {
                                                                            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                                                                            str17 = str14;
                                                                            tL_documentAttributeSticker.alt = str17;
                                                                            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                                                                            tL_document.attributes.add(tL_documentAttributeSticker);
                                                                            TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                                                            tL_documentAttributeImageSize.w = options.outWidth;
                                                                            tL_documentAttributeImageSize.h = options.outHeight;
                                                                            tL_document.attributes.add(tL_documentAttributeImageSize);
                                                                            z8 = z9;
                                                                            X = wz5.X(null, wz5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
                                                                            if (X != null) {
                                                                                tL_document.thumbs.add(X);
                                                                                tL_document.flags |= 1;
                                                                            }
                                                                            final String charSequence2 = charSequence != null ? charSequence.toString() : str17;
                                                                            hashMap = new HashMap();
                                                                            str18 = str12;
                                                                            if (str18 != null) {
                                                                                hashMap.put("originalPath", str18);
                                                                            }
                                                                            if (z3 && tL_documentAttributeAudio == null) {
                                                                                hashMap.put("forceDocument", "1");
                                                                            }
                                                                            if (str16 != null) {
                                                                                str19 = str16;
                                                                                hashMap.put("parentObject", str19);
                                                                            } else {
                                                                                str19 = str16;
                                                                            }
                                                                            int i172222222 = 0;
                                                                            if (numArr != null) {
                                                                                Integer num3 = numArr[0];
                                                                                String str29 = tL_document.mime_type;
                                                                                if (str29 == null || !str29.toLowerCase().startsWith("image/webp")) {
                                                                                    String str30 = tL_document.mime_type;
                                                                                    if ((str30 == null || !(str30.toLowerCase().startsWith("image/") || tL_document.mime_type.toLowerCase().startsWith("video/mp4"))) && !fi7.y(tL_document)) {
                                                                                        i172222222 = 0;
                                                                                        if (tL_documentAttributeAudio != null) {
                                                                                            numArr[0] = 2;
                                                                                        } else {
                                                                                            numArr[0] = num;
                                                                                        }
                                                                                    } else {
                                                                                        i172222222 = 0;
                                                                                        numArr[0] = 1;
                                                                                    }
                                                                                    num2 = num3;
                                                                                    i10 = i172222222;
                                                                                } else {
                                                                                    numArr[0] = Integer.valueOf(i9);
                                                                                    num2 = num3;
                                                                                    i10 = 1;
                                                                                    i172222222 = 0;
                                                                                }
                                                                            } else {
                                                                                i10 = 0;
                                                                                num2 = num;
                                                                            }
                                                                            if (!z8 || jArr == null) {
                                                                                k5Var2 = k5Var;
                                                                                i11 = i;
                                                                            } else {
                                                                                if (numArr == null || num2 == null || num2 == numArr[i172222222] || lz8Var != null) {
                                                                                    k5Var2 = k5Var;
                                                                                    i11 = i;
                                                                                } else {
                                                                                    k5Var2 = k5Var;
                                                                                    i11 = i;
                                                                                    y(k5Var2, jArr[i172222222], i11);
                                                                                    jArr[i172222222] = Utilities.b.nextLong();
                                                                                }
                                                                                if (i10 == 0) {
                                                                                    hashMap.put("groupId", String.valueOf(jArr[i172222222]));
                                                                                    if (z) {
                                                                                        hashMap.put("final", "1");
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (j6 != 0) {
                                                                                hashMap.put("groupId", String.valueOf(j6));
                                                                            }
                                                                            final TLRPC.TL_document tL_document32222222 = tL_document;
                                                                            int i182222222 = i172222222;
                                                                            cn.g3(new Runnable() { // from class: toa
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    fi7 fi7Var4 = fi7.this;
                                                                                    k5 k5Var4 = k5Var2;
                                                                                    TLRPC.TL_document tL_document43 = tL_document32222222;
                                                                                    String str282 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str292 = str19;
                                                                                    if (fi7Var4 != null) {
                                                                                        eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                        return;
                                                                                    }
                                                                                    cqa f = cqa.f(tL_document43, null, str282, j, fi7Var, fi7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                                    f.H = storyItem;
                                                                                    f.J = nx1Var;
                                                                                    f.K = pnaVar;
                                                                                    f.Q = j2;
                                                                                    f.L = z4;
                                                                                    f.S = j3;
                                                                                    f.T = j4;
                                                                                    f.V = uk7Var;
                                                                                    f.k = i2;
                                                                                    f.j = lz8Var;
                                                                                    eqa.B(k5Var4.a).q0(f);
                                                                                }
                                                                            });
                                                                            return i182222222;
                                                                        }
                                                                    }
                                                                    z8 = z9;
                                                                }
                                                            }
                                                            z9 = z14;
                                                            i12 = 1;
                                                            if (bitmap3 != null) {
                                                            }
                                                            if (tL_document.mime_type.equals("image/webp")) {
                                                                options = new BitmapFactory.Options();
                                                                options.inJustDecodeBounds = true;
                                                                BitmapFactory.decodeFile(str4, options);
                                                                i13 = options.outWidth;
                                                                if (i13 != 0) {
                                                                    TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker2 = new TLRPC.TL_documentAttributeSticker();
                                                                    str17 = str14;
                                                                    tL_documentAttributeSticker2.alt = str17;
                                                                    tL_documentAttributeSticker2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                                                                    tL_document.attributes.add(tL_documentAttributeSticker2);
                                                                    TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize2 = new TLRPC.TL_documentAttributeImageSize();
                                                                    tL_documentAttributeImageSize2.w = options.outWidth;
                                                                    tL_documentAttributeImageSize2.h = options.outHeight;
                                                                    tL_document.attributes.add(tL_documentAttributeImageSize2);
                                                                    z8 = z9;
                                                                    X = wz5.X(null, wz5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
                                                                    if (X != null) {
                                                                    }
                                                                    if (charSequence != null) {
                                                                    }
                                                                    hashMap = new HashMap();
                                                                    str18 = str12;
                                                                    if (str18 != null) {
                                                                    }
                                                                    if (z3) {
                                                                        hashMap.put("forceDocument", "1");
                                                                    }
                                                                    if (str16 != null) {
                                                                    }
                                                                    int i1722222222 = 0;
                                                                    if (numArr != null) {
                                                                    }
                                                                    if (z8) {
                                                                    }
                                                                    k5Var2 = k5Var;
                                                                    i11 = i;
                                                                    if (j6 != 0) {
                                                                    }
                                                                    final TLRPC.TL_document tL_document322222222 = tL_document;
                                                                    int i1822222222 = i1722222222;
                                                                    cn.g3(new Runnable() { // from class: toa
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            fi7 fi7Var4 = fi7.this;
                                                                            k5 k5Var4 = k5Var2;
                                                                            TLRPC.TL_document tL_document43 = tL_document322222222;
                                                                            String str282 = str4;
                                                                            HashMap hashMap2 = hashMap;
                                                                            String str292 = str19;
                                                                            if (fi7Var4 != null) {
                                                                                eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                return;
                                                                            }
                                                                            cqa f = cqa.f(tL_document43, null, str282, j, fi7Var, fi7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                            f.H = storyItem;
                                                                            f.J = nx1Var;
                                                                            f.K = pnaVar;
                                                                            f.Q = j2;
                                                                            f.L = z4;
                                                                            f.S = j3;
                                                                            f.T = j4;
                                                                            f.V = uk7Var;
                                                                            f.k = i2;
                                                                            f.j = lz8Var;
                                                                            eqa.B(k5Var4.a).q0(f);
                                                                        }
                                                                    });
                                                                    return i1822222222;
                                                                }
                                                            }
                                                            z8 = z9;
                                                        } else {
                                                            z8 = z7;
                                                            str16 = str15;
                                                        }
                                                        str17 = str14;
                                                        if (charSequence != null) {
                                                        }
                                                        hashMap = new HashMap();
                                                        str18 = str12;
                                                        if (str18 != null) {
                                                        }
                                                        if (z3) {
                                                        }
                                                        if (str16 != null) {
                                                        }
                                                        int i17222222222 = 0;
                                                        if (numArr != null) {
                                                        }
                                                        if (z8) {
                                                        }
                                                        k5Var2 = k5Var;
                                                        i11 = i;
                                                        if (j6 != 0) {
                                                        }
                                                        final TLRPC.TL_document tL_document3222222222 = tL_document;
                                                        int i18222222222 = i17222222222;
                                                        cn.g3(new Runnable() { // from class: toa
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                fi7 fi7Var4 = fi7.this;
                                                                k5 k5Var4 = k5Var2;
                                                                TLRPC.TL_document tL_document43 = tL_document3222222222;
                                                                String str282 = str4;
                                                                HashMap hashMap2 = hashMap;
                                                                String str292 = str19;
                                                                if (fi7Var4 != null) {
                                                                    eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                    return;
                                                                }
                                                                cqa f = cqa.f(tL_document43, null, str282, j, fi7Var, fi7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                f.H = storyItem;
                                                                f.J = nx1Var;
                                                                f.K = pnaVar;
                                                                f.Q = j2;
                                                                f.L = z4;
                                                                f.S = j3;
                                                                f.T = j4;
                                                                f.V = uk7Var;
                                                                f.k = i2;
                                                                f.j = lz8Var;
                                                                eqa.B(k5Var4.a).q0(f);
                                                            }
                                                        });
                                                        return i18222222222;
                                                    }
                                                    if (tL_documentAttributeAudio != null) {
                                                        StringBuilder l = y50.l(str27, MediaStreamTrack.AUDIO_TRACK_KIND);
                                                        l.append(file2.length());
                                                        sb = l.toString();
                                                    } else {
                                                        StringBuilder l2 = y50.l(str27, "");
                                                        l2.append(file2.length());
                                                        sb = l2.toString();
                                                    }
                                                    str27 = sb;
                                                }
                                                z6 = false;
                                                if (lz8Var == null) {
                                                }
                                                if (z6) {
                                                }
                                                str12 = str27;
                                                num = 0;
                                                j6 = j8;
                                                obj3 = obj2;
                                                obj4 = obj;
                                                bitmap3 = bitmap2;
                                                z7 = B;
                                                i9 = -1;
                                                str13 = str7;
                                                str14 = "";
                                                mimeTypeMap2 = mimeTypeMap;
                                                obj5 = "mp3";
                                                str15 = null;
                                                tL_document = null;
                                                if (tL_document != null) {
                                                }
                                                str17 = str14;
                                                if (charSequence != null) {
                                                }
                                                hashMap = new HashMap();
                                                str18 = str12;
                                                if (str18 != null) {
                                                }
                                                if (z3) {
                                                }
                                                if (str16 != null) {
                                                }
                                                int i172222222222 = 0;
                                                if (numArr != null) {
                                                }
                                                if (z8) {
                                                }
                                                k5Var2 = k5Var;
                                                i11 = i;
                                                if (j6 != 0) {
                                                }
                                                final TLRPC.TL_document tL_document32222222222 = tL_document;
                                                int i182222222222 = i172222222222;
                                                cn.g3(new Runnable() { // from class: toa
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        fi7 fi7Var4 = fi7.this;
                                                        k5 k5Var4 = k5Var2;
                                                        TLRPC.TL_document tL_document43 = tL_document32222222222;
                                                        String str282 = str4;
                                                        HashMap hashMap2 = hashMap;
                                                        String str292 = str19;
                                                        if (fi7Var4 != null) {
                                                            eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                            return;
                                                        }
                                                        cqa f = cqa.f(tL_document43, null, str282, j, fi7Var, fi7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                        f.H = storyItem;
                                                        f.J = nx1Var;
                                                        f.K = pnaVar;
                                                        f.Q = j2;
                                                        f.L = z4;
                                                        f.S = j3;
                                                        f.T = j4;
                                                        f.V = uk7Var;
                                                        f.k = i2;
                                                        f.j = lz8Var;
                                                        eqa.B(k5Var4.a).q0(f);
                                                    }
                                                });
                                                return i182222222222;
                                            }
                                            str7 = name;
                                            obj = "flac";
                                            obj2 = "opus";
                                            file2 = file;
                                            a = y20.a(file2);
                                            if (a == null) {
                                                long j9 = a.b;
                                                if (j9 != j5) {
                                                    str8 = a.d;
                                                    str9 = a.c;
                                                    i7 = (int) (j9 / 1000);
                                                } else {
                                                    str8 = null;
                                                    str9 = null;
                                                    i7 = 0;
                                                }
                                                bitmap = a.o;
                                            } else {
                                                bitmap = null;
                                                str8 = null;
                                                str9 = null;
                                                i7 = 0;
                                            }
                                            bitmap2 = bitmap;
                                            str10 = str9;
                                            z5 = false;
                                            if (i7 != 0) {
                                            }
                                            if (str27 != null) {
                                            }
                                            z6 = false;
                                            if (lz8Var == null) {
                                            }
                                            if (z6) {
                                            }
                                            str12 = str27;
                                            num = 0;
                                            j6 = j8;
                                            obj3 = obj2;
                                            obj4 = obj;
                                            bitmap3 = bitmap2;
                                            z7 = B;
                                            i9 = -1;
                                            str13 = str7;
                                            str14 = "";
                                            mimeTypeMap2 = mimeTypeMap;
                                            obj5 = "mp3";
                                            str15 = null;
                                            tL_document = null;
                                            if (tL_document != null) {
                                            }
                                            str17 = str14;
                                            if (charSequence != null) {
                                            }
                                            hashMap = new HashMap();
                                            str18 = str12;
                                            if (str18 != null) {
                                            }
                                            if (z3) {
                                            }
                                            if (str16 != null) {
                                            }
                                            int i1722222222222 = 0;
                                            if (numArr != null) {
                                            }
                                            if (z8) {
                                            }
                                            k5Var2 = k5Var;
                                            i11 = i;
                                            if (j6 != 0) {
                                            }
                                            final TLRPC.TL_document tL_document322222222222 = tL_document;
                                            int i1822222222222 = i1722222222222;
                                            cn.g3(new Runnable() { // from class: toa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    fi7 fi7Var4 = fi7.this;
                                                    k5 k5Var4 = k5Var2;
                                                    TLRPC.TL_document tL_document43 = tL_document322222222222;
                                                    String str282 = str4;
                                                    HashMap hashMap2 = hashMap;
                                                    String str292 = str19;
                                                    if (fi7Var4 != null) {
                                                        eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                        return;
                                                    }
                                                    cqa f = cqa.f(tL_document43, null, str282, j, fi7Var, fi7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                    f.H = storyItem;
                                                    f.J = nx1Var;
                                                    f.K = pnaVar;
                                                    f.Q = j2;
                                                    f.L = z4;
                                                    f.S = j3;
                                                    f.T = j4;
                                                    f.V = uk7Var;
                                                    f.k = i2;
                                                    f.j = lz8Var;
                                                    eqa.B(k5Var4.a).q0(f);
                                                }
                                            });
                                            return i1822222222222;
                                        }
                                        str5 = str4.substring(lastIndexOf + i6);
                                    }
                                    str6 = str5;
                                    lowerCase = str6.toLowerCase();
                                    if (lowerCase.equals("mp3")) {
                                    }
                                    str7 = name;
                                    obj = "flac";
                                    obj2 = "opus";
                                    file2 = file;
                                    a = y20.a(file2);
                                    if (a == null) {
                                    }
                                    bitmap2 = bitmap;
                                    str10 = str9;
                                    z5 = false;
                                    if (i7 != 0) {
                                    }
                                    if (str27 != null) {
                                    }
                                    z6 = false;
                                    if (lz8Var == null) {
                                    }
                                    if (z6) {
                                    }
                                    str12 = str27;
                                    num = 0;
                                    j6 = j8;
                                    obj3 = obj2;
                                    obj4 = obj;
                                    bitmap3 = bitmap2;
                                    z7 = B;
                                    i9 = -1;
                                    str13 = str7;
                                    str14 = "";
                                    mimeTypeMap2 = mimeTypeMap;
                                    obj5 = "mp3";
                                    str15 = null;
                                    tL_document = null;
                                    if (tL_document != null) {
                                    }
                                    str17 = str14;
                                    if (charSequence != null) {
                                    }
                                    hashMap = new HashMap();
                                    str18 = str12;
                                    if (str18 != null) {
                                    }
                                    if (z3) {
                                    }
                                    if (str16 != null) {
                                    }
                                    int i17222222222222 = 0;
                                    if (numArr != null) {
                                    }
                                    if (z8) {
                                    }
                                    k5Var2 = k5Var;
                                    i11 = i;
                                    if (j6 != 0) {
                                    }
                                    final TLRPC.TL_document tL_document3222222222222 = tL_document;
                                    int i18222222222222 = i17222222222222;
                                    cn.g3(new Runnable() { // from class: toa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            fi7 fi7Var4 = fi7.this;
                                            k5 k5Var4 = k5Var2;
                                            TLRPC.TL_document tL_document43 = tL_document3222222222222;
                                            String str282 = str4;
                                            HashMap hashMap2 = hashMap;
                                            String str292 = str19;
                                            if (fi7Var4 != null) {
                                                eqa.B(k5Var4.a).s(fi7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                return;
                                            }
                                            cqa f = cqa.f(tL_document43, null, str282, j, fi7Var, fi7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                            f.H = storyItem;
                                            f.J = nx1Var;
                                            f.K = pnaVar;
                                            f.Q = j2;
                                            f.L = z4;
                                            f.S = j3;
                                            f.T = j4;
                                            f.V = uk7Var;
                                            f.k = i2;
                                            f.j = lz8Var;
                                            eqa.B(k5Var4.a).q0(f);
                                        }
                                    });
                                    return i18222222222222;
                                }
                            }
                        }
                    }
                }
                return i5;
            }
            return i3;
        }
        mimeTypeMap = singleton;
        i3 = 2;
        i4 = 1;
        j5 = 0;
        str4 = str26;
        str5 = null;
        i6 = i4;
        file = new File(str4);
        i5 = i6;
        if (file.exists()) {
        }
        return i5;
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final k5 k5Var, final nx1 nx1Var, final oo4 oo4Var, final fi7 fi7Var, final fi7 fi7Var2, final fi7 fi7Var3, final uk7 uk7Var, final lz8 lz8Var, final pna pnaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            return;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() == arrayList2.size()) {
            Utilities.e.b(new Runnable() { // from class: foa
                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    boolean z3;
                    String str3;
                    long j5;
                    int i3;
                    k5 k5Var2;
                    Uri uri;
                    long j6;
                    uk7 uk7Var2;
                    long j7;
                    int i4;
                    ArrayList arrayList7;
                    boolean z4;
                    long[] jArr = new long[1];
                    Integer[] numArr = new Integer[1];
                    long j8 = j;
                    boolean B = km3.B(j8);
                    ArrayList arrayList8 = arrayList;
                    String str4 = str;
                    lz8 lz8Var2 = lz8Var;
                    k5 k5Var3 = k5Var;
                    int i5 = i;
                    String str5 = str2;
                    fi7 fi7Var4 = fi7Var;
                    fi7 fi7Var5 = fi7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str6 = str5;
                    nx1 nx1Var2 = nx1Var;
                    ArrayList arrayList9 = arrayList4;
                    fi7 fi7Var6 = fi7Var3;
                    boolean z5 = z;
                    oo4 oo4Var2 = oo4Var;
                    pna pnaVar2 = pnaVar;
                    oo4 oo4Var3 = oo4Var2;
                    int i6 = i5;
                    long j9 = j2;
                    boolean z6 = z2;
                    String str7 = str4;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    uk7 uk7Var3 = uk7Var;
                    if (arrayList8 != null) {
                        int size = arrayList8.size();
                        int i7 = 0;
                        i2 = 0;
                        int i8 = 0;
                        z3 = true;
                        while (i7 < size) {
                            oo4 oo4Var4 = oo4Var3;
                            String str8 = i7 == 0 ? str7 : null;
                            boolean z7 = z6;
                            if (B || size <= 1 || i8 % 10 != 0 || lz8Var2 != null) {
                                uk7Var2 = uk7Var3;
                                j7 = j8;
                                i4 = i6;
                            } else {
                                uk7Var2 = uk7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i4 = i6;
                                    eqa.y(k5Var3, j13, i4);
                                } else {
                                    i4 = i6;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i8 = 0;
                            }
                            int i9 = i8 + 1;
                            long j14 = jArr[0];
                            if ((lz8Var2 == null && i9 == 10) || i7 == size - 1) {
                                arrayList7 = arrayList9;
                                z4 = true;
                            } else {
                                arrayList7 = arrayList9;
                                z4 = false;
                            }
                            String str9 = (String) arrayList8.get(i7);
                            uk7 uk7Var4 = uk7Var2;
                            String str10 = (String) arrayList2.get(i7);
                            int i10 = i9;
                            String str11 = str6;
                            ArrayList arrayList10 = i7 == 0 ? arrayList7 : null;
                            String str12 = str7;
                            boolean z8 = oo4Var4 == null;
                            long j15 = j10;
                            if (!z3) {
                                j10 = 0;
                            }
                            ArrayList arrayList11 = arrayList5;
                            int i11 = i7;
                            int i12 = size;
                            long j16 = j7;
                            ArrayList arrayList12 = arrayList8;
                            ArrayList arrayList13 = arrayList7;
                            int i13 = i4;
                            j8 = j16;
                            i2 = eqa.T(k5Var3, str9, str10, null, str11, j8, fi7Var4, fi7Var5, storyItem2, nx1Var2, arrayList10, fi7Var6, jArr, z4, str8, z5, i13, numArr, z8, pnaVar2, j10, z7, j11, j12, uk7Var4, lz8Var2, arrayList11 != null ? ((Integer) arrayList11.get(i7)).intValue() : -1);
                            k5 k5Var4 = k5Var3;
                            long j17 = jArr[0];
                            if (j14 != j17 || j17 == -1) {
                                i10 = 1;
                            }
                            if (i2 != 0 && z4 && lz8Var2 == null && j17 != 0) {
                                eqa.y(k5Var4, j17, i13);
                                jArr[0] = 0;
                                i10 = 0;
                            }
                            int i14 = i11 + 1;
                            i6 = i13;
                            k5Var3 = k5Var4;
                            str6 = str11;
                            uk7Var3 = uk7Var4;
                            z3 = false;
                            arrayList8 = arrayList12;
                            arrayList9 = arrayList13;
                            str7 = str12;
                            j10 = j15;
                            oo4Var3 = oo4Var4;
                            i7 = i14;
                            z6 = z7;
                            size = i12;
                            i8 = i10;
                        }
                    } else {
                        i2 = 0;
                        z3 = true;
                    }
                    boolean z9 = z6;
                    k5 k5Var5 = k5Var3;
                    ArrayList arrayList14 = arrayList8;
                    uk7 uk7Var5 = uk7Var3;
                    String str13 = str6;
                    ArrayList arrayList15 = arrayList9;
                    oo4 oo4Var5 = oo4Var3;
                    int i15 = i6;
                    String str14 = str7;
                    long j18 = j10;
                    ArrayList arrayList16 = arrayList3;
                    if (arrayList16 != null) {
                        jArr[0] = 0;
                        int size2 = arrayList16.size();
                        boolean z10 = z9;
                        int i16 = 0;
                        int i17 = 0;
                        while (i16 < arrayList16.size()) {
                            String str15 = (i16 == 0 && (arrayList14 == null || arrayList14.size() == 0)) ? str14 : null;
                            ArrayList arrayList17 = (i16 == 0 && (arrayList14 == null || arrayList14.size() == 0)) ? arrayList15 : null;
                            if (B || size2 <= 1 || i17 % 10 != 0 || lz8Var2 != null) {
                                str3 = str13;
                                j5 = j8;
                            } else {
                                str3 = str13;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    eqa.y(k5Var5, j19, i15);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i17 = 0;
                            }
                            int i18 = i17 + 1;
                            long j20 = jArr[0];
                            boolean z11 = (lz8Var2 == null && i18 == 10) || i16 == size2 + (-1);
                            Uri uri2 = (Uri) arrayList16.get(i16);
                            boolean z12 = oo4Var5 == null;
                            if (z3) {
                                i3 = size2;
                                k5Var2 = k5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                k5Var2 = k5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = 0;
                            }
                            ArrayList arrayList18 = arrayList16;
                            ArrayList arrayList19 = arrayList6;
                            int intValue = arrayList19 != null ? ((Integer) arrayList19.get(i16)).intValue() : -1;
                            int i19 = i16;
                            int i20 = i15;
                            int i21 = i18;
                            str13 = str3;
                            boolean z13 = z10;
                            int i22 = i3;
                            i2 = eqa.T(k5Var2, null, null, uri, str13, j8, fi7Var4, fi7Var5, storyItem2, nx1Var2, arrayList17, fi7Var6, jArr, z11, str15, z5, i20, numArr, z12, pnaVar2, j6, z13, j11, j12, uk7Var5, lz8Var2, intValue);
                            i15 = i20;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i21 = 1;
                            }
                            if (i2 == 0 || !z11 || lz8Var2 != null || j21 == 0) {
                                i17 = i21;
                            } else {
                                eqa.y(k5Var2, j21, i15);
                                jArr[0] = 0;
                                i17 = 0;
                            }
                            i16 = i19 + 1;
                            k5Var5 = k5Var2;
                            z10 = z13;
                            z3 = false;
                            size2 = i22;
                            arrayList16 = arrayList18;
                        }
                    }
                    k5 k5Var6 = k5Var5;
                    int i23 = i2;
                    if (oo4Var5 != null) {
                        ((w26) oo4Var5.b).h();
                    }
                    if (i23 != 0) {
                        cn.g3(new ds7(i23, k5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, fi7 fi7Var, fi7 fi7Var2, boolean z, int i) {
        k5 k5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            k5Var2 = k5Var;
            ArrayList Z = x57.e0(k5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            k5Var2 = k5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        U(i, j, 0L, 0L, 0L, k5Var2, null, null, fi7Var, fi7Var2, null, null, null, null, charSequence2 != null ? charSequence2.toString() : null, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final k5 k5Var, final ArrayList arrayList, final long j, final fi7 fi7Var, final fi7 fi7Var2, final TL_stories.StoryItem storyItem, final nx1 nx1Var, final boolean z, boolean z2, final fi7 fi7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final oo4 oo4Var, final pna pnaVar, final long j2, final boolean z5, final long j3, final long j4, final uk7 uk7Var, final lz8 lz8Var, final boolean z6) {
        final boolean z7;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z7 = z2;
                break;
            } else {
                if (((dqa) arrayList.get(i3)).h > 0) {
                    z7 = false;
                    break;
                }
                i3++;
            }
        }
        final long j5 = lz8Var != null ? lz8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() { // from class: kpa
            @Override // java.lang.Runnable
            public final void run() {
                eqa.J(arrayList, j, z, z7, z8, k5Var, j5, fi7Var3, tL_inputPollAnswer, fi7Var, fi7Var2, z3, i, i2, storyItem, nx1Var, pnaVar, j2, z5, j3, j4, uk7Var, lz8Var, z6, oo4Var, z4);
            }
        });
    }

    public static void X(k5 k5Var, Uri uri, long j, fi7 fi7Var, fi7 fi7Var2, oo4 oo4Var, fi7 fi7Var3, boolean z, int i, pna pnaVar) {
        Y(k5Var, null, null, uri, j, fi7Var, fi7Var2, null, null, null, oo4Var, 0, fi7Var3, null, z, i, false, null, pnaVar, 0L, 0L, 0L, null);
    }

    public static void Y(k5 k5Var, String str, String str2, Uri uri, long j, fi7 fi7Var, fi7 fi7Var2, nx1 nx1Var, ArrayList arrayList, ArrayList arrayList2, oo4 oo4Var, int i, fi7 fi7Var3, n0d n0dVar, boolean z, int i2, boolean z2, CharSequence charSequence, pna pnaVar, long j2, long j3, long j4, uk7 uk7Var) {
        dqa dqaVar = new dqa();
        dqaVar.c = str;
        dqaVar.e = str2;
        dqaVar.a = uri;
        if (charSequence != null) {
            dqaVar.d = charSequence.toString();
        }
        dqaVar.i = arrayList;
        dqaVar.h = i;
        if (arrayList2 != null) {
            dqaVar.j = new ArrayList(arrayList2);
        }
        dqaVar.k = n0dVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(dqaVar);
        W(k5Var, arrayList3, j, fi7Var, fi7Var2, null, nx1Var, z2, false, fi7Var3, null, z, i2, 0, false, oo4Var, pnaVar, j2, false, j3, j4, uk7Var, null, false);
    }

    public static void Z(k5 k5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        et7.a0(k5Var.a).a.b(new una(charSequence, k5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, nx1 nx1Var, fi7 fi7Var, fi7 fi7Var2, fi7 fi7Var3, uk7 uk7Var, pna pnaVar, n0d n0dVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str == null || str.length() == 0) {
            return;
        }
        new Thread(new uoa(i, i2, j, j2, j3, j4, k5Var, nx1Var, fi7Var3, fi7Var, fi7Var2, uk7Var, pnaVar, n0dVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (co coVar : (co[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), co.class)) {
                if (coVar.fromEmojiKeyboard) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void i(TL_iv.RichText richText) {
        if (richText != null) {
            richText.parentRichText = null;
            TL_iv.RichText richText2 = richText.text;
            if (richText2 != null) {
                i(richText2);
            }
            ArrayList<TL_iv.RichText> arrayList = richText.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_iv.RichText richText3 = arrayList.get(i);
                    i++;
                    i(richText3);
                }
            }
        }
    }

    public static void j(TL_iv.PageBlock pageBlock, IdentityHashMap identityHashMap) {
        if (pageBlock == null || identityHashMap.put(pageBlock, Boolean.TRUE) != null) {
            return;
        }
        for (Field field : pageBlock.getClass().getFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                try {
                    Object obj = field.get(pageBlock);
                    if (obj instanceof TL_iv.RichText) {
                        i((TL_iv.RichText) obj);
                    } else if (obj instanceof TL_iv.PageBlock) {
                        j((TL_iv.PageBlock) obj, identityHashMap);
                    } else if (obj instanceof TL_iv.PageCaption) {
                        i(((TL_iv.PageCaption) obj).text);
                        i(((TL_iv.PageCaption) obj).credit);
                    } else if (obj instanceof List) {
                        for (Object obj2 : (List) obj) {
                            if (obj2 instanceof TL_iv.PageBlock) {
                                j((TL_iv.PageBlock) obj2, identityHashMap);
                            } else if (obj2 instanceof TL_iv.RichText) {
                                i((TL_iv.RichText) obj2);
                            } else if ((obj2 instanceof TL_iv.PageListItem) || (obj2 instanceof TL_iv.PageListOrderedItem)) {
                                for (Field field2 : obj2.getClass().getFields()) {
                                    if (!Modifier.isStatic(field2.getModifiers())) {
                                        try {
                                            Object obj3 = field2.get(obj2);
                                            if (obj3 instanceof TL_iv.RichText) {
                                                i((TL_iv.RichText) obj3);
                                            } else if (obj3 instanceof List) {
                                                for (Object obj4 : (List) obj3) {
                                                    if (obj4 instanceof TL_iv.PageBlock) {
                                                        j((TL_iv.PageBlock) obj4, identityHashMap);
                                                    }
                                                }
                                            }
                                        } catch (IllegalAccessException unused) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (IllegalAccessException unused2) {
                }
            }
        }
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) arrayList.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                    tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                    tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                    tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(documentAttribute);
                }
            }
        }
        return arrayList2;
    }

    public static TL_iv.TL_inputRichMessage l0(ArrayList arrayList, TL_iv.RichMessage richMessage) {
        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
        if (richMessage != null) {
            tL_inputRichMessage.rtl = richMessage.rtl;
            tL_inputRichMessage.blocks = new ArrayList<>(richMessage.blocks.size());
            for (int i = 0; i < richMessage.blocks.size(); i++) {
                tL_inputRichMessage.blocks.add(x0(richMessage.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputRichMessage.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = richMessage.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo2.id;
                    tL_inputPhoto.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    tL_inputPhoto.file_reference = bArr;
                    tL_inputRichMessage.photos.add(tL_inputPhoto);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = richMessage.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                tL_inputRichMessage.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = richMessage.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    tL_inputDocument.file_reference = bArr2;
                    tL_inputRichMessage.documents.add(tL_inputDocument);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputRichMessage.flags |= 16;
                tL_inputRichMessage.users.addAll(arrayList);
            }
        }
        return tL_inputRichMessage;
    }

    public static void m(long j, long j2, File file, File file2) {
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file2).getChannel();
            try {
                channel.position(j);
                ByteBuffer allocate = ByteBuffer.allocate(262144);
                while (j2 > 0) {
                    allocate.clear();
                    allocate.limit((int) Math.min(allocate.capacity(), j2));
                    int read = channel.read(allocate);
                    if (read <= 0) {
                        break;
                    }
                    allocate.flip();
                    channel2.write(allocate);
                    j2 -= read;
                }
                channel2.force(true);
                channel2.close();
                channel.close();
            } finally {
            }
        } catch (Throwable th) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static n0d n(long j, String str) {
        long b;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (!g41.a) {
                return null;
            }
            tk4.b("video hasn't avc1 atom");
            return null;
        }
        long length = new File(str).length();
        int B = MediaController.B(str);
        if (B == -1) {
            B = iArr[3];
        }
        float f = iArr[4];
        long j2 = iArr[5];
        int i = iArr[7];
        n0d n0dVar = new n0d();
        n0dVar.a = -1L;
        n0dVar.b = -1L;
        n0dVar.m = B;
        n0dVar.o = str;
        n0dVar.p = j;
        n0dVar.n = i;
        n0dVar.r = (long) Math.ceil(f);
        boolean z = true;
        int i2 = iArr[1];
        n0dVar.h = i2;
        n0dVar.k = i2;
        int i3 = iArr[2];
        n0dVar.i = i3;
        n0dVar.l = i3;
        n0dVar.g = iArr[8];
        n0dVar.w = (long) (f * 1000.0f);
        float max = Math.max(i2, i3);
        float f2 = 1280.0f;
        int i4 = max > 1280.0f ? 4 : max > 854.0f ? 3 : max > 640.0f ? 2 : 1;
        ix3 q = ix3.q(hwc.w0);
        int e = a.e();
        int round = Math.round((e == 1 ? q.p().h : e == 2 ? q.o().h : q.n().h) / (100.0f / i4));
        if (round > i4) {
            round = i4;
        }
        if (new File(str).length() < 1048576000) {
            if (round != i4 || Math.max(n0dVar.h, n0dVar.i) > 1280) {
                if (round == 1) {
                    f2 = 432.0f;
                } else if (round == 2) {
                    f2 = 640.0f;
                } else if (round == 3) {
                    f2 = 848.0f;
                }
                int i5 = n0dVar.h;
                int i6 = n0dVar.i;
                float f3 = f2 / (i5 > i6 ? i5 : i6);
                n0dVar.k = Math.round((i5 * f3) / 2.0f) << 1;
                n0dVar.l = Math.round((n0dVar.i * f3) / 2.0f) << 1;
            } else {
                z = false;
            }
            B = MediaController.O(n0dVar.i, n0dVar.h, B, n0dVar.l, n0dVar.k);
        } else {
            z = false;
        }
        if (z) {
            n0dVar.m = B;
            b = (long) yz6.b(f / 1000.0f, MediaController.q(n0dVar.k, n0dVar.l, B, false), 8.0f, j2);
            n0dVar.q = b;
        } else {
            n0dVar.k = n0dVar.h;
            n0dVar.l = n0dVar.i;
            n0dVar.m = B;
            n0dVar.q = length;
            b = length;
        }
        if (b == 0) {
            n0dVar.q = 1L;
        }
        return n0dVar;
    }

    public static Bitmap q(int i, String str) {
        float f = i == 2 ? 1920.0f : i == 3 ? 96.0f : 512.0f;
        Bitmap r = r(str, 0L, null, false);
        if (r != null) {
            int width = r.getWidth();
            int height = r.getHeight();
            float f2 = width;
            if (f2 > f || height > f) {
                float max = Math.max(width, height) / f;
                return Bitmap.createScaledBitmap(r, (int) (f2 / max), (int) (height / max), true);
            }
        }
        return r;
    }

    public static Bitmap r(String str, long j, int[] iArr, boolean z) {
        if (z) {
            ho hoVar = new ho(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = hoVar.q(j, z);
            if (iArr != null) {
                iArr[0] = hoVar.d[2];
            }
            hoVar.u();
            return q == null ? r(str, j, iArr, false) : q;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        Bitmap bitmap = null;
        try {
            mediaMetadataRetriever.setDataSource(str);
            bitmap = mediaMetadataRetriever.getFrameAtTime(j, 1);
            if (bitmap == null) {
                bitmap = mediaMetadataRetriever.getFrameAtTime(j, 3);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused2) {
            }
            throw th;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable unused3) {
        }
        return bitmap;
    }

    public static void v(k5 k5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = ok4.y(tL_photo.sizes, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoStrippedSize) || (y instanceof TLRPC.TL_photoPathSize)) {
                z3 = true;
            } else {
                ok4.I(k5Var.a);
                z3 = ok4.M(y, null, true, true).exists();
            }
            TLRPC.PhotoSize y2 = ok4.y(tL_photo.sizes, cn.b1(z2), false, null, false);
            ok4.I(k5Var.a);
            boolean exists = ok4.M(y2, null, false, true).exists();
            if (z3 && exists) {
                return;
            }
            Bitmap H = wz5.H(str, uri, cn.b1(false), cn.b1(false), true);
            if (H == null) {
                H = wz5.H(str, uri, 800.0f, 800.0f, true);
            }
            Bitmap bitmap = H;
            if (!exists && (X2 = wz5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, cn.b1(false), cn.b1(false), 80, false, 101, 101, false)) != y2) {
                tL_photo.sizes.add(0, X2);
            }
            if (!z3 && (X = wz5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                tL_photo.sizes.add(0, X);
            }
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((fi7.W4(tL_document) || fi7.Y3(tL_document)) && fi7.i3(tL_document)) {
                ArrayList<TLRPC.PhotoSize> arrayList = tL_document.thumbs;
                int i = j38.q5;
                TLRPC.PhotoSize y3 = ok4.y(arrayList, j38.q5, false, null, false);
                if ((y3 instanceof TLRPC.TL_photoStrippedSize) || (y3 instanceof TLRPC.TL_photoPathSize)) {
                    return;
                }
                ok4.I(k5Var.a);
                if (ok4.M(y3, null, true, true).exists()) {
                    return;
                }
                Bitmap r = r(str, j, null, false);
                if (r == null) {
                    r = q(1, str);
                }
                Bitmap bitmap2 = r;
                if (z) {
                    i = 90;
                }
                ArrayList<TLRPC.PhotoSize> arrayList2 = tL_document.thumbs;
                float f = i;
                int i2 = i > 90 ? 80 : 55;
                ThreadLocal threadLocal = wz5.I;
                arrayList2.set(0, wz5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i2, false, 0, 0, true));
            }
        }
    }

    public static void w(String str, TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo, n0d n0dVar) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            mediaMetadataRetriever.setDataSource(str);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
            if (extractMetadata != null) {
                tL_documentAttributeVideo.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                tL_documentAttributeVideo.h = Integer.parseInt(extractMetadata2);
            }
            if (mediaMetadataRetriever.extractMetadata(9) != null) {
                tL_documentAttributeVideo.duration = Long.parseLong(r3) / 1000.0d;
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata3 != null) {
                int intValue = Utilities.z(extractMetadata3).intValue();
                if (n0dVar == null && (intValue == 90 || intValue == 270)) {
                    int i = tL_documentAttributeVideo.w;
                    tL_documentAttributeVideo.w = tL_documentAttributeVideo.h;
                    tL_documentAttributeVideo.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            tk4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    tL_documentAttributeVideo.duration = create.getDuration() / 1000.0d;
                    tL_documentAttributeVideo.w = create.getVideoWidth();
                    tL_documentAttributeVideo.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                tk4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    tk4.g(e6, true);
                }
            }
            throw th;
        }
    }

    public static boolean w0(Uri uri, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str != null) {
            try {
                BitmapFactory.decodeFile(str, options);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else {
            try {
                InputStream openInputStream = a.b.getContentResolver().openInputStream(uri);
                try {
                    BitmapFactory.decodeStream(openInputStream, null, options);
                    if (openInputStream != null) {
                        openInputStream.close();
                    }
                } finally {
                }
            } catch (Exception unused) {
            }
        }
        return options.outWidth < 800 && options.outHeight < 800;
    }

    public static TL_iv.PageBlock x0(TL_iv.PageBlock pageBlock) {
        TLRPC.InputGeoPoint inputGeoPoint;
        if (!(pageBlock instanceof TL_iv.pageBlockMap)) {
            return pageBlock;
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
        TL_iv.inputPageBlockMap inputpageblockmap = new TL_iv.inputPageBlockMap();
        TLRPC.GeoPoint geoPoint = pageblockmap.geo;
        if (geoPoint instanceof TLRPC.TL_geoPoint) {
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            tL_inputGeoPoint.lat = geoPoint.lat;
            tL_inputGeoPoint._long = geoPoint._long;
            int i = geoPoint.accuracy_radius;
            if (i != 0) {
                tL_inputGeoPoint.flags |= 1;
                tL_inputGeoPoint.accuracy_radius = i;
            }
            inputGeoPoint = tL_inputGeoPoint;
        } else {
            inputGeoPoint = new TLRPC.TL_inputGeoPointEmpty();
        }
        inputpageblockmap.geo = inputGeoPoint;
        inputpageblockmap.zoom = pageblockmap.zoom;
        inputpageblockmap.w = pageblockmap.w;
        inputpageblockmap.h = pageblockmap.h;
        inputpageblockmap.caption = pageblockmap.caption;
        return inputpageblockmap;
    }

    public static void y(k5 k5Var, long j, int i) {
        cn.g3(new i12((Object) k5Var, j, i, (byte) 5));
    }

    public final vpa A(long j) {
        return (vpa) this.H.f(j);
    }

    public final Boolean E(fi7 fi7Var, TLRPC.TodoItem todoItem) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(fi7.E0(fi7Var.k)), Integer.valueOf(fi7Var.i1()), Integer.valueOf(todoItem.id))));
    }

    public final long H(long j) {
        return ((Long) this.x.g(j, 0L)).longValue();
    }

    public final boolean I(int i) {
        return this.c.indexOfKey(i) >= 0 || this.d.indexOfKey(i) >= 0;
    }

    public final void K(qpa qpaVar) {
        L(qpaVar, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    /* JADX WARN: Type inference failed for: r0v13, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v17, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v25, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    public final void L(qpa qpaVar, int i) {
        TLRPC.InputEncryptedFile inputEncryptedFile;
        TLRPC.InputFile inputFile;
        String str;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputPeer inputPeer;
        TLRPC.InputMedia inputMedia2;
        fi7 fi7Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.PhotoSize photoSize2;
        int i2;
        TLRPC.InputMedia inputMedia3;
        TLRPC.InputPeer inputPeer2;
        n0d n0dVar;
        TLRPC.InputMedia d;
        TLRPC.PhotoSize photoSize3;
        eqa eqaVar = this;
        qpa qpaVar2 = qpaVar;
        byte b = qpaVar2.e;
        boolean z = true;
        if (b == 0) {
            String str2 = qpaVar2.l;
            if (str2 != null) {
                eqaVar.d0(str2, qpaVar2);
                wz5.z().I(eqaVar.currentAccount, qpaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = qpaVar2.c;
            int i3 = eqaVar.currentAccount;
            if (tLMethod != null) {
                ok4.I(i3);
                String file = ok4.L(qpaVar2.g).toString();
                eqaVar.d0(file, qpaVar2);
                eqaVar.getFileLoader().k0(false, 16777216, file, true);
                eqaVar.g0(qpaVar2.m);
                return;
            }
            ok4.I(i3);
            String file2 = ok4.L(qpaVar2.g).toString();
            if (qpaVar2.d != null && (photoSize3 = qpaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    ok4.I(eqaVar.currentAccount);
                    file2 = ok4.M(qpaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    eqaVar.d0(ok4.t(null, qpaVar2.g), qpaVar2);
                    eqaVar.getFileLoader().Y(xz5.f(qpaVar2.g, qpaVar2.h), qpaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            eqaVar.d0(file2, qpaVar2);
            eqaVar.getFileLoader().k0(true, 16777216, file2, true);
            eqaVar.g0(qpaVar2.m);
            return;
        }
        if (b == 1) {
            n0d n0dVar2 = qpaVar2.o;
            if (n0dVar2 != null && n0dVar2.b() && qpaVar2.p) {
                fi7 fi7Var2 = qpaVar2.m;
                String str3 = fi7Var2.k.attachPath;
                TLRPC.Document I0 = fi7Var2.I0();
                if (str3 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ok4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    sb.append(qpaVar2.o.O ? "webm" : "mp4");
                    str3 = sb.toString();
                }
                eqaVar.d0(str3, qpaVar2);
                qpaVar2.o.getClass();
                MediaController.x().e0(qpaVar2.m, false, true, false);
                eqaVar.g0(qpaVar2.m);
                return;
            }
            n0d n0dVar3 = qpaVar2.o;
            if (n0dVar3 != null) {
                TLRPC.InputFile inputFile2 = n0dVar3.x;
                i2 = 4;
                if (inputFile2 != null) {
                    TLMethod tLMethod2 = qpaVar2.c;
                    (tLMethod2 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod2).media : tLMethod2 instanceof TLMethod_ephemeral_sendMessage ? ((TLMethod_ephemeral_sendMessage) tLMethod2).media : tLMethod2 instanceof TLMethod_messages_addPollAnswer ? ((TLMethod_messages_addPollAnswer) tLMethod2).answer.input_media : ((TLMethod_messages_editMessage) tLMethod2).media).file = inputFile2;
                    n0dVar3.x = null;
                } else if (n0dVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) qpaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = n0dVar3.q;
                    decryptedMessageMedia.key = n0dVar3.z;
                    decryptedMessageMedia.iv = n0dVar3.A;
                    bga secretChatHelper = eqaVar.getSecretChatHelper();
                    fi7 fi7Var3 = qpaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, fi7Var3.k, qpaVar2.n, qpaVar2.o.y, qpaVar2.f, fi7Var3);
                    qpaVar2.o.y = null;
                    return;
                }
            } else {
                i2 = 4;
            }
            TLMethod tLMethod3 = qpaVar2.c;
            if (tLMethod3 == null) {
                fi7 fi7Var4 = qpaVar2.m;
                String str4 = fi7Var4.k.attachPath;
                TLRPC.Document I02 = fi7Var4.I0();
                if (str4 == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(ok4.B(i2));
                    sb2.append("/");
                    str4 = yz6.p(sb2, I02.id, ".mp4");
                }
                if (qpaVar2.d != null && I02.dc_id != 0) {
                    File file4 = new File(str4);
                    if (!file4.exists()) {
                        ok4 fileLoader = eqaVar.getFileLoader();
                        TLRPC.Message message = qpaVar2.m.k;
                        fileLoader.getClass();
                        file4 = ok4.P(message, false, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message2 = qpaVar2.m.k;
                            String absolutePath = file4.getAbsolutePath();
                            message2.attachPath = absolutePath;
                            qpaVar2.m.y0 = true;
                            str4 = absolutePath;
                        }
                    }
                    if (file4 == null || (!file4.exists() && qpaVar2.m.I0() != null)) {
                        ok4 fileLoader2 = eqaVar.getFileLoader();
                        TLRPC.Document I03 = qpaVar2.m.I0();
                        fileLoader2.getClass();
                        file4 = ok4.M(I03, null, false, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message3 = qpaVar2.m.k;
                            String absolutePath2 = file4.getAbsolutePath();
                            message3.attachPath = absolutePath2;
                            qpaVar2.m.y0 = true;
                            str4 = absolutePath2;
                        }
                    }
                    if (file4 == null || (!file4.exists() && qpaVar2.m.I0() != null)) {
                        ok4 fileLoader3 = eqaVar.getFileLoader();
                        TLRPC.Document I04 = qpaVar2.m.I0();
                        fileLoader3.getClass();
                        file4 = ok4.M(I04, null, true, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message4 = qpaVar2.m.k;
                            String absolutePath3 = file4.getAbsolutePath();
                            message4.attachPath = absolutePath3;
                            qpaVar2.m.y0 = true;
                            str4 = absolutePath3;
                        }
                    }
                    if (file4 == null || !file4.exists()) {
                        eqaVar.d0(ok4.t(null, I02), qpaVar2);
                        eqaVar.getFileLoader().a0(I02, qpaVar2.K, 3, 0);
                        return;
                    }
                }
                String str5 = str4;
                eqaVar.d0(str5, qpaVar2);
                n0d n0dVar4 = qpaVar2.m.r0;
                if (n0dVar4 != null) {
                    if (!n0dVar4.P) {
                        if (n0dVar4.b()) {
                            eqaVar.getFileLoader().j0(str5, true, false, I02.size, 33554432, false);
                        }
                    }
                    eqaVar.g0(qpaVar2.m);
                    return;
                }
                eqaVar.getFileLoader().k0(true, 33554432, str5, false);
                eqaVar.g0(qpaVar2.m);
                return;
            }
            if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                inputMedia3 = tL_messages_sendMedia.media;
                inputPeer2 = tL_messages_sendMedia.peer;
            } else if (tLMethod3 instanceof TLMethod_ephemeral_sendMessage) {
                TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod3;
                inputMedia3 = tLMethod_ephemeral_sendMessage.media;
                inputPeer2 = tLMethod_ephemeral_sendMessage.peer;
            } else if (tLMethod3 instanceof TLMethod_messages_addPollAnswer) {
                TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer = (TLMethod_messages_addPollAnswer) tLMethod3;
                inputMedia3 = tLMethod_messages_addPollAnswer.answer.input_media;
                inputPeer2 = tLMethod_messages_addPollAnswer.peer;
            } else {
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) tLMethod3;
                inputMedia3 = tLMethod_messages_editMessage.media;
                inputPeer2 = tLMethod_messages_editMessage.peer;
            }
            if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia3;
                if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                    inputMedia3 = tL_inputMediaPaidMedia.extended_media.get(0);
                }
            }
            if ((inputMedia3 instanceof TLRPC.TL_inputMediaPoll) && (d = jy8.d((TLRPC.TL_inputMediaPoll) inputMedia3)) != null) {
                inputMedia3 = d;
            }
            TLRPC.InputFile inputFile3 = inputMedia3.file;
            if (inputFile3 == null && !(inputMedia3 instanceof TLRPC.TL_inputMediaDocument) && qpaVar2.p) {
                fi7 fi7Var5 = qpaVar2.m;
                String str6 = fi7Var5.k.attachPath;
                TLRPC.Document I05 = fi7Var5.I0();
                TLRPC.TL_document tL_document = qpaVar2.m.E1;
                if (tL_document != null) {
                    I05 = tL_document;
                }
                if (str6 == null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(ok4.B(i2));
                    sb3.append("/");
                    str6 = yz6.p(sb3, I05.id, ".mp4");
                }
                String str7 = str6;
                eqaVar.d0(str7, qpaVar2);
                n0d n0dVar5 = qpaVar2.m.r0;
                if (n0dVar5 != null) {
                    if (!n0dVar5.P) {
                        if (n0dVar5.b()) {
                            eqaVar.getFileLoader().j0(str7, false, false, I05.size, 33554432, false);
                        }
                    }
                    eqaVar.g0(qpaVar2.m);
                    return;
                }
                eqaVar.getFileLoader().k0(false, 33554432, str7, false);
                eqaVar.g0(qpaVar2.m);
                return;
            }
            TLRPC.InputPhoto inputPhoto = inputMedia3.video_cover;
            if (inputPhoto == null && qpaVar2.j == null && qpaVar2.i != null && qpaVar2.q) {
                String str8 = ok4.B(i2) + "/" + qpaVar2.i.location.volume_id + "_" + qpaVar2.i.location.local_id + ".jpg";
                eqaVar.d0(str8, qpaVar2);
                eqaVar.getFileLoader().k0(false, 16777216, str8, true);
                eqaVar.g0(qpaVar2.m);
                return;
            }
            if (qpaVar2.k && (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputFile3 != null && qpaVar2.j != null) {
                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                tLMethod_messages_uploadMedia.peer = inputPeer2;
                inputMedia3.flags &= -65;
                inputMedia3.video_cover = null;
                tLMethod_messages_uploadMedia.media = inputMedia3;
                eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia, new sq3(eqaVar, qpaVar2, inputMedia3.spoiler, inputMedia3.ttl_seconds));
                return;
            }
            if (inputPhoto == null && qpaVar2.j != null && qpaVar2.q) {
                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia2 = new TLMethod_messages_uploadMedia();
                tLMethod_messages_uploadMedia2.peer = inputPeer2;
                TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                tL_inputMediaUploadedPhoto.file = qpaVar2.j;
                tLMethod_messages_uploadMedia2.media = tL_inputMediaUploadedPhoto;
                eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia2, new soa(eqaVar, inputMedia3, qpaVar2, z ? 1 : 0));
                return;
            }
            fi7 fi7Var6 = qpaVar2.m;
            String str9 = ok4.B(i2) + "/" + qpaVar2.g.location.volume_id + "_" + qpaVar2.g.location.local_id + "." + ((fi7Var6 == null || (n0dVar = fi7Var6.r0) == null || !n0dVar.O) ? "jpg" : "webp");
            eqaVar.d0(str9, qpaVar2);
            eqaVar.getFileLoader().k0(false, 16777216, str9, true);
            eqaVar.g0(qpaVar2.m);
            return;
        }
        if (b == 2) {
            String str10 = qpaVar2.l;
            if (str10 != null) {
                eqaVar.d0(str10, qpaVar2);
                wz5.z().I(eqaVar.currentAccount, qpaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod4 = qpaVar2.c;
            if (tLMethod4 != null) {
                TLRPC.InputMedia inputMedia4 = tLMethod4 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod4).media : tLMethod4 instanceof TLMethod_ephemeral_sendMessage ? ((TLMethod_ephemeral_sendMessage) tLMethod4).media : tLMethod4 instanceof TLMethod_messages_addPollAnswer ? ((TLMethod_messages_addPollAnswer) tLMethod4).answer.input_media : ((TLMethod_messages_editMessage) tLMethod4).media;
                if (inputMedia4.file == null) {
                    String str11 = qpaVar2.m.k.attachPath;
                    eqaVar.d0(str11, qpaVar2);
                    eqaVar.getFileLoader().k0(qpaVar2.c == null, 67108864, str11, false);
                    eqaVar.g0(qpaVar2.m);
                    return;
                }
                if (inputMedia4.thumb != null || (photoSize2 = qpaVar2.g) == null || (photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    return;
                }
                String str12 = ok4.B(4) + "/" + qpaVar2.g.location.volume_id + "_" + qpaVar2.g.location.local_id + ".jpg";
                eqaVar.d0(str12, qpaVar2);
                eqaVar.getFileLoader().k0(false, 16777216, str12, true);
                eqaVar.g0(qpaVar2.m);
                return;
            }
            fi7 fi7Var7 = qpaVar2.m;
            String str13 = fi7Var7.k.attachPath;
            TLRPC.Document I06 = fi7Var7.I0();
            if (qpaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str13);
                if (!file5.exists()) {
                    ok4 fileLoader4 = eqaVar.getFileLoader();
                    TLRPC.Message message5 = qpaVar2.m.k;
                    fileLoader4.getClass();
                    file5 = ok4.P(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = qpaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        qpaVar2.m.y0 = true;
                        str13 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && qpaVar2.m.I0() != null)) {
                    ok4 fileLoader5 = eqaVar.getFileLoader();
                    TLRPC.Document I07 = qpaVar2.m.I0();
                    fileLoader5.getClass();
                    file5 = ok4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = qpaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        qpaVar2.m.y0 = true;
                        str13 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && qpaVar2.m.I0() != null)) {
                    ok4 fileLoader6 = eqaVar.getFileLoader();
                    TLRPC.Document I08 = qpaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = ok4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = qpaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        qpaVar2.m.y0 = true;
                        str13 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    eqaVar.d0(ok4.t(null, I06), qpaVar2);
                    eqaVar.getFileLoader().a0(I06, qpaVar2.K, 3, 0);
                    return;
                }
            }
            eqaVar.d0(str13, qpaVar2);
            eqaVar.getFileLoader().k0(true, 67108864, str13, false);
            eqaVar.g0(qpaVar2.m);
            return;
        }
        if (b == 3) {
            String str14 = qpaVar2.m.k.attachPath;
            eqaVar.d0(str14, qpaVar2);
            eqaVar.getFileLoader().k0(qpaVar2.c == null, ConnectionsManager.FileTypeAudio, str14, true);
            eqaVar.g0(qpaVar2.m);
            return;
        }
        if (b != 4) {
            if (b == 5) {
                String str15 = "stickerset_" + qpaVar2.m.i1();
                TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                tLMethod_messages_getStickerSet.stickerset = (TLRPC.InputStickerSet) qpaVar2.K;
                eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new zi8((f38) eqaVar, (Object) qpaVar2, str15, (byte) 13));
                eqaVar.d0(str15, qpaVar2);
                return;
            }
            return;
        }
        boolean z2 = i < 0;
        if (qpaVar2.p || qpaVar2.q) {
            int size = i < 0 ? qpaVar2.x.size() - 1 : i;
            fi7 fi7Var8 = (fi7) qpaVar2.x.get(size);
            TLRPC.Document I09 = fi7Var8.I0();
            if (I09 == null && (fi7.q1(fi7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) fi7.q1(fi7Var8);
                TLRPC.MessageExtendedMedia messageExtendedMedia = size >= tL_messageMediaPaidMedia.extended_media.size() ? null : tL_messageMediaPaidMedia.extended_media.get(size);
                TLRPC.MessageMedia messageMedia = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia ? ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media : null;
                I09 = messageMedia == null ? null : messageMedia.document;
            }
            if (I09 == null && (fi7.q1(fi7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.MessageMedia f = jy8.f((TLRPC.TL_messageMediaPoll) fi7.q1(fi7Var8), ((Integer) qpaVar2.C.get(size)).intValue());
                I09 = f == null ? null : f.document;
            }
            if (I09 != null) {
                n0d n0dVar6 = qpaVar2.o;
                if (n0dVar6 != null && n0dVar6.b() && qpaVar2.p) {
                    String str16 = fi7Var8.k.attachPath;
                    if (str16 == null) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(ok4.B(4));
                        sb4.append("/");
                        str16 = yz6.p(sb4, I09.id, ".mp4");
                    }
                    eqaVar.d0(str16, qpaVar2);
                    qpaVar2.E.put(fi7Var8, str16);
                    qpaVar2.E.put(str16.concat("_i"), fi7Var8);
                    TLRPC.PhotoSize photoSize4 = qpaVar2.g;
                    if (photoSize4 != null && photoSize4.location != null) {
                        qpaVar2.E.put(str16.concat("_t"), qpaVar2.g);
                    }
                    TLRPC.PhotoSize photoSize5 = qpaVar2.i;
                    if (photoSize5 != null && photoSize5.location != null) {
                        qpaVar2.E.put(str16.concat("_ct"), qpaVar2.i);
                    }
                    qpaVar2.o.getClass();
                    MediaController.x().e0(fi7Var8, false, true, false);
                    qpaVar2.m = fi7Var8;
                    eqaVar.g0(fi7Var8);
                } else {
                    String str17 = fi7Var8.k.attachPath;
                    if (str17 == null) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(ok4.B(4));
                        sb5.append("/");
                        str = "_i";
                        str17 = yz6.p(sb5, I09.id, ".mp4");
                    } else {
                        str = "_i";
                    }
                    TLMethod tLMethod5 = qpaVar2.c;
                    if (tLMethod5 != null) {
                        if (tLMethod5 instanceof TLMethod_messages_sendMultiMedia) {
                            TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod5;
                            inputPeer = tLMethod_messages_sendMultiMedia.peer;
                            inputMedia = tLMethod_messages_sendMultiMedia.multi_media.get(size).media;
                        } else if (tLMethod5 instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod5;
                            inputPeer = tL_messages_sendMedia2.peer;
                            TLRPC.InputMedia inputMedia5 = tL_messages_sendMedia2.media;
                            if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia5).extended_media.get(size);
                            } else {
                                if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputMedia = jy8.e((TLRPC.TL_inputMediaPoll) inputMedia5, ((Integer) qpaVar2.C.get(size)).intValue());
                                }
                                inputMedia = null;
                            }
                        } else if (tLMethod5 instanceof TLMethod_ephemeral_sendMessage) {
                            TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage2 = (TLMethod_ephemeral_sendMessage) tLMethod5;
                            inputPeer = tLMethod_ephemeral_sendMessage2.peer;
                            TLRPC.InputMedia inputMedia6 = tLMethod_ephemeral_sendMessage2.media;
                            if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(size);
                            } else {
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputMedia = jy8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) qpaVar2.C.get(size)).intValue());
                                }
                                inputMedia = null;
                            }
                        } else {
                            inputMedia = null;
                            inputPeer = null;
                        }
                        if (inputMedia == null || inputMedia.file != null || (inputMedia instanceof TLRPC.TL_inputMediaDocument) || !qpaVar2.p) {
                            String str18 = str;
                            String str19 = str17;
                            TLRPC.PhotoSize photoSize6 = qpaVar2.i;
                            if (photoSize6 != null) {
                                photoSize = photoSize6;
                                if (qpaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(ok4.B(4));
                                    sb6.append("/");
                                    TLRPC.InputMedia inputMedia7 = inputMedia;
                                    sb6.append(qpaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    sb6.append(qpaVar2.i.location.local_id);
                                    sb6.append(".jpg");
                                    String sb7 = sb6.toString();
                                    eqaVar.d0(sb7, qpaVar2);
                                    TLRPC.PhotoSize photoSize7 = qpaVar2.i;
                                    if (photoSize7 != null && photoSize7.location != null) {
                                        StringBuilder sb8 = new StringBuilder();
                                        sb8.append(ok4.B(4));
                                        sb8.append("/");
                                        sb8.append(qpaVar2.i.location.volume_id);
                                        sb8.append("_");
                                        String i4 = xyb.i(sb8, qpaVar2.i.location.local_id, ".jpg");
                                        qpaVar2.E.put(str19.concat("_ct"), qpaVar2.i);
                                        qpaVar2.E.put(i4.concat("_doc"), str19);
                                    }
                                    qpaVar2.E.put(sb7.concat("_o"), str19);
                                    qpaVar2.E.put(str19.concat(str18), fi7Var8);
                                    qpaVar2.E.put(fi7Var8, sb7);
                                    qpaVar2.E.put(sb7, inputMedia7);
                                    eqaVar.getFileLoader().k0(false, 16777216, sb7, true);
                                    eqaVar.g0(fi7Var8);
                                } else {
                                    inputMedia2 = inputMedia;
                                    fi7Var = fi7Var8;
                                }
                            } else {
                                inputMedia2 = inputMedia;
                                fi7Var = fi7Var8;
                                photoSize = photoSize6;
                            }
                            if (photoSize != null && qpaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (qpaVar2.c instanceof TLMethod_messages_sendMultiMedia) && (arrayList = qpaVar2.D) != null && size >= 0 && size < arrayList.size() && Boolean.TRUE.equals(qpaVar2.D.get(size))) {
                                TLRPC.InputFile inputFile4 = qpaVar2.j;
                                inputMedia2.flags &= -65;
                                inputMedia2.video_cover = null;
                                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia3 = new TLMethod_messages_uploadMedia();
                                tLMethod_messages_uploadMedia3.peer = inputPeer;
                                tLMethod_messages_uploadMedia3.media = inputMedia2;
                                qpaVar2 = qpaVar;
                                eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia3, new qv(eqaVar, inputFile4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, qpaVar, size, str19));
                                eqaVar = this;
                            } else if (qpaVar2.i == null || qpaVar2.j == null || inputMedia2 == null || inputMedia2.video_cover != null) {
                                eqaVar = this;
                                TLRPC.InputMedia inputMedia8 = inputMedia2;
                                if (qpaVar2.g != null) {
                                    String str20 = ok4.B(4) + "/" + qpaVar2.g.location.volume_id + "_" + qpaVar2.g.location.local_id + ".jpg";
                                    eqaVar.d0(str20, qpaVar2);
                                    qpaVar2.E.put(str20.concat("_o"), str19);
                                    qpaVar2.E.put(fi7Var, str20);
                                    qpaVar2.E.put(str20, inputMedia8);
                                    eqaVar.getFileLoader().k0(false, 16777216, str20, true);
                                    eqaVar.g0(fi7Var);
                                }
                            } else {
                                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia4 = new TLMethod_messages_uploadMedia();
                                tLMethod_messages_uploadMedia4.peer = inputPeer;
                                TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                tL_inputMediaUploadedPhoto2.file = qpaVar2.j;
                                tLMethod_messages_uploadMedia4.media = tL_inputMediaUploadedPhoto2;
                                eqaVar = this;
                                getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia4, new hq0((Object) eqaVar, (Object) inputMedia2, (Object) qpaVar2, (Object) str19, (Object) fi7Var, (byte) 16));
                            }
                        } else {
                            eqaVar.d0(str17, qpaVar2);
                            qpaVar2.E.put(fi7Var8, str17);
                            qpaVar2.E.put(str17, inputMedia);
                            qpaVar2.E.put(str17.concat(str), fi7Var8);
                            TLRPC.PhotoSize photoSize8 = qpaVar2.g;
                            if (photoSize8 != null && photoSize8.location != null) {
                                qpaVar2.E.put(str17.concat("_t"), qpaVar2.g);
                            }
                            TLRPC.PhotoSize photoSize9 = qpaVar2.i;
                            if (photoSize9 != null && photoSize9.location != null) {
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append(ok4.B(4));
                                sb9.append("/");
                                sb9.append(qpaVar2.i.location.volume_id);
                                sb9.append("_");
                                String i5 = xyb.i(sb9, qpaVar2.i.location.local_id, ".jpg");
                                qpaVar2.E.put(str17.concat("_ct"), qpaVar2.i);
                                qpaVar2.E.put(i5.concat("_doc"), str17);
                            }
                            n0d n0dVar7 = fi7Var8.r0;
                            if (n0dVar7 == null || !n0dVar7.b()) {
                                eqaVar.getFileLoader().k0(false, 33554432, str17, false);
                            } else {
                                eqaVar.getFileLoader().j0(str17, false, false, I09.size, 33554432, false);
                            }
                            eqaVar.g0(fi7Var8);
                        }
                    } else {
                        String str21 = str17;
                        TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) qpaVar2.d;
                        eqaVar.d0(str21, qpaVar2);
                        qpaVar2.E.put(fi7Var8, str21);
                        qpaVar2.E.put(str21, tL_messages_sendEncryptedMultiMedia.files.get(size));
                        qpaVar2.E.put(str21.concat(str), fi7Var8);
                        TLRPC.PhotoSize photoSize10 = qpaVar2.g;
                        if (photoSize10 != null && photoSize10.location != null) {
                            qpaVar2.E.put(str21.concat("_t"), qpaVar2.g);
                        }
                        n0d n0dVar8 = fi7Var8.r0;
                        if (n0dVar8 == null || !n0dVar8.b()) {
                            eqaVar.getFileLoader().k0(true, 33554432, str21, false);
                        } else {
                            eqaVar.getFileLoader().j0(str21, true, false, I09.size, 33554432, false);
                        }
                        eqaVar.g0(fi7Var8);
                    }
                }
                inputFile = null;
                qpaVar2.o = null;
                qpaVar2.g = null;
                qpaVar2.i = null;
            } else {
                String str22 = qpaVar2.l;
                if (str22 != null) {
                    eqaVar.d0(str22, qpaVar2);
                    qpaVar2.E.put(fi7Var8, qpaVar2.l);
                    qpaVar2.E.put(qpaVar2.l, fi7Var8);
                    wz5.z().I(eqaVar.currentAccount, qpaVar2.l, "file");
                    inputFile = null;
                    qpaVar2.l = null;
                } else {
                    TLMethod tLMethod6 = qpaVar2.c;
                    if (tLMethod6 instanceof TLMethod_messages_sendMultiMedia) {
                        inputEncryptedFile = ((TLMethod_messages_sendMultiMedia) tLMethod6).multi_media.get(size).media;
                    } else {
                        if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.InputMedia inputMedia9 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                            if (inputMedia9 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputEncryptedFile = ((TLRPC.TL_inputMediaPaidMedia) inputMedia9).extended_media.get(size);
                            } else {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputEncryptedFile = jy8.e((TLRPC.TL_inputMediaPoll) inputMedia10, ((Integer) qpaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        if (tLMethod6 instanceof TLMethod_ephemeral_sendMessage) {
                            TLRPC.InputMedia inputMedia11 = ((TLMethod_ephemeral_sendMessage) tLMethod6).media;
                            if (inputMedia11 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputEncryptedFile = ((TLRPC.TL_inputMediaPaidMedia) inputMedia11).extended_media.get(size);
                            } else {
                                TLRPC.InputMedia inputMedia12 = ((TLMethod_ephemeral_sendMessage) tLMethod6).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputEncryptedFile = jy8.e((TLRPC.TL_inputMediaPoll) inputMedia12, ((Integer) qpaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        inputEncryptedFile = ((TLRPC.TL_messages_sendEncryptedMultiMedia) qpaVar2.d).files.get(size);
                    }
                    ok4.I(eqaVar.currentAccount);
                    String file6 = ok4.L(qpaVar2.g).toString();
                    eqaVar.d0(file6, qpaVar2);
                    qpaVar2.E.put(file6, inputEncryptedFile);
                    qpaVar2.E.put(fi7Var8, file6);
                    eqaVar.getFileLoader().k0(qpaVar2.d != null, 16777216, file6, true);
                    eqaVar.g0(fi7Var8);
                    inputFile = null;
                    qpaVar2.g = null;
                }
            }
            qpaVar2.j = inputFile;
            qpaVar2.p = false;
            qpaVar2.q = false;
        } else if (!qpaVar2.x.isEmpty()) {
            eqaVar.e0(((fi7) y50.g(1, qpaVar2.x)).k, qpaVar2.G != 0);
        }
        eqaVar.s0(qpaVar2, z2);
    }

    public final void M(TLMethod tLMethod, fi7 fi7Var, String str, qpa qpaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, fi7Var, str, null, false, qpaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final fi7 fi7Var, final String str, final qpa qpaVar, final boolean z, final qpa qpaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        qpa x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof TLMethod_messages_addPollAnswer) {
            TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer = (TLMethod_messages_addPollAnswer) tLMethod;
            TLRPC.InputMedia inputMedia = tLMethod_messages_addPollAnswer.answer.input_media;
            if ((inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) || (inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                tLMethod_messages_uploadMedia.peer = tLMethod_messages_addPollAnswer.peer;
                tLMethod_messages_uploadMedia.media = tLMethod_messages_addPollAnswer.answer.input_media;
                getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia, new qoa(this, tLMethod_messages_addPollAnswer, tLMethod, fi7Var, str, qpaVar, z, qpaVar2, obj, hashMap, z2));
                return;
            }
            tLMethod2 = tLMethod;
        }
        if (!(tLMethod2 instanceof TLMethod_messages_editMessage) && z && (x = x(fi7Var.i1(), fi7.E0(fi7Var.k))) != null) {
            boolean z3 = qpaVar != null ? qpaVar.H : false;
            rpa rpaVar = new rpa();
            rpaVar.a = tLMethod2;
            rpaVar.b = fi7Var;
            rpaVar.d = str;
            rpaVar.g = qpaVar2;
            rpaVar.h = obj;
            rpaVar.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(rpaVar);
            if (qpaVar == null || (arrayList = qpaVar.b) == null) {
                return;
            }
            x.b.addAll(arrayList);
            return;
        }
        TLRPC.Message message = fi7Var.k;
        e0(message, z2);
        ygb v = ygb.v(this.currentAccount, false);
        vna vnaVar = new vna(this, tLMethod2, fi7Var, str, qpaVar, z, qpaVar2, obj, hashMap, z2, (byte) 1);
        if (fi7Var.k != null) {
            int i1 = fi7Var.i1();
            if (ygb.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(i1))) {
                v.R.put(Integer.valueOf(i1), vnaVar);
                return;
            }
        }
        if (vs0.b(this.currentAccount).a(tLMethod, Collections.singletonList(fi7Var), new vna(this, tLMethod, fi7Var, str, qpaVar, z, qpaVar2, obj, hashMap, z2, (byte) 2))) {
            if (qb4.g(this.currentAccount).a(tLMethod, Collections.singletonList(fi7Var), new kyc() { // from class: roa
                @Override // kyc
                public final void a(Object obj2) {
                    boolean z4 = z2;
                    eqa.this.N((TLMethod) obj2, fi7Var, str, qpaVar, z, qpaVar2, obj, hashMap, z4);
                }
            })) {
                message.reqId = getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new qoa(this, tLMethod, fi7Var, str, qpaVar, z, qpaVar2, obj, hashMap, z2, message), new l9a((Object) this, (Object) message, (byte) 7), (tLMethod instanceof TLRPC.TL_messages_sendMessage ? 128 : 0) | 68);
                if (qpaVar != null) {
                    qpaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final qpa qpaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((fi7) arrayList.get(i)).k, z);
        }
        final byte b = 0;
        if (ygb.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) { // from class: koa
            public final /* synthetic */ eqa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, qpaVar, z);
                        break;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, qpaVar, z);
                        break;
                }
            }
        })) {
            final byte b2 = 1;
            if (vs0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) { // from class: koa
                public final /* synthetic */ eqa b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, qpaVar, z);
                            break;
                        default:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, qpaVar, z);
                            break;
                    }
                }
            }) && qb4.g(this.currentAccount).a(tLMethod, arrayList, new e79(this, arrayList, arrayList2, arrayList3, qpaVar, z))) {
                getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new xt6(this, arrayList3, tLMethod, arrayList, arrayList2, qpaVar, z), (QuickAckDelegate) null, 68);
            }
        }
    }

    public final void P(long j, Uri uri, ArrayList arrayList, fe6 fe6Var) {
        if (this.H.f(j) != null) {
            fe6Var.run(0L);
            return;
        }
        if (km3.y(j)) {
            long j2 = -j;
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j2));
            if (N0 != null && !N0.megagroup) {
                getMessagesController().R(null, j2, null, new ov((Object) this, (Object) uri, (Object) arrayList, (Object) fe6Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new sn7((Object) this, (Object) arrayList, j, (Object) uri, (Object) fe6Var, (byte) 14)).start();
    }

    public final void a(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            TLRPC.InputPeer m1 = getMessagesController().m1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMedia.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = m1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMedia.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = m1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void b(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            TLRPC.InputPeer m1 = getMessagesController().m1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMessage.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = m1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMessage.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = m1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void b0(fi7 fi7Var, long j, long j2, long j3, uk7 uk7Var) {
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || (messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (message.message == null) {
                    if (km3.B(j)) {
                        p0(yz6.r(fi7Var), j, true, false, true, 0, 0, null, -1, j2, j3, uk7Var);
                        return;
                    }
                    return;
                }
                TLRPC.WebPage webPage = messageMedia instanceof TLRPC.TL_messageMediaWebPage ? messageMedia.webpage : null;
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < fi7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = fi7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                cqa b = cqa.b(fi7Var.k.message, j, fi7Var.C, null, webPage, true, arrayList, null, null, true, 0, 0, null, false);
                b.S = j2;
                b.T = j3;
                b.V = uk7Var;
                q0(b);
                return;
            }
            if (km3.B(j)) {
                TLRPC.Message message2 = fi7Var.k;
                if (message2.peer_id != null) {
                    TLRPC.MessageMedia messageMedia2 = message2.media;
                    if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                        hashMap = new HashMap();
                        hashMap.put("parentObject", "sent_" + fi7Var.k.peer_id.channel_id + "_" + fi7Var.i1() + "_" + fi7.E0(fi7Var.k) + "_" + fi7Var.D + "_" + fi7Var.Z1());
                    }
                }
            }
            HashMap hashMap2 = hashMap;
            TLRPC.Message message3 = fi7Var.k;
            TLRPC.MessageMedia messageMedia3 = message3.media;
            TLRPC.Photo photo = messageMedia3.photo;
            if (photo instanceof TLRPC.TL_photo) {
                cqa c = cqa.c(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, fi7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, fi7Var, null, false, false);
                c.S = j2;
                c.T = j3;
                c.V = uk7Var;
                q0(c);
                return;
            }
            TLRPC.Document document = messageMedia3.document;
            if (document instanceof TLRPC.TL_document) {
                cqa f = cqa.f((TLRPC.TL_document) document, null, message3.attachPath, j, fi7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, fi7Var, null, false);
                f.S = j2;
                f.T = j3;
                f.V = uk7Var;
                q0(f);
                return;
            }
            if ((messageMedia3 instanceof TLRPC.TL_messageMediaVenue) || (messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                cqa d = cqa.d(messageMedia3, j, fi7Var.C, null, null, null, true, 0);
                d.S = j2;
                d.T = j3;
                d.V = uk7Var;
                q0(d);
                return;
            }
            if (messageMedia3.phone_number == null) {
                if (km3.B(j)) {
                    return;
                }
                p0(yz6.r(fi7Var), j, true, false, true, 0, 0, null, -1, j2, j3, uk7Var);
                return;
            }
            TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
            TLRPC.MessageMedia messageMedia4 = fi7Var.k.media;
            tL_userContact_old2.phone = messageMedia4.phone_number;
            tL_userContact_old2.first_name = messageMedia4.first_name;
            tL_userContact_old2.last_name = messageMedia4.last_name;
            tL_userContact_old2.id = messageMedia4.user_id;
            cqa g = cqa.g(tL_userContact_old2, j, fi7Var.C, null, null, null, true, 0, 0);
            g.T = j3;
            g.V = uk7Var;
            g.S = j2;
            q0(g);
        }
    }

    public final void c(TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages, long j) {
        if (j != 0) {
            TLRPC.InputPeer m1 = getMessagesController().m1(j);
            TLRPC.InputReplyTo inputReplyTo = tLMethod_messages_forwardMessages.reply_to;
            if (inputReplyTo == null) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tLMethod_messages_forwardMessages.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = m1;
            } else if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                inputReplyTo.monoforum_peer_id = m1;
                inputReplyTo.flags |= 32;
            }
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size == 0 || sparseArray.size() != 0) {
            return;
        }
        et7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new cr7(messagesStorage, (byte) 27));
    }

    public final void d(TLMethod_messages_sendInlineBotResult tLMethod_messages_sendInlineBotResult, long j) {
        if (j != 0) {
            TLRPC.InputPeer m1 = getMessagesController().m1(j);
            TLRPC.InputReplyTo inputReplyTo = tLMethod_messages_sendInlineBotResult.reply_to;
            if (inputReplyTo == null) {
                TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                tLMethod_messages_sendInlineBotResult.reply_to = tL_inputReplyToMonoForum;
                tL_inputReplyToMonoForum.monoforum_peer_id = m1;
            } else if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                inputReplyTo.monoforum_peer_id = m1;
                inputReplyTo.flags |= 32;
            }
        }
    }

    public final void d0(String str, qpa qpaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(qpaVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:452:0x0a21, code lost:
    
        if (r4.I0() != null) goto L403;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0a64  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fi7 fi7Var;
        char c;
        String str;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        xpa xpaVar;
        char c2;
        String str2;
        zpa zpaVar;
        ArrayList arrayList2;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputFile inputFile;
        String str3;
        int i8;
        String str4;
        String str5;
        TLRPC.InputEncryptedFile inputEncryptedFile;
        TLObject tLObject;
        int i9;
        TLRPC.TL_decryptedMessage tL_decryptedMessage;
        String str6;
        int i10;
        HashMap hashMap;
        HashMap hashMap2;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize photoSize3;
        TLRPC.PhotoSize photoSize4;
        TLRPC.PhotoSize photoSize5;
        fi7 fi7Var2;
        n0d n0dVar;
        eqa eqaVar = this;
        int i11 = 0;
        boolean z = 1;
        if (i == j38.Y1) {
            String str7 = (String) objArr[0];
            vpa vpaVar = (vpa) eqaVar.y.get(str7);
            if (vpaVar != null) {
                vpaVar.a(str7, ((Long) objArr[1]).longValue(), r3.longValue() / ((Long) objArr[2]).longValue());
            }
            zpa zpaVar2 = (zpa) eqaVar.I.get(str7);
            if (zpaVar2 != null) {
                zpaVar2.a(str7, ((Long) objArr[1]).longValue(), r2.longValue() / ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        String str8 = "_t";
        int i12 = -1;
        if (i != j38.W1) {
            boolean z2 = true;
            if (i == j38.X1) {
                String str9 = (String) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                vpa vpaVar2 = (vpa) eqaVar.y.get(str9);
                if (vpaVar2 != null) {
                    eqa eqaVar2 = vpaVar2.q;
                    if (str9.equals(vpaVar2.a)) {
                        eqaVar2.H.l(vpaVar2.j);
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.code = 400;
                        tL_error.text = "IMPORT_UPLOAD_FAILED";
                        eqaVar2.getNotificationCenter().k(j38.x1, Long.valueOf(vpaVar2.j), new TLMethod_messages_initHistoryImport(), tL_error);
                    } else {
                        vpaVar2.c.remove(str9);
                    }
                }
                zpa zpaVar3 = (zpa) eqaVar.I.get(str9);
                if (zpaVar3 != null && (xpaVar = (xpa) zpaVar3.a.remove(str9)) != null) {
                    zpaVar3.d.remove(xpaVar);
                }
                ArrayList arrayList3 = (ArrayList) eqaVar.a.get(str9);
                if (arrayList3 != null) {
                    while (i7 < arrayList3.size()) {
                        qpa qpaVar = (qpa) arrayList3.get(i7);
                        if (booleanValue) {
                            i7 = qpaVar.d == null ? i7 + 1 : 0;
                            qpaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        } else {
                            if (qpaVar.c == null) {
                            }
                            qpaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        eqaVar.a.remove(str9);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == j38.c2) {
                fi7 fi7Var3 = (fi7) objArr[0];
                if (fi7Var3.i1() != 0) {
                    ArrayList arrayList4 = (ArrayList) eqaVar.a.get(fi7Var3.k.attachPath);
                    if (arrayList4 != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList4.size()) {
                                break;
                            }
                            qpa qpaVar2 = (qpa) arrayList4.get(i13);
                            if (qpaVar2.e == 4) {
                                int indexOf = qpaVar2.x.indexOf(fi7Var3);
                                qpaVar2.g = (TLRPC.PhotoSize) qpaVar2.E.get(fi7Var3.k.attachPath + "_t");
                                if (qpaVar2.E.containsKey(fi7Var3.k.attachPath + "_ct")) {
                                    qpaVar2.i = (TLRPC.PhotoSize) qpaVar2.E.get(fi7Var3.k.attachPath + "_ct");
                                }
                                qpaVar2.p = z2;
                                eqaVar.L(qpaVar2, indexOf);
                                arrayList4.remove(i13);
                            } else {
                                if (qpaVar2.m == fi7Var3) {
                                    qpaVar2.o = null;
                                    eqaVar.L(qpaVar2, -1);
                                    arrayList4.remove(i13);
                                    break;
                                }
                                i13++;
                                z2 = true;
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            eqaVar.a.remove(fi7Var3.k.attachPath);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == j38.d2) {
                fi7 fi7Var4 = (fi7) objArr[0];
                if (fi7Var4.i1() != 0) {
                    String str10 = (String) objArr[1];
                    long longValue = ((Long) objArr[2]).longValue();
                    long longValue2 = ((Long) objArr[3]).longValue();
                    eqaVar.getFileLoader().p(str10, km3.B(fi7.E0(fi7Var4.k)), longValue, longValue2, (Float) objArr[4]);
                    if (longValue2 == 0 || (arrayList = (ArrayList) eqaVar.a.get(fi7Var4.k.attachPath)) == null) {
                        return;
                    }
                    for (int i14 = 0; i14 < arrayList.size(); i14++) {
                        qpa qpaVar3 = (qpa) arrayList.get(i14);
                        if (qpaVar3.e == 4) {
                            int i15 = 0;
                            while (true) {
                                if (i15 >= qpaVar3.x.size()) {
                                    break;
                                }
                                fi7 fi7Var5 = (fi7) qpaVar3.x.get(i15);
                                if (fi7Var5 == fi7Var4) {
                                    qpaVar3.m.t0 = true;
                                    fi7Var5.k.params.remove("ve");
                                    TLRPC.Document I0 = qpaVar3.m.I0();
                                    if (I0 != null) {
                                        I0.size = longValue2;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(fi7Var5.k);
                                    if (fi7.p5(fi7Var5.k)) {
                                        i6 = 9;
                                        i5 = 0;
                                    } else if (fi7.m4(fi7Var5.k)) {
                                        i5 = fi7.M1(fi7Var5.k);
                                        i6 = 5;
                                    } else if (fi7Var5.r1) {
                                        i5 = 0;
                                        i6 = 1;
                                    } else {
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    if ((!qpaVar3.I && !qpaVar3.J) || i15 == 0) {
                                        eqaVar.getMessagesStorage().n1(arrayList5, false, true, false, 0, false, i6, i5);
                                    }
                                } else {
                                    i15++;
                                }
                            }
                        } else {
                            fi7 fi7Var6 = qpaVar3.m;
                            if (fi7Var6 == fi7Var4) {
                                fi7Var6.t0 = true;
                                fi7Var6.k.params.remove("ve");
                                TLRPC.Document I02 = qpaVar3.m.I0();
                                if (I02 != null) {
                                    I02.size = longValue2;
                                }
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(qpaVar3.m.k);
                                if (fi7.p5(qpaVar3.m.k)) {
                                    i4 = 9;
                                    i3 = 0;
                                } else {
                                    boolean m4 = fi7.m4(qpaVar3.m.k);
                                    fi7 fi7Var7 = qpaVar3.m;
                                    if (m4) {
                                        i3 = fi7.M1(fi7Var7.k);
                                        i4 = 5;
                                    } else {
                                        i3 = 0;
                                        i4 = fi7Var7.r1 ? 1 : 0;
                                    }
                                }
                                eqaVar.getMessagesStorage().n1(arrayList6, false, true, false, 0, false, i4, i3);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i == j38.e2) {
                fi7 fi7Var8 = (fi7) objArr[0];
                if (fi7Var8.i1() != 0) {
                    String str11 = (String) objArr[1];
                    ArrayList arrayList7 = (ArrayList) eqaVar.a.get(str11);
                    if (arrayList7 != null) {
                        int i16 = 0;
                        while (i16 < arrayList7.size()) {
                            qpa qpaVar4 = (qpa) arrayList7.get(i16);
                            if (qpaVar4.e == 4) {
                                for (int i17 = 0; i17 < qpaVar4.z.size(); i17++) {
                                    if (qpaVar4.x.get(i17) == fi7Var8) {
                                        qpaVar4.c();
                                        arrayList7.remove(i16);
                                        i16--;
                                        break;
                                    }
                                }
                                i16++;
                            } else if (qpaVar4.m == fi7Var8) {
                                qpaVar4.c();
                                arrayList7.remove(i16);
                                i16--;
                                break;
                                i16++;
                            } else {
                                i16++;
                            }
                        }
                        if (arrayList7.isEmpty()) {
                            eqaVar.a.remove(str11);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != j38.T1) {
                if (i == j38.a2) {
                    ArrayList arrayList8 = (ArrayList) eqaVar.a.remove((String) objArr[0]);
                    if (arrayList8 != null) {
                        for (int i18 = 0; i18 < arrayList8.size(); i18++) {
                            eqaVar.L((qpa) arrayList8.get(i18), -1);
                        }
                        return;
                    }
                    return;
                }
                if (i == j38.U1 || i == j38.b2) {
                    String str12 = (String) objArr[0];
                    ArrayList arrayList9 = (ArrayList) eqaVar.a.get(str12);
                    if (arrayList9 != null) {
                        for (int i19 = 0; i19 < arrayList9.size(); i19++) {
                            ((qpa) arrayList9.get(i19)).c();
                        }
                        eqaVar.a.remove(str12);
                        return;
                    }
                    return;
                }
                return;
            }
            String str13 = (String) objArr[0];
            ArrayList arrayList10 = (ArrayList) eqaVar.a.get(str13);
            if (arrayList10 != null) {
                int i20 = 0;
                while (i20 < arrayList10.size()) {
                    qpa qpaVar5 = (qpa) arrayList10.get(i20);
                    byte b = qpaVar5.e;
                    if (b == 0) {
                        fi7Var = qpaVar5.m;
                    } else {
                        if (b == 2) {
                            fi7Var = qpaVar5.m;
                        } else if (b == 4) {
                            fi7 fi7Var9 = (fi7) qpaVar5.E.get(str13);
                            fi7Var = fi7Var9;
                        } else {
                            fi7Var = null;
                            c = 65535;
                            if (c == 0) {
                                str = str13;
                                Utilities.e.b(new tz7((Object) this, (Object) new File(ok4.B(4), Utilities.a(str13) + "." + wz5.x(str13, "file")), (Object) fi7Var, (Object) qpaVar5, (Object) str13, (byte) 26));
                            } else {
                                str = str13;
                                if (c == 1) {
                                    eqaVar = this;
                                    Utilities.e.b(new q69((Object) this, (Object) qpaVar5, (Object) new File(ok4.B(4), Utilities.a(str) + ".gif"), (Object) fi7Var, (byte) 16));
                                    i20++;
                                    str13 = str;
                                }
                            }
                            eqaVar = this;
                            i20++;
                            str13 = str;
                        }
                        c = 1;
                        if (c == 0) {
                        }
                        eqaVar = this;
                        i20++;
                        str13 = str;
                    }
                    c = 0;
                    if (c == 0) {
                    }
                    eqaVar = this;
                    i20++;
                    str13 = str;
                }
                eqaVar.a.remove(str13);
                return;
            }
            return;
        }
        String str14 = (String) objArr[0];
        TLRPC.InputFile inputFile2 = (TLRPC.InputFile) objArr[1];
        TLRPC.InputEncryptedFile inputEncryptedFile2 = (TLRPC.InputEncryptedFile) objArr[2];
        vpa vpaVar3 = (vpa) eqaVar.y.get(str14);
        if (vpaVar3 != null) {
            if (!str14.equals(vpaVar3.a)) {
                c2 = 5;
                str2 = "_ct";
                vpaVar3.a(str14, ((Long) objArr[5]).longValue(), 1.0f);
                TLMethod_messages_uploadImportedMedia tLMethod_messages_uploadImportedMedia = new TLMethod_messages_uploadImportedMedia();
                tLMethod_messages_uploadImportedMedia.peer = vpaVar3.g;
                tLMethod_messages_uploadImportedMedia.import_id = vpaVar3.k;
                tLMethod_messages_uploadImportedMedia.file_name = new File(str14).getName();
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                int lastIndexOf = tLMethod_messages_uploadImportedMedia.file_name.lastIndexOf(46);
                String lowerCase = lastIndexOf != -1 ? tLMethod_messages_uploadImportedMedia.file_name.substring(lastIndexOf + 1).toLowerCase() : "txt";
                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                if (mimeTypeFromExtension == null) {
                    mimeTypeFromExtension = "opus".equals(lowerCase) ? "audio/opus" : "webp".equals(lowerCase) ? "image/webp" : "text/plain";
                }
                if (mimeTypeFromExtension.equals("image/jpg") || mimeTypeFromExtension.equals("image/jpeg")) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = inputFile2;
                    tLMethod_messages_uploadImportedMedia.media = tL_inputMediaUploadedPhoto;
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = inputFile2;
                    tL_inputMediaUploadedDocument.mime_type = mimeTypeFromExtension;
                    tLMethod_messages_uploadImportedMedia.media = tL_inputMediaUploadedDocument;
                }
                vpaVar3.q.getConnectionsManager().sendRequest(tLMethod_messages_uploadImportedMedia, new tpa(vpaVar3, str14), 2);
                zpaVar = (zpa) eqaVar.I.get(str14);
                if (zpaVar != null) {
                    zpaVar.a(str14, ((Long) objArr[c2]).longValue(), 1.0f);
                    xpa xpaVar2 = (xpa) zpaVar.a.get(str14);
                    if (xpaVar2 != null) {
                        xpaVar2.a(zpaVar.o.currentAccount, inputFile2, new aha((Object) zpaVar, (Object) str14, (byte) 8));
                    }
                }
                arrayList2 = (ArrayList) eqaVar.a.get(str14);
                if (arrayList2 == null) {
                    int i21 = 0;
                    while (i21 < arrayList2.size()) {
                        qpa qpaVar6 = (qpa) arrayList2.get(i21);
                        TLMethod tLMethod = qpaVar6.c;
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                HashMap hashMap3 = qpaVar6.E;
                                inputMedia = hashMap3 == null ? ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.get(i11) : (TLRPC.InputMedia) hashMap3.get(str14);
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaPoll) {
                                HashMap hashMap4 = qpaVar6.E;
                                inputMedia = hashMap4 == null ? jy8.d((TLRPC.TL_inputMediaPoll) inputMedia) : (TLRPC.InputMedia) hashMap4.get(str14);
                            }
                        } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                            inputMedia = ((TLMethod_ephemeral_sendMessage) tLMethod).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                HashMap hashMap5 = qpaVar6.E;
                                inputMedia = hashMap5 == null ? ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.get(i11) : (TLRPC.InputMedia) hashMap5.get(str14);
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaPoll) {
                                HashMap hashMap6 = qpaVar6.E;
                                inputMedia = hashMap6 == null ? jy8.d((TLRPC.TL_inputMediaPoll) inputMedia) : (TLRPC.InputMedia) hashMap6.get(str14);
                            }
                        } else {
                            inputMedia = tLMethod instanceof TLMethod_messages_editMessage ? ((TLMethod_messages_editMessage) tLMethod).media : tLMethod instanceof TLMethod_messages_sendMultiMedia ? (TLRPC.InputMedia) qpaVar6.E.get(str14) : tLMethod instanceof TLMethod_messages_addPollAnswer ? ((TLMethod_messages_addPollAnswer) tLMethod).answer.input_media : null;
                        }
                        if (inputFile2 == null || inputMedia == null) {
                            inputFile = inputFile2;
                            str3 = str8;
                            i8 = i11;
                            str4 = str2;
                            str5 = str14;
                            TLRPC.InputEncryptedFile inputEncryptedFile3 = inputEncryptedFile2;
                            if (inputEncryptedFile3 == null || (tLObject = qpaVar6.d) == null) {
                                inputEncryptedFile = inputEncryptedFile3;
                            } else {
                                if (qpaVar6.e == 4) {
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) tLObject;
                                    TLRPC.InputEncryptedFile inputEncryptedFile4 = (TLRPC.InputEncryptedFile) qpaVar6.E.get(str5);
                                    int indexOf2 = tL_messages_sendEncryptedMultiMedia.files.indexOf(inputEncryptedFile4);
                                    if (indexOf2 >= 0) {
                                        tL_messages_sendEncryptedMultiMedia.files.set(indexOf2, inputEncryptedFile3);
                                        i9 = z;
                                        if (inputEncryptedFile4.id == 1) {
                                            qpaVar6.g = (TLRPC.PhotoSize) qpaVar6.E.get(str5 + str3);
                                        }
                                        tL_decryptedMessage = tL_messages_sendEncryptedMultiMedia.messages.get(indexOf2);
                                    } else {
                                        i9 = z;
                                        tL_decryptedMessage = null;
                                    }
                                } else {
                                    i9 = z;
                                    tL_decryptedMessage = (TLRPC.TL_decryptedMessage) tLObject;
                                }
                                if (tL_decryptedMessage != null) {
                                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                                    if ((decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaVideo) || (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaPhoto) || (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaDocument)) {
                                        long longValue3 = ((Long) objArr[c2]).longValue();
                                        decryptedMessageMedia = tL_decryptedMessage.media;
                                        decryptedMessageMedia.size = longValue3;
                                    }
                                    decryptedMessageMedia.key = (byte[]) objArr[3];
                                    decryptedMessageMedia.iv = (byte[]) objArr[4];
                                    if (qpaVar6.e == 4) {
                                        eqaVar.z0(qpaVar6, null, inputEncryptedFile3, str5);
                                    } else {
                                        bga secretChatHelper = eqaVar.getSecretChatHelper();
                                        fi7 fi7Var10 = qpaVar6.m;
                                        secretChatHelper.j(tL_decryptedMessage, fi7Var10.k, qpaVar6.n, inputEncryptedFile3, qpaVar6.f, fi7Var10);
                                        inputEncryptedFile = inputEncryptedFile3;
                                        arrayList2.remove(i21);
                                        i21--;
                                        i21 += i9;
                                        str8 = str3;
                                        z = i9;
                                        str2 = str4;
                                        inputFile2 = inputFile;
                                        str14 = str5;
                                        i11 = i8;
                                        inputEncryptedFile2 = inputEncryptedFile;
                                        i12 = -1;
                                    }
                                }
                                inputEncryptedFile = inputEncryptedFile3;
                                arrayList2.remove(i21);
                                i21--;
                                i21 += i9;
                                str8 = str3;
                                z = i9;
                                str2 = str4;
                                inputFile2 = inputFile;
                                str14 = str5;
                                i11 = i8;
                                inputEncryptedFile2 = inputEncryptedFile;
                                i12 = -1;
                            }
                        } else {
                            byte b2 = qpaVar6.e;
                            if (b2 == 0) {
                                inputMedia.file = inputFile2;
                                i8 = i11;
                                str6 = str8;
                                inputFile = inputFile2;
                                inputEncryptedFile = inputEncryptedFile2;
                                str5 = str14;
                                eqaVar.N(qpaVar6.c, qpaVar6.m, qpaVar6.f, qpaVar6, true, null, qpaVar6.K, null, qpaVar6.H);
                            } else {
                                inputFile = inputFile2;
                                str6 = str8;
                                int i22 = i12;
                                i8 = i11;
                                inputEncryptedFile = inputEncryptedFile2;
                                str5 = str14;
                                if (b2 == z) {
                                    if (inputMedia.file == null && ((photoSize4 = qpaVar6.i) == null || qpaVar6.p)) {
                                        inputMedia.file = inputFile;
                                        if (qpaVar6.j == null && photoSize4 != null) {
                                            eqaVar.L(qpaVar6, i22);
                                        } else if (inputMedia.thumb != null || (photoSize5 = qpaVar6.g) == null || photoSize5.location == null || !((fi7Var2 = qpaVar6.m) == null || (n0dVar = fi7Var2.r0) == null || !n0dVar.O)) {
                                            eqaVar.M(qpaVar6.c, qpaVar6.m, qpaVar6.f, null, qpaVar6.K, null, qpaVar6.H);
                                        } else {
                                            eqaVar.L(qpaVar6, i22);
                                        }
                                    } else if (qpaVar6.j != null || qpaVar6.i == null) {
                                        inputMedia.thumb = inputFile;
                                        inputMedia.flags |= 4;
                                        eqaVar.M(qpaVar6.c, qpaVar6.m, qpaVar6.f, null, qpaVar6.K, null, qpaVar6.H);
                                    } else {
                                        qpaVar6.j = inputFile;
                                        qpaVar6.q = z;
                                        eqaVar.L(qpaVar6, i22);
                                    }
                                } else if (b2 == 2) {
                                    if (inputMedia.file == null) {
                                        inputMedia.file = inputFile;
                                        if (inputMedia.thumb != null || (photoSize3 = qpaVar6.g) == null || photoSize3.location == null) {
                                            eqaVar.M(qpaVar6.c, qpaVar6.m, qpaVar6.f, null, qpaVar6.K, null, qpaVar6.H);
                                            eqaVar = this;
                                        } else {
                                            eqaVar.L(qpaVar6, i22);
                                        }
                                    } else {
                                        inputMedia.thumb = inputFile;
                                        inputMedia.flags |= 4;
                                        eqaVar = this;
                                        eqaVar.M(qpaVar6.c, qpaVar6.m, qpaVar6.f, null, qpaVar6.K, null, qpaVar6.H);
                                    }
                                } else if (b2 == 3) {
                                    inputMedia.file = inputFile;
                                    eqaVar = this;
                                    eqaVar.M(qpaVar6.c, qpaVar6.m, qpaVar6.f, null, qpaVar6.K, null, qpaVar6.H);
                                } else {
                                    eqaVar = this;
                                    if (b2 == 4) {
                                        if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                                            str4 = str2;
                                            str3 = str6;
                                            if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                                HashMap hashMap7 = qpaVar6.E;
                                                if (hashMap7 != null) {
                                                    if (hashMap7.containsKey(str5 + "_doc")) {
                                                        i10 = z;
                                                        String str15 = i10 == 0 ? (String) qpaVar6.E.get(str5 + "_doc") : str5;
                                                        fi7 fi7Var11 = (fi7) qpaVar6.E.get(str15 + "_i");
                                                        hashMap = qpaVar6.E;
                                                        if (hashMap != null) {
                                                            if (hashMap.containsKey(str15 + str3)) {
                                                                qpaVar6.g = (TLRPC.PhotoSize) qpaVar6.E.get(str15 + str3);
                                                            }
                                                        }
                                                        hashMap2 = qpaVar6.E;
                                                        if (hashMap2 != null) {
                                                            if (hashMap2.containsKey(str15 + str4)) {
                                                                qpaVar6.i = (TLRPC.PhotoSize) qpaVar6.E.get(str15 + str4);
                                                            }
                                                        }
                                                        int indexOf3 = qpaVar6.x.indexOf(fi7Var11);
                                                        if (i10 == 0 && qpaVar6.j == null && qpaVar6.i != null) {
                                                            qpaVar6.j = inputFile;
                                                            qpaVar6.q = z;
                                                            eqaVar.L(qpaVar6, indexOf3);
                                                        } else if (qpaVar6.g == null && inputMedia.thumb == null) {
                                                            inputMedia.thumb = inputFile;
                                                            inputMedia.flags |= 4;
                                                            eqaVar.z0(qpaVar6, inputMedia, null, (String) qpaVar6.E.get(str5 + "_o"));
                                                        } else {
                                                            inputMedia.file = inputFile;
                                                            eqaVar.z0(qpaVar6, inputMedia, null, str5);
                                                        }
                                                    }
                                                }
                                                i10 = i8;
                                                if (i10 == 0) {
                                                }
                                                fi7 fi7Var112 = (fi7) qpaVar6.E.get(str15 + "_i");
                                                hashMap = qpaVar6.E;
                                                if (hashMap != null) {
                                                }
                                                hashMap2 = qpaVar6.E;
                                                if (hashMap2 != null) {
                                                }
                                                int indexOf32 = qpaVar6.x.indexOf(fi7Var112);
                                                if (i10 == 0) {
                                                }
                                                if (qpaVar6.g == null) {
                                                }
                                                inputMedia.file = inputFile;
                                                eqaVar.z0(qpaVar6, inputMedia, null, str5);
                                            } else {
                                                inputMedia.file = inputFile;
                                                eqaVar.z0(qpaVar6, inputMedia, null, str5);
                                            }
                                        } else if (inputMedia.file == null) {
                                            inputMedia.file = inputFile;
                                            int indexOf4 = qpaVar6.x.indexOf((fi7) qpaVar6.E.get(str5 + "_i"));
                                            HashMap hashMap8 = qpaVar6.E;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(str5);
                                            str3 = str6;
                                            sb.append(str3);
                                            if (hashMap8.containsKey(sb.toString())) {
                                                qpaVar6.g = (TLRPC.PhotoSize) qpaVar6.E.get(str5 + str3);
                                            }
                                            HashMap hashMap9 = qpaVar6.E;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str5);
                                            str4 = str2;
                                            sb2.append(str4);
                                            if (hashMap9.containsKey(sb2.toString())) {
                                                qpaVar6.i = (TLRPC.PhotoSize) qpaVar6.E.get(str5 + str4);
                                            }
                                            if (inputMedia.video_cover == null && (photoSize2 = qpaVar6.i) != null && photoSize2.location != null) {
                                                qpaVar6.q = z;
                                                eqaVar.L(qpaVar6, indexOf4);
                                            } else if (inputMedia.thumb != null || (photoSize = qpaVar6.g) == null || photoSize.location == null) {
                                                eqaVar.z0(qpaVar6, inputMedia, null, str5);
                                            } else {
                                                qpaVar6.p = z;
                                                eqaVar.L(qpaVar6, indexOf4);
                                            }
                                        } else {
                                            str4 = str2;
                                            str3 = str6;
                                            String str16 = (String) qpaVar6.E.get(str5 + "_doc");
                                            fi7 fi7Var12 = (fi7) qpaVar6.E.get(str16 + "_i");
                                            if (qpaVar6.E.containsKey(str16 + str3)) {
                                                qpaVar6.g = (TLRPC.PhotoSize) qpaVar6.E.get(str16 + str3);
                                            }
                                            if (qpaVar6.E.containsKey(str16 + str4)) {
                                                qpaVar6.i = (TLRPC.PhotoSize) qpaVar6.E.get(str16 + str4);
                                            }
                                            int indexOf5 = qpaVar6.x.indexOf(fi7Var12);
                                            if (qpaVar6.j != null || qpaVar6.i == null) {
                                                inputMedia.thumb = inputFile;
                                                inputMedia.flags |= 4;
                                                eqaVar.z0(qpaVar6, inputMedia, null, (String) qpaVar6.E.get(str5 + "_o"));
                                            } else {
                                                qpaVar6.j = inputFile;
                                                qpaVar6.q = z;
                                                eqaVar.L(qpaVar6, indexOf5);
                                            }
                                        }
                                        arrayList2.remove(i21);
                                        i21--;
                                    }
                                }
                            }
                            str4 = str2;
                            str3 = str6;
                            arrayList2.remove(i21);
                            i21--;
                        }
                        i9 = z;
                        i21 += i9;
                        str8 = str3;
                        z = i9;
                        str2 = str4;
                        inputFile2 = inputFile;
                        str14 = str5;
                        i11 = i8;
                        inputEncryptedFile2 = inputEncryptedFile;
                        i12 = -1;
                    }
                    String str17 = str14;
                    if (arrayList2.isEmpty()) {
                        eqaVar.a.remove(str17);
                        return;
                    }
                    return;
                }
                return;
            }
            TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport = new TLMethod_messages_initHistoryImport();
            tLMethod_messages_initHistoryImport.file = inputFile2;
            tLMethod_messages_initHistoryImport.media_count = vpaVar3.b.size();
            tLMethod_messages_initHistoryImport.peer = vpaVar3.g;
            vpaVar3.q.getConnectionsManager().sendRequest(tLMethod_messages_initHistoryImport, new spa(vpaVar3, tLMethod_messages_initHistoryImport), 2);
        }
        c2 = 5;
        str2 = "_ct";
        zpaVar = (zpa) eqaVar.I.get(str14);
        if (zpaVar != null) {
        }
        arrayList2 = (ArrayList) eqaVar.a.get(str14);
        if (arrayList2 == null) {
        }
    }

    public final void e(TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia, long j) {
        if (j != 0) {
            TLRPC.InputPeer m1 = getMessagesController().m1(j);
            TLRPC.InputReplyTo inputReplyTo = tLMethod_messages_sendMultiMedia.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = m1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tLMethod_messages_sendMultiMedia.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = m1;
            tLMethod_messages_sendMultiMedia.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            cn.g3(new ioa(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(fi7 fi7Var) {
        int i;
        ArrayList r = yz6.r(fi7Var);
        if (fi7Var != null && fi7Var.D == 29) {
            Iterator it = this.a.entrySet().iterator();
            qpa qpaVar = null;
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
                for (0; i < arrayList.size(); i + 1) {
                    qpa qpaVar2 = (qpa) arrayList.get(i);
                    if (qpaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= qpaVar2.x.size()) {
                                break;
                            }
                            if (((fi7) qpaVar2.x.get(i2)).i1() == fi7Var.i1()) {
                                qpaVar = qpaVar2;
                                break;
                            }
                            i2++;
                        }
                    }
                    i = qpaVar == null ? i + 1 : 0;
                }
            }
            if (qpaVar != null) {
                r.clear();
                r.addAll(qpaVar.x);
            }
        }
        g(r);
    }

    public final void f0(TLRPC.Message message, boolean z) {
        if (message != null) {
            int i = message.id;
            if (i > 0) {
                this.d.put(i, message);
                return;
            }
            SparseArray sparseArray = this.c;
            boolean z2 = sparseArray.indexOfKey(i) >= 0;
            i0(message.id, z);
            sparseArray.put(message.id, message);
            if (z || z2 || fi7.o3(message)) {
                return;
            }
            long E0 = fi7.E0(message);
            mv6 mv6Var = this.f;
            mv6Var.k(E0, Integer.valueOf(((Integer) mv6Var.g(E0, 0)).intValue() + 1));
            getNotificationCenter().k(j38.p1, new Object[0]);
        }
    }

    public final void g(ArrayList arrayList) {
        HashMap hashMap;
        int i;
        int i2;
        int i3;
        long j;
        fi7 fi7Var;
        int i4;
        String G;
        TLRPC.Message message;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        long j2 = 0;
        int i7 = 0;
        boolean z2 = false;
        while (true) {
            int size = arrayList.size();
            hashMap = this.a;
            if (i7 >= size) {
                break;
            }
            fi7 fi7Var2 = (fi7) arrayList.get(i7);
            int i8 = fi7Var2.r1 ? 1 : i5;
            long E0 = fi7.E0(fi7Var2.k);
            arrayList4.add(Integer.valueOf(fi7Var2.i1()));
            if (fi7.m4(fi7Var2.k)) {
                i6 = fi7.M1(fi7Var2.k);
            }
            TLRPC.Message h0 = h0(fi7Var2.i1(), fi7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            ygb v = ygb.v(this.currentAccount, z);
            tgb tgbVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (tgbVar == null || tgbVar.b != fi7.E0(fi7Var2.k)) {
                i3 = i7;
                j = E0;
            } else {
                tgb tgbVar2 = v.N;
                int i1 = fi7Var2.i1();
                sgb sgbVar = tgbVar2.p;
                q51 q51Var = tgbVar2.d;
                i3 = i7;
                HashSet hashSet = tgbVar2.k;
                j = E0;
                if (!tgbVar2.n && !tgbVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            fi7Var = null;
                            break;
                        }
                        fi7Var = (fi7) it.next();
                        Iterator it2 = it;
                        if (fi7Var.i1() == i1) {
                            hashSet.remove(fi7Var);
                            break;
                        }
                        it = it2;
                    }
                    if (hashSet.isEmpty()) {
                        tgbVar2.n = true;
                        tgbVar2.c.b();
                        v.N = null;
                    } else {
                        tgbVar2.g--;
                        if (fi7Var != null && (message = fi7Var.k) != null) {
                            tgbVar2.h -= message.paid_message_stars;
                        }
                        xgb xgbVar = tgbVar2.f;
                        if (xgbVar != null) {
                            xgbVar.b = 3000L;
                            cn.r(sgbVar);
                            cn.h3(sgbVar, 3000L);
                        }
                        kp kpVar = q51Var.b;
                        int i9 = tgbVar2.g;
                        if (i9 == 1) {
                            G = xo6.M0(2131747265, null);
                            i4 = 0;
                        } else {
                            i4 = 0;
                            G = xo6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        kpVar.setText(G);
                        q51Var.c.setText(cn.W2(xo6.H(',', "PaidMessageSentSubtitle", Math.max(i4, (int) tgbVar2.h))));
                        q51Var.a.d();
                    }
                }
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        qpa qpaVar = (qpa) arrayList6.get(i10);
                        if (qpaVar.e == 4) {
                            fi7 fi7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= qpaVar.x.size()) {
                                    i11 = -1;
                                    break;
                                }
                                fi7Var3 = (fi7) qpaVar.x.get(i11);
                                if (fi7Var3.i1() == fi7Var2.i1()) {
                                    i0(fi7Var2.i1(), fi7Var2.r1);
                                    break;
                                }
                                i11++;
                            }
                            if (i11 >= 0) {
                                qpaVar.x.remove(i11);
                                qpaVar.z.remove(i11);
                                qpaVar.B.remove(i11);
                                if (!qpaVar.y.isEmpty()) {
                                    qpaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = qpaVar.c;
                                if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                                    ((TLMethod_messages_sendMultiMedia) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                jy8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) qpaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                                        TLRPC.InputMedia inputMedia3 = ((TLMethod_ephemeral_sendMessage) tLMethod).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((TLMethod_ephemeral_sendMessage) tLMethod).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                jy8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) qpaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) qpaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(fi7Var2);
                                String str = (String) qpaVar.E.get(fi7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (qpaVar.x.isEmpty()) {
                                    qpaVar.d();
                                } else {
                                    if (qpaVar.G == fi7Var2.i1()) {
                                        fi7 fi7Var4 = (fi7) y50.g(1, qpaVar.x);
                                        qpaVar.G = fi7Var4.i1();
                                        fi7Var4.k.params.put("final", "1");
                                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                        tL_messages_messages.messages.add(fi7Var4.k);
                                        getMessagesStorage().l1(-2, 0, i8, qpaVar.a, 0L, tL_messages_messages, false);
                                    }
                                    if (!arrayList3.contains(qpaVar)) {
                                        arrayList3.add(qpaVar);
                                    }
                                }
                            }
                        } else if (qpaVar.m.i1() == fi7Var2.i1()) {
                            i0(fi7Var2.i1(), fi7Var2.r1);
                            arrayList6.remove(i10);
                            qpaVar.d();
                            MediaController.x().c(qpaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (qpaVar.d != null) {
                                    z2 = true;
                                }
                            }
                        } else {
                            i10++;
                        }
                    }
                }
            }
            i7 = i3 + 1;
            i5 = i8;
            arrayList4 = arrayList5;
            j2 = j;
            z = false;
        }
        ArrayList arrayList7 = arrayList4;
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            String str2 = (String) arrayList2.get(i12);
            if (str2.startsWith("http")) {
                wz5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((qpa) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((fi7) arrayList.get(0)).k3() && ((fi7) arrayList.get(0)).D1 != null) {
            k0((fi7) arrayList.get(0));
            return;
        }
        if (arrayList.size() == 1 && ((fi7) arrayList.get(0)).k3() && ((fi7) arrayList.get(0)).e4()) {
            return;
        }
        if (!arrayList.isEmpty() && fi7.p5(((fi7) arrayList.get(0)).k)) {
            i2 = 9;
        } else {
            if (arrayList.isEmpty() || !fi7.m4(((fi7) arrayList.get(0)).k)) {
                i = i5 != 0 ? 1 : 0;
                getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
            }
            i2 = 5;
        }
        i = i2;
        getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
    }

    public final void g0(fi7 fi7Var) {
        if (fi7Var == null || fi7Var.i1() > 0 || fi7Var.r1) {
            return;
        }
        TLRPC.Message message = fi7Var.k;
        int i = message.id;
        SparseArray sparseArray = this.e;
        boolean z = sparseArray.indexOfKey(i) >= 0;
        sparseArray.put(message.id, message);
        if (z || fi7.o3(message)) {
            return;
        }
        long E0 = fi7.E0(message);
        mv6 mv6Var = this.h;
        mv6Var.k(E0, Integer.valueOf(((Integer) mv6Var.g(E0, 0)).intValue() + 1));
        getNotificationCenter().k(j38.p1, new Object[0]);
    }

    public final TLRPC.Message h0(int i, boolean z) {
        if (i > 0) {
            SparseArray sparseArray = this.d;
            TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
            if (message != null) {
                sparseArray.remove(i);
            }
            return message;
        }
        SparseArray sparseArray2 = this.c;
        TLRPC.Message message2 = (TLRPC.Message) sparseArray2.get(i);
        if (message2 != null) {
            sparseArray2.remove(i);
            if (!z) {
                long E0 = fi7.E0(message2);
                mv6 mv6Var = this.f;
                Integer num = (Integer) mv6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        mv6Var.l(E0);
                    } else {
                        mv6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(j38.p1, new Object[0]);
                }
            }
        }
        return message2;
    }

    public final void i0(int i, boolean z) {
        if (i > 0 || z) {
            return;
        }
        SparseArray sparseArray = this.e;
        TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
        if (message != null) {
            sparseArray.remove(i);
            long E0 = fi7.E0(message);
            mv6 mv6Var = this.h;
            Integer num = (Integer) mv6Var.f(E0);
            if (num != null) {
                int intValue = num.intValue() - 1;
                if (intValue <= 0) {
                    mv6Var.l(E0);
                } else {
                    mv6Var.k(E0, Integer.valueOf(intValue));
                }
                getNotificationCenter().k(j38.p1, new Object[0]);
            }
        }
    }

    public final boolean j0(long j, fi7 fi7Var, boolean z) {
        if (fi7Var.i1() < 0) {
            TLRPC.Message message = fi7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionGramTransfer)) {
                boolean z2 = messageAction instanceof TLRPC.TL_messageEncryptedAction;
                int i = j38.r;
                if (z2) {
                    TLRPC.EncryptedChat b1 = getMessagesController().b1(Integer.valueOf((int) (fi7.E0(message) & 4294967295L)));
                    if (b1 == null) {
                        getMessagesStorage().Q0(fi7Var.r1 ? 1 : 0, fi7Var.k);
                        fi7Var.k.send_state = 2;
                        getNotificationCenter().k(j38.L, Integer.valueOf(fi7Var.i1()));
                        c0(fi7Var.i1());
                        return false;
                    }
                    TLRPC.Message message2 = fi7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = fi7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(b1, fi7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(b1, null, fi7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(b1, fi7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(b1, fi7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(b1, null, fi7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                        bga secretChatHelper = getSecretChatHelper();
                        TLRPC.Message message3 = fi7Var.k;
                        secretChatHelper.getClass();
                        if (b1 instanceof TLRPC.TL_encryptedChat) {
                            TLRPC.DecryptedMessage tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                            if (message3 != null) {
                                tL_decryptedMessageService.action = message3.action.encryptedAction;
                            } else {
                                TLRPC.DecryptedMessageAction tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                message3 = secretChatHelper.d(b1, tL_decryptedMessageActionScreenshotMessages);
                                fi7 fi7Var2 = new fi7(secretChatHelper.currentAccount, message3, false, false);
                                fi7Var2.k.send_state = 1;
                                fi7Var2.Y1 = true;
                                secretChatHelper.getMessagesController().E5(0, message3.dialog_id, yz6.r(fi7Var2));
                                secretChatHelper.getNotificationCenter().k(i, new Object[0]);
                            }
                            TLRPC.Message message4 = message3;
                            tL_decryptedMessageService.random_id = message4.random_id;
                            secretChatHelper.j(tL_decryptedMessageService, message4, b1, null, null, null);
                            return true;
                        }
                    } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                            getSecretChatHelper().y(b1, 0, 0, fi7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                            getSecretChatHelper().s(b1, fi7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                            getSecretChatHelper().p(b1, fi7Var.k, 0L);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                            getSecretChatHelper().x(b1, fi7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                            getSecretChatHelper().q(b1, fi7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                            getSecretChatHelper().v(b1, fi7Var.k);
                        }
                    }
                    return true;
                }
                if (messageAction instanceof TLRPC.TL_messageActionScreenshotTaken) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(fi7.E0(fi7Var.k)));
                    int R1 = fi7Var.R1();
                    TLRPC.Message message5 = fi7Var.k;
                    if (a2 != null && R1 != 0 && a2.id != getUserConfig().e()) {
                        TLMethod_messages_sendScreenshotNotification tLMethod_messages_sendScreenshotNotification = new TLMethod_messages_sendScreenshotNotification();
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tLMethod_messages_sendScreenshotNotification.peer = tL_inputPeerUser;
                        tL_inputPeerUser.access_hash = a2.access_hash;
                        tL_inputPeerUser.user_id = a2.id;
                        if (message5 != null) {
                            TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                            tL_inputReplyToMessage.reply_to_msg_id = R1;
                            tLMethod_messages_sendScreenshotNotification.reply_to = tL_inputReplyToMessage;
                            tLMethod_messages_sendScreenshotNotification.random_id = message5.random_id;
                        } else {
                            message5 = new TLRPC.TL_messageService();
                            message5.random_id = D();
                            message5.dialog_id = a2.id;
                            message5.unread = true;
                            message5.out = true;
                            int i2 = getUserConfig().i();
                            message5.id = i2;
                            message5.local_id = i2;
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            message5.from_id = tL_peerUser;
                            tL_peerUser.user_id = getUserConfig().e();
                            message5.flags |= j38.m4;
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            message5.reply_to = tL_messageReplyHeader;
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = R1;
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            message5.peer_id = tL_peerUser2;
                            tL_peerUser2.user_id = a2.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new TLRPC.TL_messageActionScreenshotTaken();
                            getUserConfig().u(false);
                        }
                        tLMethod_messages_sendScreenshotNotification.random_id = message5.random_id;
                        fi7 fi7Var3 = new fi7(this.currentAccount, message5, false, true);
                        fi7Var3.k.send_state = 1;
                        fi7Var3.Y1 = true;
                        getMessagesController().E5(0, message5.dialog_id, yz6.r(fi7Var3));
                        getNotificationCenter().k(i, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().n1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tLMethod_messages_sendScreenshotNotification, fi7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(fi7Var.i1(), fi7Var);
                }
                long E0 = fi7.E0(fi7Var.k);
                TLRPC.Message message6 = fi7Var.k;
                cqa c = cqa.c(null, null, null, null, null, null, null, null, null, null, E0, message6.attachPath, null, null, null, true, fi7Var, null, message6.reply_markup, message6.params, !message6.silent, fi7Var.r1 ? message6.date : 0, 0, 0, null, null, false, false);
                TLRPC.Message message7 = fi7Var.k;
                if (message7 != null) {
                    TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message7.quick_reply_shortcut;
                    if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcut) {
                        c.O = ((TLRPC.TL_inputQuickReplyShortcut) inputQuickReplyShortcut).shortcut;
                    }
                    c.P = fi7.M1(message7);
                    message7 = fi7Var.k;
                    c.S = message7.paid_message_stars;
                }
                c.Z = message7 != null ? message7.ephemeralReceiverBotId : 0L;
                c.S = j;
                q0(c);
                return true;
            }
            if (z) {
                k(fi7Var, null, false);
            }
        } else if (fi7Var.k3()) {
            s(fi7Var, null, null, null, null, null, null, null, true, fi7Var.C2(), fi7Var);
            return false;
        }
        return false;
    }

    public final void k(fi7 fi7Var, TLRPC.Updates updates, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<TLRPC.Update> arrayList;
        if (fi7Var == null) {
            return;
        }
        long E0 = fi7.E0(fi7Var.k);
        long j = fi7Var.k.random_id;
        byte b = 2;
        if (updates != null) {
            ArrayList<TLRPC.Update> arrayList2 = updates.updates;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = 0;
                    break;
                }
                TLRPC.Update update = arrayList2.get(i2);
                i2++;
                TLRPC.Update update2 = update;
                if (update2 instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update2;
                    arrayList = arrayList2;
                    if (tL_updateMessageID.random_id == j) {
                        i = tL_updateMessageID.id;
                        break;
                    }
                } else {
                    arrayList = arrayList2;
                }
                arrayList2 = arrayList;
            }
            for (int i3 = 0; i3 < updates.updates.size(); i3++) {
                TLRPC.Update update3 = updates.updates.get(i3);
                if (update3 instanceof TL_update.TL_updateNewMessage) {
                    TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update3;
                    message2 = tL_updateNewMessage.message;
                    if ((message2.action instanceof TLRPC.TL_messageActionGramTransfer) && message2.out && km3.n(message2.peer_id) == E0 && (i == 0 || message2.id == i)) {
                        updates.updates.remove(i3);
                        Utilities.d.b(new wna(this, tL_updateNewMessage, b));
                        break;
                    }
                }
            }
            message2 = null;
            if (message2 != null) {
                for (int size2 = updates.updates.size() - 1; size2 >= 0; size2--) {
                    TLRPC.Update update4 = updates.updates.get(size2);
                    if ((update4 instanceof TL_update.TL_updateMessageID) && ((TL_update.TL_updateMessageID) update4).random_id == j) {
                        updates.updates.remove(size2);
                    }
                }
            }
            message = message2;
        } else {
            i = 0;
            message = null;
        }
        int i4 = fi7Var.k.local_id;
        if (i4 >= 0) {
            i4 = fi7Var.i1();
        }
        int i5 = i4;
        if (message != null) {
            message.dialog_id = E0;
            message.local_id = 0;
            message.send_state = 0;
            Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
            if (num == null) {
                num = Integer.valueOf(getMessagesStorage().U(E0, true));
                getMessagesController().V.put(Long.valueOf(E0), num);
            }
            message.unread = num.intValue() < message.id;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(message);
            getMessagesStorage().a.b(new wn7(this, j, E0, i5, message, arrayList3, fi7Var));
            return;
        }
        if (fi7Var.i1() > 0) {
            c0(i5);
            h0(i5, false);
            return;
        }
        if (z || i != 0) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new or7(messagesStorage, j, E0, Integer.valueOf(i5), i5, fi7Var.k.date));
            fi7Var.k.send_state = 0;
            fi7Var.M1 = true;
            getNotificationCenter().k(j38.I, Integer.valueOf(i5));
        } else {
            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
            tL_messageService.id = i5;
            tL_messageService.dialog_id = E0;
            getMessagesStorage().Q0(0, tL_messageService);
            fi7Var.k.send_state = 2;
            fi7Var.M1 = true;
            getNotificationCenter().k(j38.L, Integer.valueOf(i5));
        }
        c0(i5);
        h0(i5, false);
    }

    public final void k0(fi7 fi7Var) {
        fi7Var.q1 = true;
        TLRPC.Message message = fi7Var.k;
        message.media = fi7Var.D1;
        message.message = fi7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = fi7Var.F1;
        message.entities = arrayList;
        message.attachPath = fi7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        fi7Var.D1 = null;
        fi7Var.C1 = null;
        fi7Var.F1 = null;
        fi7Var.G1 = null;
        fi7Var.r0 = null;
        fi7Var.D = -1;
        fi7Var.Z5();
        fi7Var.z = null;
        if (fi7Var.D != 0) {
            fi7Var.l0();
        } else {
            fi7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(fi7Var.k);
        getMessagesStorage().n1(arrayList2, false, true, false, 0, false, fi7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(j38.o0, Long.valueOf(fi7.E0(fi7Var.k)), yz6.r(fi7Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(boolean z, fi7 fi7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, yx1 yx1Var) {
        boolean z2;
        int i;
        List list;
        if (fi7Var == null || keyboardButtonProto == null || yx1Var == null) {
            return;
        }
        if (p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            i = 3;
        } else {
            if (!p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                z2 = z;
                i = p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) ? 2 : 0;
                String str = fi7.E0(fi7Var.k) + "_" + fi7Var.i1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
                this.r.put(str, Boolean.TRUE);
                String str2 = fi7.E0(fi7Var.k) + "_" + fi7Var.i1();
                HashMap hashMap = this.s;
                list = (List) hashMap.get(str2);
                if (list == null) {
                    String str3 = fi7.E0(fi7Var.k) + "_" + fi7Var.i1();
                    ArrayList arrayList = new ArrayList();
                    hashMap.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(str);
                TLObject[] tLObjectArr = new TLObject[1];
                qoa qoaVar = new qoa(this, str, list, z2, fi7Var, keyboardButtonProto, yx1Var, twoStepVerificationActivity, tLObjectArr, tL_inputCheckPasswordSRP, z);
                if (!z2) {
                    getMessagesStorage().N(str, qoaVar);
                    return;
                }
                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                if (tL_inlineButtonTypeUrlAuth != null) {
                    TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                    tLMethod_messages_requestUrlAuth.peer = getMessagesController().m1(fi7.E0(fi7Var.k));
                    tLMethod_messages_requestUrlAuth.msg_id = fi7Var.i1();
                    tLMethod_messages_requestUrlAuth.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                    tLMethod_messages_requestUrlAuth.flags |= 2;
                    tLObjectArr[0] = tLMethod_messages_requestUrlAuth;
                    getConnectionsManager().sendRequest(tLMethod_messages_requestUrlAuth, qoaVar, 2);
                    return;
                }
                boolean c = p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class);
                TLRPC.Message message = fi7Var.k;
                if (!c) {
                    if (fi7.o3(message)) {
                        TLMethod_ephemeral_getCallbackAnswer tLMethod_ephemeral_getCallbackAnswer = new TLMethod_ephemeral_getCallbackAnswer();
                        tLMethod_ephemeral_getCallbackAnswer.peer = getMessagesController().m1(fi7.E0(fi7Var.k));
                        tLMethod_ephemeral_getCallbackAnswer.id = fi7Var.T0();
                        tLMethod_ephemeral_getCallbackAnswer.data = keyboardButtonProto.getData();
                        getConnectionsManager().sendRequest(tLMethod_ephemeral_getCallbackAnswer, qoaVar, 2);
                        return;
                    }
                    TLMethod_messages_getBotCallbackAnswer tLMethod_messages_getBotCallbackAnswer = new TLMethod_messages_getBotCallbackAnswer();
                    tLMethod_messages_getBotCallbackAnswer.peer = getMessagesController().m1(fi7.E0(fi7Var.k));
                    tLMethod_messages_getBotCallbackAnswer.msg_id = fi7Var.i1();
                    tLMethod_messages_getBotCallbackAnswer.game = p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class);
                    TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
                    if (tL_inlineButtonTypeCallback != null && tL_inlineButtonTypeCallback.requires_password) {
                        tLMethod_messages_getBotCallbackAnswer.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    if (keyboardButtonProto.getData() != null) {
                        tLMethod_messages_getBotCallbackAnswer.data = keyboardButtonProto.getData();
                    }
                    getConnectionsManager().sendRequest(tLMethod_messages_getBotCallbackAnswer, qoaVar, 2);
                    return;
                }
                if ((message.media.flags & 4) != 0) {
                    TLMethod_payments_getPaymentReceipt tLMethod_payments_getPaymentReceipt = new TLMethod_payments_getPaymentReceipt();
                    tLMethod_payments_getPaymentReceipt.msg_id = fi7Var.k.media.receipt_msg_id;
                    tLMethod_payments_getPaymentReceipt.peer = getMessagesController().p1(fi7Var.k.peer_id);
                    tLObjectArr[0] = tLMethod_payments_getPaymentReceipt;
                    getConnectionsManager().sendRequest(tLMethod_payments_getPaymentReceipt, qoaVar, 2);
                    return;
                }
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.msg_id = fi7Var.i1();
                tL_inputInvoiceMessage.peer = getMessagesController().p1(fi7Var.k.peer_id);
                tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                JSONObject u = sz0.u(null, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                tLObjectArr[0] = tLMethod_payments_getPaymentForm;
                getConnectionsManager().sendRequest(tLMethod_payments_getPaymentForm, qoaVar, 2);
                return;
            }
            i = 1;
        }
        z2 = false;
        String str4 = fi7.E0(fi7Var.k) + "_" + fi7Var.i1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
        this.r.put(str4, Boolean.TRUE);
        String str22 = fi7.E0(fi7Var.k) + "_" + fi7Var.i1();
        HashMap hashMap2 = this.s;
        list = (List) hashMap2.get(str22);
        if (list == null) {
        }
        list.add(str4);
        TLObject[] tLObjectArr2 = new TLObject[1];
        qoa qoaVar2 = new qoa(this, str4, list, z2, fi7Var, keyboardButtonProto, yx1Var, twoStepVerificationActivity, tLObjectArr2, tL_inputCheckPasswordSRP, z);
        if (!z2) {
        }
    }

    public final void n0(fi7 fi7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        if (fi7Var == null || keyboardButtonProto == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(fi7.E0(fi7Var.k));
        sb.append("_");
        sb.append(fi7Var.i1());
        sb.append("_");
        sb.append(Utilities.f(keyboardButtonProto.getData()));
        sb.append("_");
        sb.append(p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) ? "1" : "0");
        this.n.put(sb.toString(), fi7Var);
        this.K.n();
    }

    public final TLRPC.TL_inputReplyToMessage o(TLRPC.TL_messageReplyHeader tL_messageReplyHeader) {
        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
        tL_inputReplyToMessage.reply_to_msg_id = tL_messageReplyHeader.reply_to_msg_id;
        int i = tL_messageReplyHeader.flags;
        if ((i & 2) != 0) {
            tL_inputReplyToMessage.flags |= 1;
            tL_inputReplyToMessage.top_msg_id = tL_messageReplyHeader.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            tL_inputReplyToMessage.flags |= 2;
            tL_inputReplyToMessage.reply_to_peer_id = pq7.v1(this.currentAccount).p1(tL_messageReplyHeader.reply_to_peer_id);
        }
        if (tL_messageReplyHeader.quote) {
            ArrayList<TL_iv.RichText> arrayList = tL_messageReplyHeader.quote_rich;
            if (arrayList != null) {
                tL_inputReplyToMessage.quote_rich = arrayList;
            } else if ((tL_messageReplyHeader.flags & 64) != 0) {
                tL_inputReplyToMessage.flags |= 4;
                tL_inputReplyToMessage.quote_text = tL_messageReplyHeader.quote_text;
            }
            if (arrayList == null && (tL_messageReplyHeader.flags & 128) != 0) {
                tL_inputReplyToMessage.flags |= 8;
                tL_inputReplyToMessage.quote_entities = tL_messageReplyHeader.quote_entities;
            }
            if ((tL_messageReplyHeader.flags & 1024) != 0) {
                tL_inputReplyToMessage.flags |= 16;
                tL_inputReplyToMessage.quote_offset = tL_messageReplyHeader.quote_offset;
            }
        }
        if ((tL_messageReplyHeader.flags & 2048) != 0) {
            tL_inputReplyToMessage.flags |= 64;
            tL_inputReplyToMessage.todo_item_id = tL_messageReplyHeader.todo_item_id;
        }
        byte[] bArr = tL_messageReplyHeader.poll_option;
        if (bArr != null) {
            tL_inputReplyToMessage.poll_option = bArr;
        }
        return tL_inputReplyToMessage;
    }

    public final void o0(TLRPC.InputPeer inputPeer, TLRPC.TL_inputMediaGame tL_inputMediaGame, long j, long j2) {
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer == null || tL_inputMediaGame == null) {
            return;
        }
        TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
        tL_messages_sendMedia.peer = inputPeer;
        boolean z = inputPeer instanceof TLRPC.TL_inputPeerChannel;
        int i = this.currentAccount;
        if (z) {
            tL_messages_sendMedia.silent = pq7.v1(i).c4.getBoolean("silent_" + (-inputPeer.channel_id), false);
        } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
            tL_messages_sendMedia.silent = pq7.v1(i).c4.getBoolean("silent_" + (-inputPeer.chat_id), false);
        } else {
            tL_messages_sendMedia.silent = pq7.v1(i).c4.getBoolean("silent_" + inputPeer.user_id, false);
        }
        tL_messages_sendMedia.random_id = j != 0 ? j : D();
        tL_messages_sendMedia.message = "";
        tL_messages_sendMedia.media = tL_inputMediaGame;
        long M2 = hh2.M(getMessagesController().N0(Long.valueOf(inputPeer.chat_id)), getMessagesController().O0(inputPeer.chat_id), false);
        if (M2 != hwc.h(this.currentAccount).e()) {
            tL_messages_sendMedia.send_as = getMessagesController().m1(M2);
        }
        long P1 = getMessagesController().P1(km3.m(inputPeer));
        if (P1 <= 0) {
            P1 = km3.j(getMessagesController().S2(km3.m(inputPeer)));
        }
        if (P1 > 0) {
            tL_messages_sendMedia.flags |= TLObject.FLAG_21;
            tL_messages_sendMedia.allow_paid_stars = P1;
        }
        if (j2 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + tL_inputMediaGame.getObjectSize() + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(3);
                nativeByteBuffer.writeInt64(j);
                inputPeer.serializeToStream(nativeByteBuffer);
                tL_inputMediaGame.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                tk4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = getMessagesStorage().A(nativeByteBuffer);
                getConnectionsManager().sendRequest(tL_messages_sendMedia, new xz2(this, j2, (byte) 5));
            }
            j2 = getMessagesStorage().A(nativeByteBuffer);
        }
        getConnectionsManager().sendRequest(tL_messages_sendMedia, new xz2(this, j2, (byte) 5));
    }

    public final TLRPC.TL_inputReplyToStory p(TL_stories.StoryItem storyItem) {
        TLRPC.TL_inputReplyToStory tL_inputReplyToStory = new TLRPC.TL_inputReplyToStory();
        tL_inputReplyToStory.story_id = storyItem.id;
        tL_inputReplyToStory.peer = getMessagesController().m1(storyItem.dialogId);
        return tL_inputReplyToStory;
    }

    /* JADX WARN: Code restructure failed: missing block: B:251:0x0848, code lost:
    
        if (r13.contains(java.lang.Integer.valueOf(r0.reply_to_msg_id)) != false) goto L365;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0a82  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0a8e  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0b1d  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0aca  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0996  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int p0(final ArrayList arrayList, long j, final boolean z, final boolean z2, final boolean z3, final int i, final int i2, final fi7 fi7Var, final int i3, long j2, final long j3, final uk7 uk7Var) {
        TLRPC.UserFull b2;
        TLRPC.Chat N0;
        long j4;
        boolean z4;
        boolean z5;
        long j5;
        String str;
        boolean s;
        boolean v;
        boolean o;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        boolean z12;
        boolean z13;
        long j6;
        TLRPC.ChatFull O0;
        ArrayList<Integer> arrayList2;
        long j7;
        TLRPC.Chat chat;
        String str3;
        long j8;
        ArrayList<Long> arrayList3;
        mv6 mv6Var;
        boolean z14;
        ArrayList arrayList4;
        TLRPC.Peer peer;
        ArrayList arrayList5;
        TLRPC.InputPeer inputPeer;
        mv6 mv6Var2;
        int i4;
        int i5;
        int i6;
        TLRPC.TL_message tL_message;
        ArrayList<Long> arrayList6;
        mv6 mv6Var3;
        int i7;
        ArrayList<Integer> arrayList7;
        TLRPC.Chat chat2;
        String str4;
        TLRPC.Message message;
        TLRPC.User a2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer2;
        TLRPC.MessageMedia messageMedia;
        long j9;
        TL_iv.RichMessage richMessage;
        TLRPC.ReplyMarkup replyMarkup;
        long j10;
        TLRPC.Chat chat3;
        long M2;
        String str5;
        long j11;
        ArrayList<Integer> arrayList8;
        boolean z15;
        boolean z16;
        TLRPC.Message message2;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i8;
        TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList<Long> arrayList13;
        boolean z17;
        om7 om7Var;
        TLRPC.Message message3;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.Peer peer3;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        int i9;
        int i10;
        TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        long n;
        int i11;
        int i12;
        int i13;
        final eqa eqaVar = this;
        final long j12 = j;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        long e = eqaVar.getUserConfig().e();
        if (km3.B(j12)) {
            long j13 = j3;
            uk7 uk7Var2 = uk7Var;
            long j14 = eqaVar.getMessagesController().b1(Integer.valueOf((int) j12)).user_id;
            boolean z18 = (!km3.D(j14) || eqaVar.getMessagesController().a2(Long.valueOf(j14)) == null || (b2 = eqaVar.getMessagesController().b2(j14)) == null) ? true : !b2.voice_messages_forbidden;
            int i14 = 0;
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                fi7 fi7Var2 = (fi7) arrayList.get(i15);
                if (!z18) {
                    if (fi7.d5(fi7Var2.k)) {
                        if (i14 == 0) {
                            i14 = 7;
                        }
                    } else if (fi7.u4(fi7Var2.k) && i14 == 0) {
                        i14 = 8;
                    }
                }
            }
            if (i14 == 0) {
                int i16 = 0;
                while (i16 < arrayList.size()) {
                    eqaVar.b0((fi7) arrayList.get(i16), j12, j2, j13, uk7Var2);
                    i16++;
                    eqaVar = this;
                    j12 = j;
                    j13 = j3;
                    uk7Var2 = uk7Var;
                }
            }
            return i14;
        }
        TLRPC.Peer B1 = eqaVar.getMessagesController().B1(j12);
        long P1 = eqaVar.getMessagesController().P1(j12);
        if (P1 <= 0) {
            P1 = km3.j(eqaVar.getMessagesController().S2(j12));
        }
        if (P1 != j2) {
            el.X(eqaVar.currentAccount, j12, Math.max(1, arrayList.size()), new kyc() { // from class: apa
                @Override // kyc
                public final void a(Object obj) {
                    eqa.this.p0(arrayList, j12, z, z2, z3, i, i2, fi7Var, i3, ((Long) obj).longValue(), j3, uk7Var);
                }
            });
            return 0;
        }
        ArrayList arrayList14 = arrayList;
        int i17 = 0;
        int i18 = 1;
        if (!km3.D(j12)) {
            N0 = getMessagesController().N0(Long.valueOf(-j12));
            if (hh2.T(N0)) {
                z4 = N0.signatures;
                boolean z19 = N0.megagroup;
                z5 = !z19;
                j4 = (z19 || !N0.has_link || (O0 = getMessagesController().O0(N0.id)) == null) ? 0L : O0.linked_chat_id;
            } else {
                j4 = 0;
                z4 = false;
                z5 = false;
            }
            if (N0 != null) {
                j5 = j4;
                str = getMessagesController().C0(N0.id, e);
            } else {
                j5 = j4;
                str = null;
            }
            boolean t = hh2.t(N0);
            boolean p = hh2.p(N0);
            boolean u = hh2.u(N0);
            boolean l = hh2.l(N0);
            boolean m = hh2.m(N0);
            boolean r = hh2.r(N0);
            s = hh2.s(N0);
            v = hh2.v(N0);
            o = hh2.o(N0);
            z6 = r;
            z7 = m;
            z8 = l;
            z9 = u;
            z10 = z5;
            z11 = z4;
            str2 = str;
            long j15 = j5;
            z12 = t;
            z13 = p;
            j6 = j15;
        } else {
            if (getMessagesController().a2(Long.valueOf(j12)) == null) {
                return 0;
            }
            boolean z20 = getMessagesController().b2(j12) != null ? !r6.voice_messages_forbidden : true;
            v = z20;
            s = z20;
            j6 = 0;
            z11 = false;
            z10 = false;
            z12 = true;
            z13 = true;
            z9 = true;
            z8 = true;
            z7 = true;
            z6 = true;
            o = true;
            N0 = null;
            str2 = null;
        }
        mv6 mv6Var4 = new mv6();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList<Long> arrayList17 = new ArrayList<>();
        ArrayList<Integer> arrayList18 = new ArrayList<>();
        mv6 mv6Var5 = new mv6();
        TLRPC.InputPeer m1 = getMessagesController().m1(j12);
        boolean z21 = j12 == e;
        int i19 = 0;
        ArrayList arrayList19 = arrayList16;
        ArrayList<Long> arrayList20 = arrayList17;
        ArrayList<Integer> arrayList21 = arrayList18;
        mv6 mv6Var6 = mv6Var5;
        TLRPC.InputPeer inputPeer2 = m1;
        int i20 = 0;
        ArrayList arrayList22 = arrayList15;
        boolean z22 = false;
        while (i19 < arrayList14.size()) {
            fi7 fi7Var3 = (fi7) arrayList14.get(i19);
            if (fi7Var3.i1() <= 0 || fi7Var3.A5()) {
                arrayList2 = arrayList21;
                j7 = e;
                chat = N0;
                str3 = str2;
                j8 = j6;
                arrayList3 = arrayList20;
                mv6Var = mv6Var6;
                z14 = z21;
                arrayList4 = arrayList19;
                peer = B1;
                arrayList5 = arrayList22;
                inputPeer = inputPeer2;
                mv6Var2 = mv6Var4;
                if (fi7Var3.D != 0 || TextUtils.isEmpty(fi7Var3.v)) {
                    j12 = j;
                    i4 = i19;
                } else {
                    TLRPC.MessageMedia messageMedia2 = fi7Var3.k.media;
                    TLRPC.WebPage webPage = messageMedia2 != null ? messageMedia2.webpage : null;
                    i4 = i19;
                    cqa b = cqa.b(fi7Var3.v.toString(), j, null, fi7Var, webPage, webPage != null ? i18 : 0, fi7Var3.k.entities, null, null, z3, i, i2, null, false);
                    j12 = j;
                    b.V = uk7Var;
                    b.T = j3;
                    b.O = fi7.N1(fi7Var3.k);
                    b.P = fi7.M1(fi7Var3.k);
                    q0(b);
                }
            } else {
                if (fi7Var3.E4() || fi7Var3.T2()) {
                    i5 = i19;
                } else {
                    i5 = i19;
                    if (!fi7.F3(fi7Var3.k) && !(fi7.r1(fi7Var3.k) instanceof TLRPC.TL_messageMediaGame)) {
                        i6 = i17;
                        if (!z12 || i6 == 0) {
                            if (!z13) {
                                TLRPC.Message message4 = fi7Var3.k;
                                if ((message4.media instanceof TLRPC.TL_messageMediaPhoto) && !fi7.X4(message4) && i6 == 0) {
                                    if (i20 == 0) {
                                        i12 = hh2.P(16, N0) ? 10 : 12;
                                        j7 = e;
                                        chat = N0;
                                        str3 = str2;
                                        j8 = j6;
                                        i20 = i12;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList19;
                                        peer = B1;
                                        arrayList5 = arrayList22;
                                        inputPeer = inputPeer2;
                                        mv6Var2 = mv6Var4;
                                        i19 = i4 + 1;
                                        arrayList14 = arrayList;
                                        mv6Var4 = mv6Var2;
                                        B1 = peer;
                                        e = j7;
                                        j6 = j8;
                                        N0 = chat;
                                        str2 = str3;
                                        arrayList19 = arrayList4;
                                        i17 = 0;
                                        inputPeer2 = inputPeer;
                                        arrayList22 = arrayList5;
                                        z21 = z14;
                                    }
                                    arrayList2 = arrayList21;
                                    j7 = e;
                                    chat = N0;
                                    str3 = str2;
                                    j8 = j6;
                                    mv6Var = mv6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList19;
                                    peer = B1;
                                    arrayList3 = arrayList20;
                                    arrayList5 = arrayList22;
                                    inputPeer = inputPeer2;
                                    mv6Var2 = mv6Var4;
                                }
                            }
                            if (o && fi7Var3.U3()) {
                                if (i20 == 0) {
                                    i12 = hh2.P(18, N0) ? 19 : 20;
                                    j7 = e;
                                    chat = N0;
                                    str3 = str2;
                                    j8 = j6;
                                    i20 = i12;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList19;
                                    peer = B1;
                                    arrayList5 = arrayList22;
                                    inputPeer = inputPeer2;
                                    mv6Var2 = mv6Var4;
                                    i19 = i4 + 1;
                                    arrayList14 = arrayList;
                                    mv6Var4 = mv6Var2;
                                    B1 = peer;
                                    e = j7;
                                    j6 = j8;
                                    N0 = chat;
                                    str2 = str3;
                                    arrayList19 = arrayList4;
                                    i17 = 0;
                                    inputPeer2 = inputPeer;
                                    arrayList22 = arrayList5;
                                    z21 = z14;
                                }
                                arrayList2 = arrayList21;
                                j7 = e;
                                chat = N0;
                                str3 = str2;
                                j8 = j6;
                                mv6Var = mv6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList19;
                                peer = B1;
                                arrayList3 = arrayList20;
                                arrayList5 = arrayList22;
                                inputPeer = inputPeer2;
                                mv6Var2 = mv6Var4;
                            } else {
                                if (!z9) {
                                    TLRPC.Message message5 = fi7Var3.k;
                                    if ((message5.media instanceof TLRPC.TL_messageMediaPhoto) && fi7.X4(message5) && i6 == 0) {
                                        if (i20 == 0) {
                                            i13 = hh2.P(17, N0) ? 9 : 11;
                                            i20 = i13;
                                            j7 = e;
                                            chat = N0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList19;
                                            peer = B1;
                                            arrayList5 = arrayList22;
                                            inputPeer = inputPeer2;
                                            mv6Var2 = mv6Var4;
                                            i19 = i4 + 1;
                                            arrayList14 = arrayList;
                                            mv6Var4 = mv6Var2;
                                            B1 = peer;
                                            e = j7;
                                            j6 = j8;
                                            N0 = chat;
                                            str2 = str3;
                                            arrayList19 = arrayList4;
                                            i17 = 0;
                                            inputPeer2 = inputPeer;
                                            arrayList22 = arrayList5;
                                            z21 = z14;
                                        }
                                        arrayList2 = arrayList21;
                                        j7 = e;
                                        chat = N0;
                                        str3 = str2;
                                        j8 = j6;
                                        mv6Var = mv6Var6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList19;
                                        peer = B1;
                                        arrayList3 = arrayList20;
                                        arrayList5 = arrayList22;
                                        inputPeer = inputPeer2;
                                        mv6Var2 = mv6Var4;
                                    }
                                }
                                if (!z6) {
                                    TLRPC.MessageMedia messageMedia3 = fi7Var3.k.media;
                                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPoll) {
                                        if (i20 == 0) {
                                            i13 = hh2.P(10, N0) ? 6 : 3;
                                            i20 = i13;
                                            j7 = e;
                                            chat = N0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList19;
                                            peer = B1;
                                            arrayList5 = arrayList22;
                                            inputPeer = inputPeer2;
                                            mv6Var2 = mv6Var4;
                                            i19 = i4 + 1;
                                            arrayList14 = arrayList;
                                            mv6Var4 = mv6Var2;
                                            B1 = peer;
                                            e = j7;
                                            j6 = j8;
                                            N0 = chat;
                                            str2 = str3;
                                            arrayList19 = arrayList4;
                                            i17 = 0;
                                            inputPeer2 = inputPeer;
                                            arrayList22 = arrayList5;
                                            z21 = z14;
                                        }
                                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                                        if (i20 == 0) {
                                            i11 = hh2.P(10, N0) ? 21 : 22;
                                            j7 = e;
                                            chat = N0;
                                            str3 = str2;
                                            j8 = j6;
                                            i20 = i11;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList19;
                                            peer = B1;
                                            arrayList5 = arrayList22;
                                            inputPeer = inputPeer2;
                                            mv6Var2 = mv6Var4;
                                            i19 = i4 + 1;
                                            arrayList14 = arrayList;
                                            mv6Var4 = mv6Var2;
                                            B1 = peer;
                                            e = j7;
                                            j6 = j8;
                                            N0 = chat;
                                            str2 = str3;
                                            arrayList19 = arrayList4;
                                            i17 = 0;
                                            inputPeer2 = inputPeer;
                                            arrayList22 = arrayList5;
                                            z21 = z14;
                                        }
                                    }
                                    arrayList2 = arrayList21;
                                    j7 = e;
                                    chat = N0;
                                    str3 = str2;
                                    j8 = j6;
                                    mv6Var = mv6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList19;
                                    peer = B1;
                                    arrayList3 = arrayList20;
                                    arrayList5 = arrayList22;
                                    inputPeer = inputPeer2;
                                    mv6Var2 = mv6Var4;
                                }
                                if (v && fi7.d5(fi7Var3.k)) {
                                    if (N0 != null) {
                                        if (i20 == 0) {
                                            i13 = hh2.P(20, N0) ? 13 : 14;
                                            i20 = i13;
                                            j7 = e;
                                            chat = N0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList19;
                                            peer = B1;
                                            arrayList5 = arrayList22;
                                            inputPeer = inputPeer2;
                                            mv6Var2 = mv6Var4;
                                            i19 = i4 + 1;
                                            arrayList14 = arrayList;
                                            mv6Var4 = mv6Var2;
                                            B1 = peer;
                                            e = j7;
                                            j6 = j8;
                                            N0 = chat;
                                            str2 = str3;
                                            arrayList19 = arrayList4;
                                            i17 = 0;
                                            inputPeer2 = inputPeer;
                                            arrayList22 = arrayList5;
                                            z21 = z14;
                                        }
                                    } else if (i20 == 0) {
                                        j7 = e;
                                        chat = N0;
                                        str3 = str2;
                                        j8 = j6;
                                        i20 = 7;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList19;
                                        peer = B1;
                                        arrayList5 = arrayList22;
                                        inputPeer = inputPeer2;
                                        mv6Var2 = mv6Var4;
                                        i19 = i4 + 1;
                                        arrayList14 = arrayList;
                                        mv6Var4 = mv6Var2;
                                        B1 = peer;
                                        e = j7;
                                        j6 = j8;
                                        N0 = chat;
                                        str2 = str3;
                                        arrayList19 = arrayList4;
                                        i17 = 0;
                                        inputPeer2 = inputPeer;
                                        arrayList22 = arrayList5;
                                        z21 = z14;
                                    }
                                } else if (s && fi7.u4(fi7Var3.k)) {
                                    if (N0 != null) {
                                        if (i20 == 0) {
                                            i12 = hh2.P(21, N0) ? 15 : 16;
                                            j7 = e;
                                            chat = N0;
                                            str3 = str2;
                                            j8 = j6;
                                            i20 = i12;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList19;
                                            peer = B1;
                                            arrayList5 = arrayList22;
                                            inputPeer = inputPeer2;
                                            mv6Var2 = mv6Var4;
                                            i19 = i4 + 1;
                                            arrayList14 = arrayList;
                                            mv6Var4 = mv6Var2;
                                            B1 = peer;
                                            e = j7;
                                            j6 = j8;
                                            N0 = chat;
                                            str2 = str3;
                                            arrayList19 = arrayList4;
                                            i17 = 0;
                                            inputPeer2 = inputPeer;
                                            arrayList22 = arrayList5;
                                            z21 = z14;
                                        }
                                    } else if (i20 == 0) {
                                        j7 = e;
                                        chat = N0;
                                        str3 = str2;
                                        j8 = j6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList19;
                                        i20 = 8;
                                        peer = B1;
                                        arrayList5 = arrayList22;
                                        inputPeer = inputPeer2;
                                        mv6Var2 = mv6Var4;
                                        i19 = i4 + 1;
                                        arrayList14 = arrayList;
                                        mv6Var4 = mv6Var2;
                                        B1 = peer;
                                        e = j7;
                                        j6 = j8;
                                        N0 = chat;
                                        str2 = str3;
                                        arrayList19 = arrayList4;
                                        i17 = 0;
                                        inputPeer2 = inputPeer;
                                        arrayList22 = arrayList5;
                                        z21 = z14;
                                    }
                                } else if (!z8 || !(fi7Var3.k.media instanceof TLRPC.TL_messageMediaDocument) || i6 != 0) {
                                    tL_message = new TLRPC.TL_message();
                                    if (z || (fi7Var3.k.media instanceof TLRPC.TL_messageMediaWidget)) {
                                        if (fi7.E0(fi7Var3.k) == e || !fi7Var3.B3()) {
                                            arrayList6 = arrayList20;
                                            mv6Var3 = mv6Var6;
                                        } else {
                                            arrayList6 = arrayList20;
                                            mv6Var3 = mv6Var6;
                                            if (fi7Var3.k.from_id.user_id == e) {
                                                i7 = i18;
                                                if (fi7.x3(fi7Var3.k)) {
                                                    TLRPC.TL_messageFwdHeader tL_messageFwdHeader = new TLRPC.TL_messageFwdHeader();
                                                    tL_message.fwd_from = tL_messageFwdHeader;
                                                    TLRPC.Message message6 = fi7Var3.k;
                                                    TLRPC.MessageFwdHeader messageFwdHeader3 = message6.fwd_from;
                                                    if ((messageFwdHeader3.flags & 1) != 0) {
                                                        tL_messageFwdHeader.flags |= 1;
                                                        tL_messageFwdHeader.from_id = messageFwdHeader3.from_id;
                                                    }
                                                    if ((messageFwdHeader3.flags & 32) != 0) {
                                                        tL_messageFwdHeader.flags |= 32;
                                                        tL_messageFwdHeader.from_name = messageFwdHeader3.from_name;
                                                    }
                                                    if ((messageFwdHeader3.flags & 4) != 0) {
                                                        tL_messageFwdHeader.flags |= 4;
                                                        tL_messageFwdHeader.channel_post = messageFwdHeader3.channel_post;
                                                    }
                                                    if ((messageFwdHeader3.flags & 8) != 0) {
                                                        tL_messageFwdHeader.flags |= 8;
                                                        tL_messageFwdHeader.post_author = messageFwdHeader3.post_author;
                                                    }
                                                    if ((j12 == e || z10) && (messageFwdHeader3.flags & 16) != 0 && !uwc.A(fi7.E0(message6))) {
                                                        TLRPC.MessageFwdHeader messageFwdHeader4 = tL_message.fwd_from;
                                                        messageFwdHeader4.flags |= 16;
                                                        TLRPC.MessageFwdHeader messageFwdHeader5 = fi7Var3.k.fwd_from;
                                                        messageFwdHeader4.saved_from_peer = messageFwdHeader5.saved_from_peer;
                                                        messageFwdHeader4.saved_from_msg_id = messageFwdHeader5.saved_from_msg_id;
                                                    }
                                                    tL_message.fwd_from.date = fi7Var3.k.fwd_from.date;
                                                    tL_message.flags = 4;
                                                } else if (i7 == 0) {
                                                    long d1 = fi7Var3.d1();
                                                    TLRPC.TL_messageFwdHeader tL_messageFwdHeader2 = new TLRPC.TL_messageFwdHeader();
                                                    tL_message.fwd_from = tL_messageFwdHeader2;
                                                    tL_messageFwdHeader2.channel_post = fi7Var3.i1();
                                                    tL_message.fwd_from.flags |= 4;
                                                    boolean B3 = fi7Var3.B3();
                                                    TLRPC.MessageFwdHeader messageFwdHeader6 = tL_message.fwd_from;
                                                    if (B3) {
                                                        message = fi7Var3.k;
                                                        messageFwdHeader6.from_id = message.from_id;
                                                        messageFwdHeader6.flags |= 1;
                                                        arrayList7 = arrayList21;
                                                        chat2 = N0;
                                                        str4 = str2;
                                                    } else {
                                                        messageFwdHeader6.from_id = new TLRPC.TL_peerChannel();
                                                        TLRPC.MessageFwdHeader messageFwdHeader7 = tL_message.fwd_from;
                                                        TLRPC.Peer peer4 = messageFwdHeader7.from_id;
                                                        TLRPC.Message message7 = fi7Var3.k;
                                                        arrayList7 = arrayList21;
                                                        TLRPC.Peer peer5 = message7.peer_id;
                                                        chat2 = N0;
                                                        str4 = str2;
                                                        peer4.channel_id = peer5.channel_id;
                                                        messageFwdHeader7.flags |= 1;
                                                        if (message7.post && d1 > 0) {
                                                            TLRPC.Peer peer6 = message7.from_id;
                                                            if (peer6 != null) {
                                                                peer5 = peer6;
                                                            }
                                                            messageFwdHeader7.from_id = peer5;
                                                        }
                                                        message = message7;
                                                    }
                                                    if (message.post_author == null && !fi7Var3.a4() && d1 > 0 && fi7Var3.k.post && (a2 = getMessagesController().a2(Long.valueOf(d1))) != null) {
                                                        tL_message.fwd_from.post_author = j03.m(i17, a2.first_name, a2.last_name);
                                                        tL_message.fwd_from.flags |= 8;
                                                    }
                                                    tL_message.date = fi7Var3.k.date;
                                                    tL_message.flags = 4;
                                                    if (j12 == e && (messageFwdHeader = tL_message.fwd_from) != null) {
                                                        messageFwdHeader.flags |= 16;
                                                        messageFwdHeader.saved_from_msg_id = fi7Var3.i1();
                                                        TLRPC.MessageFwdHeader messageFwdHeader8 = tL_message.fwd_from;
                                                        TLRPC.Message message8 = fi7Var3.k;
                                                        peer2 = message8.peer_id;
                                                        messageFwdHeader8.saved_from_peer = peer2;
                                                        if (peer2.user_id == e) {
                                                            peer2.user_id = fi7.E0(message8);
                                                        }
                                                    }
                                                }
                                                arrayList7 = arrayList21;
                                                chat2 = N0;
                                                str4 = str2;
                                                if (j12 == e) {
                                                    messageFwdHeader.flags |= 16;
                                                    messageFwdHeader.saved_from_msg_id = fi7Var3.i1();
                                                    TLRPC.MessageFwdHeader messageFwdHeader82 = tL_message.fwd_from;
                                                    TLRPC.Message message82 = fi7Var3.k;
                                                    peer2 = message82.peer_id;
                                                    messageFwdHeader82.saved_from_peer = peer2;
                                                    if (peer2.user_id == e) {
                                                    }
                                                }
                                            }
                                        }
                                        i7 = i17;
                                        if (fi7.x3(fi7Var3.k)) {
                                        }
                                        arrayList7 = arrayList21;
                                        chat2 = N0;
                                        str4 = str2;
                                        if (j12 == e) {
                                        }
                                    } else {
                                        arrayList7 = arrayList21;
                                        chat2 = N0;
                                        str4 = str2;
                                        arrayList6 = arrayList20;
                                        mv6Var3 = mv6Var6;
                                    }
                                    if (fi7Var3.n5() && (messageFwdHeader2 = tL_message.fwd_from) != null && messageFwdHeader2.from_id != null) {
                                        messageFwdHeader2.from_id = (TLRPC.Peer) TLObject.deepCopy(fi7Var3.k.peer_id, new oc7((byte) 26));
                                        n = km3.n(fi7Var3.k.from_id);
                                        if (n > 0) {
                                            tL_message.via_bot_id = n;
                                        }
                                    }
                                    HashMap<String, String> hashMap = new HashMap<>();
                                    tL_message.params = hashMap;
                                    hashMap.put("fwd_id", String.valueOf(fi7Var3.i1()));
                                    tL_message.params.put("fwd_peer", String.valueOf(fi7.E0(fi7Var3.k)));
                                    if (!fi7Var3.k.restriction_reason.isEmpty()) {
                                        tL_message.restriction_reason = fi7Var3.k.restriction_reason;
                                        tL_message.flags |= TLObject.FLAG_22;
                                    }
                                    if (z7 && (fi7Var3.k.media instanceof TLRPC.TL_messageMediaWebPage)) {
                                        messageMedia = new TLRPC.TL_messageMediaEmpty();
                                        tL_message.media = messageMedia;
                                    } else {
                                        messageMedia = fi7Var3.k.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
                                            tL_message.media = messageMedia;
                                        } else {
                                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) messageMedia;
                                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = new TLRPC.TL_messageMediaWidget();
                                            tL_messageMediaWidget2.is_copy = i18;
                                            tL_messageMediaWidget2.width = tL_messageMediaWidget.width;
                                            tL_messageMediaWidget2.height = tL_messageMediaWidget.height;
                                            tL_messageMediaWidget2.payload = tL_messageMediaWidget.payload;
                                            tL_messageMediaWidget2.public_data = tL_messageMediaWidget.public_data;
                                            tL_messageMediaWidget2.public_data_hash = tL_messageMediaWidget.public_data_hash;
                                            tL_messageMediaWidget2.widget_id = tL_messageMediaWidget.widget_id;
                                            tL_message.media = tL_messageMediaWidget2;
                                            messageMedia = tL_messageMediaWidget2;
                                        }
                                    }
                                    TLRPC.Message message9 = fi7Var3.k;
                                    tL_message.invert_media = message9.invert_media;
                                    if (messageMedia != null) {
                                        tL_message.flags |= 512;
                                    }
                                    j9 = message9.via_bot_id;
                                    if (j9 != 0) {
                                        tL_message.via_bot_id = j9;
                                        tL_message.flags |= 2048;
                                    }
                                    if (j6 != 0) {
                                        TLRPC.TL_messageReplies tL_messageReplies = new TLRPC.TL_messageReplies();
                                        tL_message.replies = tL_messageReplies;
                                        tL_messageReplies.comments = true;
                                        tL_messageReplies.channel_id = j6;
                                        tL_messageReplies.flags |= 1;
                                        tL_message.flags |= TLObject.FLAG_23;
                                    }
                                    if (z2 || tL_message.media == null) {
                                        tL_message.message = fi7Var3.k.message;
                                    }
                                    richMessage = fi7Var3.k.rich_message;
                                    if (richMessage != null) {
                                        tL_message.flags2 |= TLObject.FLAG_13;
                                        tL_message.rich_message = richMessage;
                                    }
                                    if (tL_message.message == null) {
                                        tL_message.message = "";
                                    }
                                    tL_message.fwd_msg_id = fi7Var3.i1();
                                    TLRPC.Message message10 = fi7Var3.k;
                                    tL_message.attachPath = message10.attachPath;
                                    tL_message.entities = message10.entities;
                                    replyMarkup = message10.reply_markup;
                                    if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                        j8 = j6;
                                    } else {
                                        TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                                        TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup2 = new TLRPC.TL_replyInlineMarkup();
                                        tL_message.reply_markup = tL_replyInlineMarkup2;
                                        int size = tL_replyInlineMarkup.rows.size();
                                        int i21 = 0;
                                        boolean z23 = false;
                                        while (true) {
                                            j8 = j6;
                                            if (i21 >= size) {
                                                break;
                                            }
                                            TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = tL_replyInlineMarkup.rows.get(i21);
                                            int size2 = keyboardInlineButtonRow.buttons.size();
                                            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup3 = tL_replyInlineMarkup;
                                            int i22 = 0;
                                            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow2 = null;
                                            while (true) {
                                                if (i22 >= size2) {
                                                    break;
                                                }
                                                int i23 = size2;
                                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = keyboardInlineButtonRow.buttons.get(i22);
                                                int i24 = i22;
                                                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) p1c.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                                                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow2 = keyboardInlineButtonRow;
                                                if (tL_inlineButtonTypeUrlAuth == null && !p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) && !p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) && !p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                                    z23 = true;
                                                    break;
                                                }
                                                if (tL_inlineButtonTypeUrlAuth != null) {
                                                    TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
                                                    i9 = size;
                                                    TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth2 = new TL_keyboard.TL_inlineButtonTypeUrlAuth();
                                                    tL_keyboardInlineButton.type = tL_inlineButtonTypeUrlAuth2;
                                                    i10 = i21;
                                                    tL_inlineButtonTypeUrlAuth2.flags = tL_inlineButtonTypeUrlAuth.flags;
                                                    tL_keyboardInlineButton.style = keyboardInlineButton.style;
                                                    String str6 = tL_inlineButtonTypeUrlAuth.fwd_text;
                                                    if (str6 != null) {
                                                        tL_inlineButtonTypeUrlAuth2.fwd_text = str6;
                                                        tL_keyboardInlineButton.text = str6;
                                                    } else {
                                                        tL_keyboardInlineButton.text = keyboardInlineButton.text;
                                                    }
                                                    tL_inlineButtonTypeUrlAuth2.url = tL_inlineButtonTypeUrlAuth.url;
                                                    tL_inlineButtonTypeUrlAuth2.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                                                    keyboardInlineButton = tL_keyboardInlineButton;
                                                } else {
                                                    i9 = size;
                                                    i10 = i21;
                                                }
                                                if (tL_keyboardInlineButtonRow2 == null) {
                                                    tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
                                                    tL_replyInlineMarkup2.rows.add(tL_keyboardInlineButtonRow);
                                                } else {
                                                    tL_keyboardInlineButtonRow = tL_keyboardInlineButtonRow2;
                                                }
                                                tL_keyboardInlineButtonRow.buttons.add(keyboardInlineButton);
                                                tL_keyboardInlineButtonRow2 = tL_keyboardInlineButtonRow;
                                                i22 = i24 + 1;
                                                size2 = i23;
                                                keyboardInlineButtonRow = keyboardInlineButtonRow2;
                                                size = i9;
                                                i21 = i10;
                                            }
                                            int i25 = size;
                                            int i26 = i21;
                                            if (z23) {
                                                break;
                                            }
                                            i21 = i26 + 1;
                                            tL_replyInlineMarkup = tL_replyInlineMarkup3;
                                            j6 = j8;
                                            size = i25;
                                        }
                                        if (z23) {
                                            fi7Var3.k.reply_markup = null;
                                            tL_message.flags &= -65;
                                        } else {
                                            tL_message.flags |= 64;
                                        }
                                    }
                                    if (!tL_message.entities.isEmpty()) {
                                        tL_message.flags |= 128;
                                    }
                                    if (tL_message.attachPath == null) {
                                        tL_message.attachPath = "";
                                    }
                                    int i27 = getUserConfig().i();
                                    tL_message.id = i27;
                                    tL_message.local_id = i27;
                                    tL_message.out = true;
                                    j10 = fi7Var3.k.grouped_id;
                                    if (j10 != 0) {
                                        Long l2 = (Long) mv6Var4.f(j10);
                                        if (l2 == null) {
                                            l2 = Long.valueOf(Utilities.b.nextLong());
                                            mv6Var4.k(fi7Var3.k.grouped_id, l2);
                                        }
                                        tL_message.grouped_id = l2.longValue();
                                        tL_message.flags |= 131072;
                                    }
                                    if (B1.channel_id == 0 && z10) {
                                        if (z11) {
                                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                            tL_message.from_id = tL_peerUser;
                                            tL_peerUser.user_id = e;
                                        } else {
                                            tL_message.from_id = B1;
                                        }
                                        tL_message.post = true;
                                        chat3 = chat2;
                                    } else {
                                        chat3 = chat2;
                                        M2 = hh2.M(chat3, getMessagesController().O0(-j12), true);
                                        if (M2 != e) {
                                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                            tL_message.from_id = tL_peerUser2;
                                            tL_peerUser2.user_id = e;
                                            tL_message.flags |= 256;
                                        } else {
                                            tL_message.from_id = getMessagesController().B1(M2);
                                            str5 = str4;
                                            if (str4 != null) {
                                                tL_message.post_author = str5;
                                                tL_message.flags |= 65536;
                                            }
                                            j11 = tL_message.random_id;
                                            if (j11 == 0) {
                                                j11 = D();
                                                tL_message.random_id = j11;
                                            }
                                            Long valueOf = Long.valueOf(j11);
                                            ArrayList<Long> arrayList23 = arrayList6;
                                            arrayList23.add(valueOf);
                                            mv6 mv6Var7 = mv6Var3;
                                            mv6Var7.k(tL_message.random_id, tL_message);
                                            if (fi7.o3(fi7Var3.k)) {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(tL_message.fwd_msg_id));
                                                z15 = z22;
                                            } else {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(fi7Var3.T0()));
                                                z15 = true;
                                            }
                                            tL_message.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                            TLRPC.InputPeer inputPeer3 = inputPeer2;
                                            z16 = inputPeer3 instanceof TLRPC.TL_inputPeerChannel;
                                            if (z16 || !z10) {
                                                str3 = str5;
                                                message2 = fi7Var3.k;
                                                j7 = e;
                                                if ((message2.flags & 1024) != 0 && i == 0) {
                                                    tL_message.views = message2.views;
                                                    tL_message.flags |= 1024;
                                                }
                                                tL_message.unread = true;
                                            } else {
                                                str3 = str5;
                                                if (i == 0) {
                                                    tL_message.views = 1;
                                                    tL_message.flags |= 1024;
                                                }
                                                j7 = e;
                                            }
                                            tL_message.dialog_id = j12;
                                            tL_message.peer_id = B1;
                                            if (!fi7.d5(tL_message) || fi7.u4(tL_message)) {
                                                if (z16 || fi7.w0(fi7Var3.k) == 0) {
                                                    tL_message.media_unread = true;
                                                } else {
                                                    tL_message.media_unread = fi7Var3.k.media_unread;
                                                }
                                            }
                                            if (fi7Var == null && uk7Var == null && (messageReplyHeader = (message3 = fi7Var3.k).reply_to) != null) {
                                                peer3 = messageReplyHeader.reply_to_peer_id;
                                                if (peer3 != null || fi7.J5(peer3, message3.peer_id)) {
                                                    messageReplyHeader2 = fi7Var3.k.reply_to;
                                                    if ((messageReplyHeader2.flags & 16) != 0) {
                                                    }
                                                }
                                                tL_message.flags |= 8;
                                                tL_message.reply_to = fi7Var3.k.reply_to;
                                            }
                                            if (j2 > 0) {
                                                tL_message.flags2 |= 64;
                                                tL_message.paid_message_stars = j2;
                                            }
                                            if (j3 != 0) {
                                                tL_message.saved_peer_id = getMessagesController().B1(j3);
                                                tL_message.flags |= TLObject.FLAG_28;
                                            }
                                            if (uk7Var != null) {
                                                tL_message.suggested_post = uk7Var.c();
                                            }
                                            mv6Var2 = mv6Var4;
                                            fi7 fi7Var4 = new fi7(this.currentAccount, tL_message, true, true);
                                            fi7Var4.r1 = i == 0;
                                            fi7Var4.k.send_state = 1;
                                            fi7Var4.Y1 = true;
                                            ArrayList arrayList24 = arrayList22;
                                            arrayList24.add(fi7Var4);
                                            arrayList9 = arrayList19;
                                            arrayList9.add(tL_message);
                                            TLRPC.Peer peer7 = B1;
                                            chat = chat3;
                                            ygb.v(this.currentAccount, false).b(fi7Var4);
                                            if (fi7Var3.C != null) {
                                                int i28 = 0;
                                                while (i28 < arrayList.size()) {
                                                    arrayList10 = arrayList;
                                                    int i29 = i28;
                                                    if (((fi7) arrayList10.get(i28)).i1() == fi7Var3.C.i1()) {
                                                        TLRPC.Message message11 = fi7Var4.k;
                                                        fi7 fi7Var5 = fi7Var3.C;
                                                        message11.replyMessage = fi7Var5.k;
                                                        fi7Var4.C = fi7Var5;
                                                        break;
                                                    }
                                                    i28 = i29 + 1;
                                                }
                                            }
                                            arrayList10 = arrayList;
                                            e0(tL_message, i == 0);
                                            if (g41.a) {
                                                StringBuilder sb = new StringBuilder("forward message user_id = ");
                                                sb.append(inputPeer3.user_id);
                                                sb.append(" chat_id = ");
                                                sb.append(inputPeer3.chat_id);
                                                sb.append(" channel_id = ");
                                                sb.append(inputPeer3.channel_id);
                                                sb.append(" access_hash = ");
                                                j19.r(inputPeer3.access_hash, sb);
                                            }
                                            if (fi7Var != null && uk7Var == null) {
                                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                                tL_message.reply_to = tL_messageReplyHeader;
                                                tL_messageReplyHeader.flags |= 16;
                                                tL_messageReplyHeader.reply_to_msg_id = fi7Var.i1();
                                                if (fi7Var.p) {
                                                    TLRPC.MessageReplyHeader messageReplyHeader3 = tL_message.reply_to;
                                                    messageReplyHeader3.forum_topic = true;
                                                    messageReplyHeader3.flags |= 8;
                                                }
                                            }
                                            if (arrayList9.size() == 100) {
                                                i8 = i5;
                                                if (i8 != arrayList10.size() - 1 && (i8 == arrayList10.size() - 1 || fi7.E0(((fi7) arrayList10.get(i8 + 1)).k) == fi7.E0(fi7Var3.k))) {
                                                    arrayList4 = arrayList9;
                                                    arrayList3 = arrayList23;
                                                    arrayList2 = arrayList8;
                                                    peer = peer7;
                                                    mv6Var = mv6Var7;
                                                    i18 = 1;
                                                    inputPeer = inputPeer3;
                                                    z14 = z21;
                                                    arrayList5 = arrayList24;
                                                    j12 = j;
                                                    i4 = i8;
                                                    z22 = z15;
                                                }
                                            } else {
                                                i8 = i5;
                                            }
                                            getMessagesStorage().m1(0, i == 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                            getMessagesController().E5(i == 0 ? 1 : 0, j, arrayList24);
                                            getNotificationCenter().k(j38.r, new Object[0]);
                                            getUserConfig().u(false);
                                            tLMethod_messages_forwardMessages = new TLMethod_messages_forwardMessages();
                                            tLMethod_messages_forwardMessages.to_peer = inputPeer3;
                                            tLMethod_messages_forwardMessages.silent = z3 || yz6.w("silent_", j, pq7.v1(this.currentAccount).c4, false);
                                            if (fi7Var != null) {
                                                tLMethod_messages_forwardMessages.top_msg_id = fi7Var.i1();
                                                tLMethod_messages_forwardMessages.flags |= 512;
                                            }
                                            if (i != 0) {
                                                tLMethod_messages_forwardMessages.schedule_date = i;
                                                int i30 = tLMethod_messages_forwardMessages.flags;
                                                tLMethod_messages_forwardMessages.flags = i30 | 1024;
                                                if (i2 != 0) {
                                                    tLMethod_messages_forwardMessages.schedule_repeat_period = i2;
                                                    tLMethod_messages_forwardMessages.flags = i30 | 16778240;
                                                }
                                            }
                                            if (fi7Var3.k.peer_id instanceof TLRPC.TL_peerChannel) {
                                                arrayList11 = arrayList9;
                                                tLMethod_messages_forwardMessages.from_peer = new TLRPC.TL_inputPeerEmpty();
                                            } else {
                                                TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(fi7Var3.k.peer_id.channel_id));
                                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                                tLMethod_messages_forwardMessages.from_peer = tL_inputPeerChannel;
                                                arrayList11 = arrayList9;
                                                tL_inputPeerChannel.channel_id = fi7Var3.k.peer_id.channel_id;
                                                if (N02 != null) {
                                                    tL_inputPeerChannel.access_hash = N02.access_hash;
                                                }
                                            }
                                            tLMethod_messages_forwardMessages.random_id = arrayList23;
                                            tLMethod_messages_forwardMessages.id = arrayList8;
                                            tLMethod_messages_forwardMessages.drop_author = z;
                                            tLMethod_messages_forwardMessages.drop_media_captions = z2;
                                            tLMethod_messages_forwardMessages.with_my_score = arrayList10.size() != 1 && ((fi7) arrayList10.get(0)).k.with_my_score;
                                            tLMethod_messages_forwardMessages.from_ephemeral = z15;
                                            if (i3 >= 0) {
                                                tLMethod_messages_forwardMessages.flags |= TLObject.FLAG_20;
                                                tLMethod_messages_forwardMessages.video_timestamp = i3;
                                            }
                                            if (j2 > 0) {
                                                tLMethod_messages_forwardMessages.flags |= TLObject.FLAG_21;
                                                tLMethod_messages_forwardMessages.allow_paid_stars = tLMethod_messages_forwardMessages.id.size() * j2;
                                            }
                                            if (uk7Var != null) {
                                                tLMethod_messages_forwardMessages.suggested_post = uk7Var.c();
                                                if (fi7Var != null) {
                                                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                                                    tLMethod_messages_forwardMessages.reply_to = tL_inputReplyToMessage;
                                                    tL_inputReplyToMessage.reply_to_msg_id = fi7Var.i1();
                                                }
                                            }
                                            c(tLMethod_messages_forwardMessages, j3);
                                            arrayList12 = new ArrayList(arrayList24);
                                            if (i != 2147483646) {
                                                arrayList13 = arrayList23;
                                                z17 = true;
                                            } else {
                                                arrayList13 = arrayList23;
                                                z17 = false;
                                            }
                                            arrayList2 = arrayList8;
                                            ArrayList arrayList25 = arrayList11;
                                            i18 = 1;
                                            arrayList3 = arrayList13;
                                            inputPeer = inputPeer3;
                                            boolean z24 = z21;
                                            arrayList5 = arrayList24;
                                            mv6Var = mv6Var7;
                                            arrayList4 = arrayList25;
                                            peer = peer7;
                                            z14 = z24;
                                            om7Var = new om7(this, tLMethod_messages_forwardMessages, arrayList12, new bpa(i, j, mv6Var7, fi7Var3, this, arrayList25, arrayList12, peer7, tLMethod_messages_forwardMessages, z17, z24), (byte) 4);
                                            if (ygb.v(this.currentAccount, false).a(tLMethod_messages_forwardMessages, arrayList12, om7Var)) {
                                                om7Var.run();
                                            }
                                            if (i8 != arrayList.size() - 1) {
                                                ArrayList arrayList26 = new ArrayList();
                                                ArrayList arrayList27 = new ArrayList();
                                                ArrayList<Long> arrayList28 = new ArrayList<>();
                                                ArrayList<Integer> arrayList29 = new ArrayList<>();
                                                arrayList5 = arrayList26;
                                                arrayList4 = arrayList27;
                                                arrayList20 = arrayList28;
                                                mv6Var6 = new mv6();
                                                i4 = i8;
                                                z22 = z15;
                                                j12 = j;
                                                arrayList21 = arrayList29;
                                                i19 = i4 + 1;
                                                arrayList14 = arrayList;
                                                mv6Var4 = mv6Var2;
                                                B1 = peer;
                                                e = j7;
                                                j6 = j8;
                                                N0 = chat;
                                                str2 = str3;
                                                arrayList19 = arrayList4;
                                                i17 = 0;
                                                inputPeer2 = inputPeer;
                                                arrayList22 = arrayList5;
                                                z21 = z14;
                                            }
                                            j12 = j;
                                            i4 = i8;
                                            z22 = z15;
                                        }
                                    }
                                    str5 = str4;
                                    j11 = tL_message.random_id;
                                    if (j11 == 0) {
                                    }
                                    Long valueOf2 = Long.valueOf(j11);
                                    ArrayList<Long> arrayList232 = arrayList6;
                                    arrayList232.add(valueOf2);
                                    mv6 mv6Var72 = mv6Var3;
                                    mv6Var72.k(tL_message.random_id, tL_message);
                                    if (fi7.o3(fi7Var3.k)) {
                                    }
                                    tL_message.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                    TLRPC.InputPeer inputPeer32 = inputPeer2;
                                    z16 = inputPeer32 instanceof TLRPC.TL_inputPeerChannel;
                                    if (z16) {
                                    }
                                    str3 = str5;
                                    message2 = fi7Var3.k;
                                    j7 = e;
                                    if ((message2.flags & 1024) != 0) {
                                        tL_message.views = message2.views;
                                        tL_message.flags |= 1024;
                                    }
                                    tL_message.unread = true;
                                    tL_message.dialog_id = j12;
                                    tL_message.peer_id = B1;
                                    if (!fi7.d5(tL_message)) {
                                    }
                                    if (z16) {
                                    }
                                    tL_message.media_unread = true;
                                    if (fi7Var == null) {
                                        peer3 = messageReplyHeader.reply_to_peer_id;
                                        if (peer3 != null) {
                                        }
                                        messageReplyHeader2 = fi7Var3.k.reply_to;
                                        if ((messageReplyHeader2.flags & 16) != 0) {
                                        }
                                    }
                                    if (j2 > 0) {
                                    }
                                    if (j3 != 0) {
                                    }
                                    if (uk7Var != null) {
                                    }
                                    mv6Var2 = mv6Var4;
                                    fi7 fi7Var42 = new fi7(this.currentAccount, tL_message, true, true);
                                    fi7Var42.r1 = i == 0;
                                    fi7Var42.k.send_state = 1;
                                    fi7Var42.Y1 = true;
                                    ArrayList arrayList242 = arrayList22;
                                    arrayList242.add(fi7Var42);
                                    arrayList9 = arrayList19;
                                    arrayList9.add(tL_message);
                                    TLRPC.Peer peer72 = B1;
                                    chat = chat3;
                                    ygb.v(this.currentAccount, false).b(fi7Var42);
                                    if (fi7Var3.C != null) {
                                    }
                                    arrayList10 = arrayList;
                                    e0(tL_message, i == 0);
                                    if (g41.a) {
                                    }
                                    if (fi7Var != null) {
                                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                                        tL_message.reply_to = tL_messageReplyHeader2;
                                        tL_messageReplyHeader2.flags |= 16;
                                        tL_messageReplyHeader2.reply_to_msg_id = fi7Var.i1();
                                        if (fi7Var.p) {
                                        }
                                    }
                                    if (arrayList9.size() == 100) {
                                    }
                                    getMessagesStorage().m1(0, i == 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                    getMessagesController().E5(i == 0 ? 1 : 0, j, arrayList242);
                                    getNotificationCenter().k(j38.r, new Object[0]);
                                    getUserConfig().u(false);
                                    tLMethod_messages_forwardMessages = new TLMethod_messages_forwardMessages();
                                    tLMethod_messages_forwardMessages.to_peer = inputPeer32;
                                    tLMethod_messages_forwardMessages.silent = z3 || yz6.w("silent_", j, pq7.v1(this.currentAccount).c4, false);
                                    if (fi7Var != null) {
                                    }
                                    if (i != 0) {
                                    }
                                    if (fi7Var3.k.peer_id instanceof TLRPC.TL_peerChannel) {
                                    }
                                    tLMethod_messages_forwardMessages.random_id = arrayList232;
                                    tLMethod_messages_forwardMessages.id = arrayList8;
                                    tLMethod_messages_forwardMessages.drop_author = z;
                                    tLMethod_messages_forwardMessages.drop_media_captions = z2;
                                    tLMethod_messages_forwardMessages.with_my_score = arrayList10.size() != 1 && ((fi7) arrayList10.get(0)).k.with_my_score;
                                    tLMethod_messages_forwardMessages.from_ephemeral = z15;
                                    if (i3 >= 0) {
                                    }
                                    if (j2 > 0) {
                                    }
                                    if (uk7Var != null) {
                                    }
                                    c(tLMethod_messages_forwardMessages, j3);
                                    arrayList12 = new ArrayList(arrayList242);
                                    if (i != 2147483646) {
                                    }
                                    arrayList2 = arrayList8;
                                    ArrayList arrayList252 = arrayList11;
                                    i18 = 1;
                                    arrayList3 = arrayList13;
                                    inputPeer = inputPeer32;
                                    boolean z242 = z21;
                                    arrayList5 = arrayList242;
                                    mv6Var = mv6Var72;
                                    arrayList4 = arrayList252;
                                    peer = peer72;
                                    z14 = z242;
                                    om7Var = new om7(this, tLMethod_messages_forwardMessages, arrayList12, new bpa(i, j, mv6Var72, fi7Var3, this, arrayList252, arrayList12, peer72, tLMethod_messages_forwardMessages, z17, z242), (byte) 4);
                                    if (ygb.v(this.currentAccount, false).a(tLMethod_messages_forwardMessages, arrayList12, om7Var)) {
                                    }
                                    if (i8 != arrayList.size() - 1) {
                                    }
                                    j12 = j;
                                    i4 = i8;
                                    z22 = z15;
                                } else if (i20 == 0) {
                                    i11 = hh2.P(19, N0) ? 17 : 18;
                                    j7 = e;
                                    chat = N0;
                                    str3 = str2;
                                    j8 = j6;
                                    i20 = i11;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList19;
                                    peer = B1;
                                    arrayList5 = arrayList22;
                                    inputPeer = inputPeer2;
                                    mv6Var2 = mv6Var4;
                                    i19 = i4 + 1;
                                    arrayList14 = arrayList;
                                    mv6Var4 = mv6Var2;
                                    B1 = peer;
                                    e = j7;
                                    j6 = j8;
                                    N0 = chat;
                                    str2 = str3;
                                    arrayList19 = arrayList4;
                                    i17 = 0;
                                    inputPeer2 = inputPeer;
                                    arrayList22 = arrayList5;
                                    z21 = z14;
                                }
                                arrayList2 = arrayList21;
                                j7 = e;
                                chat = N0;
                                str3 = str2;
                                j8 = j6;
                                mv6Var = mv6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList19;
                                peer = B1;
                                arrayList3 = arrayList20;
                                arrayList5 = arrayList22;
                                inputPeer = inputPeer2;
                                mv6Var2 = mv6Var4;
                            }
                        } else {
                            if (i20 == 0) {
                                i12 = hh2.P(8, N0) ? 4 : i18;
                                j7 = e;
                                chat = N0;
                                str3 = str2;
                                j8 = j6;
                                i20 = i12;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList19;
                                peer = B1;
                                arrayList5 = arrayList22;
                                inputPeer = inputPeer2;
                                mv6Var2 = mv6Var4;
                                i19 = i4 + 1;
                                arrayList14 = arrayList;
                                mv6Var4 = mv6Var2;
                                B1 = peer;
                                e = j7;
                                j6 = j8;
                                N0 = chat;
                                str2 = str3;
                                arrayList19 = arrayList4;
                                i17 = 0;
                                inputPeer2 = inputPeer;
                                arrayList22 = arrayList5;
                                z21 = z14;
                            }
                            arrayList2 = arrayList21;
                            j7 = e;
                            chat = N0;
                            str3 = str2;
                            j8 = j6;
                            mv6Var = mv6Var6;
                            i4 = i5;
                            z14 = z21;
                            arrayList4 = arrayList19;
                            peer = B1;
                            arrayList3 = arrayList20;
                            arrayList5 = arrayList22;
                            inputPeer = inputPeer2;
                            mv6Var2 = mv6Var4;
                        }
                    }
                }
                i6 = i18;
                if (z12) {
                }
                if (!z13) {
                }
                if (o) {
                }
                if (!z9) {
                }
                if (!z6) {
                }
                if (v) {
                }
                if (s) {
                }
                if (!z8) {
                }
                tL_message = new TLRPC.TL_message();
                if (z) {
                }
                if (fi7.E0(fi7Var3.k) == e) {
                }
                arrayList6 = arrayList20;
                mv6Var3 = mv6Var6;
                i7 = i17;
                if (fi7.x3(fi7Var3.k)) {
                }
                arrayList7 = arrayList21;
                chat2 = N0;
                str4 = str2;
                if (j12 == e) {
                }
                if (fi7Var3.n5()) {
                    messageFwdHeader2.from_id = (TLRPC.Peer) TLObject.deepCopy(fi7Var3.k.peer_id, new oc7((byte) 26));
                    n = km3.n(fi7Var3.k.from_id);
                    if (n > 0) {
                    }
                }
                HashMap<String, String> hashMap2 = new HashMap<>();
                tL_message.params = hashMap2;
                hashMap2.put("fwd_id", String.valueOf(fi7Var3.i1()));
                tL_message.params.put("fwd_peer", String.valueOf(fi7.E0(fi7Var3.k)));
                if (!fi7Var3.k.restriction_reason.isEmpty()) {
                }
                if (z7) {
                }
                messageMedia = fi7Var3.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
                }
                TLRPC.Message message92 = fi7Var3.k;
                tL_message.invert_media = message92.invert_media;
                if (messageMedia != null) {
                }
                j9 = message92.via_bot_id;
                if (j9 != 0) {
                }
                if (j6 != 0) {
                }
                if (z2) {
                }
                tL_message.message = fi7Var3.k.message;
                richMessage = fi7Var3.k.rich_message;
                if (richMessage != null) {
                }
                if (tL_message.message == null) {
                }
                tL_message.fwd_msg_id = fi7Var3.i1();
                TLRPC.Message message102 = fi7Var3.k;
                tL_message.attachPath = message102.attachPath;
                tL_message.entities = message102.entities;
                replyMarkup = message102.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                if (!tL_message.entities.isEmpty()) {
                }
                if (tL_message.attachPath == null) {
                }
                int i272 = getUserConfig().i();
                tL_message.id = i272;
                tL_message.local_id = i272;
                tL_message.out = true;
                j10 = fi7Var3.k.grouped_id;
                if (j10 != 0) {
                }
                if (B1.channel_id == 0) {
                }
                chat3 = chat2;
                M2 = hh2.M(chat3, getMessagesController().O0(-j12), true);
                if (M2 != e) {
                }
            }
            arrayList20 = arrayList3;
            mv6Var6 = mv6Var;
            arrayList21 = arrayList2;
            i19 = i4 + 1;
            arrayList14 = arrayList;
            mv6Var4 = mv6Var2;
            B1 = peer;
            e = j7;
            j6 = j8;
            N0 = chat;
            str2 = str3;
            arrayList19 = arrayList4;
            i17 = 0;
            inputPeer2 = inputPeer;
            arrayList22 = arrayList5;
            z21 = z14;
        }
        return i20;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x2707: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:1522:0x2707 */
    public final void q0(cqa r106) {
        /*
            Method dump skipped, instructions count: 11474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eqa.q0(cqa):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(fi7 fi7Var, ArrayList arrayList, pm9 pm9Var, boolean z, boolean z2, e eVar, zs1 zs1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (fi7Var == null || eVar == null) {
            return;
        }
        TLMethod_messages_sendReaction tLMethod_messages_sendReaction = new TLMethod_messages_sendReaction();
        TLRPC.Message message = fi7Var.k;
        if (!message.isThreadMessage || message.fwd_from == null) {
            tLMethod_messages_sendReaction.peer = getMessagesController().m1(fi7.E0(fi7Var.k));
            tLMethod_messages_sendReaction.msg_id = fi7Var.i1();
        } else {
            tLMethod_messages_sendReaction.peer = getMessagesController().m1(fi7Var.d1());
            tLMethod_messages_sendReaction.msg_id = fi7Var.k.fwd_from.saved_from_msg_id;
        }
        tLMethod_messages_sendReaction.add_to_recent = z2;
        if (z2 && pm9Var != null) {
            ArrayList arrayList2 = x57.e0(this.currentAccount).I1;
            if (pm9Var.f != null) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = pm9Var.f;
                tL_reactionCustomEmoji = tL_reactionEmoji;
            } else {
                TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                tL_reactionCustomEmoji2.document_id = pm9Var.g;
                tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
            }
            arrayList2.add(0, tL_reactionCustomEmoji);
        }
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                pm9 pm9Var2 = (pm9) arrayList.get(i);
                if (pm9Var2.g != 0) {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji3.document_id = pm9Var2.g;
                    tLMethod_messages_sendReaction.reaction.add(tL_reactionCustomEmoji3);
                    tLMethod_messages_sendReaction.flags |= 1;
                } else if (pm9Var2.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji2.emoticon = pm9Var2.f;
                    tLMethod_messages_sendReaction.reaction.add(tL_reactionEmoji2);
                    tLMethod_messages_sendReaction.flags |= 1;
                }
            }
        }
        if (z) {
            tLMethod_messages_sendReaction.flags |= 2;
            tLMethod_messages_sendReaction.big = true;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_sendReaction, new al7(this, zs1Var, (byte) 23));
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x0595, code lost:
    
        if (r10.u == false) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x06ce, code lost:
    
        if (r7 == 19) goto L310;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x06f2 A[Catch: Exception -> 0x0896, TryCatch #0 {Exception -> 0x0896, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c4, B:86:0x06c8, B:92:0x06d3, B:94:0x06ee, B:103:0x07c0, B:106:0x07dc, B:112:0x07e9, B:114:0x07ff, B:118:0x0806, B:124:0x0823, B:126:0x0839, B:132:0x0849, B:134:0x085f, B:138:0x0867, B:141:0x087d, B:143:0x06f2, B:145:0x06f8, B:146:0x071d, B:148:0x0730, B:149:0x073a, B:151:0x073e, B:153:0x074e, B:154:0x0756, B:156:0x075d, B:157:0x0768, B:159:0x076c, B:161:0x077e, B:162:0x07a9, B:163:0x0787, B:165:0x079b, B:167:0x07a1, B:169:0x07b0, B:170:0x0733, B:172:0x0737, B:173:0x0712, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f4, B:208:0x050a, B:210:0x0510, B:212:0x0518, B:215:0x051b, B:216:0x04d1, B:218:0x04eb, B:219:0x04f0, B:223:0x053d, B:225:0x0546, B:227:0x054e, B:229:0x055f, B:231:0x0574, B:232:0x057f, B:235:0x0591, B:238:0x059c, B:240:0x05ab, B:243:0x05d9, B:245:0x05f1, B:247:0x05fe, B:248:0x0602, B:250:0x060a, B:252:0x0622, B:254:0x0619, B:256:0x061d, B:257:0x05b6, B:259:0x05d0, B:260:0x05d5, B:265:0x0634, B:268:0x0670, B:271:0x0686, B:273:0x068a, B:275:0x0697, B:276:0x069b, B:277:0x064e, B:279:0x0668, B:280:0x066d, B:283:0x06a9, B:285:0x06b3, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03a9 A[Catch: Exception -> 0x0896, TryCatch #0 {Exception -> 0x0896, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c4, B:86:0x06c8, B:92:0x06d3, B:94:0x06ee, B:103:0x07c0, B:106:0x07dc, B:112:0x07e9, B:114:0x07ff, B:118:0x0806, B:124:0x0823, B:126:0x0839, B:132:0x0849, B:134:0x085f, B:138:0x0867, B:141:0x087d, B:143:0x06f2, B:145:0x06f8, B:146:0x071d, B:148:0x0730, B:149:0x073a, B:151:0x073e, B:153:0x074e, B:154:0x0756, B:156:0x075d, B:157:0x0768, B:159:0x076c, B:161:0x077e, B:162:0x07a9, B:163:0x0787, B:165:0x079b, B:167:0x07a1, B:169:0x07b0, B:170:0x0733, B:172:0x0737, B:173:0x0712, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f4, B:208:0x050a, B:210:0x0510, B:212:0x0518, B:215:0x051b, B:216:0x04d1, B:218:0x04eb, B:219:0x04f0, B:223:0x053d, B:225:0x0546, B:227:0x054e, B:229:0x055f, B:231:0x0574, B:232:0x057f, B:235:0x0591, B:238:0x059c, B:240:0x05ab, B:243:0x05d9, B:245:0x05f1, B:247:0x05fe, B:248:0x0602, B:250:0x060a, B:252:0x0622, B:254:0x0619, B:256:0x061d, B:257:0x05b6, B:259:0x05d0, B:260:0x05d5, B:265:0x0634, B:268:0x0670, B:271:0x0686, B:273:0x068a, B:275:0x0697, B:276:0x069b, B:277:0x064e, B:279:0x0668, B:280:0x066d, B:283:0x06a9, B:285:0x06b3, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03bb A[Catch: Exception -> 0x0896, TryCatch #0 {Exception -> 0x0896, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c4, B:86:0x06c8, B:92:0x06d3, B:94:0x06ee, B:103:0x07c0, B:106:0x07dc, B:112:0x07e9, B:114:0x07ff, B:118:0x0806, B:124:0x0823, B:126:0x0839, B:132:0x0849, B:134:0x085f, B:138:0x0867, B:141:0x087d, B:143:0x06f2, B:145:0x06f8, B:146:0x071d, B:148:0x0730, B:149:0x073a, B:151:0x073e, B:153:0x074e, B:154:0x0756, B:156:0x075d, B:157:0x0768, B:159:0x076c, B:161:0x077e, B:162:0x07a9, B:163:0x0787, B:165:0x079b, B:167:0x07a1, B:169:0x07b0, B:170:0x0733, B:172:0x0737, B:173:0x0712, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f4, B:208:0x050a, B:210:0x0510, B:212:0x0518, B:215:0x051b, B:216:0x04d1, B:218:0x04eb, B:219:0x04f0, B:223:0x053d, B:225:0x0546, B:227:0x054e, B:229:0x055f, B:231:0x0574, B:232:0x057f, B:235:0x0591, B:238:0x059c, B:240:0x05ab, B:243:0x05d9, B:245:0x05f1, B:247:0x05fe, B:248:0x0602, B:250:0x060a, B:252:0x0622, B:254:0x0619, B:256:0x061d, B:257:0x05b6, B:259:0x05d0, B:260:0x05d5, B:265:0x0634, B:268:0x0670, B:271:0x0686, B:273:0x068a, B:275:0x0697, B:276:0x069b, B:277:0x064e, B:279:0x0668, B:280:0x066d, B:283:0x06a9, B:285:0x06b3, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06c8 A[Catch: Exception -> 0x0896, TryCatch #0 {Exception -> 0x0896, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c4, B:86:0x06c8, B:92:0x06d3, B:94:0x06ee, B:103:0x07c0, B:106:0x07dc, B:112:0x07e9, B:114:0x07ff, B:118:0x0806, B:124:0x0823, B:126:0x0839, B:132:0x0849, B:134:0x085f, B:138:0x0867, B:141:0x087d, B:143:0x06f2, B:145:0x06f8, B:146:0x071d, B:148:0x0730, B:149:0x073a, B:151:0x073e, B:153:0x074e, B:154:0x0756, B:156:0x075d, B:157:0x0768, B:159:0x076c, B:161:0x077e, B:162:0x07a9, B:163:0x0787, B:165:0x079b, B:167:0x07a1, B:169:0x07b0, B:170:0x0733, B:172:0x0737, B:173:0x0712, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f4, B:208:0x050a, B:210:0x0510, B:212:0x0518, B:215:0x051b, B:216:0x04d1, B:218:0x04eb, B:219:0x04f0, B:223:0x053d, B:225:0x0546, B:227:0x054e, B:229:0x055f, B:231:0x0574, B:232:0x057f, B:235:0x0591, B:238:0x059c, B:240:0x05ab, B:243:0x05d9, B:245:0x05f1, B:247:0x05fe, B:248:0x0602, B:250:0x060a, B:252:0x0622, B:254:0x0619, B:256:0x061d, B:257:0x05b6, B:259:0x05d0, B:260:0x05d5, B:265:0x0634, B:268:0x0670, B:271:0x0686, B:273:0x068a, B:275:0x0697, B:276:0x069b, B:277:0x064e, B:279:0x0668, B:280:0x066d, B:283:0x06a9, B:285:0x06b3, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x06d3 A[Catch: Exception -> 0x0896, TryCatch #0 {Exception -> 0x0896, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c4, B:86:0x06c8, B:92:0x06d3, B:94:0x06ee, B:103:0x07c0, B:106:0x07dc, B:112:0x07e9, B:114:0x07ff, B:118:0x0806, B:124:0x0823, B:126:0x0839, B:132:0x0849, B:134:0x085f, B:138:0x0867, B:141:0x087d, B:143:0x06f2, B:145:0x06f8, B:146:0x071d, B:148:0x0730, B:149:0x073a, B:151:0x073e, B:153:0x074e, B:154:0x0756, B:156:0x075d, B:157:0x0768, B:159:0x076c, B:161:0x077e, B:162:0x07a9, B:163:0x0787, B:165:0x079b, B:167:0x07a1, B:169:0x07b0, B:170:0x0733, B:172:0x0737, B:173:0x0712, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f4, B:208:0x050a, B:210:0x0510, B:212:0x0518, B:215:0x051b, B:216:0x04d1, B:218:0x04eb, B:219:0x04f0, B:223:0x053d, B:225:0x0546, B:227:0x054e, B:229:0x055f, B:231:0x0574, B:232:0x057f, B:235:0x0591, B:238:0x059c, B:240:0x05ab, B:243:0x05d9, B:245:0x05f1, B:247:0x05fe, B:248:0x0602, B:250:0x060a, B:252:0x0622, B:254:0x0619, B:256:0x061d, B:257:0x05b6, B:259:0x05d0, B:260:0x05d5, B:265:0x0634, B:268:0x0670, B:271:0x0686, B:273:0x068a, B:275:0x0697, B:276:0x069b, B:277:0x064e, B:279:0x0668, B:280:0x066d, B:283:0x06a9, B:285:0x06b3, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x07b5  */
    /* JADX WARN: Type inference failed for: r7v13, types: [org.telegram.tgnet.TLMethod, org.telegram.tlgen.TLMethod_messages_editMessage] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [org.telegram.tgnet.TLMethod, org.telegram.tlgen.TLMethod_messages_addPollAnswer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(fi7 fi7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, TLRPC.TL_photo tL_photo, n0d n0dVar, TLRPC.TL_document tL_document, String str, TLRPC.PhotoSize photoSize, HashMap hashMap, boolean z, boolean z2, Object obj) {
        Object obj2;
        boolean z3;
        char c;
        Object obj3;
        HashMap hashMap2;
        n0d n0dVar2;
        char c2;
        TLRPC.TL_document tL_document2;
        String str2;
        n0d n0dVar3;
        String str3;
        char c3;
        char c4;
        long j;
        HashMap hashMap3;
        TLRPC.InputMedia inputMedia;
        boolean z4;
        TLRPC.InputMedia inputMedia2;
        qpa qpaVar;
        TLRPC.InputMedia inputMedia3;
        boolean z5;
        n0d n0dVar4;
        TLRPC.InputMedia inputMedia4;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.InputMedia inputMedia5;
        String str4;
        TLRPC.InputMedia inputMedia6;
        String str5;
        boolean z9;
        TLMethod_messages_editMessage tLMethod_messages_editMessage;
        TLMethod tLMethod;
        TLRPC.InputMedia inputMedia7;
        boolean z10;
        TLRPC.TL_forumTopic tL_forumTopic;
        char c5;
        TLRPC.EncryptedChat b1;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        TLRPC.TL_document tL_document3 = tL_document;
        String str6 = str;
        if (fi7Var == null) {
            return;
        }
        HashMap hashMap4 = hashMap == null ? new HashMap() : hashMap;
        TLRPC.Message message = fi7Var.k;
        fi7Var.q1 = false;
        try {
            long D0 = fi7Var.D0();
            boolean z11 = !km3.B(D0) || ((b1 = getMessagesController().b1(Integer.valueOf(km3.h(D0)))) != null && cn.Z0(b1.layer) >= 101);
            if (z) {
                TLRPC.MessageMedia messageMedia = fi7Var.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    n0dVar2 = n0dVar;
                    c5 = 1;
                } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    tL_photo2 = (TLRPC.TL_photo) messageMedia.photo;
                    n0dVar2 = n0dVar;
                    c5 = 2;
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    tL_document3 = (TLRPC.TL_document) messageMedia.document;
                    c5 = (fi7.W4(tL_document3) || n0dVar != null) ? (char) 3 : (char) 7;
                    n0dVar2 = fi7Var.r0;
                } else {
                    n0dVar2 = n0dVar;
                    c5 = messageMedia instanceof TLRPC.TL_messageMediaToDo ? '\n' : (char) 65535;
                }
                hashMap2 = message.params;
                obj3 = (obj == null && hashMap2 != null && hashMap2.containsKey("parentObject")) ? hashMap2.get("parentObject") : obj;
                fi7Var.y1 = message.message;
                fi7Var.z1 = message.entities;
                obj2 = "originalPath";
                z3 = z11;
                c = c5;
                str6 = message.attachPath;
            } else {
                TLRPC.MessageMedia messageMedia2 = message.media;
                fi7Var.D1 = messageMedia2;
                fi7Var.C1 = message.message;
                fi7Var.F1 = message.entities;
                fi7Var.G1 = message.attachPath;
                if (messageMedia2 == null) {
                    new TLRPC.TL_messageMediaEmpty();
                }
                SerializedData serializedData = new SerializedData(true);
                A0(message, serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.length());
                A0(message, serializedData2);
                hashMap4.put("prevMedia", Base64.encodeToString(serializedData2.toByteArray(), 0));
                serializedData2.cleanup();
                if (tL_inputPollAnswer != null) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) message.media;
                    TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                    obj2 = "originalPath";
                    tL_pollAnswer.text = tL_inputPollAnswer.text;
                    tL_pollAnswer.option = tL_inputPollAnswer.option;
                    int size = tL_messageMediaPoll.poll.answers.size();
                    tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                    fi7Var.E1 = tL_document3;
                    if (tL_photo2 != null) {
                        TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
                        tL_pollAnswer.media = tL_messageMediaPhoto;
                        tL_messageMediaPhoto.flags |= 3;
                        tL_messageMediaPhoto.photo = tL_photo2;
                        tL_messageMediaPhoto.spoiler = z2;
                        if (str6 == null || str6.length() <= 0 || !str6.startsWith("http")) {
                            ArrayList<TLRPC.PhotoSize> arrayList = tL_photo2.sizes;
                            TLRPC.FileLocation fileLocation = arrayList.get(arrayList.size() - 1).location;
                            ok4.I(this.currentAccount);
                            message.attachPath = ok4.N(fileLocation, true).toString();
                            ok4.I(this.currentAccount);
                            jy8.j(message, ok4.N(fileLocation, true).toString(), size);
                        } else {
                            message.attachPath = str6;
                            jy8.j(message, str6, size);
                        }
                        z3 = z11;
                        c2 = 2;
                    } else if (tL_document3 != null) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                        tL_pollAnswer.media = tL_messageMediaDocument;
                        z3 = z11;
                        tL_messageMediaDocument.flags |= 3;
                        tL_messageMediaDocument.document = tL_document3;
                        tL_messageMediaDocument.spoiler = z2;
                        c2 = (fi7.W4(tL_document3) || n0dVar != null) ? (char) 3 : (char) 7;
                        if (n0dVar != null) {
                            hashMap4.put("ve", n0dVar.a());
                        }
                        message.attachPath = str6;
                        jy8.j(message, str6, size);
                        if (photoSize instanceof tz5) {
                            TLRPC.MessageMedia messageMedia3 = tL_pollAnswer.media;
                            messageMedia3.flags |= 512;
                            messageMedia3.video_cover = ((tz5) photoSize).a;
                        } else if (photoSize != null) {
                            TLRPC.TL_photo tL_photo3 = new TLRPC.TL_photo();
                            tL_photo3.date = getConnectionsManager().getCurrentTime();
                            tL_photo3.sizes.add(photoSize);
                            tL_photo3.file_reference = new byte[0];
                            TLRPC.MessageMedia messageMedia4 = tL_pollAnswer.media;
                            messageMedia4.video_cover = tL_photo3;
                            messageMedia4.flags |= 512;
                        }
                    } else {
                        z3 = z11;
                        c2 = tL_inputPollAnswer.input_media != null ? (char) 11 : (char) 1;
                    }
                    c = c2;
                } else {
                    obj2 = "originalPath";
                    z3 = z11;
                    if (tL_photo2 != null) {
                        TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto2 = new TLRPC.TL_messageMediaPhoto();
                        message.media = tL_messageMediaPhoto2;
                        tL_messageMediaPhoto2.flags |= 3;
                        tL_messageMediaPhoto2.photo = tL_photo2;
                        tL_messageMediaPhoto2.spoiler = z2;
                        if (str6 == null || str6.length() <= 0 || !str6.startsWith("http")) {
                            ArrayList<TLRPC.PhotoSize> arrayList2 = tL_photo2.sizes;
                            TLRPC.FileLocation fileLocation2 = arrayList2.get(arrayList2.size() - 1).location;
                            ok4.I(this.currentAccount);
                            message.attachPath = ok4.N(fileLocation2, true).toString();
                        } else {
                            message.attachPath = str6;
                        }
                        c = 2;
                    } else if (tL_document3 != null) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument2 = new TLRPC.TL_messageMediaDocument();
                        message.media = tL_messageMediaDocument2;
                        tL_messageMediaDocument2.flags |= 3;
                        tL_messageMediaDocument2.document = tL_document3;
                        tL_messageMediaDocument2.spoiler = z2;
                        c = (fi7.W4(tL_document3) || n0dVar != null) ? (char) 3 : (char) 7;
                        if (n0dVar != null) {
                            hashMap4.put("ve", n0dVar.a());
                        }
                        message.attachPath = str6;
                        if (photoSize instanceof tz5) {
                            TLRPC.MessageMedia messageMedia5 = message.media;
                            messageMedia5.flags |= 512;
                            messageMedia5.video_cover = ((tz5) photoSize).a;
                        } else if (photoSize != null) {
                            TLRPC.TL_photo tL_photo4 = new TLRPC.TL_photo();
                            tL_photo4.date = getConnectionsManager().getCurrentTime();
                            tL_photo4.sizes.add(photoSize);
                            tL_photo4.file_reference = new byte[0];
                            TLRPC.MessageMedia messageMedia6 = message.media;
                            messageMedia6.video_cover = tL_photo4;
                            messageMedia6.flags |= 512;
                        }
                    } else {
                        c = fi7Var.k.media instanceof TLRPC.TL_messageMediaToDo ? '\n' : (char) 1;
                    }
                }
                message.params = hashMap4;
                message.send_state = 3;
                message.errorNewPriceStars = 0L;
                message.errorAllowedPriceStars = 0L;
                obj3 = obj;
                hashMap2 = hashMap4;
                n0dVar2 = n0dVar;
            }
            String str7 = message.attachPath;
            if (str7 == null) {
                str7 = "";
                message.attachPath = "";
            }
            message.local_id = 0;
            int i = fi7Var.D;
            n0d n0dVar5 = n0dVar2;
            if ((i == 3 || n0dVar5 != null || i == 2) && !TextUtils.isEmpty(str7)) {
                fi7Var.y0 = true;
            }
            n0d n0dVar6 = fi7Var.r0;
            if (n0dVar6 == null || n0dVar5 != null) {
                n0dVar6 = n0dVar5;
            }
            if (z) {
                tL_document2 = tL_document3;
                str2 = str6;
                n0dVar3 = n0dVar6;
            } else {
                CharSequence charSequence = fi7Var.y1;
                if (charSequence != null) {
                    String str8 = message.message;
                    String charSequence2 = charSequence.toString();
                    message.message = charSequence2;
                    fi7Var.z = null;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = fi7Var.z1;
                    n0dVar3 = n0dVar6;
                    if (c == 1) {
                        if (arrayList3 != null) {
                            message.entities = arrayList3;
                            message.flags |= 128;
                        } else if (!TextUtils.equals(str8, charSequence2)) {
                            message.flags &= -129;
                        }
                        TLRPC.Message message2 = fi7Var.k;
                        if (message2 != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                            fi7Var.l0();
                        }
                        tL_document2 = tL_document3;
                    } else {
                        if (arrayList3 != null) {
                            message.entities = arrayList3;
                            message.flags |= 128;
                            tL_document2 = tL_document3;
                            z10 = z3;
                        } else {
                            tL_document2 = tL_document3;
                            z10 = z3;
                            ArrayList<TLRPC.MessageEntity> Z = getMediaDataController().Z(new CharSequence[]{fi7Var.y1}, z10, true);
                            if (Z != null && !Z.isEmpty()) {
                                message.entities = Z;
                                message.flags |= 128;
                            } else if (!TextUtils.equals(str8, message.message)) {
                                message.flags &= -129;
                            }
                        }
                        fi7Var.l0();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(message);
                        getMessagesStorage().m1(0, fi7Var.r1 ? 1 : 0, 0L, arrayList4, false);
                        qjc qjcVar = getMessagesController().m4;
                        z3 = z10;
                        str2 = str6;
                        tL_forumTopic = (TLRPC.TL_forumTopic) qjcVar.e.f(qjc.q(message.id, -message.dialog_id));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = message;
                            qjcVar.z(-message.dialog_id, true);
                        }
                        fi7Var.D = -1;
                        fi7Var.Z5();
                        if (c == 1) {
                            TLRPC.MessageMedia messageMedia7 = fi7Var.k.media;
                            if ((messageMedia7 instanceof TLRPC.TL_messageMediaPhoto) || (messageMedia7 instanceof TLRPC.TL_messageMediaDocument)) {
                                fi7Var.l0();
                            } else {
                                fi7Var.S1 = false;
                                fi7Var.J();
                            }
                        }
                        fi7Var.Q(tL_inputPollAnswer == null);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(fi7Var);
                        getNotificationCenter().k(j38.o0, Long.valueOf(D0), arrayList5);
                    }
                } else {
                    tL_document2 = tL_document3;
                    n0dVar3 = n0dVar6;
                }
                z10 = z3;
                ArrayList arrayList42 = new ArrayList();
                arrayList42.add(message);
                getMessagesStorage().m1(0, fi7Var.r1 ? 1 : 0, 0L, arrayList42, false);
                qjc qjcVar2 = getMessagesController().m4;
                z3 = z10;
                str2 = str6;
                tL_forumTopic = (TLRPC.TL_forumTopic) qjcVar2.e.f(qjc.q(message.id, -message.dialog_id));
                if (tL_forumTopic != null) {
                }
                fi7Var.D = -1;
                fi7Var.Z5();
                if (c == 1) {
                }
                fi7Var.Q(tL_inputPollAnswer == null);
                ArrayList arrayList52 = new ArrayList();
                arrayList52.add(fi7Var);
                getNotificationCenter().k(j38.o0, Long.valueOf(D0), arrayList52);
            }
            if (hashMap2 != null) {
                Object obj4 = obj2;
                if (hashMap2.containsKey(obj4)) {
                    str3 = (String) hashMap2.get(obj4);
                    char c6 = '\b';
                    if ((c >= 1 || c > 3) && ((c < 5 || c > '\b') && c != '\n')) {
                        c3 = 11;
                        if (c == 11) {
                            return;
                        }
                    } else {
                        c3 = 11;
                    }
                    if (c != c3) {
                        if (c != 1) {
                            if (c == 2) {
                                TLRPC.InputMedia tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                                tL_inputMediaUploadedPhoto.spoiler = z2;
                                if (hashMap2 == null || (str5 = (String) hashMap2.get("masks")) == null) {
                                    c4 = '\b';
                                } else {
                                    SerializedData serializedData3 = new SerializedData(Utilities.v(str5));
                                    boolean z12 = false;
                                    int readInt32 = serializedData3.readInt32(false);
                                    int i2 = 0;
                                    while (true) {
                                        c4 = c6;
                                        if (i2 >= readInt32) {
                                            break;
                                        }
                                        tL_inputMediaUploadedPhoto.stickers.add(TLRPC.InputDocument.TLdeserialize(serializedData3, serializedData3.readInt32(z12), z12));
                                        i2++;
                                        readInt32 = readInt32;
                                        c6 = c4;
                                        z12 = false;
                                    }
                                    tL_inputMediaUploadedPhoto.flags |= 1;
                                    serializedData3.cleanup();
                                }
                                if (tL_photo2.access_hash == 0) {
                                    inputMedia6 = tL_inputMediaUploadedPhoto;
                                    z5 = true;
                                } else {
                                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tL_inputMediaPhoto.id = tL_inputPhoto;
                                    tL_inputPhoto.id = tL_photo2.id;
                                    tL_inputPhoto.access_hash = tL_photo2.access_hash;
                                    byte[] bArr = tL_photo2.file_reference;
                                    tL_inputPhoto.file_reference = bArr;
                                    if (bArr == null) {
                                        tL_inputPhoto.file_reference = new byte[0];
                                    }
                                    tL_inputMediaPhoto.spoiler = z2;
                                    inputMedia6 = tL_inputMediaPhoto;
                                    z5 = false;
                                }
                                j = D0;
                                qpa qpaVar2 = new qpa(this, j);
                                qpaVar2.e = (byte) 0;
                                qpaVar2.m = fi7Var;
                                qpaVar2.f = str3;
                                qpaVar2.K = obj3;
                                qpaVar2.t = tL_inputMediaUploadedPhoto;
                                qpaVar2.p = z5;
                                if (str2 != null && str2.length() > 0) {
                                    String str9 = str2;
                                    if (str9.startsWith("http")) {
                                        qpaVar2.l = str9;
                                        inputMedia3 = inputMedia6;
                                        qpaVar = qpaVar2;
                                        hashMap3 = hashMap2;
                                    }
                                }
                                qpaVar2.g = tL_photo2.sizes.get(r10.size() - 1);
                                qpaVar2.h = tL_photo2;
                                inputMedia3 = inputMedia6;
                                qpaVar = qpaVar2;
                                hashMap3 = hashMap2;
                            } else {
                                c4 = '\b';
                                j = D0;
                                if (c == 3) {
                                    TLRPC.InputMedia tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                                    tL_inputMediaUploadedDocument.spoiler = z2;
                                    if (hashMap2 != null && (str4 = (String) hashMap2.get("masks")) != null) {
                                        SerializedData serializedData4 = new SerializedData(Utilities.v(str4));
                                        boolean z13 = false;
                                        int readInt322 = serializedData4.readInt32(false);
                                        int i3 = 0;
                                        while (i3 < readInt322) {
                                            tL_inputMediaUploadedDocument.stickers.add(TLRPC.InputDocument.TLdeserialize(serializedData4, serializedData4.readInt32(z13), z13));
                                            i3++;
                                            readInt322 = readInt322;
                                            z13 = false;
                                        }
                                        tL_inputMediaUploadedDocument.flags |= 1;
                                        serializedData4.cleanup();
                                    }
                                    TLRPC.TL_document tL_document4 = tL_document2;
                                    tL_inputMediaUploadedDocument.mime_type = tL_document4.mime_type;
                                    tL_inputMediaUploadedDocument.attributes = tL_document4.attributes;
                                    if (fi7Var.C3()) {
                                        n0dVar4 = n0dVar3;
                                    } else {
                                        if (n0dVar3 != null) {
                                            n0dVar4 = n0dVar3;
                                        } else {
                                            n0dVar4 = n0dVar3;
                                        }
                                        tL_inputMediaUploadedDocument.nosound_video = true;
                                        boolean z14 = g41.a;
                                        tk4.b("nosound_video = true");
                                    }
                                    hashMap3 = hashMap2;
                                    if (tL_document4.access_hash == 0) {
                                        inputMedia4 = tL_inputMediaUploadedDocument;
                                        z6 = true;
                                    } else {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                                        tL_inputMediaDocument.id = tL_inputDocument;
                                        tL_inputDocument.id = tL_document4.id;
                                        tL_inputDocument.access_hash = tL_document4.access_hash;
                                        byte[] bArr2 = tL_document4.file_reference;
                                        tL_inputDocument.file_reference = bArr2;
                                        if (bArr2 == null) {
                                            tL_inputDocument.file_reference = new byte[0];
                                        }
                                        tL_inputMediaDocument.spoiler = z2;
                                        inputMedia4 = tL_inputMediaDocument;
                                        z6 = false;
                                    }
                                    qpaVar = new qpa(this, j);
                                    qpaVar.e = (byte) 1;
                                    qpaVar.m = fi7Var;
                                    qpaVar.f = str3;
                                    qpaVar.K = obj3;
                                    qpaVar.t = tL_inputMediaUploadedDocument;
                                    if (!tL_document4.thumbs.isEmpty()) {
                                        TLRPC.PhotoSize photoSize2 = tL_document4.thumbs.get(0);
                                        if (!(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                                            qpaVar.g = photoSize2;
                                            qpaVar.h = tL_document4;
                                        }
                                    }
                                    qpaVar.o = n0dVar4;
                                    if (photoSize instanceof tz5) {
                                        tL_inputMediaUploadedDocument.video_cover = ((tz5) photoSize).b;
                                        tL_inputMediaUploadedDocument.flags |= 64;
                                    } else if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                                        qpaVar.i = photoSize;
                                        z7 = true;
                                        qpaVar.p = z6;
                                        qpaVar.q = z7;
                                        z5 = z6;
                                        z8 = z7;
                                        inputMedia5 = inputMedia4;
                                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                        TLRPC.InputMedia inputMedia8 = inputMedia5;
                                        if (z9) {
                                            int i4 = fi7Var.D;
                                            if (i4 != 0) {
                                                inputMedia8 = inputMedia5;
                                            }
                                            inputMedia8 = null;
                                        }
                                        if (tL_inputPollAnswer == null) {
                                            tLMethod = new TLMethod_messages_addPollAnswer();
                                            tL_inputPollAnswer.input_media = inputMedia8;
                                            tLMethod.answer = tL_inputPollAnswer;
                                            tLMethod.msg_id = fi7Var.i1();
                                            tLMethod.peer = getMessagesController().m1(j);
                                            if (qpaVar != null) {
                                                qpaVar.c = tLMethod;
                                            }
                                        } else {
                                            if (fi7Var.n3()) {
                                                TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
                                                tL_editMessage.id = fi7.T(fi7Var.i1());
                                                tL_editMessage.receiver_id = new TLRPC.TL_inputUserEmpty();
                                                tL_editMessage.welcome = true;
                                                tLMethod_messages_editMessage = tL_editMessage;
                                            } else {
                                                TLMethod_messages_editMessage tLMethod_messages_editMessage2 = new TLMethod_messages_editMessage();
                                                tLMethod_messages_editMessage2.id = fi7Var.i1();
                                                tLMethod_messages_editMessage = tLMethod_messages_editMessage2;
                                            }
                                            tLMethod = tLMethod_messages_editMessage;
                                            tLMethod.peer = getMessagesController().m1(j);
                                            TLRPC.Message message3 = fi7Var.k;
                                            tLMethod.invert_media = message3.invert_media;
                                            if (inputMedia8 != null) {
                                                tLMethod.media = inputMedia8;
                                            } else if (!fi7Var.A1) {
                                                tLMethod.no_webpage = true;
                                            }
                                            if (fi7Var.r1) {
                                                tLMethod.schedule_date = message3.date;
                                                int i5 = tLMethod.flags;
                                                tLMethod.flags = 32768 | i5;
                                                int i6 = message3.schedule_repeat_period;
                                                if (i6 != 0) {
                                                    tLMethod.schedule_repeat_period = i6;
                                                    tLMethod.flags = i5 | 294912;
                                                }
                                            }
                                            if ((message3.flags & TLObject.FLAG_30) != 0) {
                                                tLMethod.quick_reply_shortcut_id = message3.quick_reply_shortcut_id;
                                                tLMethod.flags |= 131072;
                                            }
                                            CharSequence charSequence3 = fi7Var.y1;
                                            if (charSequence3 != null) {
                                                tLMethod.message = charSequence3.toString();
                                                tLMethod.no_webpage = !fi7Var.A1;
                                                ArrayList<TLRPC.MessageEntity> arrayList6 = fi7Var.z1;
                                                if (arrayList6 != null) {
                                                    tLMethod.entities = arrayList6;
                                                    tLMethod.flags |= 8;
                                                } else {
                                                    ArrayList<TLRPC.MessageEntity> Z2 = getMediaDataController().Z(new CharSequence[]{fi7Var.y1}, z3, true);
                                                    if (Z2 != null && !Z2.isEmpty()) {
                                                        tLMethod.entities = Z2;
                                                        tLMethod.flags |= 8;
                                                    }
                                                }
                                                fi7Var.y1 = null;
                                                fi7Var.z1 = null;
                                            }
                                            if (qpaVar != null) {
                                                qpaVar.c = tLMethod;
                                            }
                                        }
                                        if (c != 1 || c == 11) {
                                            M(tLMethod, fi7Var, null, qpaVar, obj3, hashMap3, fi7Var.r1);
                                            return;
                                        }
                                        if (c == 2) {
                                            if (z5 || z8) {
                                                K(qpaVar);
                                                return;
                                            } else {
                                                N(tLMethod, fi7Var, str3, null, true, qpaVar, obj3, hashMap3, fi7Var.r1);
                                                return;
                                            }
                                        }
                                        HashMap hashMap5 = hashMap3;
                                        if (c == 3) {
                                            if (z5 || z8) {
                                                K(qpaVar);
                                                return;
                                            } else {
                                                M(tLMethod, fi7Var, str3, qpaVar, obj3, hashMap5, fi7Var.r1);
                                                return;
                                            }
                                        }
                                        if (c == 6) {
                                            M(tLMethod, fi7Var, str3, qpaVar, obj3, hashMap5, fi7Var.r1);
                                            return;
                                        }
                                        if (c == 7) {
                                            if (z5 || z8) {
                                                K(qpaVar);
                                                return;
                                            } else {
                                                M(tLMethod, fi7Var, str3, qpaVar, obj3, hashMap5, fi7Var.r1);
                                                return;
                                            }
                                        }
                                        if (c != c4) {
                                            if (c == '\n') {
                                                M(tLMethod, fi7Var, str3, qpaVar, obj3, hashMap5, fi7Var.r1);
                                                return;
                                            }
                                            return;
                                        } else if (z5 || z8) {
                                            K(qpaVar);
                                            return;
                                        } else {
                                            M(tLMethod, fi7Var, str3, qpaVar, obj3, hashMap5, fi7Var.r1);
                                            return;
                                        }
                                    }
                                    z7 = false;
                                    qpaVar.p = z6;
                                    qpaVar.q = z7;
                                    z5 = z6;
                                    z8 = z7;
                                    inputMedia5 = inputMedia4;
                                    z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                    TLRPC.InputMedia inputMedia82 = inputMedia5;
                                    if (z9) {
                                    }
                                    if (tL_inputPollAnswer == null) {
                                    }
                                    if (c != 1) {
                                    }
                                    M(tLMethod, fi7Var, null, qpaVar, obj3, hashMap3, fi7Var.r1);
                                    return;
                                }
                                n0d n0dVar7 = n0dVar3;
                                TLRPC.TL_document tL_document5 = tL_document2;
                                hashMap3 = hashMap2;
                                if (c == 7) {
                                    TLRPC.InputMedia tL_inputMediaUploadedDocument2 = new TLRPC.TL_inputMediaUploadedDocument();
                                    tL_inputMediaUploadedDocument2.mime_type = tL_document5.mime_type;
                                    tL_inputMediaUploadedDocument2.attributes = tL_document5.attributes;
                                    tL_inputMediaUploadedDocument2.spoiler = z2;
                                    if (tL_document5.access_hash == 0) {
                                        inputMedia2 = tL_inputMediaUploadedDocument2;
                                        z4 = true;
                                    } else {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                                        tL_inputMediaDocument2.id = tL_inputDocument2;
                                        tL_inputDocument2.id = tL_document5.id;
                                        tL_inputDocument2.access_hash = tL_document5.access_hash;
                                        byte[] bArr3 = tL_document5.file_reference;
                                        tL_inputDocument2.file_reference = bArr3;
                                        if (bArr3 == null) {
                                            tL_inputDocument2.file_reference = new byte[0];
                                        }
                                        tL_inputMediaDocument2.spoiler = z2;
                                        z4 = false;
                                        inputMedia2 = tL_inputMediaDocument2;
                                    }
                                    qpaVar = new qpa(this, j);
                                    qpaVar.f = str3;
                                    qpaVar.e = (byte) 2;
                                    qpaVar.m = fi7Var;
                                    if (!tL_document5.thumbs.isEmpty() && (n0dVar7 == null || !n0dVar7.O)) {
                                        TLRPC.PhotoSize photoSize3 = tL_document5.thumbs.get(0);
                                        if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize)) {
                                            qpaVar.g = photoSize3;
                                            qpaVar.h = tL_document5;
                                        }
                                    }
                                    qpaVar.K = obj3;
                                    qpaVar.t = tL_inputMediaUploadedDocument2;
                                    qpaVar.p = z4;
                                    inputMedia3 = inputMedia2;
                                    z5 = z4;
                                } else if (c == '\n') {
                                    TLRPC.MessageMedia r1 = fi7.r1(fi7Var.k);
                                    if (r1 instanceof TLRPC.TL_messageMediaToDo) {
                                        TLRPC.TL_inputMediaTodo tL_inputMediaTodo = new TLRPC.TL_inputMediaTodo();
                                        tL_inputMediaTodo.todo = ((TLRPC.TL_messageMediaToDo) r1).todo;
                                        inputMedia = tL_inputMediaTodo;
                                        z5 = false;
                                        z8 = false;
                                        qpaVar = null;
                                        inputMedia5 = inputMedia;
                                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                        TLRPC.InputMedia inputMedia822 = inputMedia5;
                                        if (z9) {
                                        }
                                        if (tL_inputPollAnswer == null) {
                                        }
                                        if (c != 1) {
                                        }
                                        M(tLMethod, fi7Var, null, qpaVar, obj3, hashMap3, fi7Var.r1);
                                        return;
                                    }
                                }
                            }
                            z8 = false;
                            inputMedia5 = inputMedia3;
                            z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                            TLRPC.InputMedia inputMedia8222 = inputMedia5;
                            if (z9) {
                            }
                            if (tL_inputPollAnswer == null) {
                            }
                            if (c != 1) {
                            }
                            M(tLMethod, fi7Var, null, qpaVar, obj3, hashMap3, fi7Var.r1);
                            return;
                        }
                        TLRPC.MessageMedia messageMedia8 = message.media;
                        if ((messageMedia8 == null || (messageMedia8 instanceof TLRPC.TL_messageMediaEmpty) || (messageMedia8.webpage instanceof TLRPC.TL_webPageEmpty)) && !fi7Var.A1) {
                            inputMedia7 = new TLRPC.TL_inputMediaEmpty();
                        } else if (messageMedia8 == null || messageMedia8.webpage == null) {
                            c4 = '\b';
                            hashMap3 = hashMap2;
                            j = D0;
                        } else {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            TLRPC.MessageMedia messageMedia9 = message.media;
                            tL_inputMediaWebPage.url = messageMedia9.webpage.url;
                            tL_inputMediaWebPage.force_small_media = messageMedia9.force_small_media;
                            tL_inputMediaWebPage.force_large_media = messageMedia9.force_large_media;
                            inputMedia7 = tL_inputMediaWebPage;
                        }
                        inputMedia = null;
                        z5 = false;
                        z8 = false;
                        qpaVar = null;
                        inputMedia5 = inputMedia;
                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                        TLRPC.InputMedia inputMedia82222 = inputMedia5;
                        if (z9) {
                        }
                        if (tL_inputPollAnswer == null) {
                        }
                        if (c != 1) {
                        }
                        M(tLMethod, fi7Var, null, qpaVar, obj3, hashMap3, fi7Var.r1);
                        return;
                    }
                    inputMedia7 = tL_inputPollAnswer.input_media;
                    c4 = '\b';
                    hashMap3 = hashMap2;
                    j = D0;
                    inputMedia = inputMedia7;
                    z5 = false;
                    z8 = false;
                    qpaVar = null;
                    inputMedia5 = inputMedia;
                    z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                    TLRPC.InputMedia inputMedia822222 = inputMedia5;
                    if (z9) {
                    }
                    if (tL_inputPollAnswer == null) {
                    }
                    if (c != 1) {
                    }
                    M(tLMethod, fi7Var, null, qpaVar, obj3, hashMap3, fi7Var.r1);
                    return;
                }
            }
            str3 = null;
            char c62 = '\b';
            if (c >= 1) {
            }
            c3 = 11;
            if (c == 11) {
            }
        } catch (Exception e) {
            tk4.f(e);
            k0(fi7Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(qpa qpaVar, boolean z) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2 = qpaVar.x;
        long j = qpaVar.a;
        if (arrayList2.isEmpty()) {
            qpaVar.c();
            return;
        }
        String str = "group_" + qpaVar.F;
        int i2 = 1;
        if (qpaVar.G != ((fi7) y50.g(1, qpaVar.x)).i1()) {
            if (!z) {
                boolean z2 = g41.a;
                tk4.b("final message not added");
                return;
            } else {
                boolean z3 = g41.a;
                tk4.b("final message not added, add");
                d0(str, qpaVar);
                return;
            }
        }
        if (z) {
            this.a.remove(str);
            fi7 fi7Var = qpaVar.m;
            if (fi7Var != null && fi7.p5(fi7Var.k)) {
                i2 = 9;
            } else if (!qpaVar.H) {
                fi7 fi7Var2 = qpaVar.m;
                if ((fi7Var2 == null || !fi7.m4(fi7Var2.k)) && ((arrayList = qpaVar.x) == null || arrayList.isEmpty() || !fi7.m4(((fi7) qpaVar.x.get(0)).k))) {
                    i = 0;
                    if (!qpaVar.I || qpaVar.J) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((fi7) qpaVar.x.get(0));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((TLRPC.Message) qpaVar.z.get(0));
                        getMessagesStorage().n1(arrayList4, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, arrayList3);
                    } else {
                        getMessagesStorage().n1(qpaVar.z, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, qpaVar.x);
                    }
                    if (!qpaVar.H) {
                        getNotificationCenter().k(j38.r, new Object[0]);
                    }
                    boolean z4 = g41.a;
                    tk4.b("add message");
                } else {
                    i2 = 5;
                }
            }
            i = i2;
            if (qpaVar.I) {
            }
            ArrayList arrayList32 = new ArrayList();
            arrayList32.add((fi7) qpaVar.x.get(0));
            ArrayList arrayList42 = new ArrayList();
            arrayList42.add((TLRPC.Message) qpaVar.z.get(0));
            getMessagesStorage().n1(arrayList42, false, true, false, 0, false, i, 0L);
            getMessagesController().E5(i, j, arrayList32);
            if (!qpaVar.H) {
            }
            boolean z42 = g41.a;
            tk4.b("add message");
        }
        TLMethod tLMethod = qpaVar.c;
        if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
            TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod;
            while (r4 < tLMethod_messages_sendMultiMedia.multi_media.size()) {
                TLRPC.InputMedia inputMedia = tLMethod_messages_sendMultiMedia.multi_media.get(r4).media;
                if ((inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto) || (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                    boolean z5 = g41.a;
                    tk4.b("multi media not ready");
                    return;
                }
                if ((inputMedia instanceof TLRPC.TL_inputMediaDocument) && r4 < qpaVar.x.size()) {
                    fi7 fi7Var3 = (fi7) qpaVar.x.get(r4);
                    String str2 = fi7Var3.k.attachPath;
                    if (str2 == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(ok4.B(4));
                        sb.append("/");
                        str2 = yz6.p(sb, fi7Var3.I0().id, ".mp4");
                    }
                    if (qpaVar.E.containsKey(str2.concat("_ct")) && inputMedia.video_cover == null) {
                        boolean z6 = g41.a;
                        tk4.b("cover media not ready");
                        return;
                    }
                }
                r4++;
            }
            qpa x = x(qpaVar.G, j);
            if (x != null) {
                x.a(qpaVar.c, qpaVar.x, qpaVar.B, qpaVar.y, qpaVar, qpaVar.H);
                ArrayList arrayList5 = qpaVar.b;
                if (arrayList5 != null) {
                    x.b.addAll(arrayList5);
                }
                boolean z7 = g41.a;
                tk4.b("has maxDelayedMessage, delay");
                return;
            }
        } else {
            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                    TLRPC.TL_inputMediaPoll tL_inputMediaPoll = (TLRPC.TL_inputMediaPoll) inputMedia2;
                    TLRPC.InputMedia inputMedia3 = tL_inputMediaPoll.attached_media;
                    if (!(inputMedia3 instanceof TLRPC.TL_inputMediaUploadedPhoto) && !(inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                        TLRPC.InputMedia inputMedia4 = tL_inputMediaPoll.solution_media;
                        if (!(inputMedia4 instanceof TLRPC.TL_inputMediaUploadedPhoto) && !(inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                            int size = tL_inputMediaPoll.poll.answers.size();
                            while (r4 < size) {
                                TLRPC.InputMedia e = jy8.e(tL_inputMediaPoll, r4);
                                r4 = ((e instanceof TLRPC.TL_inputMediaUploadedPhoto) || (e instanceof TLRPC.TL_inputMediaUploadedDocument)) ? 0 : r4 + 1;
                            }
                            qpa x2 = x(qpaVar.G, j);
                            if (x2 != null) {
                                x2.a(qpaVar.c, qpaVar.x, qpaVar.B, qpaVar.y, qpaVar, qpaVar.H);
                                ArrayList arrayList6 = qpaVar.b;
                                if (arrayList6 != null) {
                                    x2.b.addAll(arrayList6);
                                }
                                boolean z8 = g41.a;
                                tk4.b("has maxDelayedMessage, delay");
                                return;
                            }
                        }
                    }
                    boolean z9 = g41.a;
                    tk4.b("multi media not ready");
                    return;
                }
                TLRPC.InputMedia inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia5;
                    while (r4 < tL_inputMediaPaidMedia.extended_media.size()) {
                        TLRPC.InputMedia inputMedia6 = tL_inputMediaPaidMedia.extended_media.get(r4);
                        if ((inputMedia6 instanceof TLRPC.TL_inputMediaUploadedPhoto) || (inputMedia6 instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                            boolean z10 = g41.a;
                            tk4.b("multi media not ready");
                            return;
                        }
                        r4++;
                    }
                    qpa x3 = x(qpaVar.G, j);
                    if (x3 != null) {
                        x3.a(qpaVar.c, qpaVar.x, qpaVar.B, qpaVar.y, qpaVar, qpaVar.H);
                        ArrayList arrayList7 = qpaVar.b;
                        if (arrayList7 != null) {
                            x3.b.addAll(arrayList7);
                        }
                        boolean z11 = g41.a;
                        tk4.b("has maxDelayedMessage, delay");
                        return;
                    }
                }
            }
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) qpaVar.d;
            while (r4 < tL_messages_sendEncryptedMultiMedia.files.size()) {
                if (tL_messages_sendEncryptedMultiMedia.files.get(r4) instanceof TLRPC.TL_inputEncryptedFile) {
                    return;
                } else {
                    r4++;
                }
            }
        }
        TLMethod tLMethod2 = qpaVar.c;
        if (tLMethod2 instanceof TLMethod_messages_sendMultiMedia) {
            O((TLMethod_messages_sendMultiMedia) tLMethod2, qpaVar.x, qpaVar.B, qpaVar.y, qpaVar, qpaVar.H);
        } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
            O((TLRPC.TL_messages_sendMedia) tLMethod2, qpaVar.x, qpaVar.B, qpaVar.y, qpaVar, qpaVar.H);
        } else {
            getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) qpaVar.d, qpaVar);
        }
        qpaVar.d();
    }

    public final void t(fi7 fi7Var, e eVar, int i, int i2) {
        TLMethod_messages_editMessage tLMethod_messages_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (fi7.o3(fi7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = fi7.T(fi7Var.i1());
            tL_editMessage.receiver_id = new TLRPC.TL_inputUserEmpty();
            tL_editMessage.welcome = true;
            tLMethod_messages_editMessage = tL_editMessage;
        } else {
            TLMethod_messages_editMessage tLMethod_messages_editMessage2 = new TLMethod_messages_editMessage();
            tLMethod_messages_editMessage2.id = fi7Var.i1();
            tLMethod_messages_editMessage = tLMethod_messages_editMessage2;
        }
        tLMethod_messages_editMessage.peer = getMessagesController().m1(fi7.E0(fi7Var.k));
        TLRPC.Message message = fi7Var.k;
        if (message != null && (message.flags & TLObject.FLAG_30) != 0) {
            tLMethod_messages_editMessage.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            tLMethod_messages_editMessage.flags |= 131072;
        }
        if (i != 0) {
            tLMethod_messages_editMessage.schedule_date = i;
            int i3 = tLMethod_messages_editMessage.flags;
            tLMethod_messages_editMessage.flags = 32768 | i3;
            if (i2 != 0) {
                tLMethod_messages_editMessage.schedule_repeat_period = i2;
                tLMethod_messages_editMessage.flags = i3 | 294912;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new zi8((Object) this, (Object) eVar, (Object) tLMethod_messages_editMessage, (byte) 14));
    }

    public final void t0(TLRPC.Document document, String str, long j, fi7 fi7Var, fi7 fi7Var2, TL_stories.StoryItem storyItem, nx1 nx1Var, bi7 bi7Var, boolean z, int i, int i2, boolean z2, Object obj, pna pnaVar, long j2, long j3, uk7 uk7Var) {
        u0(document, str, j, null, null, fi7Var, fi7Var2, storyItem, nx1Var, bi7Var, z, i, i2, z2, obj, pnaVar, j2, j3, uk7Var, false);
    }

    public final void u(fi7 fi7Var, TL_iv.RichMessage richMessage, ArrayList arrayList, e eVar, boolean z) {
        TLMethod_messages_editMessage tLMethod_messages_editMessage;
        if (fi7Var == null || richMessage == null || fi7Var.k == null) {
            return;
        }
        if (fi7Var.k3() && fi7Var.k.reqId != 0) {
            getConnectionsManager().cancelRequest(fi7Var.k.reqId, true);
            fi7Var.k.reqId = 0;
        }
        if (fi7.o3(fi7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = fi7.T(fi7Var.i1());
            tL_editMessage.receiver_id = new TLRPC.TL_inputUserEmpty();
            tL_editMessage.welcome = true;
            tLMethod_messages_editMessage = tL_editMessage;
        } else {
            TLMethod_messages_editMessage tLMethod_messages_editMessage2 = new TLMethod_messages_editMessage();
            tLMethod_messages_editMessage2.id = fi7Var.i1();
            tLMethod_messages_editMessage = tLMethod_messages_editMessage2;
        }
        TLMethod_messages_editMessage tLMethod_messages_editMessage3 = tLMethod_messages_editMessage;
        tLMethod_messages_editMessage3.peer = getMessagesController().m1(fi7.E0(fi7Var.k));
        tLMethod_messages_editMessage3.rich_message = l0(arrayList, richMessage);
        int i = tLMethod_messages_editMessage3.flags;
        int i2 = 8388608 | i;
        tLMethod_messages_editMessage3.flags = i2;
        if (fi7Var.r1) {
            tLMethod_messages_editMessage3.schedule_date = fi7Var.k.date;
            i2 = 8421376 | i;
            tLMethod_messages_editMessage3.flags = i2;
        }
        TLRPC.Message message = fi7Var.k;
        if ((message.flags & TLObject.FLAG_30) != 0) {
            tLMethod_messages_editMessage3.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            tLMethod_messages_editMessage3.flags = i2 | 131072;
        }
        message.rich_message = richMessage;
        message.send_state = 3;
        int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_editMessage3, new xk2((Object) this, z, (Object) fi7Var, (Object) tLMethod_messages_editMessage3, (Object) eVar, (byte) 4));
        TLRPC.Message message2 = fi7Var.k;
        if (message2 != null) {
            message2.reqId = sendRequest;
        }
        getNotificationCenter().k(j38.o0, Long.valueOf(fi7.E0(fi7Var.k)), yz6.r(fi7Var));
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final n0d n0dVar, final fi7 fi7Var, final fi7 fi7Var2, final TL_stories.StoryItem storyItem, final nx1 nx1Var, final bi7 bi7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final pna pnaVar, final long j2, final long j3, final uk7 uk7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (km3.B(j)) {
                if (getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L))) == null) {
                    return;
                }
                document2 = new TLRPC.TL_document_layer82();
                document2.id = document.id;
                document2.access_hash = document.access_hash;
                document2.date = document.date;
                document2.mime_type = document.mime_type;
                byte[] bArr2 = document.file_reference;
                document2.file_reference = bArr2;
                if (bArr2 == null) {
                    document2.file_reference = new byte[0];
                }
                document2.size = document.size;
                document2.dc_id = document.dc_id;
                document2.attributes = new ArrayList<>();
                for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                        tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                        tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                        tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(documentAttribute);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    ok4.I(this.currentAccount);
                    File M2 = ok4.M(y, null, true, true);
                    if ((y instanceof TLRPC.TL_photoStrippedSize) || M2.exists()) {
                        try {
                            if (y instanceof TLRPC.TL_photoStrippedSize) {
                                photoSize = new TLRPC.TL_photoStrippedSize();
                                bArr = y.bytes;
                            } else {
                                TLRPC.TL_photoCachedSize tL_photoCachedSize = new TLRPC.TL_photoCachedSize();
                                M2.length();
                                byte[] bArr3 = new byte[(int) M2.length()];
                                new RandomAccessFile(M2, "r").readFully(bArr3);
                                photoSize = tL_photoCachedSize;
                                bArr = bArr3;
                            }
                            TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                            TLRPC.FileLocation fileLocation = y.location;
                            tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                            tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                            tL_fileLocation_layer82.local_id = fileLocation.local_id;
                            tL_fileLocation_layer82.secret = fileLocation.secret;
                            photoSize.location = tL_fileLocation_layer82;
                            photoSize.size = y.size;
                            photoSize.w = y.w;
                            photoSize.h = y.h;
                            photoSize.type = y.type;
                            photoSize.bytes = bArr;
                            document2.thumbs.add(photoSize);
                            document2.flags |= 1;
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                }
                if (document2.thumbs.isEmpty()) {
                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                    tL_photoSizeEmpty.type = "s";
                    document2.thumbs.add(tL_photoSizeEmpty);
                }
            } else {
                document2 = document;
            }
            if (fi7.E3(document2, false)) {
                M.b(new Runnable() { // from class: cpa
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = xz5.b(document3).q(null, null, false);
                        String str2 = "video/mp4".equals(document3.mime_type) ? ".mp4" : "video/x-matroska".equals(document3.mime_type) ? ".mkv" : "";
                        File file = new File(ok4.B(3), rl4.q(q, str2));
                        if (!file.exists()) {
                            file = new File(ok4.B(2), rl4.q(q, str2));
                        }
                        final eqa eqaVar = eqa.this;
                        eqa.v(eqaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {eqa.C(eqaVar.getAccountInstance(), ok4.y(document3.thumbs, j38.q5, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final n0d n0dVar2 = n0dVar;
                        final fi7 fi7Var3 = fi7Var;
                        final fi7 fi7Var4 = fi7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final bi7 bi7Var2 = bi7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final nx1 nx1Var2 = nx1Var;
                        final pna pnaVar2 = pnaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final uk7 uk7Var2 = uk7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        cn.g3(new Runnable() { // from class: tna
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        wz5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                cqa f = cqa.f(tL_document, km3.B(j7) ? null : n0dVar2, null, j7, fi7Var3, fi7Var4, null, null, null, null, z4, i4, i5, 0, obj2, bi7Var2, false);
                                f.H = storyItem2;
                                f.J = nx1Var2;
                                f.K = pnaVar2;
                                f.S = j5;
                                f.T = j6;
                                f.V = uk7Var2;
                                CharSequence charSequence3 = charSequence2;
                                f.b = charSequence3 != null ? charSequence3.toString() : null;
                                f.L = z5;
                                eqa.this.q0(f);
                            }
                        });
                    }
                });
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap = new HashMap();
                hashMap.put("query", str);
            }
            cqa f = cqa.f((TLRPC.TL_document) document2, null, null, j, fi7Var, fi7Var2, null, null, null, hashMap, z, i, i2, 0, obj, bi7Var, z2);
            f.H = storyItem;
            f.J = nx1Var;
            f.K = pnaVar;
            f.S = j2;
            f.T = j3;
            f.V = uk7Var;
            f.L = z3;
            q0(f);
        }
    }

    public final int v0(fi7 fi7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (fi7Var != null) {
            String str = "poll_" + fi7Var.H1();
            if (!this.r.containsKey(str)) {
                TLMethod_messages_sendVote tLMethod_messages_sendVote = new TLMethod_messages_sendVote();
                tLMethod_messages_sendVote.msg_id = fi7Var.i1();
                tLMethod_messages_sendVote.peer = getMessagesController().m1(fi7.E0(fi7Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) arrayList.get(i);
                        if (pollAnswer != null) {
                            tLMethod_messages_sendVote.options.add(pollAnswer.option);
                            bArr[i] = pollAnswer.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(tLMethod_messages_sendVote, new ww0((Object) this, (Object) fi7Var, (Object) str, (Object) runnable, (byte) 20));
            }
        }
        return 0;
    }

    public final qpa x(int i, long j) {
        int i1;
        Iterator it = this.a.entrySet().iterator();
        qpa qpaVar = null;
        int i2 = TLObject.FLAG_31;
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                qpa qpaVar2 = (qpa) arrayList.get(i3);
                byte b = qpaVar2.e;
                if ((b == 4 || b == 0) && qpaVar2.a == j) {
                    fi7 fi7Var = qpaVar2.m;
                    if (fi7Var != null) {
                        i1 = fi7Var.i1();
                    } else {
                        ArrayList arrayList2 = qpaVar2.x;
                        i1 = (arrayList2 == null || arrayList2.isEmpty()) ? 0 : ((fi7) y50.g(1, qpaVar2.x)).i1();
                    }
                    if (i1 != 0 && i1 > i && qpaVar == null && i2 < i1) {
                        qpaVar = qpaVar2;
                        i2 = i1;
                    }
                }
            }
        }
        return qpaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0a7a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(fi7 fi7Var, TLRPC.Message message, int i, List list, boolean z, int i2, HashMap hashMap) {
        List list2;
        String str;
        eqa eqaVar;
        fi7 fi7Var2;
        TLRPC.Message message2;
        boolean z2;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia;
        TLRPC.PhotoSize photoSize;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia2;
        boolean z3;
        String str2;
        String str3;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia3;
        String str4;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        byte[] bArr;
        TLRPC.Message message3;
        String str5;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia4;
        String str6;
        fi7 fi7Var3;
        TLRPC.Photo photo;
        boolean z4;
        TLRPC.Photo photo2;
        String str7;
        String str8;
        String str9;
        TLRPC.PhotoSize photoSize2;
        TLRPC.Photo photo3;
        TLRPC.PhotoSize photoSize3;
        int i3;
        boolean z5;
        TLRPC.Photo photo4;
        int i4;
        String str10;
        File file;
        n0d n0dVar;
        TLRPC.MessageMedia messageMedia2;
        String str11;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia5;
        TLRPC.PhotoSize photoSize4;
        int i5;
        TLRPC.Message message4;
        int i6;
        int i7;
        String str12;
        File file2;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia6;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia7;
        TLRPC.PhotoSize photoSize5;
        TLObject tLObject;
        boolean z6;
        TLRPC.PhotoSize photoSize6;
        TLObject tLObject2;
        TLRPC.PhotoSize photoSize7;
        TLRPC.Document document;
        TLRPC.Photo photo5;
        TLRPC.PhotoSize y;
        TLRPC.MessageMedia messageMedia3;
        TLRPC.WebPage webPage;
        TLRPC.Document document2;
        TLRPC.MessageMedia messageMedia4;
        TLRPC.WebPage webPage2;
        TLRPC.Photo photo6;
        TLRPC.MessageMedia messageMedia5;
        TLRPC.Document document3;
        TLRPC.MessageMedia messageMedia6;
        TLRPC.Photo photo7;
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia8;
        TLRPC.MessageMedia messageMedia7;
        String sb;
        eqa eqaVar2 = this;
        TLRPC.Message message5 = message;
        TLRPC.Message message6 = fi7Var.k;
        if (list.isEmpty() || Math.max(0, i2) >= list.size()) {
            list2 = list;
            str = null;
        } else {
            list2 = list;
            str = (String) list2.get(Math.max(0, i2));
        }
        TLRPC.MessageMedia messageMedia8 = message5 == null ? null : message5.media;
        TLRPC.MessageMedia messageMedia9 = message6 == null ? null : message6.media;
        TLRPC.MessageMedia messageMedia10 = message6.media;
        if (messageMedia10 != null) {
            if (messageMedia10.storyItem != null) {
                message5.media = messageMedia10;
            } else if (!(messageMedia10 instanceof TLRPC.TL_messageMediaWidget)) {
                if (fi7Var.O3()) {
                    TLRPC.MessageMedia messageMedia11 = message5.media;
                    if (messageMedia11 instanceof TLRPC.TL_messageMediaGeoLive) {
                        message6.media.period = messageMedia11.period;
                    }
                }
                boolean f3 = fi7Var.f3();
                TLRPC.MessageMedia messageMedia12 = message6.media;
                if (f3) {
                    TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) messageMedia12;
                    TLRPC.TL_messageMediaDice tL_messageMediaDice2 = (TLRPC.TL_messageMediaDice) message5.media;
                    tL_messageMediaDice.value = tL_messageMediaDice2.value;
                    tL_messageMediaDice.flags = tL_messageMediaDice2.flags;
                    tL_messageMediaDice.game_outcome = tL_messageMediaDice2.game_outcome;
                    ygb.v(eqaVar2.currentAccount, true).L();
                } else {
                    TLRPC.Photo photo8 = messageMedia12.photo;
                    if (photo8 != null) {
                        photoSize5 = ok4.y(photo8.sizes, 40, false, null, false);
                        y = (message5 == null || (messageMedia6 = message5.media) == null || (photo7 = messageMedia6.photo) == null) ? photoSize5 : ok4.y(photo7.sizes, 40, false, null, false);
                        tLObject = message6.media.photo;
                    } else {
                        TLRPC.Document document4 = messageMedia12.document;
                        if (document4 != null) {
                            photoSize5 = ok4.y(document4.thumbs, 40, false, null, false);
                            y = (message5 == null || (messageMedia5 = message5.media) == null || (document3 = messageMedia5.document) == null) ? photoSize5 : ok4.y(document3.thumbs, 40, false, null, false);
                            tLObject = message6.media.document;
                        } else {
                            TLRPC.WebPage webPage3 = messageMedia12.webpage;
                            if (webPage3 != null) {
                                TLRPC.Photo photo9 = webPage3.photo;
                                if (photo9 != null) {
                                    photoSize5 = ok4.y(photo9.sizes, 40, false, null, false);
                                    y = (message5 == null || (messageMedia4 = message5.media) == null || (webPage2 = messageMedia4.webpage) == null || (photo6 = webPage2.photo) == null) ? photoSize5 : ok4.y(photo6.sizes, 40, false, null, false);
                                    tLObject = message6.media.webpage.photo;
                                } else {
                                    TLRPC.Document document5 = webPage3.document;
                                    if (document5 != null) {
                                        photoSize5 = ok4.y(document5.thumbs, 40, false, null, false);
                                        y = (message5 == null || (messageMedia3 = message5.media) == null || (webPage = messageMedia3.webpage) == null || (document2 = webPage.document) == null) ? photoSize5 : ok4.y(document2.thumbs, 40, false, null, false);
                                        tLObject = message6.media.webpage.document;
                                    }
                                }
                            } else if ((messageMedia12 instanceof TLRPC.TL_messageMediaPaidMedia) && (messageMedia8 instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia12;
                                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) messageMedia8;
                                if (tL_messageMediaPaidMedia.extended_media.isEmpty() || tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                                    return;
                                }
                                if (i2 == -1) {
                                    int i8 = 0;
                                    while (i8 < tL_messageMediaPaidMedia.extended_media.size()) {
                                        eqaVar2.y0(fi7Var, message5, i, list2, z, i8, message5.params);
                                        i8++;
                                        eqaVar2 = eqaVar2;
                                        list2 = list;
                                    }
                                    return;
                                }
                                eqaVar = eqaVar2;
                                fi7Var2 = fi7Var;
                                z2 = z;
                                boolean z7 = tL_messageMediaPaidMedia2.extended_media.size() > 1;
                                if (i2 < 0 || i2 >= tL_messageMediaPaidMedia2.extended_media.size()) {
                                    return;
                                }
                                TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i2);
                                if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia9 = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia;
                                    tL_messageExtendedMedia6 = tL_messageExtendedMedia9;
                                    messageMedia8 = tL_messageExtendedMedia9.media;
                                } else {
                                    tL_messageExtendedMedia6 = null;
                                }
                                TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i2);
                                if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia10 = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                                    messageMedia9 = tL_messageExtendedMedia10.media;
                                    TLRPC.Photo photo10 = messageMedia9.photo;
                                    if (photo10 != null) {
                                        z6 = z7;
                                        TLRPC.PhotoSize y2 = ok4.y(photo10.sizes, 40, false, null, false);
                                        photoSize = (messageMedia8 == null || (photo5 = messageMedia8.photo) == null) ? y2 : ok4.y(photo5.sizes, 40, false, null, false);
                                        tLObject2 = messageMedia9.photo;
                                        photoSize6 = y2;
                                    } else {
                                        z6 = z7;
                                        TLRPC.Document document6 = messageMedia9.document;
                                        if (document6 != null) {
                                            TLRPC.PhotoSize y3 = ok4.y(document6.thumbs, 40, false, null, false);
                                            if (messageMedia8 == null || (document = messageMedia8.document) == null) {
                                                photoSize7 = y3;
                                                photoSize = photoSize7;
                                            } else {
                                                photoSize7 = y3;
                                                photoSize = ok4.y(document.thumbs, 40, false, null, false);
                                            }
                                            tLObject2 = messageMedia9.document;
                                            photoSize6 = photoSize7;
                                        } else {
                                            photoSize6 = null;
                                            photoSize = null;
                                            tLObject2 = null;
                                        }
                                    }
                                    photoSize5 = photoSize6;
                                    tL_messageExtendedMedia7 = tL_messageExtendedMedia10;
                                    TLObject tLObject3 = tLObject2;
                                    tL_messageExtendedMedia2 = tL_messageExtendedMedia6;
                                    tLObject = tLObject3;
                                    z3 = z6;
                                } else {
                                    z3 = z7;
                                    tL_messageExtendedMedia2 = tL_messageExtendedMedia6;
                                    tL_messageExtendedMedia7 = null;
                                    photoSize5 = null;
                                    tLObject = null;
                                    photoSize = null;
                                }
                                if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || !(photoSize5 instanceof TLRPC.TL_photoStrippedSize)) {
                                    tL_messageExtendedMedia8 = tL_messageExtendedMedia7;
                                    messageMedia7 = messageMedia8;
                                    message2 = message6;
                                } else {
                                    StringBuilder sb2 = new StringBuilder("stripped");
                                    tL_messageExtendedMedia8 = tL_messageExtendedMedia7;
                                    sb2.append(ql4.o(fi7Var2));
                                    String sb3 = sb2.toString();
                                    if (message5 != null) {
                                        sb = "stripped" + ql4.o(message5);
                                        messageMedia7 = messageMedia8;
                                        message2 = message6;
                                    } else {
                                        StringBuilder k = xyb.k(i, "strippedmessage", "_");
                                        messageMedia7 = messageMedia8;
                                        message2 = message6;
                                        k.append(fi7.w0(fi7Var2.k));
                                        k.append("_");
                                        k.append(fi7Var2.r1);
                                        sb = k.toString();
                                    }
                                    wz5.z().O(sb3, sb, xz5.f(photoSize, tLObject), z2);
                                }
                                tL_messageExtendedMedia = tL_messageExtendedMedia8;
                                messageMedia = messageMedia7;
                            }
                        }
                    }
                    z3 = false;
                    photoSize = y;
                    tL_messageExtendedMedia2 = null;
                    eqaVar = eqaVar2;
                    fi7Var2 = fi7Var;
                    tL_messageExtendedMedia7 = null;
                    z2 = z;
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                    }
                    tL_messageExtendedMedia8 = tL_messageExtendedMedia7;
                    messageMedia7 = messageMedia8;
                    message2 = message6;
                    tL_messageExtendedMedia = tL_messageExtendedMedia8;
                    messageMedia = messageMedia7;
                }
            } else if (messageMedia8 instanceof TLRPC.TL_messageMediaWidget) {
                message6.media = messageMedia8;
            }
            eqaVar = eqaVar2;
            fi7Var2 = fi7Var;
            z2 = z;
            tL_messageExtendedMedia7 = null;
            photoSize5 = null;
            tLObject = null;
            photoSize = null;
            tL_messageExtendedMedia2 = null;
            z3 = false;
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
            }
            tL_messageExtendedMedia8 = tL_messageExtendedMedia7;
            messageMedia7 = messageMedia8;
            message2 = message6;
            tL_messageExtendedMedia = tL_messageExtendedMedia8;
            messageMedia = messageMedia7;
        } else {
            eqaVar = eqaVar2;
            fi7Var2 = fi7Var;
            message2 = message6;
            z2 = z;
            messageMedia = messageMedia8;
            tL_messageExtendedMedia = null;
            photoSize = null;
            tL_messageExtendedMedia2 = null;
            z3 = false;
        }
        if (message5 == null) {
            return;
        }
        String str13 = "s";
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia11 = tL_messageExtendedMedia2;
            if (messageMedia.photo != null && (messageMedia9 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia9.photo != null) {
                if (messageMedia.ttl_seconds != 0 || fi7Var2.r1 || fi7.o3(message5)) {
                    str11 = "";
                    tL_messageExtendedMedia5 = tL_messageExtendedMedia;
                    photoSize4 = photoSize;
                } else {
                    boolean z8 = fi7Var2.v1;
                    int i9 = messageMedia.document != null ? z8 ? 8 : 2 : z8 ? 6 : 0;
                    str11 = "";
                    et7 messagesStorage = eqaVar.getMessagesStorage();
                    tL_messageExtendedMedia5 = tL_messageExtendedMedia;
                    TLRPC.Photo photo11 = messageMedia.photo;
                    StringBuilder sb4 = new StringBuilder("sent_");
                    photoSize4 = photoSize;
                    sb4.append(message5.peer_id.channel_id);
                    sb4.append("_");
                    sb4.append(message5.id);
                    sb4.append("_");
                    sb4.append(km3.n(message5.peer_id));
                    sb4.append("_1_");
                    sb4.append(fi7.t1(messageMedia9));
                    messagesStorage.p1(str, photo11, i9, sb4.toString());
                }
                if (messageMedia9.photo.sizes.size() == 1 && (messageMedia9.photo.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    messageMedia9.photo.sizes = messageMedia.photo.sizes;
                } else {
                    int i10 = 0;
                    while (i10 < messageMedia9.photo.sizes.size()) {
                        TLRPC.PhotoSize photoSize8 = messageMedia9.photo.sizes.get(i10);
                        if (photoSize8 == null || photoSize8.location == null || photoSize8.type == null) {
                            i5 = i10;
                            message4 = message5;
                        } else {
                            int i11 = 0;
                            while (i11 < messageMedia.photo.sizes.size()) {
                                TLRPC.PhotoSize photoSize9 = messageMedia.photo.sizes.get(i11);
                                if (photoSize9 == null || photoSize9.location == null || (photoSize9 instanceof TLRPC.TL_photoSizeEmpty) || (str12 = photoSize9.type) == null) {
                                    i7 = i10;
                                } else {
                                    int i12 = i10;
                                    if ((photoSize8.location.volume_id == -2147483648L && str12.equals(photoSize8.type)) || (photoSize9.w == photoSize8.w && photoSize9.h == photoSize8.h)) {
                                        String str14 = photoSize8.location.volume_id + "_" + photoSize8.location.local_id;
                                        String str15 = photoSize9.location.volume_id + "_" + photoSize9.location.local_id;
                                        if (str14.equals(str15)) {
                                            i6 = i12;
                                        } else {
                                            File file3 = new File(ok4.B(4), str14.concat(".jpg"));
                                            if (messageMedia.ttl_seconds != 0 || ((messageMedia.photo.sizes.size() != 1 && photoSize9.w <= 90 && photoSize9.h <= 90) || z3)) {
                                                i6 = i12;
                                                file2 = new File(ok4.B(4), str15.concat(".jpg"));
                                            } else {
                                                ok4.I(eqaVar.currentAccount);
                                                file2 = ok4.L(photoSize9);
                                                i6 = i12;
                                            }
                                            file3.renameTo(file2);
                                            wz5.z().O(str14, str15, xz5.i(photoSize9, messageMedia.photo), z2);
                                            photoSize8.location = photoSize9.location;
                                            photoSize8.size = photoSize9.size;
                                        }
                                        message4 = message;
                                        i5 = i6;
                                    } else {
                                        i7 = i12;
                                    }
                                }
                                i11++;
                                i10 = i7;
                            }
                            i6 = i10;
                            String str16 = photoSize8.location.volume_id + "_" + photoSize8.location.local_id;
                            new File(ok4.B(4), str16.concat(".jpg")).delete();
                            if ("s".equals(photoSize8.type) && photoSize4 != null) {
                                i5 = i6;
                                TLRPC.PhotoSize photoSize10 = photoSize4;
                                messageMedia9.photo.sizes.set(i5, photoSize10);
                                xz5 i13 = xz5.i(photoSize10, messageMedia.photo);
                                message4 = message;
                                wz5.z().O(str16, i13.q(message4, null, false), i13, z2);
                            }
                            message4 = message;
                            i5 = i6;
                        }
                        i10 = i5 + 1;
                        message5 = message4;
                    }
                }
                TLRPC.Message message7 = message5;
                if (!fi7Var2.P3()) {
                    TLRPC.Message message8 = message2;
                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia12 = tL_messageExtendedMedia5;
                    if (!z3) {
                        message8.message = message7.message;
                        message7.attachPath = message8.attachPath;
                    } else if (tL_messageExtendedMedia12 != null && tL_messageExtendedMedia11 != null) {
                        tL_messageExtendedMedia12.attachPath = tL_messageExtendedMedia11.attachPath;
                    }
                    TLRPC.Photo photo12 = messageMedia9.photo;
                    TLRPC.Photo photo13 = messageMedia.photo;
                    photo12.id = photo13.id;
                    photo12.dc_id = photo13.dc_id;
                    photo12.access_hash = photo13.access_hash;
                    return;
                }
                String str17 = fi7Var2.k.attachPath;
                String str18 = hashMap != null ? (String) Map.-EL.getOrDefault(hashMap, "imagePath", null) : null;
                TLRPC.Photo photo14 = messageMedia9.photo;
                TLRPC.Photo photo15 = messageMedia.photo;
                photo14.id = photo15.id;
                photo14.dc_id = photo15.dc_id;
                photo14.access_hash = photo15.access_hash;
                if (str18 != null && str18.startsWith(ok4.B(4).getAbsolutePath())) {
                    File file4 = new File(str18);
                    ok4.I(eqaVar.currentAccount);
                    if (file4.renameTo(ok4.M(messageMedia.photo, null, messageMedia.ttl_seconds != 0, true))) {
                        fi7Var2.z0 = fi7Var2.y0;
                        fi7Var2.y0 = false;
                    }
                }
                TLRPC.Document document7 = message7.media.document;
                if (document7 != null) {
                    TLRPC.MessageMedia messageMedia13 = fi7Var2.k.media;
                    messageMedia13.flags |= 16;
                    messageMedia13.document = document7;
                }
                if (str17 == null || !str17.startsWith(ok4.B(4).getAbsolutePath())) {
                    TLRPC.Message message9 = message2;
                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia13 = tL_messageExtendedMedia5;
                    if (tL_messageExtendedMedia13 != null) {
                        tL_messageExtendedMedia13.attachPath = str17;
                        return;
                    } else {
                        message7.attachPath = str17;
                        message7.message = message9.message;
                        return;
                    }
                }
                File file5 = new File(str17);
                ok4.I(eqaVar.currentAccount);
                File M2 = ok4.M(messageMedia.document, null, messageMedia.ttl_seconds != 0, true);
                if (file5.renameTo(M2)) {
                    TLRPC.Message message10 = message2;
                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia14 = tL_messageExtendedMedia5;
                    fi7Var2.z0 = fi7Var2.y0;
                    fi7Var2.y0 = false;
                    String str19 = str11;
                    if (tL_messageExtendedMedia14 != null) {
                        tL_messageExtendedMedia14.attachPath = str19;
                        return;
                    } else {
                        message10.attachPath = str19;
                        return;
                    }
                }
                TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia15 = tL_messageExtendedMedia5;
                if (file5.exists()) {
                    if (tL_messageExtendedMedia5 != null) {
                        tL_messageExtendedMedia15.attachPath = str17;
                    } else {
                        message7.attachPath = str17;
                    }
                } else if (tL_messageExtendedMedia15 == null) {
                    fi7Var2.y0 = false;
                }
                if (tL_messageExtendedMedia15 == null) {
                    fi7Var2.z0 = M2.exists();
                }
                message7.message = message2.message;
                return;
            }
        }
        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia16 = tL_messageExtendedMedia;
        TLRPC.Message message11 = message2;
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || messageMedia.document == null || !(messageMedia9 instanceof TLRPC.TL_messageMediaDocument) || messageMedia9.document == null) {
            TLRPC.MessageMedia messageMedia14 = message5.media;
            if ((messageMedia14 instanceof TLRPC.TL_messageMediaContact) && (message11.media instanceof TLRPC.TL_messageMediaContact)) {
                message11.media = messageMedia14;
                return;
            }
            if (messageMedia14 instanceof TLRPC.TL_messageMediaWebPage) {
                message11.media = messageMedia14;
                return;
            }
            if (messageMedia14 instanceof TLRPC.TL_messageMediaGeo) {
                TLRPC.GeoPoint geoPoint = messageMedia14.geo;
                TLRPC.GeoPoint geoPoint2 = message11.media.geo;
                geoPoint.lat = geoPoint2.lat;
                geoPoint._long = geoPoint2._long;
                return;
            }
            if (!(messageMedia14 instanceof TLRPC.TL_messageMediaGame) && !(messageMedia14 instanceof TLRPC.TL_messageMediaInvoice)) {
                if (messageMedia14 instanceof TLRPC.TL_messageMediaPoll) {
                    message11.media = messageMedia14;
                    return;
                }
                return;
            }
            message11.media = messageMedia14;
            if (!TextUtils.isEmpty(message5.message)) {
                message11.entities = message5.entities;
                message11.message = message5.message;
            }
            TLRPC.ReplyMarkup replyMarkup = message5.reply_markup;
            if (replyMarkup != null) {
                message11.reply_markup = replyMarkup;
                message11.flags |= 64;
                return;
            }
            return;
        }
        if (messageMedia.ttl_seconds == 0 && ((n0dVar = fi7Var2.r0) == null || (n0dVar.H == null && TextUtils.isEmpty(n0dVar.C) && fi7Var2.r0.I == null))) {
            boolean X4 = fi7.X4(message5);
            if (X4 || fi7.F3(message5)) {
                str2 = "";
                if (fi7.E3(messageMedia.document, false) == fi7.E3(messageMedia9.document, false)) {
                    if (fi7Var2.r1 || fi7.o3(message5)) {
                        str3 = ".jpg";
                        messageMedia2 = messageMedia;
                        tL_messageExtendedMedia3 = tL_messageExtendedMedia16;
                    } else {
                        fi7 fi7Var4 = new fi7(eqaVar.currentAccount, message5, false, false);
                        et7 messagesStorage2 = eqaVar.getMessagesStorage();
                        TLRPC.Document document8 = messageMedia.document;
                        tL_messageExtendedMedia3 = tL_messageExtendedMedia16;
                        StringBuilder sb5 = new StringBuilder("sent_");
                        str3 = ".jpg";
                        messageMedia2 = messageMedia;
                        sb5.append(message5.peer_id.channel_id);
                        sb5.append("_");
                        sb5.append(message5.id);
                        sb5.append("_");
                        sb5.append(km3.n(message5.peer_id));
                        sb5.append("_");
                        sb5.append(fi7Var4.D);
                        sb5.append("_");
                        sb5.append(fi7Var4.Z1());
                        messagesStorage2.p1(str, document8, 2, sb5.toString());
                    }
                    if (X4) {
                        message5.attachPath = message11.attachPath;
                    }
                    messageMedia = messageMedia2;
                }
            } else {
                str2 = "";
            }
            str3 = ".jpg";
            messageMedia2 = messageMedia;
            tL_messageExtendedMedia3 = tL_messageExtendedMedia16;
            if (!fi7.d5(message5) && !fi7.u4(message5) && !fi7Var2.r1 && !fi7.o3(message5)) {
                fi7 fi7Var5 = new fi7(eqaVar.currentAccount, message5, false, false);
                messageMedia = messageMedia2;
                eqaVar.getMessagesStorage().p1(str, messageMedia.document, 1, "sent_" + message5.peer_id.channel_id + "_" + message5.id + "_" + km3.n(message5.peer_id) + "_" + fi7Var5.D + "_" + fi7Var5.Z1());
            }
            messageMedia = messageMedia2;
        } else {
            str2 = "";
            str3 = ".jpg";
            tL_messageExtendedMedia3 = tL_messageExtendedMedia16;
        }
        TLRPC.Photo photo16 = messageMedia9.video_cover;
        if (photo16 == null || (photo = messageMedia.video_cover) == null) {
            boolean z9 = z2;
            str4 = str;
            String str20 = str3;
            TLRPC.PhotoSize y4 = ok4.y(messageMedia9.document.thumbs, j38.q5, false, null, false);
            TLRPC.PhotoSize y5 = ok4.y(messageMedia.document.thumbs, j38.q5, false, null, false);
            if (y4 != null && (fileLocation2 = y4.location) != null && fileLocation2.volume_id == -2147483648L && y5 != null && y5.location != null && !(y5 instanceof TLRPC.TL_photoSizeEmpty) && !(y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                String str21 = y4.location.volume_id + "_" + y4.location.local_id;
                String str22 = y5.location.volume_id + "_" + y5.location.local_id;
                if (!str21.equals(str22)) {
                    new File(ok4.B(4), str21.concat(str20)).renameTo(new File(ok4.B(4), str22.concat(str20)));
                    wz5.z().O(str21, str22, xz5.c(y5, messageMedia.document), z9);
                    y4.location = y5.location;
                    y4.size = y5.size;
                }
            } else if (y5 != null && y4 != null && fi7.H4(message5) && (fileLocation = y4.location) != null) {
                y5.location = fileLocation;
            } else if (y4 == null || (y4.location instanceof TLRPC.TL_fileLocationUnavailable) || (y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                messageMedia9.document.thumbs = messageMedia.document.thumbs;
            }
        } else {
            ok4.y(photo16.sizes, 40, false, null, false);
            TLRPC.PhotoSize y6 = ok4.y(photo.sizes, 40, false, null, false);
            if (photo16.sizes.size() == 1 && (photo16.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                photo16.sizes = photo.sizes;
            } else {
                int i14 = 0;
                while (i14 < photo16.sizes.size()) {
                    TLRPC.PhotoSize photoSize11 = photo16.sizes.get(i14);
                    if (photoSize11 == null || photoSize11.location == null || photoSize11.type == null) {
                        z4 = z2;
                        photo2 = photo16;
                        str7 = str13;
                        str8 = str;
                        str9 = str3;
                        photoSize2 = y6;
                    } else {
                        str8 = str;
                        int i15 = 0;
                        while (i15 < photo.sizes.size()) {
                            TLRPC.PhotoSize photoSize12 = photo.sizes.get(i15);
                            if (photoSize12 != null) {
                                i4 = i15;
                                if (photoSize12.location == null || (photoSize12 instanceof TLRPC.TL_photoSizeEmpty) || (str10 = photoSize12.type) == null) {
                                    z5 = z2;
                                    photo4 = photo16;
                                    photoSize3 = y6;
                                    i3 = i14;
                                } else {
                                    photoSize3 = y6;
                                    i3 = i14;
                                    if ((photoSize11.location.volume_id == -2147483648L && str10.equals(photoSize11.type)) || (photoSize12.w == photoSize11.w && photoSize12.h == photoSize11.h)) {
                                        StringBuilder sb6 = new StringBuilder();
                                        TLRPC.Photo photo17 = photo16;
                                        sb6.append(photoSize11.location.volume_id);
                                        sb6.append("_");
                                        sb6.append(photoSize11.location.local_id);
                                        String sb7 = sb6.toString();
                                        String str23 = photoSize12.location.volume_id + "_" + photoSize12.location.local_id;
                                        if (sb7.equals(str23)) {
                                            z4 = z;
                                            photo3 = photo17;
                                            str9 = str3;
                                        } else {
                                            photo3 = photo17;
                                            str9 = str3;
                                            File file6 = new File(ok4.B(4), sb7.concat(str9));
                                            if (messageMedia.ttl_seconds != 0 || ((photo.sizes.size() != 1 && photoSize12.w <= 90 && photoSize12.h <= 90) || z3)) {
                                                file = new File(ok4.B(4), str23.concat(str9));
                                            } else {
                                                ok4.I(eqaVar.currentAccount);
                                                file = ok4.M(photoSize12, null, true, true);
                                            }
                                            file6.renameTo(file);
                                            z4 = z;
                                            wz5.z().O(sb7, str23, xz5.i(photoSize12, photo), z4);
                                            photoSize11.location = photoSize12.location;
                                            photoSize11.size = photoSize12.size;
                                        }
                                        photoSize2 = photoSize3;
                                        i14 = i3;
                                        photo2 = photo3;
                                        str7 = str13;
                                    } else {
                                        z5 = z2;
                                        photo4 = photo16;
                                    }
                                }
                            } else {
                                z5 = z2;
                                photo4 = photo16;
                                photoSize3 = y6;
                                i3 = i14;
                                i4 = i15;
                            }
                            y6 = photoSize3;
                            i14 = i3;
                            photo16 = photo4;
                            str3 = str3;
                            i15 = i4 + 1;
                            z2 = z5;
                            eqaVar = this;
                        }
                        z4 = z2;
                        photo3 = photo16;
                        photoSize3 = y6;
                        i3 = i14;
                        str9 = str3;
                        String str24 = photoSize11.location.volume_id + "_" + photoSize11.location.local_id;
                        new File(ok4.B(4), str24.concat(str9)).delete();
                        if (str13.equals(photoSize11.type) && photoSize3 != null) {
                            photo2 = photo3;
                            i14 = i3;
                            photo2.sizes.set(i14, photoSize3);
                            xz5 i16 = xz5.i(photoSize3, photo);
                            str7 = str13;
                            photoSize2 = photoSize3;
                            wz5.z().O(str24, i16.q(message5, null, false), i16, z4);
                        }
                        photoSize2 = photoSize3;
                        i14 = i3;
                        photo2 = photo3;
                        str7 = str13;
                    }
                    i14++;
                    str13 = str7;
                    z2 = z4;
                    photo16 = photo2;
                    str = str8;
                    y6 = photoSize2;
                    eqaVar = this;
                    str3 = str9;
                }
            }
            TLRPC.Photo photo18 = photo16;
            str4 = str;
            photo18.id = photo.id;
            photo18.dc_id = photo.dc_id;
            photo18.access_hash = photo.access_hash;
        }
        TLRPC.Document document9 = messageMedia9.document;
        TLRPC.Document document10 = messageMedia.document;
        document9.dc_id = document10.dc_id;
        document9.id = document10.id;
        document9.access_hash = document10.access_hash;
        int i17 = 0;
        while (true) {
            if (i17 >= messageMedia9.document.attributes.size()) {
                bArr = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = messageMedia9.document.attributes.get(i17);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                bArr = documentAttribute.waveform;
                break;
            }
            i17++;
        }
        messageMedia9.document.attributes = messageMedia.document.attributes;
        if (bArr != null) {
            for (int i18 = 0; i18 < messageMedia9.document.attributes.size(); i18++) {
                TLRPC.DocumentAttribute documentAttribute2 = messageMedia9.document.attributes.get(i18);
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                    documentAttribute2.waveform = bArr;
                    documentAttribute2.flags |= 4;
                }
            }
        }
        TLRPC.Document document11 = messageMedia9.document;
        TLRPC.Document document12 = messageMedia.document;
        document11.size = document12.size;
        document11.mime_type = document12.mime_type;
        if ((message5.flags & 4) == 0 && ((message5.out || message5.dialog_id == getUserConfig().e()) && !fi7.m4(message5))) {
            boolean Y3 = fi7.Y3(messageMedia.document);
            TLRPC.Document document13 = messageMedia.document;
            if (Y3) {
                if (fi7.h3(document13) ? getMessagesController().r4.Z0.f : true) {
                    getMediaDataController().c(messageMedia.document, message5.date, true);
                }
            } else if (fi7.F4(document13) || fi7.U2(messageMedia.document, true)) {
                x57 mediaDataController = getMediaDataController();
                TLRPC.Document document14 = messageMedia.document;
                int i19 = message5.date;
                message3 = message5;
                str5 = str2;
                mediaDataController.d(0, message3, document14, i19, false);
                tL_messageExtendedMedia4 = tL_messageExtendedMedia3;
                str6 = tL_messageExtendedMedia3 == null ? tL_messageExtendedMedia4.attachPath : message11.attachPath;
                if (str6 != null || !str6.startsWith(ok4.B(4).getAbsolutePath()) || fi7.E3(messageMedia.document, false)) {
                    if (tL_messageExtendedMedia4 == null) {
                        tL_messageExtendedMedia4.attachPath = str6;
                        return;
                    } else {
                        message3.attachPath = str6;
                        message3.message = message11.message;
                        return;
                    }
                }
                File file7 = new File(str6);
                ok4.I(this.currentAccount);
                File M3 = ok4.M(messageMedia.document, null, messageMedia.ttl_seconds != 0, true);
                if (!file7.renameTo(M3)) {
                    if (file7.exists()) {
                        if (tL_messageExtendedMedia4 != null) {
                            tL_messageExtendedMedia4.attachPath = str6;
                        } else {
                            message3.attachPath = str6;
                        }
                        fi7Var3 = fi7Var;
                    } else {
                        fi7Var3 = fi7Var;
                        if (tL_messageExtendedMedia4 == null) {
                            fi7Var3.y0 = false;
                        }
                    }
                    if (tL_messageExtendedMedia4 == null) {
                        fi7Var3.z0 = M3.exists();
                    }
                    message3.message = message11.message;
                    return;
                }
                if (fi7.X4(message3)) {
                    fi7Var.y0 = true;
                    return;
                }
                fi7Var.z0 = fi7Var.y0;
                fi7Var.y0 = false;
                if (tL_messageExtendedMedia4 != null) {
                    tL_messageExtendedMedia4.attachPath = str5;
                } else {
                    message11.attachPath = str5;
                }
                if (str4 != null) {
                    String str25 = str4;
                    if (str25.startsWith("http")) {
                        et7 messagesStorage3 = getMessagesStorage();
                        String file8 = M3.toString();
                        TLRPC.Document document15 = messageMedia9.document;
                        messagesStorage3.getClass();
                        if (str25.length() != 0) {
                            if ((file8 == null || file8.length() == 0) && document15 == null) {
                                return;
                            }
                            messagesStorage3.a.b(new yb7(messagesStorage3, document15, str25, file8, (byte) 11));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        message3 = message5;
        str5 = str2;
        tL_messageExtendedMedia4 = tL_messageExtendedMedia3;
        if (tL_messageExtendedMedia3 == null) {
        }
        if (str6 != null) {
        }
        if (tL_messageExtendedMedia4 == null) {
        }
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = wz5.H(str, uri, cn.b1(z), cn.b1(z), true);
        if (H == null) {
            H = wz5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = wz5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = wz5.X(null, bitmap, Bitmap.CompressFormat.JPEG, cn.b1(z), cn.b1(z), 99, false, 101, 101, false);
        } else {
            X = wz5.X(null, bitmap, Bitmap.CompressFormat.JPEG, cn.b1(z), cn.b1(z), 80, false, 101, 101, false);
        }
        if (X != null) {
            arrayList.add(X);
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        getUserConfig().u(false);
        TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
        tL_photo.date = getConnectionsManager().getCurrentTime();
        tL_photo.sizes = arrayList;
        tL_photo.file_reference = new byte[0];
        return tL_photo;
    }

    public final void z0(qpa qpaVar, TLRPC.InputMedia inputMedia, TLRPC.InputEncryptedFile inputEncryptedFile, String str) {
        int i = j38.Y1;
        byte b = 0;
        if (inputMedia == null) {
            if (inputEncryptedFile != null) {
                TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) qpaVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                        break;
                    }
                    if (tL_messages_sendEncryptedMultiMedia.files.get(i2) == inputEncryptedFile) {
                        e0((TLRPC.Message) qpaVar.z.get(i2), qpaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    }
                    i2++;
                }
                s0(qpaVar, false);
                return;
            }
            return;
        }
        TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
        tLMethod_messages_uploadMedia.media = inputMedia;
        TLMethod tLMethod = qpaVar.c;
        if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
            TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod;
            tLMethod_messages_uploadMedia.peer = tLMethod_messages_sendMultiMedia.peer;
            int i3 = 0;
            while (true) {
                if (i3 >= tLMethod_messages_sendMultiMedia.multi_media.size()) {
                    break;
                }
                if (tLMethod_messages_sendMultiMedia.multi_media.get(i3).media == inputMedia) {
                    e0((TLRPC.Message) qpaVar.z.get(i3), qpaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                }
                i3++;
            }
        } else {
            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    tLMethod_messages_uploadMedia.peer = tL_messages_sendMedia.peer;
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= tL_inputMediaPaidMedia.extended_media.size()) {
                            break;
                        }
                        if (tL_inputMediaPaidMedia.extended_media.get(i4) == inputMedia) {
                            e0((TLRPC.Message) qpaVar.z.get(i4), qpaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i4++;
                    }
                } else {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                    TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                    if (inputMedia3 instanceof TLRPC.TL_inputMediaPoll) {
                        tLMethod_messages_uploadMedia.peer = tL_messages_sendMedia2.peer;
                        int a = jy8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= qpaVar.C.size()) {
                                break;
                            }
                            if (((Integer) qpaVar.C.get(i5)).intValue() == a) {
                                e0((TLRPC.Message) qpaVar.z.get(i5), qpaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
            if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod;
                TLRPC.InputMedia inputMedia4 = tLMethod_ephemeral_sendMessage.media;
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    tLMethod_messages_uploadMedia.peer = tLMethod_ephemeral_sendMessage.peer;
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                            break;
                        }
                        if (tL_inputMediaPaidMedia2.extended_media.get(i6) == inputMedia) {
                            e0((TLRPC.Message) qpaVar.z.get(i6), qpaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i6++;
                    }
                } else {
                    TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage2 = (TLMethod_ephemeral_sendMessage) tLMethod;
                    TLRPC.InputMedia inputMedia5 = tLMethod_ephemeral_sendMessage2.media;
                    if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                        tLMethod_messages_uploadMedia.peer = tLMethod_ephemeral_sendMessage2.peer;
                        int a2 = jy8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                        int i7 = 0;
                        while (true) {
                            if (i7 >= qpaVar.C.size()) {
                                break;
                            }
                            if (((Integer) qpaVar.C.get(i7)).intValue() == a2) {
                                e0((TLRPC.Message) qpaVar.z.get(i7), qpaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i7++;
                        }
                    }
                }
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia, new soa(this, inputMedia, qpaVar, b));
    }
}
