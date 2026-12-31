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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hba extends jh0 implements ss7 {
    public static final tq3 M = new tq3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile hba[] O;
    public final bm6 H;
    public final HashMap I;
    public final HashMap J;
    public final sq K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final bm6 f;
    public final bm6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final bm6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new hba[4];
    }

    public hba(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new bm6();
        this.h = new bm6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new bm6();
        this.y = new HashMap();
        this.H = new bm6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new sq(new g88(this, (byte) 23));
        this.L = new HashMap();
        pm.h3(new d5a(this, (byte) 9));
    }

    public static void A0(fac facVar, SerializedData serializedData) {
        mfc mfcVar = facVar.media;
        if (mfcVar == null) {
            new vfc();
            serializedData.writeInt32(1038967584);
        } else {
            mfcVar.serializeToStream(serializedData);
        }
        String str = facVar.message;
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        String str2 = facVar.attachPath;
        serializedData.writeString(str2 != null ? str2 : "");
        int size = facVar.entities.size();
        serializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            facVar.entities.get(i).serializeToStream(serializedData);
        }
    }

    public static hba B(int i) {
        hba hbaVar;
        hba hbaVar2 = O[i];
        if (hbaVar2 != null) {
            return hbaVar2;
        }
        synchronized (hba.class) {
            hbaVar = O[i];
            if (hbaVar == null) {
                hba[] hbaVarArr = O;
                hba hbaVar3 = new hba(i);
                hbaVarArr[i] = hbaVar3;
                hbaVar = hbaVar3;
            }
        }
        return hbaVar;
    }

    public static String C(l5 l5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF Y1 = hc2.Y1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                le4.I(l5Var.a);
                File M2 = le4.M(photoSize, null, z2, true);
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
        return String.format(Locale.US, z ? "%d_%d@%d_%d_b" : "%d_%d@%d_%d", Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (Y1.x / pm.p)), Integer.valueOf((int) (Y1.y / pm.p)));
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
        CharSequence q1 = pm.q1(charSequence);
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
    public static void J(ArrayList arrayList, final long j, boolean z, boolean z2, boolean z3, final l5 l5Var, long j2, final z77 z77Var, final woc wocVar, final z77 z77Var2, final z77 z77Var3, final boolean z4, final int i, final int i2, final e0d e0dVar, final nu1 nu1Var, final v8a v8aVar, final long j3, final boolean z5, final long j4, final long j5, final ha7 ha7Var, final tn8 tn8Var, boolean z6, lh3 lh3Var, final boolean z7) {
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
        hs6 hs6Var;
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
        bmf bmfVar;
        int i7;
        String str9;
        String str10;
        ArrayList arrayList3;
        long j9;
        boolean z10;
        l5 l5Var2;
        String str11;
        String str12;
        String str13;
        File file;
        String str14;
        Object obj;
        String str15;
        Object obj2;
        bmf bmfVar2;
        long j10;
        String str16;
        boolean z11;
        TLRPC.TL_document tL_document;
        String str17;
        String str18;
        gba gbaVar;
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
        final bmf bmfVar3;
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
        gba gbaVar2;
        int i13;
        int i14;
        TLRPC.PhotoSize photoSize2;
        String str24;
        TLRPC.TL_document tL_document2;
        bmf bmfVar4;
        bmf bmfVar5;
        qvb qvbVar;
        int i15;
        int i16;
        TLRPC.FileLocation fileLocation;
        Bitmap decodeFile2;
        hs6 hs6Var2;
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
        gba gbaVar3;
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
        l5 l5Var3 = l5Var;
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
            gba gbaVar4 = (gba) arrayList7.get(i25);
            if (gbaVar4.c != null && gbaVar4.p && gbaVar4.q) {
                File file5 = new File(gbaVar4.c);
                File file6 = new File(le4.B(4), "-2147483648_" + oia.p() + ".jpeg");
                long j13 = gbaVar4.z;
                try {
                    if (TextUtils.isEmpty(gbaVar4.b)) {
                        m(0L, j13, file5, file6);
                        gbaVar4.c = file6.getAbsolutePath();
                        Pair N0 = pm.N0(file6);
                        if (((Integer) N0.first).intValue() != 0 && (decodeFile3 = BitmapFactory.decodeFile(file6.getAbsolutePath())) != null) {
                            int intValue = ((Integer) N0.second).intValue();
                            Matrix matrix = new Matrix();
                            matrix.postScale(intValue == 1 ? -1.0f : 1.0f, intValue == 2 ? -1.0f : 1.0f, decodeFile3.getWidth() / 2.0f, decodeFile3.getHeight() / 2.0f);
                            matrix.postRotate(((Integer) N0.first).intValue());
                            Bitmap createBitmap = Bitmap.createBitmap(decodeFile3, 0, 0, decodeFile3.getWidth(), decodeFile3.getHeight(), matrix, true);
                            File file7 = new File(le4.B(4), "-2147483648_" + oia.p() + ".jpeg");
                            createBitmap.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file7));
                            gbaVar4.c = file7.getAbsolutePath();
                            file6.delete();
                        }
                    } else {
                        gbaVar4.c = gbaVar4.b;
                    }
                    gbaVar4.k = null;
                    gbaVar4.o = false;
                    gbaVar4.p = false;
                } catch (Exception e) {
                    qe4.f(e);
                }
            }
            i25++;
        }
        boolean B = nth.B(j);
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
                gba gbaVar5 = (gba) arrayList7.get(i26);
                if (gbaVar5.l == null && !gbaVar5.o && gbaVar5.k == null) {
                    ds6 ds6Var = gbaVar5.y;
                    if (ds6Var != null && gbaVar5.x) {
                        ds6Var.l();
                        String str53 = gbaVar5.y.h;
                        if (str53 != null) {
                            gbaVar5.c = str53;
                        }
                    }
                    String str54 = gbaVar5.c;
                    if (str54 != null || (uri5 = gbaVar5.a) == null) {
                        str46 = str54;
                    } else {
                        str54 = pm.V0(uri5);
                        str46 = gbaVar5.a.toString();
                    }
                    if (str54 == null || gbaVar5.h > 0) {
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
                        if (arrayList7.size() > r5 || ((z15 && !w0(null, str54)) || !TextUtils.isEmpty(gbaVar5.d))) {
                            gbaVar5.s = r5;
                            str47 = null;
                            if (str54 != null) {
                                File file8 = new File(str54);
                                StringBuilder t = of4.t(str46);
                                t.append(file8.length());
                                t.append(str52);
                                t.append(file8.lastModified());
                                str48 = t.toString();
                            } else {
                                str48 = str47;
                            }
                            if (z14 && gbaVar5.h == 0 && !z3) {
                                boolean z17 = gbaVar5.x;
                                int i27 = z17 ? !z14 ? 6 : 7 : !z14 ? 0 : 3;
                                if (gbaVar5.q) {
                                    i24 = z17 ? 6 : 0;
                                } else {
                                    if (gbaVar5.p) {
                                        if (z17) {
                                            i24 = 8;
                                        } else {
                                            i27 = 2;
                                        }
                                    }
                                    i02 = wi7.c0(l5Var3.a).i0(i27, str48);
                                    if (i02 != null) {
                                        Object obj17 = i02[0];
                                        if (obj17 instanceof TLRPC.TL_photo) {
                                            TLRPC.TL_photo tL_photo5 = (TLRPC.TL_photo) obj17;
                                            str50 = (String) i02[1];
                                            r3 = tL_photo5;
                                            if (r3 == 0 && gbaVar5.a != null && (i03 = wi7.c0(l5Var3.a).i0(i27, pm.V0(gbaVar5.a))) != null) {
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
                                            gbaVar3 = gbaVar5;
                                            v(l5Var3, z16, tL_photo4, gbaVar5.c, gbaVar5.a, 0L, gbaVar5.x);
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
                                    gbaVar3 = gbaVar5;
                                    v(l5Var3, z16, tL_photo4, gbaVar5.c, gbaVar5.a, 0L, gbaVar5.x);
                                }
                                i27 = i24;
                                i02 = wi7.c0(l5Var3.a).i0(i27, str48);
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
                                gbaVar3 = gbaVar5;
                                v(l5Var3, z16, tL_photo4, gbaVar5.c, gbaVar5.a, 0L, gbaVar5.x);
                            } else {
                                str44 = str51;
                                str45 = str52;
                                gbaVar3 = gbaVar5;
                                z16 = z14;
                                i23 = i26;
                                tL_photo4 = null;
                                str49 = null;
                            }
                            boolean z18 = z16;
                            eba ebaVar = new eba();
                            hashMap5.put(gbaVar3, ebaVar);
                            if (tL_photo4 != null) {
                                ebaVar.b = str49;
                                ebaVar.a = tL_photo4;
                                l5Var3 = l5Var;
                                B = z18;
                            } else {
                                ebaVar.c = new CountDownLatch(1);
                                ThreadPoolExecutor threadPoolExecutor = N;
                                jf7 jf7Var = new jf7((Object) ebaVar, (Object) l5Var, (Object) gbaVar3, z18, (byte) 14);
                                l5Var3 = l5Var;
                                B = z18;
                                threadPoolExecutor.execute(jf7Var);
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
                    if (!sq5.Z(gbaVar5.a, gbaVar5.c)) {
                        if (str54 == null && (uri4 = gbaVar5.a) != null && (MediaController.F(uri4) || (z15 = MediaController.L(gbaVar5.a)))) {
                            boolean z19 = true;
                            if (arrayList7.size() > 1) {
                                str47 = null;
                            } else if (z15) {
                                str47 = null;
                            } else {
                                str47 = null;
                            }
                            gbaVar5.s = z19;
                            if (str54 != null) {
                            }
                            if (z14) {
                            }
                            str44 = str51;
                            str45 = str52;
                            gbaVar3 = gbaVar5;
                            z16 = z14;
                            i23 = i26;
                            tL_photo4 = null;
                            str49 = null;
                            boolean z182 = z16;
                            eba ebaVar2 = new eba();
                            hashMap5.put(gbaVar3, ebaVar2);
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
                        gbaVar3 = gbaVar5;
                        z16 = z14;
                        i23 = i26;
                        tL_photo4 = null;
                        str49 = null;
                        boolean z1822 = z16;
                        eba ebaVar22 = new eba();
                        hashMap5.put(gbaVar3, ebaVar22);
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
            final gba gbaVar6 = (gba) arrayList7.get(i29);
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
                hs6Var = gbaVar6.l;
                i4 = i29;
                arrayList2 = arrayList8;
                ArrayList arrayList13 = arrayList9;
                hashMap2 = hashMap;
                i5 = size2;
                ArrayList arrayList14 = arrayList10;
                if (hs6Var == null && gbaVar6.k == null) {
                    ArrayList arrayList15 = arrayList11;
                    String str58 = str;
                    if (hs6Var.H) {
                        HashMap hashMap6 = new HashMap();
                        TLRPC.Document document = gbaVar6.l.J;
                        if (document instanceof TLRPC.TL_document) {
                            tL_document3 = (TLRPC.TL_document) document;
                            le4.I(l5Var3.a);
                            file2 = le4.N(tL_document3, true);
                        } else {
                            file2 = new File(le4.B(4), Utilities.a(gbaVar6.l.C) + "." + sq5.x(gbaVar6.l.C, "jpg"));
                            tL_document3 = null;
                        }
                        if (tL_document3 == null) {
                            TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                            str43 = str2;
                            tL_document5.id = 0L;
                            tL_document5.file_reference = new byte[0];
                            tL_document5.date = ConnectionsManager.getInstance(l5Var3.a).getCurrentTime();
                            mvb mvbVar = new mvb();
                            mvbVar.file_name = "animation.gif";
                            tL_document5.attributes.add(mvbVar);
                            tL_document5.size = gbaVar6.l.G;
                            tL_document5.dc_id = 0;
                            if (z || !file2.toString().endsWith("mp4")) {
                                tL_document5.mime_type = "image/gif";
                            } else {
                                tL_document5.mime_type = "video/mp4";
                                tL_document5.attributes.add(new kvb());
                            }
                            if (file2.exists()) {
                                file3 = file2;
                            } else {
                                file3 = null;
                                file2 = null;
                            }
                            if (file2 == null) {
                                file4 = new File(le4.B(4), Utilities.a(gbaVar6.l.D) + "." + sq5.x(gbaVar6.l.D, "jpg"));
                                if (!file4.exists()) {
                                    file4 = null;
                                }
                            } else {
                                file4 = file2;
                            }
                            if (file4 != null) {
                                if (!B) {
                                    try {
                                        if (gbaVar6.h == 0) {
                                            i22 = ws7.q5;
                                            if (file4.getAbsolutePath().endsWith("mp4")) {
                                                String absolutePath = file4.getAbsolutePath();
                                                float f = i22;
                                                H = sq5.H(absolutePath, null, f, f, true);
                                            } else {
                                                H = q(1, file4.getAbsolutePath());
                                            }
                                            if (H != null) {
                                                float f2 = i22;
                                                TLRPC.PhotoSize V = sq5.V(H, f2, f2, i22 > 90 ? 80 : 55, B);
                                                if (V != null) {
                                                    tL_document5.thumbs.add(V);
                                                    tL_document5.flags |= 1;
                                                }
                                                H.recycle();
                                            }
                                        }
                                    } catch (Exception e2) {
                                        qe4.f(e2);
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
                                hs6 hs6Var3 = gbaVar6.l;
                                tL_photoSize.w = hs6Var3.E;
                                tL_photoSize.h = hs6Var3.F;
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
                        String str59 = gbaVar6.l.C;
                        if (file3 != null) {
                            str59 = file3.toString();
                        }
                        String str60 = str59;
                        String str61 = gbaVar6.l.C;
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
                        l5Var3 = l5Var;
                        pm.h3(new v9a(z77Var, wocVar, l5Var, tL_document4, str60, hashMap6, gbaVar6, j, z77Var2, z77Var3, z4, i, i2, e0dVar, nu1Var, v8aVar, z20, j3, z5, j4, j5, ha7Var, tn8Var));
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
                        TLRPC.Photo photo = hs6Var.K;
                        TLRPC.TL_photo tL_photo6 = photo instanceof TLRPC.TL_photo ? (TLRPC.TL_photo) photo : null;
                        if (tL_photo6 == null) {
                            File file9 = new File(le4.B(4), Utilities.a(gbaVar6.l.C) + "." + sq5.x(gbaVar6.l.C, "jpg"));
                            if (!file9.exists() || file9.length() == 0) {
                                uri3 = null;
                            } else {
                                hba B2 = B(l5Var3.a);
                                String file10 = file9.toString();
                                uri3 = null;
                                tL_photo6 = B2.z(file10, null, false);
                                if (tL_photo6 != null) {
                                    z13 = false;
                                    if (tL_photo6 == null) {
                                        File file11 = new File(le4.B(4), Utilities.a(gbaVar6.l.D) + "." + sq5.x(gbaVar6.l.D, "jpg"));
                                        if (file11.exists()) {
                                            tL_photo6 = B(l5Var3.a).z(file11.toString(), uri3, false);
                                        }
                                        if (tL_photo6 == null) {
                                            tL_photo6 = new TLRPC.TL_photo();
                                            tL_photo6.date = ConnectionsManager.getInstance(l5Var3.a).getCurrentTime();
                                            tL_photo6.file_reference = new byte[0];
                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                            hs6 hs6Var4 = gbaVar6.l;
                                            tL_photoSize2.w = hs6Var4.E;
                                            tL_photoSize2.h = hs6Var4.F;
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
                        String str62 = gbaVar6.l.C;
                        if (str62 != null) {
                            hashMap7.put("originalPath", str62);
                        }
                        if (z2) {
                            int i30 = i3 + 1;
                            hashMap7.put("groupId", String.valueOf(j7));
                            if (z6) {
                                i21 = i4;
                            } else {
                                if (tn8Var == null && i30 == 10) {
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
                        l5Var3 = l5Var;
                        pm.h3(new Runnable() { // from class: w9a
                            @Override // java.lang.Runnable
                            public final void run() {
                                z77 z77Var4 = z77.this;
                                woc wocVar2 = wocVar;
                                l5 l5Var4 = l5Var;
                                TLRPC.TL_photo tL_photo8 = tL_photo7;
                                boolean z22 = z21;
                                gba gbaVar7 = gbaVar6;
                                HashMap hashMap8 = hashMap7;
                                if (z77Var4 != null || wocVar2 != null) {
                                    hba.B(l5Var4.a).s(z77Var4, wocVar2, tL_photo8, null, null, z22 ? gbaVar7.l.C : null, null, hashMap8, false, gbaVar7.u, null);
                                    return;
                                }
                                fba e3 = fba.e(null, gbaVar7.d, null, tL_photo8, null, null, null, null, null, null, j, z22 ? gbaVar7.l.C : null, z77Var2, z77Var3, null, true, null, gbaVar7.i, null, hashMap8, z4, i, i2, gbaVar7.h, null, null, false, gbaVar7.u);
                                e3.H = e0dVar;
                                e3.J = nu1Var;
                                e3.K = v8aVar;
                                e3.Q = j3;
                                e3.L = z5;
                                e3.S = j4;
                                e3.T = j5;
                                e3.V = ha7Var;
                                e3.k = gbaVar7.B;
                                e3.j = tn8Var;
                                hba.B(l5Var4.a).q0(e3);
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
                    if ((gbaVar6.o && gbaVar6.k == null) || (gbaVar6.p && gbaVar6.q)) {
                        String str63 = gbaVar6.c;
                        if (str63 != null || (uri2 = gbaVar6.a) == null) {
                            str25 = str63;
                            str26 = str25;
                        } else {
                            str26 = (Build.VERSION.SDK_INT < 30 || !"content".equals(uri2.getScheme())) ? pm.V0(gbaVar6.a) : null;
                            str25 = gbaVar6.a.toString();
                        }
                        if (lh3Var == null || gbaVar6.a == null || !lh3Var.B0().hasMimeType("image/png")) {
                            str27 = "";
                            str28 = str25;
                            str29 = str7;
                            str30 = str6;
                        } else {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                InputStream openInputStream = a.b.getContentResolver().openInputStream(gbaVar6.a);
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                                    StringBuilder sb = new StringBuilder();
                                    str30 = str6;
                                    try {
                                        sb.append(str30);
                                        sb.append(oia.p());
                                        str29 = str7;
                                        try {
                                            sb.append(str29);
                                            str27 = "";
                                            try {
                                                str28 = str25;
                                                try {
                                                    File file12 = new File(le4.B(4), sb.toString());
                                                    fileOutputStream = new FileOutputStream(file12);
                                                    try {
                                                        decodeStream.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
                                                        oia.z();
                                                        gbaVar6.a = Uri.fromFile(file12);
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
                                                            qe4.f(th);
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
                                                    qe4.f(th);
                                                    if (inputStream != null) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str28 = str25;
                                                inputStream = openInputStream;
                                                fileOutputStream = null;
                                                qe4.f(th);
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
                            if (!sq5.Z(gbaVar6.a, gbaVar6.c)) {
                                if (gbaVar6.s || str26 == null) {
                                    str31 = str3;
                                } else {
                                    str31 = str3;
                                    if ((str26.endsWith(str31) || str26.endsWith(str29)) && gbaVar6.h <= 0) {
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
                                            arrayList6.add(gbaVar6.a);
                                            arrayList11.add(gbaVar6.d);
                                            arrayList17.add(gbaVar6.i);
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
                                                StringBuilder t2 = of4.t(str33);
                                                t2.append(file13.length());
                                                str34 = str4;
                                                t2.append(str34);
                                                t2.append(file13.lastModified());
                                                str35 = t2.toString();
                                            } else {
                                                str34 = str4;
                                                str35 = null;
                                            }
                                            if (hashMap3 != null) {
                                                eba ebaVar3 = (eba) hashMap3.get(gbaVar6);
                                                TLRPC.TL_photo tL_photo8 = ebaVar3.a;
                                                String str64 = ebaVar3.b;
                                                if (tL_photo8 == null) {
                                                    try {
                                                        ebaVar3.c.await();
                                                    } catch (Exception e3) {
                                                        qe4.f(e3);
                                                    }
                                                    tL_photo3 = ebaVar3.a;
                                                    str40 = ebaVar3.b;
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
                                                if (z9 || gbaVar6.h != 0 || z3) {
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
                                                    int i32 = gbaVar6.x ? !z9 ? 6 : 7 : !z9 ? 0 : 3;
                                                    Object[] i04 = wi7.c0(l5Var3.a).i0(i32, str35);
                                                    String str65 = str35;
                                                    if (i04 != null) {
                                                        Object obj18 = i04[0];
                                                        hashMap3 = hashMap3;
                                                        if (obj18 instanceof TLRPC.TL_photo) {
                                                            tL_photo = (TLRPC.TL_photo) obj18;
                                                            i18 = 1;
                                                            str41 = (String) i04[1];
                                                            if (tL_photo == null && gbaVar6.a != null && (i0 = wi7.c0(l5Var3.a).i0(i32, pm.V0(gbaVar6.a))) != null) {
                                                                obj15 = i0[0];
                                                                if (obj15 instanceof TLRPC.TL_photo) {
                                                                    tL_photo = (TLRPC.TL_photo) obj15;
                                                                    str39 = (String) i0[i18];
                                                                    String str66 = gbaVar6.c;
                                                                    Uri uri6 = gbaVar6.a;
                                                                    str3 = str31;
                                                                    str37 = str34;
                                                                    str9 = str30;
                                                                    str38 = str65;
                                                                    obj14 = "originalPath";
                                                                    i17 = i18;
                                                                    str36 = str32;
                                                                    obj11 = "1";
                                                                    obj13 = "groupId";
                                                                    l5Var3 = l5Var;
                                                                    obj12 = "final";
                                                                    v(l5Var3, z9, tL_photo, str66, uri6, 0L, false);
                                                                }
                                                            }
                                                            str39 = str41;
                                                            String str662 = gbaVar6.c;
                                                            Uri uri62 = gbaVar6.a;
                                                            str3 = str31;
                                                            str37 = str34;
                                                            str9 = str30;
                                                            str38 = str65;
                                                            obj14 = "originalPath";
                                                            i17 = i18;
                                                            str36 = str32;
                                                            obj11 = "1";
                                                            obj13 = "groupId";
                                                            l5Var3 = l5Var;
                                                            obj12 = "final";
                                                            v(l5Var3, z9, tL_photo, str662, uri62, 0L, false);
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
                                                    String str6622 = gbaVar6.c;
                                                    Uri uri622 = gbaVar6.a;
                                                    str3 = str31;
                                                    str37 = str34;
                                                    str9 = str30;
                                                    str38 = str65;
                                                    obj14 = "originalPath";
                                                    i17 = i18;
                                                    str36 = str32;
                                                    obj11 = "1";
                                                    obj13 = "groupId";
                                                    l5Var3 = l5Var;
                                                    obj12 = "final";
                                                    v(l5Var3, z9, tL_photo, str6622, uri622, 0L, false);
                                                }
                                                if (tL_photo == null) {
                                                    TLRPC.TL_photo z22 = B(l5Var3.a).z(gbaVar6.c, gbaVar6.a, false);
                                                    if (z9 && gbaVar6.r) {
                                                        new File(gbaVar6.c).delete();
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
                                                ArrayList arrayList18 = gbaVar6.j;
                                                ?? r0 = (arrayList18 == null || arrayList18.isEmpty()) ? 0 : i17;
                                                tL_photo2.has_stickers = r0;
                                                if (r0 != 0) {
                                                    SerializedData serializedData = new SerializedData((gbaVar6.j.size() * 20) + 4);
                                                    serializedData.writeInt32(gbaVar6.j.size());
                                                    for (int i33 = 0; i33 < gbaVar6.j.size(); i33++) {
                                                        ((c1c) gbaVar6.j.get(i33)).serializeToStream(serializedData);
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
                                                        qe4.f(e4);
                                                    }
                                                }
                                                TLRPC.PhotoSize w = le4.w(pm.b1(gbaVar6.x), tL_photo2.sizes);
                                                if (w != null) {
                                                    strArr[0] = C(l5Var3, w, bitmapArr, false, false);
                                                }
                                                if (z2) {
                                                    i28 = i3 + 1;
                                                    hashMap8.put(obj13, String.valueOf(j7));
                                                    if (z6) {
                                                        i19 = i5;
                                                        i20 = i4;
                                                    } else {
                                                        if (tn8Var == null && i28 == 10) {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        } else {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        }
                                                        hashMap8.put(obj12, obj11);
                                                        j12 = 0;
                                                        final boolean z23 = gbaVar6.x;
                                                        i6 = i20;
                                                        final String str67 = str40;
                                                        str42 = str37;
                                                        l5Var3 = l5Var;
                                                        pm.h3(new Runnable() { // from class: y9a
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                Bitmap[] bitmapArr2 = bitmapArr;
                                                                if (bitmapArr2[0] != null) {
                                                                    String[] strArr2 = strArr;
                                                                    if (strArr2[0] != null) {
                                                                        sq5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                                    }
                                                                }
                                                                z77 z77Var4 = z77Var;
                                                                woc wocVar2 = wocVar;
                                                                l5 l5Var4 = l5Var;
                                                                TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                                HashMap hashMap9 = hashMap8;
                                                                gba gbaVar7 = gbaVar6;
                                                                String str68 = str67;
                                                                if (z77Var4 != null || wocVar2 != null) {
                                                                    hba.B(l5Var4.a).s(z77Var4, wocVar2, tL_photo9, null, null, null, null, hashMap9, false, gbaVar7.u, str68);
                                                                    return;
                                                                }
                                                                fba e5 = fba.e(null, gbaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, z77Var2, z77Var3, null, true, null, gbaVar7.i, null, hashMap9, z4, i, i2, gbaVar7.h, str68, null, z7, gbaVar7.u);
                                                                e5.H = e0dVar;
                                                                e5.J = nu1Var;
                                                                e5.K = v8aVar;
                                                                e5.Q = j3;
                                                                e5.L = z5;
                                                                e5.R = gbaVar7.w;
                                                                e5.k = gbaVar7.B;
                                                                e5.S = j4;
                                                                e5.T = j5;
                                                                e5.V = ha7Var;
                                                                e5.U = z23;
                                                                e5.j = tn8Var;
                                                                hba.B(l5Var4.a).q0(e5);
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
                                                final boolean z232 = gbaVar6.x;
                                                i6 = i20;
                                                final String str672 = str40;
                                                str42 = str37;
                                                l5Var3 = l5Var;
                                                pm.h3(new Runnable() { // from class: y9a
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Bitmap[] bitmapArr2 = bitmapArr;
                                                        if (bitmapArr2[0] != null) {
                                                            String[] strArr2 = strArr;
                                                            if (strArr2[0] != null) {
                                                                sq5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                            }
                                                        }
                                                        z77 z77Var4 = z77Var;
                                                        woc wocVar2 = wocVar;
                                                        l5 l5Var4 = l5Var;
                                                        TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                        HashMap hashMap9 = hashMap8;
                                                        gba gbaVar7 = gbaVar6;
                                                        String str68 = str672;
                                                        if (z77Var4 != null || wocVar2 != null) {
                                                            hba.B(l5Var4.a).s(z77Var4, wocVar2, tL_photo9, null, null, null, null, hashMap9, false, gbaVar7.u, str68);
                                                            return;
                                                        }
                                                        fba e5 = fba.e(null, gbaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, z77Var2, z77Var3, null, true, null, gbaVar7.i, null, hashMap9, z4, i, i2, gbaVar7.h, str68, null, z7, gbaVar7.u);
                                                        e5.H = e0dVar;
                                                        e5.J = nu1Var;
                                                        e5.K = v8aVar;
                                                        e5.Q = j3;
                                                        e5.L = z5;
                                                        e5.R = gbaVar7.w;
                                                        e5.k = gbaVar7.B;
                                                        e5.S = j4;
                                                        e5.T = j5;
                                                        e5.V = ha7Var;
                                                        e5.U = z232;
                                                        e5.j = tn8Var;
                                                        hba.B(l5Var4.a).q0(e5);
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
                                                arrayList5.add(gbaVar6.a);
                                                arrayList11.add(gbaVar6.d);
                                                arrayList19.add(gbaVar6.i);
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
                                if (gbaVar6.s || str26 != null || (uri = gbaVar6.a) == null) {
                                    str7 = str29;
                                } else {
                                    boolean F = MediaController.F(uri);
                                    Uri uri7 = gbaVar6.a;
                                    str7 = str29;
                                    if (F) {
                                        String uri8 = uri7.toString();
                                        str57 = "gif";
                                        str32 = MediaController.o(-1L, gbaVar6.a, "gif");
                                        z12 = true;
                                        str33 = uri8;
                                        if (z12) {
                                        }
                                    } else if (MediaController.L(uri7)) {
                                        str33 = gbaVar6.a.toString();
                                        str57 = "webp";
                                        str32 = MediaController.o(-1L, gbaVar6.a, "webp");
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
                        str57 = str26 != null ? le4.F(new File(str26)) : str27;
                        str32 = str26;
                        str33 = str28;
                        z12 = true;
                        if (z12) {
                        }
                    } else {
                        str8 = str4;
                        i6 = i4;
                        if (z) {
                            bmf bmfVar6 = gbaVar6.k;
                            if (bmfVar6 == null) {
                                bmfVar6 = n(gbaVar6.z, gbaVar6.c);
                            }
                            bmfVar = bmfVar6;
                        } else {
                            bmfVar = null;
                        }
                        if ((!z || (bmfVar == null && !gbaVar6.c.endsWith("mp4"))) && !gbaVar6.p) {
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
                            arrayList8.add(gbaVar6.c);
                            arrayList9.add(gbaVar6.c);
                            arrayList3.add(gbaVar6.a);
                            arrayList11.add(gbaVar6.d);
                            arrayList21.add(gbaVar6.i);
                            arrayList12 = arrayList21;
                            arrayList10 = arrayList3;
                        } else {
                            String str69 = gbaVar6.c;
                            if (str69 == null && (hs6Var2 = gbaVar6.l) != null) {
                                if (hs6Var2.K instanceof TLRPC.TL_photo) {
                                    le4.I(l5Var3.a);
                                    str69 = le4.N(gbaVar6.l.K, true).getAbsolutePath();
                                    gbaVar6.c = str69;
                                } else {
                                    str69 = new File(le4.B(4), Utilities.a(gbaVar6.l.C) + "." + sq5.x(gbaVar6.l.C, "jpg")).getAbsolutePath();
                                    gbaVar6.c = str69;
                                }
                            }
                            String str70 = str69;
                            File file14 = new File(str70);
                            StringBuilder t3 = of4.t(str70);
                            t3.append(file14.length());
                            t3.append(str8);
                            t3.append(file14.lastModified());
                            String sb2 = t3.toString();
                            if (bmfVar != null) {
                                boolean z24 = bmfVar.u;
                                StringBuilder sb3 = new StringBuilder(sb2);
                                sb3.append(bmfVar.r);
                                sb3.append(str8);
                                sb3.append(bmfVar.a);
                                sb3.append(str8);
                                sb3.append(bmfVar.b);
                                sb3.append(bmfVar.u ? "_m" : "");
                                sb2 = sb3.toString();
                                if (bmfVar.k != bmfVar.h) {
                                    StringBuilder l = c50.l(sb2, str8);
                                    l.append(bmfVar.k);
                                    sb2 = l.toString();
                                }
                                long j17 = bmfVar.a;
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
                            if (z9 || gbaVar6.h != 0 || z3 || !(bmfVar == null || (bmfVar.B == null && bmfVar.C == null && bmfVar.H == null && bmfVar.I == null))) {
                                l5Var2 = l5Var;
                            } else {
                                l5Var2 = l5Var;
                                Object[] i05 = wi7.c0(l5Var2.a).i0(!z9 ? 2 : 5, str71);
                                if (i05 != null) {
                                    Object obj19 = i05[0];
                                    if (obj19 instanceof TLRPC.TL_document) {
                                        String str72 = (String) i05[1];
                                        String str73 = gbaVar6.c;
                                        str11 = str71;
                                        str14 = ".";
                                        str13 = "video/mp4";
                                        obj = "1";
                                        file = file14;
                                        str15 = str8;
                                        str12 = str70;
                                        tL_document = (TLRPC.TL_document) obj19;
                                        obj2 = "originalPath";
                                        bmfVar2 = bmfVar;
                                        j10 = j9;
                                        str16 = "mp4";
                                        z11 = z9;
                                        v(l5Var2, z11, tL_document, str73, null, j10, false);
                                        str17 = str72;
                                        if (tL_document != null) {
                                            if (gbaVar6.c == null || !gbaVar6.p) {
                                                z9 = z11;
                                                str18 = str17;
                                                obj9 = "parentObject";
                                                obj10 = "masks";
                                                str20 = str5;
                                                str21 = str6;
                                            } else {
                                                File file15 = new File(gbaVar6.c);
                                                File B3 = le4.B(4);
                                                z9 = z11;
                                                str21 = str6;
                                                StringBuilder sb4 = new StringBuilder(str21);
                                                sb4.append(oia.p());
                                                str18 = str17;
                                                str20 = str5;
                                                sb4.append(str20);
                                                File file16 = new File(B3, sb4.toString());
                                                File file17 = new File(le4.B(4), str21 + oia.p() + ".mp4");
                                                long j18 = gbaVar6.z;
                                                try {
                                                    m(j18, file15.length(), file15, file17);
                                                    str23 = file17.getAbsolutePath();
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    obj9 = "parentObject";
                                                }
                                                try {
                                                    gbaVar6.c = str23;
                                                    if (TextUtils.isEmpty(gbaVar6.b)) {
                                                        m(0L, j18, file15, file16);
                                                        gbaVar6.f = file16.getAbsolutePath();
                                                        Pair N02 = pm.N0(file16);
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
                                                                qe4.f(e);
                                                                String str74 = gbaVar6.e;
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
                                                                bmfVar4 = gbaVar2.k;
                                                                if (bmfVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                l5Var2.e().u(false);
                                                                bmfVar5 = gbaVar2.k;
                                                                if (bmfVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(qvbVar);
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(gbaVar2.c, qvbVar, null);
                                                                str12 = str23;
                                                                gbaVar = gbaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = sq5.m(gbaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (gbaVar.p) {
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
                                                                final gba gbaVar7 = gbaVar;
                                                                final TLRPC.TL_document tL_document6 = tL_document;
                                                                final String str76 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str77 = str12;
                                                                l5Var3 = l5Var;
                                                                pm.h3(new Runnable() { // from class: x9a
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap2;
                                                                        if (bitmap3 != null && (str78 = str76) != null) {
                                                                            sq5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        z77 z77Var4 = z77Var;
                                                                        woc wocVar2 = wocVar;
                                                                        l5 l5Var4 = l5Var;
                                                                        bmf bmfVar7 = bmfVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document6;
                                                                        String str79 = str77;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        gba gbaVar8 = gbaVar7;
                                                                        String str80 = str75;
                                                                        if (z77Var4 != null || wocVar2 != null) {
                                                                            hba.B(l5Var4.a).s(z77Var4, wocVar2, null, bmfVar7, tL_document7, str79, null, hashMap9, false, gbaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        fba f3 = fba.f(tL_document7, bmfVar7, str79, j, z77Var2, z77Var3, gbaVar8.d, gbaVar8.i, hashMap9, z4, i, i2, gbaVar8.h, str80, gbaVar8.u);
                                                                        f3.H = e0dVar;
                                                                        f3.J = nu1Var;
                                                                        f3.K = v8aVar;
                                                                        f3.Q = j3;
                                                                        f3.L = z5;
                                                                        f3.R = gbaVar8.w;
                                                                        f3.k = gbaVar8.B;
                                                                        f3.o = photoSize3;
                                                                        f3.S = j4;
                                                                        f3.T = j5;
                                                                        f3.V = ha7Var;
                                                                        f3.W = gbaVar8.p;
                                                                        f3.X = gbaVar8.A / 1000;
                                                                        f3.j = tn8Var;
                                                                        hba.B(l5Var4.a).q0(f3);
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
                                                                File file18 = new File(le4.B(4), str21 + oia.p() + str20);
                                                                createBitmap2.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file18));
                                                                gbaVar6.f = file18.getAbsolutePath();
                                                                file16.delete();
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                str23 = str12;
                                                                qe4.f(e);
                                                                String str742 = gbaVar6.e;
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
                                                                bmfVar4 = gbaVar2.k;
                                                                if (bmfVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                l5Var2.e().u(false);
                                                                bmfVar5 = gbaVar2.k;
                                                                if (bmfVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(qvbVar);
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(gbaVar2.c, qvbVar, null);
                                                                str12 = str23;
                                                                gbaVar = gbaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = sq5.m(gbaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (gbaVar.p) {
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
                                                                final gba gbaVar72 = gbaVar;
                                                                final TLRPC.TL_document tL_document62 = tL_document;
                                                                final String str762 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str772 = str12;
                                                                l5Var3 = l5Var;
                                                                pm.h3(new Runnable() { // from class: x9a
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap22;
                                                                        if (bitmap3 != null && (str78 = str762) != null) {
                                                                            sq5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        z77 z77Var4 = z77Var;
                                                                        woc wocVar2 = wocVar;
                                                                        l5 l5Var4 = l5Var;
                                                                        bmf bmfVar7 = bmfVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document62;
                                                                        String str79 = str772;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        gba gbaVar8 = gbaVar72;
                                                                        String str80 = str752;
                                                                        if (z77Var4 != null || wocVar2 != null) {
                                                                            hba.B(l5Var4.a).s(z77Var4, wocVar2, null, bmfVar7, tL_document7, str79, null, hashMap9, false, gbaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        fba f3 = fba.f(tL_document7, bmfVar7, str79, j, z77Var2, z77Var3, gbaVar8.d, gbaVar8.i, hashMap9, z4, i, i2, gbaVar8.h, str80, gbaVar8.u);
                                                                        f3.H = e0dVar;
                                                                        f3.J = nu1Var;
                                                                        f3.K = v8aVar;
                                                                        f3.Q = j3;
                                                                        f3.L = z5;
                                                                        f3.R = gbaVar8.w;
                                                                        f3.k = gbaVar8.B;
                                                                        f3.o = photoSize32;
                                                                        f3.S = j4;
                                                                        f3.T = j5;
                                                                        f3.V = ha7Var;
                                                                        f3.W = gbaVar8.p;
                                                                        f3.X = gbaVar8.A / 1000;
                                                                        f3.j = tn8Var;
                                                                        hba.B(l5Var4.a).q0(f3);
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
                                                        gbaVar6.f = gbaVar6.b;
                                                    }
                                                    str12 = str23;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                    qe4.f(e);
                                                    String str7422 = gbaVar6.e;
                                                    if (str7422 == null) {
                                                    }
                                                    if (decodeFile == null) {
                                                        decodeFile = q(1, gbaVar6.c);
                                                    }
                                                    if (decodeFile == null) {
                                                    }
                                                    str24 = null;
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                    }
                                                    bmfVar4 = gbaVar2.k;
                                                    if (bmfVar4 == null) {
                                                    }
                                                    tL_document2.mime_type = str13;
                                                    l5Var2.e().u(false);
                                                    bmfVar5 = gbaVar2.k;
                                                    if (bmfVar5 != null) {
                                                    }
                                                    if (z9) {
                                                    }
                                                    tL_document2.attributes.add(qvbVar);
                                                    if (bmfVar3 != null) {
                                                    }
                                                    if (file.exists()) {
                                                    }
                                                    w(gbaVar2.c, qvbVar, null);
                                                    str12 = str23;
                                                    gbaVar = gbaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                    m = sq5.m(gbaVar.f);
                                                    if (m == null) {
                                                    }
                                                    if (bmfVar3 != null) {
                                                    }
                                                    if (bmfVar3 != null) {
                                                    }
                                                    hashMap4 = new HashMap();
                                                    hashMap4.put(obj8, str11);
                                                    if (gbaVar.p) {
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
                                                    final gba gbaVar722 = gbaVar;
                                                    final TLRPC.TL_document tL_document622 = tL_document;
                                                    final String str7622 = str22;
                                                    i7 = i5;
                                                    str10 = str15;
                                                    final String str7722 = str12;
                                                    l5Var3 = l5Var;
                                                    pm.h3(new Runnable() { // from class: x9a
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            String str78;
                                                            Bitmap bitmap3 = bitmap222;
                                                            if (bitmap3 != null && (str78 = str7622) != null) {
                                                                sq5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                            }
                                                            z77 z77Var4 = z77Var;
                                                            woc wocVar2 = wocVar;
                                                            l5 l5Var4 = l5Var;
                                                            bmf bmfVar7 = bmfVar3;
                                                            TLRPC.TL_document tL_document7 = tL_document622;
                                                            String str79 = str7722;
                                                            HashMap hashMap9 = hashMap4;
                                                            gba gbaVar8 = gbaVar722;
                                                            String str80 = str7522;
                                                            if (z77Var4 != null || wocVar2 != null) {
                                                                hba.B(l5Var4.a).s(z77Var4, wocVar2, null, bmfVar7, tL_document7, str79, null, hashMap9, false, gbaVar8.u, str80);
                                                                return;
                                                            }
                                                            fba f3 = fba.f(tL_document7, bmfVar7, str79, j, z77Var2, z77Var3, gbaVar8.d, gbaVar8.i, hashMap9, z4, i, i2, gbaVar8.h, str80, gbaVar8.u);
                                                            f3.H = e0dVar;
                                                            f3.J = nu1Var;
                                                            f3.K = v8aVar;
                                                            f3.Q = j3;
                                                            f3.L = z5;
                                                            f3.R = gbaVar8.w;
                                                            f3.k = gbaVar8.B;
                                                            f3.o = photoSize322;
                                                            f3.S = j4;
                                                            f3.T = j5;
                                                            f3.V = ha7Var;
                                                            f3.W = gbaVar8.p;
                                                            f3.X = gbaVar8.A / 1000;
                                                            f3.j = tn8Var;
                                                            hba.B(l5Var4.a).q0(f3);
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
                                            String str74222 = gbaVar6.e;
                                            decodeFile = str74222 == null ? BitmapFactory.decodeFile(str74222) : null;
                                            if (decodeFile == null && (decodeFile = r(gbaVar6.c, j10, null, false)) == null) {
                                                decodeFile = q(1, gbaVar6.c);
                                            }
                                            if (decodeFile == null) {
                                                int max = (z9 || gbaVar6.h != 0) ? 90 : Math.max(decodeFile.getWidth(), decodeFile.getHeight());
                                                Bitmap.CompressFormat compressFormat = (bmfVar2 == null || !bmfVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP;
                                                float f3 = max;
                                                int i34 = max > 90 ? 80 : 55;
                                                str19 = str16;
                                                i13 = 90;
                                                bmfVar3 = bmfVar2;
                                                obj6 = obj;
                                                obj7 = "final";
                                                obj8 = obj2;
                                                obj5 = "groupId";
                                                obj3 = obj9;
                                                obj4 = obj10;
                                                i8 = i6;
                                                Bitmap.CompressFormat compressFormat2 = compressFormat;
                                                gbaVar2 = gbaVar6;
                                                bitmap = decodeFile;
                                                photoSize2 = sq5.X(null, bitmap, compressFormat2, f3, f3, i34, z9, 0, 0, false);
                                                if (photoSize2 == null || photoSize2.location == null) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = 0;
                                                    str24 = C(l5Var2, photoSize2, null, true, false);
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                        tL_document2.thumbs.add(photoSize2);
                                                        tL_document2.flags |= 1;
                                                    }
                                                    bmfVar4 = gbaVar2.k;
                                                    if (bmfVar4 == null && bmfVar4.O) {
                                                        tL_document2.mime_type = "video/webm";
                                                    } else {
                                                        tL_document2.mime_type = str13;
                                                    }
                                                    l5Var2.e().u(false);
                                                    bmfVar5 = gbaVar2.k;
                                                    if (bmfVar5 != null && bmfVar5.O) {
                                                        tL_document2.attributes.add(new kvb());
                                                        pvb pvbVar = new pvb();
                                                        pvbVar.alt = "👍";
                                                        pvbVar.stickerset = new z6c();
                                                        tL_document2.attributes.add(pvbVar);
                                                        if (photoSize2 != null && (fileLocation = photoSize2.location) != null) {
                                                            Locale locale = Locale.US;
                                                            str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                        }
                                                    }
                                                    if (z9) {
                                                        qvbVar = new TLRPC.TL_documentAttributeVideo_layer159();
                                                    } else {
                                                        qvbVar = new qvb();
                                                        qvbVar.supports_streaming = true;
                                                    }
                                                    tL_document2.attributes.add(qvbVar);
                                                    if (bmfVar3 != null || (!bmfVar3.b() && gbaVar2.o)) {
                                                        if (file.exists()) {
                                                            tL_document2.size = (int) file.length();
                                                        }
                                                        w(gbaVar2.c, qvbVar, null);
                                                    } else {
                                                        if (gbaVar2.o && bmfVar3.u) {
                                                            w(gbaVar2.c, qvbVar, bmfVar3);
                                                            bmfVar3.h = qvbVar.w;
                                                            bmfVar3.i = qvbVar.h;
                                                        } else {
                                                            qvbVar.duration = (int) (bmfVar3.r / 1000);
                                                        }
                                                        int i35 = bmfVar3.g;
                                                        wr6 wr6Var = bmfVar3.I;
                                                        if (wr6Var != null) {
                                                            i15 = wr6Var.i;
                                                            i16 = wr6Var.j;
                                                        } else {
                                                            i15 = bmfVar3.k;
                                                            i16 = bmfVar3.l;
                                                        }
                                                        if (i35 == i13 || i35 == 270) {
                                                            qvbVar.w = i16;
                                                            qvbVar.h = i15;
                                                        } else {
                                                            qvbVar.w = i15;
                                                            qvbVar.h = i16;
                                                        }
                                                        tL_document2.size = bmfVar3.q;
                                                    }
                                                    str12 = str23;
                                                    gbaVar = gbaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                }
                                            } else {
                                                bmfVar3 = bmfVar2;
                                                gbaVar2 = gbaVar6;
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
                                            bmfVar4 = gbaVar2.k;
                                            if (bmfVar4 == null) {
                                            }
                                            tL_document2.mime_type = str13;
                                            l5Var2.e().u(false);
                                            bmfVar5 = gbaVar2.k;
                                            if (bmfVar5 != null) {
                                                tL_document2.attributes.add(new kvb());
                                                pvb pvbVar2 = new pvb();
                                                pvbVar2.alt = "👍";
                                                pvbVar2.stickerset = new z6c();
                                                tL_document2.attributes.add(pvbVar2);
                                                if (photoSize2 != null) {
                                                    Locale locale2 = Locale.US;
                                                    str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                }
                                            }
                                            if (z9) {
                                            }
                                            tL_document2.attributes.add(qvbVar);
                                            if (bmfVar3 != null) {
                                            }
                                            if (file.exists()) {
                                            }
                                            w(gbaVar2.c, qvbVar, null);
                                            str12 = str23;
                                            gbaVar = gbaVar2;
                                            tL_document = tL_document2;
                                            str22 = str24;
                                        } else {
                                            z9 = z11;
                                            str18 = str17;
                                            gbaVar = gbaVar6;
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
                                                bmfVar3 = bmfVar2;
                                                str22 = null;
                                                bitmap = null;
                                            } else {
                                                String str78 = gbaVar.e;
                                                Bitmap decodeFile4 = str78 != null ? BitmapFactory.decodeFile(str78) : null;
                                                if (decodeFile4 == null && (decodeFile4 = r(gbaVar.c, j10, null, false)) == null) {
                                                    decodeFile4 = q(1, gbaVar.c);
                                                }
                                                bitmap = decodeFile4;
                                                if (bitmap != null) {
                                                    int max2 = (z9 || gbaVar.h != 0) ? 90 : Math.max(bitmap.getWidth(), bitmap.getHeight());
                                                    float f4 = max2;
                                                    bmfVar3 = bmfVar2;
                                                    photoSize = sq5.X(null, bitmap, (bmfVar2 == null || !bmfVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP, f4, f4, max2 > 90 ? 80 : 55, z9, 0, 0, false);
                                                    if (photoSize == null || photoSize.location == null) {
                                                        i9 = 1;
                                                        str22 = null;
                                                    } else {
                                                        i9 = 1;
                                                        str22 = C(l5Var2, photoSize, null, true, false);
                                                    }
                                                } else {
                                                    bmfVar3 = bmfVar2;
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
                                        m = sq5.m(gbaVar.f);
                                        if (m == null && gbaVar.g != null) {
                                            m = new pq5(gbaVar.g);
                                        }
                                        if (bmfVar3 != null && bmfVar3.u) {
                                            size = tL_document.attributes.size();
                                            i12 = 0;
                                            while (true) {
                                                ArrayList<jvb> arrayList22 = tL_document.attributes;
                                                if (i12 < size) {
                                                    arrayList22.add(new kvb());
                                                    break;
                                                } else if (arrayList22.get(i12) instanceof kvb) {
                                                    break;
                                                } else {
                                                    i12++;
                                                }
                                            }
                                        }
                                        if (bmfVar3 != null && (bmfVar3.b() || !gbaVar.o)) {
                                            File file19 = new File(le4.B(4), str21 + oia.p() + str14 + (!bmfVar3.O ? "webm" : str19));
                                            oia.z();
                                            str12 = file19.getAbsolutePath();
                                        }
                                        hashMap4 = new HashMap();
                                        hashMap4.put(obj8, str11);
                                        if (gbaVar.p && !TextUtils.isEmpty(gbaVar.f)) {
                                            hashMap4.put("imagePath", gbaVar.f);
                                        }
                                        final String str75222 = str18;
                                        if (str18 != null) {
                                            hashMap4.put(obj3, str75222);
                                        }
                                        if (z10 && z2) {
                                            int i36 = i3 + 1;
                                            hashMap4.put(obj5, String.valueOf(j7));
                                            if (z6 || !((tn8Var == null && i36 == 10) || i8 == i5 - 1)) {
                                                i10 = i36;
                                            } else {
                                                hashMap4.put(obj7, obj6);
                                                i10 = i36;
                                                j11 = 0;
                                                if (!z9 && ((bmfVar3 == null || !bmfVar3.O) && (arrayList4 = gbaVar.j) != null && !arrayList4.isEmpty())) {
                                                    tL_document.attributes.add(new nvb());
                                                    SerializedData serializedData2 = new SerializedData((gbaVar.j.size() * 20) + 4);
                                                    serializedData2.writeInt32(gbaVar.j.size());
                                                    for (i11 = 0; i11 < gbaVar.j.size(); i11++) {
                                                        ((c1c) gbaVar.j.get(i11)).serializeToStream(serializedData2);
                                                    }
                                                    hashMap4.put(obj4, Utilities.f(serializedData2.toByteArray()));
                                                    serializedData2.cleanup();
                                                }
                                                final TLRPC.PhotoSize photoSize3222 = m;
                                                str9 = str21;
                                                str5 = str20;
                                                i6 = i8;
                                                final Bitmap bitmap2222 = bitmap;
                                                final gba gbaVar7222 = gbaVar;
                                                final TLRPC.TL_document tL_document6222 = tL_document;
                                                final String str76222 = str22;
                                                i7 = i5;
                                                str10 = str15;
                                                final String str77222 = str12;
                                                l5Var3 = l5Var;
                                                pm.h3(new Runnable() { // from class: x9a
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        String str782;
                                                        Bitmap bitmap3 = bitmap2222;
                                                        if (bitmap3 != null && (str782 = str76222) != null) {
                                                            sq5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                        }
                                                        z77 z77Var4 = z77Var;
                                                        woc wocVar2 = wocVar;
                                                        l5 l5Var4 = l5Var;
                                                        bmf bmfVar7 = bmfVar3;
                                                        TLRPC.TL_document tL_document7 = tL_document6222;
                                                        String str79 = str77222;
                                                        HashMap hashMap9 = hashMap4;
                                                        gba gbaVar8 = gbaVar7222;
                                                        String str80 = str75222;
                                                        if (z77Var4 != null || wocVar2 != null) {
                                                            hba.B(l5Var4.a).s(z77Var4, wocVar2, null, bmfVar7, tL_document7, str79, null, hashMap9, false, gbaVar8.u, str80);
                                                            return;
                                                        }
                                                        fba f32 = fba.f(tL_document7, bmfVar7, str79, j, z77Var2, z77Var3, gbaVar8.d, gbaVar8.i, hashMap9, z4, i, i2, gbaVar8.h, str80, gbaVar8.u);
                                                        f32.H = e0dVar;
                                                        f32.J = nu1Var;
                                                        f32.K = v8aVar;
                                                        f32.Q = j3;
                                                        f32.L = z5;
                                                        f32.R = gbaVar8.w;
                                                        f32.k = gbaVar8.B;
                                                        f32.o = photoSize3222;
                                                        f32.S = j4;
                                                        f32.T = j5;
                                                        f32.V = ha7Var;
                                                        f32.W = gbaVar8.p;
                                                        f32.X = gbaVar8.A / 1000;
                                                        f32.j = tn8Var;
                                                        hba.B(l5Var4.a).q0(f32);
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
                                            tL_document.attributes.add(new nvb());
                                            SerializedData serializedData22 = new SerializedData((gbaVar.j.size() * 20) + 4);
                                            serializedData22.writeInt32(gbaVar.j.size());
                                            while (i11 < gbaVar.j.size()) {
                                            }
                                            hashMap4.put(obj4, Utilities.f(serializedData22.toByteArray()));
                                            serializedData22.cleanup();
                                        }
                                        final TLRPC.PhotoSize photoSize32222 = m;
                                        str9 = str21;
                                        str5 = str20;
                                        i6 = i8;
                                        final Bitmap bitmap22222 = bitmap;
                                        final gba gbaVar72222 = gbaVar;
                                        final TLRPC.TL_document tL_document62222 = tL_document;
                                        final String str762222 = str22;
                                        i7 = i5;
                                        str10 = str15;
                                        final String str772222 = str12;
                                        l5Var3 = l5Var;
                                        pm.h3(new Runnable() { // from class: x9a
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str782;
                                                Bitmap bitmap3 = bitmap22222;
                                                if (bitmap3 != null && (str782 = str762222) != null) {
                                                    sq5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                }
                                                z77 z77Var4 = z77Var;
                                                woc wocVar2 = wocVar;
                                                l5 l5Var4 = l5Var;
                                                bmf bmfVar7 = bmfVar3;
                                                TLRPC.TL_document tL_document7 = tL_document62222;
                                                String str79 = str772222;
                                                HashMap hashMap9 = hashMap4;
                                                gba gbaVar8 = gbaVar72222;
                                                String str80 = str75222;
                                                if (z77Var4 != null || wocVar2 != null) {
                                                    hba.B(l5Var4.a).s(z77Var4, wocVar2, null, bmfVar7, tL_document7, str79, null, hashMap9, false, gbaVar8.u, str80);
                                                    return;
                                                }
                                                fba f32 = fba.f(tL_document7, bmfVar7, str79, j, z77Var2, z77Var3, gbaVar8.d, gbaVar8.i, hashMap9, z4, i, i2, gbaVar8.h, str80, gbaVar8.u);
                                                f32.H = e0dVar;
                                                f32.J = nu1Var;
                                                f32.K = v8aVar;
                                                f32.Q = j3;
                                                f32.L = z5;
                                                f32.R = gbaVar8.w;
                                                f32.k = gbaVar8.B;
                                                f32.o = photoSize32222;
                                                f32.S = j4;
                                                f32.T = j5;
                                                f32.V = ha7Var;
                                                f32.W = gbaVar8.p;
                                                f32.X = gbaVar8.A / 1000;
                                                f32.j = tn8Var;
                                                hba.B(l5Var4.a).q0(f32);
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
                            bmfVar2 = bmfVar;
                            j10 = j9;
                            str16 = "mp4";
                            z11 = z9;
                            tL_document = null;
                            str17 = null;
                            if (tL_document != null) {
                            }
                            m = sq5.m(gbaVar.f);
                            if (m == null) {
                                m = new pq5(gbaVar.g);
                            }
                            if (bmfVar3 != null) {
                                size = tL_document.attributes.size();
                                i12 = 0;
                                while (true) {
                                    ArrayList<jvb> arrayList222 = tL_document.attributes;
                                    if (i12 < size) {
                                    }
                                    i12++;
                                }
                            }
                            if (bmfVar3 != null) {
                                if (!bmfVar3.O) {
                                }
                                File file192 = new File(le4.B(4), str21 + oia.p() + str14 + (!bmfVar3.O ? "webm" : str19));
                                oia.z();
                                str12 = file192.getAbsolutePath();
                            }
                            hashMap4 = new HashMap();
                            hashMap4.put(obj8, str11);
                            if (gbaVar.p) {
                                hashMap4.put("imagePath", gbaVar.f);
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
                            final gba gbaVar722222 = gbaVar;
                            final TLRPC.TL_document tL_document622222 = tL_document;
                            final String str7622222 = str22;
                            i7 = i5;
                            str10 = str15;
                            final String str7722222 = str12;
                            l5Var3 = l5Var;
                            pm.h3(new Runnable() { // from class: x9a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str782;
                                    Bitmap bitmap3 = bitmap222222;
                                    if (bitmap3 != null && (str782 = str7622222) != null) {
                                        sq5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                    }
                                    z77 z77Var4 = z77Var;
                                    woc wocVar2 = wocVar;
                                    l5 l5Var4 = l5Var;
                                    bmf bmfVar7 = bmfVar3;
                                    TLRPC.TL_document tL_document7 = tL_document622222;
                                    String str79 = str7722222;
                                    HashMap hashMap9 = hashMap4;
                                    gba gbaVar8 = gbaVar722222;
                                    String str80 = str752222;
                                    if (z77Var4 != null || wocVar2 != null) {
                                        hba.B(l5Var4.a).s(z77Var4, wocVar2, null, bmfVar7, tL_document7, str79, null, hashMap9, false, gbaVar8.u, str80);
                                        return;
                                    }
                                    fba f32 = fba.f(tL_document7, bmfVar7, str79, j, z77Var2, z77Var3, gbaVar8.d, gbaVar8.i, hashMap9, z4, i, i2, gbaVar8.h, str80, gbaVar8.u);
                                    f32.H = e0dVar;
                                    f32.J = nu1Var;
                                    f32.K = v8aVar;
                                    f32.Q = j3;
                                    f32.L = z5;
                                    f32.R = gbaVar8.w;
                                    f32.k = gbaVar8.B;
                                    f32.o = photoSize322222;
                                    f32.S = j4;
                                    f32.T = j5;
                                    f32.V = ha7Var;
                                    f32.W = gbaVar8.p;
                                    f32.X = gbaVar8.A / 1000;
                                    f32.j = tn8Var;
                                    hba.B(l5Var4.a).q0(f32);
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
            hs6Var = gbaVar6.l;
            i4 = i29;
            arrayList2 = arrayList8;
            ArrayList arrayList132 = arrayList9;
            hashMap2 = hashMap;
            i5 = size2;
            ArrayList arrayList142 = arrayList10;
            if (hs6Var == null) {
            }
            ArrayList arrayList162 = arrayList11;
            str5 = str;
            str6 = str2;
            str7 = str56;
            hashMap3 = hashMap2;
            j8 = 0;
            z9 = B;
            if (gbaVar6.o) {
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
            arrayList8.add(gbaVar6.c);
            arrayList9.add(gbaVar6.c);
            arrayList3.add(gbaVar6.a);
            arrayList11.add(gbaVar6.d);
            arrayList212.add(gbaVar6.i);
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
            y(l5Var3, j19, i);
        }
        if (lh3Var != null) {
            ((qt5) lh3Var.b).e();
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
                int T = T(l5Var3, str79, str80, uri9, str81, j, z77Var2, z77Var3, e0dVar, nu1Var, arrayList31, z77Var, jArr, z26, (CharSequence) arrayList32.get(i41), z4, i, null, z, v8aVar, j3, z5, j4, j5, ha7Var, null, -1);
                if (T != 0) {
                    pm.h3(new uh7(T, l5Var3, b2));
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
        if (n21.a) {
            qe4.b("total send time = " + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    public static void Q(l5 l5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, z77 z77Var, z77 z77Var2, nu1 nu1Var, boolean z, int i, int i2, v8a v8aVar, long j2, long j3, long j4) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        trc trcVar = new trc();
        int i3 = 0;
        trcVar.rtl = false;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            wjc wjcVar = (wjc) obj;
            if (wjcVar != null) {
                trcVar.blocks.add(wjcVar);
            }
        }
        if (trcVar.blocks.isEmpty()) {
            return;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            trcVar.photos.addAll(arrayList2);
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            trcVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<wjc> arrayList5 = trcVar.blocks;
        int size2 = arrayList5.size();
        while (i3 < size2) {
            wjc wjcVar2 = arrayList5.get(i3);
            i3++;
            j(wjcVar2, identityHashMap);
        }
        fba e = fba.e(null, null, null, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
        e.a0 = trcVar;
        e.b0 = arrayList4;
        e.J = nu1Var;
        e.K = v8aVar;
        e.Q = j2;
        e.T = j3;
        e.S = j4;
        B(l5Var.a).q0(e);
    }

    public static void R(final int i, final long j, final long j2, final long j3, final l5 l5Var, final nu1 nu1Var, final z77 z77Var, final z77 z77Var2, final v8a v8aVar, final pmb pmbVar, final e0d e0dVar, final HashMap hashMap, final e eVar, final boolean z) {
        fba b;
        jdd jddVar;
        if (pmbVar != null) {
            amb ambVar = pmbVar.send_message;
            if (ambVar instanceof bmb) {
                new Thread(new Runnable() { // from class: laa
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
                        kyb kybVar;
                        laa laaVar;
                        ?? r1;
                        Bitmap H;
                        int i2;
                        final HashMap hashMap2;
                        Bitmap[] bitmapArr;
                        TLRPC.TL_document tL_document;
                        String[] strArr;
                        long j5;
                        h4c h4cVar;
                        long j6;
                        h4c h4cVar2;
                        Bitmap[] bitmapArr2;
                        boolean z3;
                        int i3;
                        ocd ocdVar;
                        long j7 = j;
                        boolean B = nth.B(j7);
                        final pmb pmbVar2 = pmbVar;
                        boolean equals = "game".equals(pmbVar2.type);
                        final l5 l5Var2 = l5Var;
                        if (!equals) {
                            if (pmbVar2 instanceof qmb) {
                                TLRPC.Document document = pmbVar2.document;
                                if (document == null) {
                                    TLRPC.Photo photo = pmbVar2.photo;
                                    if (photo != null && (photo instanceof TLRPC.TL_photo)) {
                                        tL_photo = (TLRPC.TL_photo) photo;
                                        j4 = j7;
                                        z2 = B;
                                        kybVar = null;
                                        absolutePath = null;
                                    }
                                } else if (document instanceof TLRPC.TL_document) {
                                    j4 = j7;
                                    z2 = B;
                                    kybVar = null;
                                    absolutePath = null;
                                    laaVar = this;
                                    r1 = (TLRPC.TL_document) document;
                                    tL_photo = null;
                                }
                                j4 = j7;
                                z2 = B;
                                tL_photo = null;
                                r1 = 0;
                                kybVar = null;
                                absolutePath = null;
                                laaVar = this;
                            } else {
                                ocd ocdVar2 = pmbVar2.content;
                                if (ocdVar2 != null) {
                                    String str = ocdVar2.url;
                                    ThreadLocal threadLocal = sq5.I;
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    try {
                                        URL url = new URL(str);
                                        String protocol = url.getProtocol();
                                        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
                                            if (!TextUtils.isEmpty(url.getHost())) {
                                                String x = sq5.x(pmbVar2.content.url, null);
                                                File file = new File(le4.B(4), Utilities.a(pmbVar2.content.url) + (TextUtils.isEmpty(x) ? le4.E(pmbVar2.content.mime_type) : c50.i(".", x)));
                                                absolutePath = file.exists() ? file.getAbsolutePath() : pmbVar2.content.url;
                                                String str2 = pmbVar2.type;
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
                                                        tL_document2.mime_type = pmbVar2.content.mime_type;
                                                        tL_document2.file_reference = new byte[0];
                                                        tL_document2.date = ConnectionsManager.getInstance(l5Var2.a).getCurrentTime();
                                                        mvb mvbVar = new mvb();
                                                        tL_document2.attributes.add(mvbVar);
                                                        String str3 = pmbVar2.type;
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
                                                                pvb pvbVar = new pvb();
                                                                pvbVar.alt = "";
                                                                pvbVar.stickerset = new z6c();
                                                                tL_document2.attributes.add(pvbVar);
                                                                ovb ovbVar = new ovb();
                                                                int[] l1 = z77.l1(pmbVar2);
                                                                ovbVar.w = l1[0];
                                                                ovbVar.h = l1[1];
                                                                tL_document2.attributes.add(ovbVar);
                                                                mvbVar.file_name = "sticker.webp";
                                                                try {
                                                                    if (pmbVar2.thumb != null) {
                                                                        Bitmap H2 = sq5.H(new File(le4.B(4), Utilities.a(pmbVar2.thumb.url) + "." + sq5.x(pmbVar2.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H2 != null) {
                                                                            TLRPC.PhotoSize V = sq5.V(H2, 90.0f, 90.0f, 55, false);
                                                                            if (V != null) {
                                                                                tL_document2.thumbs.add(V);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H2.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th) {
                                                                    qe4.g(th, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                mvbVar.file_name = "animation.gif";
                                                                if (absolutePath.endsWith("mp4")) {
                                                                    tL_document2.mime_type = "video/mp4";
                                                                    tL_document2.attributes.add(new kvb());
                                                                } else {
                                                                    tL_document2.mime_type = "image/gif";
                                                                }
                                                                int i4 = z2 ? 90 : ws7.q5;
                                                                try {
                                                                    if (absolutePath.endsWith("mp4")) {
                                                                        H = hba.q(1, absolutePath);
                                                                        if (H == null) {
                                                                            ocd ocdVar3 = pmbVar2.thumb;
                                                                            if ((ocdVar3 instanceof pcd) && "video/mp4".equals(ocdVar3.mime_type)) {
                                                                                String x2 = sq5.x(pmbVar2.thumb.url, null);
                                                                                H = hba.q(1, new File(le4.B(4), Utilities.a(pmbVar2.thumb.url) + (TextUtils.isEmpty(x2) ? le4.E(pmbVar2.thumb.mime_type) : "." + x2)).getAbsolutePath());
                                                                            }
                                                                        }
                                                                    } else {
                                                                        float f = i4;
                                                                        H = sq5.H(absolutePath, null, f, f, true);
                                                                    }
                                                                    if (H != null) {
                                                                        float f2 = i4;
                                                                        TLRPC.PhotoSize V2 = sq5.V(H, f2, f2, i4 > 90 ? 80 : 55, false);
                                                                        if (V2 != null) {
                                                                            tL_document2.thumbs.add(V2);
                                                                            tL_document2.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        break;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    qe4.g(th2, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 2:
                                                                int lastIndexOf = pmbVar2.content.mime_type.lastIndexOf(47);
                                                                if (lastIndexOf != -1) {
                                                                    mvbVar.file_name = "file.".concat(pmbVar2.content.mime_type.substring(lastIndexOf + 1));
                                                                    break;
                                                                } else {
                                                                    mvbVar.file_name = "file";
                                                                    break;
                                                                }
                                                            case 3:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio.duration = z77.k1(pmbVar2);
                                                                tL_documentAttributeAudio.title = pmbVar2.title;
                                                                int i5 = tL_documentAttributeAudio.flags;
                                                                tL_documentAttributeAudio.flags = i5 | 1;
                                                                String str4 = pmbVar2.description;
                                                                if (str4 != null) {
                                                                    tL_documentAttributeAudio.performer = str4;
                                                                    tL_documentAttributeAudio.flags = i5 | 3;
                                                                }
                                                                mvbVar.file_name = "audio.mp3";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio);
                                                                break;
                                                            case 4:
                                                                mvbVar.file_name = "video.mp4";
                                                                qvb qvbVar = new qvb();
                                                                int[] l12 = z77.l1(pmbVar2);
                                                                qvbVar.w = l12[0];
                                                                qvbVar.h = l12[1];
                                                                qvbVar.duration = z77.k1(pmbVar2);
                                                                qvbVar.supports_streaming = true;
                                                                tL_document2.attributes.add(qvbVar);
                                                                try {
                                                                    if (pmbVar2.thumb != null) {
                                                                        Bitmap H3 = sq5.H(new File(le4.B(4), Utilities.a(pmbVar2.thumb.url) + "." + sq5.x(pmbVar2.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H3 != null) {
                                                                            TLRPC.PhotoSize V3 = sq5.V(H3, 90.0f, 90.0f, 55, false);
                                                                            if (V3 != null) {
                                                                                tL_document2.thumbs.add(V3);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H3.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    qe4.g(th3, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 5:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio2.duration = z77.k1(pmbVar2);
                                                                tL_documentAttributeAudio2.voice = true;
                                                                mvbVar.file_name = "audio.ogg";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio2);
                                                                break;
                                                        }
                                                        if (mvbVar.file_name == null) {
                                                            mvbVar.file_name = "file";
                                                        }
                                                        if (tL_document2.mime_type == null) {
                                                            tL_document2.mime_type = "application/octet-stream";
                                                        }
                                                        if (tL_document2.thumbs.isEmpty()) {
                                                            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                                            int[] l13 = z77.l1(pmbVar2);
                                                            tL_photoSize.w = l13[0];
                                                            tL_photoSize.h = l13[1];
                                                            tL_photoSize.size = 0;
                                                            tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize.type = "x";
                                                            tL_document2.thumbs.add(tL_photoSize);
                                                            tL_document2.flags |= 1;
                                                        }
                                                        tL_photo = null;
                                                        kybVar = null;
                                                        laaVar = this;
                                                        r1 = tL_document2;
                                                        break;
                                                    case 4:
                                                        if (file.exists()) {
                                                            i2 = 0;
                                                            tL_photo = hba.B(l5Var2.a).z(absolutePath, null, false);
                                                        } else {
                                                            i2 = 0;
                                                            tL_photo = null;
                                                        }
                                                        if (tL_photo == null) {
                                                            tL_photo = new TLRPC.TL_photo();
                                                            tL_photo.date = ConnectionsManager.getInstance(l5Var2.a).getCurrentTime();
                                                            tL_photo.file_reference = new byte[i2];
                                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                                            int[] l14 = z77.l1(pmbVar2);
                                                            tL_photoSize2.w = l14[i2];
                                                            tL_photoSize2.h = l14[1];
                                                            tL_photoSize2.size = 1;
                                                            tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize2.type = "x";
                                                            tL_photo.sizes.add(tL_photoSize2);
                                                        }
                                                        j4 = j7;
                                                        z2 = B;
                                                        kybVar = null;
                                                        laaVar = this;
                                                        r1 = 0;
                                                        break;
                                                    default:
                                                        j4 = j7;
                                                        z2 = B;
                                                        tL_photo = null;
                                                        kybVar = null;
                                                        laaVar = this;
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
                                kybVar = null;
                                absolutePath = null;
                                laaVar = this;
                            }
                            hashMap2 = hashMap;
                            if (hashMap2 != null && (ocdVar = pmbVar2.content) != null) {
                                hashMap2.put("originalPath", ocdVar.url);
                            }
                            bitmapArr = new Bitmap[1];
                            final kyb kybVar2 = kybVar;
                            String[] strArr2 = new String[1];
                            if (z2 && r1 != 0) {
                                for (i3 = 0; i3 < r1.attributes.size(); i3++) {
                                    if (r1.attributes.get(i3) instanceof qvb) {
                                        qvb qvbVar2 = (qvb) r1.attributes.get(i3);
                                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                                        tL_documentAttributeVideo_layer159.flags = qvbVar2.flags;
                                        tL_documentAttributeVideo_layer159.round_message = qvbVar2.round_message;
                                        tL_documentAttributeVideo_layer159.supports_streaming = qvbVar2.supports_streaming;
                                        tL_documentAttributeVideo_layer159.duration = qvbVar2.duration;
                                        tL_documentAttributeVideo_layer159.w = qvbVar2.w;
                                        tL_documentAttributeVideo_layer159.h = qvbVar2.h;
                                        r1.attributes.set(i3, tL_documentAttributeVideo_layer159);
                                    }
                                }
                            }
                            if (z77.G3(r1, false)) {
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                h4cVar = null;
                            } else {
                                TLRPC.PhotoSize y = le4.y(r1.thumbs, ws7.q5, false, null, false);
                                le4.I(l5Var2.a);
                                File L = le4.L(r1);
                                if (L.exists()) {
                                    z3 = true;
                                } else {
                                    le4.I(l5Var2.a);
                                    z3 = true;
                                    L = le4.M(r1, null, true, true);
                                }
                                String absolutePath2 = L.getAbsolutePath();
                                boolean z4 = z3;
                                h4cVar = null;
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                hba.v(l5Var2, z2, tL_document, absolutePath2, null, 0L, false);
                                strArr[0] = hba.C(l5Var2, y, bitmapArr, z4, z4);
                            }
                            if (nth.B(j4)) {
                                j6 = j4;
                                h4cVar2 = gg7.w1(l5Var2.a).n1(j6);
                            } else {
                                j6 = j4;
                                h4cVar2 = h4cVar;
                            }
                            final TLRPC.TL_photo tL_photo2 = tL_photo;
                            if (h4cVar2 != null || h4cVar2.user_id == j5) {
                                bitmapArr2 = bitmapArr;
                            } else {
                                bitmapArr2 = bitmapArr;
                                if (gg7.w1(l5Var2.a).c2(h4cVar2.user_id) != null && gg7.w1(l5Var2.a).c2(h4cVar2.user_id).voice_messages_forbidden && tL_document != null) {
                                    boolean e5 = z77.e5(tL_document);
                                    e eVar2 = eVar;
                                    if (e5) {
                                        pm.h3(new ex8(eVar2, (byte) 5));
                                        return;
                                    } else if (z77.v4(tL_document)) {
                                        pm.h3(new ex8(eVar2, (byte) 6));
                                        return;
                                    }
                                }
                            }
                            final z77 z77Var3 = z77Var;
                            final Bitmap[] bitmapArr3 = bitmapArr2;
                            final z77 z77Var4 = z77Var2;
                            final long j8 = j6;
                            final boolean z5 = z;
                            final int i6 = i;
                            final TLRPC.TL_document tL_document3 = tL_document;
                            final v8a v8aVar2 = v8aVar;
                            final e0d e0dVar2 = e0dVar;
                            final nu1 nu1Var2 = nu1Var;
                            final long j9 = j2;
                            final long j10 = j3;
                            final String[] strArr3 = strArr;
                            pm.h3(new Runnable() { // from class: vaa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fba fbaVar;
                                    TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                    long j11 = j8;
                                    z77 z77Var5 = z77Var3;
                                    z77 z77Var6 = z77Var4;
                                    pmb pmbVar3 = pmbVar2;
                                    HashMap hashMap3 = hashMap2;
                                    boolean z6 = z5;
                                    int i7 = i6;
                                    if (tL_document4 != null) {
                                        Bitmap[] bitmapArr4 = bitmapArr3;
                                        if (bitmapArr4[0] != null) {
                                            String[] strArr4 = strArr3;
                                            if (strArr4[0] != null) {
                                                sq5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                            }
                                        }
                                        amb ambVar2 = pmbVar3.send_message;
                                        fbaVar = fba.g(tL_document4, null, absolutePath, j11, z77Var5, z77Var6, ambVar2.message, ambVar2.entities, ambVar2.reply_markup, hashMap3, z6, i7, 0, 0, pmbVar3, null, false);
                                        if (pmbVar3.transcribed && (z77.e5(tL_document4) || z77.v4(tL_document4))) {
                                            fbaVar.M = true;
                                            fbaVar.N = pmbVar3.transcription_timestamps;
                                        }
                                    } else {
                                        TLRPC.TL_photo tL_photo3 = tL_photo2;
                                        fbaVar = null;
                                        if (tL_photo3 != null) {
                                            ocd ocdVar4 = pmbVar3.content;
                                            String str5 = ocdVar4 != null ? ocdVar4.url : null;
                                            amb ambVar3 = pmbVar3.send_message;
                                            fbaVar = fba.e(null, ambVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, z77Var5, z77Var6, null, true, null, ambVar3.entities, ambVar3.reply_markup, hashMap3, z6, i7, 0, 0, pmbVar3, null, false, false);
                                        } else {
                                            kyb kybVar3 = kybVar2;
                                            if (kybVar3 != null) {
                                                fbaVar = fba.e(null, null, null, null, null, null, null, kybVar3, null, null, j11, null, z77Var5, z77Var6, null, true, null, null, pmbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                            }
                                        }
                                    }
                                    if (fbaVar != null) {
                                        fbaVar.K = v8aVar2;
                                        fbaVar.H = e0dVar2;
                                        fbaVar.J = nu1Var2;
                                        fbaVar.S = j9;
                                        fbaVar.T = j10;
                                        hba.B(l5Var2.a).q0(fbaVar);
                                    }
                                }
                            });
                        }
                        if (B) {
                            return;
                        }
                        kyb kybVar3 = new kyb();
                        kybVar3.title = pmbVar2.title;
                        kybVar3.description = pmbVar2.description;
                        kybVar3.short_name = pmbVar2.id;
                        TLRPC.Photo photo2 = pmbVar2.photo;
                        kybVar3.photo = photo2;
                        if (photo2 == null) {
                            kybVar3.photo = new TLRPC.TL_photoEmpty();
                        }
                        TLRPC.Document document2 = pmbVar2.document;
                        if (document2 instanceof TLRPC.TL_document) {
                            kybVar3.document = document2;
                            kybVar3.flags |= 1;
                        }
                        kybVar = kybVar3;
                        j4 = j7;
                        z2 = B;
                        tL_photo = null;
                        absolutePath = null;
                        laaVar = this;
                        r1 = absolutePath;
                        hashMap2 = hashMap;
                        if (hashMap2 != null) {
                            hashMap2.put("originalPath", ocdVar.url);
                        }
                        bitmapArr = new Bitmap[1];
                        final kyb kybVar22 = kybVar;
                        String[] strArr22 = new String[1];
                        if (z2) {
                            while (i3 < r1.attributes.size()) {
                            }
                        }
                        if (z77.G3(r1, false)) {
                        }
                        if (nth.B(j4)) {
                        }
                        final TLRPC.TL_photo tL_photo22 = tL_photo;
                        if (h4cVar2 != null) {
                        }
                        bitmapArr2 = bitmapArr;
                        final z77 z77Var32 = z77Var;
                        final Bitmap[] bitmapArr32 = bitmapArr2;
                        final z77 z77Var42 = z77Var2;
                        final long j82 = j6;
                        final boolean z52 = z;
                        final int i62 = i;
                        final TLRPC.TL_document tL_document32 = tL_document;
                        final v8a v8aVar22 = v8aVar;
                        final e0d e0dVar22 = e0dVar;
                        final nu1 nu1Var22 = nu1Var;
                        final long j92 = j2;
                        final long j102 = j3;
                        final String[] strArr32 = strArr;
                        pm.h3(new Runnable() { // from class: vaa
                            @Override // java.lang.Runnable
                            public final void run() {
                                fba fbaVar;
                                TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                long j11 = j82;
                                z77 z77Var5 = z77Var32;
                                z77 z77Var6 = z77Var42;
                                pmb pmbVar3 = pmbVar2;
                                HashMap hashMap3 = hashMap2;
                                boolean z6 = z52;
                                int i7 = i62;
                                if (tL_document4 != null) {
                                    Bitmap[] bitmapArr4 = bitmapArr32;
                                    if (bitmapArr4[0] != null) {
                                        String[] strArr4 = strArr32;
                                        if (strArr4[0] != null) {
                                            sq5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                        }
                                    }
                                    amb ambVar2 = pmbVar3.send_message;
                                    fbaVar = fba.g(tL_document4, null, absolutePath, j11, z77Var5, z77Var6, ambVar2.message, ambVar2.entities, ambVar2.reply_markup, hashMap3, z6, i7, 0, 0, pmbVar3, null, false);
                                    if (pmbVar3.transcribed && (z77.e5(tL_document4) || z77.v4(tL_document4))) {
                                        fbaVar.M = true;
                                        fbaVar.N = pmbVar3.transcription_timestamps;
                                    }
                                } else {
                                    TLRPC.TL_photo tL_photo3 = tL_photo22;
                                    fbaVar = null;
                                    if (tL_photo3 != null) {
                                        ocd ocdVar4 = pmbVar3.content;
                                        String str5 = ocdVar4 != null ? ocdVar4.url : null;
                                        amb ambVar3 = pmbVar3.send_message;
                                        fbaVar = fba.e(null, ambVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, z77Var5, z77Var6, null, true, null, ambVar3.entities, ambVar3.reply_markup, hashMap3, z6, i7, 0, 0, pmbVar3, null, false, false);
                                    } else {
                                        kyb kybVar32 = kybVar22;
                                        if (kybVar32 != null) {
                                            fbaVar = fba.e(null, null, null, null, null, null, null, kybVar32, null, null, j11, null, z77Var5, z77Var6, null, true, null, null, pmbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                        }
                                    }
                                }
                                if (fbaVar != null) {
                                    fbaVar.K = v8aVar22;
                                    fbaVar.H = e0dVar22;
                                    fbaVar.J = nu1Var22;
                                    fbaVar.S = j92;
                                    fbaVar.T = j102;
                                    hba.B(l5Var2.a).q0(fbaVar);
                                }
                            }
                        });
                    }
                }).run();
                return;
            }
            if (ambVar instanceof nmb) {
                if (nth.B(j)) {
                    for (int i2 = 0; i2 < pmbVar.send_message.entities.size(); i2++) {
                        fec fecVar = pmbVar.send_message.entities.get(i2);
                        if (fecVar instanceof ffc) {
                            jddVar = new jdd();
                            String str = pmbVar.send_message.message;
                            int i3 = fecVar.offset;
                            jddVar.url = str.substring(i3, fecVar.length + i3);
                            break;
                        }
                    }
                }
                jddVar = null;
                jdd jddVar2 = jddVar;
                amb ambVar2 = pmbVar.send_message;
                fba d = fba.d(ambVar2.message, j, z77Var, z77Var2, jddVar2, !ambVar2.no_webpage, ambVar2.entities, ambVar2.reply_markup, hashMap, z, i, 0, null, false);
                d.K = v8aVar;
                d.J = nu1Var;
                d.S = j2;
                d.T = j3;
                B(l5Var.a).q0(d);
                return;
            }
            if (ambVar instanceof mmb) {
                trc trcVar = ambVar.rich_message;
                fba e = fba.e(null, null, null, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, ambVar.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                e.a0 = trcVar;
                e.K = v8aVar;
                e.J = nu1Var;
                e.S = j2;
                e.T = j3;
                B(l5Var.a).q0(e);
                return;
            }
            if (ambVar instanceof omb) {
                omb ombVar = (omb) ambVar;
                qgc qgcVar = new qgc();
                qgcVar.width = ombVar.width;
                qgcVar.height = ombVar.height;
                qgcVar.payload = ombVar.payload;
                qgcVar.public_data = ombVar.public_data;
                qgcVar.public_data_hash = ombVar.public_data_hash;
                qgcVar.chat_data = ombVar.chat_data;
                qgcVar.widget_id = ombVar.widget_id;
                fba b2 = fba.b(qgcVar, j, z77Var, z77Var2, pmbVar.send_message.reply_markup, hashMap, z, i);
                b2.b = ombVar.message;
                b2.w = ombVar.entities;
                b2.L = ombVar.invert_media;
                b2.K = v8aVar;
                b2.J = nu1Var;
                b2.S = j2;
                b2.T = j3;
                B(l5Var.a).q0(b2);
                return;
            }
            if (ambVar instanceof jmb) {
                mgc mgcVar = new mgc();
                amb ambVar3 = pmbVar.send_message;
                mgcVar.geo = ambVar3.geo;
                mgcVar.address = ambVar3.address;
                mgcVar.title = ambVar3.title;
                mgcVar.provider = ambVar3.provider;
                String str2 = ambVar3.venue_type;
                mgcVar.venue_id = str2;
                mgcVar.venue_type = str2;
                if (str2 == null) {
                    mgcVar.venue_type = "";
                }
                fba b3 = fba.b(mgcVar, j, z77Var, z77Var2, ambVar3.reply_markup, hashMap, z, i);
                b3.K = v8aVar;
                b3.J = nu1Var;
                b3.S = j2;
                b3.T = j3;
                B(l5Var.a).q0(b3);
                return;
            }
            if (ambVar instanceof fmb) {
                if (ambVar.period == 0 && ambVar.proximity_notification_radius == 0) {
                    xfc xfcVar = new xfc();
                    amb ambVar4 = pmbVar.send_message;
                    xfcVar.geo = ambVar4.geo;
                    xfcVar.heading = ambVar4.heading;
                    b = fba.b(xfcVar, j, z77Var, z77Var2, ambVar4.reply_markup, hashMap, z, i);
                } else {
                    yfc yfcVar = new yfc();
                    amb ambVar5 = pmbVar.send_message;
                    int i4 = ambVar5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    yfcVar.period = i4;
                    yfcVar.geo = ambVar5.geo;
                    yfcVar.heading = ambVar5.heading;
                    yfcVar.proximity_notification_radius = ambVar5.proximity_notification_radius;
                    b = fba.b(yfcVar, j, z77Var, z77Var2, ambVar5.reply_markup, hashMap, z, i);
                }
                b.K = v8aVar;
                b.J = nu1Var;
                b.S = j2;
                b.T = j3;
                B(l5Var.a).q0(b);
                return;
            }
            if (ambVar instanceof dmb) {
                ead eadVar = new ead();
                amb ambVar6 = pmbVar.send_message;
                eadVar.phone = ambVar6.phone_number;
                eadVar.first_name = ambVar6.first_name;
                eadVar.last_name = ambVar6.last_name;
                rrc rrcVar = new rrc();
                rrcVar.text = pmbVar.send_message.vcard;
                rrcVar.platform = "";
                rrcVar.reason = "";
                eadVar.restriction_reason.add(rrcVar);
                fba c = fba.c(eadVar, j, z77Var, z77Var2, pmbVar.send_message.reply_markup, hashMap, z, i, 0);
                c.K = v8aVar;
                c.J = nu1Var;
                c.S = j2;
                c.T = j3;
                B(l5Var.a).q0(c);
                return;
            }
            if (!(ambVar instanceof imb)) {
                if (ambVar instanceof lmb) {
                    jdd jddVar3 = new jdd();
                    jddVar3.url = ((lmb) ambVar).url;
                    amb ambVar7 = pmbVar.send_message;
                    fba d2 = fba.d(ambVar7.message, j, z77Var, z77Var2, jddVar3, !ambVar7.no_webpage, ambVar7.entities, ambVar7.reply_markup, hashMap, z, i, 0, null, false);
                    d2.K = v8aVar;
                    d2.J = nu1Var;
                    d2.S = j2;
                    d2.T = j3;
                    d2.L = pmbVar.send_message.invert_media;
                    B(l5Var.a).q0(d2);
                    return;
                }
                return;
            }
            if (nth.B(j)) {
                return;
            }
            imb imbVar = (imb) pmbVar.send_message;
            TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
            tL_messageMediaInvoice.shipping_address_requested = imbVar.shipping_address_requested;
            tL_messageMediaInvoice.test = imbVar.test;
            tL_messageMediaInvoice.title = imbVar.title;
            tL_messageMediaInvoice.description = imbVar.description;
            ocd ocdVar = imbVar.photo;
            if (ocdVar != null) {
                tL_messageMediaInvoice.webPhoto = ocdVar;
                tL_messageMediaInvoice.flags |= 1;
            }
            tL_messageMediaInvoice.currency = imbVar.currency;
            tL_messageMediaInvoice.total_amount = imbVar.total_amount;
            tL_messageMediaInvoice.start_param = "";
            fba e2 = fba.e(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, z77Var, z77Var2, null, true, null, null, pmbVar.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
            e2.K = v8aVar;
            e2.J = nu1Var;
            e2.S = j2;
            e2.T = j3;
            B(l5Var.a).q0(e2);
        }
    }

    public static void S(l5 l5Var, String str, String str2, Uri uri, String str3, String str4, long j, z77 z77Var, z77 z77Var2, e0d e0dVar, nu1 nu1Var, boolean z, lh3 lh3Var, v8a v8aVar) {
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
        U(0, j, 0L, 0L, 0L, l5Var, nu1Var, lh3Var, z77Var, z77Var2, null, null, null, v8aVar, e0dVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:284|285|(7:287|288|289|290|291|292|293)(1:340)|(3:303|304|(3:306|307|(5:309|296|297|298|299)))|295|296|297|298|299) */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x01f5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x01f6, code lost:
    
        r29 = r3;
        qe4.g(r0, true);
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
    public static int T(l5 l5Var, String str, String str2, Uri uri, String str3, final long j, final z77 z77Var, final z77 z77Var2, final e0d e0dVar, final nu1 nu1Var, final ArrayList arrayList, final z77 z77Var3, long[] jArr, boolean z, CharSequence charSequence, final boolean z2, int i, Integer[] numArr, boolean z3, final v8a v8aVar, final long j2, final boolean z4, final long j3, final long j4, final ha7 ha7Var, final tn8 tn8Var, final int i2) {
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
        c20 a;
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
        final l5 l5Var2;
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
        l5 l5Var3 = l5Var;
        String str26 = str;
        String str27 = str2;
        long j8 = tn8Var != null ? tn8Var.c : 0L;
        if (((str26 == null || str26.length() == 0) && uri == null) || ((uri != null && pm.K1(uri, 0)) || (str26 != null && pm.K1(Uri.fromFile(new File(str26)), 0)))) {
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
                        qe4.g(e, z11);
                        i16 = z11;
                        if (le4.o(l5Var3.a, j7)) {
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
                        qe4.g(e, z11);
                        i16 = z11;
                        if (le4.o(l5Var3.a, j7)) {
                        }
                        return i3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i3 = 2;
                    mimeTypeMap = singleton;
                    z11 = 1;
                    j5 = 0;
                    qe4.g(e, z11);
                    i16 = z11;
                    if (le4.o(l5Var3.a, j7)) {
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
            if (le4.o(l5Var3.a, j7)) {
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
                                if (le4.o(l5Var3.a, file.length())) {
                                    boolean B = nth.B(j);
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
                                                                                    qe4.g(e, z10);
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
                                                                                    if (tn8Var == null) {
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
                                                                                    l5Var2 = l5Var;
                                                                                    i11 = i;
                                                                                    if (j6 != 0) {
                                                                                    }
                                                                                    final TLRPC.TL_document tL_document3 = tL_document;
                                                                                    int i18 = i17;
                                                                                    pm.h3(new Runnable() { // from class: z9a
                                                                                        @Override // java.lang.Runnable
                                                                                        public final void run() {
                                                                                            z77 z77Var4 = z77.this;
                                                                                            l5 l5Var4 = l5Var2;
                                                                                            TLRPC.TL_document tL_document4 = tL_document3;
                                                                                            String str28 = str4;
                                                                                            HashMap hashMap2 = hashMap;
                                                                                            String str29 = str19;
                                                                                            if (z77Var4 != null) {
                                                                                                hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                                return;
                                                                                            }
                                                                                            fba g = fba.g(tL_document4, null, str28, j, z77Var, z77Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                            g.H = e0dVar;
                                                                                            g.J = nu1Var;
                                                                                            g.K = v8aVar;
                                                                                            g.Q = j2;
                                                                                            g.L = z4;
                                                                                            g.S = j3;
                                                                                            g.T = j4;
                                                                                            g.V = ha7Var;
                                                                                            g.k = i2;
                                                                                            g.j = tn8Var;
                                                                                            hba.B(l5Var4.a).q0(g);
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
                                                                                qe4.g(e, z10);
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
                                                                                if (tn8Var == null) {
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
                                                                                l5Var2 = l5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32 = tL_document;
                                                                                int i182 = i172;
                                                                                pm.h3(new Runnable() { // from class: z9a
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        z77 z77Var4 = z77.this;
                                                                                        l5 l5Var4 = l5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (z77Var4 != null) {
                                                                                            hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        fba g = fba.g(tL_document4, null, str28, j, z77Var, z77Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = e0dVar;
                                                                                        g.J = nu1Var;
                                                                                        g.K = v8aVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = ha7Var;
                                                                                        g.k = i2;
                                                                                        g.j = tn8Var;
                                                                                        hba.B(l5Var4.a).q0(g);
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
                                                                                qe4.g(e8, true);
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
                                                                        qe4.g(e, z10);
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
                                                                        if (tn8Var == null) {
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
                                                                        l5Var2 = l5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document322 = tL_document;
                                                                        int i1822 = i1722;
                                                                        pm.h3(new Runnable() { // from class: z9a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                z77 z77Var4 = z77.this;
                                                                                l5 l5Var4 = l5Var2;
                                                                                TLRPC.TL_document tL_document4 = tL_document322;
                                                                                String str28 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (z77Var4 != null) {
                                                                                    hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                fba g = fba.g(tL_document4, null, str28, j, z77Var, z77Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                g.H = e0dVar;
                                                                                g.J = nu1Var;
                                                                                g.K = v8aVar;
                                                                                g.Q = j2;
                                                                                g.L = z4;
                                                                                g.S = j3;
                                                                                g.T = j4;
                                                                                g.V = ha7Var;
                                                                                g.k = i2;
                                                                                g.j = tn8Var;
                                                                                hba.B(l5Var4.a).q0(g);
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
                                                                                qe4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                    try {
                                                                                        mediaMetadataRetriever2.release();
                                                                                    } catch (Exception e11) {
                                                                                        qe4.g(e11, z10);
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
                                                                                if (tn8Var == null) {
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
                                                                                l5Var2 = l5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document3222 = tL_document;
                                                                                int i18222 = i17222;
                                                                                pm.h3(new Runnable() { // from class: z9a
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        z77 z77Var4 = z77.this;
                                                                                        l5 l5Var4 = l5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document3222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (z77Var4 != null) {
                                                                                            hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        fba g = fba.g(tL_document4, null, str28, j, z77Var, z77Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = e0dVar;
                                                                                        g.J = nu1Var;
                                                                                        g.K = v8aVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = ha7Var;
                                                                                        g.k = i2;
                                                                                        g.j = tn8Var;
                                                                                        hba.B(l5Var4.a).q0(g);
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
                                                                                qe4.g(e, z10);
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
                                                                                if (tn8Var == null) {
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
                                                                                l5Var2 = l5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32222 = tL_document;
                                                                                int i182222 = i172222;
                                                                                pm.h3(new Runnable() { // from class: z9a
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        z77 z77Var4 = z77.this;
                                                                                        l5 l5Var4 = l5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (z77Var4 != null) {
                                                                                            hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        fba g = fba.g(tL_document4, null, str28, j, z77Var, z77Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = e0dVar;
                                                                                        g.J = nu1Var;
                                                                                        g.K = v8aVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = ha7Var;
                                                                                        g.k = i2;
                                                                                        g.j = tn8Var;
                                                                                        hba.B(l5Var4.a).q0(g);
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
                                                                    if (z77Var3 == null) {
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
                                                                            qe4.g(e, z10);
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
                                                                            if (tn8Var == null) {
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
                                                                            l5Var2 = l5Var;
                                                                            i11 = i;
                                                                            if (j6 != 0) {
                                                                            }
                                                                            final TLRPC.TL_document tL_document322222 = tL_document;
                                                                            int i1822222 = i1722222;
                                                                            pm.h3(new Runnable() { // from class: z9a
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    z77 z77Var4 = z77.this;
                                                                                    l5 l5Var4 = l5Var2;
                                                                                    TLRPC.TL_document tL_document4 = tL_document322222;
                                                                                    String str28 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str29 = str19;
                                                                                    if (z77Var4 != null) {
                                                                                        hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                        return;
                                                                                    }
                                                                                    fba g = fba.g(tL_document4, null, str28, j, z77Var, z77Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                    g.H = e0dVar;
                                                                                    g.J = nu1Var;
                                                                                    g.K = v8aVar;
                                                                                    g.Q = j2;
                                                                                    g.L = z4;
                                                                                    g.S = j3;
                                                                                    g.T = j4;
                                                                                    g.V = ha7Var;
                                                                                    g.k = i2;
                                                                                    g.j = tn8Var;
                                                                                    hba.B(l5Var4.a).q0(g);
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
                                                        boolean z13 = tn8Var == null;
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
                                                            Object[] i0 = wi7.c0(l5Var3.a).i0(!B ? 1 : 4, str27);
                                                            if (i0 != null) {
                                                                Object obj6 = i0[0];
                                                                if (obj6 instanceof TLRPC.TL_document) {
                                                                    tL_document2 = (TLRPC.TL_document) obj6;
                                                                    str21 = (String) i0[1];
                                                                    if (tL_document2 == null || str4.equals(str27) || B) {
                                                                        str22 = str21;
                                                                    } else {
                                                                        wi7 c0 = wi7.c0(l5Var3.a);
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
                                                                                l5Var3 = l5Var;
                                                                                obj5 = "mp3";
                                                                                v(l5Var3, z7, tL_document4, str4, null, 0L, false);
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
                                                                    l5Var3 = l5Var;
                                                                    obj5 = "mp3";
                                                                    v(l5Var3, z7, tL_document42, str4, null, 0L, false);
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
                                                            l5Var3 = l5Var;
                                                            obj5 = "mp3";
                                                            v(l5Var3, z7, tL_document422, str4, null, 0L, false);
                                                            str15 = str23;
                                                            tL_document = tL_document422;
                                                        }
                                                        if (tL_document != null) {
                                                            tL_document = new TLRPC.TL_document();
                                                            str16 = str15;
                                                            tL_document.id = j5;
                                                            tL_document.date = ConnectionsManager.getInstance(l5Var3.a).getCurrentTime();
                                                            mvb mvbVar = new mvb();
                                                            mvbVar.file_name = str13;
                                                            tL_document.file_reference = new byte[0];
                                                            tL_document.attributes.add(mvbVar);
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
                                                            if (!z3 && str28.equals("image/gif") && (z77Var3 == null || z77Var3.i1() == 0)) {
                                                                try {
                                                                    H = sq5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                } catch (Exception e17) {
                                                                    e = e17;
                                                                    z9 = z14;
                                                                }
                                                                if (H != null) {
                                                                    mvbVar.file_name = "animation.gif";
                                                                    tL_document.attributes.add(new kvb());
                                                                    z9 = z14;
                                                                    try {
                                                                        TLRPC.PhotoSize V = sq5.V(H, 90.0f, 90.0f, 55, z9);
                                                                        if (V != null) {
                                                                            tL_document.thumbs.add(V);
                                                                            tL_document.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        i12 = 1;
                                                                    } catch (Exception e18) {
                                                                        e = e18;
                                                                        i12 = 1;
                                                                        qe4.g(e, true);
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
                                                                        l5Var2 = l5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document3222222 = tL_document;
                                                                        int i18222222 = i17222222;
                                                                        pm.h3(new Runnable() { // from class: z9a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                z77 z77Var4 = z77.this;
                                                                                l5 l5Var4 = l5Var2;
                                                                                TLRPC.TL_document tL_document43 = tL_document3222222;
                                                                                String str282 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (z77Var4 != null) {
                                                                                    hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                fba g = fba.g(tL_document43, null, str282, j, z77Var, z77Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                g.H = e0dVar;
                                                                                g.J = nu1Var;
                                                                                g.K = v8aVar;
                                                                                g.Q = j2;
                                                                                g.L = z4;
                                                                                g.S = j3;
                                                                                g.T = j4;
                                                                                g.V = ha7Var;
                                                                                g.k = i2;
                                                                                g.j = tn8Var;
                                                                                hba.B(l5Var4.a).q0(g);
                                                                            }
                                                                        });
                                                                        return i18222222;
                                                                    }
                                                                    if (bitmap3 != null) {
                                                                        Bitmap bitmap5 = bitmap3;
                                                                        TLRPC.PhotoSize V2 = sq5.V(bitmap5, 132.0f, 132.0f, 55, z9);
                                                                        if (V2 != null) {
                                                                            tL_document.thumbs.add(V2);
                                                                            tL_document.flags |= i12;
                                                                        }
                                                                        bitmap5.recycle();
                                                                    }
                                                                    if (tL_document.mime_type.equals("image/webp") && z77Var3 == null) {
                                                                        options = new BitmapFactory.Options();
                                                                        try {
                                                                            options.inJustDecodeBounds = true;
                                                                            BitmapFactory.decodeFile(str4, options);
                                                                        } catch (Exception e19) {
                                                                            qe4.g(e19, true);
                                                                        }
                                                                        i13 = options.outWidth;
                                                                        if (i13 != 0 && (i14 = options.outHeight) != 0 && i13 <= 800 && i14 <= 800) {
                                                                            pvb pvbVar = new pvb();
                                                                            str17 = str14;
                                                                            pvbVar.alt = str17;
                                                                            pvbVar.stickerset = new z6c();
                                                                            tL_document.attributes.add(pvbVar);
                                                                            ovb ovbVar = new ovb();
                                                                            ovbVar.w = options.outWidth;
                                                                            ovbVar.h = options.outHeight;
                                                                            tL_document.attributes.add(ovbVar);
                                                                            z8 = z9;
                                                                            X = sq5.X(null, sq5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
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
                                                                                    if ((str30 == null || !(str30.toLowerCase().startsWith("image/") || tL_document.mime_type.toLowerCase().startsWith("video/mp4"))) && !z77.y(tL_document)) {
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
                                                                                l5Var2 = l5Var;
                                                                                i11 = i;
                                                                            } else {
                                                                                if (numArr == null || num2 == null || num2 == numArr[i172222222] || tn8Var != null) {
                                                                                    l5Var2 = l5Var;
                                                                                    i11 = i;
                                                                                } else {
                                                                                    l5Var2 = l5Var;
                                                                                    i11 = i;
                                                                                    y(l5Var2, jArr[i172222222], i11);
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
                                                                            pm.h3(new Runnable() { // from class: z9a
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    z77 z77Var4 = z77.this;
                                                                                    l5 l5Var4 = l5Var2;
                                                                                    TLRPC.TL_document tL_document43 = tL_document32222222;
                                                                                    String str282 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str292 = str19;
                                                                                    if (z77Var4 != null) {
                                                                                        hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                        return;
                                                                                    }
                                                                                    fba g = fba.g(tL_document43, null, str282, j, z77Var, z77Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                                    g.H = e0dVar;
                                                                                    g.J = nu1Var;
                                                                                    g.K = v8aVar;
                                                                                    g.Q = j2;
                                                                                    g.L = z4;
                                                                                    g.S = j3;
                                                                                    g.T = j4;
                                                                                    g.V = ha7Var;
                                                                                    g.k = i2;
                                                                                    g.j = tn8Var;
                                                                                    hba.B(l5Var4.a).q0(g);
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
                                                                    pvb pvbVar2 = new pvb();
                                                                    str17 = str14;
                                                                    pvbVar2.alt = str17;
                                                                    pvbVar2.stickerset = new z6c();
                                                                    tL_document.attributes.add(pvbVar2);
                                                                    ovb ovbVar2 = new ovb();
                                                                    ovbVar2.w = options.outWidth;
                                                                    ovbVar2.h = options.outHeight;
                                                                    tL_document.attributes.add(ovbVar2);
                                                                    z8 = z9;
                                                                    X = sq5.X(null, sq5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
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
                                                                    l5Var2 = l5Var;
                                                                    i11 = i;
                                                                    if (j6 != 0) {
                                                                    }
                                                                    final TLRPC.TL_document tL_document322222222 = tL_document;
                                                                    int i1822222222 = i1722222222;
                                                                    pm.h3(new Runnable() { // from class: z9a
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            z77 z77Var4 = z77.this;
                                                                            l5 l5Var4 = l5Var2;
                                                                            TLRPC.TL_document tL_document43 = tL_document322222222;
                                                                            String str282 = str4;
                                                                            HashMap hashMap2 = hashMap;
                                                                            String str292 = str19;
                                                                            if (z77Var4 != null) {
                                                                                hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                return;
                                                                            }
                                                                            fba g = fba.g(tL_document43, null, str282, j, z77Var, z77Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                            g.H = e0dVar;
                                                                            g.J = nu1Var;
                                                                            g.K = v8aVar;
                                                                            g.Q = j2;
                                                                            g.L = z4;
                                                                            g.S = j3;
                                                                            g.T = j4;
                                                                            g.V = ha7Var;
                                                                            g.k = i2;
                                                                            g.j = tn8Var;
                                                                            hba.B(l5Var4.a).q0(g);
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
                                                        l5Var2 = l5Var;
                                                        i11 = i;
                                                        if (j6 != 0) {
                                                        }
                                                        final TLRPC.TL_document tL_document3222222222 = tL_document;
                                                        int i18222222222 = i17222222222;
                                                        pm.h3(new Runnable() { // from class: z9a
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                z77 z77Var4 = z77.this;
                                                                l5 l5Var4 = l5Var2;
                                                                TLRPC.TL_document tL_document43 = tL_document3222222222;
                                                                String str282 = str4;
                                                                HashMap hashMap2 = hashMap;
                                                                String str292 = str19;
                                                                if (z77Var4 != null) {
                                                                    hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                    return;
                                                                }
                                                                fba g = fba.g(tL_document43, null, str282, j, z77Var, z77Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                g.H = e0dVar;
                                                                g.J = nu1Var;
                                                                g.K = v8aVar;
                                                                g.Q = j2;
                                                                g.L = z4;
                                                                g.S = j3;
                                                                g.T = j4;
                                                                g.V = ha7Var;
                                                                g.k = i2;
                                                                g.j = tn8Var;
                                                                hba.B(l5Var4.a).q0(g);
                                                            }
                                                        });
                                                        return i18222222222;
                                                    }
                                                    if (tL_documentAttributeAudio != null) {
                                                        StringBuilder l = c50.l(str27, MediaStreamTrack.AUDIO_TRACK_KIND);
                                                        l.append(file2.length());
                                                        sb = l.toString();
                                                    } else {
                                                        StringBuilder l2 = c50.l(str27, "");
                                                        l2.append(file2.length());
                                                        sb = l2.toString();
                                                    }
                                                    str27 = sb;
                                                }
                                                z6 = false;
                                                if (tn8Var == null) {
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
                                                l5Var2 = l5Var;
                                                i11 = i;
                                                if (j6 != 0) {
                                                }
                                                final TLRPC.TL_document tL_document32222222222 = tL_document;
                                                int i182222222222 = i172222222222;
                                                pm.h3(new Runnable() { // from class: z9a
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        z77 z77Var4 = z77.this;
                                                        l5 l5Var4 = l5Var2;
                                                        TLRPC.TL_document tL_document43 = tL_document32222222222;
                                                        String str282 = str4;
                                                        HashMap hashMap2 = hashMap;
                                                        String str292 = str19;
                                                        if (z77Var4 != null) {
                                                            hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                            return;
                                                        }
                                                        fba g = fba.g(tL_document43, null, str282, j, z77Var, z77Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                        g.H = e0dVar;
                                                        g.J = nu1Var;
                                                        g.K = v8aVar;
                                                        g.Q = j2;
                                                        g.L = z4;
                                                        g.S = j3;
                                                        g.T = j4;
                                                        g.V = ha7Var;
                                                        g.k = i2;
                                                        g.j = tn8Var;
                                                        hba.B(l5Var4.a).q0(g);
                                                    }
                                                });
                                                return i182222222222;
                                            }
                                            str7 = name;
                                            obj = "flac";
                                            obj2 = "opus";
                                            file2 = file;
                                            a = c20.a(file2);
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
                                            if (tn8Var == null) {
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
                                            l5Var2 = l5Var;
                                            i11 = i;
                                            if (j6 != 0) {
                                            }
                                            final TLRPC.TL_document tL_document322222222222 = tL_document;
                                            int i1822222222222 = i1722222222222;
                                            pm.h3(new Runnable() { // from class: z9a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    z77 z77Var4 = z77.this;
                                                    l5 l5Var4 = l5Var2;
                                                    TLRPC.TL_document tL_document43 = tL_document322222222222;
                                                    String str282 = str4;
                                                    HashMap hashMap2 = hashMap;
                                                    String str292 = str19;
                                                    if (z77Var4 != null) {
                                                        hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                        return;
                                                    }
                                                    fba g = fba.g(tL_document43, null, str282, j, z77Var, z77Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                    g.H = e0dVar;
                                                    g.J = nu1Var;
                                                    g.K = v8aVar;
                                                    g.Q = j2;
                                                    g.L = z4;
                                                    g.S = j3;
                                                    g.T = j4;
                                                    g.V = ha7Var;
                                                    g.k = i2;
                                                    g.j = tn8Var;
                                                    hba.B(l5Var4.a).q0(g);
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
                                    a = c20.a(file2);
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
                                    if (tn8Var == null) {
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
                                    l5Var2 = l5Var;
                                    i11 = i;
                                    if (j6 != 0) {
                                    }
                                    final TLRPC.TL_document tL_document3222222222222 = tL_document;
                                    int i18222222222222 = i17222222222222;
                                    pm.h3(new Runnable() { // from class: z9a
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            z77 z77Var4 = z77.this;
                                            l5 l5Var4 = l5Var2;
                                            TLRPC.TL_document tL_document43 = tL_document3222222222222;
                                            String str282 = str4;
                                            HashMap hashMap2 = hashMap;
                                            String str292 = str19;
                                            if (z77Var4 != null) {
                                                hba.B(l5Var4.a).s(z77Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                return;
                                            }
                                            fba g = fba.g(tL_document43, null, str282, j, z77Var, z77Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                            g.H = e0dVar;
                                            g.J = nu1Var;
                                            g.K = v8aVar;
                                            g.Q = j2;
                                            g.L = z4;
                                            g.S = j3;
                                            g.T = j4;
                                            g.V = ha7Var;
                                            g.k = i2;
                                            g.j = tn8Var;
                                            hba.B(l5Var4.a).q0(g);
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

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final l5 l5Var, final nu1 nu1Var, final lh3 lh3Var, final z77 z77Var, final z77 z77Var2, final z77 z77Var3, final ha7 ha7Var, final tn8 tn8Var, final v8a v8aVar, final e0d e0dVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final boolean z, final boolean z2) {
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            return;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() == arrayList2.size()) {
            Utilities.e.b(new Runnable() { // from class: qaa
                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    boolean z3;
                    String str3;
                    long j5;
                    int i3;
                    l5 l5Var2;
                    Uri uri;
                    long j6;
                    ha7 ha7Var2;
                    long j7;
                    int i4;
                    ArrayList arrayList7;
                    boolean z4;
                    long[] jArr = new long[1];
                    Integer[] numArr = new Integer[1];
                    long j8 = j;
                    boolean B = nth.B(j8);
                    ArrayList arrayList8 = arrayList;
                    String str4 = str;
                    tn8 tn8Var2 = tn8Var;
                    l5 l5Var3 = l5Var;
                    int i5 = i;
                    String str5 = str2;
                    z77 z77Var4 = z77Var;
                    z77 z77Var5 = z77Var2;
                    e0d e0dVar2 = e0dVar;
                    String str6 = str5;
                    nu1 nu1Var2 = nu1Var;
                    ArrayList arrayList9 = arrayList4;
                    z77 z77Var6 = z77Var3;
                    boolean z5 = z;
                    lh3 lh3Var2 = lh3Var;
                    v8a v8aVar2 = v8aVar;
                    lh3 lh3Var3 = lh3Var2;
                    int i6 = i5;
                    long j9 = j2;
                    boolean z6 = z2;
                    String str7 = str4;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    ha7 ha7Var3 = ha7Var;
                    if (arrayList8 != null) {
                        int size = arrayList8.size();
                        int i7 = 0;
                        i2 = 0;
                        int i8 = 0;
                        z3 = true;
                        while (i7 < size) {
                            lh3 lh3Var4 = lh3Var3;
                            String str8 = i7 == 0 ? str7 : null;
                            boolean z7 = z6;
                            if (B || size <= 1 || i8 % 10 != 0 || tn8Var2 != null) {
                                ha7Var2 = ha7Var3;
                                j7 = j8;
                                i4 = i6;
                            } else {
                                ha7Var2 = ha7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i4 = i6;
                                    hba.y(l5Var3, j13, i4);
                                } else {
                                    i4 = i6;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i8 = 0;
                            }
                            int i9 = i8 + 1;
                            long j14 = jArr[0];
                            if ((tn8Var2 == null && i9 == 10) || i7 == size - 1) {
                                arrayList7 = arrayList9;
                                z4 = true;
                            } else {
                                arrayList7 = arrayList9;
                                z4 = false;
                            }
                            String str9 = (String) arrayList8.get(i7);
                            ha7 ha7Var4 = ha7Var2;
                            String str10 = (String) arrayList2.get(i7);
                            int i10 = i9;
                            String str11 = str6;
                            ArrayList arrayList10 = i7 == 0 ? arrayList7 : null;
                            String str12 = str7;
                            boolean z8 = lh3Var4 == null;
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
                            i2 = hba.T(l5Var3, str9, str10, null, str11, j8, z77Var4, z77Var5, e0dVar2, nu1Var2, arrayList10, z77Var6, jArr, z4, str8, z5, i13, numArr, z8, v8aVar2, j10, z7, j11, j12, ha7Var4, tn8Var2, arrayList11 != null ? ((Integer) arrayList11.get(i7)).intValue() : -1);
                            l5 l5Var4 = l5Var3;
                            long j17 = jArr[0];
                            if (j14 != j17 || j17 == -1) {
                                i10 = 1;
                            }
                            if (i2 != 0 && z4 && tn8Var2 == null && j17 != 0) {
                                hba.y(l5Var4, j17, i13);
                                jArr[0] = 0;
                                i10 = 0;
                            }
                            int i14 = i11 + 1;
                            i6 = i13;
                            l5Var3 = l5Var4;
                            str6 = str11;
                            ha7Var3 = ha7Var4;
                            z3 = false;
                            arrayList8 = arrayList12;
                            arrayList9 = arrayList13;
                            str7 = str12;
                            j10 = j15;
                            lh3Var3 = lh3Var4;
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
                    l5 l5Var5 = l5Var3;
                    ArrayList arrayList14 = arrayList8;
                    ha7 ha7Var5 = ha7Var3;
                    String str13 = str6;
                    ArrayList arrayList15 = arrayList9;
                    lh3 lh3Var5 = lh3Var3;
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
                            if (B || size2 <= 1 || i17 % 10 != 0 || tn8Var2 != null) {
                                str3 = str13;
                                j5 = j8;
                            } else {
                                str3 = str13;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    hba.y(l5Var5, j19, i15);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i17 = 0;
                            }
                            int i18 = i17 + 1;
                            long j20 = jArr[0];
                            boolean z11 = (tn8Var2 == null && i18 == 10) || i16 == size2 + (-1);
                            Uri uri2 = (Uri) arrayList16.get(i16);
                            boolean z12 = lh3Var5 == null;
                            if (z3) {
                                i3 = size2;
                                l5Var2 = l5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                l5Var2 = l5Var5;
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
                            i2 = hba.T(l5Var2, null, null, uri, str13, j8, z77Var4, z77Var5, e0dVar2, nu1Var2, arrayList17, z77Var6, jArr, z11, str15, z5, i20, numArr, z12, v8aVar2, j6, z13, j11, j12, ha7Var5, tn8Var2, intValue);
                            i15 = i20;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i21 = 1;
                            }
                            if (i2 == 0 || !z11 || tn8Var2 != null || j21 == 0) {
                                i17 = i21;
                            } else {
                                hba.y(l5Var2, j21, i15);
                                jArr[0] = 0;
                                i17 = 0;
                            }
                            i16 = i19 + 1;
                            l5Var5 = l5Var2;
                            z10 = z13;
                            z3 = false;
                            size2 = i22;
                            arrayList16 = arrayList18;
                        }
                    }
                    l5 l5Var6 = l5Var5;
                    int i23 = i2;
                    if (lh3Var5 != null) {
                        ((qt5) lh3Var5.b).e();
                    }
                    if (i23 != 0) {
                        pm.h3(new uh7(i23, l5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(l5 l5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, z77 z77Var, z77 z77Var2, boolean z, int i) {
        l5 l5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            l5Var2 = l5Var;
            ArrayList Z = cw6.e0(l5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            l5Var2 = l5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        U(i, j, 0L, 0L, 0L, l5Var2, null, null, z77Var, z77Var2, null, null, null, null, null, charSequence2 != null ? charSequence2.toString() : null, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, z, false);
    }

    public static void W(final l5 l5Var, final ArrayList arrayList, final long j, final z77 z77Var, final z77 z77Var2, final e0d e0dVar, final nu1 nu1Var, final boolean z, boolean z2, final z77 z77Var3, final woc wocVar, final boolean z3, final int i, final int i2, final boolean z4, final lh3 lh3Var, final v8a v8aVar, final long j2, final boolean z5, final long j3, final long j4, final ha7 ha7Var, final tn8 tn8Var, final boolean z6) {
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
                if (((gba) arrayList.get(i3)).h > 0) {
                    z7 = false;
                    break;
                }
                i3++;
            }
        }
        final long j5 = tn8Var != null ? tn8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() { // from class: naa
            @Override // java.lang.Runnable
            public final void run() {
                hba.J(arrayList, j, z, z7, z8, l5Var, j5, z77Var3, wocVar, z77Var, z77Var2, z3, i, i2, e0dVar, nu1Var, v8aVar, j2, z5, j3, j4, ha7Var, tn8Var, z6, lh3Var, z4);
            }
        });
    }

    public static void X(l5 l5Var, Uri uri, long j, z77 z77Var, z77 z77Var2, lh3 lh3Var, z77 z77Var3, boolean z, int i, v8a v8aVar) {
        Y(l5Var, null, null, uri, j, z77Var, z77Var2, null, null, null, lh3Var, 0, z77Var3, null, z, i, false, null, v8aVar, 0L, 0L, 0L, null);
    }

    public static void Y(l5 l5Var, String str, String str2, Uri uri, long j, z77 z77Var, z77 z77Var2, nu1 nu1Var, ArrayList arrayList, ArrayList arrayList2, lh3 lh3Var, int i, z77 z77Var3, bmf bmfVar, boolean z, int i2, boolean z2, CharSequence charSequence, v8a v8aVar, long j2, long j3, long j4, ha7 ha7Var) {
        gba gbaVar = new gba();
        gbaVar.c = str;
        gbaVar.e = str2;
        gbaVar.a = uri;
        if (charSequence != null) {
            gbaVar.d = charSequence.toString();
        }
        gbaVar.i = arrayList;
        gbaVar.h = i;
        if (arrayList2 != null) {
            gbaVar.j = new ArrayList(arrayList2);
        }
        gbaVar.k = bmfVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(gbaVar);
        W(l5Var, arrayList3, j, z77Var, z77Var2, null, nu1Var, z2, false, z77Var3, null, z, i2, 0, false, lh3Var, v8aVar, j2, false, j3, j4, ha7Var, null, false);
    }

    public static void Z(l5 l5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        wi7.c0(l5Var.a).a.b(new a9a(charSequence, l5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, l5 l5Var, nu1 nu1Var, z77 z77Var, z77 z77Var2, z77 z77Var3, ha7 ha7Var, v8a v8aVar, e0d e0dVar, bmf bmfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, boolean z, boolean z2, boolean z3) {
        if (str == null || str.length() == 0) {
            return;
        }
        new Thread(new v9a(i, i2, j, j2, j3, j4, l5Var, nu1Var, z77Var3, z77Var, z77Var2, ha7Var, v8aVar, e0dVar, bmfVar, charSequence, str, str2, arrayList, photo, z3, z, z2)).start();
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (pn pnVar : (pn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), pn.class)) {
                if (pnVar.fromEmojiKeyboard) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void i(urc urcVar) {
        if (urcVar != null) {
            urcVar.parentRichText = null;
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                i(urcVar2);
            }
            ArrayList<urc> arrayList = urcVar.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    urc urcVar3 = arrayList.get(i);
                    i++;
                    i(urcVar3);
                }
            }
        }
    }

    public static void j(wjc wjcVar, IdentityHashMap identityHashMap) {
        if (wjcVar == null || identityHashMap.put(wjcVar, Boolean.TRUE) != null) {
            return;
        }
        for (Field field : wjcVar.getClass().getFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                try {
                    Object obj = field.get(wjcVar);
                    if (obj instanceof urc) {
                        i((urc) obj);
                    } else if (obj instanceof wjc) {
                        j((wjc) obj, identityHashMap);
                    } else if (obj instanceof ylc) {
                        i(((ylc) obj).text);
                        i(((ylc) obj).credit);
                    } else if (obj instanceof List) {
                        for (Object obj2 : (List) obj) {
                            if (obj2 instanceof wjc) {
                                j((wjc) obj2, identityHashMap);
                            } else if (obj2 instanceof urc) {
                                i((urc) obj2);
                            } else if ((obj2 instanceof zlc) || (obj2 instanceof emc)) {
                                for (Field field2 : obj2.getClass().getFields()) {
                                    if (!Modifier.isStatic(field2.getModifiers())) {
                                        try {
                                            Object obj3 = field2.get(obj2);
                                            if (obj3 instanceof urc) {
                                                i((urc) obj3);
                                            } else if (obj3 instanceof List) {
                                                for (Object obj4 : (List) obj3) {
                                                    if (obj4 instanceof wjc) {
                                                        j((wjc) obj4, identityHashMap);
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
                jvb jvbVar = (jvb) arrayList.get(i);
                if (jvbVar instanceof qvb) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = jvbVar.flags;
                    tL_documentAttributeVideo_layer159.round_message = jvbVar.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = jvbVar.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = jvbVar.duration;
                    tL_documentAttributeVideo_layer159.w = jvbVar.w;
                    tL_documentAttributeVideo_layer159.h = jvbVar.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(jvbVar);
                }
            }
        }
        return arrayList2;
    }

    public static x5c l0(trc trcVar, ArrayList arrayList) {
        x5c x5cVar = new x5c();
        if (trcVar != null) {
            x5cVar.rtl = trcVar.rtl;
            x5cVar.blocks = new ArrayList<>(trcVar.blocks.size());
            byte b = 0;
            for (int i = 0; i < trcVar.blocks.size(); i++) {
                x5cVar.blocks.add(x0(trcVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = trcVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                x5cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = trcVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    x4c x4cVar = new x4c(b);
                    x4cVar.id = photo2.id;
                    x4cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    x4cVar.file_reference = bArr;
                    x5cVar.photos.add(x4cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = trcVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                x5cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = trcVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    d1c d1cVar = new d1c(b);
                    d1cVar.id = document2.id;
                    d1cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    d1cVar.file_reference = bArr2;
                    x5cVar.documents.add(d1cVar);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                x5cVar.flags |= 16;
                x5cVar.users.addAll(arrayList);
            }
        }
        return x5cVar;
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

    public static bmf n(long j, String str) {
        long e;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (!n21.a) {
                return null;
            }
            qe4.b("video hasn't avc1 atom");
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
        bmf bmfVar = new bmf();
        bmfVar.a = -1L;
        bmfVar.b = -1L;
        bmfVar.m = B;
        bmfVar.o = str;
        bmfVar.p = j;
        bmfVar.n = i;
        bmfVar.r = (long) Math.ceil(f);
        boolean z = true;
        int i2 = iArr[1];
        bmfVar.h = i2;
        bmfVar.k = i2;
        int i3 = iArr[2];
        bmfVar.i = i3;
        bmfVar.l = i3;
        bmfVar.g = iArr[8];
        bmfVar.w = (long) (f * 1000.0f);
        float max = Math.max(i2, i3);
        float f2 = 1280.0f;
        int i4 = max > 1280.0f ? 4 : max > 854.0f ? 3 : max > 640.0f ? 2 : 1;
        ls3 q = ls3.q(zhf.w0);
        int e2 = a.e();
        int round = Math.round((e2 == 1 ? q.p().h : e2 == 2 ? q.o().h : q.n().h) / (100.0f / i4));
        if (round > i4) {
            round = i4;
        }
        if (new File(str).length() < 1048576000) {
            if (round != i4 || Math.max(bmfVar.h, bmfVar.i) > 1280) {
                if (round == 1) {
                    f2 = 432.0f;
                } else if (round == 2) {
                    f2 = 640.0f;
                } else if (round == 3) {
                    f2 = 848.0f;
                }
                int i5 = bmfVar.h;
                int i6 = bmfVar.i;
                float f3 = f2 / (i5 > i6 ? i5 : i6);
                bmfVar.k = Math.round((i5 * f3) / 2.0f) << 1;
                bmfVar.l = Math.round((bmfVar.i * f3) / 2.0f) << 1;
            } else {
                z = false;
            }
            B = MediaController.O(bmfVar.i, bmfVar.h, B, bmfVar.l, bmfVar.k);
        } else {
            z = false;
        }
        if (z) {
            bmfVar.m = B;
            e = (long) zo6.e(f / 1000.0f, MediaController.q(bmfVar.k, bmfVar.l, B, false), 8.0f, j2);
            bmfVar.q = e;
        } else {
            bmfVar.k = bmfVar.h;
            bmfVar.l = bmfVar.i;
            bmfVar.m = B;
            bmfVar.q = length;
            e = length;
        }
        if (e == 0) {
            bmfVar.q = 1L;
        }
        return bmfVar;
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
            tn tnVar = new tn(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = tnVar.q(j, z);
            if (iArr != null) {
                iArr[0] = tnVar.d[2];
            }
            tnVar.u();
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

    public static void v(l5 l5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = le4.y(tL_photo.sizes, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoStrippedSize) || (y instanceof TLRPC.TL_photoPathSize)) {
                z3 = true;
            } else {
                le4.I(l5Var.a);
                z3 = le4.M(y, null, true, true).exists();
            }
            TLRPC.PhotoSize y2 = le4.y(tL_photo.sizes, pm.b1(z2), false, null, false);
            le4.I(l5Var.a);
            boolean exists = le4.M(y2, null, false, true).exists();
            if (z3 && exists) {
                return;
            }
            Bitmap H = sq5.H(str, uri, pm.b1(false), pm.b1(false), true);
            if (H == null) {
                H = sq5.H(str, uri, 800.0f, 800.0f, true);
            }
            Bitmap bitmap = H;
            if (!exists && (X2 = sq5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(false), pm.b1(false), 80, false, 101, 101, false)) != y2) {
                tL_photo.sizes.add(0, X2);
            }
            if (!z3 && (X = sq5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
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
            if ((z77.Y4(tL_document) || z77.a4(tL_document)) && z77.k3(tL_document)) {
                ArrayList<TLRPC.PhotoSize> arrayList = tL_document.thumbs;
                int i = ws7.q5;
                TLRPC.PhotoSize y3 = le4.y(arrayList, ws7.q5, false, null, false);
                if ((y3 instanceof TLRPC.TL_photoStrippedSize) || (y3 instanceof TLRPC.TL_photoPathSize)) {
                    return;
                }
                le4.I(l5Var.a);
                if (le4.M(y3, null, true, true).exists()) {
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
                ThreadLocal threadLocal = sq5.I;
                arrayList2.set(0, sq5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i2, false, 0, 0, true));
            }
        }
    }

    public static void w(String str, qvb qvbVar, bmf bmfVar) {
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
                qvbVar.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                qvbVar.h = Integer.parseInt(extractMetadata2);
            }
            if (mediaMetadataRetriever.extractMetadata(9) != null) {
                qvbVar.duration = Long.parseLong(r3) / 1000.0d;
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata3 != null) {
                int intValue = Utilities.A(extractMetadata3).intValue();
                if (bmfVar == null && (intValue == 90 || intValue == 270)) {
                    int i = qvbVar.w;
                    qvbVar.w = qvbVar.h;
                    qvbVar.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            qe4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    qvbVar.duration = create.getDuration() / 1000.0d;
                    qvbVar.w = create.getVideoWidth();
                    qvbVar.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                qe4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    qe4.g(e6, true);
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
                qe4.g(e, true);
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

    public static wjc x0(wjc wjcVar) {
        b2c b2cVar;
        if (!(wjcVar instanceof elc)) {
            return wjcVar;
        }
        elc elcVar = (elc) wjcVar;
        xjc xjcVar = new xjc();
        lyb lybVar = elcVar.geo;
        byte b = 1;
        if (lybVar instanceof nyb) {
            b2c b2cVar2 = new b2c((byte) 0);
            b2cVar2.lat = lybVar.lat;
            b2cVar2._long = lybVar._long;
            int i = lybVar.accuracy_radius;
            if (i != 0) {
                b2cVar2.flags |= 1;
                b2cVar2.accuracy_radius = i;
            }
            b2cVar = b2cVar2;
        } else {
            b2cVar = new b2c(b);
        }
        xjcVar.geo = b2cVar;
        xjcVar.zoom = elcVar.zoom;
        xjcVar.w = elcVar.w;
        xjcVar.h = elcVar.h;
        xjcVar.caption = elcVar.caption;
        return xjcVar;
    }

    public static void y(l5 l5Var, long j, int i) {
        pm.h3(new gy1((Object) l5Var, j, i, (byte) 5));
    }

    public final zaa A(long j) {
        return (zaa) this.H.f(j);
    }

    public final Boolean E(z77 z77Var, p1d p1dVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(z77.E0(z77Var.k)), Integer.valueOf(z77Var.j1()), Integer.valueOf(p1dVar.id))));
    }

    public final long H(long j) {
        return ((Long) this.x.g(j, 0L)).longValue();
    }

    public final boolean I(int i) {
        return this.c.indexOfKey(i) >= 0 || this.d.indexOfKey(i) >= 0;
    }

    public final void K(waa waaVar) {
        L(waaVar, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [v2c] */
    /* JADX WARN: Type inference failed for: r0v13, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v17, types: [v2c] */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v25, types: [v2c] */
    public final void L(waa waaVar, int i) {
        f1c f1cVar;
        k1c k1cVar;
        String str;
        v2c v2cVar;
        h4c h4cVar;
        v2c v2cVar2;
        z77 z77Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.PhotoSize photoSize2;
        int i2;
        v2c v2cVar3;
        h4c h4cVar2;
        bmf bmfVar;
        v2c d;
        TLRPC.PhotoSize photoSize3;
        hba hbaVar = this;
        waa waaVar2 = waaVar;
        byte b = waaVar2.e;
        boolean z = true;
        if (b == 0) {
            String str2 = waaVar2.l;
            if (str2 != null) {
                hbaVar.d0(str2, waaVar2);
                sq5.z().I(hbaVar.currentAccount, waaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = waaVar2.c;
            int i3 = hbaVar.currentAccount;
            if (tLMethod != null) {
                le4.I(i3);
                String file = le4.L(waaVar2.g).toString();
                hbaVar.d0(file, waaVar2);
                hbaVar.getFileLoader().k0(false, 16777216, file, true);
                hbaVar.g0(waaVar2.m);
                return;
            }
            le4.I(i3);
            String file2 = le4.L(waaVar2.g).toString();
            if (waaVar2.d != null && (photoSize3 = waaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    le4.I(hbaVar.currentAccount);
                    file2 = le4.M(waaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    hbaVar.d0(le4.t(null, waaVar2.g), waaVar2);
                    hbaVar.getFileLoader().Y(tq5.f(waaVar2.g, waaVar2.h), waaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            hbaVar.d0(file2, waaVar2);
            hbaVar.getFileLoader().k0(true, 16777216, file2, true);
            hbaVar.g0(waaVar2.m);
            return;
        }
        if (b == 1) {
            bmf bmfVar2 = waaVar2.o;
            if (bmfVar2 != null && bmfVar2.b() && waaVar2.p) {
                z77 z77Var2 = waaVar2.m;
                String str3 = z77Var2.k.attachPath;
                TLRPC.Document I0 = z77Var2.I0();
                if (str3 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(le4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    sb.append(waaVar2.o.O ? "webm" : "mp4");
                    str3 = sb.toString();
                }
                hbaVar.d0(str3, waaVar2);
                waaVar2.o.getClass();
                MediaController.x().e0(waaVar2.m, false, true, false);
                hbaVar.g0(waaVar2.m);
                return;
            }
            bmf bmfVar3 = waaVar2.o;
            if (bmfVar3 != null) {
                k1c k1cVar2 = bmfVar3.x;
                i2 = 4;
                if (k1cVar2 != null) {
                    TLMethod tLMethod2 = waaVar2.c;
                    (tLMethod2 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod2).media : tLMethod2 instanceof y5e ? ((y5e) tLMethod2).media : tLMethod2 instanceof k7e ? ((k7e) tLMethod2).answer.input_media : ((y8e) tLMethod2).media).file = k1cVar2;
                    bmfVar3.x = null;
                } else if (bmfVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) waaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = bmfVar3.q;
                    decryptedMessageMedia.key = bmfVar3.z;
                    decryptedMessageMedia.iv = bmfVar3.A;
                    t1a secretChatHelper = hbaVar.getSecretChatHelper();
                    z77 z77Var3 = waaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, z77Var3.k, waaVar2.n, waaVar2.o.y, waaVar2.f, z77Var3);
                    waaVar2.o.y = null;
                    return;
                }
            } else {
                i2 = 4;
            }
            TLMethod tLMethod3 = waaVar2.c;
            if (tLMethod3 == null) {
                z77 z77Var4 = waaVar2.m;
                String str4 = z77Var4.k.attachPath;
                TLRPC.Document I02 = z77Var4.I0();
                if (str4 == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(le4.B(i2));
                    sb2.append("/");
                    str4 = zo6.r(sb2, I02.id, ".mp4");
                }
                if (waaVar2.d != null && I02.dc_id != 0) {
                    File file4 = new File(str4);
                    if (!file4.exists()) {
                        le4 fileLoader = hbaVar.getFileLoader();
                        fac facVar = waaVar2.m.k;
                        fileLoader.getClass();
                        file4 = le4.P(facVar, false, true);
                        if (file4 != null && file4.exists()) {
                            fac facVar2 = waaVar2.m.k;
                            String absolutePath = file4.getAbsolutePath();
                            facVar2.attachPath = absolutePath;
                            waaVar2.m.y0 = true;
                            str4 = absolutePath;
                        }
                    }
                    if (file4 == null || (!file4.exists() && waaVar2.m.I0() != null)) {
                        le4 fileLoader2 = hbaVar.getFileLoader();
                        TLRPC.Document I03 = waaVar2.m.I0();
                        fileLoader2.getClass();
                        file4 = le4.M(I03, null, false, true);
                        if (file4 != null && file4.exists()) {
                            fac facVar3 = waaVar2.m.k;
                            String absolutePath2 = file4.getAbsolutePath();
                            facVar3.attachPath = absolutePath2;
                            waaVar2.m.y0 = true;
                            str4 = absolutePath2;
                        }
                    }
                    if (file4 == null || (!file4.exists() && waaVar2.m.I0() != null)) {
                        le4 fileLoader3 = hbaVar.getFileLoader();
                        TLRPC.Document I04 = waaVar2.m.I0();
                        fileLoader3.getClass();
                        file4 = le4.M(I04, null, true, true);
                        if (file4 != null && file4.exists()) {
                            fac facVar4 = waaVar2.m.k;
                            String absolutePath3 = file4.getAbsolutePath();
                            facVar4.attachPath = absolutePath3;
                            waaVar2.m.y0 = true;
                            str4 = absolutePath3;
                        }
                    }
                    if (file4 == null || !file4.exists()) {
                        hbaVar.d0(le4.t(null, I02), waaVar2);
                        hbaVar.getFileLoader().a0(I02, waaVar2.K, 3, 0);
                        return;
                    }
                }
                String str5 = str4;
                hbaVar.d0(str5, waaVar2);
                bmf bmfVar4 = waaVar2.m.r0;
                if (bmfVar4 != null) {
                    if (!bmfVar4.P) {
                        if (bmfVar4.b()) {
                            hbaVar.getFileLoader().j0(str5, true, false, I02.size, 33554432, false);
                        }
                    }
                    hbaVar.g0(waaVar2.m);
                    return;
                }
                hbaVar.getFileLoader().k0(true, 33554432, str5, false);
                hbaVar.g0(waaVar2.m);
                return;
            }
            if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                v2cVar3 = tL_messages_sendMedia.media;
                h4cVar2 = tL_messages_sendMedia.peer;
            } else if (tLMethod3 instanceof y5e) {
                y5e y5eVar = (y5e) tLMethod3;
                v2cVar3 = y5eVar.media;
                h4cVar2 = y5eVar.peer;
            } else if (tLMethod3 instanceof k7e) {
                k7e k7eVar = (k7e) tLMethod3;
                v2cVar3 = k7eVar.answer.input_media;
                h4cVar2 = k7eVar.peer;
            } else {
                y8e y8eVar = (y8e) tLMethod3;
                v2cVar3 = y8eVar.media;
                h4cVar2 = y8eVar.peer;
            }
            if (v2cVar3 instanceof d3c) {
                d3c d3cVar = (d3c) v2cVar3;
                if (!d3cVar.extended_media.isEmpty()) {
                    v2cVar3 = d3cVar.extended_media.get(0);
                }
            }
            if ((v2cVar3 instanceof i3c) && (d = sm8.d((i3c) v2cVar3)) != null) {
                v2cVar3 = d;
            }
            k1c k1cVar3 = v2cVar3.file;
            if (k1cVar3 == null && !(v2cVar3 instanceof y2c) && waaVar2.p) {
                z77 z77Var5 = waaVar2.m;
                String str6 = z77Var5.k.attachPath;
                TLRPC.Document I05 = z77Var5.I0();
                TLRPC.TL_document tL_document = waaVar2.m.E1;
                if (tL_document != null) {
                    I05 = tL_document;
                }
                if (str6 == null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(le4.B(i2));
                    sb3.append("/");
                    str6 = zo6.r(sb3, I05.id, ".mp4");
                }
                String str7 = str6;
                hbaVar.d0(str7, waaVar2);
                bmf bmfVar5 = waaVar2.m.r0;
                if (bmfVar5 != null) {
                    if (!bmfVar5.P) {
                        if (bmfVar5.b()) {
                            hbaVar.getFileLoader().j0(str7, false, false, I05.size, 33554432, false);
                        }
                    }
                    hbaVar.g0(waaVar2.m);
                    return;
                }
                hbaVar.getFileLoader().k0(false, 33554432, str7, false);
                hbaVar.g0(waaVar2.m);
                return;
            }
            w4c w4cVar = v2cVar3.video_cover;
            if (w4cVar == null && waaVar2.j == null && waaVar2.i != null && waaVar2.q) {
                String str8 = le4.B(i2) + "/" + waaVar2.i.location.volume_id + "_" + waaVar2.i.location.local_id + ".jpg";
                hbaVar.d0(str8, waaVar2);
                hbaVar.getFileLoader().k0(false, 16777216, str8, true);
                hbaVar.g0(waaVar2.m);
                return;
            }
            if (waaVar2.k && (v2cVar3 instanceof n3c) && k1cVar3 != null && waaVar2.j != null) {
                jge jgeVar = new jge();
                jgeVar.peer = h4cVar2;
                v2cVar3.flags &= -65;
                v2cVar3.video_cover = null;
                jgeVar.media = v2cVar3;
                hbaVar.getConnectionsManager().sendRequest(jgeVar, new vl3(hbaVar, waaVar2, v2cVar3.spoiler, v2cVar3.ttl_seconds));
                return;
            }
            if (w4cVar == null && waaVar2.j != null && waaVar2.q) {
                jge jgeVar2 = new jge();
                jgeVar2.peer = h4cVar2;
                o3c o3cVar = new o3c();
                o3cVar.file = waaVar2.j;
                jgeVar2.media = o3cVar;
                hbaVar.getConnectionsManager().sendRequest(jgeVar2, new u9a(hbaVar, v2cVar3, waaVar2, z ? 1 : 0));
                return;
            }
            z77 z77Var6 = waaVar2.m;
            String str9 = le4.B(i2) + "/" + waaVar2.g.location.volume_id + "_" + waaVar2.g.location.local_id + "." + ((z77Var6 == null || (bmfVar = z77Var6.r0) == null || !bmfVar.O) ? "jpg" : "webp");
            hbaVar.d0(str9, waaVar2);
            hbaVar.getFileLoader().k0(false, 16777216, str9, true);
            hbaVar.g0(waaVar2.m);
            return;
        }
        if (b == 2) {
            String str10 = waaVar2.l;
            if (str10 != null) {
                hbaVar.d0(str10, waaVar2);
                sq5.z().I(hbaVar.currentAccount, waaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod4 = waaVar2.c;
            if (tLMethod4 != null) {
                v2c v2cVar4 = tLMethod4 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod4).media : tLMethod4 instanceof y5e ? ((y5e) tLMethod4).media : tLMethod4 instanceof k7e ? ((k7e) tLMethod4).answer.input_media : ((y8e) tLMethod4).media;
                if (v2cVar4.file == null) {
                    String str11 = waaVar2.m.k.attachPath;
                    hbaVar.d0(str11, waaVar2);
                    hbaVar.getFileLoader().k0(waaVar2.c == null, 67108864, str11, false);
                    hbaVar.g0(waaVar2.m);
                    return;
                }
                if (v2cVar4.thumb != null || (photoSize2 = waaVar2.g) == null || (photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    return;
                }
                String str12 = le4.B(4) + "/" + waaVar2.g.location.volume_id + "_" + waaVar2.g.location.local_id + ".jpg";
                hbaVar.d0(str12, waaVar2);
                hbaVar.getFileLoader().k0(false, 16777216, str12, true);
                hbaVar.g0(waaVar2.m);
                return;
            }
            z77 z77Var7 = waaVar2.m;
            String str13 = z77Var7.k.attachPath;
            TLRPC.Document I06 = z77Var7.I0();
            if (waaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str13);
                if (!file5.exists()) {
                    le4 fileLoader4 = hbaVar.getFileLoader();
                    fac facVar5 = waaVar2.m.k;
                    fileLoader4.getClass();
                    file5 = le4.P(facVar5, false, true);
                    if (file5 != null && file5.exists()) {
                        fac facVar6 = waaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        facVar6.attachPath = absolutePath4;
                        waaVar2.m.y0 = true;
                        str13 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && waaVar2.m.I0() != null)) {
                    le4 fileLoader5 = hbaVar.getFileLoader();
                    TLRPC.Document I07 = waaVar2.m.I0();
                    fileLoader5.getClass();
                    file5 = le4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        fac facVar7 = waaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        facVar7.attachPath = absolutePath5;
                        waaVar2.m.y0 = true;
                        str13 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && waaVar2.m.I0() != null)) {
                    le4 fileLoader6 = hbaVar.getFileLoader();
                    TLRPC.Document I08 = waaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = le4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        fac facVar8 = waaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        facVar8.attachPath = absolutePath6;
                        waaVar2.m.y0 = true;
                        str13 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    hbaVar.d0(le4.t(null, I06), waaVar2);
                    hbaVar.getFileLoader().a0(I06, waaVar2.K, 3, 0);
                    return;
                }
            }
            hbaVar.d0(str13, waaVar2);
            hbaVar.getFileLoader().k0(true, 67108864, str13, false);
            hbaVar.g0(waaVar2.m);
            return;
        }
        if (b == 3) {
            String str14 = waaVar2.m.k.attachPath;
            hbaVar.d0(str14, waaVar2);
            hbaVar.getFileLoader().k0(waaVar2.c == null, ConnectionsManager.FileTypeAudio, str14, true);
            hbaVar.g0(waaVar2.m);
            return;
        }
        if (b != 4) {
            if (b == 5) {
                String str15 = "stickerset_" + waaVar2.m.j1();
                fce fceVar = new fce();
                fceVar.stickerset = (q6c) waaVar2.K;
                hbaVar.getConnectionsManager().sendRequest(fceVar, new z78((ss7) hbaVar, (Object) waaVar2, str15, (byte) 12));
                hbaVar.d0(str15, waaVar2);
                return;
            }
            return;
        }
        boolean z2 = i < 0;
        if (waaVar2.p || waaVar2.q) {
            int size = i < 0 ? waaVar2.x.size() - 1 : i;
            z77 z77Var8 = (z77) waaVar2.x.get(size);
            TLRPC.Document I09 = z77Var8.I0();
            if (I09 == null && (z77.r1(z77Var8) instanceof egc)) {
                egc egcVar = (egc) z77.r1(z77Var8);
                gfc gfcVar = size >= egcVar.extended_media.size() ? null : egcVar.extended_media.get(size);
                mfc mfcVar = gfcVar instanceof hfc ? ((hfc) gfcVar).media : null;
                I09 = mfcVar == null ? null : mfcVar.document;
            }
            if (I09 == null && (z77.r1(z77Var8) instanceof hgc)) {
                mfc f = sm8.f((hgc) z77.r1(z77Var8), ((Integer) waaVar2.C.get(size)).intValue());
                I09 = f == null ? null : f.document;
            }
            if (I09 != null) {
                bmf bmfVar6 = waaVar2.o;
                if (bmfVar6 != null && bmfVar6.b() && waaVar2.p) {
                    String str16 = z77Var8.k.attachPath;
                    if (str16 == null) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(le4.B(4));
                        sb4.append("/");
                        str16 = zo6.r(sb4, I09.id, ".mp4");
                    }
                    hbaVar.d0(str16, waaVar2);
                    waaVar2.E.put(z77Var8, str16);
                    waaVar2.E.put(str16.concat("_i"), z77Var8);
                    TLRPC.PhotoSize photoSize4 = waaVar2.g;
                    if (photoSize4 != null && photoSize4.location != null) {
                        waaVar2.E.put(str16.concat("_t"), waaVar2.g);
                    }
                    TLRPC.PhotoSize photoSize5 = waaVar2.i;
                    if (photoSize5 != null && photoSize5.location != null) {
                        waaVar2.E.put(str16.concat("_ct"), waaVar2.i);
                    }
                    waaVar2.o.getClass();
                    MediaController.x().e0(z77Var8, false, true, false);
                    waaVar2.m = z77Var8;
                    hbaVar.g0(z77Var8);
                } else {
                    String str17 = z77Var8.k.attachPath;
                    if (str17 == null) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(le4.B(4));
                        sb5.append("/");
                        str = "_i";
                        str17 = zo6.r(sb5, I09.id, ".mp4");
                    } else {
                        str = "_i";
                    }
                    TLMethod tLMethod5 = waaVar2.c;
                    if (tLMethod5 != null) {
                        if (tLMethod5 instanceof wee) {
                            wee weeVar = (wee) tLMethod5;
                            h4cVar = weeVar.peer;
                            v2cVar = weeVar.multi_media.get(size).media;
                        } else if (tLMethod5 instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod5;
                            h4cVar = tL_messages_sendMedia2.peer;
                            v2c v2cVar5 = tL_messages_sendMedia2.media;
                            if (v2cVar5 instanceof d3c) {
                                v2cVar = ((d3c) v2cVar5).extended_media.get(size);
                            } else {
                                if (v2cVar5 instanceof i3c) {
                                    v2cVar = sm8.e((i3c) v2cVar5, ((Integer) waaVar2.C.get(size)).intValue());
                                }
                                v2cVar = null;
                            }
                        } else if (tLMethod5 instanceof y5e) {
                            y5e y5eVar2 = (y5e) tLMethod5;
                            h4cVar = y5eVar2.peer;
                            v2c v2cVar6 = y5eVar2.media;
                            if (v2cVar6 instanceof d3c) {
                                v2cVar = ((d3c) v2cVar6).extended_media.get(size);
                            } else {
                                if (v2cVar6 instanceof i3c) {
                                    v2cVar = sm8.e((i3c) v2cVar6, ((Integer) waaVar2.C.get(size)).intValue());
                                }
                                v2cVar = null;
                            }
                        } else {
                            v2cVar = null;
                            h4cVar = null;
                        }
                        if (v2cVar == null || v2cVar.file != null || (v2cVar instanceof y2c) || !waaVar2.p) {
                            String str18 = str;
                            String str19 = str17;
                            TLRPC.PhotoSize photoSize6 = waaVar2.i;
                            if (photoSize6 != null) {
                                photoSize = photoSize6;
                                if (waaVar2.j == null && v2cVar != null && v2cVar.video_cover == null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(le4.B(4));
                                    sb6.append("/");
                                    v2c v2cVar7 = v2cVar;
                                    sb6.append(waaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    sb6.append(waaVar2.i.location.local_id);
                                    sb6.append(".jpg");
                                    String sb7 = sb6.toString();
                                    hbaVar.d0(sb7, waaVar2);
                                    TLRPC.PhotoSize photoSize7 = waaVar2.i;
                                    if (photoSize7 != null && photoSize7.location != null) {
                                        StringBuilder sb8 = new StringBuilder();
                                        sb8.append(le4.B(4));
                                        sb8.append("/");
                                        sb8.append(waaVar2.i.location.volume_id);
                                        sb8.append("_");
                                        String l = loa.l(sb8, waaVar2.i.location.local_id, ".jpg");
                                        waaVar2.E.put(str19.concat("_ct"), waaVar2.i);
                                        waaVar2.E.put(l.concat("_doc"), str19);
                                    }
                                    waaVar2.E.put(sb7.concat("_o"), str19);
                                    waaVar2.E.put(str19.concat(str18), z77Var8);
                                    waaVar2.E.put(z77Var8, sb7);
                                    waaVar2.E.put(sb7, v2cVar7);
                                    hbaVar.getFileLoader().k0(false, 16777216, sb7, true);
                                    hbaVar.g0(z77Var8);
                                } else {
                                    v2cVar2 = v2cVar;
                                    z77Var = z77Var8;
                                }
                            } else {
                                v2cVar2 = v2cVar;
                                z77Var = z77Var8;
                                photoSize = photoSize6;
                            }
                            if (photoSize != null && waaVar2.j != null && v2cVar2 != null && v2cVar2.video_cover == null && (v2cVar2 instanceof n3c) && v2cVar2.file != null && (waaVar2.c instanceof wee) && (arrayList = waaVar2.D) != null && size >= 0 && size < arrayList.size() && Boolean.TRUE.equals(waaVar2.D.get(size))) {
                                k1c k1cVar4 = waaVar2.j;
                                v2cVar2.flags &= -65;
                                v2cVar2.video_cover = null;
                                jge jgeVar3 = new jge();
                                jgeVar3.peer = h4cVar;
                                jgeVar3.media = v2cVar2;
                                waaVar2 = waaVar;
                                hbaVar.getConnectionsManager().sendRequest(jgeVar3, new bv(hbaVar, k1cVar4, (n3c) v2cVar2, waaVar, size, str19));
                                hbaVar = this;
                            } else if (waaVar2.i == null || waaVar2.j == null || v2cVar2 == null || v2cVar2.video_cover != null) {
                                hbaVar = this;
                                v2c v2cVar8 = v2cVar2;
                                if (waaVar2.g != null) {
                                    String str20 = le4.B(4) + "/" + waaVar2.g.location.volume_id + "_" + waaVar2.g.location.local_id + ".jpg";
                                    hbaVar.d0(str20, waaVar2);
                                    waaVar2.E.put(str20.concat("_o"), str19);
                                    waaVar2.E.put(z77Var, str20);
                                    waaVar2.E.put(str20, v2cVar8);
                                    hbaVar.getFileLoader().k0(false, 16777216, str20, true);
                                    hbaVar.g0(z77Var);
                                }
                            } else {
                                jge jgeVar4 = new jge();
                                jgeVar4.peer = h4cVar;
                                o3c o3cVar2 = new o3c();
                                o3cVar2.file = waaVar2.j;
                                jgeVar4.media = o3cVar2;
                                hbaVar = this;
                                getConnectionsManager().sendRequest(jgeVar4, new zo0((Object) hbaVar, (Object) v2cVar2, (Object) waaVar2, (Object) str19, (Object) z77Var, (byte) 16));
                            }
                        } else {
                            hbaVar.d0(str17, waaVar2);
                            waaVar2.E.put(z77Var8, str17);
                            waaVar2.E.put(str17, v2cVar);
                            waaVar2.E.put(str17.concat(str), z77Var8);
                            TLRPC.PhotoSize photoSize8 = waaVar2.g;
                            if (photoSize8 != null && photoSize8.location != null) {
                                waaVar2.E.put(str17.concat("_t"), waaVar2.g);
                            }
                            TLRPC.PhotoSize photoSize9 = waaVar2.i;
                            if (photoSize9 != null && photoSize9.location != null) {
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append(le4.B(4));
                                sb9.append("/");
                                sb9.append(waaVar2.i.location.volume_id);
                                sb9.append("_");
                                String l2 = loa.l(sb9, waaVar2.i.location.local_id, ".jpg");
                                waaVar2.E.put(str17.concat("_ct"), waaVar2.i);
                                waaVar2.E.put(l2.concat("_doc"), str17);
                            }
                            bmf bmfVar7 = z77Var8.r0;
                            if (bmfVar7 == null || !bmfVar7.b()) {
                                hbaVar.getFileLoader().k0(false, 33554432, str17, false);
                            } else {
                                hbaVar.getFileLoader().j0(str17, false, false, I09.size, 33554432, false);
                            }
                            hbaVar.g0(z77Var8);
                        }
                    } else {
                        String str21 = str17;
                        TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar2.d;
                        hbaVar.d0(str21, waaVar2);
                        waaVar2.E.put(z77Var8, str21);
                        waaVar2.E.put(str21, tL_messages_sendEncryptedMultiMedia.files.get(size));
                        waaVar2.E.put(str21.concat(str), z77Var8);
                        TLRPC.PhotoSize photoSize10 = waaVar2.g;
                        if (photoSize10 != null && photoSize10.location != null) {
                            waaVar2.E.put(str21.concat("_t"), waaVar2.g);
                        }
                        bmf bmfVar8 = z77Var8.r0;
                        if (bmfVar8 == null || !bmfVar8.b()) {
                            hbaVar.getFileLoader().k0(true, 33554432, str21, false);
                        } else {
                            hbaVar.getFileLoader().j0(str21, true, false, I09.size, 33554432, false);
                        }
                        hbaVar.g0(z77Var8);
                    }
                }
                k1cVar = null;
                waaVar2.o = null;
                waaVar2.g = null;
                waaVar2.i = null;
            } else {
                String str22 = waaVar2.l;
                if (str22 != null) {
                    hbaVar.d0(str22, waaVar2);
                    waaVar2.E.put(z77Var8, waaVar2.l);
                    waaVar2.E.put(waaVar2.l, z77Var8);
                    sq5.z().I(hbaVar.currentAccount, waaVar2.l, "file");
                    k1cVar = null;
                    waaVar2.l = null;
                } else {
                    TLMethod tLMethod6 = waaVar2.c;
                    if (tLMethod6 instanceof wee) {
                        f1cVar = ((wee) tLMethod6).multi_media.get(size).media;
                    } else {
                        if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                            v2c v2cVar9 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                            if (v2cVar9 instanceof d3c) {
                                f1cVar = ((d3c) v2cVar9).extended_media.get(size);
                            } else {
                                v2c v2cVar10 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                                if (v2cVar10 instanceof i3c) {
                                    f1cVar = sm8.e((i3c) v2cVar10, ((Integer) waaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        if (tLMethod6 instanceof y5e) {
                            v2c v2cVar11 = ((y5e) tLMethod6).media;
                            if (v2cVar11 instanceof d3c) {
                                f1cVar = ((d3c) v2cVar11).extended_media.get(size);
                            } else {
                                v2c v2cVar12 = ((y5e) tLMethod6).media;
                                if (v2cVar12 instanceof i3c) {
                                    f1cVar = sm8.e((i3c) v2cVar12, ((Integer) waaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        f1cVar = ((TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar2.d).files.get(size);
                    }
                    le4.I(hbaVar.currentAccount);
                    String file6 = le4.L(waaVar2.g).toString();
                    hbaVar.d0(file6, waaVar2);
                    waaVar2.E.put(file6, f1cVar);
                    waaVar2.E.put(z77Var8, file6);
                    hbaVar.getFileLoader().k0(waaVar2.d != null, 16777216, file6, true);
                    hbaVar.g0(z77Var8);
                    k1cVar = null;
                    waaVar2.g = null;
                }
            }
            waaVar2.j = k1cVar;
            waaVar2.p = false;
            waaVar2.q = false;
        } else if (!waaVar2.x.isEmpty()) {
            hbaVar.e0(((z77) c50.g(1, waaVar2.x)).k, waaVar2.G != 0);
        }
        hbaVar.s0(waaVar2, z2);
    }

    public final void M(TLMethod tLMethod, z77 z77Var, String str, waa waaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, z77Var, str, null, false, waaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final z77 z77Var, final String str, final waa waaVar, final boolean z, final waa waaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        waa x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof k7e) {
            k7e k7eVar = (k7e) tLMethod;
            v2c v2cVar = k7eVar.answer.input_media;
            if ((v2cVar instanceof n3c) || (v2cVar instanceof o3c)) {
                jge jgeVar = new jge();
                jgeVar.peer = k7eVar.peer;
                jgeVar.media = k7eVar.answer.input_media;
                getConnectionsManager().sendRequest(jgeVar, new aaa(this, k7eVar, tLMethod, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2));
                return;
            }
            tLMethod2 = tLMethod;
        }
        if (!(tLMethod2 instanceof y8e) && z && (x = x(z77Var.j1(), z77.E0(z77Var.k))) != null) {
            boolean z3 = waaVar != null ? waaVar.H : false;
            xaa xaaVar = new xaa();
            xaaVar.a = tLMethod2;
            xaaVar.b = z77Var;
            xaaVar.d = str;
            xaaVar.g = waaVar2;
            xaaVar.h = obj;
            xaaVar.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(xaaVar);
            if (waaVar == null || (arrayList = waaVar.b) == null) {
                return;
            }
            x.b.addAll(arrayList);
            return;
        }
        fac facVar = z77Var.k;
        e0(facVar, z2);
        l0b v = l0b.v(this.currentAccount, false);
        baa baaVar = new baa(this, tLMethod2, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2, (byte) 0);
        if (z77Var.k != null) {
            int j1 = z77Var.j1();
            if (l0b.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(j1))) {
                v.R.put(Integer.valueOf(j1), baaVar);
                return;
            }
        }
        if (kr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(z77Var), new baa(this, tLMethod, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2, (byte) 1))) {
            if (u54.g(this.currentAccount).a(tLMethod, Collections.singletonList(z77Var), new yjf() { // from class: caa
                @Override // yjf
                public final void a(Object obj2) {
                    boolean z4 = z2;
                    hba.this.N((TLMethod) obj2, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z4);
                }
            })) {
                facVar.reqId = getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new aaa(this, tLMethod, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2, facVar), new zs9((Object) this, (Object) facVar, (byte) 8), (tLMethod instanceof TLRPC.TL_messages_sendMessage ? 128 : 0) | 68);
                if (waaVar != null) {
                    waaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final waa waaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((z77) arrayList.get(i)).k, z);
        }
        final byte b = 0;
        if (l0b.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) { // from class: q9a
            public final /* synthetic */ hba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                        break;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                        break;
                }
            }
        })) {
            final byte b2 = 1;
            if (kr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) { // from class: q9a
                public final /* synthetic */ hba b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                            break;
                        default:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                            break;
                    }
                }
            }) && u54.g(this.currentAccount).a(tLMethod, arrayList, new hu8(this, arrayList, arrayList2, arrayList3, waaVar, z))) {
                getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new pk6(this, arrayList3, tLMethod, arrayList, arrayList2, waaVar, z), (QuickAckDelegate) null, 68);
            }
        }
    }

    public final void P(long j, Uri uri, ArrayList arrayList, u46 u46Var) {
        if (this.H.f(j) != null) {
            u46Var.run(0L);
            return;
        }
        if (nth.y(j)) {
            long j2 = -j;
            iqb O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new zu((Object) this, (Object) uri, (Object) arrayList, (Object) u46Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new fd7((Object) this, (Object) arrayList, j, (Object) uri, (Object) u46Var, (byte) 14)).start();
    }

    public final void a(c9e c9eVar, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = c9eVar.reply_to;
            if (l5cVar == null) {
                t5c t5cVar = new t5c();
                c9eVar.reply_to = t5cVar;
                t5cVar.monoforum_peer_id = n1;
            } else if (l5cVar instanceof n5c) {
                l5cVar.monoforum_peer_id = n1;
                l5cVar.flags |= 32;
            }
        }
    }

    public final void b(vee veeVar, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = veeVar.reply_to;
            if (l5cVar == null) {
                t5c t5cVar = new t5c();
                veeVar.reply_to = t5cVar;
                t5cVar.monoforum_peer_id = n1;
            } else if (l5cVar instanceof n5c) {
                l5cVar.monoforum_peer_id = n1;
                l5cVar.flags |= 32;
            }
        }
    }

    public final void b0(z77 z77Var, long j, long j2, long j3, ha7 ha7Var) {
        if (z77Var != null) {
            fac facVar = z77Var.k;
            mfc mfcVar = facVar.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (mfcVar == null || (mfcVar instanceof vfc) || (mfcVar instanceof ogc) || (mfcVar instanceof wfc) || (mfcVar instanceof TLRPC.TL_messageMediaInvoice)) {
                if (facVar.message == null) {
                    if (nth.B(j)) {
                        p0(zo6.t(z77Var), j, true, false, true, 0, 0, null, -1, j2, j3, ha7Var);
                        return;
                    }
                    return;
                }
                tcd tcdVar = mfcVar instanceof ogc ? mfcVar.webpage : null;
                ArrayList<fec> arrayList2 = facVar.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < z77Var.k.entities.size(); i++) {
                        fec fecVar = z77Var.k.entities.get(i);
                        if ((fecVar instanceof jec) || (fecVar instanceof uec) || (fecVar instanceof yec) || (fecVar instanceof mec) || (fecVar instanceof bfc) || (fecVar instanceof zec) || (fecVar instanceof nec)) {
                            arrayList.add(fecVar);
                        }
                    }
                }
                fba d = fba.d(z77Var.k.message, j, z77Var.C, null, tcdVar, true, arrayList, null, null, true, 0, 0, null, false);
                d.S = j2;
                d.T = j3;
                d.V = ha7Var;
                q0(d);
                return;
            }
            if (nth.B(j)) {
                fac facVar2 = z77Var.k;
                if (facVar2.peer_id != null) {
                    mfc mfcVar2 = facVar2.media;
                    if ((mfcVar2.photo instanceof TLRPC.TL_photo) || (mfcVar2.document instanceof TLRPC.TL_document)) {
                        hashMap = new HashMap();
                        hashMap.put("parentObject", "sent_" + z77Var.k.peer_id.channel_id + "_" + z77Var.j1() + "_" + z77.E0(z77Var.k) + "_" + z77Var.D + "_" + z77Var.a2());
                    }
                }
            }
            HashMap hashMap2 = hashMap;
            fac facVar3 = z77Var.k;
            mfc mfcVar3 = facVar3.media;
            TLRPC.Photo photo = mfcVar3.photo;
            if (photo instanceof TLRPC.TL_photo) {
                fba e = fba.e(null, facVar3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, z77Var.C, null, null, true, null, facVar3.entities, null, hashMap2, true, 0, 0, mfcVar3.ttl_seconds, z77Var, null, false, false);
                e.S = j2;
                e.T = j3;
                e.V = ha7Var;
                q0(e);
                return;
            }
            TLRPC.Document document = mfcVar3.document;
            if (document instanceof TLRPC.TL_document) {
                fba g = fba.g((TLRPC.TL_document) document, null, facVar3.attachPath, j, z77Var.C, null, facVar3.message, facVar3.entities, null, hashMap2, true, 0, 0, mfcVar3.ttl_seconds, z77Var, null, false);
                g.S = j2;
                g.T = j3;
                g.V = ha7Var;
                q0(g);
                return;
            }
            if ((mfcVar3 instanceof mgc) || (mfcVar3 instanceof xfc)) {
                fba b = fba.b(mfcVar3, j, z77Var.C, null, null, null, true, 0);
                b.S = j2;
                b.T = j3;
                b.V = ha7Var;
                q0(b);
                return;
            }
            if (mfcVar3.phone_number == null) {
                if (nth.B(j)) {
                    return;
                }
                p0(zo6.t(z77Var), j, true, false, true, 0, 0, null, -1, j2, j3, ha7Var);
                return;
            }
            TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
            mfc mfcVar4 = z77Var.k.media;
            tL_userContact_old2.phone = mfcVar4.phone_number;
            tL_userContact_old2.first_name = mfcVar4.first_name;
            tL_userContact_old2.last_name = mfcVar4.last_name;
            tL_userContact_old2.id = mfcVar4.user_id;
            fba c = fba.c(tL_userContact_old2, j, z77Var.C, null, null, null, true, 0, 0);
            c.T = j3;
            c.V = ha7Var;
            c.S = j2;
            q0(c);
        }
    }

    public final void c(wee weeVar, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = weeVar.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            t5c t5cVar = new t5c();
            weeVar.reply_to = t5cVar;
            t5cVar.monoforum_peer_id = n1;
            weeVar.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size == 0 || sparseArray.size() != 0) {
            return;
        }
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new sg7(messagesStorage, (byte) 27));
    }

    public final void d(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = tL_messages_sendMedia.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            t5c t5cVar = new t5c();
            tL_messages_sendMedia.reply_to = t5cVar;
            t5cVar.monoforum_peer_id = n1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void d0(String str, waa waaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(waaVar);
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
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        char c;
        String str;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        bba bbaVar;
        char c2;
        String str2;
        cba cbaVar;
        ArrayList arrayList2;
        v2c v2cVar;
        k1c k1cVar;
        String str3;
        byte b;
        String str4;
        String str5;
        f1c f1cVar;
        TLObject tLObject;
        int i8;
        TLRPC.TL_decryptedMessage tL_decryptedMessage;
        String str6;
        byte b2;
        HashMap hashMap;
        HashMap hashMap2;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize photoSize3;
        TLRPC.PhotoSize photoSize4;
        TLRPC.PhotoSize photoSize5;
        z77 z77Var2;
        bmf bmfVar;
        hba hbaVar = this;
        byte b3 = 0;
        boolean z = 1;
        char c3 = 1;
        if (i == ws7.Y1) {
            String str7 = (String) objArr[0];
            zaa zaaVar = (zaa) hbaVar.y.get(str7);
            if (zaaVar != null) {
                zaaVar.a(str7, ((Long) objArr[1]).longValue(), r3.longValue() / ((Long) objArr[2]).longValue());
            }
            cba cbaVar2 = (cba) hbaVar.I.get(str7);
            if (cbaVar2 != null) {
                cbaVar2.a(str7, ((Long) objArr[1]).longValue(), r2.longValue() / ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        String str8 = "_t";
        int i9 = -1;
        if (i != ws7.W1) {
            boolean z2 = true;
            if (i == ws7.X1) {
                String str9 = (String) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                zaa zaaVar2 = (zaa) hbaVar.y.get(str9);
                if (zaaVar2 != null) {
                    hba hbaVar2 = zaaVar2.q;
                    if (str9.equals(zaaVar2.a)) {
                        hbaVar2.H.l(zaaVar2.j);
                        jxb jxbVar = new jxb();
                        jxbVar.code = 400;
                        jxbVar.text = "IMPORT_UPLOAD_FAILED";
                        hbaVar2.getNotificationCenter().k(ws7.x1, Long.valueOf(zaaVar2.j), new uce(), jxbVar);
                    } else {
                        zaaVar2.c.remove(str9);
                    }
                }
                cba cbaVar3 = (cba) hbaVar.I.get(str9);
                if (cbaVar3 != null && (bbaVar = (bba) cbaVar3.a.remove(str9)) != null) {
                    cbaVar3.d.remove(bbaVar);
                }
                ArrayList arrayList3 = (ArrayList) hbaVar.a.get(str9);
                if (arrayList3 != null) {
                    while (i7 < arrayList3.size()) {
                        waa waaVar = (waa) arrayList3.get(i7);
                        if (booleanValue) {
                            i7 = waaVar.d == null ? i7 + 1 : 0;
                            waaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        } else {
                            if (waaVar.c == null) {
                            }
                            waaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        hbaVar.a.remove(str9);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == ws7.c2) {
                z77 z77Var3 = (z77) objArr[0];
                if (z77Var3.j1() != 0) {
                    ArrayList arrayList4 = (ArrayList) hbaVar.a.get(z77Var3.k.attachPath);
                    if (arrayList4 != null) {
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList4.size()) {
                                break;
                            }
                            waa waaVar2 = (waa) arrayList4.get(i10);
                            if (waaVar2.e == 4) {
                                int indexOf = waaVar2.x.indexOf(z77Var3);
                                waaVar2.g = (TLRPC.PhotoSize) waaVar2.E.get(z77Var3.k.attachPath + "_t");
                                if (waaVar2.E.containsKey(z77Var3.k.attachPath + "_ct")) {
                                    waaVar2.i = (TLRPC.PhotoSize) waaVar2.E.get(z77Var3.k.attachPath + "_ct");
                                }
                                waaVar2.p = z2;
                                hbaVar.L(waaVar2, indexOf);
                                arrayList4.remove(i10);
                            } else {
                                if (waaVar2.m == z77Var3) {
                                    waaVar2.o = null;
                                    hbaVar.L(waaVar2, -1);
                                    arrayList4.remove(i10);
                                    break;
                                }
                                i10++;
                                z2 = true;
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            hbaVar.a.remove(z77Var3.k.attachPath);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == ws7.d2) {
                z77 z77Var4 = (z77) objArr[0];
                if (z77Var4.j1() != 0) {
                    String str10 = (String) objArr[1];
                    long longValue = ((Long) objArr[2]).longValue();
                    long longValue2 = ((Long) objArr[3]).longValue();
                    hbaVar.getFileLoader().p(str10, nth.B(z77.E0(z77Var4.k)), longValue, longValue2, (Float) objArr[4]);
                    if (longValue2 == 0 || (arrayList = (ArrayList) hbaVar.a.get(z77Var4.k.attachPath)) == null) {
                        return;
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        waa waaVar3 = (waa) arrayList.get(i11);
                        if (waaVar3.e == 4) {
                            int i12 = 0;
                            while (true) {
                                if (i12 >= waaVar3.x.size()) {
                                    break;
                                }
                                z77 z77Var5 = (z77) waaVar3.x.get(i12);
                                if (z77Var5 == z77Var4) {
                                    waaVar3.m.t0 = true;
                                    z77Var5.k.params.remove("ve");
                                    TLRPC.Document I0 = waaVar3.m.I0();
                                    if (I0 != null) {
                                        I0.size = longValue2;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(z77Var5.k);
                                    if (z77.r5(z77Var5.k)) {
                                        i6 = 9;
                                        i5 = 0;
                                    } else if (z77.o4(z77Var5.k)) {
                                        i5 = z77.N1(z77Var5.k);
                                        i6 = 5;
                                    } else if (z77Var5.r1) {
                                        i5 = 0;
                                        i6 = 1;
                                    } else {
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    if ((!waaVar3.I && !waaVar3.J) || i12 == 0) {
                                        hbaVar.getMessagesStorage().p1(arrayList5, false, true, false, 0, false, i6, i5);
                                    }
                                } else {
                                    i12++;
                                }
                            }
                        } else {
                            z77 z77Var6 = waaVar3.m;
                            if (z77Var6 == z77Var4) {
                                z77Var6.t0 = true;
                                z77Var6.k.params.remove("ve");
                                TLRPC.Document I02 = waaVar3.m.I0();
                                if (I02 != null) {
                                    I02.size = longValue2;
                                }
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(waaVar3.m.k);
                                if (z77.r5(waaVar3.m.k)) {
                                    i4 = 9;
                                    i3 = 0;
                                } else {
                                    boolean o4 = z77.o4(waaVar3.m.k);
                                    z77 z77Var7 = waaVar3.m;
                                    if (o4) {
                                        i3 = z77.N1(z77Var7.k);
                                        i4 = 5;
                                    } else {
                                        i3 = 0;
                                        i4 = z77Var7.r1 ? 1 : 0;
                                    }
                                }
                                hbaVar.getMessagesStorage().p1(arrayList6, false, true, false, 0, false, i4, i3);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i == ws7.e2) {
                z77 z77Var8 = (z77) objArr[0];
                if (z77Var8.j1() != 0) {
                    String str11 = (String) objArr[1];
                    ArrayList arrayList7 = (ArrayList) hbaVar.a.get(str11);
                    if (arrayList7 != null) {
                        int i13 = 0;
                        while (i13 < arrayList7.size()) {
                            waa waaVar4 = (waa) arrayList7.get(i13);
                            if (waaVar4.e == 4) {
                                for (int i14 = 0; i14 < waaVar4.z.size(); i14++) {
                                    if (waaVar4.x.get(i14) == z77Var8) {
                                        waaVar4.c();
                                        arrayList7.remove(i13);
                                        i13--;
                                        break;
                                    }
                                }
                                i13++;
                            } else if (waaVar4.m == z77Var8) {
                                waaVar4.c();
                                arrayList7.remove(i13);
                                i13--;
                                break;
                                i13++;
                            } else {
                                i13++;
                            }
                        }
                        if (arrayList7.isEmpty()) {
                            hbaVar.a.remove(str11);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != ws7.T1) {
                if (i == ws7.a2) {
                    ArrayList arrayList8 = (ArrayList) hbaVar.a.remove((String) objArr[0]);
                    if (arrayList8 != null) {
                        for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                            hbaVar.L((waa) arrayList8.get(i15), -1);
                        }
                        return;
                    }
                    return;
                }
                if (i == ws7.U1 || i == ws7.b2) {
                    String str12 = (String) objArr[0];
                    ArrayList arrayList9 = (ArrayList) hbaVar.a.get(str12);
                    if (arrayList9 != null) {
                        for (int i16 = 0; i16 < arrayList9.size(); i16++) {
                            ((waa) arrayList9.get(i16)).c();
                        }
                        hbaVar.a.remove(str12);
                        return;
                    }
                    return;
                }
                return;
            }
            String str13 = (String) objArr[0];
            ArrayList arrayList10 = (ArrayList) hbaVar.a.get(str13);
            if (arrayList10 != null) {
                int i17 = 0;
                while (i17 < arrayList10.size()) {
                    waa waaVar5 = (waa) arrayList10.get(i17);
                    byte b4 = waaVar5.e;
                    if (b4 == 0) {
                        z77Var = waaVar5.m;
                    } else {
                        if (b4 == 2) {
                            z77Var = waaVar5.m;
                        } else if (b4 == 4) {
                            z77 z77Var9 = (z77) waaVar5.E.get(str13);
                            z77Var = z77Var9;
                        } else {
                            z77Var = null;
                            c = 65535;
                            if (c == 0) {
                                str = str13;
                                Utilities.e.b(new li7(this, new File(le4.B(4), Utilities.a(str13) + "." + sq5.x(str13, "file")), z77Var, waaVar5, str13, (byte) 24));
                            } else {
                                str = str13;
                                if (c == 1) {
                                    hbaVar = this;
                                    Utilities.e.b(new pu8((Object) this, (Object) waaVar5, (Object) new File(le4.B(4), Utilities.a(str) + ".gif"), (Object) z77Var, (byte) 16));
                                    i17++;
                                    str13 = str;
                                }
                            }
                            hbaVar = this;
                            i17++;
                            str13 = str;
                        }
                        c = 1;
                        if (c == 0) {
                        }
                        hbaVar = this;
                        i17++;
                        str13 = str;
                    }
                    c = 0;
                    if (c == 0) {
                    }
                    hbaVar = this;
                    i17++;
                    str13 = str;
                }
                hbaVar.a.remove(str13);
                return;
            }
            return;
        }
        String str14 = (String) objArr[0];
        k1c k1cVar2 = (k1c) objArr[1];
        f1c f1cVar2 = (f1c) objArr[2];
        zaa zaaVar3 = (zaa) hbaVar.y.get(str14);
        if (zaaVar3 != null) {
            if (!str14.equals(zaaVar3.a)) {
                c2 = 5;
                str2 = "_ct";
                zaaVar3.a(str14, ((Long) objArr[5]).longValue(), 1.0f);
                ige igeVar = new ige();
                igeVar.peer = zaaVar3.g;
                igeVar.import_id = zaaVar3.k;
                igeVar.file_name = new File(str14).getName();
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                int lastIndexOf = igeVar.file_name.lastIndexOf(46);
                String lowerCase = lastIndexOf != -1 ? igeVar.file_name.substring(lastIndexOf + 1).toLowerCase() : "txt";
                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                if (mimeTypeFromExtension == null) {
                    mimeTypeFromExtension = "opus".equals(lowerCase) ? "audio/opus" : "webp".equals(lowerCase) ? "image/webp" : "text/plain";
                }
                if (mimeTypeFromExtension.equals("image/jpg") || mimeTypeFromExtension.equals("image/jpeg")) {
                    o3c o3cVar = new o3c();
                    o3cVar.file = k1cVar2;
                    igeVar.media = o3cVar;
                } else {
                    n3c n3cVar = new n3c();
                    n3cVar.file = k1cVar2;
                    n3cVar.mime_type = mimeTypeFromExtension;
                    igeVar.media = n3cVar;
                }
                zaaVar3.q.getConnectionsManager().sendRequest(igeVar, new yaa(zaaVar3, str14, c3 == true ? 1 : 0), 2);
                cbaVar = (cba) hbaVar.I.get(str14);
                if (cbaVar != null) {
                    cbaVar.a(str14, ((Long) objArr[c2]).longValue(), 1.0f);
                    bba bbaVar2 = (bba) cbaVar.a.get(str14);
                    if (bbaVar2 != null) {
                        bbaVar2.a(cbaVar.o.currentAccount, k1cVar2, new s2a((Object) cbaVar, (Object) str14, (byte) 8));
                    }
                }
                arrayList2 = (ArrayList) hbaVar.a.get(str14);
                if (arrayList2 == null) {
                    int i18 = 0;
                    while (i18 < arrayList2.size()) {
                        waa waaVar6 = (waa) arrayList2.get(i18);
                        TLMethod tLMethod = waaVar6.c;
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            v2cVar = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                            if (v2cVar instanceof d3c) {
                                HashMap hashMap3 = waaVar6.E;
                                v2cVar = hashMap3 == null ? ((d3c) v2cVar).extended_media.get(b3) : (v2c) hashMap3.get(str14);
                            } else if (v2cVar instanceof i3c) {
                                HashMap hashMap4 = waaVar6.E;
                                v2cVar = hashMap4 == null ? sm8.d((i3c) v2cVar) : (v2c) hashMap4.get(str14);
                            }
                        } else if (tLMethod instanceof y5e) {
                            v2cVar = ((y5e) tLMethod).media;
                            if (v2cVar instanceof d3c) {
                                HashMap hashMap5 = waaVar6.E;
                                v2cVar = hashMap5 == null ? ((d3c) v2cVar).extended_media.get(b3) : (v2c) hashMap5.get(str14);
                            } else if (v2cVar instanceof i3c) {
                                HashMap hashMap6 = waaVar6.E;
                                v2cVar = hashMap6 == null ? sm8.d((i3c) v2cVar) : (v2c) hashMap6.get(str14);
                            }
                        } else {
                            v2cVar = tLMethod instanceof y8e ? ((y8e) tLMethod).media : tLMethod instanceof wee ? (v2c) waaVar6.E.get(str14) : tLMethod instanceof k7e ? ((k7e) tLMethod).answer.input_media : null;
                        }
                        if (k1cVar2 == null || v2cVar == null) {
                            k1cVar = k1cVar2;
                            str3 = str8;
                            b = b3;
                            str4 = str2;
                            str5 = str14;
                            f1c f1cVar3 = f1cVar2;
                            if (f1cVar3 == null || (tLObject = waaVar6.d) == null) {
                                f1cVar = f1cVar3;
                            } else {
                                if (waaVar6.e == 4) {
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) tLObject;
                                    f1c f1cVar4 = (f1c) waaVar6.E.get(str5);
                                    int indexOf2 = tL_messages_sendEncryptedMultiMedia.files.indexOf(f1cVar4);
                                    if (indexOf2 >= 0) {
                                        tL_messages_sendEncryptedMultiMedia.files.set(indexOf2, f1cVar3);
                                        i8 = z;
                                        if (f1cVar4.id == 1) {
                                            waaVar6.g = (TLRPC.PhotoSize) waaVar6.E.get(str5 + str3);
                                        }
                                        tL_decryptedMessage = tL_messages_sendEncryptedMultiMedia.messages.get(indexOf2);
                                    } else {
                                        i8 = z;
                                        tL_decryptedMessage = null;
                                    }
                                } else {
                                    i8 = z;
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
                                    if (waaVar6.e == 4) {
                                        hbaVar.z0(waaVar6, null, f1cVar3, str5);
                                    } else {
                                        t1a secretChatHelper = hbaVar.getSecretChatHelper();
                                        z77 z77Var10 = waaVar6.m;
                                        secretChatHelper.j(tL_decryptedMessage, z77Var10.k, waaVar6.n, f1cVar3, waaVar6.f, z77Var10);
                                        f1cVar = f1cVar3;
                                        arrayList2.remove(i18);
                                        i18--;
                                        i18 += i8;
                                        str8 = str3;
                                        z = i8;
                                        str2 = str4;
                                        k1cVar2 = k1cVar;
                                        str14 = str5;
                                        b3 = b;
                                        f1cVar2 = f1cVar;
                                        i9 = -1;
                                    }
                                }
                                f1cVar = f1cVar3;
                                arrayList2.remove(i18);
                                i18--;
                                i18 += i8;
                                str8 = str3;
                                z = i8;
                                str2 = str4;
                                k1cVar2 = k1cVar;
                                str14 = str5;
                                b3 = b;
                                f1cVar2 = f1cVar;
                                i9 = -1;
                            }
                        } else {
                            byte b5 = waaVar6.e;
                            if (b5 == 0) {
                                v2cVar.file = k1cVar2;
                                b = b3;
                                str6 = str8;
                                k1cVar = k1cVar2;
                                f1cVar = f1cVar2;
                                str5 = str14;
                                hbaVar.N(waaVar6.c, waaVar6.m, waaVar6.f, waaVar6, true, null, waaVar6.K, null, waaVar6.H);
                            } else {
                                k1cVar = k1cVar2;
                                str6 = str8;
                                int i19 = i9;
                                b = b3;
                                f1cVar = f1cVar2;
                                str5 = str14;
                                if (b5 == z) {
                                    if (v2cVar.file == null && ((photoSize4 = waaVar6.i) == null || waaVar6.p)) {
                                        v2cVar.file = k1cVar;
                                        if (waaVar6.j == null && photoSize4 != null) {
                                            hbaVar.L(waaVar6, i19);
                                        } else if (v2cVar.thumb != null || (photoSize5 = waaVar6.g) == null || photoSize5.location == null || !((z77Var2 = waaVar6.m) == null || (bmfVar = z77Var2.r0) == null || !bmfVar.O)) {
                                            hbaVar.M(waaVar6.c, waaVar6.m, waaVar6.f, null, waaVar6.K, null, waaVar6.H);
                                        } else {
                                            hbaVar.L(waaVar6, i19);
                                        }
                                    } else if (waaVar6.j != null || waaVar6.i == null) {
                                        v2cVar.thumb = k1cVar;
                                        v2cVar.flags |= 4;
                                        hbaVar.M(waaVar6.c, waaVar6.m, waaVar6.f, null, waaVar6.K, null, waaVar6.H);
                                    } else {
                                        waaVar6.j = k1cVar;
                                        waaVar6.q = z;
                                        hbaVar.L(waaVar6, i19);
                                    }
                                } else if (b5 == 2) {
                                    if (v2cVar.file == null) {
                                        v2cVar.file = k1cVar;
                                        if (v2cVar.thumb != null || (photoSize3 = waaVar6.g) == null || photoSize3.location == null) {
                                            hbaVar.M(waaVar6.c, waaVar6.m, waaVar6.f, null, waaVar6.K, null, waaVar6.H);
                                            hbaVar = this;
                                        } else {
                                            hbaVar.L(waaVar6, i19);
                                        }
                                    } else {
                                        v2cVar.thumb = k1cVar;
                                        v2cVar.flags |= 4;
                                        hbaVar = this;
                                        hbaVar.M(waaVar6.c, waaVar6.m, waaVar6.f, null, waaVar6.K, null, waaVar6.H);
                                    }
                                } else if (b5 == 3) {
                                    v2cVar.file = k1cVar;
                                    hbaVar = this;
                                    hbaVar.M(waaVar6.c, waaVar6.m, waaVar6.f, null, waaVar6.K, null, waaVar6.H);
                                } else {
                                    hbaVar = this;
                                    if (b5 == 4) {
                                        if (!(v2cVar instanceof n3c)) {
                                            str4 = str2;
                                            str3 = str6;
                                            if (v2cVar instanceof y2c) {
                                                HashMap hashMap7 = waaVar6.E;
                                                if (hashMap7 != null) {
                                                    if (hashMap7.containsKey(str5 + "_doc")) {
                                                        b2 = z;
                                                        String str15 = b2 == 0 ? (String) waaVar6.E.get(str5 + "_doc") : str5;
                                                        z77 z77Var11 = (z77) waaVar6.E.get(str15 + "_i");
                                                        hashMap = waaVar6.E;
                                                        if (hashMap != null) {
                                                            if (hashMap.containsKey(str15 + str3)) {
                                                                waaVar6.g = (TLRPC.PhotoSize) waaVar6.E.get(str15 + str3);
                                                            }
                                                        }
                                                        hashMap2 = waaVar6.E;
                                                        if (hashMap2 != null) {
                                                            if (hashMap2.containsKey(str15 + str4)) {
                                                                waaVar6.i = (TLRPC.PhotoSize) waaVar6.E.get(str15 + str4);
                                                            }
                                                        }
                                                        int indexOf3 = waaVar6.x.indexOf(z77Var11);
                                                        if (b2 == 0 && waaVar6.j == null && waaVar6.i != null) {
                                                            waaVar6.j = k1cVar;
                                                            waaVar6.q = z;
                                                            hbaVar.L(waaVar6, indexOf3);
                                                        } else if (waaVar6.g == null && v2cVar.thumb == null) {
                                                            v2cVar.thumb = k1cVar;
                                                            v2cVar.flags |= 4;
                                                            hbaVar.z0(waaVar6, v2cVar, null, (String) waaVar6.E.get(str5 + "_o"));
                                                        } else {
                                                            v2cVar.file = k1cVar;
                                                            hbaVar.z0(waaVar6, v2cVar, null, str5);
                                                        }
                                                    }
                                                }
                                                b2 = b;
                                                if (b2 == 0) {
                                                }
                                                z77 z77Var112 = (z77) waaVar6.E.get(str15 + "_i");
                                                hashMap = waaVar6.E;
                                                if (hashMap != null) {
                                                }
                                                hashMap2 = waaVar6.E;
                                                if (hashMap2 != null) {
                                                }
                                                int indexOf32 = waaVar6.x.indexOf(z77Var112);
                                                if (b2 == 0) {
                                                }
                                                if (waaVar6.g == null) {
                                                }
                                                v2cVar.file = k1cVar;
                                                hbaVar.z0(waaVar6, v2cVar, null, str5);
                                            } else {
                                                v2cVar.file = k1cVar;
                                                hbaVar.z0(waaVar6, v2cVar, null, str5);
                                            }
                                        } else if (v2cVar.file == null) {
                                            v2cVar.file = k1cVar;
                                            int indexOf4 = waaVar6.x.indexOf((z77) waaVar6.E.get(str5 + "_i"));
                                            HashMap hashMap8 = waaVar6.E;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(str5);
                                            str3 = str6;
                                            sb.append(str3);
                                            if (hashMap8.containsKey(sb.toString())) {
                                                waaVar6.g = (TLRPC.PhotoSize) waaVar6.E.get(str5 + str3);
                                            }
                                            HashMap hashMap9 = waaVar6.E;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str5);
                                            str4 = str2;
                                            sb2.append(str4);
                                            if (hashMap9.containsKey(sb2.toString())) {
                                                waaVar6.i = (TLRPC.PhotoSize) waaVar6.E.get(str5 + str4);
                                            }
                                            if (v2cVar.video_cover == null && (photoSize2 = waaVar6.i) != null && photoSize2.location != null) {
                                                waaVar6.q = z;
                                                hbaVar.L(waaVar6, indexOf4);
                                            } else if (v2cVar.thumb != null || (photoSize = waaVar6.g) == null || photoSize.location == null) {
                                                hbaVar.z0(waaVar6, v2cVar, null, str5);
                                            } else {
                                                waaVar6.p = z;
                                                hbaVar.L(waaVar6, indexOf4);
                                            }
                                        } else {
                                            str4 = str2;
                                            str3 = str6;
                                            String str16 = (String) waaVar6.E.get(str5 + "_doc");
                                            z77 z77Var12 = (z77) waaVar6.E.get(str16 + "_i");
                                            if (waaVar6.E.containsKey(str16 + str3)) {
                                                waaVar6.g = (TLRPC.PhotoSize) waaVar6.E.get(str16 + str3);
                                            }
                                            if (waaVar6.E.containsKey(str16 + str4)) {
                                                waaVar6.i = (TLRPC.PhotoSize) waaVar6.E.get(str16 + str4);
                                            }
                                            int indexOf5 = waaVar6.x.indexOf(z77Var12);
                                            if (waaVar6.j != null || waaVar6.i == null) {
                                                v2cVar.thumb = k1cVar;
                                                v2cVar.flags |= 4;
                                                hbaVar.z0(waaVar6, v2cVar, null, (String) waaVar6.E.get(str5 + "_o"));
                                            } else {
                                                waaVar6.j = k1cVar;
                                                waaVar6.q = z;
                                                hbaVar.L(waaVar6, indexOf5);
                                            }
                                        }
                                        arrayList2.remove(i18);
                                        i18--;
                                    }
                                }
                            }
                            str4 = str2;
                            str3 = str6;
                            arrayList2.remove(i18);
                            i18--;
                        }
                        i8 = z;
                        i18 += i8;
                        str8 = str3;
                        z = i8;
                        str2 = str4;
                        k1cVar2 = k1cVar;
                        str14 = str5;
                        b3 = b;
                        f1cVar2 = f1cVar;
                        i9 = -1;
                    }
                    String str17 = str14;
                    if (arrayList2.isEmpty()) {
                        hbaVar.a.remove(str17);
                        return;
                    }
                    return;
                }
                return;
            }
            uce uceVar = new uce();
            uceVar.file = k1cVar2;
            uceVar.media_count = zaaVar3.b.size();
            uceVar.peer = zaaVar3.g;
            zaaVar3.q.getConnectionsManager().sendRequest(uceVar, new yaa(zaaVar3, uceVar, b3), 2);
        }
        c2 = 5;
        str2 = "_ct";
        cbaVar = (cba) hbaVar.I.get(str14);
        if (cbaVar != null) {
        }
        arrayList2 = (ArrayList) hbaVar.a.get(str14);
        if (arrayList2 == null) {
        }
    }

    public final void e(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = tL_messages_sendMessage.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            t5c t5cVar = new t5c();
            tL_messages_sendMessage.reply_to = t5cVar;
            t5cVar.monoforum_peer_id = n1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void e0(fac facVar, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            pm.h3(new p9a(this, facVar, z, (byte) 2));
        } else {
            f0(facVar, z);
        }
    }

    public final void f(z77 z77Var) {
        int i;
        ArrayList t = zo6.t(z77Var);
        if (z77Var != null && z77Var.D == 29) {
            Iterator it = this.a.entrySet().iterator();
            waa waaVar = null;
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
                for (0; i < arrayList.size(); i + 1) {
                    waa waaVar2 = (waa) arrayList.get(i);
                    if (waaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= waaVar2.x.size()) {
                                break;
                            }
                            if (((z77) waaVar2.x.get(i2)).j1() == z77Var.j1()) {
                                waaVar = waaVar2;
                                break;
                            }
                            i2++;
                        }
                    }
                    i = waaVar == null ? i + 1 : 0;
                }
            }
            if (waaVar != null) {
                t.clear();
                t.addAll(waaVar.x);
            }
        }
        g(t);
    }

    public final void f0(fac facVar, boolean z) {
        if (facVar != null) {
            int i = facVar.id;
            if (i > 0) {
                this.d.put(i, facVar);
                return;
            }
            SparseArray sparseArray = this.c;
            boolean z2 = sparseArray.indexOfKey(i) >= 0;
            i0(facVar.id, z);
            sparseArray.put(facVar.id, facVar);
            if (z || z2 || z77.q3(facVar)) {
                return;
            }
            long E0 = z77.E0(facVar);
            bm6 bm6Var = this.f;
            bm6Var.k(E0, Integer.valueOf(((Integer) bm6Var.g(E0, 0)).intValue() + 1));
            getNotificationCenter().k(ws7.p1, new Object[0]);
        }
    }

    public final void g(ArrayList arrayList) {
        HashMap hashMap;
        int i;
        int i2;
        int i3;
        long j;
        z77 z77Var;
        int i4;
        String G;
        fac facVar;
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
            z77 z77Var2 = (z77) arrayList.get(i7);
            int i8 = z77Var2.r1 ? 1 : i5;
            long E0 = z77.E0(z77Var2.k);
            arrayList4.add(Integer.valueOf(z77Var2.j1()));
            if (z77.o4(z77Var2.k)) {
                i6 = z77.N1(z77Var2.k);
            }
            fac h0 = h0(z77Var2.j1(), z77Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            l0b v = l0b.v(this.currentAccount, z);
            g0b g0bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (g0bVar == null || g0bVar.b != z77.E0(z77Var2.k)) {
                i3 = i7;
                j = E0;
            } else {
                g0b g0bVar2 = v.N;
                int j1 = z77Var2.j1();
                f0b f0bVar = g0bVar2.p;
                w31 w31Var = g0bVar2.d;
                i3 = i7;
                HashSet hashSet = g0bVar2.k;
                j = E0;
                if (!g0bVar2.n && !g0bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z77Var = null;
                            break;
                        }
                        z77Var = (z77) it.next();
                        Iterator it2 = it;
                        if (z77Var.j1() == j1) {
                            hashSet.remove(z77Var);
                            break;
                        }
                        it = it2;
                    }
                    if (hashSet.isEmpty()) {
                        g0bVar2.n = true;
                        g0bVar2.c.b();
                        v.N = null;
                    } else {
                        g0bVar2.g--;
                        if (z77Var != null && (facVar = z77Var.k) != null) {
                            g0bVar2.h -= facVar.paid_message_stars;
                        }
                        k0b k0bVar = g0bVar2.f;
                        if (k0bVar != null) {
                            k0bVar.b = 3000L;
                            pm.r(f0bVar);
                            pm.i3(f0bVar, 3000L);
                        }
                        xo xoVar = w31Var.b;
                        int i9 = g0bVar2.g;
                        if (i9 == 1) {
                            G = rf6.M0(2131747235, null);
                            i4 = 0;
                        } else {
                            i4 = 0;
                            G = rf6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        xoVar.setText(G);
                        w31Var.c.setText(pm.X2(rf6.H(',', "PaidMessageSentSubtitle", Math.max(i4, (int) g0bVar2.h))));
                        w31Var.a.d();
                    }
                }
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        waa waaVar = (waa) arrayList6.get(i10);
                        if (waaVar.e == 4) {
                            z77 z77Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= waaVar.x.size()) {
                                    i11 = -1;
                                    break;
                                }
                                z77Var3 = (z77) waaVar.x.get(i11);
                                if (z77Var3.j1() == z77Var2.j1()) {
                                    i0(z77Var2.j1(), z77Var2.r1);
                                    break;
                                }
                                i11++;
                            }
                            if (i11 >= 0) {
                                waaVar.x.remove(i11);
                                waaVar.z.remove(i11);
                                waaVar.B.remove(i11);
                                if (!waaVar.y.isEmpty()) {
                                    waaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = waaVar.c;
                                if (tLMethod instanceof wee) {
                                    ((wee) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        v2c v2cVar = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (v2cVar instanceof d3c) {
                                            ((d3c) v2cVar).extended_media.remove(i11);
                                        } else {
                                            v2c v2cVar2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (v2cVar2 instanceof i3c) {
                                                sm8.i((i3c) v2cVar2, ((Integer) waaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof y5e) {
                                        v2c v2cVar3 = ((y5e) tLMethod).media;
                                        if (v2cVar3 instanceof d3c) {
                                            ((d3c) v2cVar3).extended_media.remove(i11);
                                        } else {
                                            v2c v2cVar4 = ((y5e) tLMethod).media;
                                            if (v2cVar4 instanceof i3c) {
                                                sm8.i((i3c) v2cVar4, ((Integer) waaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(z77Var2);
                                String str = (String) waaVar.E.get(z77Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (waaVar.x.isEmpty()) {
                                    waaVar.d();
                                } else {
                                    if (waaVar.G == z77Var2.j1()) {
                                        z77 z77Var4 = (z77) c50.g(1, waaVar.x);
                                        waaVar.G = z77Var4.j1();
                                        z77Var4.k.params.put("final", "1");
                                        rnd rndVar = new rnd();
                                        rndVar.messages.add(z77Var4.k);
                                        getMessagesStorage().n1(-2, 0, i8, waaVar.a, 0L, rndVar, false);
                                    }
                                    if (!arrayList3.contains(waaVar)) {
                                        arrayList3.add(waaVar);
                                    }
                                }
                            }
                        } else if (waaVar.m.j1() == z77Var2.j1()) {
                            i0(z77Var2.j1(), z77Var2.r1);
                            arrayList6.remove(i10);
                            waaVar.d();
                            MediaController.x().c(waaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (waaVar.d != null) {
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
                sq5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((waa) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((z77) arrayList.get(0)).m3() && ((z77) arrayList.get(0)).D1 != null) {
            k0((z77) arrayList.get(0));
            return;
        }
        if (arrayList.size() == 1 && ((z77) arrayList.get(0)).m3() && ((z77) arrayList.get(0)).g4()) {
            return;
        }
        if (!arrayList.isEmpty() && z77.r5(((z77) arrayList.get(0)).k)) {
            i2 = 9;
        } else {
            if (arrayList.isEmpty() || !z77.o4(((z77) arrayList.get(0)).k)) {
                i = i5 != 0 ? 1 : 0;
                getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
            }
            i2 = 5;
        }
        i = i2;
        getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
    }

    public final void g0(z77 z77Var) {
        if (z77Var == null || z77Var.j1() > 0 || z77Var.r1) {
            return;
        }
        fac facVar = z77Var.k;
        int i = facVar.id;
        SparseArray sparseArray = this.e;
        boolean z = sparseArray.indexOfKey(i) >= 0;
        sparseArray.put(facVar.id, facVar);
        if (z || z77.q3(facVar)) {
            return;
        }
        long E0 = z77.E0(facVar);
        bm6 bm6Var = this.h;
        bm6Var.k(E0, Integer.valueOf(((Integer) bm6Var.g(E0, 0)).intValue() + 1));
        getNotificationCenter().k(ws7.p1, new Object[0]);
    }

    public final fac h0(int i, boolean z) {
        if (i > 0) {
            SparseArray sparseArray = this.d;
            fac facVar = (fac) sparseArray.get(i);
            if (facVar != null) {
                sparseArray.remove(i);
            }
            return facVar;
        }
        SparseArray sparseArray2 = this.c;
        fac facVar2 = (fac) sparseArray2.get(i);
        if (facVar2 != null) {
            sparseArray2.remove(i);
            if (!z) {
                long E0 = z77.E0(facVar2);
                bm6 bm6Var = this.f;
                Integer num = (Integer) bm6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        bm6Var.l(E0);
                    } else {
                        bm6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(ws7.p1, new Object[0]);
                }
            }
        }
        return facVar2;
    }

    public final void i0(int i, boolean z) {
        if (i > 0 || z) {
            return;
        }
        SparseArray sparseArray = this.e;
        fac facVar = (fac) sparseArray.get(i);
        if (facVar != null) {
            sparseArray.remove(i);
            long E0 = z77.E0(facVar);
            bm6 bm6Var = this.h;
            Integer num = (Integer) bm6Var.f(E0);
            if (num != null) {
                int intValue = num.intValue() - 1;
                if (intValue <= 0) {
                    bm6Var.l(E0);
                } else {
                    bm6Var.k(E0, Integer.valueOf(intValue));
                }
                getNotificationCenter().k(ws7.p1, new Object[0]);
            }
        }
    }

    public final boolean j0(long j, z77 z77Var, boolean z) {
        if (z77Var.j1() < 0) {
            fac facVar = z77Var.k;
            gac gacVar = facVar.action;
            if (!(gacVar instanceof xbc)) {
                boolean z2 = gacVar instanceof TLRPC.TL_messageEncryptedAction;
                int i = ws7.r;
                if (z2) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (z77.E0(facVar) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().S0(z77Var.r1 ? 1 : 0, z77Var.k);
                        z77Var.k.send_state = 2;
                        getNotificationCenter().k(ws7.L, Integer.valueOf(z77Var.j1()));
                        c0(z77Var.j1());
                        return false;
                    }
                    fac facVar2 = z77Var.k;
                    if (facVar2.random_id == 0) {
                        facVar2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = z77Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(c1, z77Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(c1, null, z77Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(c1, z77Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(c1, z77Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(c1, null, z77Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                        t1a secretChatHelper = getSecretChatHelper();
                        fac facVar3 = z77Var.k;
                        secretChatHelper.getClass();
                        if (c1 instanceof TLRPC.TL_encryptedChat) {
                            TLRPC.DecryptedMessage tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                            if (facVar3 != null) {
                                tL_decryptedMessageService.action = facVar3.action.encryptedAction;
                            } else {
                                TLRPC.DecryptedMessageAction tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                facVar3 = secretChatHelper.d(c1, tL_decryptedMessageActionScreenshotMessages);
                                z77 z77Var2 = new z77(secretChatHelper.currentAccount, facVar3, false, false);
                                z77Var2.k.send_state = 1;
                                z77Var2.Y1 = true;
                                secretChatHelper.getMessagesController().E5(0, facVar3.dialog_id, zo6.t(z77Var2));
                                secretChatHelper.getNotificationCenter().k(i, new Object[0]);
                            }
                            fac facVar4 = facVar3;
                            tL_decryptedMessageService.random_id = facVar4.random_id;
                            secretChatHelper.j(tL_decryptedMessageService, facVar4, c1, null, null, null);
                            return true;
                        }
                    } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                            getSecretChatHelper().y(c1, 0, 0, z77Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                            getSecretChatHelper().s(c1, z77Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                            getSecretChatHelper().p(c1, z77Var.k, 0L);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                            getSecretChatHelper().x(c1, z77Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                            getSecretChatHelper().q(c1, z77Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                            getSecretChatHelper().v(c1, z77Var.k);
                        }
                    }
                    return true;
                }
                if (gacVar instanceof ycc) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(z77.E0(z77Var.k)));
                    int S1 = z77Var.S1();
                    fac facVar5 = z77Var.k;
                    if (b2 != null && S1 != 0 && b2.id != getUserConfig().e()) {
                        bfe bfeVar = new bfe();
                        r4c r4cVar = new r4c();
                        bfeVar.peer = r4cVar;
                        r4cVar.access_hash = b2.access_hash;
                        r4cVar.user_id = b2.id;
                        if (facVar5 != null) {
                            n5c n5cVar = new n5c();
                            n5cVar.reply_to_msg_id = S1;
                            bfeVar.reply_to = n5cVar;
                            bfeVar.random_id = facVar5.random_id;
                        } else {
                            facVar5 = new whc();
                            facVar5.random_id = D();
                            facVar5.dialog_id = b2.id;
                            facVar5.unread = true;
                            facVar5.out = true;
                            int i2 = getUserConfig().i();
                            facVar5.id = i2;
                            facVar5.local_id = i2;
                            wnc wncVar = new wnc();
                            facVar5.from_id = wncVar;
                            wncVar.user_id = getUserConfig().e();
                            facVar5.flags |= ws7.m4;
                            jhc jhcVar = new jhc();
                            facVar5.reply_to = jhcVar;
                            jhcVar.flags |= 16;
                            jhcVar.reply_to_msg_id = S1;
                            wnc wncVar2 = new wnc();
                            facVar5.peer_id = wncVar2;
                            wncVar2.user_id = b2.id;
                            facVar5.date = getConnectionsManager().getCurrentTime();
                            facVar5.action = new ycc();
                            getUserConfig().u(false);
                        }
                        bfeVar.random_id = facVar5.random_id;
                        z77 z77Var3 = new z77(this.currentAccount, facVar5, false, true);
                        z77Var3.k.send_state = 1;
                        z77Var3.Y1 = true;
                        getMessagesController().E5(0, facVar5.dialog_id, zo6.t(z77Var3));
                        getNotificationCenter().k(i, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(facVar5);
                        getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(bfeVar, z77Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(z77Var.j1(), z77Var);
                }
                long E0 = z77.E0(z77Var.k);
                fac facVar6 = z77Var.k;
                fba e = fba.e(null, null, null, null, null, null, null, null, null, null, E0, facVar6.attachPath, null, null, null, true, z77Var, null, facVar6.reply_markup, facVar6.params, !facVar6.silent, z77Var.r1 ? facVar6.date : 0, 0, 0, null, null, false, false);
                fac facVar7 = z77Var.k;
                if (facVar7 != null) {
                    i5c i5cVar = facVar7.quick_reply_shortcut;
                    if (i5cVar instanceof j5c) {
                        e.O = ((j5c) i5cVar).shortcut;
                    }
                    e.P = z77.N1(facVar7);
                    facVar7 = z77Var.k;
                    e.S = facVar7.paid_message_stars;
                }
                e.Z = facVar7 != null ? facVar7.ephemeralReceiverBotId : 0L;
                e.S = j;
                q0(e);
                return true;
            }
            if (z) {
                k(z77Var, null, false);
            }
        } else if (z77Var.m3()) {
            s(z77Var, null, null, null, null, null, null, null, true, z77Var.E2(), z77Var);
            return false;
        }
        return false;
    }

    public final void k(z77 z77Var, g8d g8dVar, boolean z) {
        int i;
        if (z77Var == null) {
            return;
        }
        long E0 = z77.E0(z77Var.k);
        long j = z77Var.k.random_id;
        char c = 1;
        fac facVar = null;
        if (g8dVar != null) {
            ArrayList<a2d> arrayList = g8dVar.updates;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = 0;
                    break;
                }
                a2d a2dVar = arrayList.get(i2);
                i2++;
                a2d a2dVar2 = a2dVar;
                if (a2dVar2 instanceof v4d) {
                    v4d v4dVar = (v4d) a2dVar2;
                    if (v4dVar.random_id == j) {
                        i = v4dVar.id;
                        break;
                    }
                }
            }
            for (int i3 = 0; i3 < g8dVar.updates.size(); i3++) {
                a2d a2dVar3 = g8dVar.updates.get(i3);
                if (a2dVar3 instanceof h5d) {
                    h5d h5dVar = (h5d) a2dVar3;
                    fac facVar2 = h5dVar.message;
                    if ((facVar2.action instanceof xbc) && facVar2.out && nth.n(facVar2.peer_id) == E0 && (i == 0 || facVar2.id == i)) {
                        g8dVar.updates.remove(i3);
                        Utilities.d.b(new b9a(this, h5dVar, c == true ? 1 : 0));
                        facVar = facVar2;
                        break;
                    }
                }
            }
            if (facVar != null) {
                for (int size2 = g8dVar.updates.size() - 1; size2 >= 0; size2--) {
                    a2d a2dVar4 = g8dVar.updates.get(size2);
                    if ((a2dVar4 instanceof v4d) && ((v4d) a2dVar4).random_id == j) {
                        g8dVar.updates.remove(size2);
                    }
                }
            }
        } else {
            i = 0;
        }
        fac facVar3 = facVar;
        int i4 = z77Var.k.local_id;
        if (i4 >= 0) {
            i4 = z77Var.j1();
        }
        int i5 = i4;
        if (facVar3 != null) {
            facVar3.dialog_id = E0;
            facVar3.local_id = 0;
            facVar3.send_state = 0;
            Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
            if (num == null) {
                num = Integer.valueOf(getMessagesStorage().W(E0, true));
                getMessagesController().V.put(Long.valueOf(E0), num);
            }
            facVar3.unread = num.intValue() < facVar3.id;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(facVar3);
            getMessagesStorage().a.b(new pd7(this, j, E0, i5, facVar3, arrayList2, z77Var));
            return;
        }
        if (z77Var.j1() > 0) {
            c0(i5);
            h0(i5, false);
            return;
        }
        if (z || i != 0) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new hd7(messagesStorage, j, E0, Integer.valueOf(i5), i5, z77Var.k.date));
            z77Var.k.send_state = 0;
            z77Var.M1 = true;
            getNotificationCenter().k(ws7.I, Integer.valueOf(i5));
        } else {
            whc whcVar = new whc();
            whcVar.id = i5;
            whcVar.dialog_id = E0;
            getMessagesStorage().S0(0, whcVar);
            z77Var.k.send_state = 2;
            z77Var.M1 = true;
            getNotificationCenter().k(ws7.L, Integer.valueOf(i5));
        }
        c0(i5);
        h0(i5, false);
    }

    public final void k0(z77 z77Var) {
        z77Var.q1 = true;
        fac facVar = z77Var.k;
        facVar.media = z77Var.D1;
        facVar.message = z77Var.C1;
        ArrayList<fec> arrayList = z77Var.F1;
        facVar.entities = arrayList;
        facVar.attachPath = z77Var.G1;
        facVar.send_state = 0;
        int i = facVar.flags;
        if (arrayList != null) {
            facVar.flags = i | 128;
        } else {
            facVar.flags = i & (-129);
        }
        z77Var.D1 = null;
        z77Var.C1 = null;
        z77Var.F1 = null;
        z77Var.G1 = null;
        z77Var.r0 = null;
        z77Var.D = -1;
        z77Var.b6();
        z77Var.z = null;
        if (z77Var.D != 0) {
            z77Var.l0();
        } else {
            z77Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(z77Var.k);
        getMessagesStorage().p1(arrayList2, false, true, false, 0, false, z77Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(ws7.o0, Long.valueOf(z77.E0(z77Var.k)), zo6.t(z77Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity, wu1 wu1Var) {
        boolean z2;
        int i;
        List list;
        if (z77Var == null || keyboardButtonProto == null || wu1Var == null) {
            return;
        }
        if (jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            i = 3;
        } else {
            if (!jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                z2 = z;
                i = jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) ? 2 : 0;
                String str = z77.E0(z77Var.k) + "_" + z77Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
                this.r.put(str, Boolean.TRUE);
                String str2 = z77.E0(z77Var.k) + "_" + z77Var.j1();
                HashMap hashMap = this.s;
                list = (List) hashMap.get(str2);
                if (list == null) {
                    String str3 = z77.E0(z77Var.k) + "_" + z77Var.j1();
                    ArrayList arrayList = new ArrayList();
                    hashMap.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(str);
                TLObject[] tLObjectArr = new TLObject[1];
                aaa aaaVar = new aaa(this, str, list, z2, z77Var, keyboardButtonProto, wu1Var, twoStepVerificationActivity, tLObjectArr, t0cVar, z);
                if (!z2) {
                    getMessagesStorage().P(str, aaaVar);
                    return;
                }
                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                if (tL_inlineButtonTypeUrlAuth != null) {
                    fee feeVar = new fee();
                    feeVar.peer = getMessagesController().n1(z77.E0(z77Var.k));
                    feeVar.msg_id = z77Var.j1();
                    feeVar.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                    feeVar.flags |= 2;
                    tLObjectArr[0] = feeVar;
                    getConnectionsManager().sendRequest(feeVar, aaaVar, 2);
                    return;
                }
                boolean c = jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class);
                fac facVar = z77Var.k;
                if (!c) {
                    if (z77.q3(facVar)) {
                        v5e v5eVar = new v5e();
                        v5eVar.peer = getMessagesController().n1(z77.E0(z77Var.k));
                        v5eVar.id = z77Var.T0();
                        v5eVar.data = keyboardButtonProto.getData();
                        getConnectionsManager().sendRequest(v5eVar, aaaVar, 2);
                        return;
                    }
                    n9e n9eVar = new n9e();
                    n9eVar.peer = getMessagesController().n1(z77.E0(z77Var.k));
                    n9eVar.msg_id = z77Var.j1();
                    n9eVar.game = jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class);
                    TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
                    if (tL_inlineButtonTypeCallback != null && tL_inlineButtonTypeCallback.requires_password) {
                        n9eVar.password = t0cVar != null ? t0cVar : new s0c();
                    }
                    if (keyboardButtonProto.getData() != null) {
                        n9eVar.data = keyboardButtonProto.getData();
                    }
                    getConnectionsManager().sendRequest(n9eVar, aaaVar, 2);
                    return;
                }
                if ((facVar.media.flags & 4) != 0) {
                    phe pheVar = new phe();
                    pheVar.msg_id = z77Var.k.media.receipt_msg_id;
                    pheVar.peer = getMessagesController().p1(z77Var.k.peer_id);
                    tLObjectArr[0] = pheVar;
                    getConnectionsManager().sendRequest(pheVar, aaaVar, 2);
                    return;
                }
                ohe oheVar = new ohe();
                i2c i2cVar = new i2c();
                i2cVar.msg_id = z77Var.j1();
                i2cVar.peer = getMessagesController().p1(z77Var.k.peer_id);
                oheVar.invoice = i2cVar;
                JSONObject u = cy0.u(null, false);
                if (u != null) {
                    nub nubVar = new nub();
                    oheVar.theme_params = nubVar;
                    nubVar.data = u.toString();
                }
                tLObjectArr[0] = oheVar;
                getConnectionsManager().sendRequest(oheVar, aaaVar, 2);
                return;
            }
            i = 1;
        }
        z2 = false;
        String str4 = z77.E0(z77Var.k) + "_" + z77Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
        this.r.put(str4, Boolean.TRUE);
        String str22 = z77.E0(z77Var.k) + "_" + z77Var.j1();
        HashMap hashMap2 = this.s;
        list = (List) hashMap2.get(str22);
        if (list == null) {
        }
        list.add(str4);
        TLObject[] tLObjectArr2 = new TLObject[1];
        aaa aaaVar2 = new aaa(this, str4, list, z2, z77Var, keyboardButtonProto, wu1Var, twoStepVerificationActivity, tLObjectArr2, t0cVar, z);
        if (!z2) {
        }
    }

    public final void n0(z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        if (z77Var == null || keyboardButtonProto == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(z77.E0(z77Var.k));
        sb.append("_");
        sb.append(z77Var.j1());
        sb.append("_");
        sb.append(Utilities.f(keyboardButtonProto.getData()));
        sb.append("_");
        sb.append(jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) ? "1" : "0");
        this.n.put(sb.toString(), z77Var);
        this.K.q();
    }

    public final n5c o(jhc jhcVar) {
        n5c n5cVar = new n5c();
        n5cVar.reply_to_msg_id = jhcVar.reply_to_msg_id;
        int i = jhcVar.flags;
        if ((i & 2) != 0) {
            n5cVar.flags |= 1;
            n5cVar.top_msg_id = jhcVar.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            n5cVar.flags |= 2;
            n5cVar.reply_to_peer_id = gg7.w1(this.currentAccount).p1(jhcVar.reply_to_peer_id);
        }
        if (jhcVar.quote) {
            ArrayList<urc> arrayList = jhcVar.quote_rich;
            if (arrayList != null) {
                n5cVar.quote_rich = arrayList;
            } else if ((jhcVar.flags & 64) != 0) {
                n5cVar.flags |= 4;
                n5cVar.quote_text = jhcVar.quote_text;
            }
            if (arrayList == null && (jhcVar.flags & 128) != 0) {
                n5cVar.flags |= 8;
                n5cVar.quote_entities = jhcVar.quote_entities;
            }
            if ((jhcVar.flags & 1024) != 0) {
                n5cVar.flags |= 16;
                n5cVar.quote_offset = jhcVar.quote_offset;
            }
        }
        if ((jhcVar.flags & 2048) != 0) {
            n5cVar.flags |= 64;
            n5cVar.todo_item_id = jhcVar.todo_item_id;
        }
        byte[] bArr = jhcVar.poll_option;
        if (bArr != null) {
            n5cVar.poll_option = bArr;
        }
        return n5cVar;
    }

    public final void o0(h4c h4cVar, b3c b3cVar, long j, long j2) {
        NativeByteBuffer nativeByteBuffer;
        if (h4cVar == null || b3cVar == null) {
            return;
        }
        TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
        tL_messages_sendMedia.peer = h4cVar;
        boolean z = h4cVar instanceof j4c;
        int i = this.currentAccount;
        if (z) {
            tL_messages_sendMedia.silent = gg7.w1(i).c4.getBoolean("silent_" + (-h4cVar.channel_id), false);
        } else if (h4cVar instanceof n4c) {
            tL_messages_sendMedia.silent = gg7.w1(i).c4.getBoolean("silent_" + (-h4cVar.chat_id), false);
        } else {
            tL_messages_sendMedia.silent = gg7.w1(i).c4.getBoolean("silent_" + h4cVar.user_id, false);
        }
        tL_messages_sendMedia.random_id = j != 0 ? j : D();
        tL_messages_sendMedia.message = "";
        tL_messages_sendMedia.media = b3cVar;
        long M2 = gd2.M(getMessagesController().O0(Long.valueOf(h4cVar.chat_id)), getMessagesController().P0(h4cVar.chat_id), false);
        if (M2 != zhf.h(this.currentAccount).e()) {
            tL_messages_sendMedia.send_as = getMessagesController().n1(M2);
        }
        long Q1 = getMessagesController().Q1(nth.m(h4cVar));
        if (Q1 <= 0) {
            Q1 = nth.j(getMessagesController().R2(nth.m(h4cVar)));
        }
        if (Q1 > 0) {
            tL_messages_sendMedia.flags |= TLObject.FLAG_21;
            tL_messages_sendMedia.allow_paid_stars = Q1;
        }
        if (j2 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + b3cVar.getObjectSize() + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(3);
                nativeByteBuffer.writeInt64(j);
                h4cVar.serializeToStream(nativeByteBuffer);
                b3cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                qe4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(tL_messages_sendMedia, new hv2(this, j2, (byte) 7));
            }
            j2 = getMessagesStorage().B(nativeByteBuffer);
        }
        getConnectionsManager().sendRequest(tL_messages_sendMedia, new hv2(this, j2, (byte) 7));
    }

    public final u5c p(e0d e0dVar) {
        u5c u5cVar = new u5c();
        u5cVar.story_id = e0dVar.id;
        u5cVar.peer = getMessagesController().n1(e0dVar.dialogId);
        return u5cVar;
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
    public final int p0(final ArrayList arrayList, long j, final boolean z, final boolean z2, final boolean z3, final int i, final int i2, final z77 z77Var, final int i3, long j2, final long j3, final ha7 ha7Var) {
        t8d c2;
        iqb O0;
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
        iqb iqbVar;
        String str3;
        ArrayList<Integer> arrayList2;
        long j8;
        ArrayList<Long> arrayList3;
        bm6 bm6Var;
        boolean z14;
        ArrayList arrayList4;
        bnc bncVar;
        ArrayList arrayList5;
        bm6 bm6Var2;
        int i4;
        int i5;
        int i6;
        thc thcVar;
        ArrayList<Long> arrayList6;
        bm6 bm6Var3;
        int i7;
        ArrayList<Integer> arrayList7;
        iqb iqbVar2;
        String str4;
        fac facVar;
        s8d b2;
        jfc jfcVar;
        bnc bncVar2;
        mfc mfcVar;
        long j9;
        trc trcVar;
        TLRPC.ReplyMarkup replyMarkup;
        long j10;
        iqb iqbVar3;
        long M2;
        String str5;
        long j11;
        ArrayList<Integer> arrayList8;
        boolean z15;
        boolean z16;
        fac facVar2;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i11;
        c9e c9eVar;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ic7 ic7Var;
        fac facVar3;
        ihc ihcVar;
        bnc bncVar3;
        ihc ihcVar2;
        int i12;
        int i13;
        TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow;
        jfc jfcVar2;
        long n;
        int i14;
        int i15;
        int i16;
        final hba hbaVar = this;
        final long j12 = j;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        long e = hbaVar.getUserConfig().e();
        if (nth.B(j12)) {
            long j13 = j3;
            ha7 ha7Var2 = ha7Var;
            long j14 = hbaVar.getMessagesController().c1(Integer.valueOf((int) j12)).user_id;
            boolean z17 = (!nth.D(j14) || hbaVar.getMessagesController().b2(Long.valueOf(j14)) == null || (c2 = hbaVar.getMessagesController().c2(j14)) == null) ? true : !c2.voice_messages_forbidden;
            int i17 = 0;
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                z77 z77Var2 = (z77) arrayList.get(i18);
                if (!z17) {
                    if (z77.f5(z77Var2.k)) {
                        if (i17 == 0) {
                            i17 = 7;
                        }
                    } else if (z77.w4(z77Var2.k) && i17 == 0) {
                        i17 = 8;
                    }
                }
            }
            if (i17 == 0) {
                int i19 = 0;
                while (i19 < arrayList.size()) {
                    hbaVar.b0((z77) arrayList.get(i19), j12, j2, j13, ha7Var2);
                    i19++;
                    hbaVar = this;
                    j12 = j;
                    j13 = j3;
                    ha7Var2 = ha7Var;
                }
            }
            return i17;
        }
        bnc C1 = hbaVar.getMessagesController().C1(j12);
        long Q1 = hbaVar.getMessagesController().Q1(j12);
        if (Q1 <= 0) {
            Q1 = nth.j(hbaVar.getMessagesController().R2(j12));
        }
        if (Q1 != j2) {
            sk.X(hbaVar.currentAccount, j12, Math.max(1, arrayList.size()), new yjf() { // from class: faa
                @Override // yjf
                public final void a(Object obj) {
                    hba.this.p0(arrayList, j12, z, z2, z3, i, i2, z77Var, i3, ((Long) obj).longValue(), j3, ha7Var);
                }
            });
            return 0;
        }
        ArrayList arrayList13 = arrayList;
        int i20 = 0;
        int i21 = 1;
        if (!nth.D(j12)) {
            O0 = getMessagesController().O0(Long.valueOf(-j12));
            if (gd2.T(O0)) {
                z4 = O0.signatures;
                boolean z18 = O0.megagroup;
                boolean z19 = !z18;
                if (z18 || !O0.has_link) {
                    z5 = z19;
                } else {
                    z5 = z19;
                    lqb P0 = getMessagesController().P0(O0.id);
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
            boolean t = gd2.t(O0);
            boolean p = gd2.p(O0);
            boolean u = gd2.u(O0);
            boolean l = gd2.l(O0);
            boolean m = gd2.m(O0);
            boolean r = gd2.r(O0);
            s = gd2.s(O0);
            v = gd2.v(O0);
            o = gd2.o(O0);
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
        bm6 bm6Var4 = new bm6();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList<Long> arrayList16 = new ArrayList<>();
        ArrayList<Integer> arrayList17 = new ArrayList<>();
        bm6 bm6Var5 = new bm6();
        h4c n1 = getMessagesController().n1(j12);
        boolean z21 = j12 == e;
        int i22 = 0;
        ArrayList arrayList18 = arrayList15;
        ArrayList<Long> arrayList19 = arrayList16;
        ArrayList<Integer> arrayList20 = arrayList17;
        bm6 bm6Var6 = bm6Var5;
        h4c h4cVar = n1;
        int i23 = 0;
        ArrayList arrayList21 = arrayList14;
        boolean z22 = false;
        while (i22 < arrayList13.size()) {
            z77 z77Var3 = (z77) arrayList13.get(i22);
            if (z77Var3.j1() <= 0 || z77Var3.C5()) {
                j7 = e;
                iqbVar = O0;
                str3 = str2;
                arrayList2 = arrayList20;
                j8 = j6;
                arrayList3 = arrayList19;
                bm6Var = bm6Var6;
                z14 = z21;
                arrayList4 = arrayList18;
                bncVar = C1;
                arrayList5 = arrayList21;
                bm6Var2 = bm6Var4;
                if (z77Var3.D != 0 || TextUtils.isEmpty(z77Var3.v)) {
                    j12 = j;
                    i4 = i22;
                } else {
                    mfc mfcVar2 = z77Var3.k.media;
                    tcd tcdVar = mfcVar2 != null ? mfcVar2.webpage : null;
                    i4 = i22;
                    fba d = fba.d(z77Var3.v.toString(), j, null, z77Var, tcdVar, tcdVar != null ? i21 : 0, z77Var3.k.entities, null, null, z3, i, i2, null, false);
                    j12 = j;
                    d.V = ha7Var;
                    d.T = j3;
                    d.O = z77.O1(z77Var3.k);
                    d.P = z77.N1(z77Var3.k);
                    q0(d);
                }
            } else {
                if (z77Var3.G4() || z77Var3.V2()) {
                    i5 = i22;
                } else {
                    i5 = i22;
                    if (!z77.H3(z77Var3.k) && !(z77.s1(z77Var3.k) instanceof wfc)) {
                        i6 = i20;
                        if (!z12 || i6 == 0) {
                            if (!z13) {
                                fac facVar4 = z77Var3.k;
                                if ((facVar4.media instanceof fgc) && !z77.Z4(facVar4) && i6 == 0) {
                                    if (i23 == 0) {
                                        i15 = gd2.P(16, O0) ? 10 : 12;
                                        j7 = e;
                                        iqbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i23 = i15;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        bncVar = C1;
                                        arrayList5 = arrayList21;
                                        bm6Var2 = bm6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        bm6Var4 = bm6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = bncVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = iqbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                    j7 = e;
                                    iqbVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    bm6Var = bm6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    bncVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    bm6Var2 = bm6Var4;
                                }
                            }
                            if (o && z77Var3.W3()) {
                                if (i23 == 0) {
                                    i15 = gd2.P(18, O0) ? 19 : 20;
                                    j7 = e;
                                    iqbVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i23 = i15;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    bncVar = C1;
                                    arrayList5 = arrayList21;
                                    bm6Var2 = bm6Var4;
                                    i22 = i4 + 1;
                                    arrayList13 = arrayList;
                                    bm6Var4 = bm6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = bncVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = iqbVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i20 = 0;
                                }
                                j7 = e;
                                iqbVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                bm6Var = bm6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                bncVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                bm6Var2 = bm6Var4;
                            } else {
                                if (!z9) {
                                    fac facVar5 = z77Var3.k;
                                    if ((facVar5.media instanceof fgc) && z77.Z4(facVar5) && i6 == 0) {
                                        if (i23 == 0) {
                                            i16 = gd2.P(17, O0) ? 9 : 11;
                                            i23 = i16;
                                            j7 = e;
                                            iqbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            bncVar = C1;
                                            arrayList5 = arrayList21;
                                            bm6Var2 = bm6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            bm6Var4 = bm6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = bncVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = iqbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                        j7 = e;
                                        iqbVar = O0;
                                        str3 = str2;
                                        arrayList2 = arrayList20;
                                        j8 = j6;
                                        bm6Var = bm6Var6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        bncVar = C1;
                                        arrayList3 = arrayList19;
                                        arrayList5 = arrayList21;
                                        bm6Var2 = bm6Var4;
                                    }
                                }
                                if (!z6) {
                                    mfc mfcVar3 = z77Var3.k.media;
                                    if (mfcVar3 instanceof hgc) {
                                        if (i23 == 0) {
                                            i16 = gd2.P(10, O0) ? 6 : 3;
                                            i23 = i16;
                                            j7 = e;
                                            iqbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            bncVar = C1;
                                            arrayList5 = arrayList21;
                                            bm6Var2 = bm6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            bm6Var4 = bm6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = bncVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = iqbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (mfcVar3 instanceof kgc) {
                                        if (i23 == 0) {
                                            i14 = gd2.P(10, O0) ? 21 : 22;
                                            j7 = e;
                                            iqbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i23 = i14;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            bncVar = C1;
                                            arrayList5 = arrayList21;
                                            bm6Var2 = bm6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            bm6Var4 = bm6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = bncVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = iqbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    }
                                    j7 = e;
                                    iqbVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    bm6Var = bm6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    bncVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    bm6Var2 = bm6Var4;
                                }
                                if (v && z77.f5(z77Var3.k)) {
                                    if (O0 != null) {
                                        if (i23 == 0) {
                                            i16 = gd2.P(20, O0) ? 13 : 14;
                                            i23 = i16;
                                            j7 = e;
                                            iqbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            bncVar = C1;
                                            arrayList5 = arrayList21;
                                            bm6Var2 = bm6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            bm6Var4 = bm6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = bncVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = iqbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (i23 == 0) {
                                        j7 = e;
                                        iqbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i23 = 7;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        bncVar = C1;
                                        arrayList5 = arrayList21;
                                        bm6Var2 = bm6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        bm6Var4 = bm6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = bncVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = iqbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                } else if (s && z77.w4(z77Var3.k)) {
                                    if (O0 != null) {
                                        if (i23 == 0) {
                                            i15 = gd2.P(21, O0) ? 15 : 16;
                                            j7 = e;
                                            iqbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i23 = i15;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            bncVar = C1;
                                            arrayList5 = arrayList21;
                                            bm6Var2 = bm6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            bm6Var4 = bm6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = bncVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = iqbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (i23 == 0) {
                                        j7 = e;
                                        iqbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        i23 = 8;
                                        bncVar = C1;
                                        arrayList5 = arrayList21;
                                        bm6Var2 = bm6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        bm6Var4 = bm6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = bncVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = iqbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                } else if (!z8 || !(z77Var3.k.media instanceof rfc) || i6 != 0) {
                                    thcVar = new thc();
                                    if (z || (z77Var3.k.media instanceof qgc)) {
                                        if (z77.E0(z77Var3.k) == e || !z77Var3.D3()) {
                                            arrayList6 = arrayList19;
                                            bm6Var3 = bm6Var6;
                                        } else {
                                            arrayList6 = arrayList19;
                                            bm6Var3 = bm6Var6;
                                            if (z77Var3.k.from_id.user_id == e) {
                                                i7 = i21;
                                                if (z77.z3(z77Var3.k)) {
                                                    kfc kfcVar = new kfc();
                                                    thcVar.fwd_from = kfcVar;
                                                    fac facVar6 = z77Var3.k;
                                                    jfc jfcVar3 = facVar6.fwd_from;
                                                    if ((jfcVar3.flags & 1) != 0) {
                                                        kfcVar.flags |= 1;
                                                        kfcVar.from_id = jfcVar3.from_id;
                                                    }
                                                    if ((jfcVar3.flags & 32) != 0) {
                                                        kfcVar.flags |= 32;
                                                        kfcVar.from_name = jfcVar3.from_name;
                                                    }
                                                    if ((jfcVar3.flags & 4) != 0) {
                                                        kfcVar.flags |= 4;
                                                        kfcVar.channel_post = jfcVar3.channel_post;
                                                    }
                                                    if ((jfcVar3.flags & 8) != 0) {
                                                        kfcVar.flags |= 8;
                                                        kfcVar.post_author = jfcVar3.post_author;
                                                    }
                                                    if ((j12 == e || z10) && (jfcVar3.flags & 16) != 0 && !iif.A(z77.E0(facVar6))) {
                                                        jfc jfcVar4 = thcVar.fwd_from;
                                                        jfcVar4.flags |= 16;
                                                        jfc jfcVar5 = z77Var3.k.fwd_from;
                                                        jfcVar4.saved_from_peer = jfcVar5.saved_from_peer;
                                                        jfcVar4.saved_from_msg_id = jfcVar5.saved_from_msg_id;
                                                    }
                                                    thcVar.fwd_from.date = z77Var3.k.fwd_from.date;
                                                    thcVar.flags = 4;
                                                } else if (i7 == 0) {
                                                    long d1 = z77Var3.d1();
                                                    kfc kfcVar2 = new kfc();
                                                    thcVar.fwd_from = kfcVar2;
                                                    kfcVar2.channel_post = z77Var3.j1();
                                                    thcVar.fwd_from.flags |= 4;
                                                    boolean D3 = z77Var3.D3();
                                                    jfc jfcVar6 = thcVar.fwd_from;
                                                    if (D3) {
                                                        facVar = z77Var3.k;
                                                        jfcVar6.from_id = facVar.from_id;
                                                        jfcVar6.flags |= 1;
                                                        iqbVar2 = O0;
                                                        str4 = str2;
                                                        arrayList7 = arrayList20;
                                                    } else {
                                                        jfcVar6.from_id = new snc();
                                                        jfc jfcVar7 = thcVar.fwd_from;
                                                        bnc bncVar4 = jfcVar7.from_id;
                                                        fac facVar7 = z77Var3.k;
                                                        arrayList7 = arrayList20;
                                                        bnc bncVar5 = facVar7.peer_id;
                                                        iqbVar2 = O0;
                                                        str4 = str2;
                                                        bncVar4.channel_id = bncVar5.channel_id;
                                                        jfcVar7.flags |= 1;
                                                        if (facVar7.post && d1 > 0) {
                                                            bnc bncVar6 = facVar7.from_id;
                                                            if (bncVar6 != null) {
                                                                bncVar5 = bncVar6;
                                                            }
                                                            jfcVar7.from_id = bncVar5;
                                                        }
                                                        facVar = facVar7;
                                                    }
                                                    if (facVar.post_author == null && !z77Var3.c4() && d1 > 0 && z77Var3.k.post && (b2 = getMessagesController().b2(Long.valueOf(d1))) != null) {
                                                        thcVar.fwd_from.post_author = uv2.m(i20, b2.first_name, b2.last_name);
                                                        thcVar.fwd_from.flags |= 8;
                                                    }
                                                    thcVar.date = z77Var3.k.date;
                                                    thcVar.flags = 4;
                                                    if (j12 == e && (jfcVar = thcVar.fwd_from) != null) {
                                                        jfcVar.flags |= 16;
                                                        jfcVar.saved_from_msg_id = z77Var3.j1();
                                                        jfc jfcVar8 = thcVar.fwd_from;
                                                        fac facVar8 = z77Var3.k;
                                                        bncVar2 = facVar8.peer_id;
                                                        jfcVar8.saved_from_peer = bncVar2;
                                                        if (bncVar2.user_id == e) {
                                                            bncVar2.user_id = z77.E0(facVar8);
                                                        }
                                                    }
                                                }
                                                iqbVar2 = O0;
                                                str4 = str2;
                                                arrayList7 = arrayList20;
                                                if (j12 == e) {
                                                    jfcVar.flags |= 16;
                                                    jfcVar.saved_from_msg_id = z77Var3.j1();
                                                    jfc jfcVar82 = thcVar.fwd_from;
                                                    fac facVar82 = z77Var3.k;
                                                    bncVar2 = facVar82.peer_id;
                                                    jfcVar82.saved_from_peer = bncVar2;
                                                    if (bncVar2.user_id == e) {
                                                    }
                                                }
                                            }
                                        }
                                        i7 = i20;
                                        if (z77.z3(z77Var3.k)) {
                                        }
                                        iqbVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        if (j12 == e) {
                                        }
                                    } else {
                                        iqbVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        arrayList6 = arrayList19;
                                        bm6Var3 = bm6Var6;
                                    }
                                    if (z77Var3.p5() && (jfcVar2 = thcVar.fwd_from) != null && jfcVar2.from_id != null) {
                                        jfcVar2.from_id = (bnc) TLObject.deepCopy(z77Var3.k.peer_id, new u27((byte) 26));
                                        n = nth.n(z77Var3.k.from_id);
                                        if (n > 0) {
                                            thcVar.via_bot_id = n;
                                        }
                                    }
                                    HashMap<String, String> hashMap = new HashMap<>();
                                    thcVar.params = hashMap;
                                    hashMap.put("fwd_id", String.valueOf(z77Var3.j1()));
                                    thcVar.params.put("fwd_peer", String.valueOf(z77.E0(z77Var3.k)));
                                    if (!z77Var3.k.restriction_reason.isEmpty()) {
                                        thcVar.restriction_reason = z77Var3.k.restriction_reason;
                                        thcVar.flags |= TLObject.FLAG_22;
                                    }
                                    if (z7 && (z77Var3.k.media instanceof ogc)) {
                                        mfcVar = new vfc();
                                        thcVar.media = mfcVar;
                                    } else {
                                        mfcVar = z77Var3.k.media;
                                        if (mfcVar instanceof qgc) {
                                            thcVar.media = mfcVar;
                                        } else {
                                            qgc qgcVar = (qgc) mfcVar;
                                            qgc qgcVar2 = new qgc();
                                            qgcVar2.is_copy = i21;
                                            qgcVar2.width = qgcVar.width;
                                            qgcVar2.height = qgcVar.height;
                                            qgcVar2.payload = qgcVar.payload;
                                            qgcVar2.public_data = qgcVar.public_data;
                                            qgcVar2.public_data_hash = qgcVar.public_data_hash;
                                            qgcVar2.widget_id = qgcVar.widget_id;
                                            thcVar.media = qgcVar2;
                                            mfcVar = qgcVar2;
                                        }
                                    }
                                    fac facVar9 = z77Var3.k;
                                    thcVar.invert_media = facVar9.invert_media;
                                    if (mfcVar != null) {
                                        thcVar.flags |= 512;
                                    }
                                    j9 = facVar9.via_bot_id;
                                    if (j9 != 0) {
                                        thcVar.via_bot_id = j9;
                                        thcVar.flags |= 2048;
                                    }
                                    if (j6 != 0) {
                                        ghc ghcVar = new ghc();
                                        thcVar.replies = ghcVar;
                                        ghcVar.comments = true;
                                        ghcVar.channel_id = j6;
                                        ghcVar.flags |= 1;
                                        thcVar.flags |= TLObject.FLAG_23;
                                    }
                                    if (z2 || thcVar.media == null) {
                                        thcVar.message = z77Var3.k.message;
                                    }
                                    trcVar = z77Var3.k.rich_message;
                                    if (trcVar != null) {
                                        thcVar.flags2 |= TLObject.FLAG_13;
                                        thcVar.rich_message = trcVar;
                                    }
                                    if (thcVar.message == null) {
                                        thcVar.message = "";
                                    }
                                    thcVar.fwd_msg_id = z77Var3.j1();
                                    fac facVar10 = z77Var3.k;
                                    thcVar.attachPath = facVar10.attachPath;
                                    thcVar.entities = facVar10.entities;
                                    replyMarkup = facVar10.reply_markup;
                                    if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                        j8 = j6;
                                    } else {
                                        TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                                        TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup2 = new TLRPC.TL_replyInlineMarkup();
                                        thcVar.reply_markup = tL_replyInlineMarkup2;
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
                                                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) jvd.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                                                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow2 = keyboardInlineButtonRow;
                                                if (tL_inlineButtonTypeUrlAuth == null && !jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) && !jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) && !jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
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
                                            z77Var3.k.reply_markup = null;
                                            thcVar.flags &= -65;
                                        } else {
                                            thcVar.flags |= 64;
                                        }
                                    }
                                    if (!thcVar.entities.isEmpty()) {
                                        thcVar.flags |= 128;
                                    }
                                    if (thcVar.attachPath == null) {
                                        thcVar.attachPath = "";
                                    }
                                    int i30 = getUserConfig().i();
                                    thcVar.id = i30;
                                    thcVar.local_id = i30;
                                    thcVar.out = true;
                                    j10 = z77Var3.k.grouped_id;
                                    if (j10 != 0) {
                                        Long l2 = (Long) bm6Var4.f(j10);
                                        if (l2 == null) {
                                            l2 = Long.valueOf(Utilities.b.nextLong());
                                            bm6Var4.k(z77Var3.k.grouped_id, l2);
                                        }
                                        thcVar.grouped_id = l2.longValue();
                                        thcVar.flags |= 131072;
                                    }
                                    if (C1.channel_id == 0 && z10) {
                                        if (z11) {
                                            wnc wncVar = new wnc();
                                            thcVar.from_id = wncVar;
                                            wncVar.user_id = e;
                                        } else {
                                            thcVar.from_id = C1;
                                        }
                                        thcVar.post = true;
                                        iqbVar3 = iqbVar2;
                                    } else {
                                        iqbVar3 = iqbVar2;
                                        M2 = gd2.M(iqbVar3, getMessagesController().P0(-j12), true);
                                        if (M2 != e) {
                                            wnc wncVar2 = new wnc();
                                            thcVar.from_id = wncVar2;
                                            wncVar2.user_id = e;
                                            thcVar.flags |= 256;
                                        } else {
                                            thcVar.from_id = getMessagesController().C1(M2);
                                            str5 = str4;
                                            if (str4 != null) {
                                                thcVar.post_author = str5;
                                                thcVar.flags |= 65536;
                                            }
                                            j11 = thcVar.random_id;
                                            if (j11 == 0) {
                                                j11 = D();
                                                thcVar.random_id = j11;
                                            }
                                            ArrayList<Long> arrayList22 = arrayList6;
                                            arrayList22.add(Long.valueOf(j11));
                                            bm6 bm6Var7 = bm6Var3;
                                            bm6Var7.k(thcVar.random_id, thcVar);
                                            if (z77.q3(z77Var3.k)) {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(thcVar.fwd_msg_id));
                                                z15 = z22;
                                            } else {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(z77Var3.T0()));
                                                z15 = true;
                                            }
                                            thcVar.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                            h4c h4cVar2 = h4cVar;
                                            z16 = h4cVar2 instanceof j4c;
                                            if (z16 || !z10) {
                                                j7 = e;
                                                facVar2 = z77Var3.k;
                                                if ((facVar2.flags & 1024) != 0 && i == 0) {
                                                    thcVar.views = facVar2.views;
                                                    thcVar.flags |= 1024;
                                                }
                                                thcVar.unread = true;
                                            } else {
                                                j7 = e;
                                                if (i == 0) {
                                                    thcVar.views = 1;
                                                    thcVar.flags |= 1024;
                                                }
                                            }
                                            thcVar.dialog_id = j12;
                                            thcVar.peer_id = C1;
                                            if (!z77.f5(thcVar) || z77.w4(thcVar)) {
                                                if (z16 || z77.w0(z77Var3.k) == 0) {
                                                    thcVar.media_unread = true;
                                                } else {
                                                    thcVar.media_unread = z77Var3.k.media_unread;
                                                }
                                            }
                                            if (z77Var == null && ha7Var == null && (ihcVar = (facVar3 = z77Var3.k).reply_to) != null) {
                                                bncVar3 = ihcVar.reply_to_peer_id;
                                                if (bncVar3 != null || z77.L5(bncVar3, facVar3.peer_id)) {
                                                    ihcVar2 = z77Var3.k.reply_to;
                                                    if ((ihcVar2.flags & 16) != 0) {
                                                    }
                                                }
                                                thcVar.flags |= 8;
                                                thcVar.reply_to = z77Var3.k.reply_to;
                                            }
                                            i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                            if (i8 <= 0) {
                                                thcVar.flags2 |= 64;
                                                i9 = i8;
                                                thcVar.paid_message_stars = j2;
                                            } else {
                                                i9 = i8;
                                            }
                                            bnc bncVar7 = C1;
                                            if (j3 != 0) {
                                                thcVar.saved_peer_id = getMessagesController().C1(j3);
                                                thcVar.flags |= TLObject.FLAG_28;
                                            }
                                            if (ha7Var != null) {
                                                thcVar.suggested_post = ha7Var.c();
                                            }
                                            str3 = str5;
                                            i10 = i9;
                                            z77 z77Var4 = new z77(this.currentAccount, thcVar, true, true);
                                            z77Var4.r1 = i == 0;
                                            z77Var4.k.send_state = 1;
                                            z77Var4.Y1 = true;
                                            ArrayList arrayList23 = arrayList21;
                                            arrayList23.add(z77Var4);
                                            arrayList9 = arrayList18;
                                            arrayList9.add(thcVar);
                                            iqbVar = iqbVar3;
                                            bm6Var2 = bm6Var4;
                                            l0b.v(this.currentAccount, false).b(z77Var4);
                                            if (z77Var3.C != null) {
                                                int i31 = 0;
                                                while (i31 < arrayList.size()) {
                                                    arrayList10 = arrayList;
                                                    int i32 = i31;
                                                    if (((z77) arrayList10.get(i31)).j1() == z77Var3.C.j1()) {
                                                        fac facVar11 = z77Var4.k;
                                                        z77 z77Var5 = z77Var3.C;
                                                        facVar11.replyMessage = z77Var5.k;
                                                        z77Var4.C = z77Var5;
                                                        break;
                                                    }
                                                    i31 = i32 + 1;
                                                }
                                            }
                                            arrayList10 = arrayList;
                                            e0(thcVar, i == 0);
                                            if (n21.a) {
                                                StringBuilder sb = new StringBuilder("forward message user_id = ");
                                                sb.append(h4cVar2.user_id);
                                                sb.append(" chat_id = ");
                                                sb.append(h4cVar2.chat_id);
                                                sb.append(" channel_id = ");
                                                sb.append(h4cVar2.channel_id);
                                                sb.append(" access_hash = ");
                                                qp8.r(h4cVar2.access_hash, sb);
                                            }
                                            if (z77Var != null && ha7Var == null) {
                                                jhc jhcVar = new jhc();
                                                thcVar.reply_to = jhcVar;
                                                jhcVar.flags |= 16;
                                                jhcVar.reply_to_msg_id = z77Var.j1();
                                                if (z77Var.p) {
                                                    ihc ihcVar3 = thcVar.reply_to;
                                                    ihcVar3.forum_topic = true;
                                                    ihcVar3.flags |= 8;
                                                }
                                            }
                                            if (arrayList9.size() == 100) {
                                                i11 = i5;
                                                if (i11 != arrayList10.size() - 1 && (i11 == arrayList10.size() - 1 || z77.E0(((z77) arrayList10.get(i11 + 1)).k) == z77.E0(z77Var3.k))) {
                                                    arrayList4 = arrayList9;
                                                    arrayList3 = arrayList22;
                                                    arrayList2 = arrayList8;
                                                    bncVar = bncVar7;
                                                    bm6Var = bm6Var7;
                                                    i21 = 1;
                                                    h4cVar = h4cVar2;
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
                                            getNotificationCenter().k(ws7.r, new Object[0]);
                                            getUserConfig().u(false);
                                            c9eVar = new c9e();
                                            c9eVar.to_peer = h4cVar2;
                                            c9eVar.silent = z3 || zo6.y("silent_", j12, gg7.w1(this.currentAccount).c4, false);
                                            if (z77Var != null) {
                                                c9eVar.top_msg_id = z77Var.j1();
                                                c9eVar.flags |= 512;
                                            }
                                            if (i != 0) {
                                                c9eVar.schedule_date = i;
                                                int i33 = c9eVar.flags;
                                                c9eVar.flags = i33 | 1024;
                                                if (i2 != 0) {
                                                    c9eVar.schedule_repeat_period = i2;
                                                    c9eVar.flags = i33 | 16778240;
                                                }
                                            }
                                            if (z77Var3.k.peer_id instanceof snc) {
                                                arrayList11 = arrayList9;
                                                c9eVar.from_peer = new p4c();
                                            } else {
                                                arrayList11 = arrayList9;
                                                iqb O02 = getMessagesController().O0(Long.valueOf(z77Var3.k.peer_id.channel_id));
                                                j4c j4cVar = new j4c();
                                                c9eVar.from_peer = j4cVar;
                                                j4cVar.channel_id = z77Var3.k.peer_id.channel_id;
                                                if (O02 != null) {
                                                    j4cVar.access_hash = O02.access_hash;
                                                }
                                            }
                                            c9eVar.random_id = arrayList22;
                                            c9eVar.id = arrayList8;
                                            c9eVar.drop_author = z;
                                            c9eVar.drop_media_captions = z2;
                                            c9eVar.with_my_score = arrayList10.size() != 1 && ((z77) arrayList10.get(0)).k.with_my_score;
                                            c9eVar.from_ephemeral = z15;
                                            if (i3 >= 0) {
                                                c9eVar.flags |= TLObject.FLAG_20;
                                                c9eVar.video_timestamp = i3;
                                            }
                                            if (i10 > 0) {
                                                c9eVar.flags |= TLObject.FLAG_21;
                                                c9eVar.allow_paid_stars = c9eVar.id.size() * j2;
                                            }
                                            if (ha7Var != null) {
                                                c9eVar.suggested_post = ha7Var.c();
                                                if (z77Var != null) {
                                                    n5c n5cVar = new n5c();
                                                    c9eVar.reply_to = n5cVar;
                                                    n5cVar.reply_to_msg_id = z77Var.j1();
                                                }
                                            }
                                            a(c9eVar, j3);
                                            arrayList12 = new ArrayList(arrayList23);
                                            boolean z24 = z21;
                                            arrayList5 = arrayList23;
                                            h4cVar = h4cVar2;
                                            arrayList2 = arrayList8;
                                            ArrayList arrayList24 = arrayList11;
                                            i21 = 1;
                                            arrayList3 = arrayList22;
                                            bm6Var = bm6Var7;
                                            bncVar = bncVar7;
                                            arrayList4 = arrayList24;
                                            z14 = z24;
                                            ic7Var = new ic7(this, c9eVar, arrayList12, new gaa(i, j, bm6Var7, z77Var3, this, bncVar7, c9eVar, arrayList24, arrayList12, i != 2147483646, z24), (byte) 4);
                                            if (l0b.v(this.currentAccount, false).a(c9eVar, arrayList12, ic7Var)) {
                                                ic7Var.run();
                                            }
                                            if (i11 != arrayList.size() - 1) {
                                                arrayList5 = new ArrayList();
                                                arrayList4 = new ArrayList();
                                                arrayList19 = new ArrayList<>();
                                                arrayList20 = new ArrayList<>();
                                                bm6Var6 = new bm6();
                                                i4 = i11;
                                                z22 = z15;
                                                j12 = j;
                                                i22 = i4 + 1;
                                                arrayList13 = arrayList;
                                                bm6Var4 = bm6Var2;
                                                arrayList21 = arrayList5;
                                                C1 = bncVar;
                                                e = j7;
                                                z21 = z14;
                                                j6 = j8;
                                                O0 = iqbVar;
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
                                    j11 = thcVar.random_id;
                                    if (j11 == 0) {
                                    }
                                    ArrayList<Long> arrayList222 = arrayList6;
                                    arrayList222.add(Long.valueOf(j11));
                                    bm6 bm6Var72 = bm6Var3;
                                    bm6Var72.k(thcVar.random_id, thcVar);
                                    if (z77.q3(z77Var3.k)) {
                                    }
                                    thcVar.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                    h4c h4cVar22 = h4cVar;
                                    z16 = h4cVar22 instanceof j4c;
                                    if (z16) {
                                    }
                                    j7 = e;
                                    facVar2 = z77Var3.k;
                                    if ((facVar2.flags & 1024) != 0) {
                                        thcVar.views = facVar2.views;
                                        thcVar.flags |= 1024;
                                    }
                                    thcVar.unread = true;
                                    thcVar.dialog_id = j12;
                                    thcVar.peer_id = C1;
                                    if (!z77.f5(thcVar)) {
                                    }
                                    if (z16) {
                                    }
                                    thcVar.media_unread = true;
                                    if (z77Var == null) {
                                        bncVar3 = ihcVar.reply_to_peer_id;
                                        if (bncVar3 != null) {
                                        }
                                        ihcVar2 = z77Var3.k.reply_to;
                                        if ((ihcVar2.flags & 16) != 0) {
                                        }
                                    }
                                    i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                    if (i8 <= 0) {
                                    }
                                    bnc bncVar72 = C1;
                                    if (j3 != 0) {
                                    }
                                    if (ha7Var != null) {
                                    }
                                    str3 = str5;
                                    i10 = i9;
                                    z77 z77Var42 = new z77(this.currentAccount, thcVar, true, true);
                                    z77Var42.r1 = i == 0;
                                    z77Var42.k.send_state = 1;
                                    z77Var42.Y1 = true;
                                    ArrayList arrayList232 = arrayList21;
                                    arrayList232.add(z77Var42);
                                    arrayList9 = arrayList18;
                                    arrayList9.add(thcVar);
                                    iqbVar = iqbVar3;
                                    bm6Var2 = bm6Var4;
                                    l0b.v(this.currentAccount, false).b(z77Var42);
                                    if (z77Var3.C != null) {
                                    }
                                    arrayList10 = arrayList;
                                    e0(thcVar, i == 0);
                                    if (n21.a) {
                                    }
                                    if (z77Var != null) {
                                        jhc jhcVar2 = new jhc();
                                        thcVar.reply_to = jhcVar2;
                                        jhcVar2.flags |= 16;
                                        jhcVar2.reply_to_msg_id = z77Var.j1();
                                        if (z77Var.p) {
                                        }
                                    }
                                    if (arrayList9.size() == 100) {
                                    }
                                    getMessagesStorage().o1(0, i == 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                    getMessagesController().E5(i == 0 ? 1 : 0, j12, arrayList232);
                                    getNotificationCenter().k(ws7.r, new Object[0]);
                                    getUserConfig().u(false);
                                    c9eVar = new c9e();
                                    c9eVar.to_peer = h4cVar22;
                                    c9eVar.silent = z3 || zo6.y("silent_", j12, gg7.w1(this.currentAccount).c4, false);
                                    if (z77Var != null) {
                                    }
                                    if (i != 0) {
                                    }
                                    if (z77Var3.k.peer_id instanceof snc) {
                                    }
                                    c9eVar.random_id = arrayList222;
                                    c9eVar.id = arrayList8;
                                    c9eVar.drop_author = z;
                                    c9eVar.drop_media_captions = z2;
                                    c9eVar.with_my_score = arrayList10.size() != 1 && ((z77) arrayList10.get(0)).k.with_my_score;
                                    c9eVar.from_ephemeral = z15;
                                    if (i3 >= 0) {
                                    }
                                    if (i10 > 0) {
                                    }
                                    if (ha7Var != null) {
                                    }
                                    a(c9eVar, j3);
                                    arrayList12 = new ArrayList(arrayList232);
                                    boolean z242 = z21;
                                    arrayList5 = arrayList232;
                                    h4cVar = h4cVar22;
                                    arrayList2 = arrayList8;
                                    ArrayList arrayList242 = arrayList11;
                                    i21 = 1;
                                    arrayList3 = arrayList222;
                                    bm6Var = bm6Var72;
                                    bncVar = bncVar72;
                                    arrayList4 = arrayList242;
                                    z14 = z242;
                                    ic7Var = new ic7(this, c9eVar, arrayList12, new gaa(i, j, bm6Var72, z77Var3, this, bncVar72, c9eVar, arrayList242, arrayList12, i != 2147483646, z242), (byte) 4);
                                    if (l0b.v(this.currentAccount, false).a(c9eVar, arrayList12, ic7Var)) {
                                    }
                                    if (i11 != arrayList.size() - 1) {
                                    }
                                    j12 = j;
                                    i4 = i11;
                                    z22 = z15;
                                } else if (i23 == 0) {
                                    i14 = gd2.P(19, O0) ? 17 : 18;
                                    j7 = e;
                                    iqbVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i23 = i14;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    bncVar = C1;
                                    arrayList5 = arrayList21;
                                    bm6Var2 = bm6Var4;
                                    i22 = i4 + 1;
                                    arrayList13 = arrayList;
                                    bm6Var4 = bm6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = bncVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = iqbVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i20 = 0;
                                }
                                j7 = e;
                                iqbVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                bm6Var = bm6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                bncVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                bm6Var2 = bm6Var4;
                            }
                        } else {
                            if (i23 == 0) {
                                i15 = gd2.P(8, O0) ? 4 : i21;
                                j7 = e;
                                iqbVar = O0;
                                str3 = str2;
                                j8 = j6;
                                i23 = i15;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                bncVar = C1;
                                arrayList5 = arrayList21;
                                bm6Var2 = bm6Var4;
                                i22 = i4 + 1;
                                arrayList13 = arrayList;
                                bm6Var4 = bm6Var2;
                                arrayList21 = arrayList5;
                                C1 = bncVar;
                                e = j7;
                                z21 = z14;
                                j6 = j8;
                                O0 = iqbVar;
                                str2 = str3;
                                arrayList18 = arrayList4;
                                i20 = 0;
                            }
                            j7 = e;
                            iqbVar = O0;
                            str3 = str2;
                            arrayList2 = arrayList20;
                            j8 = j6;
                            bm6Var = bm6Var6;
                            i4 = i5;
                            z14 = z21;
                            arrayList4 = arrayList18;
                            bncVar = C1;
                            arrayList3 = arrayList19;
                            arrayList5 = arrayList21;
                            bm6Var2 = bm6Var4;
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
                thcVar = new thc();
                if (z) {
                }
                if (z77.E0(z77Var3.k) == e) {
                }
                arrayList6 = arrayList19;
                bm6Var3 = bm6Var6;
                i7 = i20;
                if (z77.z3(z77Var3.k)) {
                }
                iqbVar2 = O0;
                str4 = str2;
                arrayList7 = arrayList20;
                if (j12 == e) {
                }
                if (z77Var3.p5()) {
                    jfcVar2.from_id = (bnc) TLObject.deepCopy(z77Var3.k.peer_id, new u27((byte) 26));
                    n = nth.n(z77Var3.k.from_id);
                    if (n > 0) {
                    }
                }
                HashMap<String, String> hashMap2 = new HashMap<>();
                thcVar.params = hashMap2;
                hashMap2.put("fwd_id", String.valueOf(z77Var3.j1()));
                thcVar.params.put("fwd_peer", String.valueOf(z77.E0(z77Var3.k)));
                if (!z77Var3.k.restriction_reason.isEmpty()) {
                }
                if (z7) {
                }
                mfcVar = z77Var3.k.media;
                if (mfcVar instanceof qgc) {
                }
                fac facVar92 = z77Var3.k;
                thcVar.invert_media = facVar92.invert_media;
                if (mfcVar != null) {
                }
                j9 = facVar92.via_bot_id;
                if (j9 != 0) {
                }
                if (j6 != 0) {
                }
                if (z2) {
                }
                thcVar.message = z77Var3.k.message;
                trcVar = z77Var3.k.rich_message;
                if (trcVar != null) {
                }
                if (thcVar.message == null) {
                }
                thcVar.fwd_msg_id = z77Var3.j1();
                fac facVar102 = z77Var3.k;
                thcVar.attachPath = facVar102.attachPath;
                thcVar.entities = facVar102.entities;
                replyMarkup = facVar102.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                if (!thcVar.entities.isEmpty()) {
                }
                if (thcVar.attachPath == null) {
                }
                int i302 = getUserConfig().i();
                thcVar.id = i302;
                thcVar.local_id = i302;
                thcVar.out = true;
                j10 = z77Var3.k.grouped_id;
                if (j10 != 0) {
                }
                if (C1.channel_id == 0) {
                }
                iqbVar3 = iqbVar2;
                M2 = gd2.M(iqbVar3, getMessagesController().P0(-j12), true);
                if (M2 != e) {
                }
            }
            arrayList19 = arrayList3;
            bm6Var6 = bm6Var;
            arrayList20 = arrayList2;
            i22 = i4 + 1;
            arrayList13 = arrayList;
            bm6Var4 = bm6Var2;
            arrayList21 = arrayList5;
            C1 = bncVar;
            e = j7;
            z21 = z14;
            j6 = j8;
            O0 = iqbVar;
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
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x270f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:1521:0x270f */
    public final void q0(fba r106) {
        /*
            Method dump skipped, instructions count: 11482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hba.q0(fba):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(z77 z77Var, ArrayList arrayList, p99 p99Var, boolean z, boolean z2, e eVar, qq1 qq1Var) {
        uqc uqcVar;
        if (z77Var == null || eVar == null) {
            return;
        }
        zee zeeVar = new zee();
        zeeVar.reaction = new ArrayList<>();
        fac facVar = z77Var.k;
        if (!facVar.isThreadMessage || facVar.fwd_from == null) {
            zeeVar.peer = getMessagesController().n1(z77.E0(z77Var.k));
            zeeVar.msg_id = z77Var.j1();
        } else {
            zeeVar.peer = getMessagesController().n1(z77Var.d1());
            zeeVar.msg_id = z77Var.k.fwd_from.saved_from_msg_id;
        }
        zeeVar.add_to_recent = z2;
        if (z2 && p99Var != null) {
            ArrayList arrayList2 = cw6.e0(this.currentAccount).I1;
            if (p99Var.f != null) {
                vqc vqcVar = new vqc();
                vqcVar.emoticon = p99Var.f;
                uqcVar = vqcVar;
            } else {
                uqc uqcVar2 = new uqc();
                uqcVar2.document_id = p99Var.g;
                uqcVar = uqcVar2;
            }
            arrayList2.add(0, uqcVar);
        }
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                p99 p99Var2 = (p99) arrayList.get(i);
                if (p99Var2.g != 0) {
                    uqc uqcVar3 = new uqc();
                    uqcVar3.document_id = p99Var2.g;
                    zeeVar.reaction.add(uqcVar3);
                    zeeVar.flags |= 1;
                } else if (p99Var2.f != null) {
                    vqc vqcVar2 = new vqc();
                    vqcVar2.emoticon = p99Var2.f;
                    zeeVar.reaction.add(vqcVar2);
                    zeeVar.flags |= 1;
                }
            }
        }
        if (z) {
            zeeVar.flags |= 2;
            zeeVar.big = true;
        }
        getConnectionsManager().sendRequest(zeeVar, new pa7(this, qq1Var, (byte) 23));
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
    /* JADX WARN: Type inference failed for: r7v13, types: [org.telegram.tgnet.TLMethod, y8e] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [k7e, org.telegram.tgnet.TLMethod] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(z77 z77Var, woc wocVar, TLRPC.TL_photo tL_photo, bmf bmfVar, TLRPC.TL_document tL_document, String str, TLRPC.PhotoSize photoSize, HashMap hashMap, boolean z, boolean z2, Object obj) {
        Object obj2;
        boolean z3;
        char c;
        Object obj3;
        HashMap hashMap2;
        bmf bmfVar2;
        char c2;
        TLRPC.TL_document tL_document2;
        String str2;
        bmf bmfVar3;
        String str3;
        char c3;
        char c4;
        long j;
        HashMap hashMap3;
        v2c v2cVar;
        boolean z4;
        v2c v2cVar2;
        waa waaVar;
        v2c v2cVar3;
        boolean z5;
        bmf bmfVar4;
        v2c v2cVar4;
        boolean z6;
        boolean z7;
        boolean z8;
        v2c v2cVar5;
        String str4;
        v2c v2cVar6;
        String str5;
        boolean z9;
        y8e y8eVar;
        TLMethod tLMethod;
        v2c v2cVar7;
        boolean z10;
        fyb fybVar;
        char c5;
        TLRPC.EncryptedChat c1;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        TLRPC.TL_document tL_document3 = tL_document;
        String str6 = str;
        if (z77Var == null) {
            return;
        }
        HashMap hashMap4 = hashMap == null ? new HashMap() : hashMap;
        fac facVar = z77Var.k;
        z77Var.q1 = false;
        try {
            long D0 = z77Var.D0();
            boolean z11 = !nth.B(D0) || ((c1 = getMessagesController().c1(Integer.valueOf(nth.h(D0)))) != null && pm.Z0(c1.layer) >= 101);
            if (z) {
                mfc mfcVar = z77Var.k.media;
                if ((mfcVar instanceof ogc) || mfcVar == null || (mfcVar instanceof vfc)) {
                    bmfVar2 = bmfVar;
                    c5 = 1;
                } else if (mfcVar instanceof fgc) {
                    tL_photo2 = (TLRPC.TL_photo) mfcVar.photo;
                    bmfVar2 = bmfVar;
                    c5 = 2;
                } else if (mfcVar instanceof rfc) {
                    tL_document3 = (TLRPC.TL_document) mfcVar.document;
                    c5 = (z77.Y4(tL_document3) || bmfVar != null) ? (char) 3 : (char) 7;
                    bmfVar2 = z77Var.r0;
                } else {
                    bmfVar2 = bmfVar;
                    c5 = mfcVar instanceof kgc ? '\n' : (char) 65535;
                }
                hashMap2 = facVar.params;
                obj3 = (obj == null && hashMap2 != null && hashMap2.containsKey("parentObject")) ? hashMap2.get("parentObject") : obj;
                z77Var.y1 = facVar.message;
                z77Var.z1 = facVar.entities;
                obj2 = "originalPath";
                z3 = z11;
                c = c5;
                str6 = facVar.attachPath;
            } else {
                mfc mfcVar2 = facVar.media;
                z77Var.D1 = mfcVar2;
                z77Var.C1 = facVar.message;
                z77Var.F1 = facVar.entities;
                z77Var.G1 = facVar.attachPath;
                if (mfcVar2 == null) {
                    new vfc();
                }
                SerializedData serializedData = new SerializedData(true);
                A0(facVar, serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.length());
                A0(facVar, serializedData2);
                hashMap4.put("prevMedia", Base64.encodeToString(serializedData2.toByteArray(), 0));
                serializedData2.cleanup();
                if (wocVar != null) {
                    hgc hgcVar = (hgc) facVar.media;
                    xoc xocVar = new xoc();
                    obj2 = "originalPath";
                    xocVar.text = wocVar.text;
                    xocVar.option = wocVar.option;
                    int size = hgcVar.poll.answers.size();
                    hgcVar.poll.answers.add(xocVar);
                    z77Var.E1 = tL_document3;
                    if (tL_photo2 != null) {
                        fgc fgcVar = new fgc();
                        xocVar.media = fgcVar;
                        fgcVar.flags |= 3;
                        fgcVar.photo = tL_photo2;
                        fgcVar.spoiler = z2;
                        if (str6 == null || str6.length() <= 0 || !str6.startsWith("http")) {
                            ArrayList<TLRPC.PhotoSize> arrayList = tL_photo2.sizes;
                            TLRPC.FileLocation fileLocation = arrayList.get(arrayList.size() - 1).location;
                            le4.I(this.currentAccount);
                            facVar.attachPath = le4.N(fileLocation, true).toString();
                            le4.I(this.currentAccount);
                            sm8.j(facVar, le4.N(fileLocation, true).toString(), size);
                        } else {
                            facVar.attachPath = str6;
                            sm8.j(facVar, str6, size);
                        }
                        z3 = z11;
                        c2 = 2;
                    } else if (tL_document3 != null) {
                        rfc rfcVar = new rfc();
                        xocVar.media = rfcVar;
                        z3 = z11;
                        rfcVar.flags |= 3;
                        rfcVar.document = tL_document3;
                        rfcVar.spoiler = z2;
                        c2 = (z77.Y4(tL_document3) || bmfVar != null) ? (char) 3 : (char) 7;
                        if (bmfVar != null) {
                            hashMap4.put("ve", bmfVar.a());
                        }
                        facVar.attachPath = str6;
                        sm8.j(facVar, str6, size);
                        if (photoSize instanceof pq5) {
                            mfc mfcVar3 = xocVar.media;
                            mfcVar3.flags |= 512;
                            mfcVar3.video_cover = ((pq5) photoSize).a;
                        } else if (photoSize != null) {
                            TLRPC.TL_photo tL_photo3 = new TLRPC.TL_photo();
                            tL_photo3.date = getConnectionsManager().getCurrentTime();
                            tL_photo3.sizes.add(photoSize);
                            tL_photo3.file_reference = new byte[0];
                            mfc mfcVar4 = xocVar.media;
                            mfcVar4.video_cover = tL_photo3;
                            mfcVar4.flags |= 512;
                        }
                    } else {
                        z3 = z11;
                        c2 = wocVar.input_media != null ? (char) 11 : (char) 1;
                    }
                    c = c2;
                } else {
                    obj2 = "originalPath";
                    z3 = z11;
                    if (tL_photo2 != null) {
                        fgc fgcVar2 = new fgc();
                        facVar.media = fgcVar2;
                        fgcVar2.flags |= 3;
                        fgcVar2.photo = tL_photo2;
                        fgcVar2.spoiler = z2;
                        if (str6 == null || str6.length() <= 0 || !str6.startsWith("http")) {
                            ArrayList<TLRPC.PhotoSize> arrayList2 = tL_photo2.sizes;
                            TLRPC.FileLocation fileLocation2 = arrayList2.get(arrayList2.size() - 1).location;
                            le4.I(this.currentAccount);
                            facVar.attachPath = le4.N(fileLocation2, true).toString();
                        } else {
                            facVar.attachPath = str6;
                        }
                        c = 2;
                    } else if (tL_document3 != null) {
                        rfc rfcVar2 = new rfc();
                        facVar.media = rfcVar2;
                        rfcVar2.flags |= 3;
                        rfcVar2.document = tL_document3;
                        rfcVar2.spoiler = z2;
                        c = (z77.Y4(tL_document3) || bmfVar != null) ? (char) 3 : (char) 7;
                        if (bmfVar != null) {
                            hashMap4.put("ve", bmfVar.a());
                        }
                        facVar.attachPath = str6;
                        if (photoSize instanceof pq5) {
                            mfc mfcVar5 = facVar.media;
                            mfcVar5.flags |= 512;
                            mfcVar5.video_cover = ((pq5) photoSize).a;
                        } else if (photoSize != null) {
                            TLRPC.TL_photo tL_photo4 = new TLRPC.TL_photo();
                            tL_photo4.date = getConnectionsManager().getCurrentTime();
                            tL_photo4.sizes.add(photoSize);
                            tL_photo4.file_reference = new byte[0];
                            mfc mfcVar6 = facVar.media;
                            mfcVar6.video_cover = tL_photo4;
                            mfcVar6.flags |= 512;
                        }
                    } else {
                        c = z77Var.k.media instanceof kgc ? '\n' : (char) 1;
                    }
                }
                facVar.params = hashMap4;
                facVar.send_state = 3;
                facVar.errorNewPriceStars = 0L;
                facVar.errorAllowedPriceStars = 0L;
                obj3 = obj;
                hashMap2 = hashMap4;
                bmfVar2 = bmfVar;
            }
            String str7 = facVar.attachPath;
            if (str7 == null) {
                str7 = "";
                facVar.attachPath = "";
            }
            facVar.local_id = 0;
            int i = z77Var.D;
            bmf bmfVar5 = bmfVar2;
            if ((i == 3 || bmfVar5 != null || i == 2) && !TextUtils.isEmpty(str7)) {
                z77Var.y0 = true;
            }
            bmf bmfVar6 = z77Var.r0;
            if (bmfVar6 == null || bmfVar5 != null) {
                bmfVar6 = bmfVar5;
            }
            if (z) {
                tL_document2 = tL_document3;
                str2 = str6;
                bmfVar3 = bmfVar6;
            } else {
                CharSequence charSequence = z77Var.y1;
                if (charSequence != null) {
                    String str8 = facVar.message;
                    String charSequence2 = charSequence.toString();
                    facVar.message = charSequence2;
                    z77Var.z = null;
                    ArrayList<fec> arrayList3 = z77Var.z1;
                    bmfVar3 = bmfVar6;
                    if (c == 1) {
                        if (arrayList3 != null) {
                            facVar.entities = arrayList3;
                            facVar.flags |= 128;
                        } else if (!TextUtils.equals(str8, charSequence2)) {
                            facVar.flags &= -129;
                        }
                        fac facVar2 = z77Var.k;
                        if (facVar2 != null && (facVar2.media instanceof egc)) {
                            z77Var.l0();
                        }
                        tL_document2 = tL_document3;
                    } else {
                        if (arrayList3 != null) {
                            facVar.entities = arrayList3;
                            facVar.flags |= 128;
                            tL_document2 = tL_document3;
                            z10 = z3;
                        } else {
                            tL_document2 = tL_document3;
                            z10 = z3;
                            ArrayList<fec> Z = getMediaDataController().Z(new CharSequence[]{z77Var.y1}, z10, true);
                            if (Z != null && !Z.isEmpty()) {
                                facVar.entities = Z;
                                facVar.flags |= 128;
                            } else if (!TextUtils.equals(str8, facVar.message)) {
                                facVar.flags &= -129;
                            }
                        }
                        z77Var.l0();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(facVar);
                        getMessagesStorage().o1(0, z77Var.r1 ? 1 : 0, 0L, arrayList4, false);
                        r5f r5fVar = getMessagesController().m4;
                        z3 = z10;
                        str2 = str6;
                        fybVar = (fyb) r5fVar.e.f(r5f.q(facVar.id, -facVar.dialog_id));
                        if (fybVar != null) {
                            fybVar.topMessage = facVar;
                            r5fVar.z(-facVar.dialog_id, true);
                        }
                        z77Var.D = -1;
                        z77Var.b6();
                        if (c == 1) {
                            mfc mfcVar7 = z77Var.k.media;
                            if ((mfcVar7 instanceof fgc) || (mfcVar7 instanceof rfc)) {
                                z77Var.l0();
                            } else {
                                z77Var.S1 = false;
                                z77Var.J();
                            }
                        }
                        z77Var.Q(wocVar == null);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(z77Var);
                        getNotificationCenter().k(ws7.o0, Long.valueOf(D0), arrayList5);
                    }
                } else {
                    tL_document2 = tL_document3;
                    bmfVar3 = bmfVar6;
                }
                z10 = z3;
                ArrayList arrayList42 = new ArrayList();
                arrayList42.add(facVar);
                getMessagesStorage().o1(0, z77Var.r1 ? 1 : 0, 0L, arrayList42, false);
                r5f r5fVar2 = getMessagesController().m4;
                z3 = z10;
                str2 = str6;
                fybVar = (fyb) r5fVar2.e.f(r5f.q(facVar.id, -facVar.dialog_id));
                if (fybVar != null) {
                }
                z77Var.D = -1;
                z77Var.b6();
                if (c == 1) {
                }
                z77Var.Q(wocVar == null);
                ArrayList arrayList52 = new ArrayList();
                arrayList52.add(z77Var);
                getNotificationCenter().k(ws7.o0, Long.valueOf(D0), arrayList52);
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
                                v2c o3cVar = new o3c();
                                o3cVar.spoiler = z2;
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
                                        o3cVar.stickers.add(c1c.a(serializedData3, serializedData3.readInt32(z12), z12));
                                        i2++;
                                        readInt32 = readInt32;
                                        c6 = c4;
                                        z12 = false;
                                    }
                                    o3cVar.flags |= 1;
                                    serializedData3.cleanup();
                                }
                                if (tL_photo2.access_hash == 0) {
                                    v2cVar6 = o3cVar;
                                    z5 = true;
                                } else {
                                    f3c f3cVar = new f3c();
                                    x4c x4cVar = new x4c((byte) 0);
                                    f3cVar.id = x4cVar;
                                    x4cVar.id = tL_photo2.id;
                                    x4cVar.access_hash = tL_photo2.access_hash;
                                    byte[] bArr = tL_photo2.file_reference;
                                    x4cVar.file_reference = bArr;
                                    if (bArr == null) {
                                        x4cVar.file_reference = new byte[0];
                                    }
                                    f3cVar.spoiler = z2;
                                    v2cVar6 = f3cVar;
                                    z5 = false;
                                }
                                j = D0;
                                waa waaVar2 = new waa(this, j);
                                waaVar2.e = (byte) 0;
                                waaVar2.m = z77Var;
                                waaVar2.f = str3;
                                waaVar2.K = obj3;
                                waaVar2.t = o3cVar;
                                waaVar2.p = z5;
                                if (str2 != null && str2.length() > 0) {
                                    String str9 = str2;
                                    if (str9.startsWith("http")) {
                                        waaVar2.l = str9;
                                        v2cVar3 = v2cVar6;
                                        waaVar = waaVar2;
                                        hashMap3 = hashMap2;
                                    }
                                }
                                waaVar2.g = tL_photo2.sizes.get(r10.size() - 1);
                                waaVar2.h = tL_photo2;
                                v2cVar3 = v2cVar6;
                                waaVar = waaVar2;
                                hashMap3 = hashMap2;
                            } else {
                                c4 = '\b';
                                j = D0;
                                if (c == 3) {
                                    v2c n3cVar = new n3c();
                                    n3cVar.spoiler = z2;
                                    if (hashMap2 != null && (str4 = (String) hashMap2.get("masks")) != null) {
                                        SerializedData serializedData4 = new SerializedData(Utilities.w(str4));
                                        boolean z13 = false;
                                        int readInt322 = serializedData4.readInt32(false);
                                        int i3 = 0;
                                        while (i3 < readInt322) {
                                            n3cVar.stickers.add(c1c.a(serializedData4, serializedData4.readInt32(z13), z13));
                                            i3++;
                                            readInt322 = readInt322;
                                            z13 = false;
                                        }
                                        n3cVar.flags |= 1;
                                        serializedData4.cleanup();
                                    }
                                    TLRPC.TL_document tL_document4 = tL_document2;
                                    n3cVar.mime_type = tL_document4.mime_type;
                                    n3cVar.attributes = tL_document4.attributes;
                                    if (z77Var.E3()) {
                                        bmfVar4 = bmfVar3;
                                    } else {
                                        if (bmfVar3 != null) {
                                            bmfVar4 = bmfVar3;
                                        } else {
                                            bmfVar4 = bmfVar3;
                                        }
                                        n3cVar.nosound_video = true;
                                        boolean z14 = n21.a;
                                        qe4.b("nosound_video = true");
                                    }
                                    hashMap3 = hashMap2;
                                    if (tL_document4.access_hash == 0) {
                                        v2cVar4 = n3cVar;
                                        z6 = true;
                                    } else {
                                        y2c y2cVar = new y2c();
                                        d1c d1cVar = new d1c((byte) 0);
                                        y2cVar.id = d1cVar;
                                        d1cVar.id = tL_document4.id;
                                        d1cVar.access_hash = tL_document4.access_hash;
                                        byte[] bArr2 = tL_document4.file_reference;
                                        d1cVar.file_reference = bArr2;
                                        if (bArr2 == null) {
                                            d1cVar.file_reference = new byte[0];
                                        }
                                        y2cVar.spoiler = z2;
                                        v2cVar4 = y2cVar;
                                        z6 = false;
                                    }
                                    waaVar = new waa(this, j);
                                    waaVar.e = (byte) 1;
                                    waaVar.m = z77Var;
                                    waaVar.f = str3;
                                    waaVar.K = obj3;
                                    waaVar.t = n3cVar;
                                    if (!tL_document4.thumbs.isEmpty()) {
                                        TLRPC.PhotoSize photoSize2 = tL_document4.thumbs.get(0);
                                        if (!(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                                            waaVar.g = photoSize2;
                                            waaVar.h = tL_document4;
                                        }
                                    }
                                    waaVar.o = bmfVar4;
                                    if (photoSize instanceof pq5) {
                                        n3cVar.video_cover = ((pq5) photoSize).b;
                                        n3cVar.flags |= 64;
                                    } else if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                                        waaVar.i = photoSize;
                                        z7 = true;
                                        waaVar.p = z6;
                                        waaVar.q = z7;
                                        z5 = z6;
                                        z8 = z7;
                                        v2cVar5 = v2cVar4;
                                        z9 = v2cVar5 instanceof a3c;
                                        v2c v2cVar8 = v2cVar5;
                                        if (z9) {
                                            int i4 = z77Var.D;
                                            if (i4 != 0) {
                                                v2cVar8 = v2cVar5;
                                            }
                                            v2cVar8 = null;
                                        }
                                        if (wocVar == null) {
                                            tLMethod = new k7e();
                                            wocVar.input_media = v2cVar8;
                                            tLMethod.answer = wocVar;
                                            tLMethod.msg_id = z77Var.j1();
                                            tLMethod.peer = getMessagesController().n1(j);
                                            if (waaVar != null) {
                                                waaVar.c = tLMethod;
                                            }
                                        } else {
                                            if (z77Var.p3()) {
                                                TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
                                                tL_editMessage.id = z77.T(z77Var.j1());
                                                tL_editMessage.receiver_id = new y7c();
                                                tL_editMessage.welcome = true;
                                                y8eVar = tL_editMessage;
                                            } else {
                                                y8e y8eVar2 = new y8e();
                                                y8eVar2.id = z77Var.j1();
                                                y8eVar = y8eVar2;
                                            }
                                            tLMethod = y8eVar;
                                            tLMethod.peer = getMessagesController().n1(j);
                                            fac facVar3 = z77Var.k;
                                            tLMethod.invert_media = facVar3.invert_media;
                                            if (v2cVar8 != null) {
                                                tLMethod.media = v2cVar8;
                                            } else if (!z77Var.A1) {
                                                tLMethod.no_webpage = true;
                                            }
                                            if (z77Var.r1) {
                                                tLMethod.schedule_date = facVar3.date;
                                                int i5 = tLMethod.flags;
                                                tLMethod.flags = 32768 | i5;
                                                int i6 = facVar3.schedule_repeat_period;
                                                if (i6 != 0) {
                                                    tLMethod.schedule_repeat_period = i6;
                                                    tLMethod.flags = i5 | 294912;
                                                }
                                            }
                                            if ((facVar3.flags & TLObject.FLAG_30) != 0) {
                                                tLMethod.quick_reply_shortcut_id = facVar3.quick_reply_shortcut_id;
                                                tLMethod.flags |= 131072;
                                            }
                                            CharSequence charSequence3 = z77Var.y1;
                                            if (charSequence3 != null) {
                                                tLMethod.message = charSequence3.toString();
                                                tLMethod.no_webpage = !z77Var.A1;
                                                ArrayList<fec> arrayList6 = z77Var.z1;
                                                if (arrayList6 != null) {
                                                    tLMethod.entities = arrayList6;
                                                    tLMethod.flags |= 8;
                                                } else {
                                                    ArrayList<fec> Z2 = getMediaDataController().Z(new CharSequence[]{z77Var.y1}, z3, true);
                                                    if (Z2 != null && !Z2.isEmpty()) {
                                                        tLMethod.entities = Z2;
                                                        tLMethod.flags |= 8;
                                                    }
                                                }
                                                z77Var.y1 = null;
                                                z77Var.z1 = null;
                                            }
                                            if (waaVar != null) {
                                                waaVar.c = tLMethod;
                                            }
                                        }
                                        if (c != 1 || c == 11) {
                                            M(tLMethod, z77Var, null, waaVar, obj3, hashMap3, z77Var.r1);
                                            return;
                                        }
                                        if (c == 2) {
                                            if (z5 || z8) {
                                                K(waaVar);
                                                return;
                                            } else {
                                                N(tLMethod, z77Var, str3, null, true, waaVar, obj3, hashMap3, z77Var.r1);
                                                return;
                                            }
                                        }
                                        HashMap hashMap5 = hashMap3;
                                        if (c == 3) {
                                            if (z5 || z8) {
                                                K(waaVar);
                                                return;
                                            } else {
                                                M(tLMethod, z77Var, str3, waaVar, obj3, hashMap5, z77Var.r1);
                                                return;
                                            }
                                        }
                                        if (c == 6) {
                                            M(tLMethod, z77Var, str3, waaVar, obj3, hashMap5, z77Var.r1);
                                            return;
                                        }
                                        if (c == 7) {
                                            if (z5 || z8) {
                                                K(waaVar);
                                                return;
                                            } else {
                                                M(tLMethod, z77Var, str3, waaVar, obj3, hashMap5, z77Var.r1);
                                                return;
                                            }
                                        }
                                        if (c != c4) {
                                            if (c == '\n') {
                                                M(tLMethod, z77Var, str3, waaVar, obj3, hashMap5, z77Var.r1);
                                                return;
                                            }
                                            return;
                                        } else if (z5 || z8) {
                                            K(waaVar);
                                            return;
                                        } else {
                                            M(tLMethod, z77Var, str3, waaVar, obj3, hashMap5, z77Var.r1);
                                            return;
                                        }
                                    }
                                    z7 = false;
                                    waaVar.p = z6;
                                    waaVar.q = z7;
                                    z5 = z6;
                                    z8 = z7;
                                    v2cVar5 = v2cVar4;
                                    z9 = v2cVar5 instanceof a3c;
                                    v2c v2cVar82 = v2cVar5;
                                    if (z9) {
                                    }
                                    if (wocVar == null) {
                                    }
                                    if (c != 1) {
                                    }
                                    M(tLMethod, z77Var, null, waaVar, obj3, hashMap3, z77Var.r1);
                                    return;
                                }
                                bmf bmfVar7 = bmfVar3;
                                TLRPC.TL_document tL_document5 = tL_document2;
                                hashMap3 = hashMap2;
                                if (c == 7) {
                                    v2c n3cVar2 = new n3c();
                                    n3cVar2.mime_type = tL_document5.mime_type;
                                    n3cVar2.attributes = tL_document5.attributes;
                                    n3cVar2.spoiler = z2;
                                    if (tL_document5.access_hash == 0) {
                                        v2cVar2 = n3cVar2;
                                        z4 = true;
                                    } else {
                                        y2c y2cVar2 = new y2c();
                                        d1c d1cVar2 = new d1c((byte) 0);
                                        y2cVar2.id = d1cVar2;
                                        d1cVar2.id = tL_document5.id;
                                        d1cVar2.access_hash = tL_document5.access_hash;
                                        byte[] bArr3 = tL_document5.file_reference;
                                        d1cVar2.file_reference = bArr3;
                                        if (bArr3 == null) {
                                            d1cVar2.file_reference = new byte[0];
                                        }
                                        y2cVar2.spoiler = z2;
                                        z4 = false;
                                        v2cVar2 = y2cVar2;
                                    }
                                    waaVar = new waa(this, j);
                                    waaVar.f = str3;
                                    waaVar.e = (byte) 2;
                                    waaVar.m = z77Var;
                                    if (!tL_document5.thumbs.isEmpty() && (bmfVar7 == null || !bmfVar7.O)) {
                                        TLRPC.PhotoSize photoSize3 = tL_document5.thumbs.get(0);
                                        if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize)) {
                                            waaVar.g = photoSize3;
                                            waaVar.h = tL_document5;
                                        }
                                    }
                                    waaVar.K = obj3;
                                    waaVar.t = n3cVar2;
                                    waaVar.p = z4;
                                    v2cVar3 = v2cVar2;
                                    z5 = z4;
                                } else if (c == '\n') {
                                    mfc s1 = z77.s1(z77Var.k);
                                    if (s1 instanceof kgc) {
                                        m3c m3cVar = new m3c();
                                        m3cVar.todo = ((kgc) s1).todo;
                                        v2cVar = m3cVar;
                                        z5 = false;
                                        z8 = false;
                                        waaVar = null;
                                        v2cVar5 = v2cVar;
                                        z9 = v2cVar5 instanceof a3c;
                                        v2c v2cVar822 = v2cVar5;
                                        if (z9) {
                                        }
                                        if (wocVar == null) {
                                        }
                                        if (c != 1) {
                                        }
                                        M(tLMethod, z77Var, null, waaVar, obj3, hashMap3, z77Var.r1);
                                        return;
                                    }
                                }
                            }
                            z8 = false;
                            v2cVar5 = v2cVar3;
                            z9 = v2cVar5 instanceof a3c;
                            v2c v2cVar8222 = v2cVar5;
                            if (z9) {
                            }
                            if (wocVar == null) {
                            }
                            if (c != 1) {
                            }
                            M(tLMethod, z77Var, null, waaVar, obj3, hashMap3, z77Var.r1);
                            return;
                        }
                        mfc mfcVar8 = facVar.media;
                        if ((mfcVar8 == null || (mfcVar8 instanceof vfc) || (mfcVar8.webpage instanceof fdd)) && !z77Var.A1) {
                            v2cVar7 = new a3c();
                        } else if (mfcVar8 == null || mfcVar8.webpage == null) {
                            c4 = '\b';
                            hashMap3 = hashMap2;
                            j = D0;
                        } else {
                            p3c p3cVar = new p3c();
                            mfc mfcVar9 = facVar.media;
                            p3cVar.url = mfcVar9.webpage.url;
                            p3cVar.force_small_media = mfcVar9.force_small_media;
                            p3cVar.force_large_media = mfcVar9.force_large_media;
                            v2cVar7 = p3cVar;
                        }
                        v2cVar = null;
                        z5 = false;
                        z8 = false;
                        waaVar = null;
                        v2cVar5 = v2cVar;
                        z9 = v2cVar5 instanceof a3c;
                        v2c v2cVar82222 = v2cVar5;
                        if (z9) {
                        }
                        if (wocVar == null) {
                        }
                        if (c != 1) {
                        }
                        M(tLMethod, z77Var, null, waaVar, obj3, hashMap3, z77Var.r1);
                        return;
                    }
                    v2cVar7 = wocVar.input_media;
                    c4 = '\b';
                    hashMap3 = hashMap2;
                    j = D0;
                    v2cVar = v2cVar7;
                    z5 = false;
                    z8 = false;
                    waaVar = null;
                    v2cVar5 = v2cVar;
                    z9 = v2cVar5 instanceof a3c;
                    v2c v2cVar822222 = v2cVar5;
                    if (z9) {
                    }
                    if (wocVar == null) {
                    }
                    if (c != 1) {
                    }
                    M(tLMethod, z77Var, null, waaVar, obj3, hashMap3, z77Var.r1);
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
            qe4.f(e);
            k0(z77Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(waa waaVar, boolean z) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2 = waaVar.x;
        long j = waaVar.a;
        if (arrayList2.isEmpty()) {
            waaVar.c();
            return;
        }
        String str = "group_" + waaVar.F;
        int i2 = 1;
        if (waaVar.G != ((z77) c50.g(1, waaVar.x)).j1()) {
            if (!z) {
                boolean z2 = n21.a;
                qe4.b("final message not added");
                return;
            } else {
                boolean z3 = n21.a;
                qe4.b("final message not added, add");
                d0(str, waaVar);
                return;
            }
        }
        if (z) {
            this.a.remove(str);
            z77 z77Var = waaVar.m;
            if (z77Var != null && z77.r5(z77Var.k)) {
                i2 = 9;
            } else if (!waaVar.H) {
                z77 z77Var2 = waaVar.m;
                if ((z77Var2 == null || !z77.o4(z77Var2.k)) && ((arrayList = waaVar.x) == null || arrayList.isEmpty() || !z77.o4(((z77) waaVar.x.get(0)).k))) {
                    i = 0;
                    if (!waaVar.I || waaVar.J) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((z77) waaVar.x.get(0));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((fac) waaVar.z.get(0));
                        getMessagesStorage().p1(arrayList4, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, arrayList3);
                    } else {
                        getMessagesStorage().p1(waaVar.z, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, waaVar.x);
                    }
                    if (!waaVar.H) {
                        getNotificationCenter().k(ws7.r, new Object[0]);
                    }
                    boolean z4 = n21.a;
                    qe4.b("add message");
                } else {
                    i2 = 5;
                }
            }
            i = i2;
            if (waaVar.I) {
            }
            ArrayList arrayList32 = new ArrayList();
            arrayList32.add((z77) waaVar.x.get(0));
            ArrayList arrayList42 = new ArrayList();
            arrayList42.add((fac) waaVar.z.get(0));
            getMessagesStorage().p1(arrayList42, false, true, false, 0, false, i, 0L);
            getMessagesController().E5(i, j, arrayList32);
            if (!waaVar.H) {
            }
            boolean z42 = n21.a;
            qe4.b("add message");
        }
        TLMethod tLMethod = waaVar.c;
        if (tLMethod instanceof wee) {
            wee weeVar = (wee) tLMethod;
            while (r4 < weeVar.multi_media.size()) {
                v2c v2cVar = weeVar.multi_media.get(r4).media;
                if ((v2cVar instanceof o3c) || (v2cVar instanceof n3c)) {
                    boolean z5 = n21.a;
                    qe4.b("multi media not ready");
                    return;
                }
                if ((v2cVar instanceof y2c) && r4 < waaVar.x.size()) {
                    z77 z77Var3 = (z77) waaVar.x.get(r4);
                    String str2 = z77Var3.k.attachPath;
                    if (str2 == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(le4.B(4));
                        sb.append("/");
                        str2 = zo6.r(sb, z77Var3.I0().id, ".mp4");
                    }
                    if (waaVar.E.containsKey(str2.concat("_ct")) && v2cVar.video_cover == null) {
                        boolean z6 = n21.a;
                        qe4.b("cover media not ready");
                        return;
                    }
                }
                r4++;
            }
            waa x = x(waaVar.G, j);
            if (x != null) {
                x.a(waaVar.c, waaVar.x, waaVar.B, waaVar.y, waaVar, waaVar.H);
                ArrayList arrayList5 = waaVar.b;
                if (arrayList5 != null) {
                    x.b.addAll(arrayList5);
                }
                boolean z7 = n21.a;
                qe4.b("has maxDelayedMessage, delay");
                return;
            }
        } else {
            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                v2c v2cVar2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                if (v2cVar2 instanceof i3c) {
                    i3c i3cVar = (i3c) v2cVar2;
                    v2c v2cVar3 = i3cVar.attached_media;
                    if (!(v2cVar3 instanceof o3c) && !(v2cVar3 instanceof n3c)) {
                        v2c v2cVar4 = i3cVar.solution_media;
                        if (!(v2cVar4 instanceof o3c) && !(v2cVar4 instanceof n3c)) {
                            int size = i3cVar.poll.answers.size();
                            while (r4 < size) {
                                v2c e = sm8.e(i3cVar, r4);
                                r4 = ((e instanceof o3c) || (e instanceof n3c)) ? 0 : r4 + 1;
                            }
                            waa x2 = x(waaVar.G, j);
                            if (x2 != null) {
                                x2.a(waaVar.c, waaVar.x, waaVar.B, waaVar.y, waaVar, waaVar.H);
                                ArrayList arrayList6 = waaVar.b;
                                if (arrayList6 != null) {
                                    x2.b.addAll(arrayList6);
                                }
                                boolean z8 = n21.a;
                                qe4.b("has maxDelayedMessage, delay");
                                return;
                            }
                        }
                    }
                    boolean z9 = n21.a;
                    qe4.b("multi media not ready");
                    return;
                }
                v2c v2cVar5 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                if (v2cVar5 instanceof d3c) {
                    d3c d3cVar = (d3c) v2cVar5;
                    while (r4 < d3cVar.extended_media.size()) {
                        v2c v2cVar6 = d3cVar.extended_media.get(r4);
                        if ((v2cVar6 instanceof o3c) || (v2cVar6 instanceof n3c)) {
                            boolean z10 = n21.a;
                            qe4.b("multi media not ready");
                            return;
                        }
                        r4++;
                    }
                    waa x3 = x(waaVar.G, j);
                    if (x3 != null) {
                        x3.a(waaVar.c, waaVar.x, waaVar.B, waaVar.y, waaVar, waaVar.H);
                        ArrayList arrayList7 = waaVar.b;
                        if (arrayList7 != null) {
                            x3.b.addAll(arrayList7);
                        }
                        boolean z11 = n21.a;
                        qe4.b("has maxDelayedMessage, delay");
                        return;
                    }
                }
            }
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar.d;
            while (r4 < tL_messages_sendEncryptedMultiMedia.files.size()) {
                if (tL_messages_sendEncryptedMultiMedia.files.get(r4) instanceof g1c) {
                    return;
                } else {
                    r4++;
                }
            }
        }
        TLMethod tLMethod2 = waaVar.c;
        if (tLMethod2 instanceof wee) {
            O((wee) tLMethod2, waaVar.x, waaVar.B, waaVar.y, waaVar, waaVar.H);
        } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
            O((TLRPC.TL_messages_sendMedia) tLMethod2, waaVar.x, waaVar.B, waaVar.y, waaVar, waaVar.H);
        } else {
            getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar.d, waaVar);
        }
        waaVar.d();
    }

    public final void t(z77 z77Var, e eVar, int i, int i2) {
        y8e y8eVar;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (z77.q3(z77Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = z77.T(z77Var.j1());
            tL_editMessage.receiver_id = new y7c();
            tL_editMessage.welcome = true;
            y8eVar = tL_editMessage;
        } else {
            y8e y8eVar2 = new y8e();
            y8eVar2.id = z77Var.j1();
            y8eVar = y8eVar2;
        }
        y8eVar.peer = getMessagesController().n1(z77.E0(z77Var.k));
        fac facVar = z77Var.k;
        if (facVar != null && (facVar.flags & TLObject.FLAG_30) != 0) {
            y8eVar.quick_reply_shortcut_id = facVar.quick_reply_shortcut_id;
            y8eVar.flags |= 131072;
        }
        if (i != 0) {
            y8eVar.schedule_date = i;
            int i3 = y8eVar.flags;
            y8eVar.flags = 32768 | i3;
            if (i2 != 0) {
                y8eVar.schedule_repeat_period = i2;
                y8eVar.flags = i3 | 294912;
            }
        }
        getConnectionsManager().sendRequest(y8eVar, new z78((Object) this, (Object) eVar, (Object) y8eVar, (byte) 13));
    }

    public final void t0(TLRPC.Document document, String str, long j, z77 z77Var, z77 z77Var2, e0d e0dVar, nu1 nu1Var, v77 v77Var, boolean z, int i, int i2, boolean z2, Object obj, v8a v8aVar, long j2, long j3, ha7 ha7Var) {
        u0(document, str, j, null, null, z77Var, z77Var2, e0dVar, nu1Var, v77Var, z, i, i2, z2, obj, v8aVar, j2, j3, ha7Var, false);
    }

    public final void u(z77 z77Var, trc trcVar, ArrayList arrayList, e eVar, boolean z) {
        y8e y8eVar;
        if (z77Var == null || trcVar == null || z77Var.k == null) {
            return;
        }
        if (z77Var.m3() && z77Var.k.reqId != 0) {
            getConnectionsManager().cancelRequest(z77Var.k.reqId, true);
            z77Var.k.reqId = 0;
        }
        if (z77.q3(z77Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = z77.T(z77Var.j1());
            tL_editMessage.receiver_id = new y7c();
            tL_editMessage.welcome = true;
            y8eVar = tL_editMessage;
        } else {
            y8e y8eVar2 = new y8e();
            y8eVar2.id = z77Var.j1();
            y8eVar = y8eVar2;
        }
        y8e y8eVar3 = y8eVar;
        y8eVar3.peer = getMessagesController().n1(z77.E0(z77Var.k));
        y8eVar3.rich_message = l0(trcVar, arrayList);
        int i = y8eVar3.flags;
        int i2 = 8388608 | i;
        y8eVar3.flags = i2;
        if (z77Var.r1) {
            y8eVar3.schedule_date = z77Var.k.date;
            i2 = 8421376 | i;
            y8eVar3.flags = i2;
        }
        fac facVar = z77Var.k;
        if ((facVar.flags & TLObject.FLAG_30) != 0) {
            y8eVar3.quick_reply_shortcut_id = facVar.quick_reply_shortcut_id;
            y8eVar3.flags = i2 | 131072;
        }
        facVar.rich_message = trcVar;
        facVar.send_state = 3;
        int sendRequest = getConnectionsManager().sendRequest(y8eVar3, new pg2((Object) this, z, (Object) z77Var, (Object) y8eVar3, (Object) eVar, (byte) 4));
        fac facVar2 = z77Var.k;
        if (facVar2 != null) {
            facVar2.reqId = sendRequest;
        }
        getNotificationCenter().k(ws7.o0, Long.valueOf(z77.E0(z77Var.k)), zo6.t(z77Var));
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final bmf bmfVar, final z77 z77Var, final z77 z77Var2, final e0d e0dVar, final nu1 nu1Var, final v77 v77Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final v8a v8aVar, final long j2, final long j3, final ha7 ha7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (nth.B(j)) {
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
                    jvb jvbVar = document.attributes.get(i3);
                    if (jvbVar instanceof qvb) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = jvbVar.flags;
                        tL_documentAttributeVideo_layer159.round_message = jvbVar.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = jvbVar.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = jvbVar.duration;
                        tL_documentAttributeVideo_layer159.w = jvbVar.w;
                        tL_documentAttributeVideo_layer159.h = jvbVar.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(jvbVar);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = le4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    le4.I(this.currentAccount);
                    File M2 = le4.M(y, null, true, true);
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
                            qe4.g(e, true);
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
            if (z77.G3(document2, false)) {
                M.b(new Runnable() { // from class: paa
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = tq5.c(document3).q(null, null, false);
                        String str2 = "video/mp4".equals(document3.mime_type) ? ".mp4" : "video/x-matroska".equals(document3.mime_type) ? ".mkv" : "";
                        File file = new File(le4.B(3), of4.r(q, str2));
                        if (!file.exists()) {
                            file = new File(le4.B(2), of4.r(q, str2));
                        }
                        final hba hbaVar = hba.this;
                        hba.v(hbaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {hba.C(hbaVar.getAccountInstance(), le4.y(document3.thumbs, ws7.q5, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final bmf bmfVar2 = bmfVar;
                        final z77 z77Var3 = z77Var;
                        final z77 z77Var4 = z77Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final v77 v77Var2 = v77Var;
                        final e0d e0dVar2 = e0dVar;
                        final nu1 nu1Var2 = nu1Var;
                        final v8a v8aVar2 = v8aVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final ha7 ha7Var2 = ha7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        pm.h3(new Runnable() { // from class: saa
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        sq5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                fba g = fba.g(tL_document, nth.B(j7) ? null : bmfVar2, null, j7, z77Var3, z77Var4, null, null, null, null, z4, i4, i5, 0, obj2, v77Var2, false);
                                g.H = e0dVar2;
                                g.J = nu1Var2;
                                g.K = v8aVar2;
                                g.S = j5;
                                g.T = j6;
                                g.V = ha7Var2;
                                CharSequence charSequence3 = charSequence2;
                                g.b = charSequence3 != null ? charSequence3.toString() : null;
                                g.L = z5;
                                hba.this.q0(g);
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
            fba g = fba.g((TLRPC.TL_document) document2, null, null, j, z77Var, z77Var2, null, null, null, hashMap, z, i, i2, 0, obj, v77Var, z2);
            g.H = e0dVar;
            g.J = nu1Var;
            g.K = v8aVar;
            g.S = j2;
            g.T = j3;
            g.V = ha7Var;
            g.L = z3;
            q0(g);
        }
    }

    public final int v0(z77 z77Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (z77Var != null) {
            String str = "poll_" + z77Var.I1();
            if (!this.r.containsKey(str)) {
                cfe cfeVar = new cfe();
                cfeVar.options = new ArrayList<>();
                cfeVar.msg_id = z77Var.j1();
                cfeVar.peer = getMessagesController().n1(z77.E0(z77Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        toc tocVar = (toc) arrayList.get(i);
                        if (tocVar != null) {
                            cfeVar.options.add(tocVar.option);
                            bArr[i] = tocVar.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(cfeVar, new gv0((Object) this, (Object) z77Var, (Object) str, (Object) runnable, (byte) 19));
            }
        }
        return 0;
    }

    public final waa x(int i, long j) {
        int j1;
        Iterator it = this.a.entrySet().iterator();
        waa waaVar = null;
        int i2 = TLObject.FLAG_31;
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                waa waaVar2 = (waa) arrayList.get(i3);
                byte b = waaVar2.e;
                if ((b == 4 || b == 0) && waaVar2.a == j) {
                    z77 z77Var = waaVar2.m;
                    if (z77Var != null) {
                        j1 = z77Var.j1();
                    } else {
                        ArrayList arrayList2 = waaVar2.x;
                        j1 = (arrayList2 == null || arrayList2.isEmpty()) ? 0 : ((z77) c50.g(1, waaVar2.x)).j1();
                    }
                    if (j1 != 0 && j1 > i && waaVar == null && i2 < j1) {
                        waaVar = waaVar2;
                        i2 = j1;
                    }
                }
            }
        }
        return waaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0a7a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(z77 z77Var, fac facVar, int i, List list, boolean z, int i2, HashMap hashMap) {
        List list2;
        String str;
        hba hbaVar;
        z77 z77Var2;
        fac facVar2;
        boolean z2;
        mfc mfcVar;
        hfc hfcVar;
        TLRPC.PhotoSize photoSize;
        hfc hfcVar2;
        boolean z3;
        String str2;
        String str3;
        hfc hfcVar3;
        String str4;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        byte[] bArr;
        fac facVar3;
        String str5;
        hfc hfcVar4;
        String str6;
        z77 z77Var3;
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
        bmf bmfVar;
        mfc mfcVar2;
        String str11;
        hfc hfcVar5;
        TLRPC.PhotoSize photoSize4;
        int i5;
        fac facVar4;
        int i6;
        int i7;
        String str12;
        File file2;
        hfc hfcVar6;
        hfc hfcVar7;
        TLRPC.PhotoSize photoSize5;
        TLObject tLObject;
        boolean z6;
        TLRPC.PhotoSize photoSize6;
        TLObject tLObject2;
        TLRPC.PhotoSize photoSize7;
        TLRPC.Document document;
        TLRPC.Photo photo5;
        TLRPC.PhotoSize y;
        mfc mfcVar3;
        tcd tcdVar;
        TLRPC.Document document2;
        mfc mfcVar4;
        tcd tcdVar2;
        TLRPC.Photo photo6;
        mfc mfcVar5;
        TLRPC.Document document3;
        mfc mfcVar6;
        TLRPC.Photo photo7;
        hfc hfcVar8;
        mfc mfcVar7;
        String sb;
        hba hbaVar2 = this;
        fac facVar5 = facVar;
        fac facVar6 = z77Var.k;
        if (list.isEmpty() || Math.max(0, i2) >= list.size()) {
            list2 = list;
            str = null;
        } else {
            list2 = list;
            str = (String) list2.get(Math.max(0, i2));
        }
        mfc mfcVar8 = facVar5 == null ? null : facVar5.media;
        mfc mfcVar9 = facVar6 == null ? null : facVar6.media;
        mfc mfcVar10 = facVar6.media;
        if (mfcVar10 != null) {
            if (mfcVar10.storyItem != null) {
                facVar5.media = mfcVar10;
            } else if (!(mfcVar10 instanceof qgc)) {
                if (z77Var.Q3()) {
                    mfc mfcVar11 = facVar5.media;
                    if (mfcVar11 instanceof yfc) {
                        facVar6.media.period = mfcVar11.period;
                    }
                }
                boolean h3 = z77Var.h3();
                mfc mfcVar12 = facVar6.media;
                if (h3) {
                    pfc pfcVar = (pfc) mfcVar12;
                    pfc pfcVar2 = (pfc) facVar5.media;
                    pfcVar.value = pfcVar2.value;
                    pfcVar.flags = pfcVar2.flags;
                    pfcVar.game_outcome = pfcVar2.game_outcome;
                    l0b.v(hbaVar2.currentAccount, true).L();
                } else {
                    TLRPC.Photo photo8 = mfcVar12.photo;
                    if (photo8 != null) {
                        photoSize5 = le4.y(photo8.sizes, 40, false, null, false);
                        y = (facVar5 == null || (mfcVar6 = facVar5.media) == null || (photo7 = mfcVar6.photo) == null) ? photoSize5 : le4.y(photo7.sizes, 40, false, null, false);
                        tLObject = facVar6.media.photo;
                    } else {
                        TLRPC.Document document4 = mfcVar12.document;
                        if (document4 != null) {
                            photoSize5 = le4.y(document4.thumbs, 40, false, null, false);
                            y = (facVar5 == null || (mfcVar5 = facVar5.media) == null || (document3 = mfcVar5.document) == null) ? photoSize5 : le4.y(document3.thumbs, 40, false, null, false);
                            tLObject = facVar6.media.document;
                        } else {
                            tcd tcdVar3 = mfcVar12.webpage;
                            if (tcdVar3 != null) {
                                TLRPC.Photo photo9 = tcdVar3.photo;
                                if (photo9 != null) {
                                    photoSize5 = le4.y(photo9.sizes, 40, false, null, false);
                                    y = (facVar5 == null || (mfcVar4 = facVar5.media) == null || (tcdVar2 = mfcVar4.webpage) == null || (photo6 = tcdVar2.photo) == null) ? photoSize5 : le4.y(photo6.sizes, 40, false, null, false);
                                    tLObject = facVar6.media.webpage.photo;
                                } else {
                                    TLRPC.Document document5 = tcdVar3.document;
                                    if (document5 != null) {
                                        photoSize5 = le4.y(document5.thumbs, 40, false, null, false);
                                        y = (facVar5 == null || (mfcVar3 = facVar5.media) == null || (tcdVar = mfcVar3.webpage) == null || (document2 = tcdVar.document) == null) ? photoSize5 : le4.y(document2.thumbs, 40, false, null, false);
                                        tLObject = facVar6.media.webpage.document;
                                    }
                                }
                            } else if ((mfcVar12 instanceof egc) && (mfcVar8 instanceof egc)) {
                                egc egcVar = (egc) mfcVar12;
                                egc egcVar2 = (egc) mfcVar8;
                                if (egcVar.extended_media.isEmpty() || egcVar2.extended_media.isEmpty()) {
                                    return;
                                }
                                if (i2 == -1) {
                                    int i8 = 0;
                                    while (i8 < egcVar.extended_media.size()) {
                                        hbaVar2.y0(z77Var, facVar5, i, list2, z, i8, facVar5.params);
                                        i8++;
                                        hbaVar2 = hbaVar2;
                                        list2 = list;
                                    }
                                    return;
                                }
                                hbaVar = hbaVar2;
                                z77Var2 = z77Var;
                                z2 = z;
                                boolean z7 = egcVar2.extended_media.size() > 1;
                                if (i2 < 0 || i2 >= egcVar2.extended_media.size()) {
                                    return;
                                }
                                gfc gfcVar = egcVar2.extended_media.get(i2);
                                if (gfcVar instanceof hfc) {
                                    hfc hfcVar9 = (hfc) gfcVar;
                                    hfcVar6 = hfcVar9;
                                    mfcVar8 = hfcVar9.media;
                                } else {
                                    hfcVar6 = null;
                                }
                                gfc gfcVar2 = egcVar.extended_media.get(i2);
                                if (gfcVar2 instanceof hfc) {
                                    hfc hfcVar10 = (hfc) gfcVar2;
                                    mfcVar9 = hfcVar10.media;
                                    TLRPC.Photo photo10 = mfcVar9.photo;
                                    if (photo10 != null) {
                                        z6 = z7;
                                        TLRPC.PhotoSize y2 = le4.y(photo10.sizes, 40, false, null, false);
                                        photoSize = (mfcVar8 == null || (photo5 = mfcVar8.photo) == null) ? y2 : le4.y(photo5.sizes, 40, false, null, false);
                                        tLObject2 = mfcVar9.photo;
                                        photoSize6 = y2;
                                    } else {
                                        z6 = z7;
                                        TLRPC.Document document6 = mfcVar9.document;
                                        if (document6 != null) {
                                            TLRPC.PhotoSize y3 = le4.y(document6.thumbs, 40, false, null, false);
                                            if (mfcVar8 == null || (document = mfcVar8.document) == null) {
                                                photoSize7 = y3;
                                                photoSize = photoSize7;
                                            } else {
                                                photoSize7 = y3;
                                                photoSize = le4.y(document.thumbs, 40, false, null, false);
                                            }
                                            tLObject2 = mfcVar9.document;
                                            photoSize6 = photoSize7;
                                        } else {
                                            photoSize6 = null;
                                            photoSize = null;
                                            tLObject2 = null;
                                        }
                                    }
                                    photoSize5 = photoSize6;
                                    hfcVar7 = hfcVar10;
                                    TLObject tLObject3 = tLObject2;
                                    hfcVar2 = hfcVar6;
                                    tLObject = tLObject3;
                                    z3 = z6;
                                } else {
                                    z3 = z7;
                                    hfcVar2 = hfcVar6;
                                    hfcVar7 = null;
                                    photoSize5 = null;
                                    tLObject = null;
                                    photoSize = null;
                                }
                                if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || !(photoSize5 instanceof TLRPC.TL_photoStrippedSize)) {
                                    hfcVar8 = hfcVar7;
                                    mfcVar7 = mfcVar8;
                                    facVar2 = facVar6;
                                } else {
                                    StringBuilder sb2 = new StringBuilder("stripped");
                                    hfcVar8 = hfcVar7;
                                    sb2.append(nf4.o(z77Var2));
                                    String sb3 = sb2.toString();
                                    if (facVar5 != null) {
                                        sb = "stripped" + nf4.o(facVar5);
                                        mfcVar7 = mfcVar8;
                                        facVar2 = facVar6;
                                    } else {
                                        StringBuilder n = loa.n(i, "strippedmessage", "_");
                                        mfcVar7 = mfcVar8;
                                        facVar2 = facVar6;
                                        n.append(z77.w0(z77Var2.k));
                                        n.append("_");
                                        n.append(z77Var2.r1);
                                        sb = n.toString();
                                    }
                                    sq5.z().O(sb3, sb, tq5.f(photoSize, tLObject), z2);
                                }
                                hfcVar = hfcVar8;
                                mfcVar = mfcVar7;
                            }
                        }
                    }
                    z3 = false;
                    photoSize = y;
                    hfcVar2 = null;
                    hbaVar = hbaVar2;
                    z77Var2 = z77Var;
                    hfcVar7 = null;
                    z2 = z;
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                    }
                    hfcVar8 = hfcVar7;
                    mfcVar7 = mfcVar8;
                    facVar2 = facVar6;
                    hfcVar = hfcVar8;
                    mfcVar = mfcVar7;
                }
            } else if (mfcVar8 instanceof qgc) {
                facVar6.media = mfcVar8;
            }
            hbaVar = hbaVar2;
            z77Var2 = z77Var;
            z2 = z;
            hfcVar7 = null;
            photoSize5 = null;
            tLObject = null;
            photoSize = null;
            hfcVar2 = null;
            z3 = false;
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
            }
            hfcVar8 = hfcVar7;
            mfcVar7 = mfcVar8;
            facVar2 = facVar6;
            hfcVar = hfcVar8;
            mfcVar = mfcVar7;
        } else {
            hbaVar = hbaVar2;
            z77Var2 = z77Var;
            facVar2 = facVar6;
            z2 = z;
            mfcVar = mfcVar8;
            hfcVar = null;
            photoSize = null;
            hfcVar2 = null;
            z3 = false;
        }
        if (facVar5 == null) {
            return;
        }
        String str13 = "s";
        if (mfcVar instanceof fgc) {
            hfc hfcVar11 = hfcVar2;
            if (mfcVar.photo != null && (mfcVar9 instanceof fgc) && mfcVar9.photo != null) {
                if (mfcVar.ttl_seconds != 0 || z77Var2.r1 || z77.q3(facVar5)) {
                    str11 = "";
                    hfcVar5 = hfcVar;
                    photoSize4 = photoSize;
                } else {
                    boolean z8 = z77Var2.v1;
                    int i9 = mfcVar.document != null ? z8 ? 8 : 2 : z8 ? 6 : 0;
                    str11 = "";
                    wi7 messagesStorage = hbaVar.getMessagesStorage();
                    hfcVar5 = hfcVar;
                    TLRPC.Photo photo11 = mfcVar.photo;
                    StringBuilder sb4 = new StringBuilder("sent_");
                    photoSize4 = photoSize;
                    sb4.append(facVar5.peer_id.channel_id);
                    sb4.append("_");
                    sb4.append(facVar5.id);
                    sb4.append("_");
                    sb4.append(nth.n(facVar5.peer_id));
                    sb4.append("_1_");
                    sb4.append(z77.u1(mfcVar9));
                    messagesStorage.r1(str, photo11, i9, sb4.toString());
                }
                if (mfcVar9.photo.sizes.size() == 1 && (mfcVar9.photo.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    mfcVar9.photo.sizes = mfcVar.photo.sizes;
                } else {
                    int i10 = 0;
                    while (i10 < mfcVar9.photo.sizes.size()) {
                        TLRPC.PhotoSize photoSize8 = mfcVar9.photo.sizes.get(i10);
                        if (photoSize8 == null || photoSize8.location == null || photoSize8.type == null) {
                            i5 = i10;
                            facVar4 = facVar5;
                        } else {
                            int i11 = 0;
                            while (i11 < mfcVar.photo.sizes.size()) {
                                TLRPC.PhotoSize photoSize9 = mfcVar.photo.sizes.get(i11);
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
                                            File file3 = new File(le4.B(4), str14.concat(".jpg"));
                                            if (mfcVar.ttl_seconds != 0 || ((mfcVar.photo.sizes.size() != 1 && photoSize9.w <= 90 && photoSize9.h <= 90) || z3)) {
                                                i6 = i12;
                                                file2 = new File(le4.B(4), str15.concat(".jpg"));
                                            } else {
                                                le4.I(hbaVar.currentAccount);
                                                file2 = le4.L(photoSize9);
                                                i6 = i12;
                                            }
                                            file3.renameTo(file2);
                                            sq5.z().O(str14, str15, tq5.j(photoSize9, mfcVar.photo), z2);
                                            photoSize8.location = photoSize9.location;
                                            photoSize8.size = photoSize9.size;
                                        }
                                        facVar4 = facVar;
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
                            new File(le4.B(4), str16.concat(".jpg")).delete();
                            if ("s".equals(photoSize8.type) && photoSize4 != null) {
                                i5 = i6;
                                TLRPC.PhotoSize photoSize10 = photoSize4;
                                mfcVar9.photo.sizes.set(i5, photoSize10);
                                tq5 j = tq5.j(photoSize10, mfcVar.photo);
                                facVar4 = facVar;
                                sq5.z().O(str16, j.q(facVar4, null, false), j, z2);
                            }
                            facVar4 = facVar;
                            i5 = i6;
                        }
                        i10 = i5 + 1;
                        facVar5 = facVar4;
                    }
                }
                fac facVar7 = facVar5;
                if (!z77Var2.R3()) {
                    fac facVar8 = facVar2;
                    hfc hfcVar12 = hfcVar5;
                    if (!z3) {
                        facVar8.message = facVar7.message;
                        facVar7.attachPath = facVar8.attachPath;
                    } else if (hfcVar12 != null && hfcVar11 != null) {
                        hfcVar12.attachPath = hfcVar11.attachPath;
                    }
                    TLRPC.Photo photo12 = mfcVar9.photo;
                    TLRPC.Photo photo13 = mfcVar.photo;
                    photo12.id = photo13.id;
                    photo12.dc_id = photo13.dc_id;
                    photo12.access_hash = photo13.access_hash;
                    return;
                }
                String str17 = z77Var2.k.attachPath;
                String str18 = hashMap != null ? (String) Map.-EL.getOrDefault(hashMap, "imagePath", null) : null;
                TLRPC.Photo photo14 = mfcVar9.photo;
                TLRPC.Photo photo15 = mfcVar.photo;
                photo14.id = photo15.id;
                photo14.dc_id = photo15.dc_id;
                photo14.access_hash = photo15.access_hash;
                if (str18 != null && str18.startsWith(le4.B(4).getAbsolutePath())) {
                    File file4 = new File(str18);
                    le4.I(hbaVar.currentAccount);
                    if (file4.renameTo(le4.M(mfcVar.photo, null, mfcVar.ttl_seconds != 0, true))) {
                        z77Var2.z0 = z77Var2.y0;
                        z77Var2.y0 = false;
                    }
                }
                TLRPC.Document document7 = facVar7.media.document;
                if (document7 != null) {
                    mfc mfcVar13 = z77Var2.k.media;
                    mfcVar13.flags |= 16;
                    mfcVar13.document = document7;
                }
                if (str17 == null || !str17.startsWith(le4.B(4).getAbsolutePath())) {
                    fac facVar9 = facVar2;
                    hfc hfcVar13 = hfcVar5;
                    if (hfcVar13 != null) {
                        hfcVar13.attachPath = str17;
                        return;
                    } else {
                        facVar7.attachPath = str17;
                        facVar7.message = facVar9.message;
                        return;
                    }
                }
                File file5 = new File(str17);
                le4.I(hbaVar.currentAccount);
                File M2 = le4.M(mfcVar.document, null, mfcVar.ttl_seconds != 0, true);
                if (file5.renameTo(M2)) {
                    fac facVar10 = facVar2;
                    hfc hfcVar14 = hfcVar5;
                    z77Var2.z0 = z77Var2.y0;
                    z77Var2.y0 = false;
                    String str19 = str11;
                    if (hfcVar14 != null) {
                        hfcVar14.attachPath = str19;
                        return;
                    } else {
                        facVar10.attachPath = str19;
                        return;
                    }
                }
                hfc hfcVar15 = hfcVar5;
                if (file5.exists()) {
                    if (hfcVar5 != null) {
                        hfcVar15.attachPath = str17;
                    } else {
                        facVar7.attachPath = str17;
                    }
                } else if (hfcVar15 == null) {
                    z77Var2.y0 = false;
                }
                if (hfcVar15 == null) {
                    z77Var2.z0 = M2.exists();
                }
                facVar7.message = facVar2.message;
                return;
            }
        }
        hfc hfcVar16 = hfcVar;
        fac facVar11 = facVar2;
        if (!(mfcVar instanceof rfc) || mfcVar.document == null || !(mfcVar9 instanceof rfc) || mfcVar9.document == null) {
            mfc mfcVar14 = facVar5.media;
            if ((mfcVar14 instanceof nfc) && (facVar11.media instanceof nfc)) {
                facVar11.media = mfcVar14;
                return;
            }
            if (mfcVar14 instanceof ogc) {
                facVar11.media = mfcVar14;
                return;
            }
            if (mfcVar14 instanceof xfc) {
                lyb lybVar = mfcVar14.geo;
                lyb lybVar2 = facVar11.media.geo;
                lybVar.lat = lybVar2.lat;
                lybVar._long = lybVar2._long;
                return;
            }
            if (!(mfcVar14 instanceof wfc) && !(mfcVar14 instanceof TLRPC.TL_messageMediaInvoice)) {
                if (mfcVar14 instanceof hgc) {
                    facVar11.media = mfcVar14;
                    return;
                }
                return;
            }
            facVar11.media = mfcVar14;
            if (!TextUtils.isEmpty(facVar5.message)) {
                facVar11.entities = facVar5.entities;
                facVar11.message = facVar5.message;
            }
            TLRPC.ReplyMarkup replyMarkup = facVar5.reply_markup;
            if (replyMarkup != null) {
                facVar11.reply_markup = replyMarkup;
                facVar11.flags |= 64;
                return;
            }
            return;
        }
        if (mfcVar.ttl_seconds == 0 && ((bmfVar = z77Var2.r0) == null || (bmfVar.H == null && TextUtils.isEmpty(bmfVar.C) && z77Var2.r0.I == null))) {
            boolean Z4 = z77.Z4(facVar5);
            if (Z4 || z77.H3(facVar5)) {
                str2 = "";
                if (z77.G3(mfcVar.document, false) == z77.G3(mfcVar9.document, false)) {
                    if (z77Var2.r1 || z77.q3(facVar5)) {
                        str3 = ".jpg";
                        mfcVar2 = mfcVar;
                        hfcVar3 = hfcVar16;
                    } else {
                        z77 z77Var4 = new z77(hbaVar.currentAccount, facVar5, false, false);
                        wi7 messagesStorage2 = hbaVar.getMessagesStorage();
                        TLRPC.Document document8 = mfcVar.document;
                        hfcVar3 = hfcVar16;
                        StringBuilder sb5 = new StringBuilder("sent_");
                        str3 = ".jpg";
                        mfcVar2 = mfcVar;
                        sb5.append(facVar5.peer_id.channel_id);
                        sb5.append("_");
                        sb5.append(facVar5.id);
                        sb5.append("_");
                        sb5.append(nth.n(facVar5.peer_id));
                        sb5.append("_");
                        sb5.append(z77Var4.D);
                        sb5.append("_");
                        sb5.append(z77Var4.a2());
                        messagesStorage2.r1(str, document8, 2, sb5.toString());
                    }
                    if (Z4) {
                        facVar5.attachPath = facVar11.attachPath;
                    }
                    mfcVar = mfcVar2;
                }
            } else {
                str2 = "";
            }
            str3 = ".jpg";
            mfcVar2 = mfcVar;
            hfcVar3 = hfcVar16;
            if (!z77.f5(facVar5) && !z77.w4(facVar5) && !z77Var2.r1 && !z77.q3(facVar5)) {
                z77 z77Var5 = new z77(hbaVar.currentAccount, facVar5, false, false);
                mfcVar = mfcVar2;
                hbaVar.getMessagesStorage().r1(str, mfcVar.document, 1, "sent_" + facVar5.peer_id.channel_id + "_" + facVar5.id + "_" + nth.n(facVar5.peer_id) + "_" + z77Var5.D + "_" + z77Var5.a2());
            }
            mfcVar = mfcVar2;
        } else {
            str2 = "";
            str3 = ".jpg";
            hfcVar3 = hfcVar16;
        }
        TLRPC.Photo photo16 = mfcVar9.video_cover;
        if (photo16 == null || (photo = mfcVar.video_cover) == null) {
            boolean z9 = z2;
            str4 = str;
            String str20 = str3;
            TLRPC.PhotoSize y4 = le4.y(mfcVar9.document.thumbs, ws7.q5, false, null, false);
            TLRPC.PhotoSize y5 = le4.y(mfcVar.document.thumbs, ws7.q5, false, null, false);
            if (y4 != null && (fileLocation2 = y4.location) != null && fileLocation2.volume_id == -2147483648L && y5 != null && y5.location != null && !(y5 instanceof TLRPC.TL_photoSizeEmpty) && !(y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                String str21 = y4.location.volume_id + "_" + y4.location.local_id;
                String str22 = y5.location.volume_id + "_" + y5.location.local_id;
                if (!str21.equals(str22)) {
                    new File(le4.B(4), str21.concat(str20)).renameTo(new File(le4.B(4), str22.concat(str20)));
                    sq5.z().O(str21, str22, tq5.d(y5, mfcVar.document), z9);
                    y4.location = y5.location;
                    y4.size = y5.size;
                }
            } else if (y5 != null && y4 != null && z77.J4(facVar5) && (fileLocation = y4.location) != null) {
                y5.location = fileLocation;
            } else if (y4 == null || (y4.location instanceof TLRPC.TL_fileLocationUnavailable) || (y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                mfcVar9.document.thumbs = mfcVar.document.thumbs;
            }
        } else {
            le4.y(photo16.sizes, 40, false, null, false);
            TLRPC.PhotoSize y6 = le4.y(photo.sizes, 40, false, null, false);
            if (photo16.sizes.size() == 1 && (photo16.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                photo16.sizes = photo.sizes;
            } else {
                int i13 = 0;
                while (i13 < photo16.sizes.size()) {
                    TLRPC.PhotoSize photoSize11 = photo16.sizes.get(i13);
                    if (photoSize11 == null || photoSize11.location == null || photoSize11.type == null) {
                        z4 = z2;
                        photo2 = photo16;
                        str7 = str13;
                        str8 = str;
                        str9 = str3;
                        photoSize2 = y6;
                    } else {
                        str8 = str;
                        int i14 = 0;
                        while (i14 < photo.sizes.size()) {
                            TLRPC.PhotoSize photoSize12 = photo.sizes.get(i14);
                            if (photoSize12 != null) {
                                i4 = i14;
                                if (photoSize12.location == null || (photoSize12 instanceof TLRPC.TL_photoSizeEmpty) || (str10 = photoSize12.type) == null) {
                                    z5 = z2;
                                    photo4 = photo16;
                                    photoSize3 = y6;
                                    i3 = i13;
                                } else {
                                    photoSize3 = y6;
                                    i3 = i13;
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
                                            File file6 = new File(le4.B(4), sb7.concat(str9));
                                            if (mfcVar.ttl_seconds != 0 || ((photo.sizes.size() != 1 && photoSize12.w <= 90 && photoSize12.h <= 90) || z3)) {
                                                file = new File(le4.B(4), str23.concat(str9));
                                            } else {
                                                le4.I(hbaVar.currentAccount);
                                                file = le4.M(photoSize12, null, true, true);
                                            }
                                            file6.renameTo(file);
                                            z4 = z;
                                            sq5.z().O(sb7, str23, tq5.j(photoSize12, photo), z4);
                                            photoSize11.location = photoSize12.location;
                                            photoSize11.size = photoSize12.size;
                                        }
                                        photoSize2 = photoSize3;
                                        i13 = i3;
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
                                i3 = i13;
                                i4 = i14;
                            }
                            y6 = photoSize3;
                            i13 = i3;
                            photo16 = photo4;
                            str3 = str3;
                            i14 = i4 + 1;
                            z2 = z5;
                            hbaVar = this;
                        }
                        z4 = z2;
                        photo3 = photo16;
                        photoSize3 = y6;
                        i3 = i13;
                        str9 = str3;
                        String str24 = photoSize11.location.volume_id + "_" + photoSize11.location.local_id;
                        new File(le4.B(4), str24.concat(str9)).delete();
                        if (str13.equals(photoSize11.type) && photoSize3 != null) {
                            photo2 = photo3;
                            i13 = i3;
                            photo2.sizes.set(i13, photoSize3);
                            tq5 j2 = tq5.j(photoSize3, photo);
                            str7 = str13;
                            photoSize2 = photoSize3;
                            sq5.z().O(str24, j2.q(facVar5, null, false), j2, z4);
                        }
                        photoSize2 = photoSize3;
                        i13 = i3;
                        photo2 = photo3;
                        str7 = str13;
                    }
                    i13++;
                    str13 = str7;
                    z2 = z4;
                    photo16 = photo2;
                    str = str8;
                    y6 = photoSize2;
                    hbaVar = this;
                    str3 = str9;
                }
            }
            TLRPC.Photo photo18 = photo16;
            str4 = str;
            photo18.id = photo.id;
            photo18.dc_id = photo.dc_id;
            photo18.access_hash = photo.access_hash;
        }
        TLRPC.Document document9 = mfcVar9.document;
        TLRPC.Document document10 = mfcVar.document;
        document9.dc_id = document10.dc_id;
        document9.id = document10.id;
        document9.access_hash = document10.access_hash;
        int i15 = 0;
        while (true) {
            if (i15 >= mfcVar9.document.attributes.size()) {
                bArr = null;
                break;
            }
            jvb jvbVar = mfcVar9.document.attributes.get(i15);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                bArr = jvbVar.waveform;
                break;
            }
            i15++;
        }
        mfcVar9.document.attributes = mfcVar.document.attributes;
        if (bArr != null) {
            for (int i16 = 0; i16 < mfcVar9.document.attributes.size(); i16++) {
                jvb jvbVar2 = mfcVar9.document.attributes.get(i16);
                if (jvbVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                    jvbVar2.waveform = bArr;
                    jvbVar2.flags |= 4;
                }
            }
        }
        TLRPC.Document document11 = mfcVar9.document;
        TLRPC.Document document12 = mfcVar.document;
        document11.size = document12.size;
        document11.mime_type = document12.mime_type;
        if ((facVar5.flags & 4) == 0 && ((facVar5.out || facVar5.dialog_id == getUserConfig().e()) && !z77.o4(facVar5))) {
            boolean a4 = z77.a4(mfcVar.document);
            TLRPC.Document document13 = mfcVar.document;
            if (a4) {
                if (z77.j3(document13) ? getMessagesController().r4.c1.f : true) {
                    getMediaDataController().c(mfcVar.document, facVar5.date, true);
                }
            } else if (z77.H4(document13) || z77.W2(mfcVar.document, true)) {
                cw6 mediaDataController = getMediaDataController();
                TLRPC.Document document14 = mfcVar.document;
                int i17 = facVar5.date;
                facVar3 = facVar5;
                str5 = str2;
                mediaDataController.d(0, facVar3, document14, i17, false);
                hfcVar4 = hfcVar3;
                str6 = hfcVar3 == null ? hfcVar4.attachPath : facVar11.attachPath;
                if (str6 != null || !str6.startsWith(le4.B(4).getAbsolutePath()) || z77.G3(mfcVar.document, false)) {
                    if (hfcVar4 == null) {
                        hfcVar4.attachPath = str6;
                        return;
                    } else {
                        facVar3.attachPath = str6;
                        facVar3.message = facVar11.message;
                        return;
                    }
                }
                File file7 = new File(str6);
                le4.I(this.currentAccount);
                File M3 = le4.M(mfcVar.document, null, mfcVar.ttl_seconds != 0, true);
                if (!file7.renameTo(M3)) {
                    if (file7.exists()) {
                        if (hfcVar4 != null) {
                            hfcVar4.attachPath = str6;
                        } else {
                            facVar3.attachPath = str6;
                        }
                        z77Var3 = z77Var;
                    } else {
                        z77Var3 = z77Var;
                        if (hfcVar4 == null) {
                            z77Var3.y0 = false;
                        }
                    }
                    if (hfcVar4 == null) {
                        z77Var3.z0 = M3.exists();
                    }
                    facVar3.message = facVar11.message;
                    return;
                }
                if (z77.Z4(facVar3)) {
                    z77Var.y0 = true;
                    return;
                }
                z77Var.z0 = z77Var.y0;
                z77Var.y0 = false;
                if (hfcVar4 != null) {
                    hfcVar4.attachPath = str5;
                } else {
                    facVar11.attachPath = str5;
                }
                if (str4 != null) {
                    String str25 = str4;
                    if (str25.startsWith("http")) {
                        wi7 messagesStorage3 = getMessagesStorage();
                        String file8 = M3.toString();
                        TLRPC.Document document15 = mfcVar9.document;
                        messagesStorage3.getClass();
                        if (str25.length() != 0) {
                            if ((file8 == null || file8.length() == 0) && document15 == null) {
                                return;
                            }
                            messagesStorage3.a.b(new h17(messagesStorage3, document15, str25, file8, (byte) 12));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        facVar3 = facVar5;
        str5 = str2;
        hfcVar4 = hfcVar3;
        if (hfcVar3 == null) {
        }
        if (str6 != null) {
        }
        if (hfcVar4 == null) {
        }
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = sq5.H(str, uri, pm.b1(z), pm.b1(z), true);
        if (H == null) {
            H = sq5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = sq5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = sq5.X(null, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(z), pm.b1(z), 99, false, 101, 101, false);
        } else {
            X = sq5.X(null, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(z), pm.b1(z), 80, false, 101, 101, false);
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

    public final void z0(waa waaVar, v2c v2cVar, f1c f1cVar, String str) {
        int i = ws7.Y1;
        byte b = 0;
        if (v2cVar == null) {
            if (f1cVar != null) {
                TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                        break;
                    }
                    if (tL_messages_sendEncryptedMultiMedia.files.get(i2) == f1cVar) {
                        e0((fac) waaVar.z.get(i2), waaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    }
                    i2++;
                }
                s0(waaVar, false);
                return;
            }
            return;
        }
        jge jgeVar = new jge();
        jgeVar.media = v2cVar;
        TLMethod tLMethod = waaVar.c;
        if (tLMethod instanceof wee) {
            wee weeVar = (wee) tLMethod;
            jgeVar.peer = weeVar.peer;
            int i3 = 0;
            while (true) {
                if (i3 >= weeVar.multi_media.size()) {
                    break;
                }
                if (weeVar.multi_media.get(i3).media == v2cVar) {
                    e0((fac) waaVar.z.get(i3), waaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                }
                i3++;
            }
        } else {
            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                v2c v2cVar2 = tL_messages_sendMedia.media;
                if (v2cVar2 instanceof d3c) {
                    jgeVar.peer = tL_messages_sendMedia.peer;
                    d3c d3cVar = (d3c) v2cVar2;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= d3cVar.extended_media.size()) {
                            break;
                        }
                        if (d3cVar.extended_media.get(i4) == v2cVar) {
                            e0((fac) waaVar.z.get(i4), waaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i4++;
                    }
                } else {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                    v2c v2cVar3 = tL_messages_sendMedia2.media;
                    if (v2cVar3 instanceof i3c) {
                        jgeVar.peer = tL_messages_sendMedia2.peer;
                        int a = sm8.a((i3c) v2cVar3, v2cVar);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= waaVar.C.size()) {
                                break;
                            }
                            if (((Integer) waaVar.C.get(i5)).intValue() == a) {
                                e0((fac) waaVar.z.get(i5), waaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
            if (tLMethod instanceof y5e) {
                y5e y5eVar = (y5e) tLMethod;
                v2c v2cVar4 = y5eVar.media;
                if (v2cVar4 instanceof d3c) {
                    jgeVar.peer = y5eVar.peer;
                    d3c d3cVar2 = (d3c) v2cVar4;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= d3cVar2.extended_media.size()) {
                            break;
                        }
                        if (d3cVar2.extended_media.get(i6) == v2cVar) {
                            e0((fac) waaVar.z.get(i6), waaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i6++;
                    }
                } else {
                    y5e y5eVar2 = (y5e) tLMethod;
                    v2c v2cVar5 = y5eVar2.media;
                    if (v2cVar5 instanceof i3c) {
                        jgeVar.peer = y5eVar2.peer;
                        int a2 = sm8.a((i3c) v2cVar5, v2cVar);
                        int i7 = 0;
                        while (true) {
                            if (i7 >= waaVar.C.size()) {
                                break;
                            }
                            if (((Integer) waaVar.C.get(i7)).intValue() == a2) {
                                e0((fac) waaVar.z.get(i7), waaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i7++;
                        }
                    }
                }
            }
        }
        getConnectionsManager().sendRequest(jgeVar, new u9a(this, v2cVar, waaVar, b));
    }
}
