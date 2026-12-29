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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oha extends ph0 implements ax7 {
    public static final js3 M = new js3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile oha[] O;
    public final sp6 H;
    public final HashMap I;
    public final HashMap J;
    public final qq K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final sp6 f;
    public final sp6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final sp6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new oha[4];
    }

    public oha(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new sp6();
        this.h = new sp6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new sp6();
        this.y = new HashMap();
        this.H = new sp6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new qq(new v87((Object) this, (byte) 24));
        this.L = new HashMap();
        nm.h3(new l8a(this, (byte) 12));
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

    public static oha B(int i) {
        oha ohaVar;
        oha ohaVar2 = O[i];
        if (ohaVar2 != null) {
            return ohaVar2;
        }
        synchronized (oha.class) {
            ohaVar = O[i];
            if (ohaVar == null) {
                oha[] ohaVarArr = O;
                oha ohaVar3 = new oha(i);
                ohaVarArr[i] = ohaVar3;
                ohaVar = ohaVar3;
            }
        }
        return ohaVar;
    }

    public static String C(j5 j5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF Y1 = pd2.Y1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                pg4.I(j5Var.a);
                File M2 = pg4.M(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(M2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / Y1.x, options.outHeight / Y1.y);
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
        return String.format(Locale.US, z ? "%d_%d@%d_%d_b" : "%d_%d@%d_%d", Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (Y1.x / nm.p)), Integer.valueOf((int) (Y1.y / nm.p)));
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
        CharSequence q1 = nm.q1(charSequence);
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
    public static void J(ArrayList arrayList, final long j, boolean z, boolean z2, boolean z3, final j5 j5Var, long j2, final dc7 dc7Var, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final dc7 dc7Var2, final dc7 dc7Var3, final boolean z4, final int i, final int i2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final zea zeaVar, final long j3, final boolean z5, final long j4, final long j5, final ne7 ne7Var, final os8 os8Var, boolean z6, nk4 nk4Var, final boolean z7) {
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
        fw6 fw6Var;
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
        ydf ydfVar;
        int i7;
        String str9;
        String str10;
        ArrayList arrayList3;
        long j9;
        boolean z10;
        j5 j5Var2;
        String str11;
        String str12;
        String str13;
        File file;
        String str14;
        Object obj;
        String str15;
        Object obj2;
        ydf ydfVar2;
        long j10;
        String str16;
        boolean z11;
        TLRPC.TL_document tL_document;
        String str17;
        String str18;
        nha nhaVar;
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
        final ydf ydfVar3;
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
        nha nhaVar2;
        int i13;
        int i14;
        TLRPC.PhotoSize photoSize2;
        String str24;
        TLRPC.TL_document tL_document2;
        ydf ydfVar4;
        ydf ydfVar5;
        b1c b1cVar;
        int i15;
        int i16;
        TLRPC.FileLocation fileLocation;
        Bitmap decodeFile2;
        fw6 fw6Var2;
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
        Object[] i0;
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
        nha nhaVar3;
        boolean z16;
        TLRPC.TL_photo tL_photo4;
        String str49;
        int i24;
        Object[] i02;
        String str50;
        ?? r3;
        Object[] i03;
        Object obj16;
        Uri uri4;
        Uri uri5;
        Bitmap decodeFile3;
        ArrayList arrayList7 = arrayList;
        j5 j5Var3 = j5Var;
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
            nha nhaVar4 = (nha) arrayList7.get(i25);
            if (nhaVar4.c != null && nhaVar4.p && nhaVar4.q) {
                File file5 = new File(nhaVar4.c);
                File file6 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpeg");
                long j13 = nhaVar4.z;
                try {
                    if (TextUtils.isEmpty(nhaVar4.b)) {
                        m(0L, j13, file5, file6);
                        nhaVar4.c = file6.getAbsolutePath();
                        Pair N0 = nm.N0(file6);
                        if (((Integer) N0.first).intValue() != 0 && (decodeFile3 = BitmapFactory.decodeFile(file6.getAbsolutePath())) != null) {
                            int intValue = ((Integer) N0.second).intValue();
                            Matrix matrix = new Matrix();
                            matrix.postScale(intValue == 1 ? -1.0f : 1.0f, intValue == 2 ? -1.0f : 1.0f, decodeFile3.getWidth() / 2.0f, decodeFile3.getHeight() / 2.0f);
                            matrix.postRotate(((Integer) N0.first).intValue());
                            Bitmap createBitmap = Bitmap.createBitmap(decodeFile3, 0, 0, decodeFile3.getWidth(), decodeFile3.getHeight(), matrix, true);
                            File file7 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".jpeg");
                            createBitmap.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file7));
                            nhaVar4.c = file7.getAbsolutePath();
                            file6.delete();
                        }
                    } else {
                        nhaVar4.c = nhaVar4.b;
                    }
                    nhaVar4.k = null;
                    nhaVar4.o = false;
                    nhaVar4.p = false;
                } catch (Exception e) {
                    ug4.f(e);
                }
            }
            i25++;
        }
        boolean B = gj3.B(j);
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
                nha nhaVar5 = (nha) arrayList7.get(i26);
                if (nhaVar5.l == null && !nhaVar5.o && nhaVar5.k == null) {
                    bw6 bw6Var = nhaVar5.y;
                    if (bw6Var != null && nhaVar5.x) {
                        bw6Var.l();
                        String str53 = nhaVar5.y.h;
                        if (str53 != null) {
                            nhaVar5.c = str53;
                        }
                    }
                    String str54 = nhaVar5.c;
                    if (str54 != null || (uri5 = nhaVar5.a) == null) {
                        str46 = str54;
                    } else {
                        str54 = nm.V0(uri5);
                        str46 = nhaVar5.a.toString();
                    }
                    if (str54 == null || nhaVar5.h > 0) {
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
                        if (arrayList7.size() > r5 || ((z15 && !w0(null, str54)) || !TextUtils.isEmpty(nhaVar5.d))) {
                            nhaVar5.s = r5;
                            str47 = null;
                            if (str54 != null) {
                                File file8 = new File(str54);
                                StringBuilder s = sh4.s(str46);
                                s.append(file8.length());
                                s.append(str52);
                                s.append(file8.lastModified());
                                str48 = s.toString();
                            } else {
                                str48 = str47;
                            }
                            if (z14 && nhaVar5.h == 0 && !z3) {
                                boolean z17 = nhaVar5.x;
                                int i27 = z17 ? !z14 ? 6 : 7 : !z14 ? 0 : 3;
                                if (nhaVar5.q) {
                                    i24 = z17 ? 6 : 0;
                                } else {
                                    if (nhaVar5.p) {
                                        if (z17) {
                                            i24 = 8;
                                        } else {
                                            i27 = 2;
                                        }
                                    }
                                    i02 = cn7.c0(j5Var3.a).i0(i27, str48);
                                    if (i02 != null) {
                                        Object obj17 = i02[0];
                                        if (obj17 instanceof TLRPC.TL_photo) {
                                            TLRPC.TL_photo tL_photo5 = (TLRPC.TL_photo) obj17;
                                            str50 = (String) i02[1];
                                            r3 = tL_photo5;
                                            if (r3 == 0 && nhaVar5.a != null && (i03 = cn7.c0(j5Var3.a).i0(i27, nm.V0(nhaVar5.a))) != null) {
                                                obj16 = i03[0];
                                                if (obj16 instanceof TLRPC.TL_photo) {
                                                    r3 = (TLRPC.TL_photo) obj16;
                                                    str50 = (String) i03[1];
                                                }
                                            }
                                            tL_photo4 = r3;
                                            str49 = str50;
                                            str44 = str51;
                                            z16 = z14;
                                            str45 = str52;
                                            i23 = i26;
                                            nhaVar3 = nhaVar5;
                                            v(j5Var3, z16, tL_photo4, nhaVar5.c, nhaVar5.a, 0L, nhaVar5.x);
                                        }
                                    }
                                    String str55 = str47;
                                    str50 = str55;
                                    r3 = str55;
                                    if (r3 == 0) {
                                        obj16 = i03[0];
                                        if (obj16 instanceof TLRPC.TL_photo) {
                                        }
                                    }
                                    tL_photo4 = r3;
                                    str49 = str50;
                                    str44 = str51;
                                    z16 = z14;
                                    str45 = str52;
                                    i23 = i26;
                                    nhaVar3 = nhaVar5;
                                    v(j5Var3, z16, tL_photo4, nhaVar5.c, nhaVar5.a, 0L, nhaVar5.x);
                                }
                                i27 = i24;
                                i02 = cn7.c0(j5Var3.a).i0(i27, str48);
                                if (i02 != null) {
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
                                nhaVar3 = nhaVar5;
                                v(j5Var3, z16, tL_photo4, nhaVar5.c, nhaVar5.a, 0L, nhaVar5.x);
                            } else {
                                str44 = str51;
                                str45 = str52;
                                nhaVar3 = nhaVar5;
                                z16 = z14;
                                i23 = i26;
                                tL_photo4 = null;
                                str49 = null;
                            }
                            boolean z18 = z16;
                            lha lhaVar = new lha();
                            hashMap5.put(nhaVar3, lhaVar);
                            if (tL_photo4 != null) {
                                lhaVar.b = str49;
                                lhaVar.a = tL_photo4;
                                j5Var3 = j5Var;
                                B = z18;
                            } else {
                                lhaVar.c = new CountDownLatch(1);
                                ThreadPoolExecutor threadPoolExecutor = N;
                                pj7 pj7Var = new pj7((Object) lhaVar, (Object) j5Var, (Object) nhaVar3, z18, (byte) 14);
                                j5Var3 = j5Var;
                                B = z18;
                                threadPoolExecutor.execute(pj7Var);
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
                    if (!zt5.Z(nhaVar5.a, nhaVar5.c)) {
                        if (str54 == null && (uri4 = nhaVar5.a) != null && (MediaController.F(uri4) || (z15 = MediaController.L(nhaVar5.a)))) {
                            boolean z19 = true;
                            if (arrayList7.size() > 1) {
                                str47 = null;
                            } else if (z15) {
                                str47 = null;
                            } else {
                                str47 = null;
                            }
                            nhaVar5.s = z19;
                            if (str54 != null) {
                            }
                            if (z14) {
                            }
                            str44 = str51;
                            str45 = str52;
                            nhaVar3 = nhaVar5;
                            z16 = z14;
                            i23 = i26;
                            tL_photo4 = null;
                            str49 = null;
                            boolean z182 = z16;
                            lha lhaVar2 = new lha();
                            hashMap5.put(nhaVar3, lhaVar2);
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
                        nhaVar3 = nhaVar5;
                        z16 = z14;
                        i23 = i26;
                        tL_photo4 = null;
                        str49 = null;
                        boolean z1822 = z16;
                        lha lhaVar22 = new lha();
                        hashMap5.put(nhaVar3, lhaVar22);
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
            final nha nhaVar6 = (nha) arrayList7.get(i29);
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
                fw6Var = nhaVar6.l;
                i4 = i29;
                arrayList2 = arrayList8;
                ArrayList arrayList13 = arrayList9;
                hashMap2 = hashMap;
                i5 = size2;
                ArrayList arrayList14 = arrayList10;
                if (fw6Var == null && nhaVar6.k == null) {
                    ArrayList arrayList15 = arrayList11;
                    String str58 = str;
                    if (fw6Var.H) {
                        HashMap hashMap6 = new HashMap();
                        TLRPC.Document document = nhaVar6.l.J;
                        if (document instanceof TLRPC.TL_document) {
                            tL_document3 = (TLRPC.TL_document) document;
                            pg4.I(j5Var3.a);
                            file2 = pg4.N(tL_document3, true);
                        } else {
                            file2 = new File(pg4.B(4), Utilities.a(nhaVar6.l.C) + "." + zt5.x(nhaVar6.l.C, "jpg"));
                            tL_document3 = null;
                        }
                        if (tL_document3 == null) {
                            TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                            str43 = str2;
                            tL_document5.id = 0L;
                            tL_document5.file_reference = new byte[0];
                            tL_document5.date = ConnectionsManager.getInstance(j5Var3.a).getCurrentTime();
                            x0c x0cVar = new x0c();
                            x0cVar.file_name = "animation.gif";
                            tL_document5.attributes.add(x0cVar);
                            tL_document5.size = nhaVar6.l.G;
                            tL_document5.dc_id = 0;
                            if (z || !file2.toString().endsWith("mp4")) {
                                tL_document5.mime_type = "image/gif";
                            } else {
                                tL_document5.mime_type = "video/mp4";
                                tL_document5.attributes.add(new v0c());
                            }
                            if (file2.exists()) {
                                file3 = file2;
                            } else {
                                file3 = null;
                                file2 = null;
                            }
                            if (file2 == null) {
                                file4 = new File(pg4.B(4), Utilities.a(nhaVar6.l.D) + "." + zt5.x(nhaVar6.l.D, "jpg"));
                                if (!file4.exists()) {
                                    file4 = null;
                                }
                            } else {
                                file4 = file2;
                            }
                            if (file4 != null) {
                                if (!B) {
                                    try {
                                        if (nhaVar6.h == 0) {
                                            i22 = ex7.q5;
                                            if (file4.getAbsolutePath().endsWith("mp4")) {
                                                String absolutePath = file4.getAbsolutePath();
                                                float f = i22;
                                                H = zt5.H(absolutePath, null, f, f, true);
                                            } else {
                                                H = q(1, file4.getAbsolutePath());
                                            }
                                            if (H != null) {
                                                float f2 = i22;
                                                TLRPC.PhotoSize V = zt5.V(H, f2, f2, i22 > 90 ? 80 : 55, B);
                                                if (V != null) {
                                                    tL_document5.thumbs.add(V);
                                                    tL_document5.flags |= 1;
                                                }
                                                H.recycle();
                                            }
                                        }
                                    } catch (Exception e2) {
                                        ug4.f(e2);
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
                                fw6 fw6Var3 = nhaVar6.l;
                                tL_photoSize.w = fw6Var3.E;
                                tL_photoSize.h = fw6Var3.F;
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
                        String str59 = nhaVar6.l.C;
                        if (file3 != null) {
                            str59 = file3.toString();
                        }
                        String str60 = str59;
                        String str61 = nhaVar6.l.C;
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
                        j5Var3 = j5Var;
                        nm.h3(new dga(dc7Var, tL_inputPollAnswer, j5Var, tL_document4, str60, hashMap6, nhaVar6, j, dc7Var2, dc7Var3, z4, i, i2, storyItem, pv1Var, zeaVar, z20, j3, z5, j4, j5, ne7Var, os8Var));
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
                        TLRPC.Photo photo = fw6Var.K;
                        TLRPC.TL_photo tL_photo6 = photo instanceof TLRPC.TL_photo ? (TLRPC.TL_photo) photo : null;
                        if (tL_photo6 == null) {
                            File file9 = new File(pg4.B(4), Utilities.a(nhaVar6.l.C) + "." + zt5.x(nhaVar6.l.C, "jpg"));
                            if (!file9.exists() || file9.length() == 0) {
                                uri3 = null;
                            } else {
                                oha B2 = B(j5Var3.a);
                                String file10 = file9.toString();
                                uri3 = null;
                                tL_photo6 = B2.z(file10, null, false);
                                if (tL_photo6 != null) {
                                    z13 = false;
                                    if (tL_photo6 == null) {
                                        File file11 = new File(pg4.B(4), Utilities.a(nhaVar6.l.D) + "." + zt5.x(nhaVar6.l.D, "jpg"));
                                        if (file11.exists()) {
                                            tL_photo6 = B(j5Var3.a).z(file11.toString(), uri3, false);
                                        }
                                        if (tL_photo6 == null) {
                                            tL_photo6 = new TLRPC.TL_photo();
                                            tL_photo6.date = ConnectionsManager.getInstance(j5Var3.a).getCurrentTime();
                                            tL_photo6.file_reference = new byte[0];
                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                            fw6 fw6Var4 = nhaVar6.l;
                                            tL_photoSize2.w = fw6Var4.E;
                                            tL_photoSize2.h = fw6Var4.F;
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
                        String str62 = nhaVar6.l.C;
                        if (str62 != null) {
                            hashMap7.put("originalPath", str62);
                        }
                        if (z2) {
                            int i30 = i3 + 1;
                            hashMap7.put("groupId", String.valueOf(j7));
                            if (z6) {
                                i21 = i4;
                            } else {
                                if (os8Var == null && i30 == 10) {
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
                        j5Var3 = j5Var;
                        nm.h3(new Runnable() { // from class: ega
                            @Override // java.lang.Runnable
                            public final void run() {
                                dc7 dc7Var4 = dc7.this;
                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                j5 j5Var4 = j5Var;
                                TLRPC.TL_photo tL_photo8 = tL_photo7;
                                boolean z22 = z21;
                                nha nhaVar7 = nhaVar6;
                                HashMap hashMap8 = hashMap7;
                                if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                    oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, tL_photo8, null, null, z22 ? nhaVar7.l.C : null, null, hashMap8, false, nhaVar7.u, null);
                                    return;
                                }
                                mha d = mha.d(null, nhaVar7.d, null, tL_photo8, null, null, null, null, null, null, j, z22 ? nhaVar7.l.C : null, dc7Var2, dc7Var3, null, true, null, nhaVar7.i, null, hashMap8, z4, i, i2, nhaVar7.h, null, null, false, nhaVar7.u);
                                d.H = storyItem;
                                d.J = pv1Var;
                                d.K = zeaVar;
                                d.Q = j3;
                                d.L = z5;
                                d.S = j4;
                                d.T = j5;
                                d.V = ne7Var;
                                d.k = nhaVar7.B;
                                d.j = os8Var;
                                oha.B(j5Var4.a).q0(d);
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
                    if ((nhaVar6.o && nhaVar6.k == null) || (nhaVar6.p && nhaVar6.q)) {
                        String str63 = nhaVar6.c;
                        if (str63 != null || (uri2 = nhaVar6.a) == null) {
                            str25 = str63;
                            str26 = str25;
                        } else {
                            str26 = (Build.VERSION.SDK_INT < 30 || !"content".equals(uri2.getScheme())) ? nm.V0(nhaVar6.a) : null;
                            str25 = nhaVar6.a.toString();
                        }
                        if (nk4Var == null || nhaVar6.a == null || !nk4Var.L1().hasMimeType("image/png")) {
                            str27 = "";
                            str28 = str25;
                            str29 = str7;
                            str30 = str6;
                        } else {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                InputStream openInputStream = a.b.getContentResolver().openInputStream(nhaVar6.a);
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                                    StringBuilder sb = new StringBuilder();
                                    str30 = str6;
                                    try {
                                        sb.append(str30);
                                        sb.append(apa.p());
                                        str29 = str7;
                                        try {
                                            sb.append(str29);
                                            str27 = "";
                                            try {
                                                str28 = str25;
                                                try {
                                                    File file12 = new File(pg4.B(4), sb.toString());
                                                    fileOutputStream = new FileOutputStream(file12);
                                                    try {
                                                        decodeStream.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
                                                        apa.z();
                                                        nhaVar6.a = Uri.fromFile(file12);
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
                                                            ug4.f(th);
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
                                                    ug4.f(th);
                                                    if (inputStream != null) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str28 = str25;
                                                inputStream = openInputStream;
                                                fileOutputStream = null;
                                                ug4.f(th);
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
                            if (!zt5.Z(nhaVar6.a, nhaVar6.c)) {
                                if (nhaVar6.s || str26 == null) {
                                    str31 = str3;
                                } else {
                                    str31 = str3;
                                    if ((str26.endsWith(str31) || str26.endsWith(str29)) && nhaVar6.h <= 0) {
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
                                            arrayList6.add(nhaVar6.a);
                                            arrayList11.add(nhaVar6.d);
                                            arrayList17.add(nhaVar6.i);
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
                                                StringBuilder s2 = sh4.s(str33);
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
                                                lha lhaVar3 = (lha) hashMap3.get(nhaVar6);
                                                TLRPC.TL_photo tL_photo8 = lhaVar3.a;
                                                String str64 = lhaVar3.b;
                                                if (tL_photo8 == null) {
                                                    try {
                                                        lhaVar3.c.await();
                                                    } catch (Exception e3) {
                                                        ug4.f(e3);
                                                    }
                                                    tL_photo3 = lhaVar3.a;
                                                    str40 = lhaVar3.b;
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
                                                if (z9 || nhaVar6.h != 0 || z3) {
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
                                                    int i32 = nhaVar6.x ? !z9 ? 6 : 7 : !z9 ? 0 : 3;
                                                    Object[] i04 = cn7.c0(j5Var3.a).i0(i32, str35);
                                                    String str65 = str35;
                                                    if (i04 != null) {
                                                        Object obj18 = i04[0];
                                                        hashMap3 = hashMap3;
                                                        if (obj18 instanceof TLRPC.TL_photo) {
                                                            tL_photo = (TLRPC.TL_photo) obj18;
                                                            i18 = 1;
                                                            str41 = (String) i04[1];
                                                            if (tL_photo == null && nhaVar6.a != null && (i0 = cn7.c0(j5Var3.a).i0(i32, nm.V0(nhaVar6.a))) != null) {
                                                                obj15 = i0[0];
                                                                if (obj15 instanceof TLRPC.TL_photo) {
                                                                    tL_photo = (TLRPC.TL_photo) obj15;
                                                                    str39 = (String) i0[i18];
                                                                    String str66 = nhaVar6.c;
                                                                    Uri uri6 = nhaVar6.a;
                                                                    str3 = str31;
                                                                    str37 = str34;
                                                                    str9 = str30;
                                                                    str38 = str65;
                                                                    obj14 = "originalPath";
                                                                    i17 = i18;
                                                                    str36 = str32;
                                                                    obj11 = "1";
                                                                    obj13 = "groupId";
                                                                    j5Var3 = j5Var;
                                                                    obj12 = "final";
                                                                    v(j5Var3, z9, tL_photo, str66, uri6, 0L, false);
                                                                }
                                                            }
                                                            str39 = str41;
                                                            String str662 = nhaVar6.c;
                                                            Uri uri62 = nhaVar6.a;
                                                            str3 = str31;
                                                            str37 = str34;
                                                            str9 = str30;
                                                            str38 = str65;
                                                            obj14 = "originalPath";
                                                            i17 = i18;
                                                            str36 = str32;
                                                            obj11 = "1";
                                                            obj13 = "groupId";
                                                            j5Var3 = j5Var;
                                                            obj12 = "final";
                                                            v(j5Var3, z9, tL_photo, str662, uri62, 0L, false);
                                                        }
                                                    } else {
                                                        hashMap3 = hashMap3;
                                                    }
                                                    i18 = 1;
                                                    str41 = null;
                                                    tL_photo = null;
                                                    if (tL_photo == null) {
                                                        obj15 = i0[0];
                                                        if (obj15 instanceof TLRPC.TL_photo) {
                                                        }
                                                    }
                                                    str39 = str41;
                                                    String str6622 = nhaVar6.c;
                                                    Uri uri622 = nhaVar6.a;
                                                    str3 = str31;
                                                    str37 = str34;
                                                    str9 = str30;
                                                    str38 = str65;
                                                    obj14 = "originalPath";
                                                    i17 = i18;
                                                    str36 = str32;
                                                    obj11 = "1";
                                                    obj13 = "groupId";
                                                    j5Var3 = j5Var;
                                                    obj12 = "final";
                                                    v(j5Var3, z9, tL_photo, str6622, uri622, 0L, false);
                                                }
                                                if (tL_photo == null) {
                                                    TLRPC.TL_photo z22 = B(j5Var3.a).z(nhaVar6.c, nhaVar6.a, false);
                                                    if (z9 && nhaVar6.r) {
                                                        new File(nhaVar6.c).delete();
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
                                                ArrayList arrayList18 = nhaVar6.j;
                                                ?? r0 = (arrayList18 == null || arrayList18.isEmpty()) ? 0 : i17;
                                                tL_photo2.has_stickers = r0;
                                                if (r0 != 0) {
                                                    SerializedData serializedData = new SerializedData((nhaVar6.j.size() * 20) + 4);
                                                    serializedData.writeInt32(nhaVar6.j.size());
                                                    for (int i33 = 0; i33 < nhaVar6.j.size(); i33++) {
                                                        ((y5c) nhaVar6.j.get(i33)).serializeToStream(serializedData);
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
                                                        ug4.f(e4);
                                                    }
                                                }
                                                TLRPC.PhotoSize w = pg4.w(nm.b1(nhaVar6.x), tL_photo2.sizes);
                                                if (w != null) {
                                                    strArr[0] = C(j5Var3, w, bitmapArr, false, false);
                                                }
                                                if (z2) {
                                                    i28 = i3 + 1;
                                                    hashMap8.put(obj13, String.valueOf(j7));
                                                    if (z6) {
                                                        i19 = i5;
                                                        i20 = i4;
                                                    } else {
                                                        if (os8Var == null && i28 == 10) {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        } else {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        }
                                                        hashMap8.put(obj12, obj11);
                                                        j12 = 0;
                                                        final boolean z23 = nhaVar6.x;
                                                        i6 = i20;
                                                        final String str67 = str40;
                                                        str42 = str37;
                                                        j5Var3 = j5Var;
                                                        nm.h3(new Runnable() { // from class: gga
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                Bitmap[] bitmapArr2 = bitmapArr;
                                                                if (bitmapArr2[0] != null) {
                                                                    String[] strArr2 = strArr;
                                                                    if (strArr2[0] != null) {
                                                                        zt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                                    }
                                                                }
                                                                dc7 dc7Var4 = dc7Var;
                                                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                j5 j5Var4 = j5Var;
                                                                TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                                HashMap hashMap9 = hashMap8;
                                                                nha nhaVar7 = nhaVar6;
                                                                String str68 = str67;
                                                                if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                    oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, tL_photo9, null, null, null, null, hashMap9, false, nhaVar7.u, str68);
                                                                    return;
                                                                }
                                                                mha d = mha.d(null, nhaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, dc7Var2, dc7Var3, null, true, null, nhaVar7.i, null, hashMap9, z4, i, i2, nhaVar7.h, str68, null, z7, nhaVar7.u);
                                                                d.H = storyItem;
                                                                d.J = pv1Var;
                                                                d.K = zeaVar;
                                                                d.Q = j3;
                                                                d.L = z5;
                                                                d.R = nhaVar7.w;
                                                                d.k = nhaVar7.B;
                                                                d.S = j4;
                                                                d.T = j5;
                                                                d.V = ne7Var;
                                                                d.U = z23;
                                                                d.j = os8Var;
                                                                oha.B(j5Var4.a).q0(d);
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
                                                final boolean z232 = nhaVar6.x;
                                                i6 = i20;
                                                final String str672 = str40;
                                                str42 = str37;
                                                j5Var3 = j5Var;
                                                nm.h3(new Runnable() { // from class: gga
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Bitmap[] bitmapArr2 = bitmapArr;
                                                        if (bitmapArr2[0] != null) {
                                                            String[] strArr2 = strArr;
                                                            if (strArr2[0] != null) {
                                                                zt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                            }
                                                        }
                                                        dc7 dc7Var4 = dc7Var;
                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                        j5 j5Var4 = j5Var;
                                                        TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                        HashMap hashMap9 = hashMap8;
                                                        nha nhaVar7 = nhaVar6;
                                                        String str68 = str672;
                                                        if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                                            oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, tL_photo9, null, null, null, null, hashMap9, false, nhaVar7.u, str68);
                                                            return;
                                                        }
                                                        mha d = mha.d(null, nhaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, dc7Var2, dc7Var3, null, true, null, nhaVar7.i, null, hashMap9, z4, i, i2, nhaVar7.h, str68, null, z7, nhaVar7.u);
                                                        d.H = storyItem;
                                                        d.J = pv1Var;
                                                        d.K = zeaVar;
                                                        d.Q = j3;
                                                        d.L = z5;
                                                        d.R = nhaVar7.w;
                                                        d.k = nhaVar7.B;
                                                        d.S = j4;
                                                        d.T = j5;
                                                        d.V = ne7Var;
                                                        d.U = z232;
                                                        d.j = os8Var;
                                                        oha.B(j5Var4.a).q0(d);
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
                                                arrayList5.add(nhaVar6.a);
                                                arrayList11.add(nhaVar6.d);
                                                arrayList19.add(nhaVar6.i);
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
                                if (nhaVar6.s || str26 != null || (uri = nhaVar6.a) == null) {
                                    str7 = str29;
                                } else {
                                    boolean F = MediaController.F(uri);
                                    Uri uri7 = nhaVar6.a;
                                    str7 = str29;
                                    if (F) {
                                        String uri8 = uri7.toString();
                                        str57 = "gif";
                                        str32 = MediaController.o(-1L, nhaVar6.a, "gif");
                                        z12 = true;
                                        str33 = uri8;
                                        if (z12) {
                                        }
                                    } else if (MediaController.L(uri7)) {
                                        str33 = nhaVar6.a.toString();
                                        str57 = "webp";
                                        str32 = MediaController.o(-1L, nhaVar6.a, "webp");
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
                        str57 = str26 != null ? pg4.F(new File(str26)) : str27;
                        str32 = str26;
                        str33 = str28;
                        z12 = true;
                        if (z12) {
                        }
                    } else {
                        str8 = str4;
                        i6 = i4;
                        if (z) {
                            ydf ydfVar6 = nhaVar6.k;
                            if (ydfVar6 == null) {
                                ydfVar6 = n(nhaVar6.z, nhaVar6.c);
                            }
                            ydfVar = ydfVar6;
                        } else {
                            ydfVar = null;
                        }
                        if ((!z || (ydfVar == null && !nhaVar6.c.endsWith("mp4"))) && !nhaVar6.p) {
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
                            arrayList8.add(nhaVar6.c);
                            arrayList9.add(nhaVar6.c);
                            arrayList3.add(nhaVar6.a);
                            arrayList11.add(nhaVar6.d);
                            arrayList21.add(nhaVar6.i);
                            arrayList12 = arrayList21;
                            arrayList10 = arrayList3;
                        } else {
                            String str69 = nhaVar6.c;
                            if (str69 == null && (fw6Var2 = nhaVar6.l) != null) {
                                if (fw6Var2.K instanceof TLRPC.TL_photo) {
                                    pg4.I(j5Var3.a);
                                    str69 = pg4.N(nhaVar6.l.K, true).getAbsolutePath();
                                    nhaVar6.c = str69;
                                } else {
                                    str69 = new File(pg4.B(4), Utilities.a(nhaVar6.l.C) + "." + zt5.x(nhaVar6.l.C, "jpg")).getAbsolutePath();
                                    nhaVar6.c = str69;
                                }
                            }
                            String str70 = str69;
                            File file14 = new File(str70);
                            StringBuilder s3 = sh4.s(str70);
                            s3.append(file14.length());
                            s3.append(str8);
                            s3.append(file14.lastModified());
                            String sb2 = s3.toString();
                            if (ydfVar != null) {
                                boolean z24 = ydfVar.u;
                                StringBuilder sb3 = new StringBuilder(sb2);
                                sb3.append(ydfVar.r);
                                sb3.append(str8);
                                sb3.append(ydfVar.a);
                                sb3.append(str8);
                                sb3.append(ydfVar.b);
                                sb3.append(ydfVar.u ? "_m" : "");
                                sb2 = sb3.toString();
                                if (ydfVar.k != ydfVar.h) {
                                    StringBuilder l = h50.l(sb2, str8);
                                    l.append(ydfVar.k);
                                    sb2 = l.toString();
                                }
                                long j17 = ydfVar.a;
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
                            if (z9 || nhaVar6.h != 0 || z3 || !(ydfVar == null || (ydfVar.B == null && ydfVar.C == null && ydfVar.H == null && ydfVar.I == null))) {
                                j5Var2 = j5Var;
                            } else {
                                j5Var2 = j5Var;
                                Object[] i05 = cn7.c0(j5Var2.a).i0(!z9 ? 2 : 5, str71);
                                if (i05 != null) {
                                    Object obj19 = i05[0];
                                    if (obj19 instanceof TLRPC.TL_document) {
                                        String str72 = (String) i05[1];
                                        String str73 = nhaVar6.c;
                                        str11 = str71;
                                        str14 = ".";
                                        str13 = "video/mp4";
                                        obj = "1";
                                        file = file14;
                                        str15 = str8;
                                        str12 = str70;
                                        tL_document = (TLRPC.TL_document) obj19;
                                        obj2 = "originalPath";
                                        ydfVar2 = ydfVar;
                                        j10 = j9;
                                        str16 = "mp4";
                                        z11 = z9;
                                        v(j5Var2, z11, tL_document, str73, null, j10, false);
                                        str17 = str72;
                                        if (tL_document != null) {
                                            if (nhaVar6.c == null || !nhaVar6.p) {
                                                z9 = z11;
                                                str18 = str17;
                                                obj9 = "parentObject";
                                                obj10 = "masks";
                                                str20 = str5;
                                                str21 = str6;
                                            } else {
                                                File file15 = new File(nhaVar6.c);
                                                File B3 = pg4.B(4);
                                                z9 = z11;
                                                str21 = str6;
                                                StringBuilder sb4 = new StringBuilder(str21);
                                                sb4.append(apa.p());
                                                str18 = str17;
                                                str20 = str5;
                                                sb4.append(str20);
                                                File file16 = new File(B3, sb4.toString());
                                                File file17 = new File(pg4.B(4), str21 + apa.p() + ".mp4");
                                                long j18 = nhaVar6.z;
                                                try {
                                                    m(j18, file15.length(), file15, file17);
                                                    str23 = file17.getAbsolutePath();
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    obj9 = "parentObject";
                                                }
                                                try {
                                                    nhaVar6.c = str23;
                                                    if (TextUtils.isEmpty(nhaVar6.b)) {
                                                        m(0L, j18, file15, file16);
                                                        nhaVar6.f = file16.getAbsolutePath();
                                                        Pair N02 = nm.N0(file16);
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
                                                                ug4.f(e);
                                                                String str74 = nhaVar6.e;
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
                                                                ydfVar4 = nhaVar2.k;
                                                                if (ydfVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                j5Var2.e().u(false);
                                                                ydfVar5 = nhaVar2.k;
                                                                if (ydfVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(b1cVar);
                                                                if (ydfVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(nhaVar2.c, b1cVar, null);
                                                                str12 = str23;
                                                                nhaVar = nhaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = zt5.m(nhaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (ydfVar3 != null) {
                                                                }
                                                                if (ydfVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (nhaVar.p) {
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
                                                                final nha nhaVar7 = nhaVar;
                                                                final TLRPC.TL_document tL_document6 = tL_document;
                                                                final String str76 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str77 = str12;
                                                                j5Var3 = j5Var;
                                                                nm.h3(new Runnable() { // from class: fga
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap2;
                                                                        if (bitmap3 != null && (str78 = str76) != null) {
                                                                            zt5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        dc7 dc7Var4 = dc7Var;
                                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                        j5 j5Var4 = j5Var;
                                                                        ydf ydfVar7 = ydfVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document6;
                                                                        String str79 = str77;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        nha nhaVar8 = nhaVar7;
                                                                        String str80 = str75;
                                                                        if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                            oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, null, ydfVar7, tL_document7, str79, null, hashMap9, false, nhaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        mha f3 = mha.f(tL_document7, ydfVar7, str79, j, dc7Var2, dc7Var3, nhaVar8.d, nhaVar8.i, hashMap9, z4, i, i2, nhaVar8.h, str80, nhaVar8.u);
                                                                        f3.H = storyItem;
                                                                        f3.J = pv1Var;
                                                                        f3.K = zeaVar;
                                                                        f3.Q = j3;
                                                                        f3.L = z5;
                                                                        f3.R = nhaVar8.w;
                                                                        f3.k = nhaVar8.B;
                                                                        f3.o = photoSize3;
                                                                        f3.S = j4;
                                                                        f3.T = j5;
                                                                        f3.V = ne7Var;
                                                                        f3.W = nhaVar8.p;
                                                                        f3.X = nhaVar8.A / 1000;
                                                                        f3.j = os8Var;
                                                                        oha.B(j5Var4.a).q0(f3);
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
                                                                File file18 = new File(pg4.B(4), str21 + apa.p() + str20);
                                                                createBitmap2.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file18));
                                                                nhaVar6.f = file18.getAbsolutePath();
                                                                file16.delete();
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                str23 = str12;
                                                                ug4.f(e);
                                                                String str742 = nhaVar6.e;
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
                                                                ydfVar4 = nhaVar2.k;
                                                                if (ydfVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                j5Var2.e().u(false);
                                                                ydfVar5 = nhaVar2.k;
                                                                if (ydfVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(b1cVar);
                                                                if (ydfVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(nhaVar2.c, b1cVar, null);
                                                                str12 = str23;
                                                                nhaVar = nhaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = zt5.m(nhaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (ydfVar3 != null) {
                                                                }
                                                                if (ydfVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (nhaVar.p) {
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
                                                                final nha nhaVar72 = nhaVar;
                                                                final TLRPC.TL_document tL_document62 = tL_document;
                                                                final String str762 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str772 = str12;
                                                                j5Var3 = j5Var;
                                                                nm.h3(new Runnable() { // from class: fga
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap22;
                                                                        if (bitmap3 != null && (str78 = str762) != null) {
                                                                            zt5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        dc7 dc7Var4 = dc7Var;
                                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                        j5 j5Var4 = j5Var;
                                                                        ydf ydfVar7 = ydfVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document62;
                                                                        String str79 = str772;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        nha nhaVar8 = nhaVar72;
                                                                        String str80 = str752;
                                                                        if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                            oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, null, ydfVar7, tL_document7, str79, null, hashMap9, false, nhaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        mha f3 = mha.f(tL_document7, ydfVar7, str79, j, dc7Var2, dc7Var3, nhaVar8.d, nhaVar8.i, hashMap9, z4, i, i2, nhaVar8.h, str80, nhaVar8.u);
                                                                        f3.H = storyItem;
                                                                        f3.J = pv1Var;
                                                                        f3.K = zeaVar;
                                                                        f3.Q = j3;
                                                                        f3.L = z5;
                                                                        f3.R = nhaVar8.w;
                                                                        f3.k = nhaVar8.B;
                                                                        f3.o = photoSize32;
                                                                        f3.S = j4;
                                                                        f3.T = j5;
                                                                        f3.V = ne7Var;
                                                                        f3.W = nhaVar8.p;
                                                                        f3.X = nhaVar8.A / 1000;
                                                                        f3.j = os8Var;
                                                                        oha.B(j5Var4.a).q0(f3);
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
                                                        nhaVar6.f = nhaVar6.b;
                                                    }
                                                    str12 = str23;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                    ug4.f(e);
                                                    String str7422 = nhaVar6.e;
                                                    if (str7422 == null) {
                                                    }
                                                    if (decodeFile == null) {
                                                        decodeFile = q(1, nhaVar6.c);
                                                    }
                                                    if (decodeFile == null) {
                                                    }
                                                    str24 = null;
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                    }
                                                    ydfVar4 = nhaVar2.k;
                                                    if (ydfVar4 == null) {
                                                    }
                                                    tL_document2.mime_type = str13;
                                                    j5Var2.e().u(false);
                                                    ydfVar5 = nhaVar2.k;
                                                    if (ydfVar5 != null) {
                                                    }
                                                    if (z9) {
                                                    }
                                                    tL_document2.attributes.add(b1cVar);
                                                    if (ydfVar3 != null) {
                                                    }
                                                    if (file.exists()) {
                                                    }
                                                    w(nhaVar2.c, b1cVar, null);
                                                    str12 = str23;
                                                    nhaVar = nhaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                    m = zt5.m(nhaVar.f);
                                                    if (m == null) {
                                                    }
                                                    if (ydfVar3 != null) {
                                                    }
                                                    if (ydfVar3 != null) {
                                                    }
                                                    hashMap4 = new HashMap();
                                                    hashMap4.put(obj8, str11);
                                                    if (nhaVar.p) {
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
                                                    final nha nhaVar722 = nhaVar;
                                                    final TLRPC.TL_document tL_document622 = tL_document;
                                                    final String str7622 = str22;
                                                    i7 = i5;
                                                    str10 = str15;
                                                    final String str7722 = str12;
                                                    j5Var3 = j5Var;
                                                    nm.h3(new Runnable() { // from class: fga
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            String str78;
                                                            Bitmap bitmap3 = bitmap222;
                                                            if (bitmap3 != null && (str78 = str7622) != null) {
                                                                zt5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                            }
                                                            dc7 dc7Var4 = dc7Var;
                                                            TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                            j5 j5Var4 = j5Var;
                                                            ydf ydfVar7 = ydfVar3;
                                                            TLRPC.TL_document tL_document7 = tL_document622;
                                                            String str79 = str7722;
                                                            HashMap hashMap9 = hashMap4;
                                                            nha nhaVar8 = nhaVar722;
                                                            String str80 = str7522;
                                                            if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, null, ydfVar7, tL_document7, str79, null, hashMap9, false, nhaVar8.u, str80);
                                                                return;
                                                            }
                                                            mha f3 = mha.f(tL_document7, ydfVar7, str79, j, dc7Var2, dc7Var3, nhaVar8.d, nhaVar8.i, hashMap9, z4, i, i2, nhaVar8.h, str80, nhaVar8.u);
                                                            f3.H = storyItem;
                                                            f3.J = pv1Var;
                                                            f3.K = zeaVar;
                                                            f3.Q = j3;
                                                            f3.L = z5;
                                                            f3.R = nhaVar8.w;
                                                            f3.k = nhaVar8.B;
                                                            f3.o = photoSize322;
                                                            f3.S = j4;
                                                            f3.T = j5;
                                                            f3.V = ne7Var;
                                                            f3.W = nhaVar8.p;
                                                            f3.X = nhaVar8.A / 1000;
                                                            f3.j = os8Var;
                                                            oha.B(j5Var4.a).q0(f3);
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
                                            String str74222 = nhaVar6.e;
                                            decodeFile = str74222 == null ? BitmapFactory.decodeFile(str74222) : null;
                                            if (decodeFile == null && (decodeFile = r(nhaVar6.c, j10, null, false)) == null) {
                                                decodeFile = q(1, nhaVar6.c);
                                            }
                                            if (decodeFile == null) {
                                                int max = (z9 || nhaVar6.h != 0) ? 90 : Math.max(decodeFile.getWidth(), decodeFile.getHeight());
                                                Bitmap.CompressFormat compressFormat = (ydfVar2 == null || !ydfVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP;
                                                float f3 = max;
                                                int i34 = max > 90 ? 80 : 55;
                                                str19 = str16;
                                                i13 = 90;
                                                ydfVar3 = ydfVar2;
                                                obj6 = obj;
                                                obj7 = "final";
                                                obj8 = obj2;
                                                obj5 = "groupId";
                                                obj3 = obj9;
                                                obj4 = obj10;
                                                i8 = i6;
                                                Bitmap.CompressFormat compressFormat2 = compressFormat;
                                                nhaVar2 = nhaVar6;
                                                bitmap = decodeFile;
                                                photoSize2 = zt5.X(null, bitmap, compressFormat2, f3, f3, i34, z9, 0, 0, false);
                                                if (photoSize2 == null || photoSize2.location == null) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = 0;
                                                    str24 = C(j5Var2, photoSize2, null, true, false);
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                        tL_document2.thumbs.add(photoSize2);
                                                        tL_document2.flags |= 1;
                                                    }
                                                    ydfVar4 = nhaVar2.k;
                                                    if (ydfVar4 == null && ydfVar4.O) {
                                                        tL_document2.mime_type = "video/webm";
                                                    } else {
                                                        tL_document2.mime_type = str13;
                                                    }
                                                    j5Var2.e().u(false);
                                                    ydfVar5 = nhaVar2.k;
                                                    if (ydfVar5 != null && ydfVar5.O) {
                                                        tL_document2.attributes.add(new v0c());
                                                        a1c a1cVar = new a1c();
                                                        a1cVar.alt = "👍";
                                                        a1cVar.stickerset = new vac();
                                                        tL_document2.attributes.add(a1cVar);
                                                        if (photoSize2 != null && (fileLocation = photoSize2.location) != null) {
                                                            Locale locale = Locale.US;
                                                            str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                        }
                                                    }
                                                    if (z9) {
                                                        b1cVar = new TLRPC.TL_documentAttributeVideo_layer159();
                                                    } else {
                                                        b1cVar = new b1c();
                                                        b1cVar.supports_streaming = true;
                                                    }
                                                    tL_document2.attributes.add(b1cVar);
                                                    if (ydfVar3 != null || (!ydfVar3.b() && nhaVar2.o)) {
                                                        if (file.exists()) {
                                                            tL_document2.size = (int) file.length();
                                                        }
                                                        w(nhaVar2.c, b1cVar, null);
                                                    } else {
                                                        if (nhaVar2.o && ydfVar3.u) {
                                                            w(nhaVar2.c, b1cVar, ydfVar3);
                                                            ydfVar3.h = b1cVar.w;
                                                            ydfVar3.i = b1cVar.h;
                                                        } else {
                                                            b1cVar.duration = (int) (ydfVar3.r / 1000);
                                                        }
                                                        int i35 = ydfVar3.g;
                                                        tv6 tv6Var = ydfVar3.I;
                                                        if (tv6Var != null) {
                                                            i15 = tv6Var.i;
                                                            i16 = tv6Var.j;
                                                        } else {
                                                            i15 = ydfVar3.k;
                                                            i16 = ydfVar3.l;
                                                        }
                                                        if (i35 == i13 || i35 == 270) {
                                                            b1cVar.w = i16;
                                                            b1cVar.h = i15;
                                                        } else {
                                                            b1cVar.w = i15;
                                                            b1cVar.h = i16;
                                                        }
                                                        tL_document2.size = ydfVar3.q;
                                                    }
                                                    str12 = str23;
                                                    nhaVar = nhaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                }
                                            } else {
                                                ydfVar3 = ydfVar2;
                                                nhaVar2 = nhaVar6;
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
                                            ydfVar4 = nhaVar2.k;
                                            if (ydfVar4 == null) {
                                            }
                                            tL_document2.mime_type = str13;
                                            j5Var2.e().u(false);
                                            ydfVar5 = nhaVar2.k;
                                            if (ydfVar5 != null) {
                                                tL_document2.attributes.add(new v0c());
                                                a1c a1cVar2 = new a1c();
                                                a1cVar2.alt = "👍";
                                                a1cVar2.stickerset = new vac();
                                                tL_document2.attributes.add(a1cVar2);
                                                if (photoSize2 != null) {
                                                    Locale locale2 = Locale.US;
                                                    str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                }
                                            }
                                            if (z9) {
                                            }
                                            tL_document2.attributes.add(b1cVar);
                                            if (ydfVar3 != null) {
                                            }
                                            if (file.exists()) {
                                            }
                                            w(nhaVar2.c, b1cVar, null);
                                            str12 = str23;
                                            nhaVar = nhaVar2;
                                            tL_document = tL_document2;
                                            str22 = str24;
                                        } else {
                                            z9 = z11;
                                            str18 = str17;
                                            nhaVar = nhaVar6;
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
                                                ydfVar3 = ydfVar2;
                                                str22 = null;
                                                bitmap = null;
                                            } else {
                                                String str78 = nhaVar.e;
                                                Bitmap decodeFile4 = str78 != null ? BitmapFactory.decodeFile(str78) : null;
                                                if (decodeFile4 == null && (decodeFile4 = r(nhaVar.c, j10, null, false)) == null) {
                                                    decodeFile4 = q(1, nhaVar.c);
                                                }
                                                bitmap = decodeFile4;
                                                if (bitmap != null) {
                                                    int max2 = (z9 || nhaVar.h != 0) ? 90 : Math.max(bitmap.getWidth(), bitmap.getHeight());
                                                    float f4 = max2;
                                                    ydfVar3 = ydfVar2;
                                                    photoSize = zt5.X(null, bitmap, (ydfVar2 == null || !ydfVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP, f4, f4, max2 > 90 ? 80 : 55, z9, 0, 0, false);
                                                    if (photoSize == null || photoSize.location == null) {
                                                        i9 = 1;
                                                        str22 = null;
                                                    } else {
                                                        i9 = 1;
                                                        str22 = C(j5Var2, photoSize, null, true, false);
                                                    }
                                                } else {
                                                    ydfVar3 = ydfVar2;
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
                                        m = zt5.m(nhaVar.f);
                                        if (m == null && nhaVar.g != null) {
                                            m = new wt5(nhaVar.g);
                                        }
                                        if (ydfVar3 != null && ydfVar3.u) {
                                            size = tL_document.attributes.size();
                                            i12 = 0;
                                            while (true) {
                                                ArrayList<u0c> arrayList22 = tL_document.attributes;
                                                if (i12 < size) {
                                                    arrayList22.add(new v0c());
                                                    break;
                                                } else if (arrayList22.get(i12) instanceof v0c) {
                                                    break;
                                                } else {
                                                    i12++;
                                                }
                                            }
                                        }
                                        if (ydfVar3 != null && (ydfVar3.b() || !nhaVar.o)) {
                                            File file19 = new File(pg4.B(4), str21 + apa.p() + str14 + (!ydfVar3.O ? "webm" : str19));
                                            apa.z();
                                            str12 = file19.getAbsolutePath();
                                        }
                                        hashMap4 = new HashMap();
                                        hashMap4.put(obj8, str11);
                                        if (nhaVar.p && !TextUtils.isEmpty(nhaVar.f)) {
                                            hashMap4.put("imagePath", nhaVar.f);
                                        }
                                        final String str75222 = str18;
                                        if (str18 != null) {
                                            hashMap4.put(obj3, str75222);
                                        }
                                        if (z10 && z2) {
                                            int i36 = i3 + 1;
                                            hashMap4.put(obj5, String.valueOf(j7));
                                            if (z6 || !((os8Var == null && i36 == 10) || i8 == i5 - 1)) {
                                                i10 = i36;
                                            } else {
                                                hashMap4.put(obj7, obj6);
                                                i10 = i36;
                                                j11 = 0;
                                                if (!z9 && ((ydfVar3 == null || !ydfVar3.O) && (arrayList4 = nhaVar.j) != null && !arrayList4.isEmpty())) {
                                                    tL_document.attributes.add(new y0c());
                                                    SerializedData serializedData2 = new SerializedData((nhaVar.j.size() * 20) + 4);
                                                    serializedData2.writeInt32(nhaVar.j.size());
                                                    for (i11 = 0; i11 < nhaVar.j.size(); i11++) {
                                                        ((y5c) nhaVar.j.get(i11)).serializeToStream(serializedData2);
                                                    }
                                                    hashMap4.put(obj4, Utilities.f(serializedData2.toByteArray()));
                                                    serializedData2.cleanup();
                                                }
                                                final TLRPC.PhotoSize photoSize3222 = m;
                                                str9 = str21;
                                                str5 = str20;
                                                i6 = i8;
                                                final Bitmap bitmap2222 = bitmap;
                                                final nha nhaVar7222 = nhaVar;
                                                final TLRPC.TL_document tL_document6222 = tL_document;
                                                final String str76222 = str22;
                                                i7 = i5;
                                                str10 = str15;
                                                final String str77222 = str12;
                                                j5Var3 = j5Var;
                                                nm.h3(new Runnable() { // from class: fga
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        String str782;
                                                        Bitmap bitmap3 = bitmap2222;
                                                        if (bitmap3 != null && (str782 = str76222) != null) {
                                                            zt5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                        }
                                                        dc7 dc7Var4 = dc7Var;
                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                        j5 j5Var4 = j5Var;
                                                        ydf ydfVar7 = ydfVar3;
                                                        TLRPC.TL_document tL_document7 = tL_document6222;
                                                        String str79 = str77222;
                                                        HashMap hashMap9 = hashMap4;
                                                        nha nhaVar8 = nhaVar7222;
                                                        String str80 = str75222;
                                                        if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                                            oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, null, ydfVar7, tL_document7, str79, null, hashMap9, false, nhaVar8.u, str80);
                                                            return;
                                                        }
                                                        mha f32 = mha.f(tL_document7, ydfVar7, str79, j, dc7Var2, dc7Var3, nhaVar8.d, nhaVar8.i, hashMap9, z4, i, i2, nhaVar8.h, str80, nhaVar8.u);
                                                        f32.H = storyItem;
                                                        f32.J = pv1Var;
                                                        f32.K = zeaVar;
                                                        f32.Q = j3;
                                                        f32.L = z5;
                                                        f32.R = nhaVar8.w;
                                                        f32.k = nhaVar8.B;
                                                        f32.o = photoSize3222;
                                                        f32.S = j4;
                                                        f32.T = j5;
                                                        f32.V = ne7Var;
                                                        f32.W = nhaVar8.p;
                                                        f32.X = nhaVar8.A / 1000;
                                                        f32.j = os8Var;
                                                        oha.B(j5Var4.a).q0(f32);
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
                                            tL_document.attributes.add(new y0c());
                                            SerializedData serializedData22 = new SerializedData((nhaVar.j.size() * 20) + 4);
                                            serializedData22.writeInt32(nhaVar.j.size());
                                            while (i11 < nhaVar.j.size()) {
                                            }
                                            hashMap4.put(obj4, Utilities.f(serializedData22.toByteArray()));
                                            serializedData22.cleanup();
                                        }
                                        final TLRPC.PhotoSize photoSize32222 = m;
                                        str9 = str21;
                                        str5 = str20;
                                        i6 = i8;
                                        final Bitmap bitmap22222 = bitmap;
                                        final nha nhaVar72222 = nhaVar;
                                        final TLRPC.TL_document tL_document62222 = tL_document;
                                        final String str762222 = str22;
                                        i7 = i5;
                                        str10 = str15;
                                        final String str772222 = str12;
                                        j5Var3 = j5Var;
                                        nm.h3(new Runnable() { // from class: fga
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str782;
                                                Bitmap bitmap3 = bitmap22222;
                                                if (bitmap3 != null && (str782 = str762222) != null) {
                                                    zt5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                }
                                                dc7 dc7Var4 = dc7Var;
                                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                j5 j5Var4 = j5Var;
                                                ydf ydfVar7 = ydfVar3;
                                                TLRPC.TL_document tL_document7 = tL_document62222;
                                                String str79 = str772222;
                                                HashMap hashMap9 = hashMap4;
                                                nha nhaVar8 = nhaVar72222;
                                                String str80 = str75222;
                                                if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                                    oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, null, ydfVar7, tL_document7, str79, null, hashMap9, false, nhaVar8.u, str80);
                                                    return;
                                                }
                                                mha f32 = mha.f(tL_document7, ydfVar7, str79, j, dc7Var2, dc7Var3, nhaVar8.d, nhaVar8.i, hashMap9, z4, i, i2, nhaVar8.h, str80, nhaVar8.u);
                                                f32.H = storyItem;
                                                f32.J = pv1Var;
                                                f32.K = zeaVar;
                                                f32.Q = j3;
                                                f32.L = z5;
                                                f32.R = nhaVar8.w;
                                                f32.k = nhaVar8.B;
                                                f32.o = photoSize32222;
                                                f32.S = j4;
                                                f32.T = j5;
                                                f32.V = ne7Var;
                                                f32.W = nhaVar8.p;
                                                f32.X = nhaVar8.A / 1000;
                                                f32.j = os8Var;
                                                oha.B(j5Var4.a).q0(f32);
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
                            ydfVar2 = ydfVar;
                            j10 = j9;
                            str16 = "mp4";
                            z11 = z9;
                            tL_document = null;
                            str17 = null;
                            if (tL_document != null) {
                            }
                            m = zt5.m(nhaVar.f);
                            if (m == null) {
                                m = new wt5(nhaVar.g);
                            }
                            if (ydfVar3 != null) {
                                size = tL_document.attributes.size();
                                i12 = 0;
                                while (true) {
                                    ArrayList<u0c> arrayList222 = tL_document.attributes;
                                    if (i12 < size) {
                                    }
                                    i12++;
                                }
                            }
                            if (ydfVar3 != null) {
                                if (!ydfVar3.O) {
                                }
                                File file192 = new File(pg4.B(4), str21 + apa.p() + str14 + (!ydfVar3.O ? "webm" : str19));
                                apa.z();
                                str12 = file192.getAbsolutePath();
                            }
                            hashMap4 = new HashMap();
                            hashMap4.put(obj8, str11);
                            if (nhaVar.p) {
                                hashMap4.put("imagePath", nhaVar.f);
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
                            final nha nhaVar722222 = nhaVar;
                            final TLRPC.TL_document tL_document622222 = tL_document;
                            final String str7622222 = str22;
                            i7 = i5;
                            str10 = str15;
                            final String str7722222 = str12;
                            j5Var3 = j5Var;
                            nm.h3(new Runnable() { // from class: fga
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str782;
                                    Bitmap bitmap3 = bitmap222222;
                                    if (bitmap3 != null && (str782 = str7622222) != null) {
                                        zt5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                    }
                                    dc7 dc7Var4 = dc7Var;
                                    TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                    j5 j5Var4 = j5Var;
                                    ydf ydfVar7 = ydfVar3;
                                    TLRPC.TL_document tL_document7 = tL_document622222;
                                    String str79 = str7722222;
                                    HashMap hashMap9 = hashMap4;
                                    nha nhaVar8 = nhaVar722222;
                                    String str80 = str752222;
                                    if (dc7Var4 != null || tL_inputPollAnswer2 != null) {
                                        oha.B(j5Var4.a).s(dc7Var4, tL_inputPollAnswer2, null, ydfVar7, tL_document7, str79, null, hashMap9, false, nhaVar8.u, str80);
                                        return;
                                    }
                                    mha f32 = mha.f(tL_document7, ydfVar7, str79, j, dc7Var2, dc7Var3, nhaVar8.d, nhaVar8.i, hashMap9, z4, i, i2, nhaVar8.h, str80, nhaVar8.u);
                                    f32.H = storyItem;
                                    f32.J = pv1Var;
                                    f32.K = zeaVar;
                                    f32.Q = j3;
                                    f32.L = z5;
                                    f32.R = nhaVar8.w;
                                    f32.k = nhaVar8.B;
                                    f32.o = photoSize322222;
                                    f32.S = j4;
                                    f32.T = j5;
                                    f32.V = ne7Var;
                                    f32.W = nhaVar8.p;
                                    f32.X = nhaVar8.A / 1000;
                                    f32.j = os8Var;
                                    oha.B(j5Var4.a).q0(f32);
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
            fw6Var = nhaVar6.l;
            i4 = i29;
            arrayList2 = arrayList8;
            ArrayList arrayList132 = arrayList9;
            hashMap2 = hashMap;
            i5 = size2;
            ArrayList arrayList142 = arrayList10;
            if (fw6Var == null) {
            }
            ArrayList arrayList162 = arrayList11;
            str5 = str;
            str6 = str2;
            str7 = str56;
            hashMap3 = hashMap2;
            j8 = 0;
            z9 = B;
            if (nhaVar6.o) {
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
            arrayList8.add(nhaVar6.c);
            arrayList9.add(nhaVar6.c);
            arrayList3.add(nhaVar6.a);
            arrayList11.add(nhaVar6.d);
            arrayList212.add(nhaVar6.i);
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
            y(j5Var3, j19, i);
        }
        if (nk4Var != null) {
            ((ax5) nk4Var.a).e();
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
                int T = T(j5Var3, str79, str80, uri9, str81, j, dc7Var2, dc7Var3, storyItem, pv1Var, arrayList31, dc7Var, jArr, z26, (CharSequence) arrayList32.get(i41), z4, i, null, z, zeaVar, j3, z5, j4, j5, ne7Var, null, -1);
                if (T != 0) {
                    nm.h3(new yl7(T, j5Var3, b2));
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
        if (z21.a) {
            ug4.b("total send time = " + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    public static void Q(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, dc7 dc7Var, dc7 dc7Var2, pv1 pv1Var, boolean z, int i, int i2, zea zeaVar, long j2, long j3, long j4) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        qoc qocVar = new qoc();
        int i3 = 0;
        qocVar.rtl = false;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                qocVar.blocks.add(pageBlock);
            }
        }
        if (qocVar.blocks.isEmpty()) {
            return;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            qocVar.photos.addAll(arrayList2);
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            qocVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = qocVar.blocks;
        int size2 = arrayList5.size();
        while (i3 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i3);
            i3++;
            j(pageBlock2, identityHashMap);
        }
        mha d = mha.d(null, null, null, null, null, null, null, null, null, null, j, null, dc7Var, dc7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
        d.a0 = qocVar;
        d.b0 = arrayList4;
        d.J = pv1Var;
        d.K = zeaVar;
        d.Q = j2;
        d.T = j3;
        d.S = j4;
        B(j5Var.a).q0(d);
    }

    public static void R(final int i, final long j, final long j2, final long j3, final j5 j5Var, final pv1 pv1Var, final dc7 dc7Var, final dc7 dc7Var2, final zea zeaVar, final ntb ntbVar, final HashMap hashMap, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        mha e;
        j5d j5dVar;
        if (ntbVar != null) {
            btb btbVar = ntbVar.send_message;
            if (btbVar instanceof ctb) {
                new Thread(new Runnable() { // from class: sga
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
                        j3c j3cVar;
                        sga sgaVar;
                        ?? r1;
                        Bitmap H;
                        int i2;
                        final HashMap hashMap2;
                        Bitmap[] bitmapArr;
                        TLRPC.TL_document tL_document;
                        String[] strArr;
                        long j5;
                        g8c g8cVar;
                        long j6;
                        g8c g8cVar2;
                        Bitmap[] bitmapArr2;
                        boolean z3;
                        int i3;
                        z4d z4dVar;
                        long j7 = j;
                        boolean B = gj3.B(j7);
                        final ntb ntbVar2 = ntbVar;
                        boolean equals = "game".equals(ntbVar2.type);
                        final j5 j5Var2 = j5Var;
                        if (!equals) {
                            if (ntbVar2 instanceof otb) {
                                TLRPC.Document document = ntbVar2.document;
                                if (document == null) {
                                    TLRPC.Photo photo = ntbVar2.photo;
                                    if (photo != null && (photo instanceof TLRPC.TL_photo)) {
                                        tL_photo = (TLRPC.TL_photo) photo;
                                        j4 = j7;
                                        z2 = B;
                                        j3cVar = null;
                                        absolutePath = null;
                                    }
                                } else if (document instanceof TLRPC.TL_document) {
                                    j4 = j7;
                                    z2 = B;
                                    j3cVar = null;
                                    absolutePath = null;
                                    sgaVar = this;
                                    r1 = (TLRPC.TL_document) document;
                                    tL_photo = null;
                                }
                                j4 = j7;
                                z2 = B;
                                tL_photo = null;
                                r1 = 0;
                                j3cVar = null;
                                absolutePath = null;
                                sgaVar = this;
                            } else {
                                z4d z4dVar2 = ntbVar2.content;
                                if (z4dVar2 != null) {
                                    String str = z4dVar2.url;
                                    ThreadLocal threadLocal = zt5.I;
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    try {
                                        URL url = new URL(str);
                                        String protocol = url.getProtocol();
                                        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
                                            if (!TextUtils.isEmpty(url.getHost())) {
                                                String x = zt5.x(ntbVar2.content.url, null);
                                                File file = new File(pg4.B(4), Utilities.a(ntbVar2.content.url) + (TextUtils.isEmpty(x) ? pg4.E(ntbVar2.content.mime_type) : h50.i(".", x)));
                                                absolutePath = file.exists() ? file.getAbsolutePath() : ntbVar2.content.url;
                                                String str2 = ntbVar2.type;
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
                                                        tL_document2.mime_type = ntbVar2.content.mime_type;
                                                        tL_document2.file_reference = new byte[0];
                                                        tL_document2.date = ConnectionsManager.getInstance(j5Var2.a).getCurrentTime();
                                                        x0c x0cVar = new x0c();
                                                        tL_document2.attributes.add(x0cVar);
                                                        String str3 = ntbVar2.type;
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
                                                                a1c a1cVar = new a1c();
                                                                a1cVar.alt = "";
                                                                a1cVar.stickerset = new vac();
                                                                tL_document2.attributes.add(a1cVar);
                                                                z0c z0cVar = new z0c();
                                                                int[] l1 = dc7.l1(ntbVar2);
                                                                z0cVar.w = l1[0];
                                                                z0cVar.h = l1[1];
                                                                tL_document2.attributes.add(z0cVar);
                                                                x0cVar.file_name = "sticker.webp";
                                                                try {
                                                                    if (ntbVar2.thumb != null) {
                                                                        Bitmap H2 = zt5.H(new File(pg4.B(4), Utilities.a(ntbVar2.thumb.url) + "." + zt5.x(ntbVar2.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H2 != null) {
                                                                            TLRPC.PhotoSize V = zt5.V(H2, 90.0f, 90.0f, 55, false);
                                                                            if (V != null) {
                                                                                tL_document2.thumbs.add(V);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H2.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th) {
                                                                    ug4.g(th, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                x0cVar.file_name = "animation.gif";
                                                                if (absolutePath.endsWith("mp4")) {
                                                                    tL_document2.mime_type = "video/mp4";
                                                                    tL_document2.attributes.add(new v0c());
                                                                } else {
                                                                    tL_document2.mime_type = "image/gif";
                                                                }
                                                                int i4 = z2 ? 90 : ex7.q5;
                                                                try {
                                                                    if (absolutePath.endsWith("mp4")) {
                                                                        H = oha.q(1, absolutePath);
                                                                        if (H == null) {
                                                                            z4d z4dVar3 = ntbVar2.thumb;
                                                                            if ((z4dVar3 instanceof a5d) && "video/mp4".equals(z4dVar3.mime_type)) {
                                                                                String x2 = zt5.x(ntbVar2.thumb.url, null);
                                                                                H = oha.q(1, new File(pg4.B(4), Utilities.a(ntbVar2.thumb.url) + (TextUtils.isEmpty(x2) ? pg4.E(ntbVar2.thumb.mime_type) : "." + x2)).getAbsolutePath());
                                                                            }
                                                                        }
                                                                    } else {
                                                                        float f = i4;
                                                                        H = zt5.H(absolutePath, null, f, f, true);
                                                                    }
                                                                    if (H != null) {
                                                                        float f2 = i4;
                                                                        TLRPC.PhotoSize V2 = zt5.V(H, f2, f2, i4 > 90 ? 80 : 55, false);
                                                                        if (V2 != null) {
                                                                            tL_document2.thumbs.add(V2);
                                                                            tL_document2.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        break;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    ug4.g(th2, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 2:
                                                                int lastIndexOf = ntbVar2.content.mime_type.lastIndexOf(47);
                                                                if (lastIndexOf != -1) {
                                                                    x0cVar.file_name = "file.".concat(ntbVar2.content.mime_type.substring(lastIndexOf + 1));
                                                                    break;
                                                                } else {
                                                                    x0cVar.file_name = "file";
                                                                    break;
                                                                }
                                                            case 3:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio.duration = dc7.k1(ntbVar2);
                                                                tL_documentAttributeAudio.title = ntbVar2.title;
                                                                int i5 = tL_documentAttributeAudio.flags;
                                                                tL_documentAttributeAudio.flags = i5 | 1;
                                                                String str4 = ntbVar2.description;
                                                                if (str4 != null) {
                                                                    tL_documentAttributeAudio.performer = str4;
                                                                    tL_documentAttributeAudio.flags = i5 | 3;
                                                                }
                                                                x0cVar.file_name = "audio.mp3";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio);
                                                                break;
                                                            case 4:
                                                                x0cVar.file_name = "video.mp4";
                                                                b1c b1cVar = new b1c();
                                                                int[] l12 = dc7.l1(ntbVar2);
                                                                b1cVar.w = l12[0];
                                                                b1cVar.h = l12[1];
                                                                b1cVar.duration = dc7.k1(ntbVar2);
                                                                b1cVar.supports_streaming = true;
                                                                tL_document2.attributes.add(b1cVar);
                                                                try {
                                                                    if (ntbVar2.thumb != null) {
                                                                        Bitmap H3 = zt5.H(new File(pg4.B(4), Utilities.a(ntbVar2.thumb.url) + "." + zt5.x(ntbVar2.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H3 != null) {
                                                                            TLRPC.PhotoSize V3 = zt5.V(H3, 90.0f, 90.0f, 55, false);
                                                                            if (V3 != null) {
                                                                                tL_document2.thumbs.add(V3);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H3.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    ug4.g(th3, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 5:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio2.duration = dc7.k1(ntbVar2);
                                                                tL_documentAttributeAudio2.voice = true;
                                                                x0cVar.file_name = "audio.ogg";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio2);
                                                                break;
                                                        }
                                                        if (x0cVar.file_name == null) {
                                                            x0cVar.file_name = "file";
                                                        }
                                                        if (tL_document2.mime_type == null) {
                                                            tL_document2.mime_type = "application/octet-stream";
                                                        }
                                                        if (tL_document2.thumbs.isEmpty()) {
                                                            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                                            int[] l13 = dc7.l1(ntbVar2);
                                                            tL_photoSize.w = l13[0];
                                                            tL_photoSize.h = l13[1];
                                                            tL_photoSize.size = 0;
                                                            tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize.type = "x";
                                                            tL_document2.thumbs.add(tL_photoSize);
                                                            tL_document2.flags |= 1;
                                                        }
                                                        tL_photo = null;
                                                        j3cVar = null;
                                                        sgaVar = this;
                                                        r1 = tL_document2;
                                                        break;
                                                    case 4:
                                                        if (file.exists()) {
                                                            i2 = 0;
                                                            tL_photo = oha.B(j5Var2.a).z(absolutePath, null, false);
                                                        } else {
                                                            i2 = 0;
                                                            tL_photo = null;
                                                        }
                                                        if (tL_photo == null) {
                                                            tL_photo = new TLRPC.TL_photo();
                                                            tL_photo.date = ConnectionsManager.getInstance(j5Var2.a).getCurrentTime();
                                                            tL_photo.file_reference = new byte[i2];
                                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                                            int[] l14 = dc7.l1(ntbVar2);
                                                            tL_photoSize2.w = l14[i2];
                                                            tL_photoSize2.h = l14[1];
                                                            tL_photoSize2.size = 1;
                                                            tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize2.type = "x";
                                                            tL_photo.sizes.add(tL_photoSize2);
                                                        }
                                                        j4 = j7;
                                                        z2 = B;
                                                        j3cVar = null;
                                                        sgaVar = this;
                                                        r1 = 0;
                                                        break;
                                                    default:
                                                        j4 = j7;
                                                        z2 = B;
                                                        tL_photo = null;
                                                        j3cVar = null;
                                                        sgaVar = this;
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
                                j3cVar = null;
                                absolutePath = null;
                                sgaVar = this;
                            }
                            hashMap2 = hashMap;
                            if (hashMap2 != null && (z4dVar = ntbVar2.content) != null) {
                                hashMap2.put("originalPath", z4dVar.url);
                            }
                            bitmapArr = new Bitmap[1];
                            final j3c j3cVar2 = j3cVar;
                            String[] strArr2 = new String[1];
                            if (z2 && r1 != 0) {
                                for (i3 = 0; i3 < r1.attributes.size(); i3++) {
                                    if (r1.attributes.get(i3) instanceof b1c) {
                                        b1c b1cVar2 = (b1c) r1.attributes.get(i3);
                                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                                        tL_documentAttributeVideo_layer159.flags = b1cVar2.flags;
                                        tL_documentAttributeVideo_layer159.round_message = b1cVar2.round_message;
                                        tL_documentAttributeVideo_layer159.supports_streaming = b1cVar2.supports_streaming;
                                        tL_documentAttributeVideo_layer159.duration = b1cVar2.duration;
                                        tL_documentAttributeVideo_layer159.w = b1cVar2.w;
                                        tL_documentAttributeVideo_layer159.h = b1cVar2.h;
                                        r1.attributes.set(i3, tL_documentAttributeVideo_layer159);
                                    }
                                }
                            }
                            if (dc7.G3(r1, false)) {
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                g8cVar = null;
                            } else {
                                TLRPC.PhotoSize y = pg4.y(r1.thumbs, ex7.q5, false, null, false);
                                pg4.I(j5Var2.a);
                                File L = pg4.L(r1);
                                if (L.exists()) {
                                    z3 = true;
                                } else {
                                    pg4.I(j5Var2.a);
                                    z3 = true;
                                    L = pg4.M(r1, null, true, true);
                                }
                                String absolutePath2 = L.getAbsolutePath();
                                boolean z4 = z3;
                                g8cVar = null;
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                oha.v(j5Var2, z2, tL_document, absolutePath2, null, 0L, false);
                                strArr[0] = oha.C(j5Var2, y, bitmapArr, z4, z4);
                            }
                            if (gj3.B(j4)) {
                                j6 = j4;
                                g8cVar2 = mk7.w1(j5Var2.a).n1(j6);
                            } else {
                                j6 = j4;
                                g8cVar2 = g8cVar;
                            }
                            final TLRPC.TL_photo tL_photo2 = tL_photo;
                            if (g8cVar2 != null || g8cVar2.user_id == j5) {
                                bitmapArr2 = bitmapArr;
                            } else {
                                bitmapArr2 = bitmapArr;
                                if (mk7.w1(j5Var2.a).c2(g8cVar2.user_id) != null && mk7.w1(j5Var2.a).c2(g8cVar2.user_id).voice_messages_forbidden && tL_document != null) {
                                    boolean e5 = dc7.e5(tL_document);
                                    e eVar2 = eVar;
                                    if (e5) {
                                        nm.h3(new h29(eVar2, (byte) 5));
                                        return;
                                    } else if (dc7.v4(tL_document)) {
                                        nm.h3(new h29(eVar2, (byte) 6));
                                        return;
                                    }
                                }
                            }
                            final dc7 dc7Var3 = dc7Var;
                            final Bitmap[] bitmapArr3 = bitmapArr2;
                            final dc7 dc7Var4 = dc7Var2;
                            final long j8 = j6;
                            final boolean z5 = z;
                            final int i6 = i;
                            final TLRPC.TL_document tL_document3 = tL_document;
                            final zea zeaVar2 = zeaVar;
                            final TL_stories.StoryItem storyItem2 = storyItem;
                            final pv1 pv1Var2 = pv1Var;
                            final long j9 = j2;
                            final long j10 = j3;
                            final String[] strArr3 = strArr;
                            nm.h3(new Runnable() { // from class: vga
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mha mhaVar;
                                    TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                    long j11 = j8;
                                    dc7 dc7Var5 = dc7Var3;
                                    dc7 dc7Var6 = dc7Var4;
                                    ntb ntbVar3 = ntbVar2;
                                    HashMap hashMap3 = hashMap2;
                                    boolean z6 = z5;
                                    int i7 = i6;
                                    if (tL_document4 != null) {
                                        Bitmap[] bitmapArr4 = bitmapArr3;
                                        if (bitmapArr4[0] != null) {
                                            String[] strArr4 = strArr3;
                                            if (strArr4[0] != null) {
                                                zt5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                            }
                                        }
                                        btb btbVar2 = ntbVar3.send_message;
                                        mhaVar = mha.g(tL_document4, null, absolutePath, j11, dc7Var5, dc7Var6, btbVar2.message, btbVar2.entities, btbVar2.reply_markup, hashMap3, z6, i7, 0, 0, ntbVar3, null, false);
                                        if (ntbVar3.transcribed && (dc7.e5(tL_document4) || dc7.v4(tL_document4))) {
                                            mhaVar.M = true;
                                            mhaVar.N = ntbVar3.transcription_timestamps;
                                        }
                                    } else {
                                        TLRPC.TL_photo tL_photo3 = tL_photo2;
                                        mhaVar = null;
                                        if (tL_photo3 != null) {
                                            z4d z4dVar4 = ntbVar3.content;
                                            String str5 = z4dVar4 != null ? z4dVar4.url : null;
                                            btb btbVar3 = ntbVar3.send_message;
                                            mhaVar = mha.d(null, btbVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, dc7Var5, dc7Var6, null, true, null, btbVar3.entities, btbVar3.reply_markup, hashMap3, z6, i7, 0, 0, ntbVar3, null, false, false);
                                        } else {
                                            j3c j3cVar3 = j3cVar2;
                                            if (j3cVar3 != null) {
                                                mhaVar = mha.d(null, null, null, null, null, null, null, j3cVar3, null, null, j11, null, dc7Var5, dc7Var6, null, true, null, null, ntbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                            }
                                        }
                                    }
                                    if (mhaVar != null) {
                                        mhaVar.K = zeaVar2;
                                        mhaVar.H = storyItem2;
                                        mhaVar.J = pv1Var2;
                                        mhaVar.S = j9;
                                        mhaVar.T = j10;
                                        oha.B(j5Var2.a).q0(mhaVar);
                                    }
                                }
                            });
                        }
                        if (B) {
                            return;
                        }
                        j3c j3cVar3 = new j3c();
                        j3cVar3.title = ntbVar2.title;
                        j3cVar3.description = ntbVar2.description;
                        j3cVar3.short_name = ntbVar2.id;
                        TLRPC.Photo photo2 = ntbVar2.photo;
                        j3cVar3.photo = photo2;
                        if (photo2 == null) {
                            j3cVar3.photo = new TLRPC.TL_photoEmpty();
                        }
                        TLRPC.Document document2 = ntbVar2.document;
                        if (document2 instanceof TLRPC.TL_document) {
                            j3cVar3.document = document2;
                            j3cVar3.flags |= 1;
                        }
                        j3cVar = j3cVar3;
                        j4 = j7;
                        z2 = B;
                        tL_photo = null;
                        absolutePath = null;
                        sgaVar = this;
                        r1 = absolutePath;
                        hashMap2 = hashMap;
                        if (hashMap2 != null) {
                            hashMap2.put("originalPath", z4dVar.url);
                        }
                        bitmapArr = new Bitmap[1];
                        final j3c j3cVar22 = j3cVar;
                        String[] strArr22 = new String[1];
                        if (z2) {
                            while (i3 < r1.attributes.size()) {
                            }
                        }
                        if (dc7.G3(r1, false)) {
                        }
                        if (gj3.B(j4)) {
                        }
                        final TLRPC.TL_photo tL_photo22 = tL_photo;
                        if (g8cVar2 != null) {
                        }
                        bitmapArr2 = bitmapArr;
                        final dc7 dc7Var32 = dc7Var;
                        final Bitmap[] bitmapArr32 = bitmapArr2;
                        final dc7 dc7Var42 = dc7Var2;
                        final long j82 = j6;
                        final boolean z52 = z;
                        final int i62 = i;
                        final TLRPC.TL_document tL_document32 = tL_document;
                        final zea zeaVar22 = zeaVar;
                        final TL_stories.StoryItem storyItem22 = storyItem;
                        final pv1 pv1Var22 = pv1Var;
                        final long j92 = j2;
                        final long j102 = j3;
                        final String[] strArr32 = strArr;
                        nm.h3(new Runnable() { // from class: vga
                            @Override // java.lang.Runnable
                            public final void run() {
                                mha mhaVar;
                                TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                long j11 = j82;
                                dc7 dc7Var5 = dc7Var32;
                                dc7 dc7Var6 = dc7Var42;
                                ntb ntbVar3 = ntbVar2;
                                HashMap hashMap3 = hashMap2;
                                boolean z6 = z52;
                                int i7 = i62;
                                if (tL_document4 != null) {
                                    Bitmap[] bitmapArr4 = bitmapArr32;
                                    if (bitmapArr4[0] != null) {
                                        String[] strArr4 = strArr32;
                                        if (strArr4[0] != null) {
                                            zt5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                        }
                                    }
                                    btb btbVar2 = ntbVar3.send_message;
                                    mhaVar = mha.g(tL_document4, null, absolutePath, j11, dc7Var5, dc7Var6, btbVar2.message, btbVar2.entities, btbVar2.reply_markup, hashMap3, z6, i7, 0, 0, ntbVar3, null, false);
                                    if (ntbVar3.transcribed && (dc7.e5(tL_document4) || dc7.v4(tL_document4))) {
                                        mhaVar.M = true;
                                        mhaVar.N = ntbVar3.transcription_timestamps;
                                    }
                                } else {
                                    TLRPC.TL_photo tL_photo3 = tL_photo22;
                                    mhaVar = null;
                                    if (tL_photo3 != null) {
                                        z4d z4dVar4 = ntbVar3.content;
                                        String str5 = z4dVar4 != null ? z4dVar4.url : null;
                                        btb btbVar3 = ntbVar3.send_message;
                                        mhaVar = mha.d(null, btbVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, dc7Var5, dc7Var6, null, true, null, btbVar3.entities, btbVar3.reply_markup, hashMap3, z6, i7, 0, 0, ntbVar3, null, false, false);
                                    } else {
                                        j3c j3cVar32 = j3cVar22;
                                        if (j3cVar32 != null) {
                                            mhaVar = mha.d(null, null, null, null, null, null, null, j3cVar32, null, null, j11, null, dc7Var5, dc7Var6, null, true, null, null, ntbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                        }
                                    }
                                }
                                if (mhaVar != null) {
                                    mhaVar.K = zeaVar22;
                                    mhaVar.H = storyItem22;
                                    mhaVar.J = pv1Var22;
                                    mhaVar.S = j92;
                                    mhaVar.T = j102;
                                    oha.B(j5Var2.a).q0(mhaVar);
                                }
                            }
                        });
                    }
                }).run();
                return;
            }
            if (btbVar instanceof ltb) {
                if (gj3.B(j)) {
                    for (int i2 = 0; i2 < ntbVar.send_message.entities.size(); i2++) {
                        TLRPC.MessageEntity messageEntity = ntbVar.send_message.entities.get(i2);
                        if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                            j5dVar = new j5d();
                            String str = ntbVar.send_message.message;
                            int i3 = messageEntity.offset;
                            j5dVar.url = str.substring(i3, messageEntity.length + i3);
                            break;
                        }
                    }
                }
                j5dVar = null;
                j5d j5dVar2 = j5dVar;
                btb btbVar2 = ntbVar.send_message;
                mha c = mha.c(btbVar2.message, j, dc7Var, dc7Var2, j5dVar2, !btbVar2.no_webpage, btbVar2.entities, btbVar2.reply_markup, hashMap, z, i, 0, null, false);
                c.K = zeaVar;
                c.J = pv1Var;
                c.S = j2;
                c.T = j3;
                B(j5Var.a).q0(c);
                return;
            }
            if (btbVar instanceof ktb) {
                qoc qocVar = btbVar.rich_message;
                mha d = mha.d(null, null, null, null, null, null, null, null, null, null, j, null, dc7Var, dc7Var2, null, true, null, null, btbVar.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                d.a0 = qocVar;
                d.K = zeaVar;
                d.J = pv1Var;
                d.S = j2;
                d.T = j3;
                B(j5Var.a).q0(d);
                return;
            }
            if (btbVar instanceof mtb) {
                mtb mtbVar = (mtb) btbVar;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = mtbVar.width;
                tL_messageMediaWidget.height = mtbVar.height;
                tL_messageMediaWidget.payload = mtbVar.payload;
                tL_messageMediaWidget.public_data = mtbVar.public_data;
                tL_messageMediaWidget.public_data_hash = mtbVar.public_data_hash;
                tL_messageMediaWidget.chat_data = mtbVar.chat_data;
                tL_messageMediaWidget.widget_id = mtbVar.widget_id;
                mha e2 = mha.e(tL_messageMediaWidget, j, dc7Var, dc7Var2, ntbVar.send_message.reply_markup, hashMap, z, i);
                e2.b = mtbVar.message;
                e2.w = mtbVar.entities;
                e2.L = mtbVar.invert_media;
                e2.K = zeaVar;
                e2.J = pv1Var;
                e2.S = j2;
                e2.T = j3;
                B(j5Var.a).q0(e2);
                return;
            }
            if (btbVar instanceof itb) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                btb btbVar3 = ntbVar.send_message;
                tL_messageMediaVenue.geo = btbVar3.geo;
                tL_messageMediaVenue.address = btbVar3.address;
                tL_messageMediaVenue.title = btbVar3.title;
                tL_messageMediaVenue.provider = btbVar3.provider;
                String str2 = btbVar3.venue_type;
                tL_messageMediaVenue.venue_id = str2;
                tL_messageMediaVenue.venue_type = str2;
                if (str2 == null) {
                    tL_messageMediaVenue.venue_type = "";
                }
                mha e3 = mha.e(tL_messageMediaVenue, j, dc7Var, dc7Var2, btbVar3.reply_markup, hashMap, z, i);
                e3.K = zeaVar;
                e3.J = pv1Var;
                e3.S = j2;
                e3.T = j3;
                B(j5Var.a).q0(e3);
                return;
            }
            if (btbVar instanceof etb) {
                if (btbVar.period == 0 && btbVar.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    btb btbVar4 = ntbVar.send_message;
                    tL_messageMediaGeo.geo = btbVar4.geo;
                    tL_messageMediaGeo.heading = btbVar4.heading;
                    e = mha.e(tL_messageMediaGeo, j, dc7Var, dc7Var2, btbVar4.reply_markup, hashMap, z, i);
                } else {
                    TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                    btb btbVar5 = ntbVar.send_message;
                    int i4 = btbVar5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    tL_messageMediaGeoLive.period = i4;
                    tL_messageMediaGeoLive.geo = btbVar5.geo;
                    tL_messageMediaGeoLive.heading = btbVar5.heading;
                    tL_messageMediaGeoLive.proximity_notification_radius = btbVar5.proximity_notification_radius;
                    e = mha.e(tL_messageMediaGeoLive, j, dc7Var, dc7Var2, btbVar5.reply_markup, hashMap, z, i);
                }
                e.K = zeaVar;
                e.J = pv1Var;
                e.S = j2;
                e.T = j3;
                B(j5Var.a).q0(e);
                return;
            }
            if (btbVar instanceof dtb) {
                s3d s3dVar = new s3d();
                btb btbVar6 = ntbVar.send_message;
                s3dVar.phone = btbVar6.phone_number;
                s3dVar.first_name = btbVar6.first_name;
                s3dVar.last_name = btbVar6.last_name;
                ooc oocVar = new ooc();
                oocVar.text = ntbVar.send_message.vcard;
                oocVar.platform = "";
                oocVar.reason = "";
                s3dVar.restriction_reason.add(oocVar);
                mha b = mha.b(s3dVar, j, dc7Var, dc7Var2, ntbVar.send_message.reply_markup, hashMap, z, i, 0);
                b.K = zeaVar;
                b.J = pv1Var;
                b.S = j2;
                b.T = j3;
                B(j5Var.a).q0(b);
                return;
            }
            if (!(btbVar instanceof htb)) {
                if (btbVar instanceof jtb) {
                    j5d j5dVar3 = new j5d();
                    j5dVar3.url = ((jtb) btbVar).url;
                    btb btbVar7 = ntbVar.send_message;
                    mha c2 = mha.c(btbVar7.message, j, dc7Var, dc7Var2, j5dVar3, !btbVar7.no_webpage, btbVar7.entities, btbVar7.reply_markup, hashMap, z, i, 0, null, false);
                    c2.K = zeaVar;
                    c2.J = pv1Var;
                    c2.S = j2;
                    c2.T = j3;
                    c2.L = ntbVar.send_message.invert_media;
                    B(j5Var.a).q0(c2);
                    return;
                }
                return;
            }
            if (gj3.B(j)) {
                return;
            }
            htb htbVar = (htb) ntbVar.send_message;
            TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
            tL_messageMediaInvoice.shipping_address_requested = htbVar.shipping_address_requested;
            tL_messageMediaInvoice.test = htbVar.test;
            tL_messageMediaInvoice.title = htbVar.title;
            tL_messageMediaInvoice.description = htbVar.description;
            z4d z4dVar = htbVar.photo;
            if (z4dVar != null) {
                tL_messageMediaInvoice.webPhoto = z4dVar;
                tL_messageMediaInvoice.flags |= 1;
            }
            tL_messageMediaInvoice.currency = htbVar.currency;
            tL_messageMediaInvoice.total_amount = htbVar.total_amount;
            tL_messageMediaInvoice.start_param = "";
            mha d2 = mha.d(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, dc7Var, dc7Var2, null, true, null, null, ntbVar.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
            d2.K = zeaVar;
            d2.J = pv1Var;
            d2.S = j2;
            d2.T = j3;
            B(j5Var.a).q0(d2);
        }
    }

    public static void S(j5 j5Var, String str, String str2, Uri uri, String str3, String str4, long j, dc7 dc7Var, dc7 dc7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, boolean z, nk4 nk4Var, zea zeaVar) {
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
        U(0, j, 0L, 0L, 0L, j5Var, pv1Var, nk4Var, dc7Var, dc7Var2, null, null, null, zeaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:284|285|(7:287|288|289|290|291|292|293)(1:340)|(3:303|304|(3:306|307|(5:309|296|297|298|299)))|295|296|297|298|299) */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x01f5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x01f6, code lost:
    
        r29 = r3;
        ug4.g(r0, true);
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
    public static int T(j5 j5Var, String str, String str2, Uri uri, String str3, final long j, final dc7 dc7Var, final dc7 dc7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final ArrayList arrayList, final dc7 dc7Var3, long[] jArr, boolean z, CharSequence charSequence, final boolean z2, int i, Integer[] numArr, boolean z3, final zea zeaVar, final long j2, final boolean z4, final long j3, final long j4, final ne7 ne7Var, final os8 os8Var, final int i2) {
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
        h20 a;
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
        final j5 j5Var2;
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
        j5 j5Var3 = j5Var;
        String str26 = str;
        String str27 = str2;
        long j8 = os8Var != null ? os8Var.c : 0L;
        if (((str26 == null || str26.length() == 0) && uri == null) || ((uri != null && nm.K1(uri, 0)) || (str26 != null && nm.K1(Uri.fromFile(new File(str26)), 0)))) {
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
                        ug4.g(e, z11);
                        i16 = z11;
                        if (pg4.o(j5Var3.a, j7)) {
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
                        ug4.g(e, z11);
                        i16 = z11;
                        if (pg4.o(j5Var3.a, j7)) {
                        }
                        return i3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i3 = 2;
                    mimeTypeMap = singleton;
                    z11 = 1;
                    j5 = 0;
                    ug4.g(e, z11);
                    i16 = z11;
                    if (pg4.o(j5Var3.a, j7)) {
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
            if (pg4.o(j5Var3.a, j7)) {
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
                                if (pg4.o(j5Var3.a, file.length())) {
                                    boolean B = gj3.B(j);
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
                                                                                    ug4.g(e, z10);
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
                                                                                    if (os8Var == null) {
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
                                                                                    j5Var2 = j5Var;
                                                                                    i11 = i;
                                                                                    if (j6 != 0) {
                                                                                    }
                                                                                    final TLRPC.TL_document tL_document3 = tL_document;
                                                                                    int i18 = i17;
                                                                                    nm.h3(new Runnable() { // from class: cga
                                                                                        @Override // java.lang.Runnable
                                                                                        public final void run() {
                                                                                            dc7 dc7Var4 = dc7.this;
                                                                                            j5 j5Var4 = j5Var2;
                                                                                            TLRPC.TL_document tL_document4 = tL_document3;
                                                                                            String str28 = str4;
                                                                                            HashMap hashMap2 = hashMap;
                                                                                            String str29 = str19;
                                                                                            if (dc7Var4 != null) {
                                                                                                oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                                return;
                                                                                            }
                                                                                            mha g = mha.g(tL_document4, null, str28, j, dc7Var, dc7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                            g.H = storyItem;
                                                                                            g.J = pv1Var;
                                                                                            g.K = zeaVar;
                                                                                            g.Q = j2;
                                                                                            g.L = z4;
                                                                                            g.S = j3;
                                                                                            g.T = j4;
                                                                                            g.V = ne7Var;
                                                                                            g.k = i2;
                                                                                            g.j = os8Var;
                                                                                            oha.B(j5Var4.a).q0(g);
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
                                                                                ug4.g(e, z10);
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
                                                                                if (os8Var == null) {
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
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32 = tL_document;
                                                                                int i182 = i172;
                                                                                nm.h3(new Runnable() { // from class: cga
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        dc7 dc7Var4 = dc7.this;
                                                                                        j5 j5Var4 = j5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (dc7Var4 != null) {
                                                                                            oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        mha g = mha.g(tL_document4, null, str28, j, dc7Var, dc7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = storyItem;
                                                                                        g.J = pv1Var;
                                                                                        g.K = zeaVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = ne7Var;
                                                                                        g.k = i2;
                                                                                        g.j = os8Var;
                                                                                        oha.B(j5Var4.a).q0(g);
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
                                                                                ug4.g(e8, true);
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
                                                                        ug4.g(e, z10);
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
                                                                        if (os8Var == null) {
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
                                                                        j5Var2 = j5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document322 = tL_document;
                                                                        int i1822 = i1722;
                                                                        nm.h3(new Runnable() { // from class: cga
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                dc7 dc7Var4 = dc7.this;
                                                                                j5 j5Var4 = j5Var2;
                                                                                TLRPC.TL_document tL_document4 = tL_document322;
                                                                                String str28 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (dc7Var4 != null) {
                                                                                    oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                mha g = mha.g(tL_document4, null, str28, j, dc7Var, dc7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                g.H = storyItem;
                                                                                g.J = pv1Var;
                                                                                g.K = zeaVar;
                                                                                g.Q = j2;
                                                                                g.L = z4;
                                                                                g.S = j3;
                                                                                g.T = j4;
                                                                                g.V = ne7Var;
                                                                                g.k = i2;
                                                                                g.j = os8Var;
                                                                                oha.B(j5Var4.a).q0(g);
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
                                                                                ug4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                    try {
                                                                                        mediaMetadataRetriever2.release();
                                                                                    } catch (Exception e11) {
                                                                                        ug4.g(e11, z10);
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
                                                                                if (os8Var == null) {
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
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document3222 = tL_document;
                                                                                int i18222 = i17222;
                                                                                nm.h3(new Runnable() { // from class: cga
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        dc7 dc7Var4 = dc7.this;
                                                                                        j5 j5Var4 = j5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document3222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (dc7Var4 != null) {
                                                                                            oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        mha g = mha.g(tL_document4, null, str28, j, dc7Var, dc7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = storyItem;
                                                                                        g.J = pv1Var;
                                                                                        g.K = zeaVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = ne7Var;
                                                                                        g.k = i2;
                                                                                        g.j = os8Var;
                                                                                        oha.B(j5Var4.a).q0(g);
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
                                                                                ug4.g(e, z10);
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
                                                                                if (os8Var == null) {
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
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32222 = tL_document;
                                                                                int i182222 = i172222;
                                                                                nm.h3(new Runnable() { // from class: cga
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        dc7 dc7Var4 = dc7.this;
                                                                                        j5 j5Var4 = j5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (dc7Var4 != null) {
                                                                                            oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        mha g = mha.g(tL_document4, null, str28, j, dc7Var, dc7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = storyItem;
                                                                                        g.J = pv1Var;
                                                                                        g.K = zeaVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = ne7Var;
                                                                                        g.k = i2;
                                                                                        g.j = os8Var;
                                                                                        oha.B(j5Var4.a).q0(g);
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
                                                                    if (dc7Var3 == null) {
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
                                                                            ug4.g(e, z10);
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
                                                                            if (os8Var == null) {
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
                                                                            j5Var2 = j5Var;
                                                                            i11 = i;
                                                                            if (j6 != 0) {
                                                                            }
                                                                            final TLRPC.TL_document tL_document322222 = tL_document;
                                                                            int i1822222 = i1722222;
                                                                            nm.h3(new Runnable() { // from class: cga
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    dc7 dc7Var4 = dc7.this;
                                                                                    j5 j5Var4 = j5Var2;
                                                                                    TLRPC.TL_document tL_document4 = tL_document322222;
                                                                                    String str28 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str29 = str19;
                                                                                    if (dc7Var4 != null) {
                                                                                        oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                        return;
                                                                                    }
                                                                                    mha g = mha.g(tL_document4, null, str28, j, dc7Var, dc7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                    g.H = storyItem;
                                                                                    g.J = pv1Var;
                                                                                    g.K = zeaVar;
                                                                                    g.Q = j2;
                                                                                    g.L = z4;
                                                                                    g.S = j3;
                                                                                    g.T = j4;
                                                                                    g.V = ne7Var;
                                                                                    g.k = i2;
                                                                                    g.j = os8Var;
                                                                                    oha.B(j5Var4.a).q0(g);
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
                                                        boolean z13 = os8Var == null;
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
                                                            Object[] i0 = cn7.c0(j5Var3.a).i0(!B ? 1 : 4, str27);
                                                            if (i0 != null) {
                                                                Object obj6 = i0[0];
                                                                if (obj6 instanceof TLRPC.TL_document) {
                                                                    tL_document2 = (TLRPC.TL_document) obj6;
                                                                    str21 = (String) i0[1];
                                                                    if (tL_document2 == null || str4.equals(str27) || B) {
                                                                        str22 = str21;
                                                                    } else {
                                                                        cn7 c0 = cn7.c0(j5Var3.a);
                                                                        StringBuilder sb2 = new StringBuilder(str4);
                                                                        str22 = str21;
                                                                        sb2.append(file2.length());
                                                                        Object[] i02 = c0.i0(!B ? 1 : 4, sb2.toString());
                                                                        if (i02 != null) {
                                                                            Object obj7 = i02[0];
                                                                            if (obj7 instanceof TLRPC.TL_document) {
                                                                                tL_document2 = (TLRPC.TL_document) obj7;
                                                                                str23 = (String) i02[1];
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
                                                                                j5Var3 = j5Var;
                                                                                obj5 = "mp3";
                                                                                v(j5Var3, z7, tL_document4, str4, null, 0L, false);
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
                                                                    j5Var3 = j5Var;
                                                                    obj5 = "mp3";
                                                                    v(j5Var3, z7, tL_document42, str4, null, 0L, false);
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
                                                            j5Var3 = j5Var;
                                                            obj5 = "mp3";
                                                            v(j5Var3, z7, tL_document422, str4, null, 0L, false);
                                                            str15 = str23;
                                                            tL_document = tL_document422;
                                                        }
                                                        if (tL_document != null) {
                                                            tL_document = new TLRPC.TL_document();
                                                            str16 = str15;
                                                            tL_document.id = j5;
                                                            tL_document.date = ConnectionsManager.getInstance(j5Var3.a).getCurrentTime();
                                                            x0c x0cVar = new x0c();
                                                            x0cVar.file_name = str13;
                                                            tL_document.file_reference = new byte[0];
                                                            tL_document.attributes.add(x0cVar);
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
                                                            if (!z3 && str28.equals("image/gif") && (dc7Var3 == null || dc7Var3.i1() == 0)) {
                                                                try {
                                                                    H = zt5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                } catch (Exception e17) {
                                                                    e = e17;
                                                                    z9 = z14;
                                                                }
                                                                if (H != null) {
                                                                    x0cVar.file_name = "animation.gif";
                                                                    tL_document.attributes.add(new v0c());
                                                                    z9 = z14;
                                                                    try {
                                                                        TLRPC.PhotoSize V = zt5.V(H, 90.0f, 90.0f, 55, z9);
                                                                        if (V != null) {
                                                                            tL_document.thumbs.add(V);
                                                                            tL_document.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        i12 = 1;
                                                                    } catch (Exception e18) {
                                                                        e = e18;
                                                                        i12 = 1;
                                                                        ug4.g(e, true);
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
                                                                        j5Var2 = j5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document3222222 = tL_document;
                                                                        int i18222222 = i17222222;
                                                                        nm.h3(new Runnable() { // from class: cga
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                dc7 dc7Var4 = dc7.this;
                                                                                j5 j5Var4 = j5Var2;
                                                                                TLRPC.TL_document tL_document43 = tL_document3222222;
                                                                                String str282 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (dc7Var4 != null) {
                                                                                    oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                mha g = mha.g(tL_document43, null, str282, j, dc7Var, dc7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                g.H = storyItem;
                                                                                g.J = pv1Var;
                                                                                g.K = zeaVar;
                                                                                g.Q = j2;
                                                                                g.L = z4;
                                                                                g.S = j3;
                                                                                g.T = j4;
                                                                                g.V = ne7Var;
                                                                                g.k = i2;
                                                                                g.j = os8Var;
                                                                                oha.B(j5Var4.a).q0(g);
                                                                            }
                                                                        });
                                                                        return i18222222;
                                                                    }
                                                                    if (bitmap3 != null) {
                                                                        Bitmap bitmap5 = bitmap3;
                                                                        TLRPC.PhotoSize V2 = zt5.V(bitmap5, 132.0f, 132.0f, 55, z9);
                                                                        if (V2 != null) {
                                                                            tL_document.thumbs.add(V2);
                                                                            tL_document.flags |= i12;
                                                                        }
                                                                        bitmap5.recycle();
                                                                    }
                                                                    if (tL_document.mime_type.equals("image/webp") && dc7Var3 == null) {
                                                                        options = new BitmapFactory.Options();
                                                                        try {
                                                                            options.inJustDecodeBounds = true;
                                                                            BitmapFactory.decodeFile(str4, options);
                                                                        } catch (Exception e19) {
                                                                            ug4.g(e19, true);
                                                                        }
                                                                        i13 = options.outWidth;
                                                                        if (i13 != 0 && (i14 = options.outHeight) != 0 && i13 <= 800 && i14 <= 800) {
                                                                            a1c a1cVar = new a1c();
                                                                            str17 = str14;
                                                                            a1cVar.alt = str17;
                                                                            a1cVar.stickerset = new vac();
                                                                            tL_document.attributes.add(a1cVar);
                                                                            z0c z0cVar = new z0c();
                                                                            z0cVar.w = options.outWidth;
                                                                            z0cVar.h = options.outHeight;
                                                                            tL_document.attributes.add(z0cVar);
                                                                            z8 = z9;
                                                                            X = zt5.X(null, zt5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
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
                                                                                    if ((str30 == null || !(str30.toLowerCase().startsWith("image/") || tL_document.mime_type.toLowerCase().startsWith("video/mp4"))) && !dc7.y(tL_document)) {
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
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                            } else {
                                                                                if (numArr == null || num2 == null || num2 == numArr[i172222222] || os8Var != null) {
                                                                                    j5Var2 = j5Var;
                                                                                    i11 = i;
                                                                                } else {
                                                                                    j5Var2 = j5Var;
                                                                                    i11 = i;
                                                                                    y(j5Var2, jArr[i172222222], i11);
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
                                                                            nm.h3(new Runnable() { // from class: cga
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    dc7 dc7Var4 = dc7.this;
                                                                                    j5 j5Var4 = j5Var2;
                                                                                    TLRPC.TL_document tL_document43 = tL_document32222222;
                                                                                    String str282 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str292 = str19;
                                                                                    if (dc7Var4 != null) {
                                                                                        oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                        return;
                                                                                    }
                                                                                    mha g = mha.g(tL_document43, null, str282, j, dc7Var, dc7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                                    g.H = storyItem;
                                                                                    g.J = pv1Var;
                                                                                    g.K = zeaVar;
                                                                                    g.Q = j2;
                                                                                    g.L = z4;
                                                                                    g.S = j3;
                                                                                    g.T = j4;
                                                                                    g.V = ne7Var;
                                                                                    g.k = i2;
                                                                                    g.j = os8Var;
                                                                                    oha.B(j5Var4.a).q0(g);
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
                                                                    a1c a1cVar2 = new a1c();
                                                                    str17 = str14;
                                                                    a1cVar2.alt = str17;
                                                                    a1cVar2.stickerset = new vac();
                                                                    tL_document.attributes.add(a1cVar2);
                                                                    z0c z0cVar2 = new z0c();
                                                                    z0cVar2.w = options.outWidth;
                                                                    z0cVar2.h = options.outHeight;
                                                                    tL_document.attributes.add(z0cVar2);
                                                                    z8 = z9;
                                                                    X = zt5.X(null, zt5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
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
                                                                    j5Var2 = j5Var;
                                                                    i11 = i;
                                                                    if (j6 != 0) {
                                                                    }
                                                                    final TLRPC.TL_document tL_document322222222 = tL_document;
                                                                    int i1822222222 = i1722222222;
                                                                    nm.h3(new Runnable() { // from class: cga
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            dc7 dc7Var4 = dc7.this;
                                                                            j5 j5Var4 = j5Var2;
                                                                            TLRPC.TL_document tL_document43 = tL_document322222222;
                                                                            String str282 = str4;
                                                                            HashMap hashMap2 = hashMap;
                                                                            String str292 = str19;
                                                                            if (dc7Var4 != null) {
                                                                                oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                return;
                                                                            }
                                                                            mha g = mha.g(tL_document43, null, str282, j, dc7Var, dc7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                            g.H = storyItem;
                                                                            g.J = pv1Var;
                                                                            g.K = zeaVar;
                                                                            g.Q = j2;
                                                                            g.L = z4;
                                                                            g.S = j3;
                                                                            g.T = j4;
                                                                            g.V = ne7Var;
                                                                            g.k = i2;
                                                                            g.j = os8Var;
                                                                            oha.B(j5Var4.a).q0(g);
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
                                                        j5Var2 = j5Var;
                                                        i11 = i;
                                                        if (j6 != 0) {
                                                        }
                                                        final TLRPC.TL_document tL_document3222222222 = tL_document;
                                                        int i18222222222 = i17222222222;
                                                        nm.h3(new Runnable() { // from class: cga
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                dc7 dc7Var4 = dc7.this;
                                                                j5 j5Var4 = j5Var2;
                                                                TLRPC.TL_document tL_document43 = tL_document3222222222;
                                                                String str282 = str4;
                                                                HashMap hashMap2 = hashMap;
                                                                String str292 = str19;
                                                                if (dc7Var4 != null) {
                                                                    oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                    return;
                                                                }
                                                                mha g = mha.g(tL_document43, null, str282, j, dc7Var, dc7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                g.H = storyItem;
                                                                g.J = pv1Var;
                                                                g.K = zeaVar;
                                                                g.Q = j2;
                                                                g.L = z4;
                                                                g.S = j3;
                                                                g.T = j4;
                                                                g.V = ne7Var;
                                                                g.k = i2;
                                                                g.j = os8Var;
                                                                oha.B(j5Var4.a).q0(g);
                                                            }
                                                        });
                                                        return i18222222222;
                                                    }
                                                    if (tL_documentAttributeAudio != null) {
                                                        StringBuilder l = h50.l(str27, MediaStreamTrack.AUDIO_TRACK_KIND);
                                                        l.append(file2.length());
                                                        sb = l.toString();
                                                    } else {
                                                        StringBuilder l2 = h50.l(str27, "");
                                                        l2.append(file2.length());
                                                        sb = l2.toString();
                                                    }
                                                    str27 = sb;
                                                }
                                                z6 = false;
                                                if (os8Var == null) {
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
                                                j5Var2 = j5Var;
                                                i11 = i;
                                                if (j6 != 0) {
                                                }
                                                final TLRPC.TL_document tL_document32222222222 = tL_document;
                                                int i182222222222 = i172222222222;
                                                nm.h3(new Runnable() { // from class: cga
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        dc7 dc7Var4 = dc7.this;
                                                        j5 j5Var4 = j5Var2;
                                                        TLRPC.TL_document tL_document43 = tL_document32222222222;
                                                        String str282 = str4;
                                                        HashMap hashMap2 = hashMap;
                                                        String str292 = str19;
                                                        if (dc7Var4 != null) {
                                                            oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                            return;
                                                        }
                                                        mha g = mha.g(tL_document43, null, str282, j, dc7Var, dc7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                        g.H = storyItem;
                                                        g.J = pv1Var;
                                                        g.K = zeaVar;
                                                        g.Q = j2;
                                                        g.L = z4;
                                                        g.S = j3;
                                                        g.T = j4;
                                                        g.V = ne7Var;
                                                        g.k = i2;
                                                        g.j = os8Var;
                                                        oha.B(j5Var4.a).q0(g);
                                                    }
                                                });
                                                return i182222222222;
                                            }
                                            str7 = name;
                                            obj = "flac";
                                            obj2 = "opus";
                                            file2 = file;
                                            a = h20.a(file2);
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
                                            if (os8Var == null) {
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
                                            j5Var2 = j5Var;
                                            i11 = i;
                                            if (j6 != 0) {
                                            }
                                            final TLRPC.TL_document tL_document322222222222 = tL_document;
                                            int i1822222222222 = i1722222222222;
                                            nm.h3(new Runnable() { // from class: cga
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    dc7 dc7Var4 = dc7.this;
                                                    j5 j5Var4 = j5Var2;
                                                    TLRPC.TL_document tL_document43 = tL_document322222222222;
                                                    String str282 = str4;
                                                    HashMap hashMap2 = hashMap;
                                                    String str292 = str19;
                                                    if (dc7Var4 != null) {
                                                        oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                        return;
                                                    }
                                                    mha g = mha.g(tL_document43, null, str282, j, dc7Var, dc7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                    g.H = storyItem;
                                                    g.J = pv1Var;
                                                    g.K = zeaVar;
                                                    g.Q = j2;
                                                    g.L = z4;
                                                    g.S = j3;
                                                    g.T = j4;
                                                    g.V = ne7Var;
                                                    g.k = i2;
                                                    g.j = os8Var;
                                                    oha.B(j5Var4.a).q0(g);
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
                                    a = h20.a(file2);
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
                                    if (os8Var == null) {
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
                                    j5Var2 = j5Var;
                                    i11 = i;
                                    if (j6 != 0) {
                                    }
                                    final TLRPC.TL_document tL_document3222222222222 = tL_document;
                                    int i18222222222222 = i17222222222222;
                                    nm.h3(new Runnable() { // from class: cga
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            dc7 dc7Var4 = dc7.this;
                                            j5 j5Var4 = j5Var2;
                                            TLRPC.TL_document tL_document43 = tL_document3222222222222;
                                            String str282 = str4;
                                            HashMap hashMap2 = hashMap;
                                            String str292 = str19;
                                            if (dc7Var4 != null) {
                                                oha.B(j5Var4.a).s(dc7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                return;
                                            }
                                            mha g = mha.g(tL_document43, null, str282, j, dc7Var, dc7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                            g.H = storyItem;
                                            g.J = pv1Var;
                                            g.K = zeaVar;
                                            g.Q = j2;
                                            g.L = z4;
                                            g.S = j3;
                                            g.T = j4;
                                            g.V = ne7Var;
                                            g.k = i2;
                                            g.j = os8Var;
                                            oha.B(j5Var4.a).q0(g);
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

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final j5 j5Var, final pv1 pv1Var, final nk4 nk4Var, final dc7 dc7Var, final dc7 dc7Var2, final dc7 dc7Var3, final ne7 ne7Var, final os8 os8Var, final zea zeaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            return;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() == arrayList2.size()) {
            Utilities.e.b(new Runnable() { // from class: pfa
                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    boolean z3;
                    String str3;
                    long j5;
                    int i3;
                    j5 j5Var2;
                    Uri uri;
                    long j6;
                    ne7 ne7Var2;
                    long j7;
                    int i4;
                    ArrayList arrayList7;
                    boolean z4;
                    long[] jArr = new long[1];
                    Integer[] numArr = new Integer[1];
                    long j8 = j;
                    boolean B = gj3.B(j8);
                    ArrayList arrayList8 = arrayList;
                    String str4 = str;
                    os8 os8Var2 = os8Var;
                    j5 j5Var3 = j5Var;
                    int i5 = i;
                    String str5 = str2;
                    dc7 dc7Var4 = dc7Var;
                    dc7 dc7Var5 = dc7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str6 = str5;
                    pv1 pv1Var2 = pv1Var;
                    ArrayList arrayList9 = arrayList4;
                    dc7 dc7Var6 = dc7Var3;
                    boolean z5 = z;
                    nk4 nk4Var2 = nk4Var;
                    zea zeaVar2 = zeaVar;
                    nk4 nk4Var3 = nk4Var2;
                    int i6 = i5;
                    long j9 = j2;
                    boolean z6 = z2;
                    String str7 = str4;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    ne7 ne7Var3 = ne7Var;
                    if (arrayList8 != null) {
                        int size = arrayList8.size();
                        int i7 = 0;
                        i2 = 0;
                        int i8 = 0;
                        z3 = true;
                        while (i7 < size) {
                            nk4 nk4Var4 = nk4Var3;
                            String str8 = i7 == 0 ? str7 : null;
                            boolean z7 = z6;
                            if (B || size <= 1 || i8 % 10 != 0 || os8Var2 != null) {
                                ne7Var2 = ne7Var3;
                                j7 = j8;
                                i4 = i6;
                            } else {
                                ne7Var2 = ne7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i4 = i6;
                                    oha.y(j5Var3, j13, i4);
                                } else {
                                    i4 = i6;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i8 = 0;
                            }
                            int i9 = i8 + 1;
                            long j14 = jArr[0];
                            if ((os8Var2 == null && i9 == 10) || i7 == size - 1) {
                                arrayList7 = arrayList9;
                                z4 = true;
                            } else {
                                arrayList7 = arrayList9;
                                z4 = false;
                            }
                            String str9 = (String) arrayList8.get(i7);
                            ne7 ne7Var4 = ne7Var2;
                            String str10 = (String) arrayList2.get(i7);
                            int i10 = i9;
                            String str11 = str6;
                            ArrayList arrayList10 = i7 == 0 ? arrayList7 : null;
                            String str12 = str7;
                            boolean z8 = nk4Var4 == null;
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
                            i2 = oha.T(j5Var3, str9, str10, null, str11, j8, dc7Var4, dc7Var5, storyItem2, pv1Var2, arrayList10, dc7Var6, jArr, z4, str8, z5, i13, numArr, z8, zeaVar2, j10, z7, j11, j12, ne7Var4, os8Var2, arrayList11 != null ? ((Integer) arrayList11.get(i7)).intValue() : -1);
                            j5 j5Var4 = j5Var3;
                            long j17 = jArr[0];
                            if (j14 != j17 || j17 == -1) {
                                i10 = 1;
                            }
                            if (i2 != 0 && z4 && os8Var2 == null && j17 != 0) {
                                oha.y(j5Var4, j17, i13);
                                jArr[0] = 0;
                                i10 = 0;
                            }
                            int i14 = i11 + 1;
                            i6 = i13;
                            j5Var3 = j5Var4;
                            str6 = str11;
                            ne7Var3 = ne7Var4;
                            z3 = false;
                            arrayList8 = arrayList12;
                            arrayList9 = arrayList13;
                            str7 = str12;
                            j10 = j15;
                            nk4Var3 = nk4Var4;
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
                    j5 j5Var5 = j5Var3;
                    ArrayList arrayList14 = arrayList8;
                    ne7 ne7Var5 = ne7Var3;
                    String str13 = str6;
                    ArrayList arrayList15 = arrayList9;
                    nk4 nk4Var5 = nk4Var3;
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
                            if (B || size2 <= 1 || i17 % 10 != 0 || os8Var2 != null) {
                                str3 = str13;
                                j5 = j8;
                            } else {
                                str3 = str13;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    oha.y(j5Var5, j19, i15);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i17 = 0;
                            }
                            int i18 = i17 + 1;
                            long j20 = jArr[0];
                            boolean z11 = (os8Var2 == null && i18 == 10) || i16 == size2 + (-1);
                            Uri uri2 = (Uri) arrayList16.get(i16);
                            boolean z12 = nk4Var5 == null;
                            if (z3) {
                                i3 = size2;
                                j5Var2 = j5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                j5Var2 = j5Var5;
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
                            i2 = oha.T(j5Var2, null, null, uri, str13, j8, dc7Var4, dc7Var5, storyItem2, pv1Var2, arrayList17, dc7Var6, jArr, z11, str15, z5, i20, numArr, z12, zeaVar2, j6, z13, j11, j12, ne7Var5, os8Var2, intValue);
                            i15 = i20;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i21 = 1;
                            }
                            if (i2 == 0 || !z11 || os8Var2 != null || j21 == 0) {
                                i17 = i21;
                            } else {
                                oha.y(j5Var2, j21, i15);
                                jArr[0] = 0;
                                i17 = 0;
                            }
                            i16 = i19 + 1;
                            j5Var5 = j5Var2;
                            z10 = z13;
                            z3 = false;
                            size2 = i22;
                            arrayList16 = arrayList18;
                        }
                    }
                    j5 j5Var6 = j5Var5;
                    int i23 = i2;
                    if (nk4Var5 != null) {
                        ((ax5) nk4Var5.a).e();
                    }
                    if (i23 != 0) {
                        nm.h3(new yl7(i23, j5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, dc7 dc7Var, dc7 dc7Var2, boolean z, int i) {
        j5 j5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            j5Var2 = j5Var;
            ArrayList Z = zz6.e0(j5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            j5Var2 = j5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        U(i, j, 0L, 0L, 0L, j5Var2, null, null, dc7Var, dc7Var2, null, null, null, null, charSequence2 != null ? charSequence2.toString() : null, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final j5 j5Var, final ArrayList arrayList, final long j, final dc7 dc7Var, final dc7 dc7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final boolean z, boolean z2, final dc7 dc7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final nk4 nk4Var, final zea zeaVar, final long j2, final boolean z5, final long j3, final long j4, final ne7 ne7Var, final os8 os8Var, final boolean z6) {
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
                if (((nha) arrayList.get(i3)).h > 0) {
                    z7 = false;
                    break;
                }
                i3++;
            }
        }
        final long j5 = os8Var != null ? os8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() { // from class: uga
            @Override // java.lang.Runnable
            public final void run() {
                oha.J(arrayList, j, z, z7, z8, j5Var, j5, dc7Var3, tL_inputPollAnswer, dc7Var, dc7Var2, z3, i, i2, storyItem, pv1Var, zeaVar, j2, z5, j3, j4, ne7Var, os8Var, z6, nk4Var, z4);
            }
        });
    }

    public static void X(j5 j5Var, Uri uri, long j, dc7 dc7Var, dc7 dc7Var2, nk4 nk4Var, dc7 dc7Var3, boolean z, int i, zea zeaVar) {
        Y(j5Var, null, null, uri, j, dc7Var, dc7Var2, null, null, null, nk4Var, 0, dc7Var3, null, z, i, false, null, zeaVar, 0L, 0L, 0L, null);
    }

    public static void Y(j5 j5Var, String str, String str2, Uri uri, long j, dc7 dc7Var, dc7 dc7Var2, pv1 pv1Var, ArrayList arrayList, ArrayList arrayList2, nk4 nk4Var, int i, dc7 dc7Var3, ydf ydfVar, boolean z, int i2, boolean z2, CharSequence charSequence, zea zeaVar, long j2, long j3, long j4, ne7 ne7Var) {
        nha nhaVar = new nha();
        nhaVar.c = str;
        nhaVar.e = str2;
        nhaVar.a = uri;
        if (charSequence != null) {
            nhaVar.d = charSequence.toString();
        }
        nhaVar.i = arrayList;
        nhaVar.h = i;
        if (arrayList2 != null) {
            nhaVar.j = new ArrayList(arrayList2);
        }
        nhaVar.k = ydfVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(nhaVar);
        W(j5Var, arrayList3, j, dc7Var, dc7Var2, null, pv1Var, z2, false, dc7Var3, null, z, i2, 0, false, nk4Var, zeaVar, j2, false, j3, j4, ne7Var, null, false);
    }

    public static void Z(j5 j5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        cn7.c0(j5Var.a).a.b(new efa(charSequence, j5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, j5 j5Var, pv1 pv1Var, dc7 dc7Var, dc7 dc7Var2, dc7 dc7Var3, ne7 ne7Var, zea zeaVar, ydf ydfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str == null || str.length() == 0) {
            return;
        }
        new Thread(new dga(i, i2, j, j2, j3, j4, j5Var, pv1Var, dc7Var3, dc7Var, dc7Var2, ne7Var, zeaVar, ydfVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (nn nnVar : (nn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nn.class)) {
                if (nnVar.fromEmojiKeyboard) {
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
                    } else if (obj instanceof yjc) {
                        i(((yjc) obj).text);
                        i(((yjc) obj).credit);
                    } else if (obj instanceof List) {
                        for (Object obj2 : (List) obj) {
                            if (obj2 instanceof TL_iv.PageBlock) {
                                j((TL_iv.PageBlock) obj2, identityHashMap);
                            } else if (obj2 instanceof TL_iv.RichText) {
                                i((TL_iv.RichText) obj2);
                            } else if ((obj2 instanceof zjc) || (obj2 instanceof ekc)) {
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
                u0c u0cVar = (u0c) arrayList.get(i);
                if (u0cVar instanceof b1c) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = u0cVar.flags;
                    tL_documentAttributeVideo_layer159.round_message = u0cVar.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = u0cVar.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = u0cVar.duration;
                    tL_documentAttributeVideo_layer159.w = u0cVar.w;
                    tL_documentAttributeVideo_layer159.h = u0cVar.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(u0cVar);
                }
            }
        }
        return arrayList2;
    }

    public static v9c l0(qoc qocVar, ArrayList arrayList) {
        v9c v9cVar = new v9c();
        if (qocVar != null) {
            v9cVar.rtl = qocVar.rtl;
            v9cVar.blocks = new ArrayList<>(qocVar.blocks.size());
            byte b = 0;
            for (int i = 0; i < qocVar.blocks.size(); i++) {
                v9cVar.blocks.add(x0(qocVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = qocVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                v9cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = qocVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    w8c w8cVar = new w8c(b);
                    w8cVar.id = photo2.id;
                    w8cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    w8cVar.file_reference = bArr;
                    v9cVar.photos.add(w8cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = qocVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                v9cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = qocVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    z5c z5cVar = new z5c(b);
                    z5cVar.id = document2.id;
                    z5cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    z5cVar.file_reference = bArr2;
                    v9cVar.documents.add(z5cVar);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                v9cVar.flags |= 16;
                v9cVar.users.addAll(arrayList);
            }
        }
        return v9cVar;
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

    public static ydf n(long j, String str) {
        long d;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (!z21.a) {
                return null;
            }
            ug4.b("video hasn't avc1 atom");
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
        ydf ydfVar = new ydf();
        ydfVar.a = -1L;
        ydfVar.b = -1L;
        ydfVar.m = B;
        ydfVar.o = str;
        ydfVar.p = j;
        ydfVar.n = i;
        ydfVar.r = (long) Math.ceil(f);
        boolean z = true;
        int i2 = iArr[1];
        ydfVar.h = i2;
        ydfVar.k = i2;
        int i3 = iArr[2];
        ydfVar.i = i3;
        ydfVar.l = i3;
        ydfVar.g = iArr[8];
        ydfVar.w = (long) (f * 1000.0f);
        float max = Math.max(i2, i3);
        float f2 = 1280.0f;
        int i4 = max > 1280.0f ? 4 : max > 854.0f ? 3 : max > 640.0f ? 2 : 1;
        bu3 q = bu3.q(t9f.w0);
        int e = a.e();
        int round = Math.round((e == 1 ? q.p().h : e == 2 ? q.o().h : q.n().h) / (100.0f / i4));
        if (round > i4) {
            round = i4;
        }
        if (new File(str).length() < 1048576000) {
            if (round != i4 || Math.max(ydfVar.h, ydfVar.i) > 1280) {
                if (round == 1) {
                    f2 = 432.0f;
                } else if (round == 2) {
                    f2 = 640.0f;
                } else if (round == 3) {
                    f2 = 848.0f;
                }
                int i5 = ydfVar.h;
                int i6 = ydfVar.i;
                float f3 = f2 / (i5 > i6 ? i5 : i6);
                ydfVar.k = Math.round((i5 * f3) / 2.0f) << 1;
                ydfVar.l = Math.round((ydfVar.i * f3) / 2.0f) << 1;
            } else {
                z = false;
            }
            B = MediaController.O(ydfVar.i, ydfVar.h, B, ydfVar.l, ydfVar.k);
        } else {
            z = false;
        }
        if (z) {
            ydfVar.m = B;
            d = (long) zt6.d(f / 1000.0f, MediaController.q(ydfVar.k, ydfVar.l, B, false), 8.0f, j2);
            ydfVar.q = d;
        } else {
            ydfVar.k = ydfVar.h;
            ydfVar.l = ydfVar.i;
            ydfVar.m = B;
            ydfVar.q = length;
            d = length;
        }
        if (d == 0) {
            ydfVar.q = 1L;
        }
        return ydfVar;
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
            rn rnVar = new rn(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = rnVar.q(j, z);
            if (iArr != null) {
                iArr[0] = rnVar.d[2];
            }
            rnVar.u();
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

    public static void v(j5 j5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = pg4.y(tL_photo.sizes, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoStrippedSize) || (y instanceof TLRPC.TL_photoPathSize)) {
                z3 = true;
            } else {
                pg4.I(j5Var.a);
                z3 = pg4.M(y, null, true, true).exists();
            }
            TLRPC.PhotoSize y2 = pg4.y(tL_photo.sizes, nm.b1(z2), false, null, false);
            pg4.I(j5Var.a);
            boolean exists = pg4.M(y2, null, false, true).exists();
            if (z3 && exists) {
                return;
            }
            Bitmap H = zt5.H(str, uri, nm.b1(false), nm.b1(false), true);
            if (H == null) {
                H = zt5.H(str, uri, 800.0f, 800.0f, true);
            }
            Bitmap bitmap = H;
            if (!exists && (X2 = zt5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(false), nm.b1(false), 80, false, 101, 101, false)) != y2) {
                tL_photo.sizes.add(0, X2);
            }
            if (!z3 && (X = zt5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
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
            if ((dc7.Y4(tL_document) || dc7.a4(tL_document)) && dc7.k3(tL_document)) {
                ArrayList<TLRPC.PhotoSize> arrayList = tL_document.thumbs;
                int i = ex7.q5;
                TLRPC.PhotoSize y3 = pg4.y(arrayList, ex7.q5, false, null, false);
                if ((y3 instanceof TLRPC.TL_photoStrippedSize) || (y3 instanceof TLRPC.TL_photoPathSize)) {
                    return;
                }
                pg4.I(j5Var.a);
                if (pg4.M(y3, null, true, true).exists()) {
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
                ThreadLocal threadLocal = zt5.I;
                arrayList2.set(0, zt5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i2, false, 0, 0, true));
            }
        }
    }

    public static void w(String str, b1c b1cVar, ydf ydfVar) {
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
                b1cVar.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                b1cVar.h = Integer.parseInt(extractMetadata2);
            }
            if (mediaMetadataRetriever.extractMetadata(9) != null) {
                b1cVar.duration = Long.parseLong(r3) / 1000.0d;
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata3 != null) {
                int intValue = Utilities.A(extractMetadata3).intValue();
                if (ydfVar == null && (intValue == 90 || intValue == 270)) {
                    int i = b1cVar.w;
                    b1cVar.w = b1cVar.h;
                    b1cVar.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            ug4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    b1cVar.duration = create.getDuration() / 1000.0d;
                    b1cVar.w = create.getVideoWidth();
                    b1cVar.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                ug4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    ug4.g(e6, true);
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
                ug4.g(e, true);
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
        x6c x6cVar;
        if (!(pageBlock instanceof TL_iv.pageBlockMap)) {
            return pageBlock;
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
        TL_iv.inputPageBlockMap inputpageblockmap = new TL_iv.inputPageBlockMap();
        k3c k3cVar = pageblockmap.geo;
        byte b = 1;
        if (k3cVar instanceof l3c) {
            x6c x6cVar2 = new x6c((byte) 0);
            x6cVar2.lat = k3cVar.lat;
            x6cVar2._long = k3cVar._long;
            int i = k3cVar.accuracy_radius;
            if (i != 0) {
                x6cVar2.flags |= 1;
                x6cVar2.accuracy_radius = i;
            }
            x6cVar = x6cVar2;
        } else {
            x6cVar = new x6c(b);
        }
        inputpageblockmap.geo = x6cVar;
        inputpageblockmap.zoom = pageblockmap.zoom;
        inputpageblockmap.w = pageblockmap.w;
        inputpageblockmap.h = pageblockmap.h;
        inputpageblockmap.caption = pageblockmap.caption;
        return inputpageblockmap;
    }

    public static void y(j5 j5Var, long j, int i) {
        nm.h3(new hz1((Object) j5Var, j, i, (byte) 5));
    }

    public final fha A(long j) {
        return (fha) this.H.f(j);
    }

    public final Boolean E(dc7 dc7Var, gvc gvcVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()), Integer.valueOf(gvcVar.id))));
    }

    public final long H(long j) {
        return ((Long) this.x.g(j, 0L)).longValue();
    }

    public final boolean I(int i) {
        return this.c.indexOfKey(i) >= 0 || this.d.indexOfKey(i) >= 0;
    }

    public final void K(aha ahaVar) {
        L(ahaVar, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    /* JADX WARN: Type inference failed for: r0v13, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v17, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v25, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    public final void L(aha ahaVar, int i) {
        b6c b6cVar;
        g6c g6cVar;
        String str;
        TLRPC.InputMedia inputMedia;
        g8c g8cVar;
        TLRPC.InputMedia inputMedia2;
        dc7 dc7Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.PhotoSize photoSize2;
        int i2;
        TLRPC.InputMedia inputMedia3;
        g8c g8cVar2;
        ydf ydfVar;
        TLRPC.InputMedia d;
        TLRPC.PhotoSize photoSize3;
        oha ohaVar = this;
        aha ahaVar2 = ahaVar;
        byte b = ahaVar2.e;
        if (b == 0) {
            String str2 = ahaVar2.l;
            if (str2 != null) {
                ohaVar.d0(str2, ahaVar2);
                zt5.z().I(ohaVar.currentAccount, ahaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = ahaVar2.c;
            int i3 = ohaVar.currentAccount;
            if (tLMethod != null) {
                pg4.I(i3);
                String file = pg4.L(ahaVar2.g).toString();
                ohaVar.d0(file, ahaVar2);
                ohaVar.getFileLoader().k0(false, 16777216, file, true);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            pg4.I(i3);
            String file2 = pg4.L(ahaVar2.g).toString();
            if (ahaVar2.d != null && (photoSize3 = ahaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    pg4.I(ohaVar.currentAccount);
                    file2 = pg4.M(ahaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    ohaVar.d0(pg4.t(null, ahaVar2.g), ahaVar2);
                    ohaVar.getFileLoader().Y(au5.f(ahaVar2.g, ahaVar2.h), ahaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            ohaVar.d0(file2, ahaVar2);
            ohaVar.getFileLoader().k0(true, 16777216, file2, true);
            ohaVar.g0(ahaVar2.m);
            return;
        }
        if (b == 1) {
            ydf ydfVar2 = ahaVar2.o;
            if (ydfVar2 != null && ydfVar2.b() && ahaVar2.p) {
                dc7 dc7Var2 = ahaVar2.m;
                String str3 = dc7Var2.k.attachPath;
                TLRPC.Document I0 = dc7Var2.I0();
                if (str3 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(pg4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    sb.append(ahaVar2.o.O ? "webm" : "mp4");
                    str3 = sb.toString();
                }
                ohaVar.d0(str3, ahaVar2);
                ahaVar2.o.getClass();
                MediaController.x().e0(ahaVar2.m, false, true, false);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            ydf ydfVar3 = ahaVar2.o;
            if (ydfVar3 != null) {
                g6c g6cVar2 = ydfVar3.x;
                i2 = 4;
                if (g6cVar2 != null) {
                    TLMethod tLMethod2 = ahaVar2.c;
                    (tLMethod2 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod2).media : tLMethod2 instanceof wwd ? ((wwd) tLMethod2).media : tLMethod2 instanceof jyd ? ((jyd) tLMethod2).answer.input_media : ((xzd) tLMethod2).media).file = g6cVar2;
                    ydfVar3.x = null;
                } else if (ydfVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) ahaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = ydfVar3.q;
                    decryptedMessageMedia.key = ydfVar3.z;
                    decryptedMessageMedia.iv = ydfVar3.A;
                    t7a secretChatHelper = ohaVar.getSecretChatHelper();
                    dc7 dc7Var3 = ahaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, dc7Var3.k, ahaVar2.n, ahaVar2.o.y, ahaVar2.f, dc7Var3);
                    ahaVar2.o.y = null;
                    return;
                }
            } else {
                i2 = 4;
            }
            TLMethod tLMethod3 = ahaVar2.c;
            if (tLMethod3 == null) {
                dc7 dc7Var4 = ahaVar2.m;
                String str4 = dc7Var4.k.attachPath;
                TLRPC.Document I02 = dc7Var4.I0();
                if (str4 == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(pg4.B(i2));
                    sb2.append("/");
                    str4 = zt6.r(sb2, I02.id, ".mp4");
                }
                if (ahaVar2.d != null && I02.dc_id != 0) {
                    File file4 = new File(str4);
                    if (!file4.exists()) {
                        pg4 fileLoader = ohaVar.getFileLoader();
                        TLRPC.Message message = ahaVar2.m.k;
                        fileLoader.getClass();
                        file4 = pg4.P(message, false, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message2 = ahaVar2.m.k;
                            String absolutePath = file4.getAbsolutePath();
                            message2.attachPath = absolutePath;
                            ahaVar2.m.y0 = true;
                            str4 = absolutePath;
                        }
                    }
                    if (file4 == null || (!file4.exists() && ahaVar2.m.I0() != null)) {
                        pg4 fileLoader2 = ohaVar.getFileLoader();
                        TLRPC.Document I03 = ahaVar2.m.I0();
                        fileLoader2.getClass();
                        file4 = pg4.M(I03, null, false, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message3 = ahaVar2.m.k;
                            String absolutePath2 = file4.getAbsolutePath();
                            message3.attachPath = absolutePath2;
                            ahaVar2.m.y0 = true;
                            str4 = absolutePath2;
                        }
                    }
                    if (file4 == null || (!file4.exists() && ahaVar2.m.I0() != null)) {
                        pg4 fileLoader3 = ohaVar.getFileLoader();
                        TLRPC.Document I04 = ahaVar2.m.I0();
                        fileLoader3.getClass();
                        file4 = pg4.M(I04, null, true, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message4 = ahaVar2.m.k;
                            String absolutePath3 = file4.getAbsolutePath();
                            message4.attachPath = absolutePath3;
                            ahaVar2.m.y0 = true;
                            str4 = absolutePath3;
                        }
                    }
                    if (file4 == null || !file4.exists()) {
                        ohaVar.d0(pg4.t(null, I02), ahaVar2);
                        ohaVar.getFileLoader().a0(I02, ahaVar2.K, 3, 0);
                        return;
                    }
                }
                String str5 = str4;
                ohaVar.d0(str5, ahaVar2);
                ydf ydfVar4 = ahaVar2.m.r0;
                if (ydfVar4 != null) {
                    if (!ydfVar4.P) {
                        if (ydfVar4.b()) {
                            ohaVar.getFileLoader().j0(str5, true, false, I02.size, 33554432, false);
                        }
                    }
                    ohaVar.g0(ahaVar2.m);
                    return;
                }
                ohaVar.getFileLoader().k0(true, 33554432, str5, false);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                inputMedia3 = tL_messages_sendMedia.media;
                g8cVar2 = tL_messages_sendMedia.peer;
            } else if (tLMethod3 instanceof wwd) {
                wwd wwdVar = (wwd) tLMethod3;
                inputMedia3 = wwdVar.media;
                g8cVar2 = wwdVar.peer;
            } else if (tLMethod3 instanceof jyd) {
                jyd jydVar = (jyd) tLMethod3;
                inputMedia3 = jydVar.answer.input_media;
                g8cVar2 = jydVar.peer;
            } else {
                xzd xzdVar = (xzd) tLMethod3;
                inputMedia3 = xzdVar.media;
                g8cVar2 = xzdVar.peer;
            }
            if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia3;
                if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                    inputMedia3 = tL_inputMediaPaidMedia.extended_media.get(0);
                }
            }
            if ((inputMedia3 instanceof TLRPC.TL_inputMediaPoll) && (d = mr8.d((TLRPC.TL_inputMediaPoll) inputMedia3)) != null) {
                inputMedia3 = d;
            }
            g6c g6cVar3 = inputMedia3.file;
            if (g6cVar3 == null && !(inputMedia3 instanceof TLRPC.TL_inputMediaDocument) && ahaVar2.p) {
                dc7 dc7Var5 = ahaVar2.m;
                String str6 = dc7Var5.k.attachPath;
                TLRPC.Document I05 = dc7Var5.I0();
                TLRPC.TL_document tL_document = ahaVar2.m.E1;
                if (tL_document != null) {
                    I05 = tL_document;
                }
                if (str6 == null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(pg4.B(i2));
                    sb3.append("/");
                    str6 = zt6.r(sb3, I05.id, ".mp4");
                }
                String str7 = str6;
                ohaVar.d0(str7, ahaVar2);
                ydf ydfVar5 = ahaVar2.m.r0;
                if (ydfVar5 != null) {
                    if (!ydfVar5.P) {
                        if (ydfVar5.b()) {
                            ohaVar.getFileLoader().j0(str7, false, false, I05.size, 33554432, false);
                        }
                    }
                    ohaVar.g0(ahaVar2.m);
                    return;
                }
                ohaVar.getFileLoader().k0(false, 33554432, str7, false);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            v8c v8cVar = inputMedia3.video_cover;
            if (v8cVar == null && ahaVar2.j == null && ahaVar2.i != null && ahaVar2.q) {
                String str8 = pg4.B(i2) + "/" + ahaVar2.i.location.volume_id + "_" + ahaVar2.i.location.local_id + ".jpg";
                ohaVar.d0(str8, ahaVar2);
                ohaVar.getFileLoader().k0(false, 16777216, str8, true);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            if (ahaVar2.k && (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) && g6cVar3 != null && ahaVar2.j != null) {
                i7e i7eVar = new i7e();
                i7eVar.peer = g8cVar2;
                inputMedia3.flags &= -65;
                inputMedia3.video_cover = null;
                i7eVar.media = inputMedia3;
                ohaVar.getConnectionsManager().sendRequest(i7eVar, new mn3(ohaVar, ahaVar2, inputMedia3.spoiler, inputMedia3.ttl_seconds));
                return;
            }
            if (v8cVar == null && ahaVar2.j != null && ahaVar2.q) {
                i7e i7eVar2 = new i7e();
                i7eVar2.peer = g8cVar2;
                TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                tL_inputMediaUploadedPhoto.file = ahaVar2.j;
                i7eVar2.media = tL_inputMediaUploadedPhoto;
                ohaVar.getConnectionsManager().sendRequest(i7eVar2, new iga(ohaVar, inputMedia3, ahaVar2, r8 ? (byte) 1 : (byte) 0));
                return;
            }
            dc7 dc7Var6 = ahaVar2.m;
            String str9 = pg4.B(i2) + "/" + ahaVar2.g.location.volume_id + "_" + ahaVar2.g.location.local_id + "." + ((dc7Var6 == null || (ydfVar = dc7Var6.r0) == null || !ydfVar.O) ? "jpg" : "webp");
            ohaVar.d0(str9, ahaVar2);
            ohaVar.getFileLoader().k0(false, 16777216, str9, true);
            ohaVar.g0(ahaVar2.m);
            return;
        }
        if (b == 2) {
            String str10 = ahaVar2.l;
            if (str10 != null) {
                ohaVar.d0(str10, ahaVar2);
                zt5.z().I(ohaVar.currentAccount, ahaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod4 = ahaVar2.c;
            if (tLMethod4 != null) {
                TLRPC.InputMedia inputMedia4 = tLMethod4 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod4).media : tLMethod4 instanceof wwd ? ((wwd) tLMethod4).media : tLMethod4 instanceof jyd ? ((jyd) tLMethod4).answer.input_media : ((xzd) tLMethod4).media;
                if (inputMedia4.file == null) {
                    String str11 = ahaVar2.m.k.attachPath;
                    ohaVar.d0(str11, ahaVar2);
                    ohaVar.getFileLoader().k0(ahaVar2.c == null, 67108864, str11, false);
                    ohaVar.g0(ahaVar2.m);
                    return;
                }
                if (inputMedia4.thumb != null || (photoSize2 = ahaVar2.g) == null || (photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    return;
                }
                String str12 = pg4.B(4) + "/" + ahaVar2.g.location.volume_id + "_" + ahaVar2.g.location.local_id + ".jpg";
                ohaVar.d0(str12, ahaVar2);
                ohaVar.getFileLoader().k0(false, 16777216, str12, true);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            dc7 dc7Var7 = ahaVar2.m;
            String str13 = dc7Var7.k.attachPath;
            TLRPC.Document I06 = dc7Var7.I0();
            if (ahaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str13);
                if (!file5.exists()) {
                    pg4 fileLoader4 = ohaVar.getFileLoader();
                    TLRPC.Message message5 = ahaVar2.m.k;
                    fileLoader4.getClass();
                    file5 = pg4.P(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = ahaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        ahaVar2.m.y0 = true;
                        str13 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && ahaVar2.m.I0() != null)) {
                    pg4 fileLoader5 = ohaVar.getFileLoader();
                    TLRPC.Document I07 = ahaVar2.m.I0();
                    fileLoader5.getClass();
                    file5 = pg4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = ahaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        ahaVar2.m.y0 = true;
                        str13 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && ahaVar2.m.I0() != null)) {
                    pg4 fileLoader6 = ohaVar.getFileLoader();
                    TLRPC.Document I08 = ahaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = pg4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = ahaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        ahaVar2.m.y0 = true;
                        str13 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    ohaVar.d0(pg4.t(null, I06), ahaVar2);
                    ohaVar.getFileLoader().a0(I06, ahaVar2.K, 3, 0);
                    return;
                }
            }
            ohaVar.d0(str13, ahaVar2);
            ohaVar.getFileLoader().k0(true, 67108864, str13, false);
            ohaVar.g0(ahaVar2.m);
            return;
        }
        if (b == 3) {
            String str14 = ahaVar2.m.k.attachPath;
            ohaVar.d0(str14, ahaVar2);
            ohaVar.getFileLoader().k0(ahaVar2.c == null, ConnectionsManager.FileTypeAudio, str14, true);
            ohaVar.g0(ahaVar2.m);
            return;
        }
        if (b != 4) {
            if (b == 5) {
                String str15 = "stickerset_" + ahaVar2.m.j1();
                e3e e3eVar = new e3e();
                e3eVar.stickerset = (oac) ahaVar2.K;
                ohaVar.getConnectionsManager().sendRequest(e3eVar, new pc8((ax7) ohaVar, (Object) ahaVar2, str15, (byte) 12));
                ohaVar.d0(str15, ahaVar2);
                return;
            }
            return;
        }
        boolean z = i < 0;
        if (ahaVar2.p || ahaVar2.q) {
            int size = i < 0 ? ahaVar2.x.size() - 1 : i;
            dc7 dc7Var8 = (dc7) ahaVar2.x.get(size);
            TLRPC.Document I09 = dc7Var8.I0();
            if (I09 == null && (dc7.r1(dc7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7.r1(dc7Var8);
                whc whcVar = size >= tL_messageMediaPaidMedia.extended_media.size() ? null : tL_messageMediaPaidMedia.extended_media.get(size);
                TLRPC.MessageMedia messageMedia = whcVar instanceof xhc ? ((xhc) whcVar).media : null;
                I09 = messageMedia == null ? null : messageMedia.document;
            }
            if (I09 == null && (dc7.r1(dc7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.MessageMedia f = mr8.f((TLRPC.TL_messageMediaPoll) dc7.r1(dc7Var8), ((Integer) ahaVar2.C.get(size)).intValue());
                I09 = f == null ? null : f.document;
            }
            if (I09 != null) {
                ydf ydfVar6 = ahaVar2.o;
                if (ydfVar6 != null && ydfVar6.b() && ahaVar2.p) {
                    String str16 = dc7Var8.k.attachPath;
                    if (str16 == null) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(pg4.B(4));
                        sb4.append("/");
                        str16 = zt6.r(sb4, I09.id, ".mp4");
                    }
                    ohaVar.d0(str16, ahaVar2);
                    ahaVar2.E.put(dc7Var8, str16);
                    ahaVar2.E.put(str16.concat("_i"), dc7Var8);
                    TLRPC.PhotoSize photoSize4 = ahaVar2.g;
                    if (photoSize4 != null && photoSize4.location != null) {
                        ahaVar2.E.put(str16.concat("_t"), ahaVar2.g);
                    }
                    TLRPC.PhotoSize photoSize5 = ahaVar2.i;
                    if (photoSize5 != null && photoSize5.location != null) {
                        ahaVar2.E.put(str16.concat("_ct"), ahaVar2.i);
                    }
                    ahaVar2.o.getClass();
                    MediaController.x().e0(dc7Var8, false, true, false);
                    ahaVar2.m = dc7Var8;
                    ohaVar.g0(dc7Var8);
                } else {
                    String str17 = dc7Var8.k.attachPath;
                    if (str17 == null) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(pg4.B(4));
                        sb5.append("/");
                        str = "_i";
                        str17 = zt6.r(sb5, I09.id, ".mp4");
                    } else {
                        str = "_i";
                    }
                    TLMethod tLMethod5 = ahaVar2.c;
                    if (tLMethod5 != null) {
                        if (tLMethod5 instanceof v5e) {
                            v5e v5eVar = (v5e) tLMethod5;
                            g8cVar = v5eVar.peer;
                            inputMedia = v5eVar.multi_media.get(size).media;
                        } else if (tLMethod5 instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod5;
                            g8cVar = tL_messages_sendMedia2.peer;
                            TLRPC.InputMedia inputMedia5 = tL_messages_sendMedia2.media;
                            if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia5).extended_media.get(size);
                            } else {
                                if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputMedia = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia5, ((Integer) ahaVar2.C.get(size)).intValue());
                                }
                                inputMedia = null;
                            }
                        } else if (tLMethod5 instanceof wwd) {
                            wwd wwdVar2 = (wwd) tLMethod5;
                            g8cVar = wwdVar2.peer;
                            TLRPC.InputMedia inputMedia6 = wwdVar2.media;
                            if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(size);
                            } else {
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputMedia = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) ahaVar2.C.get(size)).intValue());
                                }
                                inputMedia = null;
                            }
                        } else {
                            inputMedia = null;
                            g8cVar = null;
                        }
                        if (inputMedia == null || inputMedia.file != null || (inputMedia instanceof TLRPC.TL_inputMediaDocument) || !ahaVar2.p) {
                            String str18 = str;
                            String str19 = str17;
                            TLRPC.PhotoSize photoSize6 = ahaVar2.i;
                            if (photoSize6 != null) {
                                photoSize = photoSize6;
                                if (ahaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(pg4.B(4));
                                    sb6.append("/");
                                    TLRPC.InputMedia inputMedia7 = inputMedia;
                                    sb6.append(ahaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    sb6.append(ahaVar2.i.location.local_id);
                                    sb6.append(".jpg");
                                    String sb7 = sb6.toString();
                                    ohaVar.d0(sb7, ahaVar2);
                                    TLRPC.PhotoSize photoSize7 = ahaVar2.i;
                                    if (photoSize7 != null && photoSize7.location != null) {
                                        StringBuilder sb8 = new StringBuilder();
                                        sb8.append(pg4.B(4));
                                        sb8.append("/");
                                        sb8.append(ahaVar2.i.location.volume_id);
                                        sb8.append("_");
                                        String k = mob.k(sb8, ahaVar2.i.location.local_id, ".jpg");
                                        ahaVar2.E.put(str19.concat("_ct"), ahaVar2.i);
                                        ahaVar2.E.put(k.concat("_doc"), str19);
                                    }
                                    ahaVar2.E.put(sb7.concat("_o"), str19);
                                    ahaVar2.E.put(str19.concat(str18), dc7Var8);
                                    ahaVar2.E.put(dc7Var8, sb7);
                                    ahaVar2.E.put(sb7, inputMedia7);
                                    ohaVar.getFileLoader().k0(false, 16777216, sb7, true);
                                    ohaVar.g0(dc7Var8);
                                } else {
                                    inputMedia2 = inputMedia;
                                    dc7Var = dc7Var8;
                                }
                            } else {
                                inputMedia2 = inputMedia;
                                dc7Var = dc7Var8;
                                photoSize = photoSize6;
                            }
                            if (photoSize != null && ahaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (ahaVar2.c instanceof v5e) && (arrayList = ahaVar2.D) != null && size >= 0 && size < arrayList.size() && Boolean.TRUE.equals(ahaVar2.D.get(size))) {
                                g6c g6cVar4 = ahaVar2.j;
                                inputMedia2.flags &= -65;
                                inputMedia2.video_cover = null;
                                i7e i7eVar3 = new i7e();
                                i7eVar3.peer = g8cVar;
                                i7eVar3.media = inputMedia2;
                                ahaVar2 = ahaVar;
                                ohaVar.getConnectionsManager().sendRequest(i7eVar3, new av(ohaVar, g6cVar4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, ahaVar, size, str19));
                                ohaVar = this;
                            } else if (ahaVar2.i == null || ahaVar2.j == null || inputMedia2 == null || inputMedia2.video_cover != null) {
                                ohaVar = this;
                                TLRPC.InputMedia inputMedia8 = inputMedia2;
                                if (ahaVar2.g != null) {
                                    String str20 = pg4.B(4) + "/" + ahaVar2.g.location.volume_id + "_" + ahaVar2.g.location.local_id + ".jpg";
                                    ohaVar.d0(str20, ahaVar2);
                                    ahaVar2.E.put(str20.concat("_o"), str19);
                                    ahaVar2.E.put(dc7Var, str20);
                                    ahaVar2.E.put(str20, inputMedia8);
                                    ohaVar.getFileLoader().k0(false, 16777216, str20, true);
                                    ohaVar.g0(dc7Var);
                                }
                            } else {
                                i7e i7eVar4 = new i7e();
                                i7eVar4.peer = g8cVar;
                                TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                tL_inputMediaUploadedPhoto2.file = ahaVar2.j;
                                i7eVar4.media = tL_inputMediaUploadedPhoto2;
                                ohaVar = this;
                                getConnectionsManager().sendRequest(i7eVar4, new hp0((Object) ohaVar, (Object) inputMedia2, (Object) ahaVar2, (Object) str19, (Object) dc7Var, (byte) 16));
                            }
                        } else {
                            ohaVar.d0(str17, ahaVar2);
                            ahaVar2.E.put(dc7Var8, str17);
                            ahaVar2.E.put(str17, inputMedia);
                            ahaVar2.E.put(str17.concat(str), dc7Var8);
                            TLRPC.PhotoSize photoSize8 = ahaVar2.g;
                            if (photoSize8 != null && photoSize8.location != null) {
                                ahaVar2.E.put(str17.concat("_t"), ahaVar2.g);
                            }
                            TLRPC.PhotoSize photoSize9 = ahaVar2.i;
                            if (photoSize9 != null && photoSize9.location != null) {
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append(pg4.B(4));
                                sb9.append("/");
                                sb9.append(ahaVar2.i.location.volume_id);
                                sb9.append("_");
                                String k2 = mob.k(sb9, ahaVar2.i.location.local_id, ".jpg");
                                ahaVar2.E.put(str17.concat("_ct"), ahaVar2.i);
                                ahaVar2.E.put(k2.concat("_doc"), str17);
                            }
                            ydf ydfVar7 = dc7Var8.r0;
                            if (ydfVar7 == null || !ydfVar7.b()) {
                                ohaVar.getFileLoader().k0(false, 33554432, str17, false);
                            } else {
                                ohaVar.getFileLoader().j0(str17, false, false, I09.size, 33554432, false);
                            }
                            ohaVar.g0(dc7Var8);
                        }
                    } else {
                        String str21 = str17;
                        TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar2.d;
                        ohaVar.d0(str21, ahaVar2);
                        ahaVar2.E.put(dc7Var8, str21);
                        ahaVar2.E.put(str21, tL_messages_sendEncryptedMultiMedia.files.get(size));
                        ahaVar2.E.put(str21.concat(str), dc7Var8);
                        TLRPC.PhotoSize photoSize10 = ahaVar2.g;
                        if (photoSize10 != null && photoSize10.location != null) {
                            ahaVar2.E.put(str21.concat("_t"), ahaVar2.g);
                        }
                        ydf ydfVar8 = dc7Var8.r0;
                        if (ydfVar8 == null || !ydfVar8.b()) {
                            ohaVar.getFileLoader().k0(true, 33554432, str21, false);
                        } else {
                            ohaVar.getFileLoader().j0(str21, true, false, I09.size, 33554432, false);
                        }
                        ohaVar.g0(dc7Var8);
                    }
                }
                g6cVar = null;
                ahaVar2.o = null;
                ahaVar2.g = null;
                ahaVar2.i = null;
            } else {
                String str22 = ahaVar2.l;
                if (str22 != null) {
                    ohaVar.d0(str22, ahaVar2);
                    ahaVar2.E.put(dc7Var8, ahaVar2.l);
                    ahaVar2.E.put(ahaVar2.l, dc7Var8);
                    zt5.z().I(ohaVar.currentAccount, ahaVar2.l, "file");
                    g6cVar = null;
                    ahaVar2.l = null;
                } else {
                    TLMethod tLMethod6 = ahaVar2.c;
                    if (tLMethod6 instanceof v5e) {
                        b6cVar = ((v5e) tLMethod6).multi_media.get(size).media;
                    } else {
                        if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.InputMedia inputMedia9 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                            if (inputMedia9 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                b6cVar = ((TLRPC.TL_inputMediaPaidMedia) inputMedia9).extended_media.get(size);
                            } else {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPoll) {
                                    b6cVar = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia10, ((Integer) ahaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        if (tLMethod6 instanceof wwd) {
                            TLRPC.InputMedia inputMedia11 = ((wwd) tLMethod6).media;
                            if (inputMedia11 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                b6cVar = ((TLRPC.TL_inputMediaPaidMedia) inputMedia11).extended_media.get(size);
                            } else {
                                TLRPC.InputMedia inputMedia12 = ((wwd) tLMethod6).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPoll) {
                                    b6cVar = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia12, ((Integer) ahaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        b6cVar = ((TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar2.d).files.get(size);
                    }
                    pg4.I(ohaVar.currentAccount);
                    String file6 = pg4.L(ahaVar2.g).toString();
                    ohaVar.d0(file6, ahaVar2);
                    ahaVar2.E.put(file6, b6cVar);
                    ahaVar2.E.put(dc7Var8, file6);
                    ohaVar.getFileLoader().k0(ahaVar2.d != null, 16777216, file6, true);
                    ohaVar.g0(dc7Var8);
                    g6cVar = null;
                    ahaVar2.g = null;
                }
            }
            ahaVar2.j = g6cVar;
            ahaVar2.p = false;
            ahaVar2.q = false;
        } else if (!ahaVar2.x.isEmpty()) {
            ohaVar.e0(((dc7) h50.g(1, ahaVar2.x)).k, ahaVar2.G != 0);
        }
        ohaVar.s0(ahaVar2, z);
    }

    public final void M(TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, dc7Var, str, null, false, ahaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final dc7 dc7Var, final String str, final aha ahaVar, final boolean z, final aha ahaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        aha x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof jyd) {
            jyd jydVar = (jyd) tLMethod;
            TLRPC.InputMedia inputMedia = jydVar.answer.input_media;
            if ((inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) || (inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                i7e i7eVar = new i7e();
                i7eVar.peer = jydVar.peer;
                i7eVar.media = jydVar.answer.input_media;
                getConnectionsManager().sendRequest(i7eVar, new aga(this, jydVar, tLMethod, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2));
                return;
            }
            tLMethod2 = tLMethod;
        }
        if (!(tLMethod2 instanceof xzd) && z && (x = x(dc7Var.j1(), dc7.E0(dc7Var.k))) != null) {
            boolean z3 = ahaVar != null ? ahaVar.H : false;
            bha bhaVar = new bha();
            bhaVar.a = tLMethod2;
            bhaVar.b = dc7Var;
            bhaVar.d = str;
            bhaVar.g = ahaVar2;
            bhaVar.h = obj;
            bhaVar.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(bhaVar);
            if (ahaVar == null || (arrayList = ahaVar.b) == null) {
                return;
            }
            x.b.addAll(arrayList);
            return;
        }
        TLRPC.Message message = dc7Var.k;
        e0(message, z2);
        h7b v = h7b.v(this.currentAccount, false);
        ffa ffaVar = new ffa(this, tLMethod2, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2, (byte) 1);
        if (dc7Var.k != null) {
            int j1 = dc7Var.j1();
            if (h7b.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(j1))) {
                v.R.put(Integer.valueOf(j1), ffaVar);
                return;
            }
        }
        if (sr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(dc7Var), new ffa(this, tLMethod, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2, (byte) 2))) {
            if (v74.g(this.currentAccount).a(tLMethod, Collections.singletonList(dc7Var), new ubf() { // from class: bga
                @Override // ubf
                public final void a(Object obj2) {
                    boolean z4 = z2;
                    oha.this.N((TLMethod) obj2, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z4);
                }
            })) {
                message.reqId = getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new aga(this, tLMethod, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2, message), new hv9((Object) this, (Object) message, (byte) 9), (tLMethod instanceof TLRPC.TL_messages_sendMessage ? 128 : 0) | 68);
                if (ahaVar != null) {
                    ahaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final aha ahaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((dc7) arrayList.get(i)).k, z);
        }
        final byte b = 0;
        if (h7b.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) { // from class: ufa
            public final /* synthetic */ oha b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                        break;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                        break;
                }
            }
        })) {
            final byte b2 = 1;
            if (sr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) { // from class: ufa
                public final /* synthetic */ oha b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                            break;
                        default:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                            break;
                    }
                }
            }) && v74.g(this.currentAccount).a(tLMethod, arrayList, new d09(this, arrayList, arrayList2, arrayList3, ahaVar, z))) {
                getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new fo6(this, arrayList3, tLMethod, arrayList, arrayList2, ahaVar, z), (QuickAckDelegate) null, 68);
            }
        }
    }

    public final void P(long j, Uri uri, ArrayList arrayList, e86 e86Var) {
        if (this.H.f(j) != null) {
            e86Var.run(0L);
            return;
        }
        if (gj3.y(j)) {
            long j2 = -j;
            bxb O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new yu((Object) this, (Object) uri, (Object) arrayList, (Object) e86Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new sh7((Object) this, (Object) arrayList, j, (Object) uri, (Object) e86Var, (byte) 14)).start();
    }

    public final void a(b0e b0eVar, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = b0eVar.reply_to;
            if (k9cVar == null) {
                s9c s9cVar = new s9c();
                b0eVar.reply_to = s9cVar;
                s9cVar.monoforum_peer_id = n1;
            } else if (k9cVar instanceof m9c) {
                k9cVar.monoforum_peer_id = n1;
                k9cVar.flags |= 32;
            }
        }
    }

    public final void b(u5e u5eVar, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = u5eVar.reply_to;
            if (k9cVar == null) {
                s9c s9cVar = new s9c();
                u5eVar.reply_to = s9cVar;
                s9cVar.monoforum_peer_id = n1;
            } else if (k9cVar instanceof m9c) {
                k9cVar.monoforum_peer_id = n1;
                k9cVar.flags |= 32;
            }
        }
    }

    public final void b0(dc7 dc7Var, long j, long j2, long j3, ne7 ne7Var) {
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || (messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (message.message == null) {
                    if (gj3.B(j)) {
                        p0(zt6.t(dc7Var), j, true, false, true, 0, 0, null, -1, j2, j3, ne7Var);
                        return;
                    }
                    return;
                }
                d5d d5dVar = messageMedia instanceof TLRPC.TL_messageMediaWebPage ? messageMedia.webpage : null;
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < dc7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = dc7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                mha c = mha.c(dc7Var.k.message, j, dc7Var.C, null, d5dVar, true, arrayList, null, null, true, 0, 0, null, false);
                c.S = j2;
                c.T = j3;
                c.V = ne7Var;
                q0(c);
                return;
            }
            if (gj3.B(j)) {
                TLRPC.Message message2 = dc7Var.k;
                if (message2.peer_id != null) {
                    TLRPC.MessageMedia messageMedia2 = message2.media;
                    if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                        hashMap = new HashMap();
                        hashMap.put("parentObject", "sent_" + dc7Var.k.peer_id.channel_id + "_" + dc7Var.j1() + "_" + dc7.E0(dc7Var.k) + "_" + dc7Var.D + "_" + dc7Var.a2());
                    }
                }
            }
            HashMap hashMap2 = hashMap;
            TLRPC.Message message3 = dc7Var.k;
            TLRPC.MessageMedia messageMedia3 = message3.media;
            TLRPC.Photo photo = messageMedia3.photo;
            if (photo instanceof TLRPC.TL_photo) {
                mha d = mha.d(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, dc7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, dc7Var, null, false, false);
                d.S = j2;
                d.T = j3;
                d.V = ne7Var;
                q0(d);
                return;
            }
            TLRPC.Document document = messageMedia3.document;
            if (document instanceof TLRPC.TL_document) {
                mha g = mha.g((TLRPC.TL_document) document, null, message3.attachPath, j, dc7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, dc7Var, null, false);
                g.S = j2;
                g.T = j3;
                g.V = ne7Var;
                q0(g);
                return;
            }
            if ((messageMedia3 instanceof TLRPC.TL_messageMediaVenue) || (messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                mha e = mha.e(messageMedia3, j, dc7Var.C, null, null, null, true, 0);
                e.S = j2;
                e.T = j3;
                e.V = ne7Var;
                q0(e);
                return;
            }
            if (messageMedia3.phone_number == null) {
                if (gj3.B(j)) {
                    return;
                }
                p0(zt6.t(dc7Var), j, true, false, true, 0, 0, null, -1, j2, j3, ne7Var);
                return;
            }
            TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
            TLRPC.MessageMedia messageMedia4 = dc7Var.k.media;
            tL_userContact_old2.phone = messageMedia4.phone_number;
            tL_userContact_old2.first_name = messageMedia4.first_name;
            tL_userContact_old2.last_name = messageMedia4.last_name;
            tL_userContact_old2.id = messageMedia4.user_id;
            mha b = mha.b(tL_userContact_old2, j, dc7Var.C, null, null, null, true, 0, 0);
            b.T = j3;
            b.V = ne7Var;
            b.S = j2;
            q0(b);
        }
    }

    public final void c(v5e v5eVar, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = v5eVar.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            s9c s9cVar = new s9c();
            v5eVar.reply_to = s9cVar;
            s9cVar.monoforum_peer_id = n1;
            v5eVar.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size == 0 || sparseArray.size() != 0) {
            return;
        }
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new rk7(messagesStorage, (byte) 27));
    }

    public final void d(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = tL_messages_sendMedia.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            s9c s9cVar = new s9c();
            tL_messages_sendMedia.reply_to = s9cVar;
            s9cVar.monoforum_peer_id = n1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void d0(String str, aha ahaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(ahaVar);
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
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dc7 dc7Var;
        char c;
        String str;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        hha hhaVar;
        char c2;
        String str2;
        jha jhaVar;
        ArrayList arrayList2;
        TLRPC.InputMedia inputMedia;
        g6c g6cVar;
        String str3;
        int i8;
        String str4;
        String str5;
        b6c b6cVar;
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
        dc7 dc7Var2;
        ydf ydfVar;
        oha ohaVar = this;
        int i11 = 0;
        boolean z = 1;
        if (i == ex7.Y1) {
            String str7 = (String) objArr[0];
            fha fhaVar = (fha) ohaVar.y.get(str7);
            if (fhaVar != null) {
                fhaVar.a(str7, ((Long) objArr[1]).longValue(), r3.longValue() / ((Long) objArr[2]).longValue());
            }
            jha jhaVar2 = (jha) ohaVar.I.get(str7);
            if (jhaVar2 != null) {
                jhaVar2.a(str7, ((Long) objArr[1]).longValue(), r2.longValue() / ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        String str8 = "_t";
        int i12 = -1;
        if (i != ex7.W1) {
            boolean z2 = true;
            if (i == ex7.X1) {
                String str9 = (String) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                fha fhaVar2 = (fha) ohaVar.y.get(str9);
                if (fhaVar2 != null) {
                    oha ohaVar2 = fhaVar2.q;
                    if (str9.equals(fhaVar2.a)) {
                        ohaVar2.H.l(fhaVar2.j);
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.code = 400;
                        tL_error.text = "IMPORT_UPLOAD_FAILED";
                        ohaVar2.getNotificationCenter().k(ex7.x1, Long.valueOf(fhaVar2.j), new t3e(), tL_error);
                    } else {
                        fhaVar2.c.remove(str9);
                    }
                }
                jha jhaVar3 = (jha) ohaVar.I.get(str9);
                if (jhaVar3 != null && (hhaVar = (hha) jhaVar3.a.remove(str9)) != null) {
                    jhaVar3.d.remove(hhaVar);
                }
                ArrayList arrayList3 = (ArrayList) ohaVar.a.get(str9);
                if (arrayList3 != null) {
                    while (i7 < arrayList3.size()) {
                        aha ahaVar = (aha) arrayList3.get(i7);
                        if (booleanValue) {
                            i7 = ahaVar.d == null ? i7 + 1 : 0;
                            ahaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        } else {
                            if (ahaVar.c == null) {
                            }
                            ahaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        ohaVar.a.remove(str9);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == ex7.c2) {
                dc7 dc7Var3 = (dc7) objArr[0];
                if (dc7Var3.j1() != 0) {
                    ArrayList arrayList4 = (ArrayList) ohaVar.a.get(dc7Var3.k.attachPath);
                    if (arrayList4 != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList4.size()) {
                                break;
                            }
                            aha ahaVar2 = (aha) arrayList4.get(i13);
                            if (ahaVar2.e == 4) {
                                int indexOf = ahaVar2.x.indexOf(dc7Var3);
                                ahaVar2.g = (TLRPC.PhotoSize) ahaVar2.E.get(dc7Var3.k.attachPath + "_t");
                                if (ahaVar2.E.containsKey(dc7Var3.k.attachPath + "_ct")) {
                                    ahaVar2.i = (TLRPC.PhotoSize) ahaVar2.E.get(dc7Var3.k.attachPath + "_ct");
                                }
                                ahaVar2.p = z2;
                                ohaVar.L(ahaVar2, indexOf);
                                arrayList4.remove(i13);
                            } else {
                                if (ahaVar2.m == dc7Var3) {
                                    ahaVar2.o = null;
                                    ohaVar.L(ahaVar2, -1);
                                    arrayList4.remove(i13);
                                    break;
                                }
                                i13++;
                                z2 = true;
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            ohaVar.a.remove(dc7Var3.k.attachPath);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == ex7.d2) {
                dc7 dc7Var4 = (dc7) objArr[0];
                if (dc7Var4.j1() != 0) {
                    String str10 = (String) objArr[1];
                    long longValue = ((Long) objArr[2]).longValue();
                    long longValue2 = ((Long) objArr[3]).longValue();
                    ohaVar.getFileLoader().p(str10, gj3.B(dc7.E0(dc7Var4.k)), longValue, longValue2, (Float) objArr[4]);
                    if (longValue2 == 0 || (arrayList = (ArrayList) ohaVar.a.get(dc7Var4.k.attachPath)) == null) {
                        return;
                    }
                    for (int i14 = 0; i14 < arrayList.size(); i14++) {
                        aha ahaVar3 = (aha) arrayList.get(i14);
                        if (ahaVar3.e == 4) {
                            int i15 = 0;
                            while (true) {
                                if (i15 >= ahaVar3.x.size()) {
                                    break;
                                }
                                dc7 dc7Var5 = (dc7) ahaVar3.x.get(i15);
                                if (dc7Var5 == dc7Var4) {
                                    ahaVar3.m.t0 = true;
                                    dc7Var5.k.params.remove("ve");
                                    TLRPC.Document I0 = ahaVar3.m.I0();
                                    if (I0 != null) {
                                        I0.size = longValue2;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(dc7Var5.k);
                                    if (dc7.r5(dc7Var5.k)) {
                                        i6 = 9;
                                        i5 = 0;
                                    } else if (dc7.o4(dc7Var5.k)) {
                                        i5 = dc7.N1(dc7Var5.k);
                                        i6 = 5;
                                    } else if (dc7Var5.r1) {
                                        i5 = 0;
                                        i6 = 1;
                                    } else {
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    if ((!ahaVar3.I && !ahaVar3.J) || i15 == 0) {
                                        ohaVar.getMessagesStorage().p1(arrayList5, false, true, false, 0, false, i6, i5);
                                    }
                                } else {
                                    i15++;
                                }
                            }
                        } else {
                            dc7 dc7Var6 = ahaVar3.m;
                            if (dc7Var6 == dc7Var4) {
                                dc7Var6.t0 = true;
                                dc7Var6.k.params.remove("ve");
                                TLRPC.Document I02 = ahaVar3.m.I0();
                                if (I02 != null) {
                                    I02.size = longValue2;
                                }
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(ahaVar3.m.k);
                                if (dc7.r5(ahaVar3.m.k)) {
                                    i4 = 9;
                                    i3 = 0;
                                } else {
                                    boolean o4 = dc7.o4(ahaVar3.m.k);
                                    dc7 dc7Var7 = ahaVar3.m;
                                    if (o4) {
                                        i3 = dc7.N1(dc7Var7.k);
                                        i4 = 5;
                                    } else {
                                        i3 = 0;
                                        i4 = dc7Var7.r1 ? 1 : 0;
                                    }
                                }
                                ohaVar.getMessagesStorage().p1(arrayList6, false, true, false, 0, false, i4, i3);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i == ex7.e2) {
                dc7 dc7Var8 = (dc7) objArr[0];
                if (dc7Var8.j1() != 0) {
                    String str11 = (String) objArr[1];
                    ArrayList arrayList7 = (ArrayList) ohaVar.a.get(str11);
                    if (arrayList7 != null) {
                        int i16 = 0;
                        while (i16 < arrayList7.size()) {
                            aha ahaVar4 = (aha) arrayList7.get(i16);
                            if (ahaVar4.e == 4) {
                                for (int i17 = 0; i17 < ahaVar4.z.size(); i17++) {
                                    if (ahaVar4.x.get(i17) == dc7Var8) {
                                        ahaVar4.c();
                                        arrayList7.remove(i16);
                                        i16--;
                                        break;
                                    }
                                }
                                i16++;
                            } else if (ahaVar4.m == dc7Var8) {
                                ahaVar4.c();
                                arrayList7.remove(i16);
                                i16--;
                                break;
                                i16++;
                            } else {
                                i16++;
                            }
                        }
                        if (arrayList7.isEmpty()) {
                            ohaVar.a.remove(str11);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != ex7.T1) {
                if (i == ex7.a2) {
                    ArrayList arrayList8 = (ArrayList) ohaVar.a.remove((String) objArr[0]);
                    if (arrayList8 != null) {
                        for (int i18 = 0; i18 < arrayList8.size(); i18++) {
                            ohaVar.L((aha) arrayList8.get(i18), -1);
                        }
                        return;
                    }
                    return;
                }
                if (i == ex7.U1 || i == ex7.b2) {
                    String str12 = (String) objArr[0];
                    ArrayList arrayList9 = (ArrayList) ohaVar.a.get(str12);
                    if (arrayList9 != null) {
                        for (int i19 = 0; i19 < arrayList9.size(); i19++) {
                            ((aha) arrayList9.get(i19)).c();
                        }
                        ohaVar.a.remove(str12);
                        return;
                    }
                    return;
                }
                return;
            }
            String str13 = (String) objArr[0];
            ArrayList arrayList10 = (ArrayList) ohaVar.a.get(str13);
            if (arrayList10 != null) {
                int i20 = 0;
                while (i20 < arrayList10.size()) {
                    aha ahaVar5 = (aha) arrayList10.get(i20);
                    byte b = ahaVar5.e;
                    if (b == 0) {
                        dc7Var = ahaVar5.m;
                    } else {
                        if (b == 2) {
                            dc7Var = ahaVar5.m;
                        } else if (b == 4) {
                            dc7 dc7Var9 = (dc7) ahaVar5.E.get(str13);
                            dc7Var = dc7Var9;
                        } else {
                            dc7Var = null;
                            c = 65535;
                            if (c == 0) {
                                str = str13;
                                Utilities.e.b(new rm7(this, new File(pg4.B(4), Utilities.a(str13) + "." + zt5.x(str13, "file")), dc7Var, ahaVar5, str13, (byte) 26));
                            } else {
                                str = str13;
                                if (c == 1) {
                                    ohaVar = this;
                                    Utilities.e.b(new pz8((Object) this, (Object) ahaVar5, (Object) new File(pg4.B(4), Utilities.a(str) + ".gif"), (Object) dc7Var, (byte) 16));
                                    i20++;
                                    str13 = str;
                                }
                            }
                            ohaVar = this;
                            i20++;
                            str13 = str;
                        }
                        c = 1;
                        if (c == 0) {
                        }
                        ohaVar = this;
                        i20++;
                        str13 = str;
                    }
                    c = 0;
                    if (c == 0) {
                    }
                    ohaVar = this;
                    i20++;
                    str13 = str;
                }
                ohaVar.a.remove(str13);
                return;
            }
            return;
        }
        String str14 = (String) objArr[0];
        g6c g6cVar2 = (g6c) objArr[1];
        b6c b6cVar2 = (b6c) objArr[2];
        fha fhaVar3 = (fha) ohaVar.y.get(str14);
        if (fhaVar3 != null) {
            if (!str14.equals(fhaVar3.a)) {
                c2 = 5;
                str2 = "_ct";
                fhaVar3.a(str14, ((Long) objArr[5]).longValue(), 1.0f);
                h7e h7eVar = new h7e();
                h7eVar.peer = fhaVar3.g;
                h7eVar.import_id = fhaVar3.k;
                h7eVar.file_name = new File(str14).getName();
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                int lastIndexOf = h7eVar.file_name.lastIndexOf(46);
                String lowerCase = lastIndexOf != -1 ? h7eVar.file_name.substring(lastIndexOf + 1).toLowerCase() : "txt";
                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                if (mimeTypeFromExtension == null) {
                    mimeTypeFromExtension = "opus".equals(lowerCase) ? "audio/opus" : "webp".equals(lowerCase) ? "image/webp" : "text/plain";
                }
                if (mimeTypeFromExtension.equals("image/jpg") || mimeTypeFromExtension.equals("image/jpeg")) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = g6cVar2;
                    h7eVar.media = tL_inputMediaUploadedPhoto;
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = g6cVar2;
                    tL_inputMediaUploadedDocument.mime_type = mimeTypeFromExtension;
                    h7eVar.media = tL_inputMediaUploadedDocument;
                }
                fhaVar3.q.getConnectionsManager().sendRequest(h7eVar, new dha(fhaVar3, str14), 2);
                jhaVar = (jha) ohaVar.I.get(str14);
                if (jhaVar != null) {
                    jhaVar.a(str14, ((Long) objArr[c2]).longValue(), 1.0f);
                    hha hhaVar2 = (hha) jhaVar.a.get(str14);
                    if (hhaVar2 != null) {
                        hhaVar2.a(jhaVar.o.currentAccount, g6cVar2, new t8a((Object) jhaVar, (Object) str14, (byte) 8));
                    }
                }
                arrayList2 = (ArrayList) ohaVar.a.get(str14);
                if (arrayList2 == null) {
                    int i21 = 0;
                    while (i21 < arrayList2.size()) {
                        aha ahaVar6 = (aha) arrayList2.get(i21);
                        TLMethod tLMethod = ahaVar6.c;
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                HashMap hashMap3 = ahaVar6.E;
                                inputMedia = hashMap3 == null ? ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.get(i11) : (TLRPC.InputMedia) hashMap3.get(str14);
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaPoll) {
                                HashMap hashMap4 = ahaVar6.E;
                                inputMedia = hashMap4 == null ? mr8.d((TLRPC.TL_inputMediaPoll) inputMedia) : (TLRPC.InputMedia) hashMap4.get(str14);
                            }
                        } else if (tLMethod instanceof wwd) {
                            inputMedia = ((wwd) tLMethod).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                HashMap hashMap5 = ahaVar6.E;
                                inputMedia = hashMap5 == null ? ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.get(i11) : (TLRPC.InputMedia) hashMap5.get(str14);
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaPoll) {
                                HashMap hashMap6 = ahaVar6.E;
                                inputMedia = hashMap6 == null ? mr8.d((TLRPC.TL_inputMediaPoll) inputMedia) : (TLRPC.InputMedia) hashMap6.get(str14);
                            }
                        } else {
                            inputMedia = tLMethod instanceof xzd ? ((xzd) tLMethod).media : tLMethod instanceof v5e ? (TLRPC.InputMedia) ahaVar6.E.get(str14) : tLMethod instanceof jyd ? ((jyd) tLMethod).answer.input_media : null;
                        }
                        if (g6cVar2 == null || inputMedia == null) {
                            g6cVar = g6cVar2;
                            str3 = str8;
                            i8 = i11;
                            str4 = str2;
                            str5 = str14;
                            b6c b6cVar3 = b6cVar2;
                            if (b6cVar3 == null || (tLObject = ahaVar6.d) == null) {
                                b6cVar = b6cVar3;
                            } else {
                                if (ahaVar6.e == 4) {
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) tLObject;
                                    b6c b6cVar4 = (b6c) ahaVar6.E.get(str5);
                                    int indexOf2 = tL_messages_sendEncryptedMultiMedia.files.indexOf(b6cVar4);
                                    if (indexOf2 >= 0) {
                                        tL_messages_sendEncryptedMultiMedia.files.set(indexOf2, b6cVar3);
                                        i9 = z;
                                        if (b6cVar4.id == 1) {
                                            ahaVar6.g = (TLRPC.PhotoSize) ahaVar6.E.get(str5 + str3);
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
                                    if (ahaVar6.e == 4) {
                                        ohaVar.z0(ahaVar6, null, b6cVar3, str5);
                                    } else {
                                        t7a secretChatHelper = ohaVar.getSecretChatHelper();
                                        dc7 dc7Var10 = ahaVar6.m;
                                        secretChatHelper.j(tL_decryptedMessage, dc7Var10.k, ahaVar6.n, b6cVar3, ahaVar6.f, dc7Var10);
                                        b6cVar = b6cVar3;
                                        arrayList2.remove(i21);
                                        i21--;
                                        i21 += i9;
                                        str8 = str3;
                                        z = i9;
                                        str2 = str4;
                                        g6cVar2 = g6cVar;
                                        str14 = str5;
                                        i11 = i8;
                                        b6cVar2 = b6cVar;
                                        i12 = -1;
                                    }
                                }
                                b6cVar = b6cVar3;
                                arrayList2.remove(i21);
                                i21--;
                                i21 += i9;
                                str8 = str3;
                                z = i9;
                                str2 = str4;
                                g6cVar2 = g6cVar;
                                str14 = str5;
                                i11 = i8;
                                b6cVar2 = b6cVar;
                                i12 = -1;
                            }
                        } else {
                            byte b2 = ahaVar6.e;
                            if (b2 == 0) {
                                inputMedia.file = g6cVar2;
                                i8 = i11;
                                str6 = str8;
                                g6cVar = g6cVar2;
                                b6cVar = b6cVar2;
                                str5 = str14;
                                ohaVar.N(ahaVar6.c, ahaVar6.m, ahaVar6.f, ahaVar6, true, null, ahaVar6.K, null, ahaVar6.H);
                            } else {
                                g6cVar = g6cVar2;
                                str6 = str8;
                                int i22 = i12;
                                i8 = i11;
                                b6cVar = b6cVar2;
                                str5 = str14;
                                if (b2 == z) {
                                    if (inputMedia.file == null && ((photoSize4 = ahaVar6.i) == null || ahaVar6.p)) {
                                        inputMedia.file = g6cVar;
                                        if (ahaVar6.j == null && photoSize4 != null) {
                                            ohaVar.L(ahaVar6, i22);
                                        } else if (inputMedia.thumb != null || (photoSize5 = ahaVar6.g) == null || photoSize5.location == null || !((dc7Var2 = ahaVar6.m) == null || (ydfVar = dc7Var2.r0) == null || !ydfVar.O)) {
                                            ohaVar.M(ahaVar6.c, ahaVar6.m, ahaVar6.f, null, ahaVar6.K, null, ahaVar6.H);
                                        } else {
                                            ohaVar.L(ahaVar6, i22);
                                        }
                                    } else if (ahaVar6.j != null || ahaVar6.i == null) {
                                        inputMedia.thumb = g6cVar;
                                        inputMedia.flags |= 4;
                                        ohaVar.M(ahaVar6.c, ahaVar6.m, ahaVar6.f, null, ahaVar6.K, null, ahaVar6.H);
                                    } else {
                                        ahaVar6.j = g6cVar;
                                        ahaVar6.q = z;
                                        ohaVar.L(ahaVar6, i22);
                                    }
                                } else if (b2 == 2) {
                                    if (inputMedia.file == null) {
                                        inputMedia.file = g6cVar;
                                        if (inputMedia.thumb != null || (photoSize3 = ahaVar6.g) == null || photoSize3.location == null) {
                                            ohaVar.M(ahaVar6.c, ahaVar6.m, ahaVar6.f, null, ahaVar6.K, null, ahaVar6.H);
                                            ohaVar = this;
                                        } else {
                                            ohaVar.L(ahaVar6, i22);
                                        }
                                    } else {
                                        inputMedia.thumb = g6cVar;
                                        inputMedia.flags |= 4;
                                        ohaVar = this;
                                        ohaVar.M(ahaVar6.c, ahaVar6.m, ahaVar6.f, null, ahaVar6.K, null, ahaVar6.H);
                                    }
                                } else if (b2 == 3) {
                                    inputMedia.file = g6cVar;
                                    ohaVar = this;
                                    ohaVar.M(ahaVar6.c, ahaVar6.m, ahaVar6.f, null, ahaVar6.K, null, ahaVar6.H);
                                } else {
                                    ohaVar = this;
                                    if (b2 == 4) {
                                        if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                                            str4 = str2;
                                            str3 = str6;
                                            if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                                HashMap hashMap7 = ahaVar6.E;
                                                if (hashMap7 != null) {
                                                    if (hashMap7.containsKey(str5 + "_doc")) {
                                                        i10 = z;
                                                        String str15 = i10 == 0 ? (String) ahaVar6.E.get(str5 + "_doc") : str5;
                                                        dc7 dc7Var11 = (dc7) ahaVar6.E.get(str15 + "_i");
                                                        hashMap = ahaVar6.E;
                                                        if (hashMap != null) {
                                                            if (hashMap.containsKey(str15 + str3)) {
                                                                ahaVar6.g = (TLRPC.PhotoSize) ahaVar6.E.get(str15 + str3);
                                                            }
                                                        }
                                                        hashMap2 = ahaVar6.E;
                                                        if (hashMap2 != null) {
                                                            if (hashMap2.containsKey(str15 + str4)) {
                                                                ahaVar6.i = (TLRPC.PhotoSize) ahaVar6.E.get(str15 + str4);
                                                            }
                                                        }
                                                        int indexOf3 = ahaVar6.x.indexOf(dc7Var11);
                                                        if (i10 == 0 && ahaVar6.j == null && ahaVar6.i != null) {
                                                            ahaVar6.j = g6cVar;
                                                            ahaVar6.q = z;
                                                            ohaVar.L(ahaVar6, indexOf3);
                                                        } else if (ahaVar6.g == null && inputMedia.thumb == null) {
                                                            inputMedia.thumb = g6cVar;
                                                            inputMedia.flags |= 4;
                                                            ohaVar.z0(ahaVar6, inputMedia, null, (String) ahaVar6.E.get(str5 + "_o"));
                                                        } else {
                                                            inputMedia.file = g6cVar;
                                                            ohaVar.z0(ahaVar6, inputMedia, null, str5);
                                                        }
                                                    }
                                                }
                                                i10 = i8;
                                                if (i10 == 0) {
                                                }
                                                dc7 dc7Var112 = (dc7) ahaVar6.E.get(str15 + "_i");
                                                hashMap = ahaVar6.E;
                                                if (hashMap != null) {
                                                }
                                                hashMap2 = ahaVar6.E;
                                                if (hashMap2 != null) {
                                                }
                                                int indexOf32 = ahaVar6.x.indexOf(dc7Var112);
                                                if (i10 == 0) {
                                                }
                                                if (ahaVar6.g == null) {
                                                }
                                                inputMedia.file = g6cVar;
                                                ohaVar.z0(ahaVar6, inputMedia, null, str5);
                                            } else {
                                                inputMedia.file = g6cVar;
                                                ohaVar.z0(ahaVar6, inputMedia, null, str5);
                                            }
                                        } else if (inputMedia.file == null) {
                                            inputMedia.file = g6cVar;
                                            int indexOf4 = ahaVar6.x.indexOf((dc7) ahaVar6.E.get(str5 + "_i"));
                                            HashMap hashMap8 = ahaVar6.E;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(str5);
                                            str3 = str6;
                                            sb.append(str3);
                                            if (hashMap8.containsKey(sb.toString())) {
                                                ahaVar6.g = (TLRPC.PhotoSize) ahaVar6.E.get(str5 + str3);
                                            }
                                            HashMap hashMap9 = ahaVar6.E;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str5);
                                            str4 = str2;
                                            sb2.append(str4);
                                            if (hashMap9.containsKey(sb2.toString())) {
                                                ahaVar6.i = (TLRPC.PhotoSize) ahaVar6.E.get(str5 + str4);
                                            }
                                            if (inputMedia.video_cover == null && (photoSize2 = ahaVar6.i) != null && photoSize2.location != null) {
                                                ahaVar6.q = z;
                                                ohaVar.L(ahaVar6, indexOf4);
                                            } else if (inputMedia.thumb != null || (photoSize = ahaVar6.g) == null || photoSize.location == null) {
                                                ohaVar.z0(ahaVar6, inputMedia, null, str5);
                                            } else {
                                                ahaVar6.p = z;
                                                ohaVar.L(ahaVar6, indexOf4);
                                            }
                                        } else {
                                            str4 = str2;
                                            str3 = str6;
                                            String str16 = (String) ahaVar6.E.get(str5 + "_doc");
                                            dc7 dc7Var12 = (dc7) ahaVar6.E.get(str16 + "_i");
                                            if (ahaVar6.E.containsKey(str16 + str3)) {
                                                ahaVar6.g = (TLRPC.PhotoSize) ahaVar6.E.get(str16 + str3);
                                            }
                                            if (ahaVar6.E.containsKey(str16 + str4)) {
                                                ahaVar6.i = (TLRPC.PhotoSize) ahaVar6.E.get(str16 + str4);
                                            }
                                            int indexOf5 = ahaVar6.x.indexOf(dc7Var12);
                                            if (ahaVar6.j != null || ahaVar6.i == null) {
                                                inputMedia.thumb = g6cVar;
                                                inputMedia.flags |= 4;
                                                ohaVar.z0(ahaVar6, inputMedia, null, (String) ahaVar6.E.get(str5 + "_o"));
                                            } else {
                                                ahaVar6.j = g6cVar;
                                                ahaVar6.q = z;
                                                ohaVar.L(ahaVar6, indexOf5);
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
                        g6cVar2 = g6cVar;
                        str14 = str5;
                        i11 = i8;
                        b6cVar2 = b6cVar;
                        i12 = -1;
                    }
                    String str17 = str14;
                    if (arrayList2.isEmpty()) {
                        ohaVar.a.remove(str17);
                        return;
                    }
                    return;
                }
                return;
            }
            t3e t3eVar = new t3e();
            t3eVar.file = g6cVar2;
            t3eVar.media_count = fhaVar3.b.size();
            t3eVar.peer = fhaVar3.g;
            fhaVar3.q.getConnectionsManager().sendRequest(t3eVar, new cha(fhaVar3, t3eVar), 2);
        }
        c2 = 5;
        str2 = "_ct";
        jhaVar = (jha) ohaVar.I.get(str14);
        if (jhaVar != null) {
        }
        arrayList2 = (ArrayList) ohaVar.a.get(str14);
        if (arrayList2 == null) {
        }
    }

    public final void e(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = tL_messages_sendMessage.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            s9c s9cVar = new s9c();
            tL_messages_sendMessage.reply_to = s9cVar;
            s9cVar.monoforum_peer_id = n1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            nm.h3(new sfa(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(dc7 dc7Var) {
        int i;
        ArrayList t = zt6.t(dc7Var);
        if (dc7Var != null && dc7Var.D == 29) {
            Iterator it = this.a.entrySet().iterator();
            aha ahaVar = null;
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
                for (0; i < arrayList.size(); i + 1) {
                    aha ahaVar2 = (aha) arrayList.get(i);
                    if (ahaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= ahaVar2.x.size()) {
                                break;
                            }
                            if (((dc7) ahaVar2.x.get(i2)).j1() == dc7Var.j1()) {
                                ahaVar = ahaVar2;
                                break;
                            }
                            i2++;
                        }
                    }
                    i = ahaVar == null ? i + 1 : 0;
                }
            }
            if (ahaVar != null) {
                t.clear();
                t.addAll(ahaVar.x);
            }
        }
        g(t);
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
            if (z || z2 || dc7.q3(message)) {
                return;
            }
            long E0 = dc7.E0(message);
            sp6 sp6Var = this.f;
            sp6Var.k(E0, Integer.valueOf(((Integer) sp6Var.g(E0, 0)).intValue() + 1));
            getNotificationCenter().k(ex7.p1, new Object[0]);
        }
    }

    public final void g(ArrayList arrayList) {
        HashMap hashMap;
        int i;
        int i2;
        int i3;
        long j;
        dc7 dc7Var;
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
            dc7 dc7Var2 = (dc7) arrayList.get(i7);
            int i8 = dc7Var2.r1 ? 1 : i5;
            long E0 = dc7.E0(dc7Var2.k);
            arrayList4.add(Integer.valueOf(dc7Var2.j1()));
            if (dc7.o4(dc7Var2.k)) {
                i6 = dc7.N1(dc7Var2.k);
            }
            TLRPC.Message h0 = h0(dc7Var2.j1(), dc7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            h7b v = h7b.v(this.currentAccount, z);
            c7b c7bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (c7bVar == null || c7bVar.b != dc7.E0(dc7Var2.k)) {
                i3 = i7;
                j = E0;
            } else {
                c7b c7bVar2 = v.N;
                int j1 = dc7Var2.j1();
                b7b b7bVar = c7bVar2.p;
                i41 i41Var = c7bVar2.d;
                i3 = i7;
                HashSet hashSet = c7bVar2.k;
                j = E0;
                if (!c7bVar2.n && !c7bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            dc7Var = null;
                            break;
                        }
                        dc7Var = (dc7) it.next();
                        Iterator it2 = it;
                        if (dc7Var.j1() == j1) {
                            hashSet.remove(dc7Var);
                            break;
                        }
                        it = it2;
                    }
                    if (hashSet.isEmpty()) {
                        c7bVar2.n = true;
                        c7bVar2.c.b();
                        v.N = null;
                    } else {
                        c7bVar2.g--;
                        if (dc7Var != null && (message = dc7Var.k) != null) {
                            c7bVar2.h -= message.paid_message_stars;
                        }
                        g7b g7bVar = c7bVar2.f;
                        if (g7bVar != null) {
                            g7bVar.b = 3000L;
                            nm.r(b7bVar);
                            nm.i3(b7bVar, 3000L);
                        }
                        vo voVar = i41Var.b;
                        int i9 = c7bVar2.g;
                        if (i9 == 1) {
                            G = fj6.M0(2131747235, null);
                            i4 = 0;
                        } else {
                            i4 = 0;
                            G = fj6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        voVar.setText(G);
                        i41Var.c.setText(nm.X2(fj6.H(',', "PaidMessageSentSubtitle", Math.max(i4, (int) c7bVar2.h))));
                        i41Var.a.d();
                    }
                }
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        aha ahaVar = (aha) arrayList6.get(i10);
                        if (ahaVar.e == 4) {
                            dc7 dc7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= ahaVar.x.size()) {
                                    i11 = -1;
                                    break;
                                }
                                dc7Var3 = (dc7) ahaVar.x.get(i11);
                                if (dc7Var3.j1() == dc7Var2.j1()) {
                                    i0(dc7Var2.j1(), dc7Var2.r1);
                                    break;
                                }
                                i11++;
                            }
                            if (i11 >= 0) {
                                ahaVar.x.remove(i11);
                                ahaVar.z.remove(i11);
                                ahaVar.B.remove(i11);
                                if (!ahaVar.y.isEmpty()) {
                                    ahaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = ahaVar.c;
                                if (tLMethod instanceof v5e) {
                                    ((v5e) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                mr8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) ahaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof wwd) {
                                        TLRPC.InputMedia inputMedia3 = ((wwd) tLMethod).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((wwd) tLMethod).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                mr8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) ahaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(dc7Var2);
                                String str = (String) ahaVar.E.get(dc7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (ahaVar.x.isEmpty()) {
                                    ahaVar.d();
                                } else {
                                    if (ahaVar.G == dc7Var2.j1()) {
                                        dc7 dc7Var4 = (dc7) h50.g(1, ahaVar.x);
                                        ahaVar.G = dc7Var4.j1();
                                        dc7Var4.k.params.put("final", "1");
                                        kfd kfdVar = new kfd();
                                        kfdVar.messages.add(dc7Var4.k);
                                        getMessagesStorage().n1(-2, 0, i8, ahaVar.a, 0L, kfdVar, false);
                                    }
                                    if (!arrayList3.contains(ahaVar)) {
                                        arrayList3.add(ahaVar);
                                    }
                                }
                            }
                        } else if (ahaVar.m.j1() == dc7Var2.j1()) {
                            i0(dc7Var2.j1(), dc7Var2.r1);
                            arrayList6.remove(i10);
                            ahaVar.d();
                            MediaController.x().c(ahaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (ahaVar.d != null) {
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
                zt5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((aha) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((dc7) arrayList.get(0)).m3() && ((dc7) arrayList.get(0)).D1 != null) {
            k0((dc7) arrayList.get(0));
            return;
        }
        if (arrayList.size() == 1 && ((dc7) arrayList.get(0)).m3() && ((dc7) arrayList.get(0)).g4()) {
            return;
        }
        if (!arrayList.isEmpty() && dc7.r5(((dc7) arrayList.get(0)).k)) {
            i2 = 9;
        } else {
            if (arrayList.isEmpty() || !dc7.o4(((dc7) arrayList.get(0)).k)) {
                i = i5 != 0 ? 1 : 0;
                getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
            }
            i2 = 5;
        }
        i = i2;
        getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
    }

    public final void g0(dc7 dc7Var) {
        if (dc7Var == null || dc7Var.j1() > 0 || dc7Var.r1) {
            return;
        }
        TLRPC.Message message = dc7Var.k;
        int i = message.id;
        SparseArray sparseArray = this.e;
        boolean z = sparseArray.indexOfKey(i) >= 0;
        sparseArray.put(message.id, message);
        if (z || dc7.q3(message)) {
            return;
        }
        long E0 = dc7.E0(message);
        sp6 sp6Var = this.h;
        sp6Var.k(E0, Integer.valueOf(((Integer) sp6Var.g(E0, 0)).intValue() + 1));
        getNotificationCenter().k(ex7.p1, new Object[0]);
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
                long E0 = dc7.E0(message2);
                sp6 sp6Var = this.f;
                Integer num = (Integer) sp6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        sp6Var.l(E0);
                    } else {
                        sp6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(ex7.p1, new Object[0]);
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
            long E0 = dc7.E0(message);
            sp6 sp6Var = this.h;
            Integer num = (Integer) sp6Var.f(E0);
            if (num != null) {
                int intValue = num.intValue() - 1;
                if (intValue <= 0) {
                    sp6Var.l(E0);
                } else {
                    sp6Var.k(E0, Integer.valueOf(intValue));
                }
                getNotificationCenter().k(ex7.p1, new Object[0]);
            }
        }
    }

    public final boolean j0(long j, dc7 dc7Var, boolean z) {
        if (dc7Var.j1() < 0) {
            TLRPC.Message message = dc7Var.k;
            aec aecVar = message.action;
            if (!(aecVar instanceof mfc)) {
                boolean z2 = aecVar instanceof TLRPC.TL_messageEncryptedAction;
                int i = ex7.r;
                if (z2) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (dc7.E0(message) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().S0(dc7Var.r1 ? 1 : 0, dc7Var.k);
                        dc7Var.k.send_state = 2;
                        getNotificationCenter().k(ex7.L, Integer.valueOf(dc7Var.j1()));
                        c0(dc7Var.j1());
                        return false;
                    }
                    TLRPC.Message message2 = dc7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = dc7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(c1, dc7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(c1, null, dc7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(c1, dc7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(c1, dc7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(c1, null, dc7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                        t7a secretChatHelper = getSecretChatHelper();
                        TLRPC.Message message3 = dc7Var.k;
                        secretChatHelper.getClass();
                        if (c1 instanceof TLRPC.TL_encryptedChat) {
                            TLRPC.DecryptedMessage tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                            if (message3 != null) {
                                tL_decryptedMessageService.action = message3.action.encryptedAction;
                            } else {
                                TLRPC.DecryptedMessageAction tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                message3 = secretChatHelper.d(c1, tL_decryptedMessageActionScreenshotMessages);
                                dc7 dc7Var2 = new dc7(secretChatHelper.currentAccount, message3, false, false);
                                dc7Var2.k.send_state = 1;
                                dc7Var2.Y1 = true;
                                secretChatHelper.getMessagesController().E5(0, message3.dialog_id, zt6.t(dc7Var2));
                                secretChatHelper.getNotificationCenter().k(i, new Object[0]);
                            }
                            TLRPC.Message message4 = message3;
                            tL_decryptedMessageService.random_id = message4.random_id;
                            secretChatHelper.j(tL_decryptedMessageService, message4, c1, null, null, null);
                            return true;
                        }
                    } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                            getSecretChatHelper().y(c1, 0, 0, dc7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                            getSecretChatHelper().s(c1, dc7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                            getSecretChatHelper().p(c1, dc7Var.k, 0L);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                            getSecretChatHelper().x(c1, dc7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                            getSecretChatHelper().q(c1, dc7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                            getSecretChatHelper().v(c1, dc7Var.k);
                        }
                    }
                    return true;
                }
                if (aecVar instanceof mgc) {
                    k2d b2 = getMessagesController().b2(Long.valueOf(dc7.E0(dc7Var.k)));
                    int S1 = dc7Var.S1();
                    TLRPC.Message message5 = dc7Var.k;
                    if (b2 != null && S1 != 0 && b2.id != getUserConfig().e()) {
                        a6e a6eVar = new a6e();
                        q8c q8cVar = new q8c();
                        a6eVar.peer = q8cVar;
                        q8cVar.access_hash = b2.access_hash;
                        q8cVar.user_id = b2.id;
                        if (message5 != null) {
                            m9c m9cVar = new m9c();
                            m9cVar.reply_to_msg_id = S1;
                            a6eVar.reply_to = m9cVar;
                            a6eVar.random_id = message5.random_id;
                        } else {
                            message5 = new TLRPC.TL_messageService();
                            message5.random_id = D();
                            message5.dialog_id = b2.id;
                            message5.unread = true;
                            message5.out = true;
                            int i2 = getUserConfig().i();
                            message5.id = i2;
                            message5.local_id = i2;
                            llc llcVar = new llc();
                            message5.from_id = llcVar;
                            llcVar.user_id = getUserConfig().e();
                            message5.flags |= ex7.m4;
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            message5.reply_to = tL_messageReplyHeader;
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = S1;
                            llc llcVar2 = new llc();
                            message5.peer_id = llcVar2;
                            llcVar2.user_id = b2.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new mgc();
                            getUserConfig().u(false);
                        }
                        a6eVar.random_id = message5.random_id;
                        dc7 dc7Var3 = new dc7(this.currentAccount, message5, false, true);
                        dc7Var3.k.send_state = 1;
                        dc7Var3.Y1 = true;
                        getMessagesController().E5(0, message5.dialog_id, zt6.t(dc7Var3));
                        getNotificationCenter().k(i, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(a6eVar, dc7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(dc7Var.j1(), dc7Var);
                }
                long E0 = dc7.E0(dc7Var.k);
                TLRPC.Message message6 = dc7Var.k;
                mha d = mha.d(null, null, null, null, null, null, null, null, null, null, E0, message6.attachPath, null, null, null, true, dc7Var, null, message6.reply_markup, message6.params, !message6.silent, dc7Var.r1 ? message6.date : 0, 0, 0, null, null, false, false);
                TLRPC.Message message7 = dc7Var.k;
                if (message7 != null) {
                    h9c h9cVar = message7.quick_reply_shortcut;
                    if (h9cVar instanceof i9c) {
                        d.O = ((i9c) h9cVar).shortcut;
                    }
                    d.P = dc7.N1(message7);
                    message7 = dc7Var.k;
                    d.S = message7.paid_message_stars;
                }
                d.Z = message7 != null ? message7.ephemeralReceiverBotId : 0L;
                d.S = j;
                q0(d);
                return true;
            }
            if (z) {
                k(dc7Var, null, false);
            }
        } else if (dc7Var.m3()) {
            s(dc7Var, null, null, null, null, null, null, null, true, dc7Var.E2(), dc7Var);
            return false;
        }
        return false;
    }

    public final void k(dc7 dc7Var, y1d y1dVar, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<rvc> arrayList;
        if (dc7Var == null) {
            return;
        }
        long E0 = dc7.E0(dc7Var.k);
        long j = dc7Var.k.random_id;
        byte b = 2;
        if (y1dVar != null) {
            ArrayList<rvc> arrayList2 = y1dVar.updates;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = 0;
                    break;
                }
                rvc rvcVar = arrayList2.get(i2);
                i2++;
                rvc rvcVar2 = rvcVar;
                if (rvcVar2 instanceof nyc) {
                    nyc nycVar = (nyc) rvcVar2;
                    arrayList = arrayList2;
                    if (nycVar.random_id == j) {
                        i = nycVar.id;
                        break;
                    }
                } else {
                    arrayList = arrayList2;
                }
                arrayList2 = arrayList;
            }
            for (int i3 = 0; i3 < y1dVar.updates.size(); i3++) {
                rvc rvcVar3 = y1dVar.updates.get(i3);
                if (rvcVar3 instanceof zyc) {
                    zyc zycVar = (zyc) rvcVar3;
                    message2 = zycVar.message;
                    if ((message2.action instanceof mfc) && message2.out && gj3.n(message2.peer_id) == E0 && (i == 0 || message2.id == i)) {
                        y1dVar.updates.remove(i3);
                        Utilities.d.b(new gfa(this, zycVar, b));
                        break;
                    }
                }
            }
            message2 = null;
            if (message2 != null) {
                for (int size2 = y1dVar.updates.size() - 1; size2 >= 0; size2--) {
                    rvc rvcVar4 = y1dVar.updates.get(size2);
                    if ((rvcVar4 instanceof nyc) && ((nyc) rvcVar4).random_id == j) {
                        y1dVar.updates.remove(size2);
                    }
                }
            }
            message = message2;
        } else {
            i = 0;
            message = null;
        }
        int i4 = dc7Var.k.local_id;
        if (i4 >= 0) {
            i4 = dc7Var.j1();
        }
        int i5 = i4;
        if (message != null) {
            message.dialog_id = E0;
            message.local_id = 0;
            message.send_state = 0;
            Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
            if (num == null) {
                num = Integer.valueOf(getMessagesStorage().W(E0, true));
                getMessagesController().V.put(Long.valueOf(E0), num);
            }
            message.unread = num.intValue() < message.id;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(message);
            getMessagesStorage().a.b(new uh7(this, j, E0, i5, message, arrayList3, dc7Var));
            return;
        }
        if (dc7Var.j1() > 0) {
            c0(i5);
            h0(i5, false);
            return;
        }
        if (z || i != 0) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new hh7(messagesStorage, j, E0, Integer.valueOf(i5), i5, dc7Var.k.date));
            dc7Var.k.send_state = 0;
            dc7Var.M1 = true;
            getNotificationCenter().k(ex7.I, Integer.valueOf(i5));
        } else {
            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
            tL_messageService.id = i5;
            tL_messageService.dialog_id = E0;
            getMessagesStorage().S0(0, tL_messageService);
            dc7Var.k.send_state = 2;
            dc7Var.M1 = true;
            getNotificationCenter().k(ex7.L, Integer.valueOf(i5));
        }
        c0(i5);
        h0(i5, false);
    }

    public final void k0(dc7 dc7Var) {
        dc7Var.q1 = true;
        TLRPC.Message message = dc7Var.k;
        message.media = dc7Var.D1;
        message.message = dc7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = dc7Var.F1;
        message.entities = arrayList;
        message.attachPath = dc7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        dc7Var.D1 = null;
        dc7Var.C1 = null;
        dc7Var.F1 = null;
        dc7Var.G1 = null;
        dc7Var.r0 = null;
        dc7Var.D = -1;
        dc7Var.b6();
        dc7Var.z = null;
        if (dc7Var.D != 0) {
            dc7Var.l0();
        } else {
            dc7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(dc7Var.k);
        getMessagesStorage().p1(arrayList2, false, true, false, 0, false, dc7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(ex7.o0, Long.valueOf(dc7.E0(dc7Var.k)), zt6.t(dc7Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(boolean z, dc7 dc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, p5c p5cVar, TwoStepVerificationActivity twoStepVerificationActivity, yv1 yv1Var) {
        boolean z2;
        int i;
        List list;
        if (dc7Var == null || keyboardButtonProto == null || yv1Var == null) {
            return;
        }
        if (hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            i = 3;
        } else {
            if (!hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                z2 = z;
                i = hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) ? 2 : 0;
                String str = dc7.E0(dc7Var.k) + "_" + dc7Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
                this.r.put(str, Boolean.TRUE);
                String str2 = dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
                HashMap hashMap = this.s;
                list = (List) hashMap.get(str2);
                if (list == null) {
                    String str3 = dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
                    ArrayList arrayList = new ArrayList();
                    hashMap.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(str);
                TLObject[] tLObjectArr = new TLObject[1];
                aga agaVar = new aga(this, str, list, z2, dc7Var, keyboardButtonProto, yv1Var, twoStepVerificationActivity, tLObjectArr, p5cVar, z);
                if (!z2) {
                    getMessagesStorage().P(str, agaVar);
                    return;
                }
                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                if (tL_inlineButtonTypeUrlAuth != null) {
                    e5e e5eVar = new e5e();
                    e5eVar.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
                    e5eVar.msg_id = dc7Var.j1();
                    e5eVar.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                    e5eVar.flags |= 2;
                    tLObjectArr[0] = e5eVar;
                    getConnectionsManager().sendRequest(e5eVar, agaVar, 2);
                    return;
                }
                boolean c = hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class);
                TLRPC.Message message = dc7Var.k;
                if (!c) {
                    if (dc7.q3(message)) {
                        twd twdVar = new twd();
                        twdVar.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
                        twdVar.id = dc7Var.T0();
                        twdVar.data = keyboardButtonProto.getData();
                        getConnectionsManager().sendRequest(twdVar, agaVar, 2);
                        return;
                    }
                    l0e l0eVar = new l0e();
                    l0eVar.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
                    l0eVar.msg_id = dc7Var.j1();
                    l0eVar.game = hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class);
                    TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
                    if (tL_inlineButtonTypeCallback != null && tL_inlineButtonTypeCallback.requires_password) {
                        l0eVar.password = p5cVar != null ? p5cVar : new o5c();
                    }
                    if (keyboardButtonProto.getData() != null) {
                        l0eVar.data = keyboardButtonProto.getData();
                    }
                    getConnectionsManager().sendRequest(l0eVar, agaVar, 2);
                    return;
                }
                if ((message.media.flags & 4) != 0) {
                    o8e o8eVar = new o8e();
                    o8eVar.msg_id = dc7Var.k.media.receipt_msg_id;
                    o8eVar.peer = getMessagesController().p1(dc7Var.k.peer_id);
                    tLObjectArr[0] = o8eVar;
                    getConnectionsManager().sendRequest(o8eVar, agaVar, 2);
                    return;
                }
                n8e n8eVar = new n8e();
                e7c e7cVar = new e7c();
                e7cVar.msg_id = dc7Var.j1();
                e7cVar.peer = getMessagesController().p1(dc7Var.k.peer_id);
                n8eVar.invoice = e7cVar;
                JSONObject u = ny0.u(null, false);
                if (u != null) {
                    d0c d0cVar = new d0c();
                    n8eVar.theme_params = d0cVar;
                    d0cVar.data = u.toString();
                }
                tLObjectArr[0] = n8eVar;
                getConnectionsManager().sendRequest(n8eVar, agaVar, 2);
                return;
            }
            i = 1;
        }
        z2 = false;
        String str4 = dc7.E0(dc7Var.k) + "_" + dc7Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
        this.r.put(str4, Boolean.TRUE);
        String str22 = dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
        HashMap hashMap2 = this.s;
        list = (List) hashMap2.get(str22);
        if (list == null) {
        }
        list.add(str4);
        TLObject[] tLObjectArr2 = new TLObject[1];
        aga agaVar2 = new aga(this, str4, list, z2, dc7Var, keyboardButtonProto, yv1Var, twoStepVerificationActivity, tLObjectArr2, p5cVar, z);
        if (!z2) {
        }
    }

    public final void n0(dc7 dc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        if (dc7Var == null || keyboardButtonProto == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dc7.E0(dc7Var.k));
        sb.append("_");
        sb.append(dc7Var.j1());
        sb.append("_");
        sb.append(Utilities.f(keyboardButtonProto.getData()));
        sb.append("_");
        sb.append(hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) ? "1" : "0");
        this.n.put(sb.toString(), dc7Var);
        this.K.p();
    }

    public final m9c o(TLRPC.TL_messageReplyHeader tL_messageReplyHeader) {
        m9c m9cVar = new m9c();
        m9cVar.reply_to_msg_id = tL_messageReplyHeader.reply_to_msg_id;
        int i = tL_messageReplyHeader.flags;
        if ((i & 2) != 0) {
            m9cVar.flags |= 1;
            m9cVar.top_msg_id = tL_messageReplyHeader.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            m9cVar.flags |= 2;
            m9cVar.reply_to_peer_id = mk7.w1(this.currentAccount).p1(tL_messageReplyHeader.reply_to_peer_id);
        }
        if (tL_messageReplyHeader.quote) {
            ArrayList<TL_iv.RichText> arrayList = tL_messageReplyHeader.quote_rich;
            if (arrayList != null) {
                m9cVar.quote_rich = arrayList;
            } else if ((tL_messageReplyHeader.flags & 64) != 0) {
                m9cVar.flags |= 4;
                m9cVar.quote_text = tL_messageReplyHeader.quote_text;
            }
            if (arrayList == null && (tL_messageReplyHeader.flags & 128) != 0) {
                m9cVar.flags |= 8;
                m9cVar.quote_entities = tL_messageReplyHeader.quote_entities;
            }
            if ((tL_messageReplyHeader.flags & 1024) != 0) {
                m9cVar.flags |= 16;
                m9cVar.quote_offset = tL_messageReplyHeader.quote_offset;
            }
        }
        if ((tL_messageReplyHeader.flags & 2048) != 0) {
            m9cVar.flags |= 64;
            m9cVar.todo_item_id = tL_messageReplyHeader.todo_item_id;
        }
        byte[] bArr = tL_messageReplyHeader.poll_option;
        if (bArr != null) {
            m9cVar.poll_option = bArr;
        }
        return m9cVar;
    }

    public final void o0(g8c g8cVar, TLRPC.TL_inputMediaGame tL_inputMediaGame, long j, long j2) {
        NativeByteBuffer nativeByteBuffer;
        if (g8cVar == null || tL_inputMediaGame == null) {
            return;
        }
        TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
        tL_messages_sendMedia.peer = g8cVar;
        boolean z = g8cVar instanceof i8c;
        int i = this.currentAccount;
        if (z) {
            tL_messages_sendMedia.silent = mk7.w1(i).c4.getBoolean("silent_" + (-g8cVar.channel_id), false);
        } else if (g8cVar instanceof m8c) {
            tL_messages_sendMedia.silent = mk7.w1(i).c4.getBoolean("silent_" + (-g8cVar.chat_id), false);
        } else {
            tL_messages_sendMedia.silent = mk7.w1(i).c4.getBoolean("silent_" + g8cVar.user_id, false);
        }
        tL_messages_sendMedia.random_id = j != 0 ? j : D();
        tL_messages_sendMedia.message = "";
        tL_messages_sendMedia.media = tL_inputMediaGame;
        long M2 = qe2.M(getMessagesController().O0(Long.valueOf(g8cVar.chat_id)), getMessagesController().P0(g8cVar.chat_id), false);
        if (M2 != t9f.h(this.currentAccount).e()) {
            tL_messages_sendMedia.send_as = getMessagesController().n1(M2);
        }
        long Q1 = getMessagesController().Q1(gj3.m(g8cVar));
        if (Q1 <= 0) {
            Q1 = gj3.j(getMessagesController().R2(gj3.m(g8cVar)));
        }
        if (Q1 > 0) {
            tL_messages_sendMedia.flags |= TLObject.FLAG_21;
            tL_messages_sendMedia.allow_paid_stars = Q1;
        }
        if (j2 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + tL_inputMediaGame.getObjectSize() + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(3);
                nativeByteBuffer.writeInt64(j);
                g8cVar.serializeToStream(nativeByteBuffer);
                tL_inputMediaGame.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                ug4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(tL_messages_sendMedia, new ww2(this, j2, (byte) 7));
            }
            j2 = getMessagesStorage().B(nativeByteBuffer);
        }
        getConnectionsManager().sendRequest(tL_messages_sendMedia, new ww2(this, j2, (byte) 7));
    }

    public final t9c p(TL_stories.StoryItem storyItem) {
        t9c t9cVar = new t9c();
        t9cVar.story_id = storyItem.id;
        t9cVar.peer = getMessagesController().n1(storyItem.dialogId);
        return t9cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:250:0x0844, code lost:
    
        if (r13.contains(java.lang.Integer.valueOf(r4.reply_to_msg_id)) != false) goto L365;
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
    /* JADX WARN: Removed duplicated region for block: B:249:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0b0f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int p0(final ArrayList arrayList, long j, final boolean z, final boolean z2, final boolean z3, final int i, final int i2, final dc7 dc7Var, final int i3, long j2, final long j3, final ne7 ne7Var) {
        l2d c2;
        bxb O0;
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
        long j7;
        bxb bxbVar;
        String str3;
        ArrayList<Integer> arrayList2;
        long j8;
        ArrayList<Long> arrayList3;
        sp6 sp6Var;
        boolean z14;
        ArrayList arrayList4;
        ukc ukcVar;
        ArrayList arrayList5;
        sp6 sp6Var2;
        int i4;
        int i5;
        int i6;
        TLRPC.TL_message tL_message;
        ArrayList<Long> arrayList6;
        sp6 sp6Var3;
        int i7;
        ArrayList<Integer> arrayList7;
        bxb bxbVar2;
        String str4;
        TLRPC.Message message;
        k2d b2;
        zhc zhcVar;
        ukc ukcVar2;
        TLRPC.MessageMedia messageMedia;
        long j9;
        qoc qocVar;
        TLRPC.ReplyMarkup replyMarkup;
        long j10;
        bxb bxbVar3;
        long M2;
        String str5;
        long j11;
        ArrayList<Integer> arrayList8;
        boolean z15;
        boolean z16;
        TLRPC.Message message2;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i11;
        b0e b0eVar;
        ArrayList arrayList11;
        ArrayList arrayList12;
        jg7 jg7Var;
        TLRPC.Message message3;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ukc ukcVar3;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        int i12;
        int i13;
        TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow;
        zhc zhcVar2;
        long n;
        int i14;
        int i15;
        int i16;
        final oha ohaVar = this;
        final long j12 = j;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        long e = ohaVar.getUserConfig().e();
        if (gj3.B(j12)) {
            long j13 = j3;
            ne7 ne7Var2 = ne7Var;
            long j14 = ohaVar.getMessagesController().c1(Integer.valueOf((int) j12)).user_id;
            boolean z17 = (!gj3.D(j14) || ohaVar.getMessagesController().b2(Long.valueOf(j14)) == null || (c2 = ohaVar.getMessagesController().c2(j14)) == null) ? true : !c2.voice_messages_forbidden;
            int i17 = 0;
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                dc7 dc7Var2 = (dc7) arrayList.get(i18);
                if (!z17) {
                    if (dc7.f5(dc7Var2.k)) {
                        if (i17 == 0) {
                            i17 = 7;
                        }
                    } else if (dc7.w4(dc7Var2.k) && i17 == 0) {
                        i17 = 8;
                    }
                }
            }
            if (i17 == 0) {
                int i19 = 0;
                while (i19 < arrayList.size()) {
                    ohaVar.b0((dc7) arrayList.get(i19), j12, j2, j13, ne7Var2);
                    i19++;
                    ohaVar = this;
                    j12 = j;
                    j13 = j3;
                    ne7Var2 = ne7Var;
                }
            }
            return i17;
        }
        ukc C1 = ohaVar.getMessagesController().C1(j12);
        long Q1 = ohaVar.getMessagesController().Q1(j12);
        if (Q1 <= 0) {
            Q1 = gj3.j(ohaVar.getMessagesController().R2(j12));
        }
        if (Q1 != j2) {
            qk.X(ohaVar.currentAccount, j12, Math.max(1, arrayList.size()), new ubf() { // from class: kga
                @Override // ubf
                public final void a(Object obj) {
                    oha.this.p0(arrayList, j12, z, z2, z3, i, i2, dc7Var, i3, ((Long) obj).longValue(), j3, ne7Var);
                }
            });
            return 0;
        }
        ArrayList arrayList13 = arrayList;
        int i20 = 0;
        int i21 = 1;
        if (!gj3.D(j12)) {
            O0 = getMessagesController().O0(Long.valueOf(-j12));
            if (qe2.T(O0)) {
                z4 = O0.signatures;
                boolean z18 = O0.megagroup;
                boolean z19 = !z18;
                if (z18 || !O0.has_link) {
                    z5 = z19;
                } else {
                    z5 = z19;
                    dxb P0 = getMessagesController().P0(O0.id);
                    if (P0 != null) {
                        j4 = P0.linked_chat_id;
                    }
                }
                j4 = 0;
            } else {
                j4 = 0;
                z4 = false;
                z5 = false;
            }
            if (O0 != null) {
                j5 = j4;
                str = getMessagesController().D0(O0.id, e);
            } else {
                j5 = j4;
                str = null;
            }
            boolean t = qe2.t(O0);
            boolean p = qe2.p(O0);
            boolean u = qe2.u(O0);
            boolean l = qe2.l(O0);
            boolean m = qe2.m(O0);
            boolean r = qe2.r(O0);
            s = qe2.s(O0);
            v = qe2.v(O0);
            o = qe2.o(O0);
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
            if (getMessagesController().b2(Long.valueOf(j12)) == null) {
                return 0;
            }
            boolean z20 = getMessagesController().c2(j12) != null ? !r6.voice_messages_forbidden : true;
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
            O0 = null;
            str2 = null;
        }
        sp6 sp6Var4 = new sp6();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList<Long> arrayList16 = new ArrayList<>();
        ArrayList<Integer> arrayList17 = new ArrayList<>();
        sp6 sp6Var5 = new sp6();
        g8c n1 = getMessagesController().n1(j12);
        boolean z21 = j12 == e;
        int i22 = 0;
        ArrayList arrayList18 = arrayList15;
        ArrayList<Long> arrayList19 = arrayList16;
        ArrayList<Integer> arrayList20 = arrayList17;
        sp6 sp6Var6 = sp6Var5;
        g8c g8cVar = n1;
        int i23 = 0;
        ArrayList arrayList21 = arrayList14;
        boolean z22 = false;
        while (i22 < arrayList13.size()) {
            dc7 dc7Var3 = (dc7) arrayList13.get(i22);
            if (dc7Var3.j1() <= 0 || dc7Var3.C5()) {
                j7 = e;
                bxbVar = O0;
                str3 = str2;
                arrayList2 = arrayList20;
                j8 = j6;
                arrayList3 = arrayList19;
                sp6Var = sp6Var6;
                z14 = z21;
                arrayList4 = arrayList18;
                ukcVar = C1;
                arrayList5 = arrayList21;
                sp6Var2 = sp6Var4;
                if (dc7Var3.D != 0 || TextUtils.isEmpty(dc7Var3.v)) {
                    j12 = j;
                    i4 = i22;
                } else {
                    TLRPC.MessageMedia messageMedia2 = dc7Var3.k.media;
                    d5d d5dVar = messageMedia2 != null ? messageMedia2.webpage : null;
                    i4 = i22;
                    mha c = mha.c(dc7Var3.v.toString(), j, null, dc7Var, d5dVar, d5dVar != null ? i21 : 0, dc7Var3.k.entities, null, null, z3, i, i2, null, false);
                    j12 = j;
                    c.V = ne7Var;
                    c.T = j3;
                    c.O = dc7.O1(dc7Var3.k);
                    c.P = dc7.N1(dc7Var3.k);
                    q0(c);
                }
            } else {
                if (dc7Var3.G4() || dc7Var3.V2()) {
                    i5 = i22;
                } else {
                    i5 = i22;
                    if (!dc7.H3(dc7Var3.k) && !(dc7.s1(dc7Var3.k) instanceof TLRPC.TL_messageMediaGame)) {
                        i6 = i20;
                        if (!z12 || i6 == 0) {
                            if (!z13) {
                                TLRPC.Message message4 = dc7Var3.k;
                                if ((message4.media instanceof TLRPC.TL_messageMediaPhoto) && !dc7.Z4(message4) && i6 == 0) {
                                    if (i23 == 0) {
                                        i15 = qe2.P(16, O0) ? 10 : 12;
                                        j7 = e;
                                        bxbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i23 = i15;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        ukcVar = C1;
                                        arrayList5 = arrayList21;
                                        sp6Var2 = sp6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        sp6Var4 = sp6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = ukcVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = bxbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                    j7 = e;
                                    bxbVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    sp6Var = sp6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ukcVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    sp6Var2 = sp6Var4;
                                }
                            }
                            if (o && dc7Var3.W3()) {
                                if (i23 == 0) {
                                    i15 = qe2.P(18, O0) ? 19 : 20;
                                    j7 = e;
                                    bxbVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i23 = i15;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ukcVar = C1;
                                    arrayList5 = arrayList21;
                                    sp6Var2 = sp6Var4;
                                    i22 = i4 + 1;
                                    arrayList13 = arrayList;
                                    sp6Var4 = sp6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = ukcVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = bxbVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i20 = 0;
                                }
                                j7 = e;
                                bxbVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                sp6Var = sp6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                ukcVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                sp6Var2 = sp6Var4;
                            } else {
                                if (!z9) {
                                    TLRPC.Message message5 = dc7Var3.k;
                                    if ((message5.media instanceof TLRPC.TL_messageMediaPhoto) && dc7.Z4(message5) && i6 == 0) {
                                        if (i23 == 0) {
                                            i16 = qe2.P(17, O0) ? 9 : 11;
                                            i23 = i16;
                                            j7 = e;
                                            bxbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ukcVar = C1;
                                            arrayList5 = arrayList21;
                                            sp6Var2 = sp6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            sp6Var4 = sp6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ukcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = bxbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                        j7 = e;
                                        bxbVar = O0;
                                        str3 = str2;
                                        arrayList2 = arrayList20;
                                        j8 = j6;
                                        sp6Var = sp6Var6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        ukcVar = C1;
                                        arrayList3 = arrayList19;
                                        arrayList5 = arrayList21;
                                        sp6Var2 = sp6Var4;
                                    }
                                }
                                if (!z6) {
                                    TLRPC.MessageMedia messageMedia3 = dc7Var3.k.media;
                                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPoll) {
                                        if (i23 == 0) {
                                            i16 = qe2.P(10, O0) ? 6 : 3;
                                            i23 = i16;
                                            j7 = e;
                                            bxbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ukcVar = C1;
                                            arrayList5 = arrayList21;
                                            sp6Var2 = sp6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            sp6Var4 = sp6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ukcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = bxbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                                        if (i23 == 0) {
                                            i14 = qe2.P(10, O0) ? 21 : 22;
                                            j7 = e;
                                            bxbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i23 = i14;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ukcVar = C1;
                                            arrayList5 = arrayList21;
                                            sp6Var2 = sp6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            sp6Var4 = sp6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ukcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = bxbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    }
                                    j7 = e;
                                    bxbVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    sp6Var = sp6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ukcVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    sp6Var2 = sp6Var4;
                                }
                                if (v && dc7.f5(dc7Var3.k)) {
                                    if (O0 != null) {
                                        if (i23 == 0) {
                                            i16 = qe2.P(20, O0) ? 13 : 14;
                                            i23 = i16;
                                            j7 = e;
                                            bxbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ukcVar = C1;
                                            arrayList5 = arrayList21;
                                            sp6Var2 = sp6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            sp6Var4 = sp6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ukcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = bxbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (i23 == 0) {
                                        j7 = e;
                                        bxbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i23 = 7;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        ukcVar = C1;
                                        arrayList5 = arrayList21;
                                        sp6Var2 = sp6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        sp6Var4 = sp6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = ukcVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = bxbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                } else if (s && dc7.w4(dc7Var3.k)) {
                                    if (O0 != null) {
                                        if (i23 == 0) {
                                            i15 = qe2.P(21, O0) ? 15 : 16;
                                            j7 = e;
                                            bxbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i23 = i15;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ukcVar = C1;
                                            arrayList5 = arrayList21;
                                            sp6Var2 = sp6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            sp6Var4 = sp6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ukcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = bxbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (i23 == 0) {
                                        j7 = e;
                                        bxbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        i23 = 8;
                                        ukcVar = C1;
                                        arrayList5 = arrayList21;
                                        sp6Var2 = sp6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        sp6Var4 = sp6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = ukcVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = bxbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                } else if (!z8 || !(dc7Var3.k.media instanceof TLRPC.TL_messageMediaDocument) || i6 != 0) {
                                    tL_message = new TLRPC.TL_message();
                                    if (z || (dc7Var3.k.media instanceof TLRPC.TL_messageMediaWidget)) {
                                        if (dc7.E0(dc7Var3.k) == e || !dc7Var3.D3()) {
                                            arrayList6 = arrayList19;
                                            sp6Var3 = sp6Var6;
                                        } else {
                                            arrayList6 = arrayList19;
                                            sp6Var3 = sp6Var6;
                                            if (dc7Var3.k.from_id.user_id == e) {
                                                i7 = i21;
                                                if (dc7.z3(dc7Var3.k)) {
                                                    aic aicVar = new aic();
                                                    tL_message.fwd_from = aicVar;
                                                    TLRPC.Message message6 = dc7Var3.k;
                                                    zhc zhcVar3 = message6.fwd_from;
                                                    if ((zhcVar3.flags & 1) != 0) {
                                                        aicVar.flags |= 1;
                                                        aicVar.from_id = zhcVar3.from_id;
                                                    }
                                                    if ((zhcVar3.flags & 32) != 0) {
                                                        aicVar.flags |= 32;
                                                        aicVar.from_name = zhcVar3.from_name;
                                                    }
                                                    if ((zhcVar3.flags & 4) != 0) {
                                                        aicVar.flags |= 4;
                                                        aicVar.channel_post = zhcVar3.channel_post;
                                                    }
                                                    if ((zhcVar3.flags & 8) != 0) {
                                                        aicVar.flags |= 8;
                                                        aicVar.post_author = zhcVar3.post_author;
                                                    }
                                                    if ((j12 == e || z10) && (zhcVar3.flags & 16) != 0 && !faf.A(dc7.E0(message6))) {
                                                        zhc zhcVar4 = tL_message.fwd_from;
                                                        zhcVar4.flags |= 16;
                                                        zhc zhcVar5 = dc7Var3.k.fwd_from;
                                                        zhcVar4.saved_from_peer = zhcVar5.saved_from_peer;
                                                        zhcVar4.saved_from_msg_id = zhcVar5.saved_from_msg_id;
                                                    }
                                                    tL_message.fwd_from.date = dc7Var3.k.fwd_from.date;
                                                    tL_message.flags = 4;
                                                } else if (i7 == 0) {
                                                    long d1 = dc7Var3.d1();
                                                    aic aicVar2 = new aic();
                                                    tL_message.fwd_from = aicVar2;
                                                    aicVar2.channel_post = dc7Var3.j1();
                                                    tL_message.fwd_from.flags |= 4;
                                                    boolean D3 = dc7Var3.D3();
                                                    zhc zhcVar6 = tL_message.fwd_from;
                                                    if (D3) {
                                                        message = dc7Var3.k;
                                                        zhcVar6.from_id = message.from_id;
                                                        zhcVar6.flags |= 1;
                                                        bxbVar2 = O0;
                                                        str4 = str2;
                                                        arrayList7 = arrayList20;
                                                    } else {
                                                        zhcVar6.from_id = new hlc();
                                                        zhc zhcVar7 = tL_message.fwd_from;
                                                        ukc ukcVar4 = zhcVar7.from_id;
                                                        TLRPC.Message message7 = dc7Var3.k;
                                                        arrayList7 = arrayList20;
                                                        ukc ukcVar5 = message7.peer_id;
                                                        bxbVar2 = O0;
                                                        str4 = str2;
                                                        ukcVar4.channel_id = ukcVar5.channel_id;
                                                        zhcVar7.flags |= 1;
                                                        if (message7.post && d1 > 0) {
                                                            ukc ukcVar6 = message7.from_id;
                                                            if (ukcVar6 != null) {
                                                                ukcVar5 = ukcVar6;
                                                            }
                                                            zhcVar7.from_id = ukcVar5;
                                                        }
                                                        message = message7;
                                                    }
                                                    if (message.post_author == null && !dc7Var3.c4() && d1 > 0 && dc7Var3.k.post && (b2 = getMessagesController().b2(Long.valueOf(d1))) != null) {
                                                        tL_message.fwd_from.post_author = jx2.m(i20, b2.first_name, b2.last_name);
                                                        tL_message.fwd_from.flags |= 8;
                                                    }
                                                    tL_message.date = dc7Var3.k.date;
                                                    tL_message.flags = 4;
                                                    if (j12 == e && (zhcVar = tL_message.fwd_from) != null) {
                                                        zhcVar.flags |= 16;
                                                        zhcVar.saved_from_msg_id = dc7Var3.j1();
                                                        zhc zhcVar8 = tL_message.fwd_from;
                                                        TLRPC.Message message8 = dc7Var3.k;
                                                        ukcVar2 = message8.peer_id;
                                                        zhcVar8.saved_from_peer = ukcVar2;
                                                        if (ukcVar2.user_id == e) {
                                                            ukcVar2.user_id = dc7.E0(message8);
                                                        }
                                                    }
                                                }
                                                bxbVar2 = O0;
                                                str4 = str2;
                                                arrayList7 = arrayList20;
                                                if (j12 == e) {
                                                    zhcVar.flags |= 16;
                                                    zhcVar.saved_from_msg_id = dc7Var3.j1();
                                                    zhc zhcVar82 = tL_message.fwd_from;
                                                    TLRPC.Message message82 = dc7Var3.k;
                                                    ukcVar2 = message82.peer_id;
                                                    zhcVar82.saved_from_peer = ukcVar2;
                                                    if (ukcVar2.user_id == e) {
                                                    }
                                                }
                                            }
                                        }
                                        i7 = i20;
                                        if (dc7.z3(dc7Var3.k)) {
                                        }
                                        bxbVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        if (j12 == e) {
                                        }
                                    } else {
                                        bxbVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        arrayList6 = arrayList19;
                                        sp6Var3 = sp6Var6;
                                    }
                                    if (dc7Var3.p5() && (zhcVar2 = tL_message.fwd_from) != null && zhcVar2.from_id != null) {
                                        zhcVar2.from_id = (ukc) TLObject.deepCopy(dc7Var3.k.peer_id, new r67((byte) 26));
                                        n = gj3.n(dc7Var3.k.from_id);
                                        if (n > 0) {
                                            tL_message.via_bot_id = n;
                                        }
                                    }
                                    HashMap<String, String> hashMap = new HashMap<>();
                                    tL_message.params = hashMap;
                                    hashMap.put("fwd_id", String.valueOf(dc7Var3.j1()));
                                    tL_message.params.put("fwd_peer", String.valueOf(dc7.E0(dc7Var3.k)));
                                    if (!dc7Var3.k.restriction_reason.isEmpty()) {
                                        tL_message.restriction_reason = dc7Var3.k.restriction_reason;
                                        tL_message.flags |= TLObject.FLAG_22;
                                    }
                                    if (z7 && (dc7Var3.k.media instanceof TLRPC.TL_messageMediaWebPage)) {
                                        messageMedia = new TLRPC.TL_messageMediaEmpty();
                                        tL_message.media = messageMedia;
                                    } else {
                                        messageMedia = dc7Var3.k.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
                                            tL_message.media = messageMedia;
                                        } else {
                                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) messageMedia;
                                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = new TLRPC.TL_messageMediaWidget();
                                            tL_messageMediaWidget2.is_copy = i21;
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
                                    TLRPC.Message message9 = dc7Var3.k;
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
                                        oic oicVar = new oic();
                                        tL_message.replies = oicVar;
                                        oicVar.comments = true;
                                        oicVar.channel_id = j6;
                                        oicVar.flags |= 1;
                                        tL_message.flags |= TLObject.FLAG_23;
                                    }
                                    if (z2 || tL_message.media == null) {
                                        tL_message.message = dc7Var3.k.message;
                                    }
                                    qocVar = dc7Var3.k.rich_message;
                                    if (qocVar != null) {
                                        tL_message.flags2 |= TLObject.FLAG_13;
                                        tL_message.rich_message = qocVar;
                                    }
                                    if (tL_message.message == null) {
                                        tL_message.message = "";
                                    }
                                    tL_message.fwd_msg_id = dc7Var3.j1();
                                    TLRPC.Message message10 = dc7Var3.k;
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
                                        int i24 = 0;
                                        boolean z23 = false;
                                        while (true) {
                                            j8 = j6;
                                            if (i24 >= size) {
                                                break;
                                            }
                                            TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = tL_replyInlineMarkup.rows.get(i24);
                                            int size2 = keyboardInlineButtonRow.buttons.size();
                                            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup3 = tL_replyInlineMarkup;
                                            int i25 = 0;
                                            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow2 = null;
                                            while (true) {
                                                if (i25 >= size2) {
                                                    break;
                                                }
                                                int i26 = size2;
                                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = keyboardInlineButtonRow.buttons.get(i25);
                                                int i27 = i25;
                                                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) hmd.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                                                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow2 = keyboardInlineButtonRow;
                                                if (tL_inlineButtonTypeUrlAuth == null && !hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) && !hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) && !hmd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                                    z23 = true;
                                                    break;
                                                }
                                                if (tL_inlineButtonTypeUrlAuth != null) {
                                                    TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
                                                    i12 = size;
                                                    TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth2 = new TL_keyboard.TL_inlineButtonTypeUrlAuth();
                                                    tL_keyboardInlineButton.type = tL_inlineButtonTypeUrlAuth2;
                                                    i13 = i24;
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
                                                    i12 = size;
                                                    i13 = i24;
                                                }
                                                if (tL_keyboardInlineButtonRow2 == null) {
                                                    tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
                                                    tL_replyInlineMarkup2.rows.add(tL_keyboardInlineButtonRow);
                                                } else {
                                                    tL_keyboardInlineButtonRow = tL_keyboardInlineButtonRow2;
                                                }
                                                tL_keyboardInlineButtonRow.buttons.add(keyboardInlineButton);
                                                tL_keyboardInlineButtonRow2 = tL_keyboardInlineButtonRow;
                                                i25 = i27 + 1;
                                                size2 = i26;
                                                keyboardInlineButtonRow = keyboardInlineButtonRow2;
                                                size = i12;
                                                i24 = i13;
                                            }
                                            int i28 = size;
                                            int i29 = i24;
                                            if (z23) {
                                                break;
                                            }
                                            i24 = i29 + 1;
                                            tL_replyInlineMarkup = tL_replyInlineMarkup3;
                                            j6 = j8;
                                            size = i28;
                                        }
                                        if (z23) {
                                            dc7Var3.k.reply_markup = null;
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
                                    int i30 = getUserConfig().i();
                                    tL_message.id = i30;
                                    tL_message.local_id = i30;
                                    tL_message.out = true;
                                    j10 = dc7Var3.k.grouped_id;
                                    if (j10 != 0) {
                                        Long l2 = (Long) sp6Var4.f(j10);
                                        if (l2 == null) {
                                            l2 = Long.valueOf(Utilities.b.nextLong());
                                            sp6Var4.k(dc7Var3.k.grouped_id, l2);
                                        }
                                        tL_message.grouped_id = l2.longValue();
                                        tL_message.flags |= 131072;
                                    }
                                    if (C1.channel_id == 0 && z10) {
                                        if (z11) {
                                            llc llcVar = new llc();
                                            tL_message.from_id = llcVar;
                                            llcVar.user_id = e;
                                        } else {
                                            tL_message.from_id = C1;
                                        }
                                        tL_message.post = true;
                                        bxbVar3 = bxbVar2;
                                    } else {
                                        bxbVar3 = bxbVar2;
                                        M2 = qe2.M(bxbVar3, getMessagesController().P0(-j12), true);
                                        if (M2 != e) {
                                            llc llcVar2 = new llc();
                                            tL_message.from_id = llcVar2;
                                            llcVar2.user_id = e;
                                            tL_message.flags |= 256;
                                        } else {
                                            tL_message.from_id = getMessagesController().C1(M2);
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
                                            ArrayList<Long> arrayList22 = arrayList6;
                                            arrayList22.add(Long.valueOf(j11));
                                            sp6 sp6Var7 = sp6Var3;
                                            sp6Var7.k(tL_message.random_id, tL_message);
                                            if (dc7.q3(dc7Var3.k)) {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(tL_message.fwd_msg_id));
                                                z15 = z22;
                                            } else {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(dc7Var3.T0()));
                                                z15 = true;
                                            }
                                            tL_message.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                            g8c g8cVar2 = g8cVar;
                                            z16 = g8cVar2 instanceof i8c;
                                            if (z16 || !z10) {
                                                j7 = e;
                                                message2 = dc7Var3.k;
                                                if ((message2.flags & 1024) != 0 && i == 0) {
                                                    tL_message.views = message2.views;
                                                    tL_message.flags |= 1024;
                                                }
                                                tL_message.unread = true;
                                            } else {
                                                j7 = e;
                                                if (i == 0) {
                                                    tL_message.views = 1;
                                                    tL_message.flags |= 1024;
                                                }
                                            }
                                            tL_message.dialog_id = j12;
                                            tL_message.peer_id = C1;
                                            if (!dc7.f5(tL_message) || dc7.w4(tL_message)) {
                                                if (z16 || dc7.w0(dc7Var3.k) == 0) {
                                                    tL_message.media_unread = true;
                                                } else {
                                                    tL_message.media_unread = dc7Var3.k.media_unread;
                                                }
                                            }
                                            if (dc7Var == null && ne7Var == null && (messageReplyHeader = (message3 = dc7Var3.k).reply_to) != null) {
                                                ukcVar3 = messageReplyHeader.reply_to_peer_id;
                                                if (ukcVar3 != null || dc7.L5(ukcVar3, message3.peer_id)) {
                                                    messageReplyHeader2 = dc7Var3.k.reply_to;
                                                    if ((messageReplyHeader2.flags & 16) != 0) {
                                                    }
                                                }
                                                tL_message.flags |= 8;
                                                tL_message.reply_to = dc7Var3.k.reply_to;
                                            }
                                            i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                            if (i8 <= 0) {
                                                tL_message.flags2 |= 64;
                                                i9 = i8;
                                                tL_message.paid_message_stars = j2;
                                            } else {
                                                i9 = i8;
                                            }
                                            ukc ukcVar7 = C1;
                                            if (j3 != 0) {
                                                tL_message.saved_peer_id = getMessagesController().C1(j3);
                                                tL_message.flags |= TLObject.FLAG_28;
                                            }
                                            if (ne7Var != null) {
                                                tL_message.suggested_post = ne7Var.c();
                                            }
                                            str3 = str5;
                                            i10 = i9;
                                            dc7 dc7Var4 = new dc7(this.currentAccount, tL_message, true, true);
                                            dc7Var4.r1 = i == 0;
                                            dc7Var4.k.send_state = 1;
                                            dc7Var4.Y1 = true;
                                            ArrayList arrayList23 = arrayList21;
                                            arrayList23.add(dc7Var4);
                                            arrayList9 = arrayList18;
                                            arrayList9.add(tL_message);
                                            bxbVar = bxbVar3;
                                            sp6Var2 = sp6Var4;
                                            h7b.v(this.currentAccount, false).b(dc7Var4);
                                            if (dc7Var3.C != null) {
                                                int i31 = 0;
                                                while (i31 < arrayList.size()) {
                                                    arrayList10 = arrayList;
                                                    int i32 = i31;
                                                    if (((dc7) arrayList10.get(i31)).j1() == dc7Var3.C.j1()) {
                                                        TLRPC.Message message11 = dc7Var4.k;
                                                        dc7 dc7Var5 = dc7Var3.C;
                                                        message11.replyMessage = dc7Var5.k;
                                                        dc7Var4.C = dc7Var5;
                                                        break;
                                                    }
                                                    i31 = i32 + 1;
                                                }
                                            }
                                            arrayList10 = arrayList;
                                            e0(tL_message, i == 0);
                                            if (z21.a) {
                                                StringBuilder sb = new StringBuilder("forward message user_id = ");
                                                sb.append(g8cVar2.user_id);
                                                sb.append(" chat_id = ");
                                                sb.append(g8cVar2.chat_id);
                                                sb.append(" channel_id = ");
                                                sb.append(g8cVar2.channel_id);
                                                sb.append(" access_hash = ");
                                                nu8.r(g8cVar2.access_hash, sb);
                                            }
                                            if (dc7Var != null && ne7Var == null) {
                                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                                tL_message.reply_to = tL_messageReplyHeader;
                                                tL_messageReplyHeader.flags |= 16;
                                                tL_messageReplyHeader.reply_to_msg_id = dc7Var.j1();
                                                if (dc7Var.p) {
                                                    TLRPC.MessageReplyHeader messageReplyHeader3 = tL_message.reply_to;
                                                    messageReplyHeader3.forum_topic = true;
                                                    messageReplyHeader3.flags |= 8;
                                                }
                                            }
                                            if (arrayList9.size() == 100) {
                                                i11 = i5;
                                                if (i11 != arrayList10.size() - 1 && (i11 == arrayList10.size() - 1 || dc7.E0(((dc7) arrayList10.get(i11 + 1)).k) == dc7.E0(dc7Var3.k))) {
                                                    arrayList4 = arrayList9;
                                                    arrayList3 = arrayList22;
                                                    arrayList2 = arrayList8;
                                                    ukcVar = ukcVar7;
                                                    sp6Var = sp6Var7;
                                                    i21 = 1;
                                                    g8cVar = g8cVar2;
                                                    z14 = z21;
                                                    arrayList5 = arrayList23;
                                                    j12 = j;
                                                    i4 = i11;
                                                    z22 = z15;
                                                }
                                            } else {
                                                i11 = i5;
                                            }
                                            getMessagesStorage().o1(0, i == 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                            getMessagesController().E5(i == 0 ? 1 : 0, j12, arrayList23);
                                            getNotificationCenter().k(ex7.r, new Object[0]);
                                            getUserConfig().u(false);
                                            b0eVar = new b0e();
                                            b0eVar.to_peer = g8cVar2;
                                            b0eVar.silent = z3 || zt6.y("silent_", j12, mk7.w1(this.currentAccount).c4, false);
                                            if (dc7Var != null) {
                                                b0eVar.top_msg_id = dc7Var.j1();
                                                b0eVar.flags |= 512;
                                            }
                                            if (i != 0) {
                                                b0eVar.schedule_date = i;
                                                int i33 = b0eVar.flags;
                                                b0eVar.flags = i33 | 1024;
                                                if (i2 != 0) {
                                                    b0eVar.schedule_repeat_period = i2;
                                                    b0eVar.flags = i33 | 16778240;
                                                }
                                            }
                                            if (dc7Var3.k.peer_id instanceof hlc) {
                                                arrayList11 = arrayList9;
                                                b0eVar.from_peer = new o8c();
                                            } else {
                                                arrayList11 = arrayList9;
                                                bxb O02 = getMessagesController().O0(Long.valueOf(dc7Var3.k.peer_id.channel_id));
                                                i8c i8cVar = new i8c();
                                                b0eVar.from_peer = i8cVar;
                                                i8cVar.channel_id = dc7Var3.k.peer_id.channel_id;
                                                if (O02 != null) {
                                                    i8cVar.access_hash = O02.access_hash;
                                                }
                                            }
                                            b0eVar.random_id = arrayList22;
                                            b0eVar.id = arrayList8;
                                            b0eVar.drop_author = z;
                                            b0eVar.drop_media_captions = z2;
                                            b0eVar.with_my_score = arrayList10.size() != 1 && ((dc7) arrayList10.get(0)).k.with_my_score;
                                            b0eVar.from_ephemeral = z15;
                                            if (i3 >= 0) {
                                                b0eVar.flags |= TLObject.FLAG_20;
                                                b0eVar.video_timestamp = i3;
                                            }
                                            if (i10 > 0) {
                                                b0eVar.flags |= TLObject.FLAG_21;
                                                b0eVar.allow_paid_stars = b0eVar.id.size() * j2;
                                            }
                                            if (ne7Var != null) {
                                                b0eVar.suggested_post = ne7Var.c();
                                                if (dc7Var != null) {
                                                    m9c m9cVar = new m9c();
                                                    b0eVar.reply_to = m9cVar;
                                                    m9cVar.reply_to_msg_id = dc7Var.j1();
                                                }
                                            }
                                            a(b0eVar, j3);
                                            arrayList12 = new ArrayList(arrayList23);
                                            boolean z24 = z21;
                                            arrayList5 = arrayList23;
                                            g8cVar = g8cVar2;
                                            arrayList2 = arrayList8;
                                            ArrayList arrayList24 = arrayList11;
                                            i21 = 1;
                                            arrayList3 = arrayList22;
                                            sp6Var = sp6Var7;
                                            ukcVar = ukcVar7;
                                            arrayList4 = arrayList24;
                                            z14 = z24;
                                            jg7Var = new jg7(this, b0eVar, arrayList12, new lga(i, j, sp6Var7, dc7Var3, this, ukcVar7, b0eVar, arrayList24, arrayList12, i != 2147483646, z24), (byte) 4);
                                            if (h7b.v(this.currentAccount, false).a(b0eVar, arrayList12, jg7Var)) {
                                                jg7Var.run();
                                            }
                                            if (i11 != arrayList.size() - 1) {
                                                arrayList5 = new ArrayList();
                                                arrayList4 = new ArrayList();
                                                arrayList19 = new ArrayList<>();
                                                arrayList20 = new ArrayList<>();
                                                sp6Var6 = new sp6();
                                                i4 = i11;
                                                z22 = z15;
                                                j12 = j;
                                                i22 = i4 + 1;
                                                arrayList13 = arrayList;
                                                sp6Var4 = sp6Var2;
                                                arrayList21 = arrayList5;
                                                C1 = ukcVar;
                                                e = j7;
                                                z21 = z14;
                                                j6 = j8;
                                                O0 = bxbVar;
                                                str2 = str3;
                                                arrayList18 = arrayList4;
                                                i20 = 0;
                                            }
                                            j12 = j;
                                            i4 = i11;
                                            z22 = z15;
                                        }
                                    }
                                    str5 = str4;
                                    j11 = tL_message.random_id;
                                    if (j11 == 0) {
                                    }
                                    ArrayList<Long> arrayList222 = arrayList6;
                                    arrayList222.add(Long.valueOf(j11));
                                    sp6 sp6Var72 = sp6Var3;
                                    sp6Var72.k(tL_message.random_id, tL_message);
                                    if (dc7.q3(dc7Var3.k)) {
                                    }
                                    tL_message.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                    g8c g8cVar22 = g8cVar;
                                    z16 = g8cVar22 instanceof i8c;
                                    if (z16) {
                                    }
                                    j7 = e;
                                    message2 = dc7Var3.k;
                                    if ((message2.flags & 1024) != 0) {
                                        tL_message.views = message2.views;
                                        tL_message.flags |= 1024;
                                    }
                                    tL_message.unread = true;
                                    tL_message.dialog_id = j12;
                                    tL_message.peer_id = C1;
                                    if (!dc7.f5(tL_message)) {
                                    }
                                    if (z16) {
                                    }
                                    tL_message.media_unread = true;
                                    if (dc7Var == null) {
                                        ukcVar3 = messageReplyHeader.reply_to_peer_id;
                                        if (ukcVar3 != null) {
                                        }
                                        messageReplyHeader2 = dc7Var3.k.reply_to;
                                        if ((messageReplyHeader2.flags & 16) != 0) {
                                        }
                                    }
                                    i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                    if (i8 <= 0) {
                                    }
                                    ukc ukcVar72 = C1;
                                    if (j3 != 0) {
                                    }
                                    if (ne7Var != null) {
                                    }
                                    str3 = str5;
                                    i10 = i9;
                                    dc7 dc7Var42 = new dc7(this.currentAccount, tL_message, true, true);
                                    dc7Var42.r1 = i == 0;
                                    dc7Var42.k.send_state = 1;
                                    dc7Var42.Y1 = true;
                                    ArrayList arrayList232 = arrayList21;
                                    arrayList232.add(dc7Var42);
                                    arrayList9 = arrayList18;
                                    arrayList9.add(tL_message);
                                    bxbVar = bxbVar3;
                                    sp6Var2 = sp6Var4;
                                    h7b.v(this.currentAccount, false).b(dc7Var42);
                                    if (dc7Var3.C != null) {
                                    }
                                    arrayList10 = arrayList;
                                    e0(tL_message, i == 0);
                                    if (z21.a) {
                                    }
                                    if (dc7Var != null) {
                                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                                        tL_message.reply_to = tL_messageReplyHeader2;
                                        tL_messageReplyHeader2.flags |= 16;
                                        tL_messageReplyHeader2.reply_to_msg_id = dc7Var.j1();
                                        if (dc7Var.p) {
                                        }
                                    }
                                    if (arrayList9.size() == 100) {
                                    }
                                    getMessagesStorage().o1(0, i == 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                    getMessagesController().E5(i == 0 ? 1 : 0, j12, arrayList232);
                                    getNotificationCenter().k(ex7.r, new Object[0]);
                                    getUserConfig().u(false);
                                    b0eVar = new b0e();
                                    b0eVar.to_peer = g8cVar22;
                                    b0eVar.silent = z3 || zt6.y("silent_", j12, mk7.w1(this.currentAccount).c4, false);
                                    if (dc7Var != null) {
                                    }
                                    if (i != 0) {
                                    }
                                    if (dc7Var3.k.peer_id instanceof hlc) {
                                    }
                                    b0eVar.random_id = arrayList222;
                                    b0eVar.id = arrayList8;
                                    b0eVar.drop_author = z;
                                    b0eVar.drop_media_captions = z2;
                                    b0eVar.with_my_score = arrayList10.size() != 1 && ((dc7) arrayList10.get(0)).k.with_my_score;
                                    b0eVar.from_ephemeral = z15;
                                    if (i3 >= 0) {
                                    }
                                    if (i10 > 0) {
                                    }
                                    if (ne7Var != null) {
                                    }
                                    a(b0eVar, j3);
                                    arrayList12 = new ArrayList(arrayList232);
                                    boolean z242 = z21;
                                    arrayList5 = arrayList232;
                                    g8cVar = g8cVar22;
                                    arrayList2 = arrayList8;
                                    ArrayList arrayList242 = arrayList11;
                                    i21 = 1;
                                    arrayList3 = arrayList222;
                                    sp6Var = sp6Var72;
                                    ukcVar = ukcVar72;
                                    arrayList4 = arrayList242;
                                    z14 = z242;
                                    jg7Var = new jg7(this, b0eVar, arrayList12, new lga(i, j, sp6Var72, dc7Var3, this, ukcVar72, b0eVar, arrayList242, arrayList12, i != 2147483646, z242), (byte) 4);
                                    if (h7b.v(this.currentAccount, false).a(b0eVar, arrayList12, jg7Var)) {
                                    }
                                    if (i11 != arrayList.size() - 1) {
                                    }
                                    j12 = j;
                                    i4 = i11;
                                    z22 = z15;
                                } else if (i23 == 0) {
                                    i14 = qe2.P(19, O0) ? 17 : 18;
                                    j7 = e;
                                    bxbVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i23 = i14;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ukcVar = C1;
                                    arrayList5 = arrayList21;
                                    sp6Var2 = sp6Var4;
                                    i22 = i4 + 1;
                                    arrayList13 = arrayList;
                                    sp6Var4 = sp6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = ukcVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = bxbVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i20 = 0;
                                }
                                j7 = e;
                                bxbVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                sp6Var = sp6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                ukcVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                sp6Var2 = sp6Var4;
                            }
                        } else {
                            if (i23 == 0) {
                                i15 = qe2.P(8, O0) ? 4 : i21;
                                j7 = e;
                                bxbVar = O0;
                                str3 = str2;
                                j8 = j6;
                                i23 = i15;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                ukcVar = C1;
                                arrayList5 = arrayList21;
                                sp6Var2 = sp6Var4;
                                i22 = i4 + 1;
                                arrayList13 = arrayList;
                                sp6Var4 = sp6Var2;
                                arrayList21 = arrayList5;
                                C1 = ukcVar;
                                e = j7;
                                z21 = z14;
                                j6 = j8;
                                O0 = bxbVar;
                                str2 = str3;
                                arrayList18 = arrayList4;
                                i20 = 0;
                            }
                            j7 = e;
                            bxbVar = O0;
                            str3 = str2;
                            arrayList2 = arrayList20;
                            j8 = j6;
                            sp6Var = sp6Var6;
                            i4 = i5;
                            z14 = z21;
                            arrayList4 = arrayList18;
                            ukcVar = C1;
                            arrayList3 = arrayList19;
                            arrayList5 = arrayList21;
                            sp6Var2 = sp6Var4;
                        }
                    }
                }
                i6 = i21;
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
                if (dc7.E0(dc7Var3.k) == e) {
                }
                arrayList6 = arrayList19;
                sp6Var3 = sp6Var6;
                i7 = i20;
                if (dc7.z3(dc7Var3.k)) {
                }
                bxbVar2 = O0;
                str4 = str2;
                arrayList7 = arrayList20;
                if (j12 == e) {
                }
                if (dc7Var3.p5()) {
                    zhcVar2.from_id = (ukc) TLObject.deepCopy(dc7Var3.k.peer_id, new r67((byte) 26));
                    n = gj3.n(dc7Var3.k.from_id);
                    if (n > 0) {
                    }
                }
                HashMap<String, String> hashMap2 = new HashMap<>();
                tL_message.params = hashMap2;
                hashMap2.put("fwd_id", String.valueOf(dc7Var3.j1()));
                tL_message.params.put("fwd_peer", String.valueOf(dc7.E0(dc7Var3.k)));
                if (!dc7Var3.k.restriction_reason.isEmpty()) {
                }
                if (z7) {
                }
                messageMedia = dc7Var3.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
                }
                TLRPC.Message message92 = dc7Var3.k;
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
                tL_message.message = dc7Var3.k.message;
                qocVar = dc7Var3.k.rich_message;
                if (qocVar != null) {
                }
                if (tL_message.message == null) {
                }
                tL_message.fwd_msg_id = dc7Var3.j1();
                TLRPC.Message message102 = dc7Var3.k;
                tL_message.attachPath = message102.attachPath;
                tL_message.entities = message102.entities;
                replyMarkup = message102.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                if (!tL_message.entities.isEmpty()) {
                }
                if (tL_message.attachPath == null) {
                }
                int i302 = getUserConfig().i();
                tL_message.id = i302;
                tL_message.local_id = i302;
                tL_message.out = true;
                j10 = dc7Var3.k.grouped_id;
                if (j10 != 0) {
                }
                if (C1.channel_id == 0) {
                }
                bxbVar3 = bxbVar2;
                M2 = qe2.M(bxbVar3, getMessagesController().P0(-j12), true);
                if (M2 != e) {
                }
            }
            arrayList19 = arrayList3;
            sp6Var6 = sp6Var;
            arrayList20 = arrayList2;
            i22 = i4 + 1;
            arrayList13 = arrayList;
            sp6Var4 = sp6Var2;
            arrayList21 = arrayList5;
            C1 = ukcVar;
            e = j7;
            z21 = z14;
            j6 = j8;
            O0 = bxbVar;
            str2 = str3;
            arrayList18 = arrayList4;
            i20 = 0;
        }
        return i23;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x270d: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:1521:0x270d */
    public final void q0(mha r106) {
        /*
            Method dump skipped, instructions count: 11480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oha.q0(mha):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(dc7 dc7Var, ArrayList arrayList, af9 af9Var, boolean z, boolean z2, e eVar, jr1 jr1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (dc7Var == null || eVar == null) {
            return;
        }
        y5e y5eVar = new y5e();
        y5eVar.reaction = new ArrayList<>();
        TLRPC.Message message = dc7Var.k;
        if (!message.isThreadMessage || message.fwd_from == null) {
            y5eVar.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
            y5eVar.msg_id = dc7Var.j1();
        } else {
            y5eVar.peer = getMessagesController().n1(dc7Var.d1());
            y5eVar.msg_id = dc7Var.k.fwd_from.saved_from_msg_id;
        }
        y5eVar.add_to_recent = z2;
        if (z2 && af9Var != null) {
            ArrayList arrayList2 = zz6.e0(this.currentAccount).I1;
            if (af9Var.f != null) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = af9Var.f;
                tL_reactionCustomEmoji = tL_reactionEmoji;
            } else {
                TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                tL_reactionCustomEmoji2.document_id = af9Var.g;
                tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
            }
            arrayList2.add(0, tL_reactionCustomEmoji);
        }
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                af9 af9Var2 = (af9) arrayList.get(i);
                if (af9Var2.g != 0) {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji3.document_id = af9Var2.g;
                    y5eVar.reaction.add(tL_reactionCustomEmoji3);
                    y5eVar.flags |= 1;
                } else if (af9Var2.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji2.emoticon = af9Var2.f;
                    y5eVar.reaction.add(tL_reactionEmoji2);
                    y5eVar.flags |= 1;
                }
            }
        }
        if (z) {
            y5eVar.flags |= 2;
            y5eVar.big = true;
        }
        getConnectionsManager().sendRequest(y5eVar, new se7(this, jr1Var, (byte) 23));
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x0596, code lost:
    
        if (r10.u == false) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x06d1, code lost:
    
        if (r7 == 19) goto L310;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x06f5 A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03a9 A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03bb A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06cb A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x06d6 A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x07b8  */
    /* JADX WARN: Type inference failed for: r7v13, types: [org.telegram.tgnet.TLMethod, xzd] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [jyd, org.telegram.tgnet.TLMethod] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(dc7 dc7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, TLRPC.TL_photo tL_photo, ydf ydfVar, TLRPC.TL_document tL_document, String str, TLRPC.PhotoSize photoSize, HashMap hashMap, boolean z, boolean z2, Object obj) {
        Object obj2;
        boolean z3;
        char c;
        Object obj3;
        HashMap hashMap2;
        ydf ydfVar2;
        char c2;
        TLRPC.TL_document tL_document2;
        String str2;
        ydf ydfVar3;
        String str3;
        char c3;
        char c4;
        long j;
        HashMap hashMap3;
        TLRPC.InputMedia inputMedia;
        boolean z4;
        TLRPC.InputMedia inputMedia2;
        aha ahaVar;
        TLRPC.InputMedia inputMedia3;
        boolean z5;
        ydf ydfVar4;
        TLRPC.InputMedia inputMedia4;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.InputMedia inputMedia5;
        String str4;
        TLRPC.InputMedia inputMedia6;
        String str5;
        boolean z9;
        xzd xzdVar;
        TLMethod tLMethod;
        TLRPC.InputMedia inputMedia7;
        boolean z10;
        TLRPC.TL_forumTopic tL_forumTopic;
        char c5;
        TLRPC.EncryptedChat c1;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        TLRPC.TL_document tL_document3 = tL_document;
        String str6 = str;
        if (dc7Var == null) {
            return;
        }
        HashMap hashMap4 = hashMap == null ? new HashMap() : hashMap;
        TLRPC.Message message = dc7Var.k;
        dc7Var.q1 = false;
        try {
            long D0 = dc7Var.D0();
            boolean z11 = !gj3.B(D0) || ((c1 = getMessagesController().c1(Integer.valueOf(gj3.h(D0)))) != null && nm.Z0(c1.layer) >= 101);
            if (z) {
                TLRPC.MessageMedia messageMedia = dc7Var.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    ydfVar2 = ydfVar;
                    c5 = 1;
                } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    tL_photo2 = (TLRPC.TL_photo) messageMedia.photo;
                    ydfVar2 = ydfVar;
                    c5 = 2;
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    tL_document3 = (TLRPC.TL_document) messageMedia.document;
                    c5 = (dc7.Y4(tL_document3) || ydfVar != null) ? (char) 3 : (char) 7;
                    ydfVar2 = dc7Var.r0;
                } else {
                    ydfVar2 = ydfVar;
                    c5 = messageMedia instanceof TLRPC.TL_messageMediaToDo ? '\n' : (char) 65535;
                }
                hashMap2 = message.params;
                obj3 = (obj == null && hashMap2 != null && hashMap2.containsKey("parentObject")) ? hashMap2.get("parentObject") : obj;
                dc7Var.y1 = message.message;
                dc7Var.z1 = message.entities;
                obj2 = "originalPath";
                z3 = z11;
                c = c5;
                str6 = message.attachPath;
            } else {
                TLRPC.MessageMedia messageMedia2 = message.media;
                dc7Var.D1 = messageMedia2;
                dc7Var.C1 = message.message;
                dc7Var.F1 = message.entities;
                dc7Var.G1 = message.attachPath;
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
                    dc7Var.E1 = tL_document3;
                    if (tL_photo2 != null) {
                        TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
                        tL_pollAnswer.media = tL_messageMediaPhoto;
                        tL_messageMediaPhoto.flags |= 3;
                        tL_messageMediaPhoto.photo = tL_photo2;
                        tL_messageMediaPhoto.spoiler = z2;
                        if (str6 == null || str6.length() <= 0 || !str6.startsWith("http")) {
                            ArrayList<TLRPC.PhotoSize> arrayList = tL_photo2.sizes;
                            TLRPC.FileLocation fileLocation = arrayList.get(arrayList.size() - 1).location;
                            pg4.I(this.currentAccount);
                            message.attachPath = pg4.N(fileLocation, true).toString();
                            pg4.I(this.currentAccount);
                            mr8.j(message, pg4.N(fileLocation, true).toString(), size);
                        } else {
                            message.attachPath = str6;
                            mr8.j(message, str6, size);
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
                        c2 = (dc7.Y4(tL_document3) || ydfVar != null) ? (char) 3 : (char) 7;
                        if (ydfVar != null) {
                            hashMap4.put("ve", ydfVar.a());
                        }
                        message.attachPath = str6;
                        mr8.j(message, str6, size);
                        if (photoSize instanceof wt5) {
                            TLRPC.MessageMedia messageMedia3 = tL_pollAnswer.media;
                            messageMedia3.flags |= 512;
                            messageMedia3.video_cover = ((wt5) photoSize).a;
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
                            pg4.I(this.currentAccount);
                            message.attachPath = pg4.N(fileLocation2, true).toString();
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
                        c = (dc7.Y4(tL_document3) || ydfVar != null) ? (char) 3 : (char) 7;
                        if (ydfVar != null) {
                            hashMap4.put("ve", ydfVar.a());
                        }
                        message.attachPath = str6;
                        if (photoSize instanceof wt5) {
                            TLRPC.MessageMedia messageMedia5 = message.media;
                            messageMedia5.flags |= 512;
                            messageMedia5.video_cover = ((wt5) photoSize).a;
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
                        c = dc7Var.k.media instanceof TLRPC.TL_messageMediaToDo ? '\n' : (char) 1;
                    }
                }
                message.params = hashMap4;
                message.send_state = 3;
                message.errorNewPriceStars = 0L;
                message.errorAllowedPriceStars = 0L;
                obj3 = obj;
                hashMap2 = hashMap4;
                ydfVar2 = ydfVar;
            }
            String str7 = message.attachPath;
            if (str7 == null) {
                str7 = "";
                message.attachPath = "";
            }
            message.local_id = 0;
            int i = dc7Var.D;
            ydf ydfVar5 = ydfVar2;
            if ((i == 3 || ydfVar5 != null || i == 2) && !TextUtils.isEmpty(str7)) {
                dc7Var.y0 = true;
            }
            ydf ydfVar6 = dc7Var.r0;
            if (ydfVar6 == null || ydfVar5 != null) {
                ydfVar6 = ydfVar5;
            }
            if (z) {
                tL_document2 = tL_document3;
                str2 = str6;
                ydfVar3 = ydfVar6;
            } else {
                CharSequence charSequence = dc7Var.y1;
                if (charSequence != null) {
                    String str8 = message.message;
                    String charSequence2 = charSequence.toString();
                    message.message = charSequence2;
                    dc7Var.z = null;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = dc7Var.z1;
                    ydfVar3 = ydfVar6;
                    if (c == 1) {
                        if (arrayList3 != null) {
                            message.entities = arrayList3;
                            message.flags |= 128;
                        } else if (!TextUtils.equals(str8, charSequence2)) {
                            message.flags &= -129;
                        }
                        TLRPC.Message message2 = dc7Var.k;
                        if (message2 != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                            dc7Var.l0();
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
                            ArrayList<TLRPC.MessageEntity> Z = getMediaDataController().Z(new CharSequence[]{dc7Var.y1}, z10, true);
                            if (Z != null && !Z.isEmpty()) {
                                message.entities = Z;
                                message.flags |= 128;
                            } else if (!TextUtils.equals(str8, message.message)) {
                                message.flags &= -129;
                            }
                        }
                        dc7Var.l0();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(message);
                        getMessagesStorage().o1(0, dc7Var.r1 ? 1 : 0, 0L, arrayList4, false);
                        wwe wweVar = getMessagesController().m4;
                        z3 = z10;
                        str2 = str6;
                        tL_forumTopic = (TLRPC.TL_forumTopic) wweVar.e.f(wwe.q(message.id, -message.dialog_id));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = message;
                            wweVar.z(-message.dialog_id, true);
                        }
                        dc7Var.D = -1;
                        dc7Var.b6();
                        if (c == 1) {
                            TLRPC.MessageMedia messageMedia7 = dc7Var.k.media;
                            if ((messageMedia7 instanceof TLRPC.TL_messageMediaPhoto) || (messageMedia7 instanceof TLRPC.TL_messageMediaDocument)) {
                                dc7Var.l0();
                            } else {
                                dc7Var.S1 = false;
                                dc7Var.J();
                            }
                        }
                        dc7Var.Q(tL_inputPollAnswer == null);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(dc7Var);
                        getNotificationCenter().k(ex7.o0, Long.valueOf(D0), arrayList5);
                    }
                } else {
                    tL_document2 = tL_document3;
                    ydfVar3 = ydfVar6;
                }
                z10 = z3;
                ArrayList arrayList42 = new ArrayList();
                arrayList42.add(message);
                getMessagesStorage().o1(0, dc7Var.r1 ? 1 : 0, 0L, arrayList42, false);
                wwe wweVar2 = getMessagesController().m4;
                z3 = z10;
                str2 = str6;
                tL_forumTopic = (TLRPC.TL_forumTopic) wweVar2.e.f(wwe.q(message.id, -message.dialog_id));
                if (tL_forumTopic != null) {
                }
                dc7Var.D = -1;
                dc7Var.b6();
                if (c == 1) {
                }
                dc7Var.Q(tL_inputPollAnswer == null);
                ArrayList arrayList52 = new ArrayList();
                arrayList52.add(dc7Var);
                getNotificationCenter().k(ex7.o0, Long.valueOf(D0), arrayList52);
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
                                    SerializedData serializedData3 = new SerializedData(Utilities.w(str5));
                                    boolean z12 = false;
                                    int readInt32 = serializedData3.readInt32(false);
                                    int i2 = 0;
                                    while (true) {
                                        c4 = c6;
                                        if (i2 >= readInt32) {
                                            break;
                                        }
                                        tL_inputMediaUploadedPhoto.stickers.add(y5c.a(serializedData3, serializedData3.readInt32(z12), z12));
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
                                    w8c w8cVar = new w8c((byte) 0);
                                    tL_inputMediaPhoto.id = w8cVar;
                                    w8cVar.id = tL_photo2.id;
                                    w8cVar.access_hash = tL_photo2.access_hash;
                                    byte[] bArr = tL_photo2.file_reference;
                                    w8cVar.file_reference = bArr;
                                    if (bArr == null) {
                                        w8cVar.file_reference = new byte[0];
                                    }
                                    tL_inputMediaPhoto.spoiler = z2;
                                    inputMedia6 = tL_inputMediaPhoto;
                                    z5 = false;
                                }
                                j = D0;
                                aha ahaVar2 = new aha(this, j);
                                ahaVar2.e = (byte) 0;
                                ahaVar2.m = dc7Var;
                                ahaVar2.f = str3;
                                ahaVar2.K = obj3;
                                ahaVar2.t = tL_inputMediaUploadedPhoto;
                                ahaVar2.p = z5;
                                if (str2 != null && str2.length() > 0) {
                                    String str9 = str2;
                                    if (str9.startsWith("http")) {
                                        ahaVar2.l = str9;
                                        inputMedia3 = inputMedia6;
                                        ahaVar = ahaVar2;
                                        hashMap3 = hashMap2;
                                    }
                                }
                                ahaVar2.g = tL_photo2.sizes.get(r10.size() - 1);
                                ahaVar2.h = tL_photo2;
                                inputMedia3 = inputMedia6;
                                ahaVar = ahaVar2;
                                hashMap3 = hashMap2;
                            } else {
                                c4 = '\b';
                                j = D0;
                                if (c == 3) {
                                    TLRPC.InputMedia tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                                    tL_inputMediaUploadedDocument.spoiler = z2;
                                    if (hashMap2 != null && (str4 = (String) hashMap2.get("masks")) != null) {
                                        SerializedData serializedData4 = new SerializedData(Utilities.w(str4));
                                        boolean z13 = false;
                                        int readInt322 = serializedData4.readInt32(false);
                                        int i3 = 0;
                                        while (i3 < readInt322) {
                                            tL_inputMediaUploadedDocument.stickers.add(y5c.a(serializedData4, serializedData4.readInt32(z13), z13));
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
                                    if (dc7Var.E3()) {
                                        ydfVar4 = ydfVar3;
                                    } else {
                                        if (ydfVar3 != null) {
                                            ydfVar4 = ydfVar3;
                                        } else {
                                            ydfVar4 = ydfVar3;
                                        }
                                        tL_inputMediaUploadedDocument.nosound_video = true;
                                        boolean z14 = z21.a;
                                        ug4.b("nosound_video = true");
                                    }
                                    hashMap3 = hashMap2;
                                    if (tL_document4.access_hash == 0) {
                                        inputMedia4 = tL_inputMediaUploadedDocument;
                                        z6 = true;
                                    } else {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                        z5c z5cVar = new z5c((byte) 0);
                                        tL_inputMediaDocument.id = z5cVar;
                                        z5cVar.id = tL_document4.id;
                                        z5cVar.access_hash = tL_document4.access_hash;
                                        byte[] bArr2 = tL_document4.file_reference;
                                        z5cVar.file_reference = bArr2;
                                        if (bArr2 == null) {
                                            z5cVar.file_reference = new byte[0];
                                        }
                                        tL_inputMediaDocument.spoiler = z2;
                                        inputMedia4 = tL_inputMediaDocument;
                                        z6 = false;
                                    }
                                    ahaVar = new aha(this, j);
                                    ahaVar.e = (byte) 1;
                                    ahaVar.m = dc7Var;
                                    ahaVar.f = str3;
                                    ahaVar.K = obj3;
                                    ahaVar.t = tL_inputMediaUploadedDocument;
                                    if (!tL_document4.thumbs.isEmpty()) {
                                        TLRPC.PhotoSize photoSize2 = tL_document4.thumbs.get(0);
                                        if (!(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                                            ahaVar.g = photoSize2;
                                            ahaVar.h = tL_document4;
                                        }
                                    }
                                    ahaVar.o = ydfVar4;
                                    if (photoSize instanceof wt5) {
                                        tL_inputMediaUploadedDocument.video_cover = ((wt5) photoSize).b;
                                        tL_inputMediaUploadedDocument.flags |= 64;
                                    } else if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                                        ahaVar.i = photoSize;
                                        z7 = true;
                                        ahaVar.p = z6;
                                        ahaVar.q = z7;
                                        z5 = z6;
                                        z8 = z7;
                                        inputMedia5 = inputMedia4;
                                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                        TLRPC.InputMedia inputMedia8 = inputMedia5;
                                        if (z9) {
                                            int i4 = dc7Var.D;
                                            if (i4 != 0) {
                                                inputMedia8 = inputMedia5;
                                            }
                                            inputMedia8 = null;
                                        }
                                        if (tL_inputPollAnswer == null) {
                                            tLMethod = new jyd();
                                            tL_inputPollAnswer.input_media = inputMedia8;
                                            tLMethod.answer = tL_inputPollAnswer;
                                            tLMethod.msg_id = dc7Var.j1();
                                            tLMethod.peer = getMessagesController().n1(j);
                                            if (ahaVar != null) {
                                                ahaVar.c = tLMethod;
                                            }
                                        } else {
                                            if (dc7Var.p3()) {
                                                TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
                                                tL_editMessage.id = dc7.T(dc7Var.j1());
                                                tL_editMessage.receiver_id = new ubc();
                                                tL_editMessage.welcome = true;
                                                xzdVar = tL_editMessage;
                                            } else {
                                                xzd xzdVar2 = new xzd();
                                                xzdVar2.id = dc7Var.j1();
                                                xzdVar = xzdVar2;
                                            }
                                            tLMethod = xzdVar;
                                            tLMethod.peer = getMessagesController().n1(j);
                                            TLRPC.Message message3 = dc7Var.k;
                                            tLMethod.invert_media = message3.invert_media;
                                            if (inputMedia8 != null) {
                                                tLMethod.media = inputMedia8;
                                            } else if (!dc7Var.A1) {
                                                tLMethod.no_webpage = true;
                                            }
                                            if (dc7Var.r1) {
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
                                            CharSequence charSequence3 = dc7Var.y1;
                                            if (charSequence3 != null) {
                                                tLMethod.message = charSequence3.toString();
                                                tLMethod.no_webpage = !dc7Var.A1;
                                                ArrayList<TLRPC.MessageEntity> arrayList6 = dc7Var.z1;
                                                if (arrayList6 != null) {
                                                    tLMethod.entities = arrayList6;
                                                    tLMethod.flags |= 8;
                                                } else {
                                                    ArrayList<TLRPC.MessageEntity> Z2 = getMediaDataController().Z(new CharSequence[]{dc7Var.y1}, z3, true);
                                                    if (Z2 != null && !Z2.isEmpty()) {
                                                        tLMethod.entities = Z2;
                                                        tLMethod.flags |= 8;
                                                    }
                                                }
                                                dc7Var.y1 = null;
                                                dc7Var.z1 = null;
                                            }
                                            if (ahaVar != null) {
                                                ahaVar.c = tLMethod;
                                            }
                                        }
                                        if (c != 1 || c == 11) {
                                            M(tLMethod, dc7Var, null, ahaVar, obj3, hashMap3, dc7Var.r1);
                                            return;
                                        }
                                        if (c == 2) {
                                            if (z5 || z8) {
                                                K(ahaVar);
                                                return;
                                            } else {
                                                N(tLMethod, dc7Var, str3, null, true, ahaVar, obj3, hashMap3, dc7Var.r1);
                                                return;
                                            }
                                        }
                                        HashMap hashMap5 = hashMap3;
                                        if (c == 3) {
                                            if (z5 || z8) {
                                                K(ahaVar);
                                                return;
                                            } else {
                                                M(tLMethod, dc7Var, str3, ahaVar, obj3, hashMap5, dc7Var.r1);
                                                return;
                                            }
                                        }
                                        if (c == 6) {
                                            M(tLMethod, dc7Var, str3, ahaVar, obj3, hashMap5, dc7Var.r1);
                                            return;
                                        }
                                        if (c == 7) {
                                            if (z5 || z8) {
                                                K(ahaVar);
                                                return;
                                            } else {
                                                M(tLMethod, dc7Var, str3, ahaVar, obj3, hashMap5, dc7Var.r1);
                                                return;
                                            }
                                        }
                                        if (c != c4) {
                                            if (c == '\n') {
                                                M(tLMethod, dc7Var, str3, ahaVar, obj3, hashMap5, dc7Var.r1);
                                                return;
                                            }
                                            return;
                                        } else if (z5 || z8) {
                                            K(ahaVar);
                                            return;
                                        } else {
                                            M(tLMethod, dc7Var, str3, ahaVar, obj3, hashMap5, dc7Var.r1);
                                            return;
                                        }
                                    }
                                    z7 = false;
                                    ahaVar.p = z6;
                                    ahaVar.q = z7;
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
                                    M(tLMethod, dc7Var, null, ahaVar, obj3, hashMap3, dc7Var.r1);
                                    return;
                                }
                                ydf ydfVar7 = ydfVar3;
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
                                        z5c z5cVar2 = new z5c((byte) 0);
                                        tL_inputMediaDocument2.id = z5cVar2;
                                        z5cVar2.id = tL_document5.id;
                                        z5cVar2.access_hash = tL_document5.access_hash;
                                        byte[] bArr3 = tL_document5.file_reference;
                                        z5cVar2.file_reference = bArr3;
                                        if (bArr3 == null) {
                                            z5cVar2.file_reference = new byte[0];
                                        }
                                        tL_inputMediaDocument2.spoiler = z2;
                                        z4 = false;
                                        inputMedia2 = tL_inputMediaDocument2;
                                    }
                                    ahaVar = new aha(this, j);
                                    ahaVar.f = str3;
                                    ahaVar.e = (byte) 2;
                                    ahaVar.m = dc7Var;
                                    if (!tL_document5.thumbs.isEmpty() && (ydfVar7 == null || !ydfVar7.O)) {
                                        TLRPC.PhotoSize photoSize3 = tL_document5.thumbs.get(0);
                                        if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize)) {
                                            ahaVar.g = photoSize3;
                                            ahaVar.h = tL_document5;
                                        }
                                    }
                                    ahaVar.K = obj3;
                                    ahaVar.t = tL_inputMediaUploadedDocument2;
                                    ahaVar.p = z4;
                                    inputMedia3 = inputMedia2;
                                    z5 = z4;
                                } else if (c == '\n') {
                                    TLRPC.MessageMedia s1 = dc7.s1(dc7Var.k);
                                    if (s1 instanceof TLRPC.TL_messageMediaToDo) {
                                        TLRPC.TL_inputMediaTodo tL_inputMediaTodo = new TLRPC.TL_inputMediaTodo();
                                        tL_inputMediaTodo.todo = ((TLRPC.TL_messageMediaToDo) s1).todo;
                                        inputMedia = tL_inputMediaTodo;
                                        z5 = false;
                                        z8 = false;
                                        ahaVar = null;
                                        inputMedia5 = inputMedia;
                                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                        TLRPC.InputMedia inputMedia822 = inputMedia5;
                                        if (z9) {
                                        }
                                        if (tL_inputPollAnswer == null) {
                                        }
                                        if (c != 1) {
                                        }
                                        M(tLMethod, dc7Var, null, ahaVar, obj3, hashMap3, dc7Var.r1);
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
                            M(tLMethod, dc7Var, null, ahaVar, obj3, hashMap3, dc7Var.r1);
                            return;
                        }
                        TLRPC.MessageMedia messageMedia8 = message.media;
                        if ((messageMedia8 == null || (messageMedia8 instanceof TLRPC.TL_messageMediaEmpty) || (messageMedia8.webpage instanceof f5d)) && !dc7Var.A1) {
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
                        ahaVar = null;
                        inputMedia5 = inputMedia;
                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                        TLRPC.InputMedia inputMedia82222 = inputMedia5;
                        if (z9) {
                        }
                        if (tL_inputPollAnswer == null) {
                        }
                        if (c != 1) {
                        }
                        M(tLMethod, dc7Var, null, ahaVar, obj3, hashMap3, dc7Var.r1);
                        return;
                    }
                    inputMedia7 = tL_inputPollAnswer.input_media;
                    c4 = '\b';
                    hashMap3 = hashMap2;
                    j = D0;
                    inputMedia = inputMedia7;
                    z5 = false;
                    z8 = false;
                    ahaVar = null;
                    inputMedia5 = inputMedia;
                    z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                    TLRPC.InputMedia inputMedia822222 = inputMedia5;
                    if (z9) {
                    }
                    if (tL_inputPollAnswer == null) {
                    }
                    if (c != 1) {
                    }
                    M(tLMethod, dc7Var, null, ahaVar, obj3, hashMap3, dc7Var.r1);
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
            ug4.f(e);
            k0(dc7Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(aha ahaVar, boolean z) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2 = ahaVar.x;
        long j = ahaVar.a;
        if (arrayList2.isEmpty()) {
            ahaVar.c();
            return;
        }
        String str = "group_" + ahaVar.F;
        int i2 = 1;
        if (ahaVar.G != ((dc7) h50.g(1, ahaVar.x)).j1()) {
            if (!z) {
                boolean z2 = z21.a;
                ug4.b("final message not added");
                return;
            } else {
                boolean z3 = z21.a;
                ug4.b("final message not added, add");
                d0(str, ahaVar);
                return;
            }
        }
        if (z) {
            this.a.remove(str);
            dc7 dc7Var = ahaVar.m;
            if (dc7Var != null && dc7.r5(dc7Var.k)) {
                i2 = 9;
            } else if (!ahaVar.H) {
                dc7 dc7Var2 = ahaVar.m;
                if ((dc7Var2 == null || !dc7.o4(dc7Var2.k)) && ((arrayList = ahaVar.x) == null || arrayList.isEmpty() || !dc7.o4(((dc7) ahaVar.x.get(0)).k))) {
                    i = 0;
                    if (!ahaVar.I || ahaVar.J) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((dc7) ahaVar.x.get(0));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((TLRPC.Message) ahaVar.z.get(0));
                        getMessagesStorage().p1(arrayList4, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, arrayList3);
                    } else {
                        getMessagesStorage().p1(ahaVar.z, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, ahaVar.x);
                    }
                    if (!ahaVar.H) {
                        getNotificationCenter().k(ex7.r, new Object[0]);
                    }
                    boolean z4 = z21.a;
                    ug4.b("add message");
                } else {
                    i2 = 5;
                }
            }
            i = i2;
            if (ahaVar.I) {
            }
            ArrayList arrayList32 = new ArrayList();
            arrayList32.add((dc7) ahaVar.x.get(0));
            ArrayList arrayList42 = new ArrayList();
            arrayList42.add((TLRPC.Message) ahaVar.z.get(0));
            getMessagesStorage().p1(arrayList42, false, true, false, 0, false, i, 0L);
            getMessagesController().E5(i, j, arrayList32);
            if (!ahaVar.H) {
            }
            boolean z42 = z21.a;
            ug4.b("add message");
        }
        TLMethod tLMethod = ahaVar.c;
        if (tLMethod instanceof v5e) {
            v5e v5eVar = (v5e) tLMethod;
            while (r4 < v5eVar.multi_media.size()) {
                TLRPC.InputMedia inputMedia = v5eVar.multi_media.get(r4).media;
                if ((inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto) || (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                    boolean z5 = z21.a;
                    ug4.b("multi media not ready");
                    return;
                }
                if ((inputMedia instanceof TLRPC.TL_inputMediaDocument) && r4 < ahaVar.x.size()) {
                    dc7 dc7Var3 = (dc7) ahaVar.x.get(r4);
                    String str2 = dc7Var3.k.attachPath;
                    if (str2 == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(pg4.B(4));
                        sb.append("/");
                        str2 = zt6.r(sb, dc7Var3.I0().id, ".mp4");
                    }
                    if (ahaVar.E.containsKey(str2.concat("_ct")) && inputMedia.video_cover == null) {
                        boolean z6 = z21.a;
                        ug4.b("cover media not ready");
                        return;
                    }
                }
                r4++;
            }
            aha x = x(ahaVar.G, j);
            if (x != null) {
                x.a(ahaVar.c, ahaVar.x, ahaVar.B, ahaVar.y, ahaVar, ahaVar.H);
                ArrayList arrayList5 = ahaVar.b;
                if (arrayList5 != null) {
                    x.b.addAll(arrayList5);
                }
                boolean z7 = z21.a;
                ug4.b("has maxDelayedMessage, delay");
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
                                TLRPC.InputMedia e = mr8.e(tL_inputMediaPoll, r4);
                                r4 = ((e instanceof TLRPC.TL_inputMediaUploadedPhoto) || (e instanceof TLRPC.TL_inputMediaUploadedDocument)) ? 0 : r4 + 1;
                            }
                            aha x2 = x(ahaVar.G, j);
                            if (x2 != null) {
                                x2.a(ahaVar.c, ahaVar.x, ahaVar.B, ahaVar.y, ahaVar, ahaVar.H);
                                ArrayList arrayList6 = ahaVar.b;
                                if (arrayList6 != null) {
                                    x2.b.addAll(arrayList6);
                                }
                                boolean z8 = z21.a;
                                ug4.b("has maxDelayedMessage, delay");
                                return;
                            }
                        }
                    }
                    boolean z9 = z21.a;
                    ug4.b("multi media not ready");
                    return;
                }
                TLRPC.InputMedia inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia5;
                    while (r4 < tL_inputMediaPaidMedia.extended_media.size()) {
                        TLRPC.InputMedia inputMedia6 = tL_inputMediaPaidMedia.extended_media.get(r4);
                        if ((inputMedia6 instanceof TLRPC.TL_inputMediaUploadedPhoto) || (inputMedia6 instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                            boolean z10 = z21.a;
                            ug4.b("multi media not ready");
                            return;
                        }
                        r4++;
                    }
                    aha x3 = x(ahaVar.G, j);
                    if (x3 != null) {
                        x3.a(ahaVar.c, ahaVar.x, ahaVar.B, ahaVar.y, ahaVar, ahaVar.H);
                        ArrayList arrayList7 = ahaVar.b;
                        if (arrayList7 != null) {
                            x3.b.addAll(arrayList7);
                        }
                        boolean z11 = z21.a;
                        ug4.b("has maxDelayedMessage, delay");
                        return;
                    }
                }
            }
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar.d;
            while (r4 < tL_messages_sendEncryptedMultiMedia.files.size()) {
                if (tL_messages_sendEncryptedMultiMedia.files.get(r4) instanceof c6c) {
                    return;
                } else {
                    r4++;
                }
            }
        }
        TLMethod tLMethod2 = ahaVar.c;
        if (tLMethod2 instanceof v5e) {
            O((v5e) tLMethod2, ahaVar.x, ahaVar.B, ahaVar.y, ahaVar, ahaVar.H);
        } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
            O((TLRPC.TL_messages_sendMedia) tLMethod2, ahaVar.x, ahaVar.B, ahaVar.y, ahaVar, ahaVar.H);
        } else {
            getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar.d, ahaVar);
        }
        ahaVar.d();
    }

    public final void t(dc7 dc7Var, e eVar, int i, int i2) {
        xzd xzdVar;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (dc7.q3(dc7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = dc7.T(dc7Var.j1());
            tL_editMessage.receiver_id = new ubc();
            tL_editMessage.welcome = true;
            xzdVar = tL_editMessage;
        } else {
            xzd xzdVar2 = new xzd();
            xzdVar2.id = dc7Var.j1();
            xzdVar = xzdVar2;
        }
        xzdVar.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
        TLRPC.Message message = dc7Var.k;
        if (message != null && (message.flags & TLObject.FLAG_30) != 0) {
            xzdVar.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            xzdVar.flags |= 131072;
        }
        if (i != 0) {
            xzdVar.schedule_date = i;
            int i3 = xzdVar.flags;
            xzdVar.flags = 32768 | i3;
            if (i2 != 0) {
                xzdVar.schedule_repeat_period = i2;
                xzdVar.flags = i3 | 294912;
            }
        }
        getConnectionsManager().sendRequest(xzdVar, new pc8((Object) this, (Object) eVar, (Object) xzdVar, (byte) 13));
    }

    public final void t0(TLRPC.Document document, String str, long j, dc7 dc7Var, dc7 dc7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, yb7 yb7Var, boolean z, int i, int i2, boolean z2, Object obj, zea zeaVar, long j2, long j3, ne7 ne7Var) {
        u0(document, str, j, null, null, dc7Var, dc7Var2, storyItem, pv1Var, yb7Var, z, i, i2, z2, obj, zeaVar, j2, j3, ne7Var, false);
    }

    public final void u(dc7 dc7Var, qoc qocVar, ArrayList arrayList, e eVar, boolean z) {
        xzd xzdVar;
        if (dc7Var == null || qocVar == null || dc7Var.k == null) {
            return;
        }
        if (dc7Var.m3() && dc7Var.k.reqId != 0) {
            getConnectionsManager().cancelRequest(dc7Var.k.reqId, true);
            dc7Var.k.reqId = 0;
        }
        if (dc7.q3(dc7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = dc7.T(dc7Var.j1());
            tL_editMessage.receiver_id = new ubc();
            tL_editMessage.welcome = true;
            xzdVar = tL_editMessage;
        } else {
            xzd xzdVar2 = new xzd();
            xzdVar2.id = dc7Var.j1();
            xzdVar = xzdVar2;
        }
        xzd xzdVar3 = xzdVar;
        xzdVar3.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
        xzdVar3.rich_message = l0(qocVar, arrayList);
        int i = xzdVar3.flags;
        int i2 = 8388608 | i;
        xzdVar3.flags = i2;
        if (dc7Var.r1) {
            xzdVar3.schedule_date = dc7Var.k.date;
            i2 = 8421376 | i;
            xzdVar3.flags = i2;
        }
        TLRPC.Message message = dc7Var.k;
        if ((message.flags & TLObject.FLAG_30) != 0) {
            xzdVar3.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            xzdVar3.flags = i2 | 131072;
        }
        message.rich_message = qocVar;
        message.send_state = 3;
        int sendRequest = getConnectionsManager().sendRequest(xzdVar3, new ci2((Object) this, z, (Object) dc7Var, (Object) xzdVar3, (Object) eVar, (byte) 4));
        TLRPC.Message message2 = dc7Var.k;
        if (message2 != null) {
            message2.reqId = sendRequest;
        }
        getNotificationCenter().k(ex7.o0, Long.valueOf(dc7.E0(dc7Var.k)), zt6.t(dc7Var));
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final ydf ydfVar, final dc7 dc7Var, final dc7 dc7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final yb7 yb7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final zea zeaVar, final long j2, final long j3, final ne7 ne7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (gj3.B(j)) {
                if (getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))) == null) {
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
                    u0c u0cVar = document.attributes.get(i3);
                    if (u0cVar instanceof b1c) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = u0cVar.flags;
                        tL_documentAttributeVideo_layer159.round_message = u0cVar.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = u0cVar.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = u0cVar.duration;
                        tL_documentAttributeVideo_layer159.w = u0cVar.w;
                        tL_documentAttributeVideo_layer159.h = u0cVar.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(u0cVar);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    pg4.I(this.currentAccount);
                    File M2 = pg4.M(y, null, true, true);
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
                            ug4.g(e, true);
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
            if (dc7.G3(document2, false)) {
                M.b(new Runnable() { // from class: mga
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = au5.b(document3).q(null, null, false);
                        String str2 = "video/mp4".equals(document3.mime_type) ? ".mp4" : "video/x-matroska".equals(document3.mime_type) ? ".mkv" : "";
                        File file = new File(pg4.B(3), sh4.q(q, str2));
                        if (!file.exists()) {
                            file = new File(pg4.B(2), sh4.q(q, str2));
                        }
                        final oha ohaVar = oha.this;
                        oha.v(ohaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {oha.C(ohaVar.getAccountInstance(), pg4.y(document3.thumbs, ex7.q5, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final ydf ydfVar2 = ydfVar;
                        final dc7 dc7Var3 = dc7Var;
                        final dc7 dc7Var4 = dc7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final yb7 yb7Var2 = yb7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final pv1 pv1Var2 = pv1Var;
                        final zea zeaVar2 = zeaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final ne7 ne7Var2 = ne7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        nm.h3(new Runnable() { // from class: dfa
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        zt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                mha g = mha.g(tL_document, gj3.B(j7) ? null : ydfVar2, null, j7, dc7Var3, dc7Var4, null, null, null, null, z4, i4, i5, 0, obj2, yb7Var2, false);
                                g.H = storyItem2;
                                g.J = pv1Var2;
                                g.K = zeaVar2;
                                g.S = j5;
                                g.T = j6;
                                g.V = ne7Var2;
                                CharSequence charSequence3 = charSequence2;
                                g.b = charSequence3 != null ? charSequence3.toString() : null;
                                g.L = z5;
                                oha.this.q0(g);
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
            mha g = mha.g((TLRPC.TL_document) document2, null, null, j, dc7Var, dc7Var2, null, null, null, hashMap, z, i, i2, 0, obj, yb7Var, z2);
            g.H = storyItem;
            g.J = pv1Var;
            g.K = zeaVar;
            g.S = j2;
            g.T = j3;
            g.V = ne7Var;
            g.L = z3;
            q0(g);
        }
    }

    public final int v0(dc7 dc7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (dc7Var != null) {
            String str = "poll_" + dc7Var.I1();
            if (!this.r.containsKey(str)) {
                b6e b6eVar = new b6e();
                b6eVar.options = new ArrayList<>();
                b6eVar.msg_id = dc7Var.j1();
                b6eVar.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) arrayList.get(i);
                        if (pollAnswer != null) {
                            b6eVar.options.add(pollAnswer.option);
                            bArr[i] = pollAnswer.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(b6eVar, new rv0((Object) this, (Object) dc7Var, (Object) str, (Object) runnable, (byte) 19));
            }
        }
        return 0;
    }

    public final aha x(int i, long j) {
        int j1;
        Iterator it = this.a.entrySet().iterator();
        aha ahaVar = null;
        int i2 = TLObject.FLAG_31;
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                aha ahaVar2 = (aha) arrayList.get(i3);
                byte b = ahaVar2.e;
                if ((b == 4 || b == 0) && ahaVar2.a == j) {
                    dc7 dc7Var = ahaVar2.m;
                    if (dc7Var != null) {
                        j1 = dc7Var.j1();
                    } else {
                        ArrayList arrayList2 = ahaVar2.x;
                        j1 = (arrayList2 == null || arrayList2.isEmpty()) ? 0 : ((dc7) h50.g(1, ahaVar2.x)).j1();
                    }
                    if (j1 != 0 && j1 > i && ahaVar == null && i2 < j1) {
                        ahaVar = ahaVar2;
                        i2 = j1;
                    }
                }
            }
        }
        return ahaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0a7a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(dc7 dc7Var, TLRPC.Message message, int i, List list, boolean z, int i2, HashMap hashMap) {
        List list2;
        String str;
        oha ohaVar;
        dc7 dc7Var2;
        TLRPC.Message message2;
        boolean z2;
        TLRPC.MessageMedia messageMedia;
        xhc xhcVar;
        TLRPC.PhotoSize photoSize;
        xhc xhcVar2;
        boolean z3;
        String str2;
        String str3;
        xhc xhcVar3;
        String str4;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        byte[] bArr;
        TLRPC.Message message3;
        String str5;
        xhc xhcVar4;
        String str6;
        dc7 dc7Var3;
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
        ydf ydfVar;
        TLRPC.MessageMedia messageMedia2;
        String str11;
        xhc xhcVar5;
        TLRPC.PhotoSize photoSize4;
        int i5;
        TLRPC.Message message4;
        int i6;
        int i7;
        String str12;
        File file2;
        xhc xhcVar6;
        xhc xhcVar7;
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
        d5d d5dVar;
        TLRPC.Document document2;
        TLRPC.MessageMedia messageMedia4;
        d5d d5dVar2;
        TLRPC.Photo photo6;
        TLRPC.MessageMedia messageMedia5;
        TLRPC.Document document3;
        TLRPC.MessageMedia messageMedia6;
        TLRPC.Photo photo7;
        xhc xhcVar8;
        TLRPC.MessageMedia messageMedia7;
        String sb;
        oha ohaVar2 = this;
        TLRPC.Message message5 = message;
        TLRPC.Message message6 = dc7Var.k;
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
                if (dc7Var.Q3()) {
                    TLRPC.MessageMedia messageMedia11 = message5.media;
                    if (messageMedia11 instanceof TLRPC.TL_messageMediaGeoLive) {
                        message6.media.period = messageMedia11.period;
                    }
                }
                boolean h3 = dc7Var.h3();
                TLRPC.MessageMedia messageMedia12 = message6.media;
                if (h3) {
                    TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) messageMedia12;
                    TLRPC.TL_messageMediaDice tL_messageMediaDice2 = (TLRPC.TL_messageMediaDice) message5.media;
                    tL_messageMediaDice.value = tL_messageMediaDice2.value;
                    tL_messageMediaDice.flags = tL_messageMediaDice2.flags;
                    tL_messageMediaDice.game_outcome = tL_messageMediaDice2.game_outcome;
                    h7b.v(ohaVar2.currentAccount, true).L();
                } else {
                    TLRPC.Photo photo8 = messageMedia12.photo;
                    if (photo8 != null) {
                        photoSize5 = pg4.y(photo8.sizes, 40, false, null, false);
                        y = (message5 == null || (messageMedia6 = message5.media) == null || (photo7 = messageMedia6.photo) == null) ? photoSize5 : pg4.y(photo7.sizes, 40, false, null, false);
                        tLObject = message6.media.photo;
                    } else {
                        TLRPC.Document document4 = messageMedia12.document;
                        if (document4 != null) {
                            photoSize5 = pg4.y(document4.thumbs, 40, false, null, false);
                            y = (message5 == null || (messageMedia5 = message5.media) == null || (document3 = messageMedia5.document) == null) ? photoSize5 : pg4.y(document3.thumbs, 40, false, null, false);
                            tLObject = message6.media.document;
                        } else {
                            d5d d5dVar3 = messageMedia12.webpage;
                            if (d5dVar3 != null) {
                                TLRPC.Photo photo9 = d5dVar3.photo;
                                if (photo9 != null) {
                                    photoSize5 = pg4.y(photo9.sizes, 40, false, null, false);
                                    y = (message5 == null || (messageMedia4 = message5.media) == null || (d5dVar2 = messageMedia4.webpage) == null || (photo6 = d5dVar2.photo) == null) ? photoSize5 : pg4.y(photo6.sizes, 40, false, null, false);
                                    tLObject = message6.media.webpage.photo;
                                } else {
                                    TLRPC.Document document5 = d5dVar3.document;
                                    if (document5 != null) {
                                        photoSize5 = pg4.y(document5.thumbs, 40, false, null, false);
                                        y = (message5 == null || (messageMedia3 = message5.media) == null || (d5dVar = messageMedia3.webpage) == null || (document2 = d5dVar.document) == null) ? photoSize5 : pg4.y(document2.thumbs, 40, false, null, false);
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
                                        ohaVar2.y0(dc7Var, message5, i, list2, z, i8, message5.params);
                                        i8++;
                                        ohaVar2 = ohaVar2;
                                        list2 = list;
                                    }
                                    return;
                                }
                                ohaVar = ohaVar2;
                                dc7Var2 = dc7Var;
                                z2 = z;
                                boolean z7 = tL_messageMediaPaidMedia2.extended_media.size() > 1;
                                if (i2 < 0 || i2 >= tL_messageMediaPaidMedia2.extended_media.size()) {
                                    return;
                                }
                                whc whcVar = tL_messageMediaPaidMedia2.extended_media.get(i2);
                                if (whcVar instanceof xhc) {
                                    xhc xhcVar9 = (xhc) whcVar;
                                    xhcVar6 = xhcVar9;
                                    messageMedia8 = xhcVar9.media;
                                } else {
                                    xhcVar6 = null;
                                }
                                whc whcVar2 = tL_messageMediaPaidMedia.extended_media.get(i2);
                                if (whcVar2 instanceof xhc) {
                                    xhc xhcVar10 = (xhc) whcVar2;
                                    messageMedia9 = xhcVar10.media;
                                    TLRPC.Photo photo10 = messageMedia9.photo;
                                    if (photo10 != null) {
                                        z6 = z7;
                                        TLRPC.PhotoSize y2 = pg4.y(photo10.sizes, 40, false, null, false);
                                        photoSize = (messageMedia8 == null || (photo5 = messageMedia8.photo) == null) ? y2 : pg4.y(photo5.sizes, 40, false, null, false);
                                        tLObject2 = messageMedia9.photo;
                                        photoSize6 = y2;
                                    } else {
                                        z6 = z7;
                                        TLRPC.Document document6 = messageMedia9.document;
                                        if (document6 != null) {
                                            TLRPC.PhotoSize y3 = pg4.y(document6.thumbs, 40, false, null, false);
                                            if (messageMedia8 == null || (document = messageMedia8.document) == null) {
                                                photoSize7 = y3;
                                                photoSize = photoSize7;
                                            } else {
                                                photoSize7 = y3;
                                                photoSize = pg4.y(document.thumbs, 40, false, null, false);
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
                                    xhcVar7 = xhcVar10;
                                    TLObject tLObject3 = tLObject2;
                                    xhcVar2 = xhcVar6;
                                    tLObject = tLObject3;
                                    z3 = z6;
                                } else {
                                    z3 = z7;
                                    xhcVar2 = xhcVar6;
                                    xhcVar7 = null;
                                    photoSize5 = null;
                                    tLObject = null;
                                    photoSize = null;
                                }
                                if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || !(photoSize5 instanceof TLRPC.TL_photoStrippedSize)) {
                                    xhcVar8 = xhcVar7;
                                    messageMedia7 = messageMedia8;
                                    message2 = message6;
                                } else {
                                    StringBuilder sb2 = new StringBuilder("stripped");
                                    xhcVar8 = xhcVar7;
                                    sb2.append(rh4.o(dc7Var2));
                                    String sb3 = sb2.toString();
                                    if (message5 != null) {
                                        sb = "stripped" + rh4.o(message5);
                                        messageMedia7 = messageMedia8;
                                        message2 = message6;
                                    } else {
                                        StringBuilder m = mob.m(i, "strippedmessage", "_");
                                        messageMedia7 = messageMedia8;
                                        message2 = message6;
                                        m.append(dc7.w0(dc7Var2.k));
                                        m.append("_");
                                        m.append(dc7Var2.r1);
                                        sb = m.toString();
                                    }
                                    zt5.z().O(sb3, sb, au5.f(photoSize, tLObject), z2);
                                }
                                xhcVar = xhcVar8;
                                messageMedia = messageMedia7;
                            }
                        }
                    }
                    z3 = false;
                    photoSize = y;
                    xhcVar2 = null;
                    ohaVar = ohaVar2;
                    dc7Var2 = dc7Var;
                    xhcVar7 = null;
                    z2 = z;
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                    }
                    xhcVar8 = xhcVar7;
                    messageMedia7 = messageMedia8;
                    message2 = message6;
                    xhcVar = xhcVar8;
                    messageMedia = messageMedia7;
                }
            } else if (messageMedia8 instanceof TLRPC.TL_messageMediaWidget) {
                message6.media = messageMedia8;
            }
            ohaVar = ohaVar2;
            dc7Var2 = dc7Var;
            z2 = z;
            xhcVar7 = null;
            photoSize5 = null;
            tLObject = null;
            photoSize = null;
            xhcVar2 = null;
            z3 = false;
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
            }
            xhcVar8 = xhcVar7;
            messageMedia7 = messageMedia8;
            message2 = message6;
            xhcVar = xhcVar8;
            messageMedia = messageMedia7;
        } else {
            ohaVar = ohaVar2;
            dc7Var2 = dc7Var;
            message2 = message6;
            z2 = z;
            messageMedia = messageMedia8;
            xhcVar = null;
            photoSize = null;
            xhcVar2 = null;
            z3 = false;
        }
        if (message5 == null) {
            return;
        }
        String str13 = "s";
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            xhc xhcVar11 = xhcVar2;
            if (messageMedia.photo != null && (messageMedia9 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia9.photo != null) {
                if (messageMedia.ttl_seconds != 0 || dc7Var2.r1 || dc7.q3(message5)) {
                    str11 = "";
                    xhcVar5 = xhcVar;
                    photoSize4 = photoSize;
                } else {
                    boolean z8 = dc7Var2.v1;
                    int i9 = messageMedia.document != null ? z8 ? 8 : 2 : z8 ? 6 : 0;
                    str11 = "";
                    cn7 messagesStorage = ohaVar.getMessagesStorage();
                    xhcVar5 = xhcVar;
                    TLRPC.Photo photo11 = messageMedia.photo;
                    StringBuilder sb4 = new StringBuilder("sent_");
                    photoSize4 = photoSize;
                    sb4.append(message5.peer_id.channel_id);
                    sb4.append("_");
                    sb4.append(message5.id);
                    sb4.append("_");
                    sb4.append(gj3.n(message5.peer_id));
                    sb4.append("_1_");
                    sb4.append(dc7.u1(messageMedia9));
                    messagesStorage.r1(str, photo11, i9, sb4.toString());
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
                                            File file3 = new File(pg4.B(4), str14.concat(".jpg"));
                                            if (messageMedia.ttl_seconds != 0 || ((messageMedia.photo.sizes.size() != 1 && photoSize9.w <= 90 && photoSize9.h <= 90) || z3)) {
                                                i6 = i12;
                                                file2 = new File(pg4.B(4), str15.concat(".jpg"));
                                            } else {
                                                pg4.I(ohaVar.currentAccount);
                                                file2 = pg4.L(photoSize9);
                                                i6 = i12;
                                            }
                                            file3.renameTo(file2);
                                            zt5.z().O(str14, str15, au5.i(photoSize9, messageMedia.photo), z2);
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
                            new File(pg4.B(4), str16.concat(".jpg")).delete();
                            if ("s".equals(photoSize8.type) && photoSize4 != null) {
                                i5 = i6;
                                TLRPC.PhotoSize photoSize10 = photoSize4;
                                messageMedia9.photo.sizes.set(i5, photoSize10);
                                au5 i13 = au5.i(photoSize10, messageMedia.photo);
                                message4 = message;
                                zt5.z().O(str16, i13.q(message4, null, false), i13, z2);
                            }
                            message4 = message;
                            i5 = i6;
                        }
                        i10 = i5 + 1;
                        message5 = message4;
                    }
                }
                TLRPC.Message message7 = message5;
                if (!dc7Var2.R3()) {
                    TLRPC.Message message8 = message2;
                    xhc xhcVar12 = xhcVar5;
                    if (!z3) {
                        message8.message = message7.message;
                        message7.attachPath = message8.attachPath;
                    } else if (xhcVar12 != null && xhcVar11 != null) {
                        xhcVar12.attachPath = xhcVar11.attachPath;
                    }
                    TLRPC.Photo photo12 = messageMedia9.photo;
                    TLRPC.Photo photo13 = messageMedia.photo;
                    photo12.id = photo13.id;
                    photo12.dc_id = photo13.dc_id;
                    photo12.access_hash = photo13.access_hash;
                    return;
                }
                String str17 = dc7Var2.k.attachPath;
                String str18 = hashMap != null ? (String) Map.-EL.getOrDefault(hashMap, "imagePath", null) : null;
                TLRPC.Photo photo14 = messageMedia9.photo;
                TLRPC.Photo photo15 = messageMedia.photo;
                photo14.id = photo15.id;
                photo14.dc_id = photo15.dc_id;
                photo14.access_hash = photo15.access_hash;
                if (str18 != null && str18.startsWith(pg4.B(4).getAbsolutePath())) {
                    File file4 = new File(str18);
                    pg4.I(ohaVar.currentAccount);
                    if (file4.renameTo(pg4.M(messageMedia.photo, null, messageMedia.ttl_seconds != 0, true))) {
                        dc7Var2.z0 = dc7Var2.y0;
                        dc7Var2.y0 = false;
                    }
                }
                TLRPC.Document document7 = message7.media.document;
                if (document7 != null) {
                    TLRPC.MessageMedia messageMedia13 = dc7Var2.k.media;
                    messageMedia13.flags |= 16;
                    messageMedia13.document = document7;
                }
                if (str17 == null || !str17.startsWith(pg4.B(4).getAbsolutePath())) {
                    TLRPC.Message message9 = message2;
                    xhc xhcVar13 = xhcVar5;
                    if (xhcVar13 != null) {
                        xhcVar13.attachPath = str17;
                        return;
                    } else {
                        message7.attachPath = str17;
                        message7.message = message9.message;
                        return;
                    }
                }
                File file5 = new File(str17);
                pg4.I(ohaVar.currentAccount);
                File M2 = pg4.M(messageMedia.document, null, messageMedia.ttl_seconds != 0, true);
                if (file5.renameTo(M2)) {
                    TLRPC.Message message10 = message2;
                    xhc xhcVar14 = xhcVar5;
                    dc7Var2.z0 = dc7Var2.y0;
                    dc7Var2.y0 = false;
                    String str19 = str11;
                    if (xhcVar14 != null) {
                        xhcVar14.attachPath = str19;
                        return;
                    } else {
                        message10.attachPath = str19;
                        return;
                    }
                }
                xhc xhcVar15 = xhcVar5;
                if (file5.exists()) {
                    if (xhcVar5 != null) {
                        xhcVar15.attachPath = str17;
                    } else {
                        message7.attachPath = str17;
                    }
                } else if (xhcVar15 == null) {
                    dc7Var2.y0 = false;
                }
                if (xhcVar15 == null) {
                    dc7Var2.z0 = M2.exists();
                }
                message7.message = message2.message;
                return;
            }
        }
        xhc xhcVar16 = xhcVar;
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
                k3c k3cVar = messageMedia14.geo;
                k3c k3cVar2 = message11.media.geo;
                k3cVar.lat = k3cVar2.lat;
                k3cVar._long = k3cVar2._long;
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
        if (messageMedia.ttl_seconds == 0 && ((ydfVar = dc7Var2.r0) == null || (ydfVar.H == null && TextUtils.isEmpty(ydfVar.C) && dc7Var2.r0.I == null))) {
            boolean Z4 = dc7.Z4(message5);
            if (Z4 || dc7.H3(message5)) {
                str2 = "";
                if (dc7.G3(messageMedia.document, false) == dc7.G3(messageMedia9.document, false)) {
                    if (dc7Var2.r1 || dc7.q3(message5)) {
                        str3 = ".jpg";
                        messageMedia2 = messageMedia;
                        xhcVar3 = xhcVar16;
                    } else {
                        dc7 dc7Var4 = new dc7(ohaVar.currentAccount, message5, false, false);
                        cn7 messagesStorage2 = ohaVar.getMessagesStorage();
                        TLRPC.Document document8 = messageMedia.document;
                        xhcVar3 = xhcVar16;
                        StringBuilder sb5 = new StringBuilder("sent_");
                        str3 = ".jpg";
                        messageMedia2 = messageMedia;
                        sb5.append(message5.peer_id.channel_id);
                        sb5.append("_");
                        sb5.append(message5.id);
                        sb5.append("_");
                        sb5.append(gj3.n(message5.peer_id));
                        sb5.append("_");
                        sb5.append(dc7Var4.D);
                        sb5.append("_");
                        sb5.append(dc7Var4.a2());
                        messagesStorage2.r1(str, document8, 2, sb5.toString());
                    }
                    if (Z4) {
                        message5.attachPath = message11.attachPath;
                    }
                    messageMedia = messageMedia2;
                }
            } else {
                str2 = "";
            }
            str3 = ".jpg";
            messageMedia2 = messageMedia;
            xhcVar3 = xhcVar16;
            if (!dc7.f5(message5) && !dc7.w4(message5) && !dc7Var2.r1 && !dc7.q3(message5)) {
                dc7 dc7Var5 = new dc7(ohaVar.currentAccount, message5, false, false);
                messageMedia = messageMedia2;
                ohaVar.getMessagesStorage().r1(str, messageMedia.document, 1, "sent_" + message5.peer_id.channel_id + "_" + message5.id + "_" + gj3.n(message5.peer_id) + "_" + dc7Var5.D + "_" + dc7Var5.a2());
            }
            messageMedia = messageMedia2;
        } else {
            str2 = "";
            str3 = ".jpg";
            xhcVar3 = xhcVar16;
        }
        TLRPC.Photo photo16 = messageMedia9.video_cover;
        if (photo16 == null || (photo = messageMedia.video_cover) == null) {
            boolean z9 = z2;
            str4 = str;
            String str20 = str3;
            TLRPC.PhotoSize y4 = pg4.y(messageMedia9.document.thumbs, ex7.q5, false, null, false);
            TLRPC.PhotoSize y5 = pg4.y(messageMedia.document.thumbs, ex7.q5, false, null, false);
            if (y4 != null && (fileLocation2 = y4.location) != null && fileLocation2.volume_id == -2147483648L && y5 != null && y5.location != null && !(y5 instanceof TLRPC.TL_photoSizeEmpty) && !(y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                String str21 = y4.location.volume_id + "_" + y4.location.local_id;
                String str22 = y5.location.volume_id + "_" + y5.location.local_id;
                if (!str21.equals(str22)) {
                    new File(pg4.B(4), str21.concat(str20)).renameTo(new File(pg4.B(4), str22.concat(str20)));
                    zt5.z().O(str21, str22, au5.c(y5, messageMedia.document), z9);
                    y4.location = y5.location;
                    y4.size = y5.size;
                }
            } else if (y5 != null && y4 != null && dc7.J4(message5) && (fileLocation = y4.location) != null) {
                y5.location = fileLocation;
            } else if (y4 == null || (y4.location instanceof TLRPC.TL_fileLocationUnavailable) || (y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                messageMedia9.document.thumbs = messageMedia.document.thumbs;
            }
        } else {
            pg4.y(photo16.sizes, 40, false, null, false);
            TLRPC.PhotoSize y6 = pg4.y(photo.sizes, 40, false, null, false);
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
                                            File file6 = new File(pg4.B(4), sb7.concat(str9));
                                            if (messageMedia.ttl_seconds != 0 || ((photo.sizes.size() != 1 && photoSize12.w <= 90 && photoSize12.h <= 90) || z3)) {
                                                file = new File(pg4.B(4), str23.concat(str9));
                                            } else {
                                                pg4.I(ohaVar.currentAccount);
                                                file = pg4.M(photoSize12, null, true, true);
                                            }
                                            file6.renameTo(file);
                                            z4 = z;
                                            zt5.z().O(sb7, str23, au5.i(photoSize12, photo), z4);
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
                            ohaVar = this;
                        }
                        z4 = z2;
                        photo3 = photo16;
                        photoSize3 = y6;
                        i3 = i14;
                        str9 = str3;
                        String str24 = photoSize11.location.volume_id + "_" + photoSize11.location.local_id;
                        new File(pg4.B(4), str24.concat(str9)).delete();
                        if (str13.equals(photoSize11.type) && photoSize3 != null) {
                            photo2 = photo3;
                            i14 = i3;
                            photo2.sizes.set(i14, photoSize3);
                            au5 i16 = au5.i(photoSize3, photo);
                            str7 = str13;
                            photoSize2 = photoSize3;
                            zt5.z().O(str24, i16.q(message5, null, false), i16, z4);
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
                    ohaVar = this;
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
            u0c u0cVar = messageMedia9.document.attributes.get(i17);
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                bArr = u0cVar.waveform;
                break;
            }
            i17++;
        }
        messageMedia9.document.attributes = messageMedia.document.attributes;
        if (bArr != null) {
            for (int i18 = 0; i18 < messageMedia9.document.attributes.size(); i18++) {
                u0c u0cVar2 = messageMedia9.document.attributes.get(i18);
                if (u0cVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                    u0cVar2.waveform = bArr;
                    u0cVar2.flags |= 4;
                }
            }
        }
        TLRPC.Document document11 = messageMedia9.document;
        TLRPC.Document document12 = messageMedia.document;
        document11.size = document12.size;
        document11.mime_type = document12.mime_type;
        if ((message5.flags & 4) == 0 && ((message5.out || message5.dialog_id == getUserConfig().e()) && !dc7.o4(message5))) {
            boolean a4 = dc7.a4(messageMedia.document);
            TLRPC.Document document13 = messageMedia.document;
            if (a4) {
                if (dc7.j3(document13) ? getMessagesController().r4.c1.f : true) {
                    getMediaDataController().c(messageMedia.document, message5.date, true);
                }
            } else if (dc7.H4(document13) || dc7.W2(messageMedia.document, true)) {
                zz6 mediaDataController = getMediaDataController();
                TLRPC.Document document14 = messageMedia.document;
                int i19 = message5.date;
                message3 = message5;
                str5 = str2;
                mediaDataController.d(0, message3, document14, i19, false);
                xhcVar4 = xhcVar3;
                str6 = xhcVar3 == null ? xhcVar4.attachPath : message11.attachPath;
                if (str6 != null || !str6.startsWith(pg4.B(4).getAbsolutePath()) || dc7.G3(messageMedia.document, false)) {
                    if (xhcVar4 == null) {
                        xhcVar4.attachPath = str6;
                        return;
                    } else {
                        message3.attachPath = str6;
                        message3.message = message11.message;
                        return;
                    }
                }
                File file7 = new File(str6);
                pg4.I(this.currentAccount);
                File M3 = pg4.M(messageMedia.document, null, messageMedia.ttl_seconds != 0, true);
                if (!file7.renameTo(M3)) {
                    if (file7.exists()) {
                        if (xhcVar4 != null) {
                            xhcVar4.attachPath = str6;
                        } else {
                            message3.attachPath = str6;
                        }
                        dc7Var3 = dc7Var;
                    } else {
                        dc7Var3 = dc7Var;
                        if (xhcVar4 == null) {
                            dc7Var3.y0 = false;
                        }
                    }
                    if (xhcVar4 == null) {
                        dc7Var3.z0 = M3.exists();
                    }
                    message3.message = message11.message;
                    return;
                }
                if (dc7.Z4(message3)) {
                    dc7Var.y0 = true;
                    return;
                }
                dc7Var.z0 = dc7Var.y0;
                dc7Var.y0 = false;
                if (xhcVar4 != null) {
                    xhcVar4.attachPath = str5;
                } else {
                    message11.attachPath = str5;
                }
                if (str4 != null) {
                    String str25 = str4;
                    if (str25.startsWith("http")) {
                        cn7 messagesStorage3 = getMessagesStorage();
                        String file8 = M3.toString();
                        TLRPC.Document document15 = messageMedia9.document;
                        messagesStorage3.getClass();
                        if (str25.length() != 0) {
                            if ((file8 == null || file8.length() == 0) && document15 == null) {
                                return;
                            }
                            messagesStorage3.a.b(new f57(messagesStorage3, document15, str25, file8, (byte) 12));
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
        xhcVar4 = xhcVar3;
        if (xhcVar3 == null) {
        }
        if (str6 != null) {
        }
        if (xhcVar4 == null) {
        }
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = zt5.H(str, uri, nm.b1(z), nm.b1(z), true);
        if (H == null) {
            H = zt5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = zt5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = zt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 99, false, 101, 101, false);
        } else {
            X = zt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 80, false, 101, 101, false);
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

    public final void z0(aha ahaVar, TLRPC.InputMedia inputMedia, b6c b6cVar, String str) {
        int i = ex7.Y1;
        byte b = 1;
        if (inputMedia == null) {
            if (b6cVar != null) {
                TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                        break;
                    }
                    if (tL_messages_sendEncryptedMultiMedia.files.get(i2) == b6cVar) {
                        e0((TLRPC.Message) ahaVar.z.get(i2), ahaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    }
                    i2++;
                }
                s0(ahaVar, false);
                return;
            }
            return;
        }
        i7e i7eVar = new i7e();
        i7eVar.media = inputMedia;
        TLMethod tLMethod = ahaVar.c;
        if (tLMethod instanceof v5e) {
            v5e v5eVar = (v5e) tLMethod;
            i7eVar.peer = v5eVar.peer;
            int i3 = 0;
            while (true) {
                if (i3 >= v5eVar.multi_media.size()) {
                    break;
                }
                if (v5eVar.multi_media.get(i3).media == inputMedia) {
                    e0((TLRPC.Message) ahaVar.z.get(i3), ahaVar.H);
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
                    i7eVar.peer = tL_messages_sendMedia.peer;
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= tL_inputMediaPaidMedia.extended_media.size()) {
                            break;
                        }
                        if (tL_inputMediaPaidMedia.extended_media.get(i4) == inputMedia) {
                            e0((TLRPC.Message) ahaVar.z.get(i4), ahaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i4++;
                    }
                } else {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                    TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                    if (inputMedia3 instanceof TLRPC.TL_inputMediaPoll) {
                        i7eVar.peer = tL_messages_sendMedia2.peer;
                        int a = mr8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= ahaVar.C.size()) {
                                break;
                            }
                            if (((Integer) ahaVar.C.get(i5)).intValue() == a) {
                                e0((TLRPC.Message) ahaVar.z.get(i5), ahaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
            if (tLMethod instanceof wwd) {
                wwd wwdVar = (wwd) tLMethod;
                TLRPC.InputMedia inputMedia4 = wwdVar.media;
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    i7eVar.peer = wwdVar.peer;
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                            break;
                        }
                        if (tL_inputMediaPaidMedia2.extended_media.get(i6) == inputMedia) {
                            e0((TLRPC.Message) ahaVar.z.get(i6), ahaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i6++;
                    }
                } else {
                    wwd wwdVar2 = (wwd) tLMethod;
                    TLRPC.InputMedia inputMedia5 = wwdVar2.media;
                    if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                        i7eVar.peer = wwdVar2.peer;
                        int a2 = mr8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                        int i7 = 0;
                        while (true) {
                            if (i7 >= ahaVar.C.size()) {
                                break;
                            }
                            if (((Integer) ahaVar.C.get(i7)).intValue() == a2) {
                                e0((TLRPC.Message) ahaVar.z.get(i7), ahaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i7++;
                        }
                    }
                }
            }
        }
        getConnectionsManager().sendRequest(i7eVar, new iga(this, inputMedia, ahaVar, b));
    }
}
