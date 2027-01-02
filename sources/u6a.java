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
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.SerializedSizeCalculator;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u6a extends ih0 implements fq7 {
    public static final kp3 M = new kp3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile u6a[] O;
    public final xj6 H;
    public final HashMap I;
    public final HashMap J;
    public final sq K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final xj6 f;
    public final xj6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final xj6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new u6a[4];
    }

    public u6a(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new xj6();
        this.h = new xj6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new xj6();
        this.y = new HashMap();
        this.H = new xj6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new sq(new dk8(this, (byte) 18));
        this.L = new HashMap();
        pm.h3(new j1a(this, (byte) 8));
    }

    public static void A0(a9c a9cVar, OutputSerializedData outputSerializedData) {
        fec fecVar = a9cVar.media;
        if (fecVar == null) {
            new nec();
            outputSerializedData.writeInt32(1038967584);
        } else {
            fecVar.serializeToStream(outputSerializedData);
        }
        String str = a9cVar.message;
        if (str == null) {
            str = "";
        }
        outputSerializedData.writeString(str);
        String str2 = a9cVar.attachPath;
        outputSerializedData.writeString(str2 != null ? str2 : "");
        int size = a9cVar.entities.size();
        outputSerializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            a9cVar.entities.get(i).serializeToStream(outputSerializedData);
        }
    }

    public static u6a B(int i) {
        u6a u6aVar;
        u6a u6aVar2 = O[i];
        if (u6aVar2 != null) {
            return u6aVar2;
        }
        synchronized (u6a.class) {
            u6aVar = O[i];
            if (u6aVar == null) {
                u6a[] u6aVarArr = O;
                u6a u6aVar3 = new u6a(i);
                u6aVarArr[i] = u6aVar3;
                u6aVar = u6aVar3;
            }
        }
        return u6aVar;
    }

    public static String C(l5 l5Var, qnc qncVar, Bitmap[] bitmapArr, boolean z, boolean z2) {
        if (qncVar == null || qncVar.location == null) {
            return null;
        }
        PointF Y1 = nb2.Y1(qncVar.w, qncVar.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                sc4.I(l5Var.a);
                File M2 = sc4.M(qncVar, null, z2, true);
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
        return String.format(Locale.US, z ? "%d_%d@%d_%d_b" : "%d_%d@%d_%d", Long.valueOf(qncVar.location.volume_id), Integer.valueOf(qncVar.location.local_id), Integer.valueOf((int) (Y1.x / pm.p)), Integer.valueOf((int) (Y1.y / pm.p)));
    }

    public static long D() {
        long j = 0;
        while (j == 0) {
            j = Utilities.b.nextLong();
        }
        return j;
    }

    public static qnc F(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qnc qncVar = (qnc) arrayList.get(i);
            if (qncVar != null && !(qncVar instanceof tnc) && !(qncVar instanceof vnc) && qncVar.location != null) {
                if (qncVar instanceof znc) {
                    return qncVar;
                }
                ync yncVar = new ync();
                yncVar.type = qncVar.type;
                yncVar.w = qncVar.w;
                yncVar.h = qncVar.h;
                yncVar.size = qncVar.size;
                byte[] bArr = qncVar.bytes;
                yncVar.bytes = bArr;
                if (bArr == null) {
                    yncVar.bytes = new byte[0];
                }
                TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                yncVar.location = tL_fileLocation_layer82;
                TLRPC.FileLocation fileLocation = qncVar.location;
                tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                tL_fileLocation_layer82.local_id = fileLocation.local_id;
                tL_fileLocation_layer82.secret = fileLocation.secret;
                return yncVar;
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
    /* JADX WARN: Removed duplicated region for block: B:627:0x0f53  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x1066  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x1073  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x1082  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x108d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x1097  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x10a5  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x10a8  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x10e2  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x10f5  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x10fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x112b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:699:0x1168 A[LOOP:5: B:697:0x1160->B:699:0x1168, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0fa6  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0f44  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0ea9  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0e2f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x0fbb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x11df  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x11fc  */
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
    public static void J(ArrayList arrayList, final long j, boolean z, boolean z2, boolean z3, final l5 l5Var, long j2, final n57 n57Var, final foc focVar, final n57 n57Var2, final n57 n57Var3, final boolean z4, final int i, final int i2, final i0d i0dVar, final bu1 bu1Var, final j4a j4aVar, final long j3, final boolean z5, final long j4, final long j5, final s77 s77Var, final w80 w80Var, boolean z6, ya3 ya3Var, final boolean z7) {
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
        zp6 zp6Var;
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
        rsb rsbVar;
        String str17;
        String str18;
        t6a t6aVar;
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
        qnc qncVar;
        qnc m;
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
        t6a t6aVar2;
        int i13;
        int i14;
        qnc qncVar2;
        String str24;
        rsb rsbVar2;
        bmf bmfVar4;
        bmf bmfVar5;
        psb psbVar;
        int i15;
        int i16;
        TLRPC.FileLocation fileLocation;
        Bitmap decodeFile2;
        zp6 zp6Var2;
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
        rsb rsbVar3;
        String str43;
        File file3;
        rsb rsbVar4;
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
        t6a t6aVar3;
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
            t6a t6aVar4 = (t6a) arrayList7.get(i25);
            if (t6aVar4.c != null && t6aVar4.p && t6aVar4.q) {
                File file5 = new File(t6aVar4.c);
                File file6 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpeg");
                long j13 = t6aVar4.z;
                try {
                    if (TextUtils.isEmpty(t6aVar4.b)) {
                        m(0L, j13, file5, file6);
                        t6aVar4.c = file6.getAbsolutePath();
                        Pair N0 = pm.N0(file6);
                        if (((Integer) N0.first).intValue() != 0 && (decodeFile3 = BitmapFactory.decodeFile(file6.getAbsolutePath())) != null) {
                            int intValue = ((Integer) N0.second).intValue();
                            Matrix matrix = new Matrix();
                            matrix.postScale(intValue == 1 ? -1.0f : 1.0f, intValue == 2 ? -1.0f : 1.0f, decodeFile3.getWidth() / 2.0f, decodeFile3.getHeight() / 2.0f);
                            matrix.postRotate(((Integer) N0.first).intValue());
                            Bitmap createBitmap = Bitmap.createBitmap(decodeFile3, 0, 0, decodeFile3.getWidth(), decodeFile3.getHeight(), matrix, true);
                            File file7 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".jpeg");
                            createBitmap.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file7));
                            t6aVar4.c = file7.getAbsolutePath();
                            file6.delete();
                        }
                    } else {
                        t6aVar4.c = t6aVar4.b;
                    }
                    t6aVar4.k = null;
                    t6aVar4.o = false;
                    t6aVar4.p = false;
                } catch (Exception e) {
                    xc4.f(e);
                }
            }
            i25++;
        }
        boolean B = pth.B(j);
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
                t6a t6aVar5 = (t6a) arrayList7.get(i26);
                if (t6aVar5.l == null && !t6aVar5.o && t6aVar5.k == null) {
                    vp6 vp6Var = t6aVar5.y;
                    if (vp6Var != null && t6aVar5.x) {
                        vp6Var.l();
                        String str53 = t6aVar5.y.h;
                        if (str53 != null) {
                            t6aVar5.c = str53;
                        }
                    }
                    String str54 = t6aVar5.c;
                    if (str54 != null || (uri5 = t6aVar5.a) == null) {
                        str46 = str54;
                    } else {
                        str54 = pm.V0(uri5);
                        str46 = t6aVar5.a.toString();
                    }
                    if (str54 == null || t6aVar5.h > 0) {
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
                        if (arrayList7.size() > r5 || ((z15 && !w0(null, str54)) || !TextUtils.isEmpty(t6aVar5.d))) {
                            t6aVar5.s = r5;
                            str47 = null;
                            if (str54 != null) {
                                File file8 = new File(str54);
                                StringBuilder t = vd4.t(str46);
                                t.append(file8.length());
                                t.append(str52);
                                t.append(file8.lastModified());
                                str48 = t.toString();
                            } else {
                                str48 = str47;
                            }
                            if (z14 && t6aVar5.h == 0 && !z3) {
                                boolean z17 = t6aVar5.x;
                                int i27 = z17 ? !z14 ? 6 : 7 : !z14 ? 0 : 3;
                                if (t6aVar5.q) {
                                    i24 = z17 ? 6 : 0;
                                } else {
                                    if (t6aVar5.p) {
                                        if (z17) {
                                            i24 = 8;
                                        } else {
                                            i27 = 2;
                                        }
                                    }
                                    i02 = hg7.c0(l5Var3.a).i0(i27, str48);
                                    if (i02 != null) {
                                        Object obj17 = i02[0];
                                        if (obj17 instanceof TLRPC.TL_photo) {
                                            TLRPC.TL_photo tL_photo5 = (TLRPC.TL_photo) obj17;
                                            str50 = (String) i02[1];
                                            r3 = tL_photo5;
                                            if (r3 == 0 && t6aVar5.a != null && (i03 = hg7.c0(l5Var3.a).i0(i27, pm.V0(t6aVar5.a))) != null) {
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
                                            t6aVar3 = t6aVar5;
                                            v(l5Var3, z16, tL_photo4, t6aVar5.c, t6aVar5.a, 0L, t6aVar5.x);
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
                                    t6aVar3 = t6aVar5;
                                    v(l5Var3, z16, tL_photo4, t6aVar5.c, t6aVar5.a, 0L, t6aVar5.x);
                                }
                                i27 = i24;
                                i02 = hg7.c0(l5Var3.a).i0(i27, str48);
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
                                t6aVar3 = t6aVar5;
                                v(l5Var3, z16, tL_photo4, t6aVar5.c, t6aVar5.a, 0L, t6aVar5.x);
                            } else {
                                str44 = str51;
                                str45 = str52;
                                t6aVar3 = t6aVar5;
                                z16 = z14;
                                i23 = i26;
                                tL_photo4 = null;
                                str49 = null;
                            }
                            boolean z18 = z16;
                            r6a r6aVar = new r6a();
                            hashMap5.put(t6aVar3, r6aVar);
                            if (tL_photo4 != null) {
                                r6aVar.b = str49;
                                r6aVar.a = tL_photo4;
                                l5Var3 = l5Var;
                                B = z18;
                            } else {
                                r6aVar.c = new CountDownLatch(1);
                                ThreadPoolExecutor threadPoolExecutor = N;
                                uc7 uc7Var = new uc7((Object) r6aVar, (Object) l5Var, (Object) t6aVar3, z18, (byte) 14);
                                l5Var3 = l5Var;
                                B = z18;
                                threadPoolExecutor.execute(uc7Var);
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
                    if (!uo5.Z(t6aVar5.a, t6aVar5.c)) {
                        if (str54 == null && (uri4 = t6aVar5.a) != null && (MediaController.F(uri4) || (z15 = MediaController.L(t6aVar5.a)))) {
                            boolean z19 = true;
                            if (arrayList7.size() > 1) {
                                str47 = null;
                            } else if (z15) {
                                str47 = null;
                            } else {
                                str47 = null;
                            }
                            t6aVar5.s = z19;
                            if (str54 != null) {
                            }
                            if (z14) {
                            }
                            str44 = str51;
                            str45 = str52;
                            t6aVar3 = t6aVar5;
                            z16 = z14;
                            i23 = i26;
                            tL_photo4 = null;
                            str49 = null;
                            boolean z182 = z16;
                            r6a r6aVar2 = new r6a();
                            hashMap5.put(t6aVar3, r6aVar2);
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
                        t6aVar3 = t6aVar5;
                        z16 = z14;
                        i23 = i26;
                        tL_photo4 = null;
                        str49 = null;
                        boolean z1822 = z16;
                        r6a r6aVar22 = new r6a();
                        hashMap5.put(t6aVar3, r6aVar22);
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
            final t6a t6aVar6 = (t6a) arrayList7.get(i29);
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
                zp6Var = t6aVar6.l;
                i4 = i29;
                arrayList2 = arrayList8;
                ArrayList arrayList13 = arrayList9;
                hashMap2 = hashMap;
                i5 = size2;
                ArrayList arrayList14 = arrayList10;
                if (zp6Var == null && t6aVar6.k == null) {
                    ArrayList arrayList15 = arrayList11;
                    String str58 = str;
                    if (zp6Var.H) {
                        HashMap hashMap6 = new HashMap();
                        dsb dsbVar = t6aVar6.l.J;
                        if (dsbVar instanceof rsb) {
                            rsbVar3 = (rsb) dsbVar;
                            sc4.I(l5Var3.a);
                            file2 = sc4.N(rsbVar3, true);
                        } else {
                            file2 = new File(sc4.B(4), Utilities.a(t6aVar6.l.C) + "." + uo5.x(t6aVar6.l.C, "jpg"));
                            rsbVar3 = null;
                        }
                        if (rsbVar3 == null) {
                            rsb rsbVar5 = new rsb();
                            str43 = str2;
                            rsbVar5.id = 0L;
                            rsbVar5.file_reference = new byte[0];
                            rsbVar5.date = ConnectionsManager.getInstance(l5Var3.a).getCurrentTime();
                            jsb jsbVar = new jsb();
                            jsbVar.file_name = "animation.gif";
                            rsbVar5.attributes.add(jsbVar);
                            rsbVar5.size = t6aVar6.l.G;
                            rsbVar5.dc_id = 0;
                            if (z || !file2.toString().endsWith("mp4")) {
                                rsbVar5.mime_type = "image/gif";
                            } else {
                                rsbVar5.mime_type = "video/mp4";
                                rsbVar5.attributes.add(new fsb());
                            }
                            if (file2.exists()) {
                                file3 = file2;
                            } else {
                                file3 = null;
                                file2 = null;
                            }
                            if (file2 == null) {
                                file4 = new File(sc4.B(4), Utilities.a(t6aVar6.l.D) + "." + uo5.x(t6aVar6.l.D, "jpg"));
                                if (!file4.exists()) {
                                    file4 = null;
                                }
                            } else {
                                file4 = file2;
                            }
                            if (file4 != null) {
                                if (!B) {
                                    try {
                                        if (t6aVar6.h == 0) {
                                            i22 = jq7.q5;
                                            if (file4.getAbsolutePath().endsWith("mp4")) {
                                                String absolutePath = file4.getAbsolutePath();
                                                float f = i22;
                                                H = uo5.H(absolutePath, null, f, f, true);
                                            } else {
                                                H = q(1, file4.getAbsolutePath());
                                            }
                                            if (H != null) {
                                                float f2 = i22;
                                                qnc W = uo5.W(H, f2, f2, i22 > 90 ? 80 : 55, B);
                                                if (W != null) {
                                                    rsbVar5.thumbs.add(W);
                                                    rsbVar5.flags |= 1;
                                                }
                                                H.recycle();
                                            }
                                        }
                                    } catch (Exception e2) {
                                        xc4.f(e2);
                                    }
                                }
                                i22 = 90;
                                if (file4.getAbsolutePath().endsWith("mp4")) {
                                }
                                if (H != null) {
                                }
                            }
                            if (rsbVar5.thumbs.isEmpty()) {
                                unc uncVar = new unc();
                                zp6 zp6Var3 = t6aVar6.l;
                                uncVar.w = zp6Var3.E;
                                uncVar.h = zp6Var3.F;
                                uncVar.size = 0;
                                uncVar.location = new TLRPC.TL_fileLocationUnavailable();
                                uncVar.type = "x";
                                rsbVar5.thumbs.add(uncVar);
                                rsbVar5.flags |= 1;
                            }
                            rsbVar4 = rsbVar5;
                        } else {
                            str43 = str2;
                            file3 = file2;
                            rsbVar4 = rsbVar3;
                        }
                        String str59 = t6aVar6.l.C;
                        if (file3 != null) {
                            str59 = file3.toString();
                        }
                        String str60 = str59;
                        String str61 = t6aVar6.l.C;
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
                        pm.h3(new j5a(n57Var, focVar, l5Var, rsbVar4, str60, hashMap6, t6aVar6, j, n57Var2, n57Var3, z4, i, i2, i0dVar, bu1Var, j4aVar, z20, j3, z5, j4, j5, s77Var, w80Var));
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
                        TLRPC.Photo photo = zp6Var.K;
                        TLRPC.TL_photo tL_photo6 = photo instanceof TLRPC.TL_photo ? (TLRPC.TL_photo) photo : null;
                        if (tL_photo6 == null) {
                            File file9 = new File(sc4.B(4), Utilities.a(t6aVar6.l.C) + "." + uo5.x(t6aVar6.l.C, "jpg"));
                            if (!file9.exists() || file9.length() == 0) {
                                uri3 = null;
                            } else {
                                u6a B2 = B(l5Var3.a);
                                String file10 = file9.toString();
                                uri3 = null;
                                tL_photo6 = B2.z(file10, null, false);
                                if (tL_photo6 != null) {
                                    z13 = false;
                                    if (tL_photo6 == null) {
                                        File file11 = new File(sc4.B(4), Utilities.a(t6aVar6.l.D) + "." + uo5.x(t6aVar6.l.D, "jpg"));
                                        if (file11.exists()) {
                                            tL_photo6 = B(l5Var3.a).z(file11.toString(), uri3, false);
                                        }
                                        if (tL_photo6 == null) {
                                            tL_photo6 = new TLRPC.TL_photo();
                                            tL_photo6.date = ConnectionsManager.getInstance(l5Var3.a).getCurrentTime();
                                            tL_photo6.file_reference = new byte[0];
                                            unc uncVar2 = new unc();
                                            zp6 zp6Var4 = t6aVar6.l;
                                            uncVar2.w = zp6Var4.E;
                                            uncVar2.h = zp6Var4.F;
                                            uncVar2.size = 0;
                                            uncVar2.location = new TLRPC.TL_fileLocationUnavailable();
                                            uncVar2.type = "x";
                                            tL_photo6.sizes.add(uncVar2);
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
                        String str62 = t6aVar6.l.C;
                        if (str62 != null) {
                            hashMap7.put("originalPath", str62);
                        }
                        if (z2) {
                            int i30 = i3 + 1;
                            hashMap7.put("groupId", String.valueOf(j7));
                            if (z6) {
                                i21 = i4;
                            } else {
                                if (w80Var == null && i30 == 10) {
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
                        pm.h3(new Runnable() { // from class: k5a
                            @Override // java.lang.Runnable
                            public final void run() {
                                n57 n57Var4 = n57.this;
                                foc focVar2 = focVar;
                                l5 l5Var4 = l5Var;
                                TLRPC.TL_photo tL_photo8 = tL_photo7;
                                boolean z22 = z21;
                                t6a t6aVar7 = t6aVar6;
                                HashMap hashMap8 = hashMap7;
                                if (n57Var4 != null || focVar2 != null) {
                                    u6a.B(l5Var4.a).s(n57Var4, focVar2, tL_photo8, null, null, z22 ? t6aVar7.l.C : null, null, hashMap8, false, t6aVar7.u, null);
                                    return;
                                }
                                s6a g = s6a.g(null, t6aVar7.d, null, tL_photo8, null, null, null, null, null, null, j, z22 ? t6aVar7.l.C : null, n57Var2, n57Var3, null, true, null, t6aVar7.i, null, hashMap8, z4, i, i2, t6aVar7.h, null, null, false, t6aVar7.u);
                                g.H = i0dVar;
                                g.J = bu1Var;
                                g.K = j4aVar;
                                g.Q = j3;
                                g.L = z5;
                                g.S = j4;
                                g.T = j5;
                                g.V = s77Var;
                                g.k = t6aVar7.B;
                                g.j = w80Var;
                                u6a.B(l5Var4.a).q0(g);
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
                    if ((t6aVar6.o && t6aVar6.k == null) || (t6aVar6.p && t6aVar6.q)) {
                        String str63 = t6aVar6.c;
                        if (str63 != null || (uri2 = t6aVar6.a) == null) {
                            str25 = str63;
                            str26 = str25;
                        } else {
                            str26 = (Build.VERSION.SDK_INT < 30 || !"content".equals(uri2.getScheme())) ? pm.V0(t6aVar6.a) : null;
                            str25 = t6aVar6.a.toString();
                        }
                        if (ya3Var == null || t6aVar6.a == null || !ya3Var.K().hasMimeType("image/png")) {
                            str27 = "";
                            str28 = str25;
                            str29 = str7;
                            str30 = str6;
                        } else {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                InputStream openInputStream = a.b.getContentResolver().openInputStream(t6aVar6.a);
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                                    StringBuilder sb = new StringBuilder();
                                    str30 = str6;
                                    try {
                                        sb.append(str30);
                                        sb.append(yda.p());
                                        str29 = str7;
                                        try {
                                            sb.append(str29);
                                            str27 = "";
                                            try {
                                                str28 = str25;
                                                try {
                                                    File file12 = new File(sc4.B(4), sb.toString());
                                                    fileOutputStream = new FileOutputStream(file12);
                                                    try {
                                                        decodeStream.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
                                                        yda.z();
                                                        t6aVar6.a = Uri.fromFile(file12);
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
                                                            xc4.f(th);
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
                                                    xc4.f(th);
                                                    if (inputStream != null) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str28 = str25;
                                                inputStream = openInputStream;
                                                fileOutputStream = null;
                                                xc4.f(th);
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
                            if (!uo5.Z(t6aVar6.a, t6aVar6.c)) {
                                if (t6aVar6.s || str26 == null) {
                                    str31 = str3;
                                } else {
                                    str31 = str3;
                                    if ((str26.endsWith(str31) || str26.endsWith(str29)) && t6aVar6.h <= 0) {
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
                                            arrayList6.add(t6aVar6.a);
                                            arrayList11.add(t6aVar6.d);
                                            arrayList17.add(t6aVar6.i);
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
                                                StringBuilder t2 = vd4.t(str33);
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
                                                r6a r6aVar3 = (r6a) hashMap3.get(t6aVar6);
                                                TLRPC.TL_photo tL_photo8 = r6aVar3.a;
                                                String str64 = r6aVar3.b;
                                                if (tL_photo8 == null) {
                                                    try {
                                                        r6aVar3.c.await();
                                                    } catch (Exception e3) {
                                                        xc4.f(e3);
                                                    }
                                                    tL_photo3 = r6aVar3.a;
                                                    str40 = r6aVar3.b;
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
                                                if (z9 || t6aVar6.h != 0 || z3) {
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
                                                    int i32 = t6aVar6.x ? !z9 ? 6 : 7 : !z9 ? 0 : 3;
                                                    Object[] i04 = hg7.c0(l5Var3.a).i0(i32, str35);
                                                    String str65 = str35;
                                                    if (i04 != null) {
                                                        Object obj18 = i04[0];
                                                        hashMap3 = hashMap3;
                                                        if (obj18 instanceof TLRPC.TL_photo) {
                                                            tL_photo = (TLRPC.TL_photo) obj18;
                                                            i18 = 1;
                                                            str41 = (String) i04[1];
                                                            if (tL_photo == null && t6aVar6.a != null && (i0 = hg7.c0(l5Var3.a).i0(i32, pm.V0(t6aVar6.a))) != null) {
                                                                obj15 = i0[0];
                                                                if (obj15 instanceof TLRPC.TL_photo) {
                                                                    tL_photo = (TLRPC.TL_photo) obj15;
                                                                    str39 = (String) i0[i18];
                                                                    String str66 = t6aVar6.c;
                                                                    Uri uri6 = t6aVar6.a;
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
                                                            String str662 = t6aVar6.c;
                                                            Uri uri62 = t6aVar6.a;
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
                                                    String str6622 = t6aVar6.c;
                                                    Uri uri622 = t6aVar6.a;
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
                                                    TLRPC.TL_photo z22 = B(l5Var3.a).z(t6aVar6.c, t6aVar6.a, false);
                                                    if (z9 && t6aVar6.r) {
                                                        new File(t6aVar6.c).delete();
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
                                                ArrayList arrayList18 = t6aVar6.j;
                                                ?? r0 = (arrayList18 == null || arrayList18.isEmpty()) ? 0 : i17;
                                                tL_photo2.has_stickers = r0;
                                                if (r0 != 0) {
                                                    SerializedData serializedData = new SerializedData((t6aVar6.j.size() * 20) + 4);
                                                    serializedData.writeInt32(t6aVar6.j.size());
                                                    for (int i33 = 0; i33 < t6aVar6.j.size(); i33++) {
                                                        ((hzb) t6aVar6.j.get(i33)).serializeToStream(serializedData);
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
                                                        xc4.f(e4);
                                                    }
                                                }
                                                qnc w = sc4.w(pm.b1(t6aVar6.x), tL_photo2.sizes);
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
                                                        if (w80Var == null && i28 == 10) {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        } else {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        }
                                                        hashMap8.put(obj12, obj11);
                                                        j12 = 0;
                                                        final boolean z23 = t6aVar6.x;
                                                        i6 = i20;
                                                        final String str67 = str40;
                                                        str42 = str37;
                                                        l5Var3 = l5Var;
                                                        pm.h3(new Runnable() { // from class: m5a
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                Bitmap[] bitmapArr2 = bitmapArr;
                                                                if (bitmapArr2[0] != null) {
                                                                    String[] strArr2 = strArr;
                                                                    if (strArr2[0] != null) {
                                                                        uo5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                                    }
                                                                }
                                                                n57 n57Var4 = n57Var;
                                                                foc focVar2 = focVar;
                                                                l5 l5Var4 = l5Var;
                                                                TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                                HashMap hashMap9 = hashMap8;
                                                                t6a t6aVar7 = t6aVar6;
                                                                String str68 = str67;
                                                                if (n57Var4 != null || focVar2 != null) {
                                                                    u6a.B(l5Var4.a).s(n57Var4, focVar2, tL_photo9, null, null, null, null, hashMap9, false, t6aVar7.u, str68);
                                                                    return;
                                                                }
                                                                s6a g = s6a.g(null, t6aVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, n57Var2, n57Var3, null, true, null, t6aVar7.i, null, hashMap9, z4, i, i2, t6aVar7.h, str68, null, z7, t6aVar7.u);
                                                                g.H = i0dVar;
                                                                g.J = bu1Var;
                                                                g.K = j4aVar;
                                                                g.Q = j3;
                                                                g.L = z5;
                                                                g.R = t6aVar7.w;
                                                                g.k = t6aVar7.B;
                                                                g.S = j4;
                                                                g.T = j5;
                                                                g.V = s77Var;
                                                                g.U = z23;
                                                                g.j = w80Var;
                                                                u6a.B(l5Var4.a).q0(g);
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
                                                final boolean z232 = t6aVar6.x;
                                                i6 = i20;
                                                final String str672 = str40;
                                                str42 = str37;
                                                l5Var3 = l5Var;
                                                pm.h3(new Runnable() { // from class: m5a
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Bitmap[] bitmapArr2 = bitmapArr;
                                                        if (bitmapArr2[0] != null) {
                                                            String[] strArr2 = strArr;
                                                            if (strArr2[0] != null) {
                                                                uo5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                            }
                                                        }
                                                        n57 n57Var4 = n57Var;
                                                        foc focVar2 = focVar;
                                                        l5 l5Var4 = l5Var;
                                                        TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                        HashMap hashMap9 = hashMap8;
                                                        t6a t6aVar7 = t6aVar6;
                                                        String str68 = str672;
                                                        if (n57Var4 != null || focVar2 != null) {
                                                            u6a.B(l5Var4.a).s(n57Var4, focVar2, tL_photo9, null, null, null, null, hashMap9, false, t6aVar7.u, str68);
                                                            return;
                                                        }
                                                        s6a g = s6a.g(null, t6aVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, n57Var2, n57Var3, null, true, null, t6aVar7.i, null, hashMap9, z4, i, i2, t6aVar7.h, str68, null, z7, t6aVar7.u);
                                                        g.H = i0dVar;
                                                        g.J = bu1Var;
                                                        g.K = j4aVar;
                                                        g.Q = j3;
                                                        g.L = z5;
                                                        g.R = t6aVar7.w;
                                                        g.k = t6aVar7.B;
                                                        g.S = j4;
                                                        g.T = j5;
                                                        g.V = s77Var;
                                                        g.U = z232;
                                                        g.j = w80Var;
                                                        u6a.B(l5Var4.a).q0(g);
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
                                                arrayList5.add(t6aVar6.a);
                                                arrayList11.add(t6aVar6.d);
                                                arrayList19.add(t6aVar6.i);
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
                                if (t6aVar6.s || str26 != null || (uri = t6aVar6.a) == null) {
                                    str7 = str29;
                                } else {
                                    boolean F = MediaController.F(uri);
                                    Uri uri7 = t6aVar6.a;
                                    str7 = str29;
                                    if (F) {
                                        String uri8 = uri7.toString();
                                        str57 = "gif";
                                        str32 = MediaController.o(-1L, t6aVar6.a, "gif");
                                        z12 = true;
                                        str33 = uri8;
                                        if (z12) {
                                        }
                                    } else if (MediaController.L(uri7)) {
                                        str33 = t6aVar6.a.toString();
                                        str57 = "webp";
                                        str32 = MediaController.o(-1L, t6aVar6.a, "webp");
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
                        str57 = str26 != null ? sc4.F(new File(str26)) : str27;
                        str32 = str26;
                        str33 = str28;
                        z12 = true;
                        if (z12) {
                        }
                    } else {
                        str8 = str4;
                        i6 = i4;
                        if (z) {
                            bmf bmfVar6 = t6aVar6.k;
                            if (bmfVar6 == null) {
                                bmfVar6 = n(t6aVar6.z, t6aVar6.c);
                            }
                            bmfVar = bmfVar6;
                        } else {
                            bmfVar = null;
                        }
                        if ((!z || (bmfVar == null && !t6aVar6.c.endsWith("mp4"))) && !t6aVar6.p) {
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
                            arrayList8.add(t6aVar6.c);
                            arrayList9.add(t6aVar6.c);
                            arrayList3.add(t6aVar6.a);
                            arrayList11.add(t6aVar6.d);
                            arrayList21.add(t6aVar6.i);
                            arrayList12 = arrayList21;
                            arrayList10 = arrayList3;
                        } else {
                            String str69 = t6aVar6.c;
                            if (str69 == null && (zp6Var2 = t6aVar6.l) != null) {
                                if (zp6Var2.K instanceof TLRPC.TL_photo) {
                                    sc4.I(l5Var3.a);
                                    str69 = sc4.N(t6aVar6.l.K, true).getAbsolutePath();
                                    t6aVar6.c = str69;
                                } else {
                                    str69 = new File(sc4.B(4), Utilities.a(t6aVar6.l.C) + "." + uo5.x(t6aVar6.l.C, "jpg")).getAbsolutePath();
                                    t6aVar6.c = str69;
                                }
                            }
                            String str70 = str69;
                            File file14 = new File(str70);
                            StringBuilder t3 = vd4.t(str70);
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
                                    StringBuilder l = b50.l(sb2, str8);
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
                            if (z9 || t6aVar6.h != 0 || z3 || !(bmfVar == null || (bmfVar.B == null && bmfVar.C == null && bmfVar.H == null && bmfVar.I == null))) {
                                l5Var2 = l5Var;
                            } else {
                                l5Var2 = l5Var;
                                Object[] i05 = hg7.c0(l5Var2.a).i0(!z9 ? 2 : 5, str71);
                                if (i05 != null) {
                                    Object obj19 = i05[0];
                                    if (obj19 instanceof rsb) {
                                        String str72 = (String) i05[1];
                                        String str73 = t6aVar6.c;
                                        str11 = str71;
                                        str14 = ".";
                                        str13 = "video/mp4";
                                        obj = "1";
                                        file = file14;
                                        str15 = str8;
                                        str12 = str70;
                                        rsbVar = (rsb) obj19;
                                        obj2 = "originalPath";
                                        bmfVar2 = bmfVar;
                                        j10 = j9;
                                        str16 = "mp4";
                                        z11 = z9;
                                        v(l5Var2, z11, rsbVar, str73, null, j10, false);
                                        str17 = str72;
                                        if (rsbVar != null) {
                                            if (t6aVar6.c == null || !t6aVar6.p) {
                                                z9 = z11;
                                                str18 = str17;
                                                obj9 = "parentObject";
                                                obj10 = "masks";
                                                str20 = str5;
                                                str21 = str6;
                                            } else {
                                                File file15 = new File(t6aVar6.c);
                                                File B3 = sc4.B(4);
                                                z9 = z11;
                                                str21 = str6;
                                                StringBuilder sb4 = new StringBuilder(str21);
                                                sb4.append(yda.p());
                                                str18 = str17;
                                                str20 = str5;
                                                sb4.append(str20);
                                                File file16 = new File(B3, sb4.toString());
                                                File file17 = new File(sc4.B(4), str21 + yda.p() + ".mp4");
                                                long j18 = t6aVar6.z;
                                                try {
                                                    m(j18, file15.length(), file15, file17);
                                                    str23 = file17.getAbsolutePath();
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    obj9 = "parentObject";
                                                }
                                                try {
                                                    t6aVar6.c = str23;
                                                    if (TextUtils.isEmpty(t6aVar6.b)) {
                                                        m(0L, j18, file15, file16);
                                                        t6aVar6.f = file16.getAbsolutePath();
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
                                                                xc4.f(e);
                                                                String str74 = t6aVar6.e;
                                                                if (str74 == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                str24 = null;
                                                                rsbVar2 = new rsb();
                                                                rsbVar2.file_reference = new byte[i14];
                                                                if (qncVar2 != null) {
                                                                }
                                                                bmfVar4 = t6aVar2.k;
                                                                if (bmfVar4 == null) {
                                                                }
                                                                rsbVar2.mime_type = str13;
                                                                l5Var2.e().u(false);
                                                                bmfVar5 = t6aVar2.k;
                                                                if (bmfVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                rsbVar2.attributes.add(psbVar);
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(t6aVar2.c, psbVar, null);
                                                                str12 = str23;
                                                                t6aVar = t6aVar2;
                                                                rsbVar = rsbVar2;
                                                                str22 = str24;
                                                                m = uo5.m(t6aVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (t6aVar.p) {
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
                                                                final qnc qncVar3 = m;
                                                                str9 = str21;
                                                                str5 = str20;
                                                                i6 = i8;
                                                                final Bitmap bitmap2 = bitmap;
                                                                final t6a t6aVar7 = t6aVar;
                                                                final rsb rsbVar6 = rsbVar;
                                                                final String str76 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str77 = str12;
                                                                l5Var3 = l5Var;
                                                                pm.h3(new Runnable() { // from class: l5a
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap2;
                                                                        if (bitmap3 != null && (str78 = str76) != null) {
                                                                            uo5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        n57 n57Var4 = n57Var;
                                                                        foc focVar2 = focVar;
                                                                        l5 l5Var4 = l5Var;
                                                                        bmf bmfVar7 = bmfVar3;
                                                                        rsb rsbVar7 = rsbVar6;
                                                                        String str79 = str77;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        t6a t6aVar8 = t6aVar7;
                                                                        String str80 = str75;
                                                                        if (n57Var4 != null || focVar2 != null) {
                                                                            u6a.B(l5Var4.a).s(n57Var4, focVar2, null, bmfVar7, rsbVar7, str79, null, hashMap9, false, t6aVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        s6a c = s6a.c(rsbVar7, bmfVar7, str79, j, n57Var2, n57Var3, t6aVar8.d, t6aVar8.i, hashMap9, z4, i, i2, t6aVar8.h, str80, t6aVar8.u);
                                                                        c.H = i0dVar;
                                                                        c.J = bu1Var;
                                                                        c.K = j4aVar;
                                                                        c.Q = j3;
                                                                        c.L = z5;
                                                                        c.R = t6aVar8.w;
                                                                        c.k = t6aVar8.B;
                                                                        c.o = qncVar3;
                                                                        c.S = j4;
                                                                        c.T = j5;
                                                                        c.V = s77Var;
                                                                        c.W = t6aVar8.p;
                                                                        c.X = t6aVar8.A / 1000;
                                                                        c.j = w80Var;
                                                                        u6a.B(l5Var4.a).q0(c);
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
                                                                File file18 = new File(sc4.B(4), str21 + yda.p() + str20);
                                                                createBitmap2.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file18));
                                                                t6aVar6.f = file18.getAbsolutePath();
                                                                file16.delete();
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                str23 = str12;
                                                                xc4.f(e);
                                                                String str742 = t6aVar6.e;
                                                                if (str742 == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                str24 = null;
                                                                rsbVar2 = new rsb();
                                                                rsbVar2.file_reference = new byte[i14];
                                                                if (qncVar2 != null) {
                                                                }
                                                                bmfVar4 = t6aVar2.k;
                                                                if (bmfVar4 == null) {
                                                                }
                                                                rsbVar2.mime_type = str13;
                                                                l5Var2.e().u(false);
                                                                bmfVar5 = t6aVar2.k;
                                                                if (bmfVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                rsbVar2.attributes.add(psbVar);
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(t6aVar2.c, psbVar, null);
                                                                str12 = str23;
                                                                t6aVar = t6aVar2;
                                                                rsbVar = rsbVar2;
                                                                str22 = str24;
                                                                m = uo5.m(t6aVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                if (bmfVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (t6aVar.p) {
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
                                                                final qnc qncVar32 = m;
                                                                str9 = str21;
                                                                str5 = str20;
                                                                i6 = i8;
                                                                final Bitmap bitmap22 = bitmap;
                                                                final t6a t6aVar72 = t6aVar;
                                                                final rsb rsbVar62 = rsbVar;
                                                                final String str762 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str772 = str12;
                                                                l5Var3 = l5Var;
                                                                pm.h3(new Runnable() { // from class: l5a
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap22;
                                                                        if (bitmap3 != null && (str78 = str762) != null) {
                                                                            uo5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        n57 n57Var4 = n57Var;
                                                                        foc focVar2 = focVar;
                                                                        l5 l5Var4 = l5Var;
                                                                        bmf bmfVar7 = bmfVar3;
                                                                        rsb rsbVar7 = rsbVar62;
                                                                        String str79 = str772;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        t6a t6aVar8 = t6aVar72;
                                                                        String str80 = str752;
                                                                        if (n57Var4 != null || focVar2 != null) {
                                                                            u6a.B(l5Var4.a).s(n57Var4, focVar2, null, bmfVar7, rsbVar7, str79, null, hashMap9, false, t6aVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        s6a c = s6a.c(rsbVar7, bmfVar7, str79, j, n57Var2, n57Var3, t6aVar8.d, t6aVar8.i, hashMap9, z4, i, i2, t6aVar8.h, str80, t6aVar8.u);
                                                                        c.H = i0dVar;
                                                                        c.J = bu1Var;
                                                                        c.K = j4aVar;
                                                                        c.Q = j3;
                                                                        c.L = z5;
                                                                        c.R = t6aVar8.w;
                                                                        c.k = t6aVar8.B;
                                                                        c.o = qncVar32;
                                                                        c.S = j4;
                                                                        c.T = j5;
                                                                        c.V = s77Var;
                                                                        c.W = t6aVar8.p;
                                                                        c.X = t6aVar8.A / 1000;
                                                                        c.j = w80Var;
                                                                        u6a.B(l5Var4.a).q0(c);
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
                                                        t6aVar6.f = t6aVar6.b;
                                                    }
                                                    str12 = str23;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                    xc4.f(e);
                                                    String str7422 = t6aVar6.e;
                                                    if (str7422 == null) {
                                                    }
                                                    if (decodeFile == null) {
                                                        decodeFile = q(1, t6aVar6.c);
                                                    }
                                                    if (decodeFile == null) {
                                                    }
                                                    str24 = null;
                                                    rsbVar2 = new rsb();
                                                    rsbVar2.file_reference = new byte[i14];
                                                    if (qncVar2 != null) {
                                                    }
                                                    bmfVar4 = t6aVar2.k;
                                                    if (bmfVar4 == null) {
                                                    }
                                                    rsbVar2.mime_type = str13;
                                                    l5Var2.e().u(false);
                                                    bmfVar5 = t6aVar2.k;
                                                    if (bmfVar5 != null) {
                                                    }
                                                    if (z9) {
                                                    }
                                                    rsbVar2.attributes.add(psbVar);
                                                    if (bmfVar3 != null) {
                                                    }
                                                    if (file.exists()) {
                                                    }
                                                    w(t6aVar2.c, psbVar, null);
                                                    str12 = str23;
                                                    t6aVar = t6aVar2;
                                                    rsbVar = rsbVar2;
                                                    str22 = str24;
                                                    m = uo5.m(t6aVar.f);
                                                    if (m == null) {
                                                    }
                                                    if (bmfVar3 != null) {
                                                    }
                                                    if (bmfVar3 != null) {
                                                    }
                                                    hashMap4 = new HashMap();
                                                    hashMap4.put(obj8, str11);
                                                    if (t6aVar.p) {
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
                                                    final qnc qncVar322 = m;
                                                    str9 = str21;
                                                    str5 = str20;
                                                    i6 = i8;
                                                    final Bitmap bitmap222 = bitmap;
                                                    final t6a t6aVar722 = t6aVar;
                                                    final rsb rsbVar622 = rsbVar;
                                                    final String str7622 = str22;
                                                    i7 = i5;
                                                    str10 = str15;
                                                    final String str7722 = str12;
                                                    l5Var3 = l5Var;
                                                    pm.h3(new Runnable() { // from class: l5a
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            String str78;
                                                            Bitmap bitmap3 = bitmap222;
                                                            if (bitmap3 != null && (str78 = str7622) != null) {
                                                                uo5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                            }
                                                            n57 n57Var4 = n57Var;
                                                            foc focVar2 = focVar;
                                                            l5 l5Var4 = l5Var;
                                                            bmf bmfVar7 = bmfVar3;
                                                            rsb rsbVar7 = rsbVar622;
                                                            String str79 = str7722;
                                                            HashMap hashMap9 = hashMap4;
                                                            t6a t6aVar8 = t6aVar722;
                                                            String str80 = str7522;
                                                            if (n57Var4 != null || focVar2 != null) {
                                                                u6a.B(l5Var4.a).s(n57Var4, focVar2, null, bmfVar7, rsbVar7, str79, null, hashMap9, false, t6aVar8.u, str80);
                                                                return;
                                                            }
                                                            s6a c = s6a.c(rsbVar7, bmfVar7, str79, j, n57Var2, n57Var3, t6aVar8.d, t6aVar8.i, hashMap9, z4, i, i2, t6aVar8.h, str80, t6aVar8.u);
                                                            c.H = i0dVar;
                                                            c.J = bu1Var;
                                                            c.K = j4aVar;
                                                            c.Q = j3;
                                                            c.L = z5;
                                                            c.R = t6aVar8.w;
                                                            c.k = t6aVar8.B;
                                                            c.o = qncVar322;
                                                            c.S = j4;
                                                            c.T = j5;
                                                            c.V = s77Var;
                                                            c.W = t6aVar8.p;
                                                            c.X = t6aVar8.A / 1000;
                                                            c.j = w80Var;
                                                            u6a.B(l5Var4.a).q0(c);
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
                                            String str74222 = t6aVar6.e;
                                            decodeFile = str74222 == null ? BitmapFactory.decodeFile(str74222) : null;
                                            if (decodeFile == null && (decodeFile = r(t6aVar6.c, j10, null, false)) == null) {
                                                decodeFile = q(1, t6aVar6.c);
                                            }
                                            if (decodeFile == null) {
                                                int max = (z9 || t6aVar6.h != 0) ? 90 : Math.max(decodeFile.getWidth(), decodeFile.getHeight());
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
                                                t6aVar2 = t6aVar6;
                                                bitmap = decodeFile;
                                                qncVar2 = uo5.U(null, bitmap, compressFormat2, f3, f3, i34, z9, 0, 0, false);
                                                if (qncVar2 == null || qncVar2.location == null) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = 0;
                                                    str24 = C(l5Var2, qncVar2, null, true, false);
                                                    rsbVar2 = new rsb();
                                                    rsbVar2.file_reference = new byte[i14];
                                                    if (qncVar2 != null) {
                                                        rsbVar2.thumbs.add(qncVar2);
                                                        rsbVar2.flags |= 1;
                                                    }
                                                    bmfVar4 = t6aVar2.k;
                                                    if (bmfVar4 == null && bmfVar4.O) {
                                                        rsbVar2.mime_type = "video/webm";
                                                    } else {
                                                        rsbVar2.mime_type = str13;
                                                    }
                                                    l5Var2.e().u(false);
                                                    bmfVar5 = t6aVar2.k;
                                                    if (bmfVar5 != null && bmfVar5.O) {
                                                        rsbVar2.attributes.add(new fsb());
                                                        msb msbVar = new msb();
                                                        msbVar.alt = "👍";
                                                        msbVar.stickerset = new j5c();
                                                        rsbVar2.attributes.add(msbVar);
                                                        if (qncVar2 != null && (fileLocation = qncVar2.location) != null) {
                                                            Locale locale = Locale.US;
                                                            str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                        }
                                                    }
                                                    if (z9) {
                                                        psbVar = new qsb((byte) 0);
                                                    } else {
                                                        psbVar = new psb();
                                                        psbVar.supports_streaming = true;
                                                    }
                                                    rsbVar2.attributes.add(psbVar);
                                                    if (bmfVar3 != null || (!bmfVar3.b() && t6aVar2.o)) {
                                                        if (file.exists()) {
                                                            rsbVar2.size = (int) file.length();
                                                        }
                                                        w(t6aVar2.c, psbVar, null);
                                                    } else {
                                                        if (t6aVar2.o && bmfVar3.u) {
                                                            w(t6aVar2.c, psbVar, bmfVar3);
                                                            bmfVar3.h = psbVar.w;
                                                            bmfVar3.i = psbVar.h;
                                                        } else {
                                                            psbVar.duration = (int) (bmfVar3.r / 1000);
                                                        }
                                                        int i35 = bmfVar3.g;
                                                        op6 op6Var = bmfVar3.I;
                                                        if (op6Var != null) {
                                                            i15 = op6Var.i;
                                                            i16 = op6Var.j;
                                                        } else {
                                                            i15 = bmfVar3.k;
                                                            i16 = bmfVar3.l;
                                                        }
                                                        if (i35 == i13 || i35 == 270) {
                                                            psbVar.w = i16;
                                                            psbVar.h = i15;
                                                        } else {
                                                            psbVar.w = i15;
                                                            psbVar.h = i16;
                                                        }
                                                        rsbVar2.size = bmfVar3.q;
                                                    }
                                                    str12 = str23;
                                                    t6aVar = t6aVar2;
                                                    rsbVar = rsbVar2;
                                                    str22 = str24;
                                                }
                                            } else {
                                                bmfVar3 = bmfVar2;
                                                t6aVar2 = t6aVar6;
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
                                                qncVar2 = null;
                                            }
                                            str24 = null;
                                            rsbVar2 = new rsb();
                                            rsbVar2.file_reference = new byte[i14];
                                            if (qncVar2 != null) {
                                            }
                                            bmfVar4 = t6aVar2.k;
                                            if (bmfVar4 == null) {
                                            }
                                            rsbVar2.mime_type = str13;
                                            l5Var2.e().u(false);
                                            bmfVar5 = t6aVar2.k;
                                            if (bmfVar5 != null) {
                                                rsbVar2.attributes.add(new fsb());
                                                msb msbVar2 = new msb();
                                                msbVar2.alt = "👍";
                                                msbVar2.stickerset = new j5c();
                                                rsbVar2.attributes.add(msbVar2);
                                                if (qncVar2 != null) {
                                                    Locale locale2 = Locale.US;
                                                    str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                }
                                            }
                                            if (z9) {
                                            }
                                            rsbVar2.attributes.add(psbVar);
                                            if (bmfVar3 != null) {
                                            }
                                            if (file.exists()) {
                                            }
                                            w(t6aVar2.c, psbVar, null);
                                            str12 = str23;
                                            t6aVar = t6aVar2;
                                            rsbVar = rsbVar2;
                                            str22 = str24;
                                        } else {
                                            z9 = z11;
                                            str18 = str17;
                                            t6aVar = t6aVar6;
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
                                            if (rsbVar.thumbs.isEmpty()) {
                                                bmfVar3 = bmfVar2;
                                                str22 = null;
                                                bitmap = null;
                                            } else {
                                                String str78 = t6aVar.e;
                                                Bitmap decodeFile4 = str78 != null ? BitmapFactory.decodeFile(str78) : null;
                                                if (decodeFile4 == null && (decodeFile4 = r(t6aVar.c, j10, null, false)) == null) {
                                                    decodeFile4 = q(1, t6aVar.c);
                                                }
                                                bitmap = decodeFile4;
                                                if (bitmap != null) {
                                                    int max2 = (z9 || t6aVar.h != 0) ? 90 : Math.max(bitmap.getWidth(), bitmap.getHeight());
                                                    float f4 = max2;
                                                    bmfVar3 = bmfVar2;
                                                    qncVar = uo5.U(null, bitmap, (bmfVar2 == null || !bmfVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP, f4, f4, max2 > 90 ? 80 : 55, z9, 0, 0, false);
                                                    if (qncVar == null || qncVar.location == null) {
                                                        i9 = 1;
                                                        str22 = null;
                                                    } else {
                                                        i9 = 1;
                                                        str22 = C(l5Var2, qncVar, null, true, false);
                                                    }
                                                } else {
                                                    bmfVar3 = bmfVar2;
                                                    i9 = 1;
                                                    qncVar = null;
                                                    str22 = null;
                                                }
                                                if (qncVar != null) {
                                                    rsbVar.thumbs.add(qncVar);
                                                    rsbVar.flags |= i9;
                                                }
                                            }
                                        }
                                        m = uo5.m(t6aVar.f);
                                        if (m == null && t6aVar.g != null) {
                                            m = new ro5(t6aVar.g);
                                        }
                                        if (bmfVar3 != null && bmfVar3.u) {
                                            size = rsbVar.attributes.size();
                                            i12 = 0;
                                            while (true) {
                                                ArrayList<esb> arrayList22 = rsbVar.attributes;
                                                if (i12 < size) {
                                                    arrayList22.add(new fsb());
                                                    break;
                                                } else if (arrayList22.get(i12) instanceof fsb) {
                                                    break;
                                                } else {
                                                    i12++;
                                                }
                                            }
                                        }
                                        if (bmfVar3 != null && (bmfVar3.b() || !t6aVar.o)) {
                                            File file19 = new File(sc4.B(4), str21 + yda.p() + str14 + (!bmfVar3.O ? "webm" : str19));
                                            yda.z();
                                            str12 = file19.getAbsolutePath();
                                        }
                                        hashMap4 = new HashMap();
                                        hashMap4.put(obj8, str11);
                                        if (t6aVar.p && !TextUtils.isEmpty(t6aVar.f)) {
                                            hashMap4.put("imagePath", t6aVar.f);
                                        }
                                        final String str75222 = str18;
                                        if (str18 != null) {
                                            hashMap4.put(obj3, str75222);
                                        }
                                        if (z10 && z2) {
                                            int i36 = i3 + 1;
                                            hashMap4.put(obj5, String.valueOf(j7));
                                            if (z6 || !((w80Var == null && i36 == 10) || i8 == i5 - 1)) {
                                                i10 = i36;
                                            } else {
                                                hashMap4.put(obj7, obj6);
                                                i10 = i36;
                                                j11 = 0;
                                                if (!z9 && ((bmfVar3 == null || !bmfVar3.O) && (arrayList4 = t6aVar.j) != null && !arrayList4.isEmpty())) {
                                                    rsbVar.attributes.add(new ksb());
                                                    SerializedData serializedData2 = new SerializedData((t6aVar.j.size() * 20) + 4);
                                                    serializedData2.writeInt32(t6aVar.j.size());
                                                    for (i11 = 0; i11 < t6aVar.j.size(); i11++) {
                                                        ((hzb) t6aVar.j.get(i11)).serializeToStream(serializedData2);
                                                    }
                                                    hashMap4.put(obj4, Utilities.f(serializedData2.toByteArray()));
                                                    serializedData2.cleanup();
                                                }
                                                final qnc qncVar3222 = m;
                                                str9 = str21;
                                                str5 = str20;
                                                i6 = i8;
                                                final Bitmap bitmap2222 = bitmap;
                                                final t6a t6aVar7222 = t6aVar;
                                                final rsb rsbVar6222 = rsbVar;
                                                final String str76222 = str22;
                                                i7 = i5;
                                                str10 = str15;
                                                final String str77222 = str12;
                                                l5Var3 = l5Var;
                                                pm.h3(new Runnable() { // from class: l5a
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        String str782;
                                                        Bitmap bitmap3 = bitmap2222;
                                                        if (bitmap3 != null && (str782 = str76222) != null) {
                                                            uo5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                        }
                                                        n57 n57Var4 = n57Var;
                                                        foc focVar2 = focVar;
                                                        l5 l5Var4 = l5Var;
                                                        bmf bmfVar7 = bmfVar3;
                                                        rsb rsbVar7 = rsbVar6222;
                                                        String str79 = str77222;
                                                        HashMap hashMap9 = hashMap4;
                                                        t6a t6aVar8 = t6aVar7222;
                                                        String str80 = str75222;
                                                        if (n57Var4 != null || focVar2 != null) {
                                                            u6a.B(l5Var4.a).s(n57Var4, focVar2, null, bmfVar7, rsbVar7, str79, null, hashMap9, false, t6aVar8.u, str80);
                                                            return;
                                                        }
                                                        s6a c = s6a.c(rsbVar7, bmfVar7, str79, j, n57Var2, n57Var3, t6aVar8.d, t6aVar8.i, hashMap9, z4, i, i2, t6aVar8.h, str80, t6aVar8.u);
                                                        c.H = i0dVar;
                                                        c.J = bu1Var;
                                                        c.K = j4aVar;
                                                        c.Q = j3;
                                                        c.L = z5;
                                                        c.R = t6aVar8.w;
                                                        c.k = t6aVar8.B;
                                                        c.o = qncVar3222;
                                                        c.S = j4;
                                                        c.T = j5;
                                                        c.V = s77Var;
                                                        c.W = t6aVar8.p;
                                                        c.X = t6aVar8.A / 1000;
                                                        c.j = w80Var;
                                                        u6a.B(l5Var4.a).q0(c);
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
                                            rsbVar.attributes.add(new ksb());
                                            SerializedData serializedData22 = new SerializedData((t6aVar.j.size() * 20) + 4);
                                            serializedData22.writeInt32(t6aVar.j.size());
                                            while (i11 < t6aVar.j.size()) {
                                            }
                                            hashMap4.put(obj4, Utilities.f(serializedData22.toByteArray()));
                                            serializedData22.cleanup();
                                        }
                                        final qnc qncVar32222 = m;
                                        str9 = str21;
                                        str5 = str20;
                                        i6 = i8;
                                        final Bitmap bitmap22222 = bitmap;
                                        final t6a t6aVar72222 = t6aVar;
                                        final rsb rsbVar62222 = rsbVar;
                                        final String str762222 = str22;
                                        i7 = i5;
                                        str10 = str15;
                                        final String str772222 = str12;
                                        l5Var3 = l5Var;
                                        pm.h3(new Runnable() { // from class: l5a
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str782;
                                                Bitmap bitmap3 = bitmap22222;
                                                if (bitmap3 != null && (str782 = str762222) != null) {
                                                    uo5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                }
                                                n57 n57Var4 = n57Var;
                                                foc focVar2 = focVar;
                                                l5 l5Var4 = l5Var;
                                                bmf bmfVar7 = bmfVar3;
                                                rsb rsbVar7 = rsbVar62222;
                                                String str79 = str772222;
                                                HashMap hashMap9 = hashMap4;
                                                t6a t6aVar8 = t6aVar72222;
                                                String str80 = str75222;
                                                if (n57Var4 != null || focVar2 != null) {
                                                    u6a.B(l5Var4.a).s(n57Var4, focVar2, null, bmfVar7, rsbVar7, str79, null, hashMap9, false, t6aVar8.u, str80);
                                                    return;
                                                }
                                                s6a c = s6a.c(rsbVar7, bmfVar7, str79, j, n57Var2, n57Var3, t6aVar8.d, t6aVar8.i, hashMap9, z4, i, i2, t6aVar8.h, str80, t6aVar8.u);
                                                c.H = i0dVar;
                                                c.J = bu1Var;
                                                c.K = j4aVar;
                                                c.Q = j3;
                                                c.L = z5;
                                                c.R = t6aVar8.w;
                                                c.k = t6aVar8.B;
                                                c.o = qncVar32222;
                                                c.S = j4;
                                                c.T = j5;
                                                c.V = s77Var;
                                                c.W = t6aVar8.p;
                                                c.X = t6aVar8.A / 1000;
                                                c.j = w80Var;
                                                u6a.B(l5Var4.a).q0(c);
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
                            rsbVar = null;
                            str17 = null;
                            if (rsbVar != null) {
                            }
                            m = uo5.m(t6aVar.f);
                            if (m == null) {
                                m = new ro5(t6aVar.g);
                            }
                            if (bmfVar3 != null) {
                                size = rsbVar.attributes.size();
                                i12 = 0;
                                while (true) {
                                    ArrayList<esb> arrayList222 = rsbVar.attributes;
                                    if (i12 < size) {
                                    }
                                    i12++;
                                }
                            }
                            if (bmfVar3 != null) {
                                if (!bmfVar3.O) {
                                }
                                File file192 = new File(sc4.B(4), str21 + yda.p() + str14 + (!bmfVar3.O ? "webm" : str19));
                                yda.z();
                                str12 = file192.getAbsolutePath();
                            }
                            hashMap4 = new HashMap();
                            hashMap4.put(obj8, str11);
                            if (t6aVar.p) {
                                hashMap4.put("imagePath", t6aVar.f);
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
                            final qnc qncVar322222 = m;
                            str9 = str21;
                            str5 = str20;
                            i6 = i8;
                            final Bitmap bitmap222222 = bitmap;
                            final t6a t6aVar722222 = t6aVar;
                            final rsb rsbVar622222 = rsbVar;
                            final String str7622222 = str22;
                            i7 = i5;
                            str10 = str15;
                            final String str7722222 = str12;
                            l5Var3 = l5Var;
                            pm.h3(new Runnable() { // from class: l5a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str782;
                                    Bitmap bitmap3 = bitmap222222;
                                    if (bitmap3 != null && (str782 = str7622222) != null) {
                                        uo5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                    }
                                    n57 n57Var4 = n57Var;
                                    foc focVar2 = focVar;
                                    l5 l5Var4 = l5Var;
                                    bmf bmfVar7 = bmfVar3;
                                    rsb rsbVar7 = rsbVar622222;
                                    String str79 = str7722222;
                                    HashMap hashMap9 = hashMap4;
                                    t6a t6aVar8 = t6aVar722222;
                                    String str80 = str752222;
                                    if (n57Var4 != null || focVar2 != null) {
                                        u6a.B(l5Var4.a).s(n57Var4, focVar2, null, bmfVar7, rsbVar7, str79, null, hashMap9, false, t6aVar8.u, str80);
                                        return;
                                    }
                                    s6a c = s6a.c(rsbVar7, bmfVar7, str79, j, n57Var2, n57Var3, t6aVar8.d, t6aVar8.i, hashMap9, z4, i, i2, t6aVar8.h, str80, t6aVar8.u);
                                    c.H = i0dVar;
                                    c.J = bu1Var;
                                    c.K = j4aVar;
                                    c.Q = j3;
                                    c.L = z5;
                                    c.R = t6aVar8.w;
                                    c.k = t6aVar8.B;
                                    c.o = qncVar322222;
                                    c.S = j4;
                                    c.T = j5;
                                    c.V = s77Var;
                                    c.W = t6aVar8.p;
                                    c.X = t6aVar8.A / 1000;
                                    c.j = w80Var;
                                    u6a.B(l5Var4.a).q0(c);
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
            zp6Var = t6aVar6.l;
            i4 = i29;
            arrayList2 = arrayList8;
            ArrayList arrayList132 = arrayList9;
            hashMap2 = hashMap;
            i5 = size2;
            ArrayList arrayList142 = arrayList10;
            if (zp6Var == null) {
            }
            ArrayList arrayList162 = arrayList11;
            str5 = str;
            str6 = str2;
            str7 = str56;
            hashMap3 = hashMap2;
            j8 = 0;
            z9 = B;
            if (t6aVar6.o) {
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
            arrayList8.add(t6aVar6.c);
            arrayList9.add(t6aVar6.c);
            arrayList3.add(t6aVar6.a);
            arrayList11.add(t6aVar6.d);
            arrayList212.add(t6aVar6.i);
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
        if (ya3Var != null) {
            ((sr5) ya3Var.b).e();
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
                int T = T(l5Var3, str79, str80, uri9, str81, j, n57Var2, n57Var3, i0dVar, bu1Var, arrayList31, n57Var, jArr, z26, (CharSequence) arrayList32.get(i41), z4, i, null, z, j4aVar, j3, z5, j4, j5, s77Var, null, -1);
                if (T != 0) {
                    pm.h3(new ff7(T, l5Var3, b2));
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
        if (i21.a) {
            xc4.b("total send time = " + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    public static void Q(l5 l5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, n57 n57Var, n57 n57Var2, bu1 bu1Var, boolean z, int i, int i2, j4a j4aVar, long j2, long j3, long j4) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        prc prcVar = new prc();
        int i3 = 0;
        prcVar.rtl = false;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            oic oicVar = (oic) obj;
            if (oicVar != null) {
                prcVar.blocks.add(oicVar);
            }
        }
        if (prcVar.blocks.isEmpty()) {
            return;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            prcVar.photos.addAll(arrayList2);
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            prcVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<oic> arrayList5 = prcVar.blocks;
        int size2 = arrayList5.size();
        while (i3 < size2) {
            oic oicVar2 = arrayList5.get(i3);
            i3++;
            j(oicVar2, identityHashMap);
        }
        s6a g = s6a.g(null, null, null, null, null, null, null, null, null, null, j, null, n57Var, n57Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
        g.a0 = prcVar;
        g.b0 = arrayList4;
        g.J = bu1Var;
        g.K = j4aVar;
        g.Q = j2;
        g.T = j3;
        g.S = j4;
        B(l5Var.a).q0(g);
    }

    public static void R(final int i, final long j, final long j2, final long j3, final l5 l5Var, final bu1 bu1Var, final n57 n57Var, final n57 n57Var2, final j4a j4aVar, final ghb ghbVar, final i0d i0dVar, final HashMap hashMap, final e eVar, final boolean z) {
        s6a d;
        mdd mddVar;
        if (ghbVar != null) {
            sgb sgbVar = ghbVar.send_message;
            if (sgbVar instanceof tgb) {
                new Thread(new Runnable() { // from class: a6a
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code restructure failed: missing block: B:207:0x0216, code lost:
                    
                        if (r0.equals("file") == false) goto L100;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x04ea  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x0529  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x057c  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x0589  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x056f  */
                    /* JADX WARN: Type inference failed for: r1v1 */
                    /* JADX WARN: Type inference failed for: r1v43 */
                    /* JADX WARN: Type inference failed for: r1v44 */
                    /* JADX WARN: Type inference failed for: r1v45 */
                    /* JADX WARN: Type inference failed for: r1v46, types: [dsb, org.telegram.tgnet.TLObject] */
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
                        cwb cwbVar;
                        a6a a6aVar;
                        ?? r1;
                        Bitmap H;
                        int i2;
                        final HashMap hashMap2;
                        Bitmap[] bitmapArr;
                        rsb rsbVar;
                        String[] strArr;
                        long j5;
                        r2c r2cVar;
                        long j6;
                        r2c r2cVar2;
                        Bitmap[] bitmapArr2;
                        boolean z3;
                        int i3;
                        scd scdVar;
                        long j7 = j;
                        boolean B = pth.B(j7);
                        final ghb ghbVar2 = ghbVar;
                        boolean equals = "game".equals(ghbVar2.type);
                        final l5 l5Var2 = l5Var;
                        if (!equals) {
                            if (ghbVar2 instanceof hhb) {
                                dsb dsbVar = ghbVar2.document;
                                if (dsbVar == null) {
                                    TLRPC.Photo photo = ghbVar2.photo;
                                    if (photo != null && (photo instanceof TLRPC.TL_photo)) {
                                        tL_photo = (TLRPC.TL_photo) photo;
                                        j4 = j7;
                                        z2 = B;
                                        cwbVar = null;
                                        absolutePath = null;
                                    }
                                } else if (dsbVar instanceof rsb) {
                                    j4 = j7;
                                    z2 = B;
                                    cwbVar = null;
                                    absolutePath = null;
                                    a6aVar = this;
                                    r1 = (rsb) dsbVar;
                                    tL_photo = null;
                                }
                                j4 = j7;
                                z2 = B;
                                tL_photo = null;
                                r1 = 0;
                                cwbVar = null;
                                absolutePath = null;
                                a6aVar = this;
                            } else {
                                scd scdVar2 = ghbVar2.content;
                                if (scdVar2 != null) {
                                    String str = scdVar2.url;
                                    ThreadLocal threadLocal = uo5.I;
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    try {
                                        URL url = new URL(str);
                                        String protocol = url.getProtocol();
                                        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
                                            if (!TextUtils.isEmpty(url.getHost())) {
                                                String x = uo5.x(ghbVar2.content.url, null);
                                                File file = new File(sc4.B(4), Utilities.a(ghbVar2.content.url) + (TextUtils.isEmpty(x) ? sc4.E(ghbVar2.content.mime_type) : b50.i(".", x)));
                                                absolutePath = file.exists() ? file.getAbsolutePath() : ghbVar2.content.url;
                                                String str2 = ghbVar2.type;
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
                                                        rsb rsbVar2 = new rsb();
                                                        j4 = j7;
                                                        rsbVar2.id = 0L;
                                                        rsbVar2.size = 0L;
                                                        rsbVar2.dc_id = 0;
                                                        rsbVar2.mime_type = ghbVar2.content.mime_type;
                                                        rsbVar2.file_reference = new byte[0];
                                                        rsbVar2.date = ConnectionsManager.getInstance(l5Var2.a).getCurrentTime();
                                                        jsb jsbVar = new jsb();
                                                        rsbVar2.attributes.add(jsbVar);
                                                        String str3 = ghbVar2.type;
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
                                                                msb msbVar = new msb();
                                                                msbVar.alt = "";
                                                                msbVar.stickerset = new j5c();
                                                                rsbVar2.attributes.add(msbVar);
                                                                lsb lsbVar = new lsb();
                                                                int[] l1 = n57.l1(ghbVar2);
                                                                lsbVar.w = l1[0];
                                                                lsbVar.h = l1[1];
                                                                rsbVar2.attributes.add(lsbVar);
                                                                jsbVar.file_name = "sticker.webp";
                                                                try {
                                                                    if (ghbVar2.thumb != null) {
                                                                        Bitmap H2 = uo5.H(new File(sc4.B(4), Utilities.a(ghbVar2.thumb.url) + "." + uo5.x(ghbVar2.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H2 != null) {
                                                                            qnc W = uo5.W(H2, 90.0f, 90.0f, 55, false);
                                                                            if (W != null) {
                                                                                rsbVar2.thumbs.add(W);
                                                                                rsbVar2.flags |= 1;
                                                                            }
                                                                            H2.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th) {
                                                                    xc4.g(th, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                jsbVar.file_name = "animation.gif";
                                                                if (absolutePath.endsWith("mp4")) {
                                                                    rsbVar2.mime_type = "video/mp4";
                                                                    rsbVar2.attributes.add(new fsb());
                                                                } else {
                                                                    rsbVar2.mime_type = "image/gif";
                                                                }
                                                                int i4 = z2 ? 90 : jq7.q5;
                                                                try {
                                                                    if (absolutePath.endsWith("mp4")) {
                                                                        H = u6a.q(1, absolutePath);
                                                                        if (H == null) {
                                                                            scd scdVar3 = ghbVar2.thumb;
                                                                            if ((scdVar3 instanceof tcd) && "video/mp4".equals(scdVar3.mime_type)) {
                                                                                String x2 = uo5.x(ghbVar2.thumb.url, null);
                                                                                H = u6a.q(1, new File(sc4.B(4), Utilities.a(ghbVar2.thumb.url) + (TextUtils.isEmpty(x2) ? sc4.E(ghbVar2.thumb.mime_type) : "." + x2)).getAbsolutePath());
                                                                            }
                                                                        }
                                                                    } else {
                                                                        float f = i4;
                                                                        H = uo5.H(absolutePath, null, f, f, true);
                                                                    }
                                                                    if (H != null) {
                                                                        float f2 = i4;
                                                                        qnc W2 = uo5.W(H, f2, f2, i4 > 90 ? 80 : 55, false);
                                                                        if (W2 != null) {
                                                                            rsbVar2.thumbs.add(W2);
                                                                            rsbVar2.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        break;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    xc4.g(th2, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 2:
                                                                int lastIndexOf = ghbVar2.content.mime_type.lastIndexOf(47);
                                                                if (lastIndexOf != -1) {
                                                                    jsbVar.file_name = "file.".concat(ghbVar2.content.mime_type.substring(lastIndexOf + 1));
                                                                    break;
                                                                } else {
                                                                    jsbVar.file_name = "file";
                                                                    break;
                                                                }
                                                            case 3:
                                                                gsb gsbVar = new gsb();
                                                                gsbVar.duration = n57.k1(ghbVar2);
                                                                gsbVar.title = ghbVar2.title;
                                                                int i5 = gsbVar.flags;
                                                                gsbVar.flags = i5 | 1;
                                                                String str4 = ghbVar2.description;
                                                                if (str4 != null) {
                                                                    gsbVar.performer = str4;
                                                                    gsbVar.flags = i5 | 3;
                                                                }
                                                                jsbVar.file_name = "audio.mp3";
                                                                rsbVar2.attributes.add(gsbVar);
                                                                break;
                                                            case 4:
                                                                jsbVar.file_name = "video.mp4";
                                                                psb psbVar = new psb();
                                                                int[] l12 = n57.l1(ghbVar2);
                                                                psbVar.w = l12[0];
                                                                psbVar.h = l12[1];
                                                                psbVar.duration = n57.k1(ghbVar2);
                                                                psbVar.supports_streaming = true;
                                                                rsbVar2.attributes.add(psbVar);
                                                                try {
                                                                    if (ghbVar2.thumb != null) {
                                                                        Bitmap H3 = uo5.H(new File(sc4.B(4), Utilities.a(ghbVar2.thumb.url) + "." + uo5.x(ghbVar2.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H3 != null) {
                                                                            qnc W3 = uo5.W(H3, 90.0f, 90.0f, 55, false);
                                                                            if (W3 != null) {
                                                                                rsbVar2.thumbs.add(W3);
                                                                                rsbVar2.flags |= 1;
                                                                            }
                                                                            H3.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    xc4.g(th3, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 5:
                                                                gsb gsbVar2 = new gsb();
                                                                gsbVar2.duration = n57.k1(ghbVar2);
                                                                gsbVar2.voice = true;
                                                                jsbVar.file_name = "audio.ogg";
                                                                rsbVar2.attributes.add(gsbVar2);
                                                                break;
                                                        }
                                                        if (jsbVar.file_name == null) {
                                                            jsbVar.file_name = "file";
                                                        }
                                                        if (rsbVar2.mime_type == null) {
                                                            rsbVar2.mime_type = "application/octet-stream";
                                                        }
                                                        if (rsbVar2.thumbs.isEmpty()) {
                                                            unc uncVar = new unc();
                                                            int[] l13 = n57.l1(ghbVar2);
                                                            uncVar.w = l13[0];
                                                            uncVar.h = l13[1];
                                                            uncVar.size = 0;
                                                            uncVar.location = new TLRPC.TL_fileLocationUnavailable();
                                                            uncVar.type = "x";
                                                            rsbVar2.thumbs.add(uncVar);
                                                            rsbVar2.flags |= 1;
                                                        }
                                                        tL_photo = null;
                                                        cwbVar = null;
                                                        a6aVar = this;
                                                        r1 = rsbVar2;
                                                        break;
                                                    case 4:
                                                        if (file.exists()) {
                                                            i2 = 0;
                                                            tL_photo = u6a.B(l5Var2.a).z(absolutePath, null, false);
                                                        } else {
                                                            i2 = 0;
                                                            tL_photo = null;
                                                        }
                                                        if (tL_photo == null) {
                                                            tL_photo = new TLRPC.TL_photo();
                                                            tL_photo.date = ConnectionsManager.getInstance(l5Var2.a).getCurrentTime();
                                                            tL_photo.file_reference = new byte[i2];
                                                            unc uncVar2 = new unc();
                                                            int[] l14 = n57.l1(ghbVar2);
                                                            uncVar2.w = l14[i2];
                                                            uncVar2.h = l14[1];
                                                            uncVar2.size = 1;
                                                            uncVar2.location = new TLRPC.TL_fileLocationUnavailable();
                                                            uncVar2.type = "x";
                                                            tL_photo.sizes.add(uncVar2);
                                                        }
                                                        j4 = j7;
                                                        z2 = B;
                                                        cwbVar = null;
                                                        a6aVar = this;
                                                        r1 = 0;
                                                        break;
                                                    default:
                                                        j4 = j7;
                                                        z2 = B;
                                                        tL_photo = null;
                                                        cwbVar = null;
                                                        a6aVar = this;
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
                                cwbVar = null;
                                absolutePath = null;
                                a6aVar = this;
                            }
                            hashMap2 = hashMap;
                            if (hashMap2 != null && (scdVar = ghbVar2.content) != null) {
                                hashMap2.put("originalPath", scdVar.url);
                            }
                            bitmapArr = new Bitmap[1];
                            final cwb cwbVar2 = cwbVar;
                            String[] strArr2 = new String[1];
                            if (z2 && r1 != 0) {
                                for (i3 = 0; i3 < r1.attributes.size(); i3++) {
                                    if (r1.attributes.get(i3) instanceof psb) {
                                        psb psbVar2 = (psb) r1.attributes.get(i3);
                                        qsb qsbVar = new qsb((byte) 0);
                                        qsbVar.flags = psbVar2.flags;
                                        qsbVar.round_message = psbVar2.round_message;
                                        qsbVar.supports_streaming = psbVar2.supports_streaming;
                                        qsbVar.duration = psbVar2.duration;
                                        qsbVar.w = psbVar2.w;
                                        qsbVar.h = psbVar2.h;
                                        r1.attributes.set(i3, qsbVar);
                                    }
                                }
                            }
                            if (n57.F3(r1, false)) {
                                rsbVar = r1;
                                strArr = strArr2;
                                j5 = 0;
                                r2cVar = null;
                            } else {
                                qnc y = sc4.y(r1.thumbs, jq7.q5, false, null, false);
                                sc4.I(l5Var2.a);
                                File L = sc4.L(r1);
                                if (L.exists()) {
                                    z3 = true;
                                } else {
                                    sc4.I(l5Var2.a);
                                    z3 = true;
                                    L = sc4.M(r1, null, true, true);
                                }
                                String absolutePath2 = L.getAbsolutePath();
                                boolean z4 = z3;
                                r2cVar = null;
                                rsbVar = r1;
                                strArr = strArr2;
                                j5 = 0;
                                u6a.v(l5Var2, z2, rsbVar, absolutePath2, null, 0L, false);
                                strArr[0] = u6a.C(l5Var2, y, bitmapArr, z4, z4);
                            }
                            if (pth.B(j4)) {
                                j6 = j4;
                                r2cVar2 = rd7.w1(l5Var2.a).n1(j6);
                            } else {
                                j6 = j4;
                                r2cVar2 = r2cVar;
                            }
                            final TLRPC.TL_photo tL_photo2 = tL_photo;
                            if (r2cVar2 != null || r2cVar2.user_id == j5) {
                                bitmapArr2 = bitmapArr;
                            } else {
                                bitmapArr2 = bitmapArr;
                                if (rd7.w1(l5Var2.a).c2(r2cVar2.user_id) != null && rd7.w1(l5Var2.a).c2(r2cVar2.user_id).voice_messages_forbidden && rsbVar != null) {
                                    boolean e5 = n57.e5(rsbVar);
                                    e eVar2 = eVar;
                                    if (e5) {
                                        pm.h3(new yt8(eVar2, (byte) 5));
                                        return;
                                    } else if (n57.v4(rsbVar)) {
                                        pm.h3(new yt8(eVar2, (byte) 6));
                                        return;
                                    }
                                }
                            }
                            final n57 n57Var3 = n57Var;
                            final Bitmap[] bitmapArr3 = bitmapArr2;
                            final n57 n57Var4 = n57Var2;
                            final long j8 = j6;
                            final boolean z5 = z;
                            final int i6 = i;
                            final rsb rsbVar3 = rsbVar;
                            final j4a j4aVar2 = j4aVar;
                            final i0d i0dVar2 = i0dVar;
                            final bu1 bu1Var2 = bu1Var;
                            final long j9 = j2;
                            final long j10 = j3;
                            final String[] strArr3 = strArr;
                            pm.h3(new Runnable() { // from class: j6a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    s6a s6aVar;
                                    rsb rsbVar4 = rsb.this;
                                    long j11 = j8;
                                    n57 n57Var5 = n57Var3;
                                    n57 n57Var6 = n57Var4;
                                    ghb ghbVar3 = ghbVar2;
                                    HashMap hashMap3 = hashMap2;
                                    boolean z6 = z5;
                                    int i7 = i6;
                                    if (rsbVar4 != null) {
                                        Bitmap[] bitmapArr4 = bitmapArr3;
                                        if (bitmapArr4[0] != null) {
                                            String[] strArr4 = strArr3;
                                            if (strArr4[0] != null) {
                                                uo5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                            }
                                        }
                                        sgb sgbVar2 = ghbVar3.send_message;
                                        s6aVar = s6a.b(rsbVar4, null, absolutePath, j11, n57Var5, n57Var6, sgbVar2.message, sgbVar2.entities, sgbVar2.reply_markup, hashMap3, z6, i7, 0, 0, ghbVar3, null, false);
                                        if (ghbVar3.transcribed && (n57.e5(rsbVar4) || n57.v4(rsbVar4))) {
                                            s6aVar.M = true;
                                            s6aVar.N = ghbVar3.transcription_timestamps;
                                        }
                                    } else {
                                        TLRPC.TL_photo tL_photo3 = tL_photo2;
                                        s6aVar = null;
                                        if (tL_photo3 != null) {
                                            scd scdVar4 = ghbVar3.content;
                                            String str5 = scdVar4 != null ? scdVar4.url : null;
                                            sgb sgbVar3 = ghbVar3.send_message;
                                            s6aVar = s6a.g(null, sgbVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, n57Var5, n57Var6, null, true, null, sgbVar3.entities, sgbVar3.reply_markup, hashMap3, z6, i7, 0, 0, ghbVar3, null, false, false);
                                        } else {
                                            cwb cwbVar3 = cwbVar2;
                                            if (cwbVar3 != null) {
                                                s6aVar = s6a.g(null, null, null, null, null, null, null, cwbVar3, null, null, j11, null, n57Var5, n57Var6, null, true, null, null, ghbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                            }
                                        }
                                    }
                                    if (s6aVar != null) {
                                        s6aVar.K = j4aVar2;
                                        s6aVar.H = i0dVar2;
                                        s6aVar.J = bu1Var2;
                                        s6aVar.S = j9;
                                        s6aVar.T = j10;
                                        u6a.B(l5Var2.a).q0(s6aVar);
                                    }
                                }
                            });
                        }
                        if (B) {
                            return;
                        }
                        cwb cwbVar3 = new cwb();
                        cwbVar3.title = ghbVar2.title;
                        cwbVar3.description = ghbVar2.description;
                        cwbVar3.short_name = ghbVar2.id;
                        TLRPC.Photo photo2 = ghbVar2.photo;
                        cwbVar3.photo = photo2;
                        if (photo2 == null) {
                            cwbVar3.photo = new TLRPC.TL_photoEmpty();
                        }
                        dsb dsbVar2 = ghbVar2.document;
                        if (dsbVar2 instanceof rsb) {
                            cwbVar3.document = dsbVar2;
                        }
                        cwbVar = cwbVar3;
                        j4 = j7;
                        z2 = B;
                        tL_photo = null;
                        absolutePath = null;
                        a6aVar = this;
                        r1 = absolutePath;
                        hashMap2 = hashMap;
                        if (hashMap2 != null) {
                            hashMap2.put("originalPath", scdVar.url);
                        }
                        bitmapArr = new Bitmap[1];
                        final cwb cwbVar22 = cwbVar;
                        String[] strArr22 = new String[1];
                        if (z2) {
                            while (i3 < r1.attributes.size()) {
                            }
                        }
                        if (n57.F3(r1, false)) {
                        }
                        if (pth.B(j4)) {
                        }
                        final TLRPC.TL_photo tL_photo22 = tL_photo;
                        if (r2cVar2 != null) {
                        }
                        bitmapArr2 = bitmapArr;
                        final n57 n57Var32 = n57Var;
                        final Bitmap[] bitmapArr32 = bitmapArr2;
                        final n57 n57Var42 = n57Var2;
                        final long j82 = j6;
                        final boolean z52 = z;
                        final int i62 = i;
                        final rsb rsbVar32 = rsbVar;
                        final j4a j4aVar22 = j4aVar;
                        final i0d i0dVar22 = i0dVar;
                        final bu1 bu1Var22 = bu1Var;
                        final long j92 = j2;
                        final long j102 = j3;
                        final String[] strArr32 = strArr;
                        pm.h3(new Runnable() { // from class: j6a
                            @Override // java.lang.Runnable
                            public final void run() {
                                s6a s6aVar;
                                rsb rsbVar4 = rsb.this;
                                long j11 = j82;
                                n57 n57Var5 = n57Var32;
                                n57 n57Var6 = n57Var42;
                                ghb ghbVar3 = ghbVar2;
                                HashMap hashMap3 = hashMap2;
                                boolean z6 = z52;
                                int i7 = i62;
                                if (rsbVar4 != null) {
                                    Bitmap[] bitmapArr4 = bitmapArr32;
                                    if (bitmapArr4[0] != null) {
                                        String[] strArr4 = strArr32;
                                        if (strArr4[0] != null) {
                                            uo5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                        }
                                    }
                                    sgb sgbVar2 = ghbVar3.send_message;
                                    s6aVar = s6a.b(rsbVar4, null, absolutePath, j11, n57Var5, n57Var6, sgbVar2.message, sgbVar2.entities, sgbVar2.reply_markup, hashMap3, z6, i7, 0, 0, ghbVar3, null, false);
                                    if (ghbVar3.transcribed && (n57.e5(rsbVar4) || n57.v4(rsbVar4))) {
                                        s6aVar.M = true;
                                        s6aVar.N = ghbVar3.transcription_timestamps;
                                    }
                                } else {
                                    TLRPC.TL_photo tL_photo3 = tL_photo22;
                                    s6aVar = null;
                                    if (tL_photo3 != null) {
                                        scd scdVar4 = ghbVar3.content;
                                        String str5 = scdVar4 != null ? scdVar4.url : null;
                                        sgb sgbVar3 = ghbVar3.send_message;
                                        s6aVar = s6a.g(null, sgbVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, n57Var5, n57Var6, null, true, null, sgbVar3.entities, sgbVar3.reply_markup, hashMap3, z6, i7, 0, 0, ghbVar3, null, false, false);
                                    } else {
                                        cwb cwbVar32 = cwbVar22;
                                        if (cwbVar32 != null) {
                                            s6aVar = s6a.g(null, null, null, null, null, null, null, cwbVar32, null, null, j11, null, n57Var5, n57Var6, null, true, null, null, ghbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                        }
                                    }
                                }
                                if (s6aVar != null) {
                                    s6aVar.K = j4aVar22;
                                    s6aVar.H = i0dVar22;
                                    s6aVar.J = bu1Var22;
                                    s6aVar.S = j92;
                                    s6aVar.T = j102;
                                    u6a.B(l5Var2.a).q0(s6aVar);
                                }
                            }
                        });
                    }
                }).run();
                return;
            }
            if (sgbVar instanceof ehb) {
                if (pth.B(j)) {
                    for (int i2 = 0; i2 < ghbVar.send_message.entities.size(); i2++) {
                        wcc wccVar = ghbVar.send_message.entities.get(i2);
                        if (wccVar instanceof ydc) {
                            mddVar = new mdd();
                            String str = ghbVar.send_message.message;
                            int i3 = wccVar.offset;
                            mddVar.url = str.substring(i3, wccVar.length + i3);
                            break;
                        }
                    }
                }
                mddVar = null;
                mdd mddVar2 = mddVar;
                sgb sgbVar2 = ghbVar.send_message;
                s6a f = s6a.f(sgbVar2.message, j, n57Var, n57Var2, mddVar2, !sgbVar2.no_webpage, sgbVar2.entities, sgbVar2.reply_markup, hashMap, z, i, 0, null, false);
                f.K = j4aVar;
                f.J = bu1Var;
                f.S = j2;
                f.T = j3;
                B(l5Var.a).q0(f);
                return;
            }
            if (sgbVar instanceof dhb) {
                prc prcVar = ((dhb) sgbVar).rich_message;
                s6a g = s6a.g(null, null, null, null, null, null, null, null, null, null, j, null, n57Var, n57Var2, null, true, null, null, sgbVar.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                g.a0 = prcVar;
                g.K = j4aVar;
                g.J = bu1Var;
                g.S = j2;
                g.T = j3;
                B(l5Var.a).q0(g);
                return;
            }
            if (sgbVar instanceof fhb) {
                fhb fhbVar = (fhb) sgbVar;
                kfc kfcVar = new kfc();
                kfcVar.width = fhbVar.width;
                kfcVar.height = fhbVar.height;
                kfcVar.payload = fhbVar.payload;
                kfcVar.public_data = fhbVar.public_data;
                kfcVar.public_data_hash = fhbVar.public_data_hash;
                kfcVar.chat_data = fhbVar.chat_data;
                kfcVar.widget_id = fhbVar.widget_id;
                s6a d2 = s6a.d(kfcVar, j, n57Var, n57Var2, ghbVar.send_message.reply_markup, hashMap, z, i);
                d2.b = fhbVar.message;
                d2.w = fhbVar.entities;
                d2.L = fhbVar.invert_media;
                d2.K = j4aVar;
                d2.J = bu1Var;
                d2.S = j2;
                d2.T = j3;
                B(l5Var.a).q0(d2);
                return;
            }
            if (sgbVar instanceof ahb) {
                ahb ahbVar = (ahb) sgbVar;
                gfc gfcVar = new gfc();
                sgb sgbVar3 = ghbVar.send_message;
                gfcVar.geo = sgbVar3.geo;
                gfcVar.address = ahbVar.address;
                gfcVar.title = sgbVar3.title;
                gfcVar.provider = ahbVar.provider;
                String str2 = ahbVar.venue_type;
                gfcVar.venue_id = str2;
                gfcVar.venue_type = str2;
                if (str2 == null) {
                    gfcVar.venue_type = "";
                }
                s6a d3 = s6a.d(gfcVar, j, n57Var, n57Var2, sgbVar3.reply_markup, hashMap, z, i);
                d3.K = j4aVar;
                d3.J = bu1Var;
                d3.S = j2;
                d3.T = j3;
                B(l5Var.a).q0(d3);
                return;
            }
            if (sgbVar instanceof xgb) {
                xgb xgbVar = (xgb) sgbVar;
                if (xgbVar.period == 0 && xgbVar.proximity_notification_radius == 0) {
                    pec pecVar = new pec();
                    sgb sgbVar4 = ghbVar.send_message;
                    pecVar.geo = sgbVar4.geo;
                    pecVar.heading = xgbVar.heading;
                    d = s6a.d(pecVar, j, n57Var, n57Var2, sgbVar4.reply_markup, hashMap, z, i);
                } else {
                    qec qecVar = new qec();
                    int i4 = xgbVar.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    qecVar.period = i4;
                    sgb sgbVar5 = ghbVar.send_message;
                    qecVar.geo = sgbVar5.geo;
                    qecVar.heading = xgbVar.heading;
                    qecVar.proximity_notification_radius = xgbVar.proximity_notification_radius;
                    d = s6a.d(qecVar, j, n57Var, n57Var2, sgbVar5.reply_markup, hashMap, z, i);
                }
                d.K = j4aVar;
                d.J = bu1Var;
                d.S = j2;
                d.T = j3;
                B(l5Var.a).q0(d);
                return;
            }
            if (sgbVar instanceof vgb) {
                vgb vgbVar = (vgb) sgbVar;
                iad iadVar = new iad();
                iadVar.phone = vgbVar.phone_number;
                iadVar.first_name = vgbVar.first_name;
                iadVar.last_name = vgbVar.last_name;
                nrc nrcVar = new nrc();
                nrcVar.text = vgbVar.vcard;
                nrcVar.platform = "";
                nrcVar.reason = "";
                iadVar.restriction_reason.add(nrcVar);
                s6a e = s6a.e(iadVar, j, n57Var, n57Var2, ghbVar.send_message.reply_markup, hashMap, z, i, 0);
                e.K = j4aVar;
                e.J = bu1Var;
                e.S = j2;
                e.T = j3;
                B(l5Var.a).q0(e);
                return;
            }
            if (!(sgbVar instanceof zgb)) {
                if (sgbVar instanceof chb) {
                    mdd mddVar3 = new mdd();
                    mddVar3.url = ((chb) sgbVar).url;
                    sgb sgbVar6 = ghbVar.send_message;
                    s6a f2 = s6a.f(sgbVar6.message, j, n57Var, n57Var2, mddVar3, !sgbVar6.no_webpage, sgbVar6.entities, sgbVar6.reply_markup, hashMap, z, i, 0, null, false);
                    f2.K = j4aVar;
                    f2.J = bu1Var;
                    f2.S = j2;
                    f2.T = j3;
                    f2.L = ghbVar.send_message.invert_media;
                    B(l5Var.a).q0(f2);
                    return;
                }
                return;
            }
            if (pth.B(j)) {
                return;
            }
            zgb zgbVar = (zgb) ghbVar.send_message;
            wec wecVar = new wec();
            wecVar.shipping_address_requested = zgbVar.shipping_address_requested;
            wecVar.test = zgbVar.test;
            wecVar.title = zgbVar.title;
            wecVar.description = zgbVar.description;
            scd scdVar = zgbVar.photo;
            if (scdVar != null) {
                wecVar.webPhoto = scdVar;
                wecVar.flags |= 1;
            }
            wecVar.currency = zgbVar.currency;
            wecVar.total_amount = zgbVar.total_amount;
            wecVar.start_param = "";
            s6a g2 = s6a.g(null, null, null, null, null, null, null, null, null, wecVar, j, null, n57Var, n57Var2, null, true, null, null, ghbVar.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
            g2.K = j4aVar;
            g2.J = bu1Var;
            g2.S = j2;
            g2.T = j3;
            B(l5Var.a).q0(g2);
        }
    }

    public static void S(l5 l5Var, String str, String str2, Uri uri, String str3, String str4, long j, n57 n57Var, n57 n57Var2, i0d i0dVar, bu1 bu1Var, boolean z, ya3 ya3Var, j4a j4aVar) {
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
        U(0, j, 0L, 0L, 0L, l5Var, null, bu1Var, ya3Var, n57Var, n57Var2, null, null, j4aVar, i0dVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:284|285|(7:287|288|289|290|291|292|293)(1:340)|(3:303|304|(3:306|307|(5:309|296|297|298|299)))|295|296|297|298|299) */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x01f5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x01f6, code lost:
    
        r29 = r3;
        xc4.g(r0, true);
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
    public static int T(l5 l5Var, String str, String str2, Uri uri, String str3, final long j, final n57 n57Var, final n57 n57Var2, final i0d i0dVar, final bu1 bu1Var, final ArrayList arrayList, final n57 n57Var3, long[] jArr, boolean z, CharSequence charSequence, final boolean z2, int i, Integer[] numArr, boolean z3, final j4a j4aVar, final long j2, final boolean z4, final long j3, final long j4, final s77 s77Var, final w80 w80Var, final int i2) {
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
        b20 a;
        Bitmap bitmap;
        String str8;
        String str9;
        int i7;
        Bitmap bitmap2;
        String str10;
        boolean z5;
        String str11;
        int i8;
        gsb gsbVar;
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
        rsb rsbVar;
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
        qnc U;
        Bitmap H;
        String str20;
        int i15;
        String str21;
        rsb rsbVar2;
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
        long j8 = w80Var != null ? w80Var.a : 0L;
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
                        xc4.g(e, z11);
                        i16 = z11;
                        if (sc4.o(l5Var3.a, j7)) {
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
                        xc4.g(e, z11);
                        i16 = z11;
                        if (sc4.o(l5Var3.a, j7)) {
                        }
                        return i3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i3 = 2;
                    mimeTypeMap = singleton;
                    z11 = 1;
                    j5 = 0;
                    xc4.g(e, z11);
                    i16 = z11;
                    if (sc4.o(l5Var3.a, j7)) {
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
            if (sc4.o(l5Var3.a, j7)) {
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
                                if (sc4.o(l5Var3.a, file.length())) {
                                    boolean B = pth.B(j);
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
                                                                                    xc4.g(e, z10);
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
                                                                                    if (w80Var == null) {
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
                                                                                    rsbVar = null;
                                                                                    if (rsbVar != null) {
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
                                                                                    final rsb rsbVar3 = rsbVar;
                                                                                    int i18 = i17;
                                                                                    pm.h3(new Runnable() { // from class: n5a
                                                                                        @Override // java.lang.Runnable
                                                                                        public final void run() {
                                                                                            n57 n57Var4 = n57.this;
                                                                                            l5 l5Var4 = l5Var2;
                                                                                            rsb rsbVar4 = rsbVar3;
                                                                                            String str28 = str4;
                                                                                            HashMap hashMap2 = hashMap;
                                                                                            String str29 = str19;
                                                                                            if (n57Var4 != null) {
                                                                                                u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar4, str28, null, hashMap2, false, false, str29);
                                                                                                return;
                                                                                            }
                                                                                            s6a b = s6a.b(rsbVar4, null, str28, j, n57Var, n57Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                            b.H = i0dVar;
                                                                                            b.J = bu1Var;
                                                                                            b.K = j4aVar;
                                                                                            b.Q = j2;
                                                                                            b.L = z4;
                                                                                            b.S = j3;
                                                                                            b.T = j4;
                                                                                            b.V = s77Var;
                                                                                            b.k = i2;
                                                                                            b.j = w80Var;
                                                                                            u6a.B(l5Var4.a).q0(b);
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
                                                                                xc4.g(e, z10);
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
                                                                                if (w80Var == null) {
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
                                                                                rsbVar = null;
                                                                                if (rsbVar != null) {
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
                                                                                final rsb rsbVar32 = rsbVar;
                                                                                int i182 = i172;
                                                                                pm.h3(new Runnable() { // from class: n5a
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        n57 n57Var4 = n57.this;
                                                                                        l5 l5Var4 = l5Var2;
                                                                                        rsb rsbVar4 = rsbVar32;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (n57Var4 != null) {
                                                                                            u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        s6a b = s6a.b(rsbVar4, null, str28, j, n57Var, n57Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        b.H = i0dVar;
                                                                                        b.J = bu1Var;
                                                                                        b.K = j4aVar;
                                                                                        b.Q = j2;
                                                                                        b.L = z4;
                                                                                        b.S = j3;
                                                                                        b.T = j4;
                                                                                        b.V = s77Var;
                                                                                        b.k = i2;
                                                                                        b.j = w80Var;
                                                                                        u6a.B(l5Var4.a).q0(b);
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
                                                                                xc4.g(e8, true);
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
                                                                        xc4.g(e, z10);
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
                                                                        if (w80Var == null) {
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
                                                                        rsbVar = null;
                                                                        if (rsbVar != null) {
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
                                                                        final rsb rsbVar322 = rsbVar;
                                                                        int i1822 = i1722;
                                                                        pm.h3(new Runnable() { // from class: n5a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                n57 n57Var4 = n57.this;
                                                                                l5 l5Var4 = l5Var2;
                                                                                rsb rsbVar4 = rsbVar322;
                                                                                String str28 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (n57Var4 != null) {
                                                                                    u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar4, str28, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                s6a b = s6a.b(rsbVar4, null, str28, j, n57Var, n57Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                b.H = i0dVar;
                                                                                b.J = bu1Var;
                                                                                b.K = j4aVar;
                                                                                b.Q = j2;
                                                                                b.L = z4;
                                                                                b.S = j3;
                                                                                b.T = j4;
                                                                                b.V = s77Var;
                                                                                b.k = i2;
                                                                                b.j = w80Var;
                                                                                u6a.B(l5Var4.a).q0(b);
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
                                                                                xc4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                    try {
                                                                                        mediaMetadataRetriever2.release();
                                                                                    } catch (Exception e11) {
                                                                                        xc4.g(e11, z10);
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
                                                                                if (w80Var == null) {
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
                                                                                rsbVar = null;
                                                                                if (rsbVar != null) {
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
                                                                                final rsb rsbVar3222 = rsbVar;
                                                                                int i18222 = i17222;
                                                                                pm.h3(new Runnable() { // from class: n5a
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        n57 n57Var4 = n57.this;
                                                                                        l5 l5Var4 = l5Var2;
                                                                                        rsb rsbVar4 = rsbVar3222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (n57Var4 != null) {
                                                                                            u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        s6a b = s6a.b(rsbVar4, null, str28, j, n57Var, n57Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        b.H = i0dVar;
                                                                                        b.J = bu1Var;
                                                                                        b.K = j4aVar;
                                                                                        b.Q = j2;
                                                                                        b.L = z4;
                                                                                        b.S = j3;
                                                                                        b.T = j4;
                                                                                        b.V = s77Var;
                                                                                        b.k = i2;
                                                                                        b.j = w80Var;
                                                                                        u6a.B(l5Var4.a).q0(b);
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
                                                                                xc4.g(e, z10);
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
                                                                                if (w80Var == null) {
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
                                                                                rsbVar = null;
                                                                                if (rsbVar != null) {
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
                                                                                final rsb rsbVar32222 = rsbVar;
                                                                                int i182222 = i172222;
                                                                                pm.h3(new Runnable() { // from class: n5a
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        n57 n57Var4 = n57.this;
                                                                                        l5 l5Var4 = l5Var2;
                                                                                        rsb rsbVar4 = rsbVar32222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (n57Var4 != null) {
                                                                                            u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        s6a b = s6a.b(rsbVar4, null, str28, j, n57Var, n57Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        b.H = i0dVar;
                                                                                        b.J = bu1Var;
                                                                                        b.K = j4aVar;
                                                                                        b.Q = j2;
                                                                                        b.L = z4;
                                                                                        b.S = j3;
                                                                                        b.T = j4;
                                                                                        b.V = s77Var;
                                                                                        b.k = i2;
                                                                                        b.j = w80Var;
                                                                                        u6a.B(l5Var4.a).q0(b);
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
                                                                    if (n57Var3 == null) {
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
                                                                            xc4.g(e, z10);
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
                                                                            if (w80Var == null) {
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
                                                                            rsbVar = null;
                                                                            if (rsbVar != null) {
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
                                                                            final rsb rsbVar322222 = rsbVar;
                                                                            int i1822222 = i1722222;
                                                                            pm.h3(new Runnable() { // from class: n5a
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    n57 n57Var4 = n57.this;
                                                                                    l5 l5Var4 = l5Var2;
                                                                                    rsb rsbVar4 = rsbVar322222;
                                                                                    String str28 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str29 = str19;
                                                                                    if (n57Var4 != null) {
                                                                                        u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar4, str28, null, hashMap2, false, false, str29);
                                                                                        return;
                                                                                    }
                                                                                    s6a b = s6a.b(rsbVar4, null, str28, j, n57Var, n57Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                    b.H = i0dVar;
                                                                                    b.J = bu1Var;
                                                                                    b.K = j4aVar;
                                                                                    b.Q = j2;
                                                                                    b.L = z4;
                                                                                    b.S = j3;
                                                                                    b.T = j4;
                                                                                    b.V = s77Var;
                                                                                    b.k = i2;
                                                                                    b.j = w80Var;
                                                                                    u6a.B(l5Var4.a).q0(b);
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
                                                    gsb gsbVar2 = new gsb();
                                                    str11 = lowerCase;
                                                    gsbVar2.duration = i7;
                                                    gsbVar2.title = str10;
                                                    gsbVar2.performer = str8;
                                                    if (str10 == null) {
                                                        gsbVar2.title = "";
                                                    }
                                                    int i19 = gsbVar2.flags;
                                                    gsbVar2.flags = i19 | 1;
                                                    if (str8 == null) {
                                                        gsbVar2.performer = "";
                                                    }
                                                    gsbVar2.flags = i19 | 3;
                                                    if (z5) {
                                                        gsbVar2.voice = true;
                                                    }
                                                    gsbVar = gsbVar2;
                                                } else {
                                                    str11 = lowerCase;
                                                    i8 = 3;
                                                    gsbVar = null;
                                                }
                                                if (str27 != null) {
                                                    if (str27.endsWith("attheme")) {
                                                        z6 = true;
                                                        boolean z13 = w80Var == null;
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
                                                            rsbVar = null;
                                                        } else {
                                                            Object[] i0 = hg7.c0(l5Var3.a).i0(!B ? 1 : 4, str27);
                                                            if (i0 != null) {
                                                                Object obj6 = i0[0];
                                                                if (obj6 instanceof rsb) {
                                                                    rsbVar2 = (rsb) obj6;
                                                                    str21 = (String) i0[1];
                                                                    if (rsbVar2 == null || str4.equals(str27) || B) {
                                                                        str22 = str21;
                                                                    } else {
                                                                        hg7 c0 = hg7.c0(l5Var3.a);
                                                                        StringBuilder sb2 = new StringBuilder(str4);
                                                                        str22 = str21;
                                                                        sb2.append(file2.length());
                                                                        Object[] i02 = c0.i0(!B ? 1 : 4, sb2.toString());
                                                                        if (i02 != null) {
                                                                            Object obj7 = i02[0];
                                                                            if (obj7 instanceof rsb) {
                                                                                rsbVar2 = (rsb) obj7;
                                                                                str23 = (String) i02[1];
                                                                                rsb rsbVar4 = rsbVar2;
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
                                                                                v(l5Var3, z7, rsbVar4, str4, null, 0L, false);
                                                                                str15 = str23;
                                                                                rsbVar = rsbVar4;
                                                                            }
                                                                        }
                                                                    }
                                                                    str23 = str22;
                                                                    rsb rsbVar42 = rsbVar2;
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
                                                                    v(l5Var3, z7, rsbVar42, str4, null, 0L, false);
                                                                    str15 = str23;
                                                                    rsbVar = rsbVar42;
                                                                }
                                                            }
                                                            str21 = null;
                                                            rsbVar2 = null;
                                                            if (rsbVar2 == null) {
                                                            }
                                                            str22 = str21;
                                                            str23 = str22;
                                                            rsb rsbVar422 = rsbVar2;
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
                                                            v(l5Var3, z7, rsbVar422, str4, null, 0L, false);
                                                            str15 = str23;
                                                            rsbVar = rsbVar422;
                                                        }
                                                        if (rsbVar != null) {
                                                            rsbVar = new rsb();
                                                            str16 = str15;
                                                            rsbVar.id = j5;
                                                            rsbVar.date = ConnectionsManager.getInstance(l5Var3.a).getCurrentTime();
                                                            jsb jsbVar = new jsb();
                                                            jsbVar.file_name = str13;
                                                            rsbVar.file_reference = new byte[0];
                                                            rsbVar.attributes.add(jsbVar);
                                                            boolean z14 = z7;
                                                            rsbVar.size = file2.length();
                                                            rsbVar.dc_id = 0;
                                                            if (gsbVar != null) {
                                                                rsbVar.attributes.add(gsbVar);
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
                                                                        rsbVar.mime_type = "audio/m4a";
                                                                        break;
                                                                    case 1:
                                                                        str28 = "audio/mpeg";
                                                                        rsbVar.mime_type = "audio/mpeg";
                                                                        break;
                                                                    case 2:
                                                                        str28 = "audio/ogg";
                                                                        rsbVar.mime_type = "audio/ogg";
                                                                        break;
                                                                    case 3:
                                                                        str28 = "audio/flac";
                                                                        rsbVar.mime_type = "audio/flac";
                                                                        break;
                                                                    case 4:
                                                                        str28 = "audio/opus";
                                                                        rsbVar.mime_type = "audio/opus";
                                                                        break;
                                                                    case 5:
                                                                        rsbVar.mime_type = "image/webp";
                                                                        str28 = "image/webp";
                                                                        break;
                                                                    default:
                                                                        String mimeTypeFromExtension = mimeTypeMap2.getMimeTypeFromExtension(str20);
                                                                        if (mimeTypeFromExtension == null) {
                                                                            rsbVar.mime_type = "application/octet-stream";
                                                                            break;
                                                                        } else {
                                                                            rsbVar.mime_type = mimeTypeFromExtension;
                                                                            str28 = mimeTypeFromExtension;
                                                                            break;
                                                                        }
                                                                }
                                                            } else {
                                                                rsbVar.mime_type = "application/octet-stream";
                                                            }
                                                            if (!z3 && str28.equals("image/gif") && (n57Var3 == null || n57Var3.i1() == 0)) {
                                                                try {
                                                                    H = uo5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                } catch (Exception e17) {
                                                                    e = e17;
                                                                    z9 = z14;
                                                                }
                                                                if (H != null) {
                                                                    jsbVar.file_name = "animation.gif";
                                                                    rsbVar.attributes.add(new fsb());
                                                                    z9 = z14;
                                                                    try {
                                                                        qnc W = uo5.W(H, 90.0f, 90.0f, 55, z9);
                                                                        if (W != null) {
                                                                            rsbVar.thumbs.add(W);
                                                                            rsbVar.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        i12 = 1;
                                                                    } catch (Exception e18) {
                                                                        e = e18;
                                                                        i12 = 1;
                                                                        xc4.g(e, true);
                                                                        if (bitmap3 != null) {
                                                                        }
                                                                        if (rsbVar.mime_type.equals("image/webp")) {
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
                                                                        final rsb rsbVar3222222 = rsbVar;
                                                                        int i18222222 = i17222222;
                                                                        pm.h3(new Runnable() { // from class: n5a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                n57 n57Var4 = n57.this;
                                                                                l5 l5Var4 = l5Var2;
                                                                                rsb rsbVar43 = rsbVar3222222;
                                                                                String str282 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (n57Var4 != null) {
                                                                                    u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar43, str282, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                s6a b = s6a.b(rsbVar43, null, str282, j, n57Var, n57Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                b.H = i0dVar;
                                                                                b.J = bu1Var;
                                                                                b.K = j4aVar;
                                                                                b.Q = j2;
                                                                                b.L = z4;
                                                                                b.S = j3;
                                                                                b.T = j4;
                                                                                b.V = s77Var;
                                                                                b.k = i2;
                                                                                b.j = w80Var;
                                                                                u6a.B(l5Var4.a).q0(b);
                                                                            }
                                                                        });
                                                                        return i18222222;
                                                                    }
                                                                    if (bitmap3 != null) {
                                                                        Bitmap bitmap5 = bitmap3;
                                                                        qnc W2 = uo5.W(bitmap5, 132.0f, 132.0f, 55, z9);
                                                                        if (W2 != null) {
                                                                            rsbVar.thumbs.add(W2);
                                                                            rsbVar.flags |= i12;
                                                                        }
                                                                        bitmap5.recycle();
                                                                    }
                                                                    if (rsbVar.mime_type.equals("image/webp") && n57Var3 == null) {
                                                                        options = new BitmapFactory.Options();
                                                                        try {
                                                                            options.inJustDecodeBounds = true;
                                                                            BitmapFactory.decodeFile(str4, options);
                                                                        } catch (Exception e19) {
                                                                            xc4.g(e19, true);
                                                                        }
                                                                        i13 = options.outWidth;
                                                                        if (i13 != 0 && (i14 = options.outHeight) != 0 && i13 <= 800 && i14 <= 800) {
                                                                            msb msbVar = new msb();
                                                                            str17 = str14;
                                                                            msbVar.alt = str17;
                                                                            msbVar.stickerset = new j5c();
                                                                            rsbVar.attributes.add(msbVar);
                                                                            lsb lsbVar = new lsb();
                                                                            lsbVar.w = options.outWidth;
                                                                            lsbVar.h = options.outHeight;
                                                                            rsbVar.attributes.add(lsbVar);
                                                                            z8 = z9;
                                                                            U = uo5.U(null, uo5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
                                                                            if (U != null) {
                                                                                rsbVar.thumbs.add(U);
                                                                                rsbVar.flags |= 1;
                                                                            }
                                                                            final String charSequence2 = charSequence != null ? charSequence.toString() : str17;
                                                                            hashMap = new HashMap();
                                                                            str18 = str12;
                                                                            if (str18 != null) {
                                                                                hashMap.put("originalPath", str18);
                                                                            }
                                                                            if (z3 && gsbVar == null) {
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
                                                                                String str29 = rsbVar.mime_type;
                                                                                if (str29 == null || !str29.toLowerCase().startsWith("image/webp")) {
                                                                                    String str30 = rsbVar.mime_type;
                                                                                    if ((str30 == null || !(str30.toLowerCase().startsWith("image/") || rsbVar.mime_type.toLowerCase().startsWith("video/mp4"))) && !n57.y(rsbVar)) {
                                                                                        i172222222 = 0;
                                                                                        if (gsbVar != null) {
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
                                                                                if (numArr == null || num2 == null || num2 == numArr[i172222222] || w80Var != null) {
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
                                                                            final rsb rsbVar32222222 = rsbVar;
                                                                            int i182222222 = i172222222;
                                                                            pm.h3(new Runnable() { // from class: n5a
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    n57 n57Var4 = n57.this;
                                                                                    l5 l5Var4 = l5Var2;
                                                                                    rsb rsbVar43 = rsbVar32222222;
                                                                                    String str282 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str292 = str19;
                                                                                    if (n57Var4 != null) {
                                                                                        u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar43, str282, null, hashMap2, false, false, str292);
                                                                                        return;
                                                                                    }
                                                                                    s6a b = s6a.b(rsbVar43, null, str282, j, n57Var, n57Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                                    b.H = i0dVar;
                                                                                    b.J = bu1Var;
                                                                                    b.K = j4aVar;
                                                                                    b.Q = j2;
                                                                                    b.L = z4;
                                                                                    b.S = j3;
                                                                                    b.T = j4;
                                                                                    b.V = s77Var;
                                                                                    b.k = i2;
                                                                                    b.j = w80Var;
                                                                                    u6a.B(l5Var4.a).q0(b);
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
                                                            if (rsbVar.mime_type.equals("image/webp")) {
                                                                options = new BitmapFactory.Options();
                                                                options.inJustDecodeBounds = true;
                                                                BitmapFactory.decodeFile(str4, options);
                                                                i13 = options.outWidth;
                                                                if (i13 != 0) {
                                                                    msb msbVar2 = new msb();
                                                                    str17 = str14;
                                                                    msbVar2.alt = str17;
                                                                    msbVar2.stickerset = new j5c();
                                                                    rsbVar.attributes.add(msbVar2);
                                                                    lsb lsbVar2 = new lsb();
                                                                    lsbVar2.w = options.outWidth;
                                                                    lsbVar2.h = options.outHeight;
                                                                    rsbVar.attributes.add(lsbVar2);
                                                                    z8 = z9;
                                                                    U = uo5.U(null, uo5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
                                                                    if (U != null) {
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
                                                                    final rsb rsbVar322222222 = rsbVar;
                                                                    int i1822222222 = i1722222222;
                                                                    pm.h3(new Runnable() { // from class: n5a
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            n57 n57Var4 = n57.this;
                                                                            l5 l5Var4 = l5Var2;
                                                                            rsb rsbVar43 = rsbVar322222222;
                                                                            String str282 = str4;
                                                                            HashMap hashMap2 = hashMap;
                                                                            String str292 = str19;
                                                                            if (n57Var4 != null) {
                                                                                u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar43, str282, null, hashMap2, false, false, str292);
                                                                                return;
                                                                            }
                                                                            s6a b = s6a.b(rsbVar43, null, str282, j, n57Var, n57Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                            b.H = i0dVar;
                                                                            b.J = bu1Var;
                                                                            b.K = j4aVar;
                                                                            b.Q = j2;
                                                                            b.L = z4;
                                                                            b.S = j3;
                                                                            b.T = j4;
                                                                            b.V = s77Var;
                                                                            b.k = i2;
                                                                            b.j = w80Var;
                                                                            u6a.B(l5Var4.a).q0(b);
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
                                                        final rsb rsbVar3222222222 = rsbVar;
                                                        int i18222222222 = i17222222222;
                                                        pm.h3(new Runnable() { // from class: n5a
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                n57 n57Var4 = n57.this;
                                                                l5 l5Var4 = l5Var2;
                                                                rsb rsbVar43 = rsbVar3222222222;
                                                                String str282 = str4;
                                                                HashMap hashMap2 = hashMap;
                                                                String str292 = str19;
                                                                if (n57Var4 != null) {
                                                                    u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar43, str282, null, hashMap2, false, false, str292);
                                                                    return;
                                                                }
                                                                s6a b = s6a.b(rsbVar43, null, str282, j, n57Var, n57Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                b.H = i0dVar;
                                                                b.J = bu1Var;
                                                                b.K = j4aVar;
                                                                b.Q = j2;
                                                                b.L = z4;
                                                                b.S = j3;
                                                                b.T = j4;
                                                                b.V = s77Var;
                                                                b.k = i2;
                                                                b.j = w80Var;
                                                                u6a.B(l5Var4.a).q0(b);
                                                            }
                                                        });
                                                        return i18222222222;
                                                    }
                                                    if (gsbVar != null) {
                                                        StringBuilder l = b50.l(str27, MediaStreamTrack.AUDIO_TRACK_KIND);
                                                        l.append(file2.length());
                                                        sb = l.toString();
                                                    } else {
                                                        StringBuilder l2 = b50.l(str27, "");
                                                        l2.append(file2.length());
                                                        sb = l2.toString();
                                                    }
                                                    str27 = sb;
                                                }
                                                z6 = false;
                                                if (w80Var == null) {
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
                                                rsbVar = null;
                                                if (rsbVar != null) {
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
                                                final rsb rsbVar32222222222 = rsbVar;
                                                int i182222222222 = i172222222222;
                                                pm.h3(new Runnable() { // from class: n5a
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        n57 n57Var4 = n57.this;
                                                        l5 l5Var4 = l5Var2;
                                                        rsb rsbVar43 = rsbVar32222222222;
                                                        String str282 = str4;
                                                        HashMap hashMap2 = hashMap;
                                                        String str292 = str19;
                                                        if (n57Var4 != null) {
                                                            u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar43, str282, null, hashMap2, false, false, str292);
                                                            return;
                                                        }
                                                        s6a b = s6a.b(rsbVar43, null, str282, j, n57Var, n57Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                        b.H = i0dVar;
                                                        b.J = bu1Var;
                                                        b.K = j4aVar;
                                                        b.Q = j2;
                                                        b.L = z4;
                                                        b.S = j3;
                                                        b.T = j4;
                                                        b.V = s77Var;
                                                        b.k = i2;
                                                        b.j = w80Var;
                                                        u6a.B(l5Var4.a).q0(b);
                                                    }
                                                });
                                                return i182222222222;
                                            }
                                            str7 = name;
                                            obj = "flac";
                                            obj2 = "opus";
                                            file2 = file;
                                            a = b20.a(file2);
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
                                            if (w80Var == null) {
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
                                            rsbVar = null;
                                            if (rsbVar != null) {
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
                                            final rsb rsbVar322222222222 = rsbVar;
                                            int i1822222222222 = i1722222222222;
                                            pm.h3(new Runnable() { // from class: n5a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    n57 n57Var4 = n57.this;
                                                    l5 l5Var4 = l5Var2;
                                                    rsb rsbVar43 = rsbVar322222222222;
                                                    String str282 = str4;
                                                    HashMap hashMap2 = hashMap;
                                                    String str292 = str19;
                                                    if (n57Var4 != null) {
                                                        u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar43, str282, null, hashMap2, false, false, str292);
                                                        return;
                                                    }
                                                    s6a b = s6a.b(rsbVar43, null, str282, j, n57Var, n57Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                    b.H = i0dVar;
                                                    b.J = bu1Var;
                                                    b.K = j4aVar;
                                                    b.Q = j2;
                                                    b.L = z4;
                                                    b.S = j3;
                                                    b.T = j4;
                                                    b.V = s77Var;
                                                    b.k = i2;
                                                    b.j = w80Var;
                                                    u6a.B(l5Var4.a).q0(b);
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
                                    a = b20.a(file2);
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
                                    if (w80Var == null) {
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
                                    rsbVar = null;
                                    if (rsbVar != null) {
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
                                    final rsb rsbVar3222222222222 = rsbVar;
                                    int i18222222222222 = i17222222222222;
                                    pm.h3(new Runnable() { // from class: n5a
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            n57 n57Var4 = n57.this;
                                            l5 l5Var4 = l5Var2;
                                            rsb rsbVar43 = rsbVar3222222222222;
                                            String str282 = str4;
                                            HashMap hashMap2 = hashMap;
                                            String str292 = str19;
                                            if (n57Var4 != null) {
                                                u6a.B(l5Var4.a).s(n57Var4, null, null, null, rsbVar43, str282, null, hashMap2, false, false, str292);
                                                return;
                                            }
                                            s6a b = s6a.b(rsbVar43, null, str282, j, n57Var, n57Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                            b.H = i0dVar;
                                            b.J = bu1Var;
                                            b.K = j4aVar;
                                            b.Q = j2;
                                            b.L = z4;
                                            b.S = j3;
                                            b.T = j4;
                                            b.V = s77Var;
                                            b.k = i2;
                                            b.j = w80Var;
                                            u6a.B(l5Var4.a).q0(b);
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

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final l5 l5Var, final w80 w80Var, final bu1 bu1Var, final ya3 ya3Var, final n57 n57Var, final n57 n57Var2, final n57 n57Var3, final s77 s77Var, final j4a j4aVar, final i0d i0dVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final boolean z, final boolean z2) {
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            return;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() == arrayList2.size()) {
            Utilities.e.b(new Runnable() { // from class: e6a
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
                    s77 s77Var2;
                    long j7;
                    int i4;
                    ArrayList arrayList7;
                    boolean z4;
                    long[] jArr = new long[1];
                    Integer[] numArr = new Integer[1];
                    long j8 = j;
                    boolean B = pth.B(j8);
                    ArrayList arrayList8 = arrayList;
                    String str4 = str;
                    w80 w80Var2 = w80Var;
                    l5 l5Var3 = l5Var;
                    int i5 = i;
                    String str5 = str2;
                    n57 n57Var4 = n57Var;
                    n57 n57Var5 = n57Var2;
                    i0d i0dVar2 = i0dVar;
                    String str6 = str5;
                    bu1 bu1Var2 = bu1Var;
                    ArrayList arrayList9 = arrayList4;
                    n57 n57Var6 = n57Var3;
                    boolean z5 = z;
                    ya3 ya3Var2 = ya3Var;
                    j4a j4aVar2 = j4aVar;
                    ya3 ya3Var3 = ya3Var2;
                    int i6 = i5;
                    long j9 = j2;
                    boolean z6 = z2;
                    String str7 = str4;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    s77 s77Var3 = s77Var;
                    if (arrayList8 != null) {
                        int size = arrayList8.size();
                        int i7 = 0;
                        i2 = 0;
                        int i8 = 0;
                        z3 = true;
                        while (i7 < size) {
                            ya3 ya3Var4 = ya3Var3;
                            String str8 = i7 == 0 ? str7 : null;
                            boolean z7 = z6;
                            if (B || size <= 1 || i8 % 10 != 0 || w80Var2 != null) {
                                s77Var2 = s77Var3;
                                j7 = j8;
                                i4 = i6;
                            } else {
                                s77Var2 = s77Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i4 = i6;
                                    u6a.y(l5Var3, j13, i4);
                                } else {
                                    i4 = i6;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i8 = 0;
                            }
                            int i9 = i8 + 1;
                            long j14 = jArr[0];
                            if ((w80Var2 == null && i9 == 10) || i7 == size - 1) {
                                arrayList7 = arrayList9;
                                z4 = true;
                            } else {
                                arrayList7 = arrayList9;
                                z4 = false;
                            }
                            String str9 = (String) arrayList8.get(i7);
                            s77 s77Var4 = s77Var2;
                            String str10 = (String) arrayList2.get(i7);
                            int i10 = i9;
                            String str11 = str6;
                            ArrayList arrayList10 = i7 == 0 ? arrayList7 : null;
                            String str12 = str7;
                            boolean z8 = ya3Var4 == null;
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
                            i2 = u6a.T(l5Var3, str9, str10, null, str11, j8, n57Var4, n57Var5, i0dVar2, bu1Var2, arrayList10, n57Var6, jArr, z4, str8, z5, i13, numArr, z8, j4aVar2, j10, z7, j11, j12, s77Var4, w80Var2, arrayList11 != null ? ((Integer) arrayList11.get(i7)).intValue() : -1);
                            l5 l5Var4 = l5Var3;
                            long j17 = jArr[0];
                            if (j14 != j17 || j17 == -1) {
                                i10 = 1;
                            }
                            if (i2 != 0 && z4 && w80Var2 == null && j17 != 0) {
                                u6a.y(l5Var4, j17, i13);
                                jArr[0] = 0;
                                i10 = 0;
                            }
                            int i14 = i11 + 1;
                            i6 = i13;
                            l5Var3 = l5Var4;
                            str6 = str11;
                            s77Var3 = s77Var4;
                            z3 = false;
                            arrayList8 = arrayList12;
                            arrayList9 = arrayList13;
                            str7 = str12;
                            j10 = j15;
                            ya3Var3 = ya3Var4;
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
                    s77 s77Var5 = s77Var3;
                    String str13 = str6;
                    ArrayList arrayList15 = arrayList9;
                    ya3 ya3Var5 = ya3Var3;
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
                            if (B || size2 <= 1 || i17 % 10 != 0 || w80Var2 != null) {
                                str3 = str13;
                                j5 = j8;
                            } else {
                                str3 = str13;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    u6a.y(l5Var5, j19, i15);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i17 = 0;
                            }
                            int i18 = i17 + 1;
                            long j20 = jArr[0];
                            boolean z11 = (w80Var2 == null && i18 == 10) || i16 == size2 + (-1);
                            Uri uri2 = (Uri) arrayList16.get(i16);
                            boolean z12 = ya3Var5 == null;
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
                            i2 = u6a.T(l5Var2, null, null, uri, str13, j8, n57Var4, n57Var5, i0dVar2, bu1Var2, arrayList17, n57Var6, jArr, z11, str15, z5, i20, numArr, z12, j4aVar2, j6, z13, j11, j12, s77Var5, w80Var2, intValue);
                            i15 = i20;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i21 = 1;
                            }
                            if (i2 == 0 || !z11 || w80Var2 != null || j21 == 0) {
                                i17 = i21;
                            } else {
                                u6a.y(l5Var2, j21, i15);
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
                    if (ya3Var5 != null) {
                        ((sr5) ya3Var5.b).e();
                    }
                    if (i23 != 0) {
                        pm.h3(new ff7(i23, l5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(l5 l5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, n57 n57Var, n57 n57Var2, boolean z, int i) {
        l5 l5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            l5Var2 = l5Var;
            ArrayList Z = ut6.e0(l5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            l5Var2 = l5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        U(i, j, 0L, 0L, 0L, l5Var2, null, null, null, n57Var, n57Var2, null, null, null, null, charSequence2 != null ? charSequence2.toString() : null, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, z, false);
    }

    public static void W(final l5 l5Var, final ArrayList arrayList, final long j, final n57 n57Var, final n57 n57Var2, final i0d i0dVar, final bu1 bu1Var, final boolean z, boolean z2, final n57 n57Var3, final foc focVar, final boolean z3, final int i, final int i2, final boolean z4, final ya3 ya3Var, final j4a j4aVar, final long j2, final boolean z5, final long j3, final long j4, final s77 s77Var, final w80 w80Var, final boolean z6) {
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
                if (((t6a) arrayList.get(i3)).h > 0) {
                    z7 = false;
                    break;
                }
                i3++;
            }
        }
        final long j5 = w80Var != null ? w80Var.a : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() { // from class: c6a
            @Override // java.lang.Runnable
            public final void run() {
                u6a.J(arrayList, j, z, z7, z8, l5Var, j5, n57Var3, focVar, n57Var, n57Var2, z3, i, i2, i0dVar, bu1Var, j4aVar, j2, z5, j3, j4, s77Var, w80Var, z6, ya3Var, z4);
            }
        });
    }

    public static void X(l5 l5Var, Uri uri, long j, n57 n57Var, n57 n57Var2, ya3 ya3Var, n57 n57Var3, boolean z, int i, j4a j4aVar) {
        Y(l5Var, null, null, uri, j, n57Var, n57Var2, null, null, null, ya3Var, 0, n57Var3, null, z, i, false, null, j4aVar, 0L, 0L, 0L, null);
    }

    public static void Y(l5 l5Var, String str, String str2, Uri uri, long j, n57 n57Var, n57 n57Var2, bu1 bu1Var, ArrayList arrayList, ArrayList arrayList2, ya3 ya3Var, int i, n57 n57Var3, bmf bmfVar, boolean z, int i2, boolean z2, CharSequence charSequence, j4a j4aVar, long j2, long j3, long j4, s77 s77Var) {
        t6a t6aVar = new t6a();
        t6aVar.c = str;
        t6aVar.e = str2;
        t6aVar.a = uri;
        if (charSequence != null) {
            t6aVar.d = charSequence.toString();
        }
        t6aVar.i = arrayList;
        t6aVar.h = i;
        if (arrayList2 != null) {
            t6aVar.j = new ArrayList(arrayList2);
        }
        t6aVar.k = bmfVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(t6aVar);
        W(l5Var, arrayList3, j, n57Var, n57Var2, null, bu1Var, z2, false, n57Var3, null, z, i2, 0, false, ya3Var, j4aVar, j2, false, j3, j4, s77Var, null, false);
    }

    public static void Z(l5 l5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        hg7.c0(l5Var.a).a.b(new o4a(charSequence, l5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, l5 l5Var, bu1 bu1Var, n57 n57Var, n57 n57Var2, n57 n57Var3, s77 s77Var, j4a j4aVar, i0d i0dVar, bmf bmfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, boolean z, boolean z2, boolean z3) {
        if (str == null || str.length() == 0) {
            return;
        }
        new Thread(new j5a(i, i2, j, j2, j3, j4, l5Var, bu1Var, n57Var3, n57Var, n57Var2, s77Var, j4aVar, i0dVar, bmfVar, charSequence, str, str2, arrayList, photo, z3, z, z2)).start();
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

    public static void i(qrc qrcVar) {
        if (qrcVar != null) {
            qrcVar.parentRichText = null;
            qrc qrcVar2 = qrcVar.text;
            if (qrcVar2 != null) {
                i(qrcVar2);
            }
            ArrayList<qrc> arrayList = qrcVar.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    qrc qrcVar3 = arrayList.get(i);
                    i++;
                    i(qrcVar3);
                }
            }
        }
    }

    public static void j(oic oicVar, IdentityHashMap identityHashMap) {
        if (oicVar == null || identityHashMap.put(oicVar, Boolean.TRUE) != null) {
            return;
        }
        for (Field field : oicVar.getClass().getFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                try {
                    Object obj = field.get(oicVar);
                    if (obj instanceof qrc) {
                        i((qrc) obj);
                    } else if (obj instanceof oic) {
                        j((oic) obj, identityHashMap);
                    } else if (obj instanceof rkc) {
                        i(((rkc) obj).text);
                        i(((rkc) obj).credit);
                    } else if (obj instanceof List) {
                        for (Object obj2 : (List) obj) {
                            if (obj2 instanceof oic) {
                                j((oic) obj2, identityHashMap);
                            } else if (obj2 instanceof qrc) {
                                i((qrc) obj2);
                            } else if ((obj2 instanceof skc) || (obj2 instanceof xkc)) {
                                for (Field field2 : obj2.getClass().getFields()) {
                                    if (!Modifier.isStatic(field2.getModifiers())) {
                                        try {
                                            Object obj3 = field2.get(obj2);
                                            if (obj3 instanceof qrc) {
                                                i((qrc) obj3);
                                            } else if (obj3 instanceof List) {
                                                for (Object obj4 : (List) obj3) {
                                                    if (obj4 instanceof oic) {
                                                        j((oic) obj4, identityHashMap);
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
            byte b = 0;
            for (int i = 0; i < size; i++) {
                esb esbVar = (esb) arrayList.get(i);
                if (esbVar instanceof psb) {
                    qsb qsbVar = new qsb(b);
                    qsbVar.flags = esbVar.flags;
                    qsbVar.round_message = esbVar.round_message;
                    qsbVar.supports_streaming = ((psb) esbVar).supports_streaming;
                    qsbVar.duration = esbVar.duration;
                    qsbVar.w = esbVar.w;
                    qsbVar.h = esbVar.h;
                    arrayList2.add(qsbVar);
                } else {
                    arrayList2.add(esbVar);
                }
            }
        }
        return arrayList2;
    }

    public static h4c l0(prc prcVar, ArrayList arrayList) {
        h4c h4cVar = new h4c();
        if (prcVar != null) {
            h4cVar.rtl = prcVar.rtl;
            h4cVar.blocks = new ArrayList<>(prcVar.blocks.size());
            byte b = 0;
            for (int i = 0; i < prcVar.blocks.size(); i++) {
                h4cVar.blocks.add(x0(prcVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = prcVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                h4cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = prcVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    h3c h3cVar = new h3c(b);
                    h3cVar.id = photo2.id;
                    h3cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    h3cVar.file_reference = bArr;
                    h4cVar.photos.add(h3cVar);
                }
            }
            ArrayList<dsb> arrayList4 = prcVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                h4cVar.flags |= 8;
                ArrayList<dsb> arrayList5 = prcVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    dsb dsbVar = arrayList5.get(i3);
                    i3++;
                    dsb dsbVar2 = dsbVar;
                    izb izbVar = new izb(b);
                    izbVar.id = dsbVar2.id;
                    izbVar.access_hash = dsbVar2.access_hash;
                    byte[] bArr2 = dsbVar2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    izbVar.file_reference = bArr2;
                    h4cVar.documents.add(izbVar);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                h4cVar.flags |= 16;
                h4cVar.users.addAll(arrayList);
            }
        }
        return h4cVar;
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
        long f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (!i21.a) {
                return null;
            }
            xc4.b("video hasn't avc1 atom");
            return null;
        }
        long length = new File(str).length();
        int B = MediaController.B(str);
        if (B == -1) {
            B = iArr[3];
        }
        float f2 = iArr[4];
        long j2 = iArr[5];
        int i = iArr[7];
        bmf bmfVar = new bmf();
        bmfVar.a = -1L;
        bmfVar.b = -1L;
        bmfVar.m = B;
        bmfVar.o = str;
        bmfVar.p = j;
        bmfVar.n = i;
        bmfVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i2 = iArr[1];
        bmfVar.h = i2;
        bmfVar.k = i2;
        int i3 = iArr[2];
        bmfVar.i = i3;
        bmfVar.l = i3;
        bmfVar.g = iArr[8];
        bmfVar.w = (long) (f2 * 1000.0f);
        float max = Math.max(i2, i3);
        float f3 = 1280.0f;
        int i4 = max > 1280.0f ? 4 : max > 854.0f ? 3 : max > 640.0f ? 2 : 1;
        cr3 q = cr3.q(yhf.w0);
        int e = a.e();
        int round = Math.round((e == 1 ? q.p().h : e == 2 ? q.o().h : q.n().h) / (100.0f / i4));
        if (round > i4) {
            round = i4;
        }
        if (new File(str).length() < 1048576000) {
            if (round != i4 || Math.max(bmfVar.h, bmfVar.i) > 1280) {
                if (round == 1) {
                    f3 = 432.0f;
                } else if (round == 2) {
                    f3 = 640.0f;
                } else if (round == 3) {
                    f3 = 848.0f;
                }
                int i5 = bmfVar.h;
                int i6 = bmfVar.i;
                float f4 = f3 / (i5 > i6 ? i5 : i6);
                bmfVar.k = Math.round((i5 * f4) / 2.0f) << 1;
                bmfVar.l = Math.round((bmfVar.i * f4) / 2.0f) << 1;
            } else {
                z = false;
            }
            B = MediaController.O(bmfVar.i, bmfVar.h, B, bmfVar.l, bmfVar.k);
        } else {
            z = false;
        }
        if (z) {
            bmfVar.m = B;
            f = (long) tm6.f(f2 / 1000.0f, MediaController.q(bmfVar.k, bmfVar.l, B, false), 8.0f, j2);
            bmfVar.q = f;
        } else {
            bmfVar.k = bmfVar.h;
            bmfVar.l = bmfVar.i;
            bmfVar.m = B;
            bmfVar.q = length;
            f = length;
        }
        if (f == 0) {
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
        qnc U;
        qnc U2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            qnc y = sc4.y(tL_photo.sizes, 90, false, null, false);
            if ((y instanceof znc) || (y instanceof tnc)) {
                z3 = true;
            } else {
                sc4.I(l5Var.a);
                z3 = sc4.M(y, null, true, true).exists();
            }
            qnc y2 = sc4.y(tL_photo.sizes, pm.b1(z2), false, null, false);
            sc4.I(l5Var.a);
            boolean exists = sc4.M(y2, null, false, true).exists();
            if (z3 && exists) {
                return;
            }
            Bitmap H = uo5.H(str, uri, pm.b1(false), pm.b1(false), true);
            if (H == null) {
                H = uo5.H(str, uri, 800.0f, 800.0f, true);
            }
            Bitmap bitmap = H;
            if (!exists && (U2 = uo5.U(y2, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(false), pm.b1(false), 80, false, 101, 101, false)) != y2) {
                tL_photo.sizes.add(0, U2);
            }
            if (!z3 && (U = uo5.U(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                tL_photo.sizes.add(0, U);
            }
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        if (tLObject instanceof rsb) {
            rsb rsbVar = (rsb) tLObject;
            if ((n57.Y4(rsbVar) || n57.a4(rsbVar)) && n57.k3(rsbVar)) {
                ArrayList<qnc> arrayList = rsbVar.thumbs;
                int i = jq7.q5;
                qnc y3 = sc4.y(arrayList, jq7.q5, false, null, false);
                if ((y3 instanceof znc) || (y3 instanceof tnc)) {
                    return;
                }
                sc4.I(l5Var.a);
                if (sc4.M(y3, null, true, true).exists()) {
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
                ArrayList<qnc> arrayList2 = rsbVar.thumbs;
                float f = i;
                int i2 = i > 90 ? 80 : 55;
                ThreadLocal threadLocal = uo5.I;
                arrayList2.set(0, uo5.U(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i2, false, 0, 0, true));
            }
        }
    }

    public static void w(String str, psb psbVar, bmf bmfVar) {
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
                psbVar.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                psbVar.h = Integer.parseInt(extractMetadata2);
            }
            if (mediaMetadataRetriever.extractMetadata(9) != null) {
                psbVar.duration = Long.parseLong(r3) / 1000.0d;
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata3 != null) {
                int intValue = Utilities.A(extractMetadata3).intValue();
                if (bmfVar == null && (intValue == 90 || intValue == 270)) {
                    int i = psbVar.w;
                    psbVar.w = psbVar.h;
                    psbVar.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            xc4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    xc4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    psbVar.duration = create.getDuration() / 1000.0d;
                    psbVar.w = create.getVideoWidth();
                    psbVar.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                xc4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    xc4.g(e6, true);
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
                xc4.g(e, true);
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

    public static oic x0(oic oicVar) {
        g0c g0cVar;
        if (!(oicVar instanceof wjc)) {
            return oicVar;
        }
        wjc wjcVar = (wjc) oicVar;
        pic picVar = new pic();
        dwb dwbVar = wjcVar.geo;
        if (dwbVar instanceof fwb) {
            h0c h0cVar = new h0c();
            h0cVar.lat = dwbVar.lat;
            h0cVar._long = dwbVar._long;
            int i = dwbVar.accuracy_radius;
            if (i != 0) {
                h0cVar.flags |= 1;
                h0cVar.accuracy_radius = i;
            }
            g0cVar = h0cVar;
        } else {
            g0cVar = new i0c();
        }
        picVar.geo = g0cVar;
        picVar.zoom = wjcVar.zoom;
        picVar.w = wjcVar.w;
        picVar.h = wjcVar.h;
        picVar.caption = wjcVar.caption;
        return picVar;
    }

    public static void y(l5 l5Var, long j, int i) {
        pm.h3(new tx1((Object) l5Var, j, i, (byte) 5));
    }

    public final n6a A(long j) {
        return (n6a) this.H.f(j);
    }

    public final Boolean E(n57 n57Var, t1d t1dVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(n57Var.j1()), Integer.valueOf(t1dVar.id))));
    }

    public final long H(long j) {
        return ((Long) this.x.g(j, 0L)).longValue();
    }

    public final boolean I(int i) {
        return this.c.indexOfKey(i) >= 0 || this.d.indexOfKey(i) >= 0;
    }

    public final void K(k6a k6aVar) {
        L(k6aVar, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [c1c] */
    /* JADX WARN: Type inference failed for: r0v13, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v17, types: [c1c] */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v25, types: [c1c] */
    public final void L(k6a k6aVar, int i) {
        kzb kzbVar;
        qzb qzbVar;
        String str;
        c1c c1cVar;
        r2c r2cVar;
        c1c c1cVar2;
        n57 n57Var;
        qnc qncVar;
        ArrayList arrayList;
        qnc qncVar2;
        int i2;
        c1c c1cVar3;
        r2c r2cVar2;
        bmf bmfVar;
        c1c a0;
        qnc qncVar3;
        u6a u6aVar = this;
        k6a k6aVar2 = k6aVar;
        byte b = k6aVar2.e;
        boolean z = true;
        if (b == 0) {
            String str2 = k6aVar2.l;
            if (str2 != null) {
                u6aVar.d0(str2, k6aVar2);
                uo5.z().I(u6aVar.currentAccount, k6aVar2.l, "file");
                return;
            }
            TLMethod tLMethod = k6aVar2.c;
            int i3 = u6aVar.currentAccount;
            if (tLMethod != null) {
                sc4.I(i3);
                String file = sc4.L(k6aVar2.g).toString();
                u6aVar.d0(file, k6aVar2);
                u6aVar.getFileLoader().k0(false, 16777216, file, true);
                u6aVar.g0(k6aVar2.m);
                return;
            }
            sc4.I(i3);
            String file2 = sc4.L(k6aVar2.g).toString();
            if (k6aVar2.d != null && (qncVar3 = k6aVar2.g) != null && qncVar3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    sc4.I(u6aVar.currentAccount);
                    file2 = sc4.M(k6aVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    u6aVar.d0(sc4.t(null, k6aVar2.g), k6aVar2);
                    u6aVar.getFileLoader().Y(vo5.f(k6aVar2.g, k6aVar2.h), k6aVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            u6aVar.d0(file2, k6aVar2);
            u6aVar.getFileLoader().k0(true, 16777216, file2, true);
            u6aVar.g0(k6aVar2.m);
            return;
        }
        if (b == 1) {
            bmf bmfVar2 = k6aVar2.o;
            if (bmfVar2 != null && bmfVar2.b() && k6aVar2.p) {
                n57 n57Var2 = k6aVar2.m;
                String str3 = n57Var2.k.attachPath;
                dsb I0 = n57Var2.I0();
                if (str3 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(sc4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    sb.append(k6aVar2.o.O ? "webm" : "mp4");
                    str3 = sb.toString();
                }
                u6aVar.d0(str3, k6aVar2);
                k6aVar2.o.getClass();
                MediaController.x().e0(k6aVar2.m, false, true, false);
                u6aVar.g0(k6aVar2.m);
                return;
            }
            bmf bmfVar3 = k6aVar2.o;
            if (bmfVar3 != null) {
                qzb qzbVar2 = bmfVar3.x;
                i2 = 4;
                if (qzbVar2 != null) {
                    TLMethod tLMethod2 = k6aVar2.c;
                    (tLMethod2 instanceof cfe ? ((cfe) tLMethod2).media : tLMethod2 instanceof d6e ? ((d6e) tLMethod2).media : tLMethod2 instanceof p7e ? ((p7e) tLMethod2).answer.input_media : ((d9e) tLMethod2).media).file = qzbVar2;
                    bmfVar3.x = null;
                } else if (bmfVar3.y != null) {
                    drb drbVar = (drb) k6aVar2.d;
                    nqb nqbVar = drbVar.media;
                    nqbVar.size = bmfVar3.q;
                    nqbVar.key = bmfVar3.z;
                    nqbVar.iv = bmfVar3.A;
                    jx9 secretChatHelper = u6aVar.getSecretChatHelper();
                    n57 n57Var3 = k6aVar2.m;
                    secretChatHelper.j(drbVar, n57Var3.k, k6aVar2.n, k6aVar2.o.y, k6aVar2.f, n57Var3);
                    k6aVar2.o.y = null;
                    return;
                }
            } else {
                i2 = 4;
            }
            TLMethod tLMethod3 = k6aVar2.c;
            if (tLMethod3 == null) {
                n57 n57Var4 = k6aVar2.m;
                String str4 = n57Var4.k.attachPath;
                dsb I02 = n57Var4.I0();
                if (str4 == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(sc4.B(i2));
                    sb2.append("/");
                    str4 = tm6.s(sb2, I02.id, ".mp4");
                }
                if (k6aVar2.d != null && I02.dc_id != 0) {
                    File file4 = new File(str4);
                    if (!file4.exists()) {
                        sc4 fileLoader = u6aVar.getFileLoader();
                        a9c a9cVar = k6aVar2.m.k;
                        fileLoader.getClass();
                        file4 = sc4.P(a9cVar, false, true);
                        if (file4 != null && file4.exists()) {
                            a9c a9cVar2 = k6aVar2.m.k;
                            String absolutePath = file4.getAbsolutePath();
                            a9cVar2.attachPath = absolutePath;
                            k6aVar2.m.y0 = true;
                            str4 = absolutePath;
                        }
                    }
                    if (file4 == null || (!file4.exists() && k6aVar2.m.I0() != null)) {
                        sc4 fileLoader2 = u6aVar.getFileLoader();
                        dsb I03 = k6aVar2.m.I0();
                        fileLoader2.getClass();
                        file4 = sc4.M(I03, null, false, true);
                        if (file4 != null && file4.exists()) {
                            a9c a9cVar3 = k6aVar2.m.k;
                            String absolutePath2 = file4.getAbsolutePath();
                            a9cVar3.attachPath = absolutePath2;
                            k6aVar2.m.y0 = true;
                            str4 = absolutePath2;
                        }
                    }
                    if (file4 == null || (!file4.exists() && k6aVar2.m.I0() != null)) {
                        sc4 fileLoader3 = u6aVar.getFileLoader();
                        dsb I04 = k6aVar2.m.I0();
                        fileLoader3.getClass();
                        file4 = sc4.M(I04, null, true, true);
                        if (file4 != null && file4.exists()) {
                            a9c a9cVar4 = k6aVar2.m.k;
                            String absolutePath3 = file4.getAbsolutePath();
                            a9cVar4.attachPath = absolutePath3;
                            k6aVar2.m.y0 = true;
                            str4 = absolutePath3;
                        }
                    }
                    if (file4 == null || !file4.exists()) {
                        u6aVar.d0(sc4.t(null, I02), k6aVar2);
                        u6aVar.getFileLoader().a0(I02, k6aVar2.K, 3, 0);
                        return;
                    }
                }
                String str5 = str4;
                u6aVar.d0(str5, k6aVar2);
                bmf bmfVar4 = k6aVar2.m.r0;
                if (bmfVar4 != null) {
                    if (!bmfVar4.P) {
                        if (bmfVar4.b()) {
                            u6aVar.getFileLoader().j0(str5, true, false, I02.size, 33554432, false);
                        }
                    }
                    u6aVar.g0(k6aVar2.m);
                    return;
                }
                u6aVar.getFileLoader().k0(true, 33554432, str5, false);
                u6aVar.g0(k6aVar2.m);
                return;
            }
            if (tLMethod3 instanceof cfe) {
                cfe cfeVar = (cfe) tLMethod3;
                c1cVar3 = cfeVar.media;
                r2cVar2 = cfeVar.peer;
            } else if (tLMethod3 instanceof d6e) {
                d6e d6eVar = (d6e) tLMethod3;
                c1cVar3 = d6eVar.media;
                r2cVar2 = d6eVar.peer;
            } else if (tLMethod3 instanceof p7e) {
                p7e p7eVar = (p7e) tLMethod3;
                c1cVar3 = p7eVar.answer.input_media;
                r2cVar2 = p7eVar.peer;
            } else {
                d9e d9eVar = (d9e) tLMethod3;
                c1cVar3 = d9eVar.media;
                r2cVar2 = d9eVar.peer;
            }
            if (c1cVar3 instanceof m1c) {
                m1c m1cVar = (m1c) c1cVar3;
                if (!m1cVar.extended_media.isEmpty()) {
                    c1cVar3 = m1cVar.extended_media.get(0);
                }
            }
            if ((c1cVar3 instanceof r1c) && (a0 = i88.a0((r1c) c1cVar3)) != null) {
                c1cVar3 = a0;
            }
            qzb qzbVar3 = c1cVar3.file;
            if (qzbVar3 == null && !(c1cVar3 instanceof f1c) && k6aVar2.p) {
                n57 n57Var5 = k6aVar2.m;
                String str6 = n57Var5.k.attachPath;
                dsb I05 = n57Var5.I0();
                rsb rsbVar = k6aVar2.m.E1;
                if (rsbVar != null) {
                    I05 = rsbVar;
                }
                if (str6 == null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(sc4.B(i2));
                    sb3.append("/");
                    str6 = tm6.s(sb3, I05.id, ".mp4");
                }
                String str7 = str6;
                u6aVar.d0(str7, k6aVar2);
                bmf bmfVar5 = k6aVar2.m.r0;
                if (bmfVar5 != null) {
                    if (!bmfVar5.P) {
                        if (bmfVar5.b()) {
                            u6aVar.getFileLoader().j0(str7, false, false, I05.size, 33554432, false);
                        }
                    }
                    u6aVar.g0(k6aVar2.m);
                    return;
                }
                u6aVar.getFileLoader().k0(false, 33554432, str7, false);
                u6aVar.g0(k6aVar2.m);
                return;
            }
            g3c g3cVar = c1cVar3.video_cover;
            if (g3cVar == null && k6aVar2.j == null && k6aVar2.i != null && k6aVar2.q) {
                String str8 = sc4.B(i2) + "/" + k6aVar2.i.location.volume_id + "_" + k6aVar2.i.location.local_id + ".jpg";
                u6aVar.d0(str8, k6aVar2);
                u6aVar.getFileLoader().k0(false, 16777216, str8, true);
                u6aVar.g0(k6aVar2.m);
                return;
            }
            if (k6aVar2.k && (c1cVar3 instanceof w1c) && qzbVar3 != null && k6aVar2.j != null) {
                rge rgeVar = new rge();
                rgeVar.peer = r2cVar2;
                c1cVar3.video_cover = null;
                rgeVar.media = c1cVar3;
                u6aVar.getConnectionsManager().sendRequest(rgeVar, new pk3(u6aVar, k6aVar2, c1cVar3.spoiler, c1cVar3.ttl_seconds));
                return;
            }
            if (g3cVar == null && k6aVar2.j != null && k6aVar2.q) {
                rge rgeVar2 = new rge();
                rgeVar2.peer = r2cVar2;
                x1c x1cVar = new x1c();
                x1cVar.file = k6aVar2.j;
                rgeVar2.media = x1cVar;
                u6aVar.getConnectionsManager().sendRequest(rgeVar2, new i5a(u6aVar, c1cVar3, k6aVar2, z ? 1 : 0));
                return;
            }
            n57 n57Var6 = k6aVar2.m;
            String str9 = sc4.B(i2) + "/" + k6aVar2.g.location.volume_id + "_" + k6aVar2.g.location.local_id + "." + ((n57Var6 == null || (bmfVar = n57Var6.r0) == null || !bmfVar.O) ? "jpg" : "webp");
            u6aVar.d0(str9, k6aVar2);
            u6aVar.getFileLoader().k0(false, 16777216, str9, true);
            u6aVar.g0(k6aVar2.m);
            return;
        }
        if (b == 2) {
            String str10 = k6aVar2.l;
            if (str10 != null) {
                u6aVar.d0(str10, k6aVar2);
                uo5.z().I(u6aVar.currentAccount, k6aVar2.l, "gif");
                return;
            }
            TLMethod tLMethod4 = k6aVar2.c;
            if (tLMethod4 != null) {
                c1c c1cVar4 = tLMethod4 instanceof cfe ? ((cfe) tLMethod4).media : tLMethod4 instanceof d6e ? ((d6e) tLMethod4).media : tLMethod4 instanceof p7e ? ((p7e) tLMethod4).answer.input_media : ((d9e) tLMethod4).media;
                if (c1cVar4.file == null) {
                    String str11 = k6aVar2.m.k.attachPath;
                    u6aVar.d0(str11, k6aVar2);
                    u6aVar.getFileLoader().k0(k6aVar2.c == null, 67108864, str11, false);
                    u6aVar.g0(k6aVar2.m);
                    return;
                }
                if (c1cVar4.thumb != null || (qncVar2 = k6aVar2.g) == null || (qncVar2 instanceof znc)) {
                    return;
                }
                String str12 = sc4.B(4) + "/" + k6aVar2.g.location.volume_id + "_" + k6aVar2.g.location.local_id + ".jpg";
                u6aVar.d0(str12, k6aVar2);
                u6aVar.getFileLoader().k0(false, 16777216, str12, true);
                u6aVar.g0(k6aVar2.m);
                return;
            }
            n57 n57Var7 = k6aVar2.m;
            String str13 = n57Var7.k.attachPath;
            dsb I06 = n57Var7.I0();
            if (k6aVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str13);
                if (!file5.exists()) {
                    sc4 fileLoader4 = u6aVar.getFileLoader();
                    a9c a9cVar5 = k6aVar2.m.k;
                    fileLoader4.getClass();
                    file5 = sc4.P(a9cVar5, false, true);
                    if (file5 != null && file5.exists()) {
                        a9c a9cVar6 = k6aVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        a9cVar6.attachPath = absolutePath4;
                        k6aVar2.m.y0 = true;
                        str13 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && k6aVar2.m.I0() != null)) {
                    sc4 fileLoader5 = u6aVar.getFileLoader();
                    dsb I07 = k6aVar2.m.I0();
                    fileLoader5.getClass();
                    file5 = sc4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        a9c a9cVar7 = k6aVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        a9cVar7.attachPath = absolutePath5;
                        k6aVar2.m.y0 = true;
                        str13 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && k6aVar2.m.I0() != null)) {
                    sc4 fileLoader6 = u6aVar.getFileLoader();
                    dsb I08 = k6aVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = sc4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        a9c a9cVar8 = k6aVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        a9cVar8.attachPath = absolutePath6;
                        k6aVar2.m.y0 = true;
                        str13 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    u6aVar.d0(sc4.t(null, I06), k6aVar2);
                    u6aVar.getFileLoader().a0(I06, k6aVar2.K, 3, 0);
                    return;
                }
            }
            u6aVar.d0(str13, k6aVar2);
            u6aVar.getFileLoader().k0(true, 67108864, str13, false);
            u6aVar.g0(k6aVar2.m);
            return;
        }
        if (b == 3) {
            String str14 = k6aVar2.m.k.attachPath;
            u6aVar.d0(str14, k6aVar2);
            u6aVar.getFileLoader().k0(k6aVar2.c == null, ConnectionsManager.FileTypeAudio, str14, true);
            u6aVar.g0(k6aVar2.m);
            return;
        }
        if (b != 4) {
            if (b == 5) {
                String str15 = "stickerset_" + k6aVar2.m.j1();
                lce lceVar = new lce();
                lceVar.stickerset = (a5c) k6aVar2.K;
                u6aVar.getConnectionsManager().sendRequest(lceVar, new k58((fq7) u6aVar, (Object) k6aVar2, str15, (byte) 12));
                u6aVar.d0(str15, k6aVar2);
                return;
            }
            return;
        }
        boolean z2 = i < 0;
        if (k6aVar2.p || k6aVar2.q) {
            int size = i < 0 ? k6aVar2.x.size() - 1 : i;
            n57 n57Var8 = (n57) k6aVar2.x.get(size);
            dsb I09 = n57Var8.I0();
            if (I09 == null && (n57.r1(n57Var8) instanceof yec)) {
                yec yecVar = (yec) n57.r1(n57Var8);
                zdc zdcVar = size >= yecVar.extended_media.size() ? null : yecVar.extended_media.get(size);
                fec fecVar = zdcVar instanceof aec ? ((aec) zdcVar).media : null;
                I09 = fecVar == null ? null : fecVar.document;
            }
            if (I09 == null && (n57.r1(n57Var8) instanceof bfc)) {
                fec d0 = i88.d0((bfc) n57.r1(n57Var8), ((Integer) k6aVar2.C.get(size)).intValue());
                I09 = d0 == null ? null : d0.document;
            }
            if (I09 != null) {
                bmf bmfVar6 = k6aVar2.o;
                if (bmfVar6 != null && bmfVar6.b() && k6aVar2.p) {
                    String str16 = n57Var8.k.attachPath;
                    if (str16 == null) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(sc4.B(4));
                        sb4.append("/");
                        str16 = tm6.s(sb4, I09.id, ".mp4");
                    }
                    u6aVar.d0(str16, k6aVar2);
                    k6aVar2.E.put(n57Var8, str16);
                    k6aVar2.E.put(str16.concat("_i"), n57Var8);
                    qnc qncVar4 = k6aVar2.g;
                    if (qncVar4 != null && qncVar4.location != null) {
                        k6aVar2.E.put(str16.concat("_t"), k6aVar2.g);
                    }
                    qnc qncVar5 = k6aVar2.i;
                    if (qncVar5 != null && qncVar5.location != null) {
                        k6aVar2.E.put(str16.concat("_ct"), k6aVar2.i);
                    }
                    k6aVar2.o.getClass();
                    MediaController.x().e0(n57Var8, false, true, false);
                    k6aVar2.m = n57Var8;
                    u6aVar.g0(n57Var8);
                } else {
                    String str17 = n57Var8.k.attachPath;
                    if (str17 == null) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(sc4.B(4));
                        sb5.append("/");
                        str = "_i";
                        str17 = tm6.s(sb5, I09.id, ".mp4");
                    } else {
                        str = "_i";
                    }
                    TLMethod tLMethod5 = k6aVar2.c;
                    if (tLMethod5 != null) {
                        if (tLMethod5 instanceof efe) {
                            efe efeVar = (efe) tLMethod5;
                            r2cVar = efeVar.peer;
                            c1cVar = efeVar.multi_media.get(size).media;
                        } else if (tLMethod5 instanceof cfe) {
                            cfe cfeVar2 = (cfe) tLMethod5;
                            r2cVar = cfeVar2.peer;
                            c1c c1cVar5 = cfeVar2.media;
                            if (c1cVar5 instanceof m1c) {
                                c1cVar = ((m1c) c1cVar5).extended_media.get(size);
                            } else {
                                if (c1cVar5 instanceof r1c) {
                                    c1cVar = i88.c0((r1c) c1cVar5, ((Integer) k6aVar2.C.get(size)).intValue());
                                }
                                c1cVar = null;
                            }
                        } else if (tLMethod5 instanceof d6e) {
                            d6e d6eVar2 = (d6e) tLMethod5;
                            r2cVar = d6eVar2.peer;
                            c1c c1cVar6 = d6eVar2.media;
                            if (c1cVar6 instanceof m1c) {
                                c1cVar = ((m1c) c1cVar6).extended_media.get(size);
                            } else {
                                if (c1cVar6 instanceof r1c) {
                                    c1cVar = i88.c0((r1c) c1cVar6, ((Integer) k6aVar2.C.get(size)).intValue());
                                }
                                c1cVar = null;
                            }
                        } else {
                            c1cVar = null;
                            r2cVar = null;
                        }
                        if (c1cVar == null || c1cVar.file != null || (c1cVar instanceof f1c) || !k6aVar2.p) {
                            String str18 = str;
                            String str19 = str17;
                            qnc qncVar6 = k6aVar2.i;
                            if (qncVar6 != null) {
                                qncVar = qncVar6;
                                if (k6aVar2.j == null && c1cVar != null && c1cVar.video_cover == null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(sc4.B(4));
                                    sb6.append("/");
                                    c1c c1cVar7 = c1cVar;
                                    sb6.append(k6aVar2.i.location.volume_id);
                                    sb6.append("_");
                                    sb6.append(k6aVar2.i.location.local_id);
                                    sb6.append(".jpg");
                                    String sb7 = sb6.toString();
                                    u6aVar.d0(sb7, k6aVar2);
                                    qnc qncVar7 = k6aVar2.i;
                                    if (qncVar7 != null && qncVar7.location != null) {
                                        StringBuilder sb8 = new StringBuilder();
                                        sb8.append(sc4.B(4));
                                        sb8.append("/");
                                        sb8.append(k6aVar2.i.location.volume_id);
                                        sb8.append("_");
                                        String k = dja.k(sb8, k6aVar2.i.location.local_id, ".jpg");
                                        k6aVar2.E.put(str19.concat("_ct"), k6aVar2.i);
                                        k6aVar2.E.put(k.concat("_doc"), str19);
                                    }
                                    k6aVar2.E.put(sb7.concat("_o"), str19);
                                    k6aVar2.E.put(str19.concat(str18), n57Var8);
                                    k6aVar2.E.put(n57Var8, sb7);
                                    k6aVar2.E.put(sb7, c1cVar7);
                                    u6aVar.getFileLoader().k0(false, 16777216, sb7, true);
                                    u6aVar.g0(n57Var8);
                                } else {
                                    c1cVar2 = c1cVar;
                                    n57Var = n57Var8;
                                }
                            } else {
                                c1cVar2 = c1cVar;
                                n57Var = n57Var8;
                                qncVar = qncVar6;
                            }
                            if (qncVar != null && k6aVar2.j != null && c1cVar2 != null && c1cVar2.video_cover == null && (c1cVar2 instanceof w1c) && c1cVar2.file != null && (k6aVar2.c instanceof efe) && (arrayList = k6aVar2.D) != null && size >= 0 && size < arrayList.size() && Boolean.TRUE.equals(k6aVar2.D.get(size))) {
                                qzb qzbVar4 = k6aVar2.j;
                                c1cVar2.video_cover = null;
                                rge rgeVar3 = new rge();
                                rgeVar3.peer = r2cVar;
                                rgeVar3.media = c1cVar2;
                                k6aVar2 = k6aVar;
                                u6aVar.getConnectionsManager().sendRequest(rgeVar3, new bv(u6aVar, qzbVar4, (w1c) c1cVar2, k6aVar, size, str19));
                                u6aVar = this;
                            } else if (k6aVar2.i == null || k6aVar2.j == null || c1cVar2 == null || c1cVar2.video_cover != null) {
                                u6aVar = this;
                                c1c c1cVar8 = c1cVar2;
                                if (k6aVar2.g != null) {
                                    String str20 = sc4.B(4) + "/" + k6aVar2.g.location.volume_id + "_" + k6aVar2.g.location.local_id + ".jpg";
                                    u6aVar.d0(str20, k6aVar2);
                                    k6aVar2.E.put(str20.concat("_o"), str19);
                                    k6aVar2.E.put(n57Var, str20);
                                    k6aVar2.E.put(str20, c1cVar8);
                                    u6aVar.getFileLoader().k0(false, 16777216, str20, true);
                                    u6aVar.g0(n57Var);
                                }
                            } else {
                                rge rgeVar4 = new rge();
                                rgeVar4.peer = r2cVar;
                                x1c x1cVar2 = new x1c();
                                x1cVar2.file = k6aVar2.j;
                                rgeVar4.media = x1cVar2;
                                u6aVar = this;
                                getConnectionsManager().sendRequest(rgeVar4, new wo0((Object) u6aVar, (Object) c1cVar2, (Object) k6aVar2, (Object) str19, (Object) n57Var, (byte) 17));
                            }
                        } else {
                            u6aVar.d0(str17, k6aVar2);
                            k6aVar2.E.put(n57Var8, str17);
                            k6aVar2.E.put(str17, c1cVar);
                            k6aVar2.E.put(str17.concat(str), n57Var8);
                            qnc qncVar8 = k6aVar2.g;
                            if (qncVar8 != null && qncVar8.location != null) {
                                k6aVar2.E.put(str17.concat("_t"), k6aVar2.g);
                            }
                            qnc qncVar9 = k6aVar2.i;
                            if (qncVar9 != null && qncVar9.location != null) {
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append(sc4.B(4));
                                sb9.append("/");
                                sb9.append(k6aVar2.i.location.volume_id);
                                sb9.append("_");
                                String k2 = dja.k(sb9, k6aVar2.i.location.local_id, ".jpg");
                                k6aVar2.E.put(str17.concat("_ct"), k6aVar2.i);
                                k6aVar2.E.put(k2.concat("_doc"), str17);
                            }
                            bmf bmfVar7 = n57Var8.r0;
                            if (bmfVar7 == null || !bmfVar7.b()) {
                                u6aVar.getFileLoader().k0(false, 33554432, str17, false);
                            } else {
                                u6aVar.getFileLoader().j0(str17, false, false, I09.size, 33554432, false);
                            }
                            u6aVar.g0(n57Var8);
                        }
                    } else {
                        String str21 = str17;
                        TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) k6aVar2.d;
                        u6aVar.d0(str21, k6aVar2);
                        k6aVar2.E.put(n57Var8, str21);
                        k6aVar2.E.put(str21, tL_messages_sendEncryptedMultiMedia.files.get(size));
                        k6aVar2.E.put(str21.concat(str), n57Var8);
                        qnc qncVar10 = k6aVar2.g;
                        if (qncVar10 != null && qncVar10.location != null) {
                            k6aVar2.E.put(str21.concat("_t"), k6aVar2.g);
                        }
                        bmf bmfVar8 = n57Var8.r0;
                        if (bmfVar8 == null || !bmfVar8.b()) {
                            u6aVar.getFileLoader().k0(true, 33554432, str21, false);
                        } else {
                            u6aVar.getFileLoader().j0(str21, true, false, I09.size, 33554432, false);
                        }
                        u6aVar.g0(n57Var8);
                    }
                }
                qzbVar = null;
                k6aVar2.o = null;
                k6aVar2.g = null;
                k6aVar2.i = null;
            } else {
                String str22 = k6aVar2.l;
                if (str22 != null) {
                    u6aVar.d0(str22, k6aVar2);
                    k6aVar2.E.put(n57Var8, k6aVar2.l);
                    k6aVar2.E.put(k6aVar2.l, n57Var8);
                    uo5.z().I(u6aVar.currentAccount, k6aVar2.l, "file");
                    qzbVar = null;
                    k6aVar2.l = null;
                } else {
                    TLMethod tLMethod6 = k6aVar2.c;
                    if (tLMethod6 instanceof efe) {
                        kzbVar = ((efe) tLMethod6).multi_media.get(size).media;
                    } else {
                        if (tLMethod6 instanceof cfe) {
                            c1c c1cVar9 = ((cfe) tLMethod6).media;
                            if (c1cVar9 instanceof m1c) {
                                kzbVar = ((m1c) c1cVar9).extended_media.get(size);
                            } else {
                                c1c c1cVar10 = ((cfe) tLMethod6).media;
                                if (c1cVar10 instanceof r1c) {
                                    kzbVar = i88.c0((r1c) c1cVar10, ((Integer) k6aVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        if (tLMethod6 instanceof d6e) {
                            c1c c1cVar11 = ((d6e) tLMethod6).media;
                            if (c1cVar11 instanceof m1c) {
                                kzbVar = ((m1c) c1cVar11).extended_media.get(size);
                            } else {
                                c1c c1cVar12 = ((d6e) tLMethod6).media;
                                if (c1cVar12 instanceof r1c) {
                                    kzbVar = i88.c0((r1c) c1cVar12, ((Integer) k6aVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        kzbVar = ((TLRPC.TL_messages_sendEncryptedMultiMedia) k6aVar2.d).files.get(size);
                    }
                    sc4.I(u6aVar.currentAccount);
                    String file6 = sc4.L(k6aVar2.g).toString();
                    u6aVar.d0(file6, k6aVar2);
                    k6aVar2.E.put(file6, kzbVar);
                    k6aVar2.E.put(n57Var8, file6);
                    u6aVar.getFileLoader().k0(k6aVar2.d != null, 16777216, file6, true);
                    u6aVar.g0(n57Var8);
                    qzbVar = null;
                    k6aVar2.g = null;
                }
            }
            k6aVar2.j = qzbVar;
            k6aVar2.p = false;
            k6aVar2.q = false;
        } else if (!k6aVar2.x.isEmpty()) {
            u6aVar.e0(((n57) b50.g(1, k6aVar2.x)).k, k6aVar2.G != 0);
        }
        u6aVar.s0(k6aVar2, z2);
    }

    public final void M(TLMethod tLMethod, n57 n57Var, String str, k6a k6aVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, n57Var, str, null, false, k6aVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final n57 n57Var, final String str, final k6a k6aVar, final boolean z, final k6a k6aVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        k6a x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof p7e) {
            p7e p7eVar = (p7e) tLMethod;
            c1c c1cVar = p7eVar.answer.input_media;
            if ((c1cVar instanceof w1c) || (c1cVar instanceof x1c)) {
                rge rgeVar = new rge();
                rgeVar.peer = p7eVar.peer;
                rgeVar.media = p7eVar.answer.input_media;
                getConnectionsManager().sendRequest(rgeVar, new o5a(this, p7eVar, tLMethod, n57Var, str, k6aVar, z, k6aVar2, obj, hashMap, z2));
                return;
            }
            tLMethod2 = tLMethod;
        }
        if (!(tLMethod2 instanceof d9e) && z && (x = x(n57Var.j1(), n57.E0(n57Var.k))) != null) {
            boolean z3 = k6aVar != null ? k6aVar.H : false;
            l6a l6aVar = new l6a();
            l6aVar.a = tLMethod2;
            l6aVar.b = n57Var;
            l6aVar.d = str;
            l6aVar.g = k6aVar2;
            l6aVar.h = obj;
            l6aVar.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(l6aVar);
            if (k6aVar == null || (arrayList = k6aVar.b) == null) {
                return;
            }
            x.b.addAll(arrayList);
            return;
        }
        a9c a9cVar = n57Var.k;
        e0(a9cVar, z2);
        nva v = nva.v(this.currentAccount, false);
        p5a p5aVar = new p5a(this, tLMethod2, n57Var, str, k6aVar, z, k6aVar2, obj, hashMap, z2, (byte) 0);
        if (n57Var.k != null) {
            int j1 = n57Var.j1();
            if (nva.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(j1))) {
                v.R.put(Integer.valueOf(j1), p5aVar);
                return;
            }
        }
        if (hr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(n57Var), new p5a(this, tLMethod, n57Var, str, k6aVar, z, k6aVar2, obj, hashMap, z2, (byte) 1))) {
            if (d44.g(this.currentAccount).a(tLMethod, Collections.singletonList(n57Var), new xjf() { // from class: q5a
                @Override // xjf
                public final void a(Object obj2) {
                    boolean z4 = z2;
                    u6a.this.N((TLMethod) obj2, n57Var, str, k6aVar, z, k6aVar2, obj, hashMap, z4);
                }
            })) {
                a9cVar.reqId = getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new o5a(this, tLMethod, n57Var, str, k6aVar, z, k6aVar2, obj, hashMap, z2, a9cVar), new qo9((Object) this, (Object) a9cVar, (byte) 8), (tLMethod instanceof dfe ? 128 : 0) | 68);
                if (k6aVar != null) {
                    k6aVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final k6a k6aVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((n57) arrayList.get(i)).k, z);
        }
        final byte b = 0;
        if (nva.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) { // from class: e5a
            public final /* synthetic */ u6a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, k6aVar, z);
                        break;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, k6aVar, z);
                        break;
                }
            }
        })) {
            final byte b2 = 1;
            if (hr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) { // from class: e5a
                public final /* synthetic */ u6a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, k6aVar, z);
                            break;
                        default:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, k6aVar, z);
                            break;
                    }
                }
            }) && d44.g(this.currentAccount).a(tLMethod, arrayList, new er8(this, arrayList, arrayList2, arrayList3, k6aVar, z))) {
                getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new li6(this, arrayList3, tLMethod, arrayList, arrayList2, k6aVar, z), (QuickAckDelegate) null, 68);
            }
        }
    }

    public final void P(long j, Uri uri, ArrayList arrayList, q26 q26Var) {
        if (this.H.f(j) != null) {
            q26Var.run(0L);
            return;
        }
        if (pth.y(j)) {
            long j2 = -j;
            jlb O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new zu((Object) this, (Object) uri, (Object) arrayList, (Object) q26Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new sa7((Object) this, (Object) arrayList, j, (Object) uri, (Object) q26Var, (byte) 14)).start();
    }

    public final void a(h9e h9eVar, long j) {
        if (j != 0) {
            r2c n1 = getMessagesController().n1(j);
            v3c v3cVar = h9eVar.reply_to;
            if (v3cVar != null) {
                if (v3cVar instanceof x3c) {
                    v3cVar.monoforum_peer_id = n1;
                }
            } else {
                d4c d4cVar = new d4c();
                h9eVar.reply_to = d4cVar;
                d4cVar.monoforum_peer_id = n1;
            }
        }
    }

    public final void b(bfe bfeVar, long j) {
        if (j != 0) {
            r2c n1 = getMessagesController().n1(j);
            v3c v3cVar = bfeVar.reply_to;
            if (v3cVar != null) {
                if (v3cVar instanceof x3c) {
                    v3cVar.monoforum_peer_id = n1;
                }
            } else {
                d4c d4cVar = new d4c();
                bfeVar.reply_to = d4cVar;
                d4cVar.monoforum_peer_id = n1;
            }
        }
    }

    public final void b0(n57 n57Var, long j, long j2, long j3, s77 s77Var) {
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            fec fecVar = a9cVar.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (fecVar == null || (fecVar instanceof nec) || (fecVar instanceof ifc) || (fecVar instanceof oec) || (fecVar instanceof wec)) {
                if (a9cVar.message == null) {
                    if (pth.B(j)) {
                        p0(tm6.u(n57Var), j, true, false, true, 0, 0, null, -1, j2, j3, s77Var);
                        return;
                    }
                    return;
                }
                xcd xcdVar = fecVar instanceof ifc ? fecVar.webpage : null;
                ArrayList<wcc> arrayList2 = a9cVar.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < n57Var.k.entities.size(); i++) {
                        wcc wccVar = n57Var.k.entities.get(i);
                        if ((wccVar instanceof bdc) || (wccVar instanceof mdc) || (wccVar instanceof rdc) || (wccVar instanceof edc) || (wccVar instanceof udc) || (wccVar instanceof sdc) || (wccVar instanceof fdc)) {
                            arrayList.add(wccVar);
                        }
                    }
                }
                s6a f = s6a.f(n57Var.k.message, j, n57Var.C, null, xcdVar, true, arrayList, null, null, true, 0, 0, null, false);
                f.S = j2;
                f.T = j3;
                f.V = s77Var;
                q0(f);
                return;
            }
            if (pth.B(j)) {
                a9c a9cVar2 = n57Var.k;
                if (a9cVar2.peer_id != null) {
                    fec fecVar2 = a9cVar2.media;
                    if ((fecVar2.photo instanceof TLRPC.TL_photo) || (fecVar2.document instanceof rsb)) {
                        hashMap = new HashMap();
                        hashMap.put("parentObject", "sent_" + n57Var.k.peer_id.channel_id + "_" + n57Var.j1() + "_" + n57.E0(n57Var.k) + "_" + n57Var.D + "_" + n57Var.a2());
                    }
                }
            }
            HashMap hashMap2 = hashMap;
            a9c a9cVar3 = n57Var.k;
            fec fecVar3 = a9cVar3.media;
            TLRPC.Photo photo = fecVar3.photo;
            if (photo instanceof TLRPC.TL_photo) {
                s6a g = s6a.g(null, a9cVar3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, n57Var.C, null, null, true, null, a9cVar3.entities, null, hashMap2, true, 0, 0, fecVar3.ttl_seconds, n57Var, null, false, false);
                g.S = j2;
                g.T = j3;
                g.V = s77Var;
                q0(g);
                return;
            }
            dsb dsbVar = fecVar3.document;
            if (dsbVar instanceof rsb) {
                s6a b = s6a.b((rsb) dsbVar, null, a9cVar3.attachPath, j, n57Var.C, null, a9cVar3.message, a9cVar3.entities, null, hashMap2, true, 0, 0, fecVar3.ttl_seconds, n57Var, null, false);
                b.S = j2;
                b.T = j3;
                b.V = s77Var;
                q0(b);
                return;
            }
            if ((fecVar3 instanceof gfc) || (fecVar3 instanceof pec)) {
                s6a d = s6a.d(fecVar3, j, n57Var.C, null, null, null, true, 0);
                d.S = j2;
                d.T = j3;
                d.V = s77Var;
                q0(d);
                return;
            }
            if (fecVar3.phone_number == null) {
                if (pth.B(j)) {
                    return;
                }
                p0(tm6.u(n57Var), j, true, false, true, 0, 0, null, -1, j2, j3, s77Var);
                return;
            }
            TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
            fec fecVar4 = n57Var.k.media;
            tL_userContact_old2.phone = fecVar4.phone_number;
            tL_userContact_old2.first_name = fecVar4.first_name;
            tL_userContact_old2.last_name = fecVar4.last_name;
            tL_userContact_old2.id = fecVar4.user_id;
            s6a e = s6a.e(tL_userContact_old2, j, n57Var.C, null, null, null, true, 0, 0);
            e.T = j3;
            e.V = s77Var;
            e.S = j2;
            q0(e);
        }
    }

    public final void c(cfe cfeVar, long j) {
        if (j != 0) {
            r2c n1 = getMessagesController().n1(j);
            v3c v3cVar = cfeVar.reply_to;
            if (v3cVar != null) {
                if (v3cVar instanceof x3c) {
                    v3cVar.monoforum_peer_id = n1;
                }
            } else {
                d4c d4cVar = new d4c();
                cfeVar.reply_to = d4cVar;
                d4cVar.monoforum_peer_id = n1;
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
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new de7(messagesStorage, (byte) 27));
    }

    public final void d(dfe dfeVar, long j) {
        if (j != 0) {
            r2c n1 = getMessagesController().n1(j);
            v3c v3cVar = dfeVar.reply_to;
            if (v3cVar != null) {
                if (v3cVar instanceof x3c) {
                    v3cVar.monoforum_peer_id = n1;
                }
            } else {
                d4c d4cVar = new d4c();
                dfeVar.reply_to = d4cVar;
                d4cVar.monoforum_peer_id = n1;
            }
        }
    }

    public final void d0(String str, k6a k6aVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(k6aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:452:0x0a19, code lost:
    
        if (r4.I0() != null) goto L403;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n57 n57Var;
        char c;
        String str;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        o6a o6aVar;
        char c2;
        String str2;
        p6a p6aVar;
        ArrayList arrayList2;
        c1c c1cVar;
        qzb qzbVar;
        String str3;
        byte b;
        String str4;
        String str5;
        kzb kzbVar;
        TLObject tLObject;
        int i8;
        drb drbVar;
        String str6;
        byte b2;
        HashMap hashMap;
        HashMap hashMap2;
        qnc qncVar;
        qnc qncVar2;
        qnc qncVar3;
        qnc qncVar4;
        qnc qncVar5;
        n57 n57Var2;
        bmf bmfVar;
        u6a u6aVar = this;
        byte b3 = 0;
        boolean z = 1;
        char c3 = 1;
        if (i == jq7.Y1) {
            String str7 = (String) objArr[0];
            n6a n6aVar = (n6a) u6aVar.y.get(str7);
            if (n6aVar != null) {
                n6aVar.a(str7, ((Long) objArr[1]).longValue(), r3.longValue() / ((Long) objArr[2]).longValue());
            }
            p6a p6aVar2 = (p6a) u6aVar.I.get(str7);
            if (p6aVar2 != null) {
                p6aVar2.a(str7, ((Long) objArr[1]).longValue(), r2.longValue() / ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        String str8 = "_t";
        int i9 = -1;
        if (i != jq7.W1) {
            boolean z2 = true;
            if (i == jq7.X1) {
                String str9 = (String) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                n6a n6aVar2 = (n6a) u6aVar.y.get(str9);
                if (n6aVar2 != null) {
                    u6a u6aVar2 = n6aVar2.q;
                    if (str9.equals(n6aVar2.a)) {
                        u6aVar2.H.l(n6aVar2.j);
                        bvb bvbVar = new bvb();
                        bvbVar.code = 400;
                        bvbVar.text = "IMPORT_UPLOAD_FAILED";
                        u6aVar2.getNotificationCenter().k(jq7.x1, Long.valueOf(n6aVar2.j), new ade(), bvbVar);
                    } else {
                        n6aVar2.c.remove(str9);
                    }
                }
                p6a p6aVar3 = (p6a) u6aVar.I.get(str9);
                if (p6aVar3 != null && (o6aVar = (o6a) p6aVar3.a.remove(str9)) != null) {
                    p6aVar3.d.remove(o6aVar);
                }
                ArrayList arrayList3 = (ArrayList) u6aVar.a.get(str9);
                if (arrayList3 != null) {
                    while (i7 < arrayList3.size()) {
                        k6a k6aVar = (k6a) arrayList3.get(i7);
                        if (booleanValue) {
                            i7 = k6aVar.d == null ? i7 + 1 : 0;
                            k6aVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        } else {
                            if (k6aVar.c == null) {
                            }
                            k6aVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        u6aVar.a.remove(str9);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == jq7.c2) {
                n57 n57Var3 = (n57) objArr[0];
                if (n57Var3.j1() != 0) {
                    ArrayList arrayList4 = (ArrayList) u6aVar.a.get(n57Var3.k.attachPath);
                    if (arrayList4 != null) {
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList4.size()) {
                                break;
                            }
                            k6a k6aVar2 = (k6a) arrayList4.get(i10);
                            if (k6aVar2.e == 4) {
                                int indexOf = k6aVar2.x.indexOf(n57Var3);
                                k6aVar2.g = (qnc) k6aVar2.E.get(n57Var3.k.attachPath + "_t");
                                if (k6aVar2.E.containsKey(n57Var3.k.attachPath + "_ct")) {
                                    k6aVar2.i = (qnc) k6aVar2.E.get(n57Var3.k.attachPath + "_ct");
                                }
                                k6aVar2.p = z2;
                                u6aVar.L(k6aVar2, indexOf);
                                arrayList4.remove(i10);
                            } else {
                                if (k6aVar2.m == n57Var3) {
                                    k6aVar2.o = null;
                                    u6aVar.L(k6aVar2, -1);
                                    arrayList4.remove(i10);
                                    break;
                                }
                                i10++;
                                z2 = true;
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            u6aVar.a.remove(n57Var3.k.attachPath);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == jq7.d2) {
                n57 n57Var4 = (n57) objArr[0];
                if (n57Var4.j1() != 0) {
                    String str10 = (String) objArr[1];
                    long longValue = ((Long) objArr[2]).longValue();
                    long longValue2 = ((Long) objArr[3]).longValue();
                    u6aVar.getFileLoader().p(str10, pth.B(n57.E0(n57Var4.k)), longValue, longValue2, (Float) objArr[4]);
                    if (longValue2 == 0 || (arrayList = (ArrayList) u6aVar.a.get(n57Var4.k.attachPath)) == null) {
                        return;
                    }
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        k6a k6aVar3 = (k6a) arrayList.get(i11);
                        if (k6aVar3.e == 4) {
                            int i12 = 0;
                            while (true) {
                                if (i12 >= k6aVar3.x.size()) {
                                    break;
                                }
                                n57 n57Var5 = (n57) k6aVar3.x.get(i12);
                                if (n57Var5 == n57Var4) {
                                    k6aVar3.m.t0 = true;
                                    n57Var5.k.params.remove("ve");
                                    dsb I0 = k6aVar3.m.I0();
                                    if (I0 != null) {
                                        I0.size = longValue2;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(n57Var5.k);
                                    if (n57.r5(n57Var5.k)) {
                                        i6 = 9;
                                        i5 = 0;
                                    } else if (n57.o4(n57Var5.k)) {
                                        i5 = n57.N1(n57Var5.k);
                                        i6 = 5;
                                    } else if (n57Var5.r1) {
                                        i5 = 0;
                                        i6 = 1;
                                    } else {
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    if ((!k6aVar3.I && !k6aVar3.J) || i12 == 0) {
                                        u6aVar.getMessagesStorage().p1(arrayList5, false, true, false, 0, false, i6, i5);
                                    }
                                } else {
                                    i12++;
                                }
                            }
                        } else {
                            n57 n57Var6 = k6aVar3.m;
                            if (n57Var6 == n57Var4) {
                                n57Var6.t0 = true;
                                n57Var6.k.params.remove("ve");
                                dsb I02 = k6aVar3.m.I0();
                                if (I02 != null) {
                                    I02.size = longValue2;
                                }
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(k6aVar3.m.k);
                                if (n57.r5(k6aVar3.m.k)) {
                                    i4 = 9;
                                    i3 = 0;
                                } else {
                                    boolean o4 = n57.o4(k6aVar3.m.k);
                                    n57 n57Var7 = k6aVar3.m;
                                    if (o4) {
                                        i3 = n57.N1(n57Var7.k);
                                        i4 = 5;
                                    } else {
                                        i3 = 0;
                                        i4 = n57Var7.r1 ? 1 : 0;
                                    }
                                }
                                u6aVar.getMessagesStorage().p1(arrayList6, false, true, false, 0, false, i4, i3);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i == jq7.e2) {
                n57 n57Var8 = (n57) objArr[0];
                if (n57Var8.j1() != 0) {
                    String str11 = (String) objArr[1];
                    ArrayList arrayList7 = (ArrayList) u6aVar.a.get(str11);
                    if (arrayList7 != null) {
                        int i13 = 0;
                        while (i13 < arrayList7.size()) {
                            k6a k6aVar4 = (k6a) arrayList7.get(i13);
                            if (k6aVar4.e == 4) {
                                for (int i14 = 0; i14 < k6aVar4.z.size(); i14++) {
                                    if (k6aVar4.x.get(i14) == n57Var8) {
                                        k6aVar4.c();
                                        arrayList7.remove(i13);
                                        i13--;
                                        break;
                                    }
                                }
                                i13++;
                            } else if (k6aVar4.m == n57Var8) {
                                k6aVar4.c();
                                arrayList7.remove(i13);
                                i13--;
                                break;
                                i13++;
                            } else {
                                i13++;
                            }
                        }
                        if (arrayList7.isEmpty()) {
                            u6aVar.a.remove(str11);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != jq7.T1) {
                if (i == jq7.a2) {
                    ArrayList arrayList8 = (ArrayList) u6aVar.a.remove((String) objArr[0]);
                    if (arrayList8 != null) {
                        for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                            u6aVar.L((k6a) arrayList8.get(i15), -1);
                        }
                        return;
                    }
                    return;
                }
                if (i == jq7.U1 || i == jq7.b2) {
                    String str12 = (String) objArr[0];
                    ArrayList arrayList9 = (ArrayList) u6aVar.a.get(str12);
                    if (arrayList9 != null) {
                        for (int i16 = 0; i16 < arrayList9.size(); i16++) {
                            ((k6a) arrayList9.get(i16)).c();
                        }
                        u6aVar.a.remove(str12);
                        return;
                    }
                    return;
                }
                return;
            }
            String str13 = (String) objArr[0];
            ArrayList arrayList10 = (ArrayList) u6aVar.a.get(str13);
            if (arrayList10 != null) {
                int i17 = 0;
                while (i17 < arrayList10.size()) {
                    k6a k6aVar5 = (k6a) arrayList10.get(i17);
                    byte b4 = k6aVar5.e;
                    if (b4 == 0) {
                        n57Var = k6aVar5.m;
                    } else {
                        if (b4 == 2) {
                            n57Var = k6aVar5.m;
                        } else if (b4 == 4) {
                            n57 n57Var9 = (n57) k6aVar5.E.get(str13);
                            n57Var = n57Var9;
                        } else {
                            n57Var = null;
                            c = 65535;
                            if (c == 0) {
                                str = str13;
                                Utilities.e.b(new wf7(this, new File(sc4.B(4), Utilities.a(str13) + "." + uo5.x(str13, "file")), n57Var, k6aVar5, str13, (byte) 24));
                            } else {
                                str = str13;
                                if (c == 1) {
                                    u6aVar = this;
                                    Utilities.e.b(new mr8((Object) this, (Object) k6aVar5, (Object) new File(sc4.B(4), Utilities.a(str) + ".gif"), (Object) n57Var, (byte) 16));
                                    i17++;
                                    str13 = str;
                                }
                            }
                            u6aVar = this;
                            i17++;
                            str13 = str;
                        }
                        c = 1;
                        if (c == 0) {
                        }
                        u6aVar = this;
                        i17++;
                        str13 = str;
                    }
                    c = 0;
                    if (c == 0) {
                    }
                    u6aVar = this;
                    i17++;
                    str13 = str;
                }
                u6aVar.a.remove(str13);
                return;
            }
            return;
        }
        String str14 = (String) objArr[0];
        qzb qzbVar2 = (qzb) objArr[1];
        kzb kzbVar2 = (kzb) objArr[2];
        n6a n6aVar3 = (n6a) u6aVar.y.get(str14);
        if (n6aVar3 != null) {
            if (!str14.equals(n6aVar3.a)) {
                c2 = 5;
                str2 = "_ct";
                n6aVar3.a(str14, ((Long) objArr[5]).longValue(), 1.0f);
                qge qgeVar = new qge();
                qgeVar.peer = n6aVar3.g;
                qgeVar.import_id = n6aVar3.k;
                qgeVar.file_name = new File(str14).getName();
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                int lastIndexOf = qgeVar.file_name.lastIndexOf(46);
                String lowerCase = lastIndexOf != -1 ? qgeVar.file_name.substring(lastIndexOf + 1).toLowerCase() : "txt";
                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                if (mimeTypeFromExtension == null) {
                    mimeTypeFromExtension = "opus".equals(lowerCase) ? "audio/opus" : "webp".equals(lowerCase) ? "image/webp" : "text/plain";
                }
                if (mimeTypeFromExtension.equals("image/jpg") || mimeTypeFromExtension.equals("image/jpeg")) {
                    x1c x1cVar = new x1c();
                    x1cVar.file = qzbVar2;
                    qgeVar.media = x1cVar;
                } else {
                    w1c w1cVar = new w1c();
                    w1cVar.file = qzbVar2;
                    w1cVar.mime_type = mimeTypeFromExtension;
                    qgeVar.media = w1cVar;
                }
                n6aVar3.q.getConnectionsManager().sendRequest(qgeVar, new m6a(n6aVar3, str14, c3 == true ? 1 : 0), 2);
                p6aVar = (p6a) u6aVar.I.get(str14);
                if (p6aVar != null) {
                    p6aVar.a(str14, ((Long) objArr[c2]).longValue(), 1.0f);
                    o6a o6aVar2 = (o6a) p6aVar.a.get(str14);
                    if (o6aVar2 != null) {
                        o6aVar2.a(p6aVar.o.currentAccount, qzbVar2, new iy9((Object) p6aVar, (Object) str14, (byte) 8));
                    }
                }
                arrayList2 = (ArrayList) u6aVar.a.get(str14);
                if (arrayList2 == null) {
                    int i18 = 0;
                    while (i18 < arrayList2.size()) {
                        k6a k6aVar6 = (k6a) arrayList2.get(i18);
                        TLMethod tLMethod = k6aVar6.c;
                        if (tLMethod instanceof cfe) {
                            c1cVar = ((cfe) tLMethod).media;
                            if (c1cVar instanceof m1c) {
                                HashMap hashMap3 = k6aVar6.E;
                                c1cVar = hashMap3 == null ? ((m1c) c1cVar).extended_media.get(b3) : (c1c) hashMap3.get(str14);
                            } else if (c1cVar instanceof r1c) {
                                HashMap hashMap4 = k6aVar6.E;
                                c1cVar = hashMap4 == null ? i88.a0((r1c) c1cVar) : (c1c) hashMap4.get(str14);
                            }
                        } else if (tLMethod instanceof d6e) {
                            c1cVar = ((d6e) tLMethod).media;
                            if (c1cVar instanceof m1c) {
                                HashMap hashMap5 = k6aVar6.E;
                                c1cVar = hashMap5 == null ? ((m1c) c1cVar).extended_media.get(b3) : (c1c) hashMap5.get(str14);
                            } else if (c1cVar instanceof r1c) {
                                HashMap hashMap6 = k6aVar6.E;
                                c1cVar = hashMap6 == null ? i88.a0((r1c) c1cVar) : (c1c) hashMap6.get(str14);
                            }
                        } else {
                            c1cVar = tLMethod instanceof d9e ? ((d9e) tLMethod).media : tLMethod instanceof efe ? (c1c) k6aVar6.E.get(str14) : tLMethod instanceof p7e ? ((p7e) tLMethod).answer.input_media : null;
                        }
                        if (qzbVar2 == null || c1cVar == null) {
                            qzbVar = qzbVar2;
                            str3 = str8;
                            b = b3;
                            str4 = str2;
                            str5 = str14;
                            kzb kzbVar3 = kzbVar2;
                            if (kzbVar3 == null || (tLObject = k6aVar6.d) == null) {
                                kzbVar = kzbVar3;
                            } else {
                                if (k6aVar6.e == 4) {
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) tLObject;
                                    kzb kzbVar4 = (kzb) k6aVar6.E.get(str5);
                                    int indexOf2 = tL_messages_sendEncryptedMultiMedia.files.indexOf(kzbVar4);
                                    if (indexOf2 >= 0) {
                                        tL_messages_sendEncryptedMultiMedia.files.set(indexOf2, kzbVar3);
                                        i8 = z;
                                        if (kzbVar4.id == 1) {
                                            k6aVar6.g = (qnc) k6aVar6.E.get(str5 + str3);
                                        }
                                        drbVar = tL_messages_sendEncryptedMultiMedia.messages.get(indexOf2);
                                    } else {
                                        i8 = z;
                                        drbVar = null;
                                    }
                                } else {
                                    i8 = z;
                                    drbVar = (drb) tLObject;
                                }
                                if (drbVar != null) {
                                    nqb nqbVar = drbVar.media;
                                    if ((nqbVar instanceof arb) || (nqbVar instanceof xqb) || (nqbVar instanceof rqb)) {
                                        long longValue3 = ((Long) objArr[c2]).longValue();
                                        nqbVar = drbVar.media;
                                        nqbVar.size = longValue3;
                                    }
                                    nqbVar.key = (byte[]) objArr[3];
                                    nqbVar.iv = (byte[]) objArr[4];
                                    if (k6aVar6.e == 4) {
                                        u6aVar.z0(k6aVar6, null, kzbVar3, str5);
                                    } else {
                                        jx9 secretChatHelper = u6aVar.getSecretChatHelper();
                                        n57 n57Var10 = k6aVar6.m;
                                        secretChatHelper.j(drbVar, n57Var10.k, k6aVar6.n, kzbVar3, k6aVar6.f, n57Var10);
                                        kzbVar = kzbVar3;
                                        arrayList2.remove(i18);
                                        i18--;
                                        i18 += i8;
                                        str8 = str3;
                                        z = i8;
                                        str2 = str4;
                                        qzbVar2 = qzbVar;
                                        str14 = str5;
                                        b3 = b;
                                        kzbVar2 = kzbVar;
                                        i9 = -1;
                                    }
                                }
                                kzbVar = kzbVar3;
                                arrayList2.remove(i18);
                                i18--;
                                i18 += i8;
                                str8 = str3;
                                z = i8;
                                str2 = str4;
                                qzbVar2 = qzbVar;
                                str14 = str5;
                                b3 = b;
                                kzbVar2 = kzbVar;
                                i9 = -1;
                            }
                        } else {
                            byte b5 = k6aVar6.e;
                            if (b5 == 0) {
                                c1cVar.file = qzbVar2;
                                b = b3;
                                str6 = str8;
                                qzbVar = qzbVar2;
                                kzbVar = kzbVar2;
                                str5 = str14;
                                u6aVar.N(k6aVar6.c, k6aVar6.m, k6aVar6.f, k6aVar6, true, null, k6aVar6.K, null, k6aVar6.H);
                            } else {
                                qzbVar = qzbVar2;
                                str6 = str8;
                                int i19 = i9;
                                b = b3;
                                kzbVar = kzbVar2;
                                str5 = str14;
                                if (b5 == z) {
                                    if (c1cVar.file == null && ((qncVar4 = k6aVar6.i) == null || k6aVar6.p)) {
                                        c1cVar.file = qzbVar;
                                        if (k6aVar6.j == null && qncVar4 != null) {
                                            u6aVar.L(k6aVar6, i19);
                                        } else if (c1cVar.thumb != null || (qncVar5 = k6aVar6.g) == null || qncVar5.location == null || !((n57Var2 = k6aVar6.m) == null || (bmfVar = n57Var2.r0) == null || !bmfVar.O)) {
                                            u6aVar.M(k6aVar6.c, k6aVar6.m, k6aVar6.f, null, k6aVar6.K, null, k6aVar6.H);
                                        } else {
                                            u6aVar.L(k6aVar6, i19);
                                        }
                                    } else if (k6aVar6.j != null || k6aVar6.i == null) {
                                        c1cVar.thumb = qzbVar;
                                        c1cVar.flags |= 4;
                                        u6aVar.M(k6aVar6.c, k6aVar6.m, k6aVar6.f, null, k6aVar6.K, null, k6aVar6.H);
                                    } else {
                                        k6aVar6.j = qzbVar;
                                        k6aVar6.q = z;
                                        u6aVar.L(k6aVar6, i19);
                                    }
                                } else if (b5 == 2) {
                                    if (c1cVar.file == null) {
                                        c1cVar.file = qzbVar;
                                        if (c1cVar.thumb != null || (qncVar3 = k6aVar6.g) == null || qncVar3.location == null) {
                                            u6aVar.M(k6aVar6.c, k6aVar6.m, k6aVar6.f, null, k6aVar6.K, null, k6aVar6.H);
                                            u6aVar = this;
                                        } else {
                                            u6aVar.L(k6aVar6, i19);
                                        }
                                    } else {
                                        c1cVar.thumb = qzbVar;
                                        c1cVar.flags |= 4;
                                        u6aVar = this;
                                        u6aVar.M(k6aVar6.c, k6aVar6.m, k6aVar6.f, null, k6aVar6.K, null, k6aVar6.H);
                                    }
                                } else if (b5 == 3) {
                                    c1cVar.file = qzbVar;
                                    u6aVar = this;
                                    u6aVar.M(k6aVar6.c, k6aVar6.m, k6aVar6.f, null, k6aVar6.K, null, k6aVar6.H);
                                } else {
                                    u6aVar = this;
                                    if (b5 == 4) {
                                        if (!(c1cVar instanceof w1c)) {
                                            str4 = str2;
                                            str3 = str6;
                                            if (c1cVar instanceof f1c) {
                                                HashMap hashMap7 = k6aVar6.E;
                                                if (hashMap7 != null) {
                                                    if (hashMap7.containsKey(str5 + "_doc")) {
                                                        b2 = z;
                                                        String str15 = b2 == 0 ? (String) k6aVar6.E.get(str5 + "_doc") : str5;
                                                        n57 n57Var11 = (n57) k6aVar6.E.get(str15 + "_i");
                                                        hashMap = k6aVar6.E;
                                                        if (hashMap != null) {
                                                            if (hashMap.containsKey(str15 + str3)) {
                                                                k6aVar6.g = (qnc) k6aVar6.E.get(str15 + str3);
                                                            }
                                                        }
                                                        hashMap2 = k6aVar6.E;
                                                        if (hashMap2 != null) {
                                                            if (hashMap2.containsKey(str15 + str4)) {
                                                                k6aVar6.i = (qnc) k6aVar6.E.get(str15 + str4);
                                                            }
                                                        }
                                                        int indexOf3 = k6aVar6.x.indexOf(n57Var11);
                                                        if (b2 == 0 && k6aVar6.j == null && k6aVar6.i != null) {
                                                            k6aVar6.j = qzbVar;
                                                            k6aVar6.q = z;
                                                            u6aVar.L(k6aVar6, indexOf3);
                                                        } else if (k6aVar6.g == null && c1cVar.thumb == null) {
                                                            c1cVar.thumb = qzbVar;
                                                            u6aVar.z0(k6aVar6, c1cVar, null, (String) k6aVar6.E.get(str5 + "_o"));
                                                        } else {
                                                            c1cVar.file = qzbVar;
                                                            u6aVar.z0(k6aVar6, c1cVar, null, str5);
                                                        }
                                                    }
                                                }
                                                b2 = b;
                                                if (b2 == 0) {
                                                }
                                                n57 n57Var112 = (n57) k6aVar6.E.get(str15 + "_i");
                                                hashMap = k6aVar6.E;
                                                if (hashMap != null) {
                                                }
                                                hashMap2 = k6aVar6.E;
                                                if (hashMap2 != null) {
                                                }
                                                int indexOf32 = k6aVar6.x.indexOf(n57Var112);
                                                if (b2 == 0) {
                                                }
                                                if (k6aVar6.g == null) {
                                                }
                                                c1cVar.file = qzbVar;
                                                u6aVar.z0(k6aVar6, c1cVar, null, str5);
                                            } else {
                                                c1cVar.file = qzbVar;
                                                u6aVar.z0(k6aVar6, c1cVar, null, str5);
                                            }
                                        } else if (c1cVar.file == null) {
                                            c1cVar.file = qzbVar;
                                            int indexOf4 = k6aVar6.x.indexOf((n57) k6aVar6.E.get(str5 + "_i"));
                                            HashMap hashMap8 = k6aVar6.E;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(str5);
                                            str3 = str6;
                                            sb.append(str3);
                                            if (hashMap8.containsKey(sb.toString())) {
                                                k6aVar6.g = (qnc) k6aVar6.E.get(str5 + str3);
                                            }
                                            HashMap hashMap9 = k6aVar6.E;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str5);
                                            str4 = str2;
                                            sb2.append(str4);
                                            if (hashMap9.containsKey(sb2.toString())) {
                                                k6aVar6.i = (qnc) k6aVar6.E.get(str5 + str4);
                                            }
                                            if (c1cVar.video_cover == null && (qncVar2 = k6aVar6.i) != null && qncVar2.location != null) {
                                                k6aVar6.q = z;
                                                u6aVar.L(k6aVar6, indexOf4);
                                            } else if (c1cVar.thumb != null || (qncVar = k6aVar6.g) == null || qncVar.location == null) {
                                                u6aVar.z0(k6aVar6, c1cVar, null, str5);
                                            } else {
                                                k6aVar6.p = z;
                                                u6aVar.L(k6aVar6, indexOf4);
                                            }
                                        } else {
                                            str4 = str2;
                                            str3 = str6;
                                            String str16 = (String) k6aVar6.E.get(str5 + "_doc");
                                            n57 n57Var12 = (n57) k6aVar6.E.get(str16 + "_i");
                                            if (k6aVar6.E.containsKey(str16 + str3)) {
                                                k6aVar6.g = (qnc) k6aVar6.E.get(str16 + str3);
                                            }
                                            if (k6aVar6.E.containsKey(str16 + str4)) {
                                                k6aVar6.i = (qnc) k6aVar6.E.get(str16 + str4);
                                            }
                                            int indexOf5 = k6aVar6.x.indexOf(n57Var12);
                                            if (k6aVar6.j != null || k6aVar6.i == null) {
                                                c1cVar.thumb = qzbVar;
                                                c1cVar.flags |= 4;
                                                u6aVar.z0(k6aVar6, c1cVar, null, (String) k6aVar6.E.get(str5 + "_o"));
                                            } else {
                                                k6aVar6.j = qzbVar;
                                                k6aVar6.q = z;
                                                u6aVar.L(k6aVar6, indexOf5);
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
                        qzbVar2 = qzbVar;
                        str14 = str5;
                        b3 = b;
                        kzbVar2 = kzbVar;
                        i9 = -1;
                    }
                    String str17 = str14;
                    if (arrayList2.isEmpty()) {
                        u6aVar.a.remove(str17);
                        return;
                    }
                    return;
                }
                return;
            }
            ade adeVar = new ade();
            adeVar.file = qzbVar2;
            adeVar.media_count = n6aVar3.b.size();
            adeVar.peer = n6aVar3.g;
            n6aVar3.q.getConnectionsManager().sendRequest(adeVar, new m6a(n6aVar3, adeVar, b3), 2);
        }
        c2 = 5;
        str2 = "_ct";
        p6aVar = (p6a) u6aVar.I.get(str14);
        if (p6aVar != null) {
        }
        arrayList2 = (ArrayList) u6aVar.a.get(str14);
        if (arrayList2 == null) {
        }
    }

    public final void e(efe efeVar, long j) {
        if (j != 0) {
            r2c n1 = getMessagesController().n1(j);
            v3c v3cVar = efeVar.reply_to;
            if (v3cVar != null) {
                if (v3cVar instanceof x3c) {
                    v3cVar.monoforum_peer_id = n1;
                }
            } else {
                d4c d4cVar = new d4c();
                efeVar.reply_to = d4cVar;
                d4cVar.monoforum_peer_id = n1;
            }
        }
    }

    public final void e0(a9c a9cVar, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            pm.h3(new d5a(this, a9cVar, z, (byte) 2));
        } else {
            f0(a9cVar, z);
        }
    }

    public final void f(n57 n57Var) {
        int i;
        ArrayList u = tm6.u(n57Var);
        if (n57Var != null && n57Var.D == 29) {
            Iterator it = this.a.entrySet().iterator();
            k6a k6aVar = null;
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
                for (0; i < arrayList.size(); i + 1) {
                    k6a k6aVar2 = (k6a) arrayList.get(i);
                    if (k6aVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= k6aVar2.x.size()) {
                                break;
                            }
                            if (((n57) k6aVar2.x.get(i2)).j1() == n57Var.j1()) {
                                k6aVar = k6aVar2;
                                break;
                            }
                            i2++;
                        }
                    }
                    i = k6aVar == null ? i + 1 : 0;
                }
            }
            if (k6aVar != null) {
                u.clear();
                u.addAll(k6aVar.x);
            }
        }
        g(u);
    }

    public final void f0(a9c a9cVar, boolean z) {
        if (a9cVar != null) {
            int i = a9cVar.id;
            if (i > 0) {
                this.d.put(i, a9cVar);
                return;
            }
            SparseArray sparseArray = this.c;
            boolean z2 = sparseArray.indexOfKey(i) >= 0;
            i0(a9cVar.id, z);
            sparseArray.put(a9cVar.id, a9cVar);
            if (z || z2 || n57.q3(a9cVar)) {
                return;
            }
            long E0 = n57.E0(a9cVar);
            xj6 xj6Var = this.f;
            xj6Var.k(E0, Integer.valueOf(((Integer) xj6Var.g(E0, 0)).intValue() + 1));
            getNotificationCenter().k(jq7.p1, new Object[0]);
        }
    }

    public final void g(ArrayList arrayList) {
        HashMap hashMap;
        int i;
        int i2;
        int i3;
        long j;
        n57 n57Var;
        int i4;
        String G;
        a9c a9cVar;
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
            n57 n57Var2 = (n57) arrayList.get(i7);
            int i8 = n57Var2.r1 ? 1 : i5;
            long E0 = n57.E0(n57Var2.k);
            arrayList4.add(Integer.valueOf(n57Var2.j1()));
            if (n57.o4(n57Var2.k)) {
                i6 = n57.N1(n57Var2.k);
            }
            a9c h0 = h0(n57Var2.j1(), n57Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            nva v = nva.v(this.currentAccount, z);
            iva ivaVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (ivaVar == null || ivaVar.b != n57.E0(n57Var2.k)) {
                i3 = i7;
                j = E0;
            } else {
                iva ivaVar2 = v.N;
                int j1 = n57Var2.j1();
                hva hvaVar = ivaVar2.p;
                q31 q31Var = ivaVar2.d;
                i3 = i7;
                HashSet hashSet = ivaVar2.k;
                j = E0;
                if (!ivaVar2.n && !ivaVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            n57Var = null;
                            break;
                        }
                        n57Var = (n57) it.next();
                        Iterator it2 = it;
                        if (n57Var.j1() == j1) {
                            hashSet.remove(n57Var);
                            break;
                        }
                        it = it2;
                    }
                    if (hashSet.isEmpty()) {
                        ivaVar2.n = true;
                        ivaVar2.c.b();
                        v.N = null;
                    } else {
                        ivaVar2.g--;
                        if (n57Var != null && (a9cVar = n57Var.k) != null) {
                            ivaVar2.h -= a9cVar.paid_message_stars;
                        }
                        mva mvaVar = ivaVar2.f;
                        if (mvaVar != null) {
                            mvaVar.b = 3000L;
                            pm.r(hvaVar);
                            pm.i3(hvaVar, 3000L);
                        }
                        xo xoVar = q31Var.b;
                        int i9 = ivaVar2.g;
                        if (i9 == 1) {
                            G = md6.M0(2131747235, null);
                            i4 = 0;
                        } else {
                            i4 = 0;
                            G = md6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        xoVar.setText(G);
                        q31Var.c.setText(pm.X2(md6.H(',', "PaidMessageSentSubtitle", Math.max(i4, (int) ivaVar2.h))));
                        q31Var.a.d();
                    }
                }
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        k6a k6aVar = (k6a) arrayList6.get(i10);
                        if (k6aVar.e == 4) {
                            n57 n57Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= k6aVar.x.size()) {
                                    i11 = -1;
                                    break;
                                }
                                n57Var3 = (n57) k6aVar.x.get(i11);
                                if (n57Var3.j1() == n57Var2.j1()) {
                                    i0(n57Var2.j1(), n57Var2.r1);
                                    break;
                                }
                                i11++;
                            }
                            if (i11 >= 0) {
                                k6aVar.x.remove(i11);
                                k6aVar.z.remove(i11);
                                k6aVar.B.remove(i11);
                                if (!k6aVar.y.isEmpty()) {
                                    k6aVar.y.remove(i11);
                                }
                                TLMethod tLMethod = k6aVar.c;
                                if (tLMethod instanceof efe) {
                                    ((efe) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof cfe) {
                                        c1c c1cVar = ((cfe) tLMethod).media;
                                        if (c1cVar instanceof m1c) {
                                            ((m1c) c1cVar).extended_media.remove(i11);
                                        } else {
                                            c1c c1cVar2 = ((cfe) tLMethod).media;
                                            if (c1cVar2 instanceof r1c) {
                                                i88.h0((r1c) c1cVar2, ((Integer) k6aVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof d6e) {
                                        c1c c1cVar3 = ((d6e) tLMethod).media;
                                        if (c1cVar3 instanceof m1c) {
                                            ((m1c) c1cVar3).extended_media.remove(i11);
                                        } else {
                                            c1c c1cVar4 = ((d6e) tLMethod).media;
                                            if (c1cVar4 instanceof r1c) {
                                                i88.h0((r1c) c1cVar4, ((Integer) k6aVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) k6aVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(n57Var2);
                                String str = (String) k6aVar.E.get(n57Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (k6aVar.x.isEmpty()) {
                                    k6aVar.d();
                                } else {
                                    if (k6aVar.G == n57Var2.j1()) {
                                        n57 n57Var4 = (n57) b50.g(1, k6aVar.x);
                                        k6aVar.G = n57Var4.j1();
                                        n57Var4.k.params.put("final", "1");
                                        wnd wndVar = new wnd();
                                        wndVar.messages.add(n57Var4.k);
                                        getMessagesStorage().n1(-2, 0, i8, k6aVar.a, 0L, wndVar, false);
                                    }
                                    if (!arrayList3.contains(k6aVar)) {
                                        arrayList3.add(k6aVar);
                                    }
                                }
                            }
                        } else if (k6aVar.m.j1() == n57Var2.j1()) {
                            i0(n57Var2.j1(), n57Var2.r1);
                            arrayList6.remove(i10);
                            k6aVar.d();
                            MediaController.x().c(k6aVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (k6aVar.d != null) {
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
                uo5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((k6a) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((n57) arrayList.get(0)).m3() && ((n57) arrayList.get(0)).D1 != null) {
            k0((n57) arrayList.get(0));
            return;
        }
        if (arrayList.size() == 1 && ((n57) arrayList.get(0)).m3() && ((n57) arrayList.get(0)).g4()) {
            return;
        }
        if (!arrayList.isEmpty() && n57.r5(((n57) arrayList.get(0)).k)) {
            i2 = 9;
        } else {
            if (arrayList.isEmpty() || !n57.o4(((n57) arrayList.get(0)).k)) {
                i = i5 != 0 ? 1 : 0;
                getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
            }
            i2 = 5;
        }
        i = i2;
        getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
    }

    public final void g0(n57 n57Var) {
        if (n57Var == null || n57Var.j1() > 0 || n57Var.r1) {
            return;
        }
        a9c a9cVar = n57Var.k;
        int i = a9cVar.id;
        SparseArray sparseArray = this.e;
        boolean z = sparseArray.indexOfKey(i) >= 0;
        sparseArray.put(a9cVar.id, a9cVar);
        if (z || n57.q3(a9cVar)) {
            return;
        }
        long E0 = n57.E0(a9cVar);
        xj6 xj6Var = this.h;
        xj6Var.k(E0, Integer.valueOf(((Integer) xj6Var.g(E0, 0)).intValue() + 1));
        getNotificationCenter().k(jq7.p1, new Object[0]);
    }

    public final a9c h0(int i, boolean z) {
        if (i > 0) {
            SparseArray sparseArray = this.d;
            a9c a9cVar = (a9c) sparseArray.get(i);
            if (a9cVar != null) {
                sparseArray.remove(i);
            }
            return a9cVar;
        }
        SparseArray sparseArray2 = this.c;
        a9c a9cVar2 = (a9c) sparseArray2.get(i);
        if (a9cVar2 != null) {
            sparseArray2.remove(i);
            if (!z) {
                long E0 = n57.E0(a9cVar2);
                xj6 xj6Var = this.f;
                Integer num = (Integer) xj6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        xj6Var.l(E0);
                    } else {
                        xj6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(jq7.p1, new Object[0]);
                }
            }
        }
        return a9cVar2;
    }

    public final void i0(int i, boolean z) {
        if (i > 0 || z) {
            return;
        }
        SparseArray sparseArray = this.e;
        a9c a9cVar = (a9c) sparseArray.get(i);
        if (a9cVar != null) {
            sparseArray.remove(i);
            long E0 = n57.E0(a9cVar);
            xj6 xj6Var = this.h;
            Integer num = (Integer) xj6Var.f(E0);
            if (num != null) {
                int intValue = num.intValue() - 1;
                if (intValue <= 0) {
                    xj6Var.l(E0);
                } else {
                    xj6Var.k(E0, Integer.valueOf(intValue));
                }
                getNotificationCenter().k(jq7.p1, new Object[0]);
            }
        }
    }

    public final boolean j0(long j, n57 n57Var, boolean z) {
        if (n57Var.j1() < 0) {
            a9c a9cVar = n57Var.k;
            b9c b9cVar = a9cVar.action;
            if (!(b9cVar instanceof rac)) {
                boolean z2 = b9cVar instanceof TLRPC.TL_messageEncryptedAction;
                int i = jq7.r;
                if (z2) {
                    eub c1 = getMessagesController().c1(Integer.valueOf((int) (n57.E0(a9cVar) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().S0(n57Var.r1 ? 1 : 0, n57Var.k);
                        n57Var.k.send_state = 2;
                        getNotificationCenter().k(jq7.L, Integer.valueOf(n57Var.j1()));
                        c0(n57Var.j1());
                        return false;
                    }
                    a9c a9cVar2 = n57Var.k;
                    if (a9cVar2.random_id == 0) {
                        a9cVar2.random_id = D();
                    }
                    ypb ypbVar = n57Var.k.action.encryptedAction;
                    if (ypbVar instanceof kqb) {
                        getSecretChatHelper().z(c1, n57Var.k);
                        return true;
                    }
                    if (ypbVar instanceof cqb) {
                        getSecretChatHelper().t(c1, null, n57Var.k);
                        return true;
                    }
                    if (ypbVar instanceof dqb) {
                        getSecretChatHelper().r(c1, n57Var.k);
                        return true;
                    }
                    if (ypbVar instanceof fqb) {
                        getSecretChatHelper().w(c1, n57Var.k);
                        return true;
                    }
                    if (ypbVar instanceof gqb) {
                        getSecretChatHelper().u(c1, null, n57Var.k);
                        return true;
                    }
                    if (ypbVar instanceof jqb) {
                        jx9 secretChatHelper = getSecretChatHelper();
                        a9c a9cVar3 = n57Var.k;
                        secretChatHelper.getClass();
                        if (c1 instanceof fub) {
                            xpb erbVar = new erb();
                            if (a9cVar3 != null) {
                                erbVar.action = a9cVar3.action.encryptedAction;
                            } else {
                                ypb jqbVar = new jqb();
                                erbVar.action = jqbVar;
                                jqbVar.random_ids = null;
                                a9cVar3 = secretChatHelper.d(c1, jqbVar);
                                n57 n57Var2 = new n57(secretChatHelper.currentAccount, a9cVar3, false, false);
                                n57Var2.k.send_state = 1;
                                n57Var2.Y1 = true;
                                secretChatHelper.getMessagesController().E5(0, a9cVar3.dialog_id, tm6.u(n57Var2));
                                secretChatHelper.getNotificationCenter().k(i, new Object[0]);
                            }
                            a9c a9cVar4 = a9cVar3;
                            erbVar.random_id = a9cVar4.random_id;
                            secretChatHelper.j(erbVar, a9cVar4, c1, null, null, null);
                            return true;
                        }
                    } else if (!(ypbVar instanceof lqb)) {
                        if (ypbVar instanceof iqb) {
                            getSecretChatHelper().y(c1, 0, 0, n57Var.k);
                            return true;
                        }
                        if (ypbVar instanceof bqb) {
                            getSecretChatHelper().s(c1, n57Var.k);
                            return true;
                        }
                        if (ypbVar instanceof zpb) {
                            getSecretChatHelper().p(c1, n57Var.k, 0L);
                            return true;
                        }
                        if (ypbVar instanceof hqb) {
                            getSecretChatHelper().x(c1, n57Var.k);
                            return true;
                        }
                        if (ypbVar instanceof aqb) {
                            getSecretChatHelper().q(c1, n57Var.k);
                            return true;
                        }
                        if (ypbVar instanceof eqb) {
                            getSecretChatHelper().v(c1, n57Var.k);
                        }
                    }
                    return true;
                }
                if (b9cVar instanceof sbc) {
                    w8d b2 = getMessagesController().b2(Long.valueOf(n57.E0(n57Var.k)));
                    int S1 = n57Var.S1();
                    a9c a9cVar5 = n57Var.k;
                    if (b2 != null && S1 != 0 && b2.id != getUserConfig().e()) {
                        jfe jfeVar = new jfe();
                        b3c b3cVar = new b3c();
                        jfeVar.peer = b3cVar;
                        b3cVar.access_hash = b2.access_hash;
                        b3cVar.user_id = b2.id;
                        if (a9cVar5 != null) {
                            x3c x3cVar = new x3c();
                            x3cVar.reply_to_msg_id = S1;
                            jfeVar.reply_to = x3cVar;
                            jfeVar.random_id = a9cVar5.random_id;
                        } else {
                            a9cVar5 = new ogc();
                            a9cVar5.random_id = D();
                            a9cVar5.dialog_id = b2.id;
                            a9cVar5.unread = true;
                            a9cVar5.out = true;
                            int i2 = getUserConfig().i();
                            a9cVar5.id = i2;
                            a9cVar5.local_id = i2;
                            umc umcVar = new umc();
                            a9cVar5.from_id = umcVar;
                            umcVar.user_id = getUserConfig().e();
                            a9cVar5.flags |= jq7.m4;
                            bgc bgcVar = new bgc();
                            a9cVar5.reply_to = bgcVar;
                            bgcVar.flags |= 16;
                            bgcVar.reply_to_msg_id = S1;
                            umc umcVar2 = new umc();
                            a9cVar5.peer_id = umcVar2;
                            umcVar2.user_id = b2.id;
                            a9cVar5.date = getConnectionsManager().getCurrentTime();
                            a9cVar5.action = new sbc();
                            getUserConfig().u(false);
                        }
                        jfeVar.random_id = a9cVar5.random_id;
                        n57 n57Var3 = new n57(this.currentAccount, a9cVar5, false, true);
                        n57Var3.k.send_state = 1;
                        n57Var3.Y1 = true;
                        getMessagesController().E5(0, a9cVar5.dialog_id, tm6.u(n57Var3));
                        getNotificationCenter().k(i, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(a9cVar5);
                        getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(jfeVar, n57Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(n57Var.j1(), n57Var);
                }
                long E0 = n57.E0(n57Var.k);
                a9c a9cVar6 = n57Var.k;
                s6a g = s6a.g(null, null, null, null, null, null, null, null, null, null, E0, a9cVar6.attachPath, null, null, null, true, n57Var, null, a9cVar6.reply_markup, a9cVar6.params, !a9cVar6.silent, n57Var.r1 ? a9cVar6.date : 0, 0, 0, null, null, false, false);
                a9c a9cVar7 = n57Var.k;
                if (a9cVar7 != null) {
                    s3c s3cVar = a9cVar7.quick_reply_shortcut;
                    if (s3cVar instanceof t3c) {
                        g.O = ((t3c) s3cVar).shortcut;
                    }
                    g.P = n57.N1(a9cVar7);
                    a9cVar7 = n57Var.k;
                    g.S = a9cVar7.paid_message_stars;
                }
                g.Z = a9cVar7 != null ? a9cVar7.ephemeralReceiverBotId : 0L;
                g.S = j;
                q0(g);
                return true;
            }
            if (z) {
                k(n57Var, null, false);
            }
        } else if (n57Var.m3()) {
            s(n57Var, null, null, null, null, null, null, null, true, n57Var.E2(), n57Var);
            return false;
        }
        return false;
    }

    public final void k(n57 n57Var, k8d k8dVar, boolean z) {
        int i;
        if (n57Var == null) {
            return;
        }
        long E0 = n57.E0(n57Var.k);
        long j = n57Var.k.random_id;
        char c = 1;
        a9c a9cVar = null;
        if (k8dVar != null) {
            ArrayList<e2d> arrayList = k8dVar.updates;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = 0;
                    break;
                }
                e2d e2dVar = arrayList.get(i2);
                i2++;
                e2d e2dVar2 = e2dVar;
                if (e2dVar2 instanceof z4d) {
                    z4d z4dVar = (z4d) e2dVar2;
                    if (z4dVar.random_id == j) {
                        i = z4dVar.id;
                        break;
                    }
                }
            }
            for (int i3 = 0; i3 < k8dVar.updates.size(); i3++) {
                e2d e2dVar3 = k8dVar.updates.get(i3);
                if (e2dVar3 instanceof l5d) {
                    l5d l5dVar = (l5d) e2dVar3;
                    a9c a9cVar2 = l5dVar.message;
                    if ((a9cVar2.action instanceof rac) && a9cVar2.out && pth.n(a9cVar2.peer_id) == E0 && (i == 0 || a9cVar2.id == i)) {
                        k8dVar.updates.remove(i3);
                        Utilities.d.b(new p4a(this, l5dVar, c == true ? 1 : 0));
                        a9cVar = a9cVar2;
                        break;
                    }
                }
            }
            if (a9cVar != null) {
                for (int size2 = k8dVar.updates.size() - 1; size2 >= 0; size2--) {
                    e2d e2dVar4 = k8dVar.updates.get(size2);
                    if ((e2dVar4 instanceof z4d) && ((z4d) e2dVar4).random_id == j) {
                        k8dVar.updates.remove(size2);
                    }
                }
            }
        } else {
            i = 0;
        }
        a9c a9cVar3 = a9cVar;
        int i4 = n57Var.k.local_id;
        if (i4 >= 0) {
            i4 = n57Var.j1();
        }
        int i5 = i4;
        if (a9cVar3 != null) {
            a9cVar3.dialog_id = E0;
            a9cVar3.local_id = 0;
            a9cVar3.send_state = 0;
            Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
            if (num == null) {
                num = Integer.valueOf(getMessagesStorage().W(E0, true));
                getMessagesController().V.put(Long.valueOf(E0), num);
            }
            a9cVar3.unread = num.intValue() < a9cVar3.id;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(a9cVar3);
            getMessagesStorage().a.b(new cb7(this, j, E0, i5, a9cVar3, arrayList2, n57Var));
            return;
        }
        if (n57Var.j1() > 0) {
            c0(i5);
            h0(i5, false);
            return;
        }
        if (z || i != 0) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ua7(messagesStorage, j, E0, Integer.valueOf(i5), i5, n57Var.k.date));
            n57Var.k.send_state = 0;
            n57Var.M1 = true;
            getNotificationCenter().k(jq7.I, Integer.valueOf(i5));
        } else {
            ogc ogcVar = new ogc();
            ogcVar.id = i5;
            ogcVar.dialog_id = E0;
            getMessagesStorage().S0(0, ogcVar);
            n57Var.k.send_state = 2;
            n57Var.M1 = true;
            getNotificationCenter().k(jq7.L, Integer.valueOf(i5));
        }
        c0(i5);
        h0(i5, false);
    }

    public final void k0(n57 n57Var) {
        n57Var.q1 = true;
        a9c a9cVar = n57Var.k;
        a9cVar.media = n57Var.D1;
        a9cVar.message = n57Var.C1;
        ArrayList<wcc> arrayList = n57Var.F1;
        a9cVar.entities = arrayList;
        a9cVar.attachPath = n57Var.G1;
        a9cVar.send_state = 0;
        int i = a9cVar.flags;
        if (arrayList != null) {
            a9cVar.flags = i | 128;
        } else {
            a9cVar.flags = i & (-129);
        }
        n57Var.D1 = null;
        n57Var.C1 = null;
        n57Var.F1 = null;
        n57Var.G1 = null;
        n57Var.r0 = null;
        n57Var.D = -1;
        n57Var.b6();
        n57Var.z = null;
        if (n57Var.D != 0) {
            n57Var.l0();
        } else {
            n57Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(n57Var.k);
        getMessagesStorage().p1(arrayList2, false, true, false, 0, false, n57Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(jq7.o0, Long.valueOf(n57.E0(n57Var.k)), tm6.u(n57Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(boolean z, n57 n57Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity, ku1 ku1Var) {
        boolean z2;
        int i;
        List list;
        if (n57Var == null || keyboardButtonProto == null || ku1Var == null) {
            return;
        }
        if (ovd.d(keyboardButtonProto, jxb.class)) {
            i = 3;
        } else {
            if (!ovd.d(keyboardButtonProto, gxb.class)) {
                z2 = z;
                i = ovd.d(keyboardButtonProto, cxb.class) ? 2 : 0;
                String str = n57.E0(n57Var.k) + "_" + n57Var.j1() + "_" + Utilities.f(ovd.a(keyboardButtonProto)) + "_" + i;
                this.r.put(str, Boolean.TRUE);
                String str2 = n57.E0(n57Var.k) + "_" + n57Var.j1();
                HashMap hashMap = this.s;
                list = (List) hashMap.get(str2);
                if (list == null) {
                    String str3 = n57.E0(n57Var.k) + "_" + n57Var.j1();
                    ArrayList arrayList = new ArrayList();
                    hashMap.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(str);
                TLObject[] tLObjectArr = new TLObject[1];
                o5a o5aVar = new o5a(this, str, list, z2, n57Var, keyboardButtonProto, ku1Var, twoStepVerificationActivity, tLObjectArr, yybVar, z);
                if (!z2) {
                    getMessagesStorage().P(str, o5aVar);
                    return;
                }
                jxb jxbVar = (jxb) ovd.b(keyboardButtonProto, jxb.class);
                if (jxbVar != null) {
                    lee leeVar = new lee();
                    leeVar.peer = getMessagesController().n1(n57.E0(n57Var.k));
                    leeVar.msg_id = n57Var.j1();
                    leeVar.button_id = jxbVar.button_id;
                    leeVar.flags |= 2;
                    tLObjectArr[0] = leeVar;
                    getConnectionsManager().sendRequest(leeVar, o5aVar, 2);
                    return;
                }
                boolean d = ovd.d(keyboardButtonProto, cxb.class);
                a9c a9cVar = n57Var.k;
                if (!d) {
                    if (n57.q3(a9cVar)) {
                        a6e a6eVar = new a6e();
                        a6eVar.peer = getMessagesController().n1(n57.E0(n57Var.k));
                        a6eVar.id = n57Var.T0();
                        a6eVar.data = ovd.a(keyboardButtonProto);
                        getConnectionsManager().sendRequest(a6eVar, o5aVar, 2);
                        return;
                    }
                    s9e s9eVar = new s9e();
                    s9eVar.peer = getMessagesController().n1(n57.E0(n57Var.k));
                    s9eVar.msg_id = n57Var.j1();
                    s9eVar.game = ovd.d(keyboardButtonProto, gxb.class);
                    dxb dxbVar = (dxb) ovd.b(keyboardButtonProto, dxb.class);
                    if (dxbVar != null && dxbVar.requires_password) {
                        s9eVar.password = yybVar != null ? yybVar : new xyb();
                    }
                    if (ovd.a(keyboardButtonProto) != null) {
                        s9eVar.data = ovd.a(keyboardButtonProto);
                    }
                    getConnectionsManager().sendRequest(s9eVar, o5aVar, 2);
                    return;
                }
                if ((a9cVar.media.flags & 4) != 0) {
                    xhe xheVar = new xhe();
                    xheVar.msg_id = n57Var.k.media.receipt_msg_id;
                    xheVar.peer = getMessagesController().p1(n57Var.k.peer_id);
                    tLObjectArr[0] = xheVar;
                    getConnectionsManager().sendRequest(xheVar, o5aVar, 2);
                    return;
                }
                whe wheVar = new whe();
                p0c p0cVar = new p0c();
                p0cVar.msg_id = n57Var.j1();
                p0cVar.peer = getMessagesController().p1(n57Var.k.peer_id);
                wheVar.invoice = p0cVar;
                JSONObject u = xx0.u(null, false);
                if (u != null) {
                    vpb vpbVar = new vpb();
                    wheVar.theme_params = vpbVar;
                    vpbVar.data = u.toString();
                }
                tLObjectArr[0] = wheVar;
                getConnectionsManager().sendRequest(wheVar, o5aVar, 2);
                return;
            }
            i = 1;
        }
        z2 = false;
        String str4 = n57.E0(n57Var.k) + "_" + n57Var.j1() + "_" + Utilities.f(ovd.a(keyboardButtonProto)) + "_" + i;
        this.r.put(str4, Boolean.TRUE);
        String str22 = n57.E0(n57Var.k) + "_" + n57Var.j1();
        HashMap hashMap2 = this.s;
        list = (List) hashMap2.get(str22);
        if (list == null) {
        }
        list.add(str4);
        TLObject[] tLObjectArr2 = new TLObject[1];
        o5a o5aVar2 = new o5a(this, str4, list, z2, n57Var, keyboardButtonProto, ku1Var, twoStepVerificationActivity, tLObjectArr2, yybVar, z);
        if (!z2) {
        }
    }

    public final void n0(n57 n57Var, q7c q7cVar) {
        if (n57Var == null || q7cVar == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n57.E0(n57Var.k));
        sb.append("_");
        sb.append(n57Var.j1());
        sb.append("_");
        sb.append(Utilities.f(ovd.a(q7cVar)));
        sb.append("_");
        sb.append(ovd.d(q7cVar, gxb.class) ? "1" : "0");
        this.n.put(sb.toString(), n57Var);
        this.K.q();
    }

    public final x3c o(bgc bgcVar) {
        x3c x3cVar = new x3c();
        x3cVar.reply_to_msg_id = bgcVar.reply_to_msg_id;
        int i = bgcVar.flags;
        if ((i & 2) != 0) {
            x3cVar.flags |= 1;
            x3cVar.top_msg_id = bgcVar.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            x3cVar.flags |= 2;
            x3cVar.reply_to_peer_id = rd7.w1(this.currentAccount).p1(bgcVar.reply_to_peer_id);
        }
        if (bgcVar.quote) {
            ArrayList<qrc> arrayList = bgcVar.quote_rich;
            if (arrayList != null) {
                x3cVar.quote_rich = arrayList;
            } else if ((bgcVar.flags & 64) != 0) {
                x3cVar.flags |= 4;
                x3cVar.quote_text = bgcVar.quote_text;
            }
            if (arrayList == null && (bgcVar.flags & 128) != 0) {
                x3cVar.flags |= 8;
                x3cVar.quote_entities = bgcVar.quote_entities;
            }
            if ((bgcVar.flags & 1024) != 0) {
                x3cVar.flags |= 16;
                x3cVar.quote_offset = bgcVar.quote_offset;
            }
        }
        if ((bgcVar.flags & 2048) != 0) {
            x3cVar.flags |= 64;
            x3cVar.todo_item_id = bgcVar.todo_item_id;
        }
        byte[] bArr = bgcVar.poll_option;
        if (bArr != null) {
            x3cVar.poll_option = bArr;
        }
        return x3cVar;
    }

    public final void o0(r2c r2cVar, i1c i1cVar, long j, long j2) {
        NativeByteBuffer nativeByteBuffer;
        if (r2cVar == null || i1cVar == null) {
            return;
        }
        cfe cfeVar = new cfe();
        cfeVar.peer = r2cVar;
        boolean z = r2cVar instanceof t2c;
        int i = this.currentAccount;
        if (z) {
            cfeVar.silent = rd7.w1(i).c4.getBoolean("silent_" + (-r2cVar.channel_id), false);
        } else if (r2cVar instanceof x2c) {
            cfeVar.silent = rd7.w1(i).c4.getBoolean("silent_" + (-r2cVar.chat_id), false);
        } else {
            cfeVar.silent = rd7.w1(i).c4.getBoolean("silent_" + r2cVar.user_id, false);
        }
        cfeVar.random_id = j != 0 ? j : D();
        cfeVar.message = "";
        cfeVar.media = i1cVar;
        long M2 = lc2.M(getMessagesController().O0(Long.valueOf(r2cVar.chat_id)), getMessagesController().P0(r2cVar.chat_id), false);
        if (M2 != yhf.h(this.currentAccount).e()) {
            cfeVar.send_as = getMessagesController().n1(M2);
        }
        long Q1 = getMessagesController().Q1(pth.m(r2cVar));
        if (Q1 <= 0) {
            Q1 = pth.j(getMessagesController().R2(pth.m(r2cVar)));
        }
        if (Q1 > 0) {
            cfeVar.flags |= TLObject.FLAG_21;
            cfeVar.allow_paid_stars = Q1;
        }
        if (j2 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(r2cVar.getObjectSize() + i1cVar.getObjectSize() + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(3);
                nativeByteBuffer.writeInt64(j);
                r2cVar.serializeToStream(nativeByteBuffer);
                i1cVar.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                xc4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(cfeVar, new ju2(this, j2, (byte) 7));
            }
            j2 = getMessagesStorage().B(nativeByteBuffer);
        }
        getConnectionsManager().sendRequest(cfeVar, new ju2(this, j2, (byte) 7));
    }

    public final e4c p(i0d i0dVar) {
        e4c e4cVar = new e4c();
        e4cVar.story_id = i0dVar.id;
        e4cVar.peer = getMessagesController().n1(i0dVar.dialogId);
        return e4cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:250:0x083b, code lost:
    
        if (r13.contains(java.lang.Integer.valueOf(r4.reply_to_msg_id)) != false) goto L365;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x09cb  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x09f0  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0a6d  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0a79  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0a8e  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0afc  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0b07  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int p0(final ArrayList arrayList, long j, final boolean z, final boolean z2, final boolean z3, final int i, final int i2, final n57 n57Var, final int i3, long j2, final long j3, final s77 s77Var) {
        x8d c2;
        jlb O0;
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
        jlb jlbVar;
        String str3;
        ArrayList<Integer> arrayList2;
        long j8;
        ArrayList<Long> arrayList3;
        xj6 xj6Var;
        boolean z14;
        ArrayList arrayList4;
        ylc ylcVar;
        ArrayList arrayList5;
        xj6 xj6Var2;
        int i4;
        int i5;
        int i6;
        lgc lgcVar;
        ArrayList<Long> arrayList6;
        xj6 xj6Var3;
        int i7;
        ArrayList<Integer> arrayList7;
        jlb jlbVar2;
        String str4;
        a9c a9cVar;
        w8d b2;
        cec cecVar;
        ylc ylcVar2;
        fec fecVar;
        long j9;
        prc prcVar;
        rqc rqcVar;
        long j10;
        jlb jlbVar3;
        long M2;
        String str5;
        long j11;
        ArrayList<Integer> arrayList8;
        boolean z15;
        boolean z16;
        a9c a9cVar2;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i11;
        int i12;
        h9e h9eVar;
        ArrayList arrayList11;
        ArrayList arrayList12;
        v97 v97Var;
        a9c a9cVar3;
        agc agcVar;
        ylc ylcVar3;
        agc agcVar2;
        int i13;
        int i14;
        y7c y7cVar;
        cec cecVar2;
        long n;
        int i15;
        int i16;
        int i17;
        final u6a u6aVar = this;
        final long j12 = j;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        long e = u6aVar.getUserConfig().e();
        if (pth.B(j12)) {
            long j13 = j3;
            s77 s77Var2 = s77Var;
            long j14 = u6aVar.getMessagesController().c1(Integer.valueOf((int) j12)).user_id;
            boolean z17 = (!pth.D(j14) || u6aVar.getMessagesController().b2(Long.valueOf(j14)) == null || (c2 = u6aVar.getMessagesController().c2(j14)) == null) ? true : !c2.voice_messages_forbidden;
            int i18 = 0;
            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                n57 n57Var2 = (n57) arrayList.get(i19);
                if (!z17) {
                    if (n57.f5(n57Var2.k)) {
                        if (i18 == 0) {
                            i18 = 7;
                        }
                    } else if (n57.w4(n57Var2.k) && i18 == 0) {
                        i18 = 8;
                    }
                }
            }
            if (i18 == 0) {
                int i20 = 0;
                while (i20 < arrayList.size()) {
                    u6aVar.b0((n57) arrayList.get(i20), j12, j2, j13, s77Var2);
                    i20++;
                    u6aVar = this;
                    j12 = j;
                    j13 = j3;
                    s77Var2 = s77Var;
                }
            }
            return i18;
        }
        ylc C1 = u6aVar.getMessagesController().C1(j12);
        long Q1 = u6aVar.getMessagesController().Q1(j12);
        if (Q1 <= 0) {
            Q1 = pth.j(u6aVar.getMessagesController().R2(j12));
        }
        if (Q1 != j2) {
            sk.X(u6aVar.currentAccount, j12, Math.max(1, arrayList.size()), new xjf() { // from class: t5a
                @Override // xjf
                public final void a(Object obj) {
                    u6a.this.p0(arrayList, j12, z, z2, z3, i, i2, n57Var, i3, ((Long) obj).longValue(), j3, s77Var);
                }
            });
            return 0;
        }
        ArrayList arrayList13 = arrayList;
        int i21 = 0;
        int i22 = 1;
        if (!pth.D(j12)) {
            O0 = getMessagesController().O0(Long.valueOf(-j12));
            if (lc2.T(O0)) {
                z4 = O0.signatures;
                boolean z18 = O0.megagroup;
                boolean z19 = !z18;
                if (z18 || !O0.has_link) {
                    z5 = z19;
                } else {
                    z5 = z19;
                    nlb P0 = getMessagesController().P0(O0.id);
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
            boolean t = lc2.t(O0);
            boolean p = lc2.p(O0);
            boolean u = lc2.u(O0);
            boolean l = lc2.l(O0);
            boolean m = lc2.m(O0);
            boolean r = lc2.r(O0);
            s = lc2.s(O0);
            v = lc2.v(O0);
            o = lc2.o(O0);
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
        xj6 xj6Var4 = new xj6();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList<Long> arrayList16 = new ArrayList<>();
        ArrayList<Integer> arrayList17 = new ArrayList<>();
        xj6 xj6Var5 = new xj6();
        r2c n1 = getMessagesController().n1(j12);
        boolean z21 = j12 == e;
        int i23 = 0;
        ArrayList arrayList18 = arrayList15;
        ArrayList<Long> arrayList19 = arrayList16;
        ArrayList<Integer> arrayList20 = arrayList17;
        xj6 xj6Var6 = xj6Var5;
        r2c r2cVar = n1;
        int i24 = 0;
        ArrayList arrayList21 = arrayList14;
        boolean z22 = false;
        while (i23 < arrayList13.size()) {
            n57 n57Var3 = (n57) arrayList13.get(i23);
            if (n57Var3.j1() <= 0 || n57Var3.C5()) {
                j7 = e;
                jlbVar = O0;
                str3 = str2;
                arrayList2 = arrayList20;
                j8 = j6;
                arrayList3 = arrayList19;
                xj6Var = xj6Var6;
                z14 = z21;
                arrayList4 = arrayList18;
                ylcVar = C1;
                arrayList5 = arrayList21;
                xj6Var2 = xj6Var4;
                if (n57Var3.D != 0 || TextUtils.isEmpty(n57Var3.v)) {
                    j12 = j;
                    i4 = i23;
                } else {
                    fec fecVar2 = n57Var3.k.media;
                    xcd xcdVar = fecVar2 != null ? fecVar2.webpage : null;
                    i4 = i23;
                    s6a f = s6a.f(n57Var3.v.toString(), j, null, n57Var, xcdVar, xcdVar != null ? i22 : 0, n57Var3.k.entities, null, null, z3, i, i2, null, false);
                    j12 = j;
                    f.V = s77Var;
                    f.T = j3;
                    f.O = n57.O1(n57Var3.k);
                    f.P = n57.N1(n57Var3.k);
                    q0(f);
                }
            } else {
                if (n57Var3.G4() || n57Var3.V2()) {
                    i5 = i23;
                } else {
                    i5 = i23;
                    if (!n57.H3(n57Var3.k) && !(n57.s1(n57Var3.k) instanceof oec)) {
                        i6 = i21;
                        if (!z12 || i6 == 0) {
                            if (!z13) {
                                a9c a9cVar4 = n57Var3.k;
                                if ((a9cVar4.media instanceof zec) && !n57.Z4(a9cVar4) && i6 == 0) {
                                    if (i24 == 0) {
                                        i16 = lc2.P(16, O0) ? 10 : 12;
                                        j7 = e;
                                        jlbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i24 = i16;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        ylcVar = C1;
                                        arrayList5 = arrayList21;
                                        xj6Var2 = xj6Var4;
                                        i23 = i4 + 1;
                                        arrayList13 = arrayList;
                                        xj6Var4 = xj6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = ylcVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = jlbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i21 = 0;
                                    }
                                    j7 = e;
                                    jlbVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    xj6Var = xj6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ylcVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    xj6Var2 = xj6Var4;
                                }
                            }
                            if (o && n57Var3.W3()) {
                                if (i24 == 0) {
                                    i16 = lc2.P(18, O0) ? 19 : 20;
                                    j7 = e;
                                    jlbVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i24 = i16;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ylcVar = C1;
                                    arrayList5 = arrayList21;
                                    xj6Var2 = xj6Var4;
                                    i23 = i4 + 1;
                                    arrayList13 = arrayList;
                                    xj6Var4 = xj6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = ylcVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = jlbVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i21 = 0;
                                }
                                j7 = e;
                                jlbVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                xj6Var = xj6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                ylcVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                xj6Var2 = xj6Var4;
                            } else {
                                if (!z9) {
                                    a9c a9cVar5 = n57Var3.k;
                                    if ((a9cVar5.media instanceof zec) && n57.Z4(a9cVar5) && i6 == 0) {
                                        if (i24 == 0) {
                                            i17 = lc2.P(17, O0) ? 9 : 11;
                                            i24 = i17;
                                            j7 = e;
                                            jlbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ylcVar = C1;
                                            arrayList5 = arrayList21;
                                            xj6Var2 = xj6Var4;
                                            i23 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xj6Var4 = xj6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ylcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = jlbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i21 = 0;
                                        }
                                        j7 = e;
                                        jlbVar = O0;
                                        str3 = str2;
                                        arrayList2 = arrayList20;
                                        j8 = j6;
                                        xj6Var = xj6Var6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        ylcVar = C1;
                                        arrayList3 = arrayList19;
                                        arrayList5 = arrayList21;
                                        xj6Var2 = xj6Var4;
                                    }
                                }
                                if (!z6) {
                                    fec fecVar3 = n57Var3.k.media;
                                    if (fecVar3 instanceof bfc) {
                                        if (i24 == 0) {
                                            i17 = lc2.P(10, O0) ? 6 : 3;
                                            i24 = i17;
                                            j7 = e;
                                            jlbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ylcVar = C1;
                                            arrayList5 = arrayList21;
                                            xj6Var2 = xj6Var4;
                                            i23 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xj6Var4 = xj6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ylcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = jlbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i21 = 0;
                                        }
                                    } else if (fecVar3 instanceof efc) {
                                        if (i24 == 0) {
                                            i15 = lc2.P(10, O0) ? 21 : 22;
                                            j7 = e;
                                            jlbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i24 = i15;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ylcVar = C1;
                                            arrayList5 = arrayList21;
                                            xj6Var2 = xj6Var4;
                                            i23 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xj6Var4 = xj6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ylcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = jlbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i21 = 0;
                                        }
                                    }
                                    j7 = e;
                                    jlbVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    xj6Var = xj6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ylcVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    xj6Var2 = xj6Var4;
                                }
                                if (v && n57.f5(n57Var3.k)) {
                                    if (O0 != null) {
                                        if (i24 == 0) {
                                            i17 = lc2.P(20, O0) ? 13 : 14;
                                            i24 = i17;
                                            j7 = e;
                                            jlbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ylcVar = C1;
                                            arrayList5 = arrayList21;
                                            xj6Var2 = xj6Var4;
                                            i23 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xj6Var4 = xj6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ylcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = jlbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i21 = 0;
                                        }
                                    } else if (i24 == 0) {
                                        j7 = e;
                                        jlbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i24 = 7;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        ylcVar = C1;
                                        arrayList5 = arrayList21;
                                        xj6Var2 = xj6Var4;
                                        i23 = i4 + 1;
                                        arrayList13 = arrayList;
                                        xj6Var4 = xj6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = ylcVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = jlbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i21 = 0;
                                    }
                                } else if (s && n57.w4(n57Var3.k)) {
                                    if (O0 != null) {
                                        if (i24 == 0) {
                                            i16 = lc2.P(21, O0) ? 15 : 16;
                                            j7 = e;
                                            jlbVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i24 = i16;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            ylcVar = C1;
                                            arrayList5 = arrayList21;
                                            xj6Var2 = xj6Var4;
                                            i23 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xj6Var4 = xj6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = ylcVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = jlbVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i21 = 0;
                                        }
                                    } else if (i24 == 0) {
                                        j7 = e;
                                        jlbVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        i24 = 8;
                                        ylcVar = C1;
                                        arrayList5 = arrayList21;
                                        xj6Var2 = xj6Var4;
                                        i23 = i4 + 1;
                                        arrayList13 = arrayList;
                                        xj6Var4 = xj6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = ylcVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = jlbVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i21 = 0;
                                    }
                                } else if (!z8 || !(n57Var3.k.media instanceof kec) || i6 != 0) {
                                    lgcVar = new lgc();
                                    if (z || (n57Var3.k.media instanceof kfc)) {
                                        if (n57.E0(n57Var3.k) == e || !n57Var3.D3()) {
                                            arrayList6 = arrayList19;
                                            xj6Var3 = xj6Var6;
                                        } else {
                                            arrayList6 = arrayList19;
                                            xj6Var3 = xj6Var6;
                                            if (n57Var3.k.from_id.user_id == e) {
                                                i7 = i22;
                                                if (n57.z3(n57Var3.k)) {
                                                    dec decVar = new dec();
                                                    lgcVar.fwd_from = decVar;
                                                    a9c a9cVar6 = n57Var3.k;
                                                    cec cecVar3 = a9cVar6.fwd_from;
                                                    if ((cecVar3.flags & 1) != 0) {
                                                        decVar.flags |= 1;
                                                        decVar.from_id = cecVar3.from_id;
                                                    }
                                                    if ((cecVar3.flags & 32) != 0) {
                                                        decVar.flags |= 32;
                                                        decVar.from_name = cecVar3.from_name;
                                                    }
                                                    if ((cecVar3.flags & 4) != 0) {
                                                        decVar.flags |= 4;
                                                        decVar.channel_post = cecVar3.channel_post;
                                                    }
                                                    if ((cecVar3.flags & 8) != 0) {
                                                        decVar.flags |= 8;
                                                        decVar.post_author = cecVar3.post_author;
                                                    }
                                                    if ((j12 == e || z10) && (cecVar3.flags & 16) != 0 && !hif.A(n57.E0(a9cVar6))) {
                                                        cec cecVar4 = lgcVar.fwd_from;
                                                        cecVar4.flags |= 16;
                                                        cec cecVar5 = n57Var3.k.fwd_from;
                                                        cecVar4.saved_from_peer = cecVar5.saved_from_peer;
                                                        cecVar4.saved_from_msg_id = cecVar5.saved_from_msg_id;
                                                    }
                                                    lgcVar.fwd_from.date = n57Var3.k.fwd_from.date;
                                                    lgcVar.flags = 4;
                                                } else if (i7 == 0) {
                                                    long d1 = n57Var3.d1();
                                                    dec decVar2 = new dec();
                                                    lgcVar.fwd_from = decVar2;
                                                    decVar2.channel_post = n57Var3.j1();
                                                    lgcVar.fwd_from.flags |= 4;
                                                    boolean D3 = n57Var3.D3();
                                                    cec cecVar6 = lgcVar.fwd_from;
                                                    if (D3) {
                                                        a9cVar = n57Var3.k;
                                                        cecVar6.from_id = a9cVar.from_id;
                                                        cecVar6.flags |= 1;
                                                        jlbVar2 = O0;
                                                        str4 = str2;
                                                        arrayList7 = arrayList20;
                                                    } else {
                                                        cecVar6.from_id = new qmc();
                                                        cec cecVar7 = lgcVar.fwd_from;
                                                        ylc ylcVar4 = cecVar7.from_id;
                                                        a9c a9cVar7 = n57Var3.k;
                                                        arrayList7 = arrayList20;
                                                        ylc ylcVar5 = a9cVar7.peer_id;
                                                        jlbVar2 = O0;
                                                        str4 = str2;
                                                        ylcVar4.channel_id = ylcVar5.channel_id;
                                                        cecVar7.flags |= 1;
                                                        if (a9cVar7.post && d1 > 0) {
                                                            ylc ylcVar6 = a9cVar7.from_id;
                                                            if (ylcVar6 != null) {
                                                                ylcVar5 = ylcVar6;
                                                            }
                                                            cecVar7.from_id = ylcVar5;
                                                        }
                                                        a9cVar = a9cVar7;
                                                    }
                                                    if (a9cVar.post_author == null && !n57Var3.c4() && d1 > 0 && n57Var3.k.post && (b2 = getMessagesController().b2(Long.valueOf(d1))) != null) {
                                                        lgcVar.fwd_from.post_author = wu2.m(i21, b2.first_name, b2.last_name);
                                                        lgcVar.fwd_from.flags |= 8;
                                                    }
                                                    lgcVar.date = n57Var3.k.date;
                                                    lgcVar.flags = 4;
                                                    if (j12 == e && (cecVar = lgcVar.fwd_from) != null) {
                                                        cecVar.flags |= 16;
                                                        cecVar.saved_from_msg_id = n57Var3.j1();
                                                        cec cecVar8 = lgcVar.fwd_from;
                                                        a9c a9cVar8 = n57Var3.k;
                                                        ylcVar2 = a9cVar8.peer_id;
                                                        cecVar8.saved_from_peer = ylcVar2;
                                                        if (ylcVar2.user_id == e) {
                                                            ylcVar2.user_id = n57.E0(a9cVar8);
                                                        }
                                                    }
                                                }
                                                jlbVar2 = O0;
                                                str4 = str2;
                                                arrayList7 = arrayList20;
                                                if (j12 == e) {
                                                    cecVar.flags |= 16;
                                                    cecVar.saved_from_msg_id = n57Var3.j1();
                                                    cec cecVar82 = lgcVar.fwd_from;
                                                    a9c a9cVar82 = n57Var3.k;
                                                    ylcVar2 = a9cVar82.peer_id;
                                                    cecVar82.saved_from_peer = ylcVar2;
                                                    if (ylcVar2.user_id == e) {
                                                    }
                                                }
                                            }
                                        }
                                        i7 = i21;
                                        if (n57.z3(n57Var3.k)) {
                                        }
                                        jlbVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        if (j12 == e) {
                                        }
                                    } else {
                                        jlbVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        arrayList6 = arrayList19;
                                        xj6Var3 = xj6Var6;
                                    }
                                    if (n57Var3.p5() && (cecVar2 = lgcVar.fwd_from) != null && cecVar2.from_id != null) {
                                        cecVar2.from_id = (ylc) TLObject.deepCopy(n57Var3.k.peer_id, new m07((byte) 26));
                                        n = pth.n(n57Var3.k.from_id);
                                        if (n > 0) {
                                            lgcVar.via_bot_id = n;
                                        }
                                    }
                                    HashMap<String, String> hashMap = new HashMap<>();
                                    lgcVar.params = hashMap;
                                    hashMap.put("fwd_id", String.valueOf(n57Var3.j1()));
                                    lgcVar.params.put("fwd_peer", String.valueOf(n57.E0(n57Var3.k)));
                                    if (!n57Var3.k.restriction_reason.isEmpty()) {
                                        lgcVar.restriction_reason = n57Var3.k.restriction_reason;
                                        lgcVar.flags |= TLObject.FLAG_22;
                                    }
                                    if (z7 && (n57Var3.k.media instanceof ifc)) {
                                        fecVar = new nec();
                                        lgcVar.media = fecVar;
                                    } else {
                                        fecVar = n57Var3.k.media;
                                        if (fecVar instanceof kfc) {
                                            lgcVar.media = fecVar;
                                        } else {
                                            kfc kfcVar = (kfc) fecVar;
                                            kfc kfcVar2 = new kfc();
                                            kfcVar2.is_copy = i22;
                                            kfcVar2.width = kfcVar.width;
                                            kfcVar2.height = kfcVar.height;
                                            kfcVar2.payload = kfcVar.payload;
                                            kfcVar2.public_data = kfcVar.public_data;
                                            kfcVar2.public_data_hash = kfcVar.public_data_hash;
                                            kfcVar2.widget_id = kfcVar.widget_id;
                                            lgcVar.media = kfcVar2;
                                            fecVar = kfcVar2;
                                        }
                                    }
                                    a9c a9cVar9 = n57Var3.k;
                                    lgcVar.invert_media = a9cVar9.invert_media;
                                    if (fecVar != null) {
                                        lgcVar.flags |= 512;
                                    }
                                    j9 = a9cVar9.via_bot_id;
                                    if (j9 != 0) {
                                        lgcVar.via_bot_id = j9;
                                        lgcVar.flags |= 2048;
                                    }
                                    if (j6 != 0) {
                                        yfc yfcVar = new yfc();
                                        lgcVar.replies = yfcVar;
                                        yfcVar.comments = true;
                                        yfcVar.channel_id = j6;
                                        lgcVar.flags |= TLObject.FLAG_23;
                                    }
                                    if (z2 || lgcVar.media == null) {
                                        lgcVar.message = n57Var3.k.message;
                                    }
                                    prcVar = n57Var3.k.rich_message;
                                    if (prcVar != null) {
                                        lgcVar.flags2 |= TLObject.FLAG_13;
                                        lgcVar.rich_message = prcVar;
                                    }
                                    if (lgcVar.message == null) {
                                        lgcVar.message = "";
                                    }
                                    lgcVar.fwd_msg_id = n57Var3.j1();
                                    a9c a9cVar10 = n57Var3.k;
                                    lgcVar.attachPath = a9cVar10.attachPath;
                                    lgcVar.entities = a9cVar10.entities;
                                    rqcVar = a9cVar10.reply_markup;
                                    if (rqcVar instanceof sqc) {
                                        j8 = j6;
                                    } else {
                                        sqc sqcVar = (sqc) rqcVar;
                                        sqc sqcVar2 = new sqc();
                                        lgcVar.reply_markup = sqcVar2;
                                        int size = sqcVar.rows.size();
                                        int i25 = 0;
                                        boolean z23 = false;
                                        while (true) {
                                            j8 = j6;
                                            if (i25 >= size) {
                                                break;
                                            }
                                            w7c w7cVar = sqcVar.rows.get(i25);
                                            int size2 = w7cVar.buttons.size();
                                            sqc sqcVar3 = sqcVar;
                                            int i26 = 0;
                                            y7c y7cVar2 = null;
                                            while (true) {
                                                if (i26 >= size2) {
                                                    break;
                                                }
                                                int i27 = size2;
                                                v7c v7cVar = w7cVar.buttons.get(i26);
                                                int i28 = i26;
                                                jxb jxbVar = (jxb) ovd.b(v7cVar, jxb.class);
                                                w7c w7cVar2 = w7cVar;
                                                if (jxbVar == null && !ovd.d(v7cVar, ixb.class) && !ovd.d(v7cVar, hxb.class) && !ovd.d(v7cVar, cxb.class)) {
                                                    z23 = true;
                                                    break;
                                                }
                                                if (jxbVar != null) {
                                                    c8c c8cVar = new c8c();
                                                    i13 = size;
                                                    jxb jxbVar2 = new jxb();
                                                    c8cVar.type = jxbVar2;
                                                    i14 = i25;
                                                    c8cVar.style = v7cVar.style;
                                                    String str6 = jxbVar.fwd_text;
                                                    if (str6 != null) {
                                                        jxbVar2.fwd_text = str6;
                                                        c8cVar.text = str6;
                                                    } else {
                                                        c8cVar.text = v7cVar.text;
                                                    }
                                                    jxbVar2.url = jxbVar.url;
                                                    jxbVar2.button_id = jxbVar.button_id;
                                                    v7cVar = c8cVar;
                                                } else {
                                                    i13 = size;
                                                    i14 = i25;
                                                }
                                                if (y7cVar2 == null) {
                                                    y7cVar = new y7c();
                                                    sqcVar2.rows.add(y7cVar);
                                                } else {
                                                    y7cVar = y7cVar2;
                                                }
                                                y7cVar.buttons.add(v7cVar);
                                                y7cVar2 = y7cVar;
                                                i26 = i28 + 1;
                                                size2 = i27;
                                                w7cVar = w7cVar2;
                                                size = i13;
                                                i25 = i14;
                                            }
                                            int i29 = size;
                                            int i30 = i25;
                                            if (z23) {
                                                break;
                                            }
                                            i25 = i30 + 1;
                                            sqcVar = sqcVar3;
                                            j6 = j8;
                                            size = i29;
                                        }
                                        if (z23) {
                                            n57Var3.k.reply_markup = null;
                                            lgcVar.flags &= -65;
                                        } else {
                                            lgcVar.flags |= 64;
                                        }
                                    }
                                    if (!lgcVar.entities.isEmpty()) {
                                        lgcVar.flags |= 128;
                                    }
                                    if (lgcVar.attachPath == null) {
                                        lgcVar.attachPath = "";
                                    }
                                    int i31 = getUserConfig().i();
                                    lgcVar.id = i31;
                                    lgcVar.local_id = i31;
                                    lgcVar.out = true;
                                    j10 = n57Var3.k.grouped_id;
                                    if (j10 != 0) {
                                        Long l2 = (Long) xj6Var4.f(j10);
                                        if (l2 == null) {
                                            l2 = Long.valueOf(Utilities.b.nextLong());
                                            xj6Var4.k(n57Var3.k.grouped_id, l2);
                                        }
                                        lgcVar.grouped_id = l2.longValue();
                                        lgcVar.flags |= 131072;
                                    }
                                    if (C1.channel_id == 0 && z10) {
                                        if (z11) {
                                            umc umcVar = new umc();
                                            lgcVar.from_id = umcVar;
                                            umcVar.user_id = e;
                                        } else {
                                            lgcVar.from_id = C1;
                                        }
                                        lgcVar.post = true;
                                        jlbVar3 = jlbVar2;
                                    } else {
                                        jlbVar3 = jlbVar2;
                                        M2 = lc2.M(jlbVar3, getMessagesController().P0(-j12), true);
                                        if (M2 != e) {
                                            umc umcVar2 = new umc();
                                            lgcVar.from_id = umcVar2;
                                            umcVar2.user_id = e;
                                            lgcVar.flags |= 256;
                                        } else {
                                            lgcVar.from_id = getMessagesController().C1(M2);
                                            str5 = str4;
                                            if (str4 != null) {
                                                lgcVar.post_author = str5;
                                                lgcVar.flags |= 65536;
                                            }
                                            j11 = lgcVar.random_id;
                                            if (j11 == 0) {
                                                j11 = D();
                                                lgcVar.random_id = j11;
                                            }
                                            ArrayList<Long> arrayList22 = arrayList6;
                                            arrayList22.add(Long.valueOf(j11));
                                            xj6 xj6Var7 = xj6Var3;
                                            xj6Var7.k(lgcVar.random_id, lgcVar);
                                            if (n57.q3(n57Var3.k)) {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(lgcVar.fwd_msg_id));
                                                z15 = z22;
                                            } else {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(n57Var3.T0()));
                                                z15 = true;
                                            }
                                            lgcVar.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                            r2c r2cVar2 = r2cVar;
                                            z16 = r2cVar2 instanceof t2c;
                                            if (z16 || !z10) {
                                                j7 = e;
                                                a9cVar2 = n57Var3.k;
                                                if ((a9cVar2.flags & 1024) != 0 && i == 0) {
                                                    lgcVar.views = a9cVar2.views;
                                                    lgcVar.flags |= 1024;
                                                }
                                                lgcVar.unread = true;
                                            } else {
                                                j7 = e;
                                                if (i == 0) {
                                                    lgcVar.views = 1;
                                                    lgcVar.flags |= 1024;
                                                }
                                            }
                                            lgcVar.dialog_id = j12;
                                            lgcVar.peer_id = C1;
                                            if (!n57.f5(lgcVar) || n57.w4(lgcVar)) {
                                                if (z16 || n57.w0(n57Var3.k) == 0) {
                                                    lgcVar.media_unread = true;
                                                } else {
                                                    lgcVar.media_unread = n57Var3.k.media_unread;
                                                }
                                            }
                                            if (n57Var == null && s77Var == null && (agcVar = (a9cVar3 = n57Var3.k).reply_to) != null) {
                                                ylcVar3 = agcVar.reply_to_peer_id;
                                                if (ylcVar3 != null || n57.L5(ylcVar3, a9cVar3.peer_id)) {
                                                    agcVar2 = n57Var3.k.reply_to;
                                                    if ((agcVar2.flags & 16) != 0) {
                                                    }
                                                }
                                                lgcVar.flags |= 8;
                                                lgcVar.reply_to = n57Var3.k.reply_to;
                                            }
                                            i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                            if (i8 <= 0) {
                                                lgcVar.flags2 |= 64;
                                                i9 = i8;
                                                lgcVar.paid_message_stars = j2;
                                            } else {
                                                i9 = i8;
                                            }
                                            ylc ylcVar7 = C1;
                                            if (j3 != 0) {
                                                lgcVar.saved_peer_id = getMessagesController().C1(j3);
                                                lgcVar.flags |= TLObject.FLAG_28;
                                            }
                                            if (s77Var != null) {
                                                lgcVar.suggested_post = s77Var.c();
                                            }
                                            str3 = str5;
                                            i10 = i9;
                                            n57 n57Var4 = new n57(this.currentAccount, lgcVar, true, true);
                                            n57Var4.r1 = i == 0;
                                            n57Var4.k.send_state = 1;
                                            n57Var4.Y1 = true;
                                            ArrayList arrayList23 = arrayList21;
                                            arrayList23.add(n57Var4);
                                            arrayList9 = arrayList18;
                                            arrayList9.add(lgcVar);
                                            jlbVar = jlbVar3;
                                            xj6Var2 = xj6Var4;
                                            nva.v(this.currentAccount, false).b(n57Var4);
                                            if (n57Var3.C != null) {
                                                int i32 = 0;
                                                while (i32 < arrayList.size()) {
                                                    arrayList10 = arrayList;
                                                    int i33 = i32;
                                                    if (((n57) arrayList10.get(i32)).j1() == n57Var3.C.j1()) {
                                                        a9c a9cVar11 = n57Var4.k;
                                                        n57 n57Var5 = n57Var3.C;
                                                        a9cVar11.replyMessage = n57Var5.k;
                                                        n57Var4.C = n57Var5;
                                                        break;
                                                    }
                                                    i32 = i33 + 1;
                                                }
                                            }
                                            arrayList10 = arrayList;
                                            e0(lgcVar, i == 0);
                                            if (i21.a) {
                                                StringBuilder sb = new StringBuilder("forward message user_id = ");
                                                sb.append(r2cVar2.user_id);
                                                sb.append(" chat_id = ");
                                                sb.append(r2cVar2.chat_id);
                                                sb.append(" channel_id = ");
                                                sb.append(r2cVar2.channel_id);
                                                sb.append(" access_hash = ");
                                                qm8.r(r2cVar2.access_hash, sb);
                                            }
                                            if (n57Var != null && s77Var == null) {
                                                bgc bgcVar = new bgc();
                                                lgcVar.reply_to = bgcVar;
                                                bgcVar.flags |= 16;
                                                bgcVar.reply_to_msg_id = n57Var.j1();
                                                if (n57Var.p) {
                                                    i11 = 1;
                                                    lgcVar.reply_to.forum_topic = true;
                                                    if (arrayList9.size() != 100) {
                                                        i12 = i5;
                                                        if (i12 != arrayList10.size() - i11 && (i12 == arrayList10.size() - i11 || n57.E0(((n57) arrayList10.get(i12 + 1)).k) == n57.E0(n57Var3.k))) {
                                                            arrayList4 = arrayList9;
                                                            arrayList3 = arrayList22;
                                                            arrayList2 = arrayList8;
                                                            ylcVar = ylcVar7;
                                                            xj6Var = xj6Var7;
                                                            i22 = 1;
                                                            r2cVar = r2cVar2;
                                                            z14 = z21;
                                                            arrayList5 = arrayList23;
                                                            j12 = j;
                                                            i4 = i12;
                                                            z22 = z15;
                                                        }
                                                    } else {
                                                        i12 = i5;
                                                    }
                                                    getMessagesStorage().o1(0, i != 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                                    getMessagesController().E5(i != 0 ? 1 : 0, j12, arrayList23);
                                                    getNotificationCenter().k(jq7.r, new Object[0]);
                                                    getUserConfig().u(false);
                                                    h9eVar = new h9e();
                                                    h9eVar.to_peer = r2cVar2;
                                                    h9eVar.silent = z3 || tm6.z("silent_", j12, rd7.w1(this.currentAccount).c4, false);
                                                    if (n57Var != null) {
                                                        h9eVar.top_msg_id = n57Var.j1();
                                                        h9eVar.flags |= 512;
                                                    }
                                                    if (i != 0) {
                                                        h9eVar.schedule_date = i;
                                                        int i34 = h9eVar.flags;
                                                        h9eVar.flags = i34 | 1024;
                                                        if (i2 != 0) {
                                                            h9eVar.schedule_repeat_period = i2;
                                                            h9eVar.flags = i34 | 16778240;
                                                        }
                                                    }
                                                    if (n57Var3.k.peer_id instanceof qmc) {
                                                        arrayList11 = arrayList9;
                                                        jlb O02 = getMessagesController().O0(Long.valueOf(n57Var3.k.peer_id.channel_id));
                                                        t2c t2cVar = new t2c();
                                                        h9eVar.from_peer = t2cVar;
                                                        t2cVar.channel_id = n57Var3.k.peer_id.channel_id;
                                                        if (O02 != null) {
                                                            t2cVar.access_hash = O02.access_hash;
                                                        }
                                                    } else {
                                                        arrayList11 = arrayList9;
                                                        h9eVar.from_peer = new z2c();
                                                    }
                                                    h9eVar.random_id = arrayList22;
                                                    h9eVar.id = arrayList8;
                                                    h9eVar.drop_author = z;
                                                    h9eVar.drop_media_captions = z2;
                                                    h9eVar.with_my_score = arrayList10.size() != 1 && ((n57) arrayList10.get(0)).k.with_my_score;
                                                    h9eVar.from_ephemeral = z15;
                                                    if (i3 >= 0) {
                                                        h9eVar.flags |= TLObject.FLAG_20;
                                                        h9eVar.video_timestamp = i3;
                                                    }
                                                    if (i10 > 0) {
                                                        h9eVar.flags |= TLObject.FLAG_21;
                                                        h9eVar.allow_paid_stars = h9eVar.id.size() * j2;
                                                    }
                                                    if (s77Var != null) {
                                                        h9eVar.suggested_post = s77Var.c();
                                                        if (n57Var != null) {
                                                            x3c x3cVar = new x3c();
                                                            h9eVar.reply_to = x3cVar;
                                                            x3cVar.reply_to_msg_id = n57Var.j1();
                                                        }
                                                    }
                                                    a(h9eVar, j3);
                                                    arrayList12 = new ArrayList(arrayList23);
                                                    boolean z24 = z21;
                                                    arrayList5 = arrayList23;
                                                    r2cVar = r2cVar2;
                                                    arrayList2 = arrayList8;
                                                    ArrayList arrayList24 = arrayList11;
                                                    i22 = 1;
                                                    arrayList3 = arrayList22;
                                                    xj6Var = xj6Var7;
                                                    ylcVar = ylcVar7;
                                                    arrayList4 = arrayList24;
                                                    z14 = z24;
                                                    v97Var = new v97(this, h9eVar, arrayList12, new u5a(i, j, xj6Var7, n57Var3, this, ylcVar7, h9eVar, arrayList24, arrayList12, i == 2147483646, z24), (byte) 4);
                                                    if (nva.v(this.currentAccount, false).a(h9eVar, arrayList12, v97Var)) {
                                                        v97Var.run();
                                                    }
                                                    if (i12 != arrayList.size() - 1) {
                                                        arrayList5 = new ArrayList();
                                                        arrayList4 = new ArrayList();
                                                        arrayList19 = new ArrayList<>();
                                                        arrayList20 = new ArrayList<>();
                                                        xj6Var6 = new xj6();
                                                        i4 = i12;
                                                        z22 = z15;
                                                        j12 = j;
                                                        i23 = i4 + 1;
                                                        arrayList13 = arrayList;
                                                        xj6Var4 = xj6Var2;
                                                        arrayList21 = arrayList5;
                                                        C1 = ylcVar;
                                                        e = j7;
                                                        z21 = z14;
                                                        j6 = j8;
                                                        O0 = jlbVar;
                                                        str2 = str3;
                                                        arrayList18 = arrayList4;
                                                        i21 = 0;
                                                    }
                                                    j12 = j;
                                                    i4 = i12;
                                                    z22 = z15;
                                                }
                                            }
                                            i11 = 1;
                                            if (arrayList9.size() != 100) {
                                            }
                                            getMessagesStorage().o1(0, i != 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                            getMessagesController().E5(i != 0 ? 1 : 0, j12, arrayList23);
                                            getNotificationCenter().k(jq7.r, new Object[0]);
                                            getUserConfig().u(false);
                                            h9eVar = new h9e();
                                            h9eVar.to_peer = r2cVar2;
                                            h9eVar.silent = z3 || tm6.z("silent_", j12, rd7.w1(this.currentAccount).c4, false);
                                            if (n57Var != null) {
                                            }
                                            if (i != 0) {
                                            }
                                            if (n57Var3.k.peer_id instanceof qmc) {
                                            }
                                            h9eVar.random_id = arrayList22;
                                            h9eVar.id = arrayList8;
                                            h9eVar.drop_author = z;
                                            h9eVar.drop_media_captions = z2;
                                            h9eVar.with_my_score = arrayList10.size() != 1 && ((n57) arrayList10.get(0)).k.with_my_score;
                                            h9eVar.from_ephemeral = z15;
                                            if (i3 >= 0) {
                                            }
                                            if (i10 > 0) {
                                            }
                                            if (s77Var != null) {
                                            }
                                            a(h9eVar, j3);
                                            arrayList12 = new ArrayList(arrayList23);
                                            boolean z242 = z21;
                                            arrayList5 = arrayList23;
                                            r2cVar = r2cVar2;
                                            arrayList2 = arrayList8;
                                            ArrayList arrayList242 = arrayList11;
                                            i22 = 1;
                                            arrayList3 = arrayList22;
                                            xj6Var = xj6Var7;
                                            ylcVar = ylcVar7;
                                            arrayList4 = arrayList242;
                                            z14 = z242;
                                            v97Var = new v97(this, h9eVar, arrayList12, new u5a(i, j, xj6Var7, n57Var3, this, ylcVar7, h9eVar, arrayList242, arrayList12, i == 2147483646, z242), (byte) 4);
                                            if (nva.v(this.currentAccount, false).a(h9eVar, arrayList12, v97Var)) {
                                            }
                                            if (i12 != arrayList.size() - 1) {
                                            }
                                            j12 = j;
                                            i4 = i12;
                                            z22 = z15;
                                        }
                                    }
                                    str5 = str4;
                                    j11 = lgcVar.random_id;
                                    if (j11 == 0) {
                                    }
                                    ArrayList<Long> arrayList222 = arrayList6;
                                    arrayList222.add(Long.valueOf(j11));
                                    xj6 xj6Var72 = xj6Var3;
                                    xj6Var72.k(lgcVar.random_id, lgcVar);
                                    if (n57.q3(n57Var3.k)) {
                                    }
                                    lgcVar.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                    r2c r2cVar22 = r2cVar;
                                    z16 = r2cVar22 instanceof t2c;
                                    if (z16) {
                                    }
                                    j7 = e;
                                    a9cVar2 = n57Var3.k;
                                    if ((a9cVar2.flags & 1024) != 0) {
                                        lgcVar.views = a9cVar2.views;
                                        lgcVar.flags |= 1024;
                                    }
                                    lgcVar.unread = true;
                                    lgcVar.dialog_id = j12;
                                    lgcVar.peer_id = C1;
                                    if (!n57.f5(lgcVar)) {
                                    }
                                    if (z16) {
                                    }
                                    lgcVar.media_unread = true;
                                    if (n57Var == null) {
                                        ylcVar3 = agcVar.reply_to_peer_id;
                                        if (ylcVar3 != null) {
                                        }
                                        agcVar2 = n57Var3.k.reply_to;
                                        if ((agcVar2.flags & 16) != 0) {
                                        }
                                    }
                                    i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                    if (i8 <= 0) {
                                    }
                                    ylc ylcVar72 = C1;
                                    if (j3 != 0) {
                                    }
                                    if (s77Var != null) {
                                    }
                                    str3 = str5;
                                    i10 = i9;
                                    n57 n57Var42 = new n57(this.currentAccount, lgcVar, true, true);
                                    n57Var42.r1 = i == 0;
                                    n57Var42.k.send_state = 1;
                                    n57Var42.Y1 = true;
                                    ArrayList arrayList232 = arrayList21;
                                    arrayList232.add(n57Var42);
                                    arrayList9 = arrayList18;
                                    arrayList9.add(lgcVar);
                                    jlbVar = jlbVar3;
                                    xj6Var2 = xj6Var4;
                                    nva.v(this.currentAccount, false).b(n57Var42);
                                    if (n57Var3.C != null) {
                                    }
                                    arrayList10 = arrayList;
                                    e0(lgcVar, i == 0);
                                    if (i21.a) {
                                    }
                                    if (n57Var != null) {
                                        bgc bgcVar2 = new bgc();
                                        lgcVar.reply_to = bgcVar2;
                                        bgcVar2.flags |= 16;
                                        bgcVar2.reply_to_msg_id = n57Var.j1();
                                        if (n57Var.p) {
                                        }
                                    }
                                    i11 = 1;
                                    if (arrayList9.size() != 100) {
                                    }
                                    getMessagesStorage().o1(0, i != 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                    getMessagesController().E5(i != 0 ? 1 : 0, j12, arrayList232);
                                    getNotificationCenter().k(jq7.r, new Object[0]);
                                    getUserConfig().u(false);
                                    h9eVar = new h9e();
                                    h9eVar.to_peer = r2cVar22;
                                    h9eVar.silent = z3 || tm6.z("silent_", j12, rd7.w1(this.currentAccount).c4, false);
                                    if (n57Var != null) {
                                    }
                                    if (i != 0) {
                                    }
                                    if (n57Var3.k.peer_id instanceof qmc) {
                                    }
                                    h9eVar.random_id = arrayList222;
                                    h9eVar.id = arrayList8;
                                    h9eVar.drop_author = z;
                                    h9eVar.drop_media_captions = z2;
                                    h9eVar.with_my_score = arrayList10.size() != 1 && ((n57) arrayList10.get(0)).k.with_my_score;
                                    h9eVar.from_ephemeral = z15;
                                    if (i3 >= 0) {
                                    }
                                    if (i10 > 0) {
                                    }
                                    if (s77Var != null) {
                                    }
                                    a(h9eVar, j3);
                                    arrayList12 = new ArrayList(arrayList232);
                                    boolean z2422 = z21;
                                    arrayList5 = arrayList232;
                                    r2cVar = r2cVar22;
                                    arrayList2 = arrayList8;
                                    ArrayList arrayList2422 = arrayList11;
                                    i22 = 1;
                                    arrayList3 = arrayList222;
                                    xj6Var = xj6Var72;
                                    ylcVar = ylcVar72;
                                    arrayList4 = arrayList2422;
                                    z14 = z2422;
                                    v97Var = new v97(this, h9eVar, arrayList12, new u5a(i, j, xj6Var72, n57Var3, this, ylcVar72, h9eVar, arrayList2422, arrayList12, i == 2147483646, z2422), (byte) 4);
                                    if (nva.v(this.currentAccount, false).a(h9eVar, arrayList12, v97Var)) {
                                    }
                                    if (i12 != arrayList.size() - 1) {
                                    }
                                    j12 = j;
                                    i4 = i12;
                                    z22 = z15;
                                } else if (i24 == 0) {
                                    i15 = lc2.P(19, O0) ? 17 : 18;
                                    j7 = e;
                                    jlbVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i24 = i15;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    ylcVar = C1;
                                    arrayList5 = arrayList21;
                                    xj6Var2 = xj6Var4;
                                    i23 = i4 + 1;
                                    arrayList13 = arrayList;
                                    xj6Var4 = xj6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = ylcVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = jlbVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i21 = 0;
                                }
                                j7 = e;
                                jlbVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                xj6Var = xj6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                ylcVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                xj6Var2 = xj6Var4;
                            }
                        } else {
                            if (i24 == 0) {
                                i16 = lc2.P(8, O0) ? 4 : i22;
                                j7 = e;
                                jlbVar = O0;
                                str3 = str2;
                                j8 = j6;
                                i24 = i16;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                ylcVar = C1;
                                arrayList5 = arrayList21;
                                xj6Var2 = xj6Var4;
                                i23 = i4 + 1;
                                arrayList13 = arrayList;
                                xj6Var4 = xj6Var2;
                                arrayList21 = arrayList5;
                                C1 = ylcVar;
                                e = j7;
                                z21 = z14;
                                j6 = j8;
                                O0 = jlbVar;
                                str2 = str3;
                                arrayList18 = arrayList4;
                                i21 = 0;
                            }
                            j7 = e;
                            jlbVar = O0;
                            str3 = str2;
                            arrayList2 = arrayList20;
                            j8 = j6;
                            xj6Var = xj6Var6;
                            i4 = i5;
                            z14 = z21;
                            arrayList4 = arrayList18;
                            ylcVar = C1;
                            arrayList3 = arrayList19;
                            arrayList5 = arrayList21;
                            xj6Var2 = xj6Var4;
                        }
                    }
                }
                i6 = i22;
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
                lgcVar = new lgc();
                if (z) {
                }
                if (n57.E0(n57Var3.k) == e) {
                }
                arrayList6 = arrayList19;
                xj6Var3 = xj6Var6;
                i7 = i21;
                if (n57.z3(n57Var3.k)) {
                }
                jlbVar2 = O0;
                str4 = str2;
                arrayList7 = arrayList20;
                if (j12 == e) {
                }
                if (n57Var3.p5()) {
                    cecVar2.from_id = (ylc) TLObject.deepCopy(n57Var3.k.peer_id, new m07((byte) 26));
                    n = pth.n(n57Var3.k.from_id);
                    if (n > 0) {
                    }
                }
                HashMap<String, String> hashMap2 = new HashMap<>();
                lgcVar.params = hashMap2;
                hashMap2.put("fwd_id", String.valueOf(n57Var3.j1()));
                lgcVar.params.put("fwd_peer", String.valueOf(n57.E0(n57Var3.k)));
                if (!n57Var3.k.restriction_reason.isEmpty()) {
                }
                if (z7) {
                }
                fecVar = n57Var3.k.media;
                if (fecVar instanceof kfc) {
                }
                a9c a9cVar92 = n57Var3.k;
                lgcVar.invert_media = a9cVar92.invert_media;
                if (fecVar != null) {
                }
                j9 = a9cVar92.via_bot_id;
                if (j9 != 0) {
                }
                if (j6 != 0) {
                }
                if (z2) {
                }
                lgcVar.message = n57Var3.k.message;
                prcVar = n57Var3.k.rich_message;
                if (prcVar != null) {
                }
                if (lgcVar.message == null) {
                }
                lgcVar.fwd_msg_id = n57Var3.j1();
                a9c a9cVar102 = n57Var3.k;
                lgcVar.attachPath = a9cVar102.attachPath;
                lgcVar.entities = a9cVar102.entities;
                rqcVar = a9cVar102.reply_markup;
                if (rqcVar instanceof sqc) {
                }
                if (!lgcVar.entities.isEmpty()) {
                }
                if (lgcVar.attachPath == null) {
                }
                int i312 = getUserConfig().i();
                lgcVar.id = i312;
                lgcVar.local_id = i312;
                lgcVar.out = true;
                j10 = n57Var3.k.grouped_id;
                if (j10 != 0) {
                }
                if (C1.channel_id == 0) {
                }
                jlbVar3 = jlbVar2;
                M2 = lc2.M(jlbVar3, getMessagesController().P0(-j12), true);
                if (M2 != e) {
                }
            }
            arrayList19 = arrayList3;
            xj6Var6 = xj6Var;
            arrayList20 = arrayList2;
            i23 = i4 + 1;
            arrayList13 = arrayList;
            xj6Var4 = xj6Var2;
            arrayList21 = arrayList5;
            C1 = ylcVar;
            e = j7;
            z21 = z14;
            j6 = j8;
            O0 = jlbVar;
            str2 = str3;
            arrayList18 = arrayList4;
            i21 = 0;
        }
        return i24;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x27e1: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:1422:0x27e1 */
    public final void q0(s6a r103) {
        /*
            Method dump skipped, instructions count: 11244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u6a.q0(s6a):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(n57 n57Var, ArrayList arrayList, a69 a69Var, boolean z, boolean z2, e eVar, jq1 jq1Var) {
        dqc dqcVar;
        if (n57Var == null || eVar == null) {
            return;
        }
        hfe hfeVar = new hfe();
        hfeVar.reaction = new ArrayList<>();
        a9c a9cVar = n57Var.k;
        if (!a9cVar.isThreadMessage || a9cVar.fwd_from == null) {
            hfeVar.peer = getMessagesController().n1(n57.E0(n57Var.k));
            hfeVar.msg_id = n57Var.j1();
        } else {
            hfeVar.peer = getMessagesController().n1(n57Var.d1());
            hfeVar.msg_id = n57Var.k.fwd_from.saved_from_msg_id;
        }
        hfeVar.add_to_recent = z2;
        if (z2 && a69Var != null) {
            ArrayList arrayList2 = ut6.e0(this.currentAccount).I1;
            if (a69Var.f != null) {
                eqc eqcVar = new eqc();
                eqcVar.emoticon = a69Var.f;
                dqcVar = eqcVar;
            } else {
                dqc dqcVar2 = new dqc();
                dqcVar2.document_id = a69Var.g;
                dqcVar = dqcVar2;
            }
            arrayList2.add(0, dqcVar);
        }
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                a69 a69Var2 = (a69) arrayList.get(i);
                if (a69Var2.g != 0) {
                    dqc dqcVar3 = new dqc();
                    dqcVar3.document_id = a69Var2.g;
                    hfeVar.reaction.add(dqcVar3);
                    hfeVar.flags |= 1;
                } else if (a69Var2.f != null) {
                    eqc eqcVar2 = new eqc();
                    eqcVar2.emoticon = a69Var2.f;
                    hfeVar.reaction.add(eqcVar2);
                    hfeVar.flags |= 1;
                }
            }
        }
        if (z) {
            hfeVar.big = true;
        }
        getConnectionsManager().sendRequest(hfeVar, new c87(this, jq1Var, (byte) 23));
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x059d, code lost:
    
        if (r10.u == false) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x06d2, code lost:
    
        if (r7 == 19) goto L311;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x06f6 A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059 A[Catch: Exception -> 0x089a, TRY_ENTER, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x00bd A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02c7 A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02ed A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03b0 A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03c2 A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0408 A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06cc A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x06d7 A[Catch: Exception -> 0x089a, TryCatch #0 {Exception -> 0x089a, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0043, B:17:0x0059, B:20:0x0063, B:22:0x0067, B:24:0x006b, B:25:0x0098, B:28:0x009e, B:30:0x00a4, B:31:0x00ab, B:32:0x02c3, B:34:0x02c7, B:35:0x02cb, B:40:0x02e3, B:44:0x02ed, B:46:0x02f1, B:49:0x0305, B:50:0x031a, B:52:0x031e, B:54:0x0324, B:57:0x0378, B:59:0x03b0, B:60:0x03b9, B:62:0x03c2, B:64:0x03ca, B:66:0x03ce, B:67:0x03d5, B:70:0x03dd, B:72:0x0408, B:74:0x0410, B:81:0x0433, B:84:0x06c8, B:86:0x06cc, B:92:0x06d7, B:94:0x06f2, B:103:0x07c4, B:106:0x07e0, B:112:0x07ed, B:114:0x0803, B:118:0x080a, B:124:0x0827, B:126:0x083d, B:132:0x084d, B:134:0x0863, B:138:0x086b, B:141:0x0881, B:143:0x06f6, B:145:0x06fc, B:146:0x0721, B:148:0x0734, B:149:0x073e, B:151:0x0742, B:153:0x0752, B:154:0x075a, B:156:0x0761, B:157:0x076c, B:159:0x0770, B:161:0x0782, B:162:0x07ad, B:163:0x078b, B:165:0x079f, B:167:0x07a5, B:169:0x07b4, B:170:0x0737, B:172:0x073b, B:173:0x0716, B:176:0x0439, B:178:0x043d, B:180:0x0441, B:183:0x0453, B:185:0x0457, B:188:0x0447, B:190:0x044b, B:193:0x0484, B:195:0x048d, B:197:0x0495, B:200:0x04a8, B:202:0x04bf, B:203:0x04cd, B:206:0x04fc, B:208:0x0512, B:210:0x0518, B:212:0x0520, B:215:0x0523, B:216:0x04d8, B:218:0x04f3, B:219:0x04f8, B:223:0x0545, B:225:0x054e, B:227:0x0556, B:229:0x0567, B:231:0x057c, B:232:0x0587, B:235:0x0599, B:238:0x05a4, B:240:0x05b3, B:243:0x05e2, B:245:0x05fa, B:247:0x0607, B:248:0x060b, B:250:0x0613, B:252:0x0625, B:254:0x061c, B:256:0x0620, B:257:0x05be, B:259:0x05d9, B:260:0x05de, B:265:0x0637, B:268:0x0674, B:271:0x068a, B:273:0x068e, B:275:0x069b, B:276:0x069f, B:277:0x0651, B:279:0x066c, B:280:0x0671, B:283:0x06ad, B:285:0x06b7, B:297:0x030e, B:299:0x0314, B:301:0x032e, B:302:0x036f, B:303:0x033b, B:305:0x0352, B:307:0x0358, B:308:0x0361, B:310:0x0369, B:314:0x02da, B:316:0x02e0, B:318:0x0073, B:320:0x0077, B:324:0x0086, B:326:0x0089, B:331:0x00bd, B:333:0x00d1, B:334:0x00d6, B:337:0x0101, B:339:0x0127, B:341:0x013a, B:343:0x0140, B:345:0x0146, B:348:0x02b2, B:349:0x014c, B:351:0x0184, B:356:0x01a5, B:357:0x01ac, B:359:0x01b5, B:361:0x01c7, B:363:0x01eb, B:369:0x01fe, B:371:0x0211, B:373:0x0217, B:375:0x021d, B:377:0x0220, B:379:0x0244, B:384:0x0263, B:385:0x026a, B:387:0x0270, B:389:0x0282, B:391:0x02a6), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x07b9  */
    /* JADX WARN: Type inference failed for: r4v25, types: [c1c, o1c] */
    /* JADX WARN: Type inference failed for: r5v18, types: [c1c, f1c] */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r7v13, types: [d9e, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [org.telegram.tgnet.TLMethod, p7e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(n57 n57Var, foc focVar, TLRPC.TL_photo tL_photo, bmf bmfVar, rsb rsbVar, String str, qnc qncVar, HashMap hashMap, boolean z, boolean z2, Object obj) {
        boolean z3;
        boolean z4;
        Object obj2;
        boolean z5;
        char c;
        Object obj3;
        HashMap hashMap2;
        bmf bmfVar2;
        char c2;
        String str2;
        int i;
        bmf bmfVar3;
        bmf bmfVar4;
        rsb rsbVar2;
        String str3;
        bmf bmfVar5;
        String str4;
        char c3;
        char c4;
        long j;
        HashMap hashMap3;
        c1c c1cVar;
        boolean z6;
        c1c c1cVar2;
        k6a k6aVar;
        c1c c1cVar3;
        boolean z7;
        bmf bmfVar6;
        w1c w1cVar;
        boolean z8;
        boolean z9;
        boolean z10;
        c1c c1cVar4;
        String str5;
        x1c x1cVar;
        String str6;
        boolean z11;
        d9e d9eVar;
        TLMethod tLMethod;
        c1c c1cVar5;
        boolean z12;
        xvb xvbVar;
        ?? r5;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        rsb rsbVar3 = rsbVar;
        String str7 = str;
        if (n57Var == null) {
            return;
        }
        HashMap hashMap4 = hashMap == null ? new HashMap() : hashMap;
        a9c a9cVar = n57Var.k;
        n57Var.q1 = false;
        try {
            long D0 = n57Var.D0();
            if (pth.B(D0)) {
                z3 = true;
                eub c1 = getMessagesController().c1(Integer.valueOf(pth.h(D0)));
                if (c1 == null || pm.Z0(c1.layer) < 101) {
                    z4 = false;
                    if (z) {
                        fec fecVar = a9cVar.media;
                        n57Var.D1 = fecVar;
                        n57Var.C1 = a9cVar.message;
                        n57Var.F1 = a9cVar.entities;
                        n57Var.G1 = a9cVar.attachPath;
                        if (fecVar == null) {
                            new nec();
                        }
                        SerializedSizeCalculator serializedSizeCalculator = new SerializedSizeCalculator();
                        A0(a9cVar, serializedSizeCalculator);
                        SerializedData serializedData = new SerializedData(serializedSizeCalculator.length());
                        A0(a9cVar, serializedData);
                        hashMap4.put("prevMedia", Base64.encodeToString(serializedData.toByteArray(), 0));
                        serializedData.cleanup();
                        if (focVar != null) {
                            bfc bfcVar = (bfc) a9cVar.media;
                            goc gocVar = new goc();
                            obj2 = "originalPath";
                            gocVar.text = focVar.text;
                            gocVar.option = focVar.option;
                            int size = bfcVar.poll.answers.size();
                            bfcVar.poll.answers.add(gocVar);
                            n57Var.E1 = rsbVar3;
                            if (tL_photo2 != null) {
                                zec zecVar = new zec();
                                gocVar.media = zecVar;
                                zecVar.flags |= 3;
                                zecVar.photo = tL_photo2;
                                zecVar.spoiler = z2;
                                if (str7 == null || str7.length() <= 0 || !str7.startsWith("http")) {
                                    TLRPC.FileLocation fileLocation = tL_photo2.sizes.get(r9.size() - 1).location;
                                    sc4.I(this.currentAccount);
                                    boolean z13 = z3;
                                    a9cVar.attachPath = sc4.N(fileLocation, z13).toString();
                                    sc4.I(this.currentAccount);
                                    i88.i0(a9cVar, sc4.N(fileLocation, z13).toString(), size);
                                } else {
                                    a9cVar.attachPath = str7;
                                    i88.i0(a9cVar, str7, size);
                                }
                                z5 = z4;
                                c2 = 2;
                            } else if (rsbVar3 != null) {
                                kec kecVar = new kec();
                                gocVar.media = kecVar;
                                z5 = z4;
                                kecVar.flags |= 3;
                                kecVar.document = rsbVar3;
                                kecVar.spoiler = z2;
                                c2 = (n57.Y4(rsbVar3) || bmfVar != null) ? (char) 3 : (char) 7;
                                if (bmfVar != null) {
                                    hashMap4.put("ve", bmfVar.a());
                                }
                                a9cVar.attachPath = str7;
                                i88.i0(a9cVar, str7, size);
                                if (qncVar instanceof ro5) {
                                    fec fecVar2 = gocVar.media;
                                    fecVar2.flags |= 512;
                                    fecVar2.video_cover = ((ro5) qncVar).a;
                                } else if (qncVar != null) {
                                    TLRPC.TL_photo tL_photo3 = new TLRPC.TL_photo();
                                    tL_photo3.date = getConnectionsManager().getCurrentTime();
                                    tL_photo3.sizes.add(qncVar);
                                    tL_photo3.file_reference = new byte[0];
                                    fec fecVar3 = gocVar.media;
                                    fecVar3.video_cover = tL_photo3;
                                    fecVar3.flags |= 512;
                                }
                            } else {
                                z5 = z4;
                                c2 = focVar.input_media != null ? (char) 11 : (char) 1;
                            }
                            c = c2;
                        } else {
                            obj2 = "originalPath";
                            z5 = z4;
                            if (tL_photo2 != null) {
                                zec zecVar2 = new zec();
                                a9cVar.media = zecVar2;
                                zecVar2.flags |= 3;
                                zecVar2.photo = tL_photo2;
                                zecVar2.spoiler = z2;
                                if (str7 == null || str7.length() <= 0 || !str7.startsWith("http")) {
                                    ArrayList<qnc> arrayList = tL_photo2.sizes;
                                    TLRPC.FileLocation fileLocation2 = arrayList.get(arrayList.size() - 1).location;
                                    sc4.I(this.currentAccount);
                                    a9cVar.attachPath = sc4.N(fileLocation2, true).toString();
                                } else {
                                    a9cVar.attachPath = str7;
                                }
                                c = 2;
                            } else if (rsbVar3 != null) {
                                kec kecVar2 = new kec();
                                a9cVar.media = kecVar2;
                                kecVar2.flags |= 3;
                                kecVar2.document = rsbVar3;
                                kecVar2.spoiler = z2;
                                c = (n57.Y4(rsbVar3) || bmfVar != null) ? (char) 3 : (char) 7;
                                if (bmfVar != null) {
                                    hashMap4.put("ve", bmfVar.a());
                                }
                                a9cVar.attachPath = str7;
                                if (qncVar instanceof ro5) {
                                    fec fecVar4 = a9cVar.media;
                                    fecVar4.flags |= 512;
                                    fecVar4.video_cover = ((ro5) qncVar).a;
                                } else if (qncVar != null) {
                                    TLRPC.TL_photo tL_photo4 = new TLRPC.TL_photo();
                                    tL_photo4.date = getConnectionsManager().getCurrentTime();
                                    tL_photo4.sizes.add(qncVar);
                                    tL_photo4.file_reference = new byte[0];
                                    fec fecVar5 = a9cVar.media;
                                    fecVar5.video_cover = tL_photo4;
                                    fecVar5.flags |= 512;
                                }
                            } else {
                                c = n57Var.k.media instanceof efc ? '\n' : (char) 1;
                            }
                        }
                        a9cVar.params = hashMap4;
                        a9cVar.send_state = 3;
                        a9cVar.errorNewPriceStars = 0L;
                        a9cVar.errorAllowedPriceStars = 0L;
                        obj3 = obj;
                        hashMap2 = hashMap4;
                        bmfVar2 = bmfVar;
                    } else {
                        fec fecVar6 = n57Var.k.media;
                        if ((fecVar6 instanceof ifc) || fecVar6 == null || (fecVar6 instanceof nec)) {
                            bmfVar2 = bmfVar;
                            r5 = z3;
                        } else if (fecVar6 instanceof zec) {
                            tL_photo2 = (TLRPC.TL_photo) fecVar6.photo;
                            bmfVar2 = bmfVar;
                            r5 = 2;
                        } else if (fecVar6 instanceof kec) {
                            rsbVar3 = (rsb) fecVar6.document;
                            char c5 = (n57.Y4(rsbVar3) || bmfVar != null) ? (char) 3 : (char) 7;
                            bmfVar2 = n57Var.r0;
                            r5 = c5;
                        } else {
                            bmfVar2 = bmfVar;
                            r5 = fecVar6 instanceof efc ? 10 : -1;
                        }
                        hashMap2 = a9cVar.params;
                        obj3 = (obj == null && hashMap2 != null && hashMap2.containsKey("parentObject")) ? hashMap2.get("parentObject") : obj;
                        n57Var.y1 = a9cVar.message;
                        n57Var.z1 = a9cVar.entities;
                        obj2 = "originalPath";
                        z5 = z4;
                        c = r5;
                        str7 = a9cVar.attachPath;
                    }
                    str2 = a9cVar.attachPath;
                    if (str2 == null) {
                        str2 = "";
                        a9cVar.attachPath = "";
                    }
                    a9cVar.local_id = 0;
                    i = n57Var.D;
                    bmfVar3 = bmfVar2;
                    if ((i != 3 || bmfVar3 != null || i == 2) && !TextUtils.isEmpty(str2)) {
                        n57Var.y0 = true;
                    }
                    bmfVar4 = n57Var.r0;
                    if (bmfVar4 != null || bmfVar3 != null) {
                        bmfVar4 = bmfVar3;
                    }
                    if (z) {
                        CharSequence charSequence = n57Var.y1;
                        if (charSequence != null) {
                            String str8 = a9cVar.message;
                            String charSequence2 = charSequence.toString();
                            a9cVar.message = charSequence2;
                            n57Var.z = null;
                            ArrayList<wcc> arrayList2 = n57Var.z1;
                            bmfVar5 = bmfVar4;
                            if (c == 1) {
                                if (arrayList2 != null) {
                                    a9cVar.entities = arrayList2;
                                    a9cVar.flags |= 128;
                                } else if (!TextUtils.equals(str8, charSequence2)) {
                                    a9cVar.flags &= -129;
                                }
                                a9c a9cVar2 = n57Var.k;
                                if (a9cVar2 != null && (a9cVar2.media instanceof yec)) {
                                    n57Var.l0();
                                }
                                rsbVar2 = rsbVar3;
                            } else {
                                if (arrayList2 != null) {
                                    a9cVar.entities = arrayList2;
                                    a9cVar.flags |= 128;
                                    rsbVar2 = rsbVar3;
                                    z12 = z5;
                                } else {
                                    rsbVar2 = rsbVar3;
                                    z12 = z5;
                                    ArrayList<wcc> Z = getMediaDataController().Z(new CharSequence[]{n57Var.y1}, z12, true);
                                    if (Z != null && !Z.isEmpty()) {
                                        a9cVar.entities = Z;
                                        a9cVar.flags |= 128;
                                    } else if (!TextUtils.equals(str8, a9cVar.message)) {
                                        a9cVar.flags &= -129;
                                    }
                                }
                                n57Var.l0();
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(a9cVar);
                                getMessagesStorage().o1(0, n57Var.r1 ? 1 : 0, 0L, arrayList3, false);
                                t5f t5fVar = getMessagesController().m4;
                                z5 = z12;
                                str3 = str7;
                                xvbVar = (xvb) t5fVar.e.f(t5f.q(a9cVar.id, -a9cVar.dialog_id));
                                if (xvbVar != null) {
                                    xvbVar.topMessage = a9cVar;
                                    t5fVar.z(-a9cVar.dialog_id, true);
                                }
                                n57Var.D = -1;
                                n57Var.b6();
                                if (c == 1) {
                                    fec fecVar7 = n57Var.k.media;
                                    if ((fecVar7 instanceof zec) || (fecVar7 instanceof kec)) {
                                        n57Var.l0();
                                    } else {
                                        n57Var.S1 = false;
                                        n57Var.J();
                                    }
                                }
                                n57Var.Q(focVar == null);
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(n57Var);
                                getNotificationCenter().k(jq7.o0, Long.valueOf(D0), arrayList4);
                            }
                        } else {
                            rsbVar2 = rsbVar3;
                            bmfVar5 = bmfVar4;
                        }
                        z12 = z5;
                        ArrayList arrayList32 = new ArrayList();
                        arrayList32.add(a9cVar);
                        getMessagesStorage().o1(0, n57Var.r1 ? 1 : 0, 0L, arrayList32, false);
                        t5f t5fVar2 = getMessagesController().m4;
                        z5 = z12;
                        str3 = str7;
                        xvbVar = (xvb) t5fVar2.e.f(t5f.q(a9cVar.id, -a9cVar.dialog_id));
                        if (xvbVar != null) {
                        }
                        n57Var.D = -1;
                        n57Var.b6();
                        if (c == 1) {
                        }
                        n57Var.Q(focVar == null);
                        ArrayList arrayList42 = new ArrayList();
                        arrayList42.add(n57Var);
                        getNotificationCenter().k(jq7.o0, Long.valueOf(D0), arrayList42);
                    } else {
                        rsbVar2 = rsbVar3;
                        str3 = str7;
                        bmfVar5 = bmfVar4;
                    }
                    if (hashMap2 != null) {
                        Object obj4 = obj2;
                        if (hashMap2.containsKey(obj4)) {
                            str4 = (String) hashMap2.get(obj4);
                            char c6 = '\b';
                            if ((c >= 1 || c > 3) && ((c < 5 || c > '\b') && c != '\n')) {
                                c3 = 11;
                                if (c != 11) {
                                    return;
                                }
                            } else {
                                c3 = 11;
                            }
                            if (c != c3) {
                                if (c != 1) {
                                    if (c == 2) {
                                        x1c x1cVar2 = new x1c();
                                        x1cVar2.spoiler = z2;
                                        if (hashMap2 == null || (str6 = (String) hashMap2.get("masks")) == null) {
                                            c4 = '\b';
                                        } else {
                                            SerializedData serializedData2 = new SerializedData(Utilities.w(str6));
                                            boolean z14 = false;
                                            int readInt32 = serializedData2.readInt32(false);
                                            int i2 = 0;
                                            while (true) {
                                                c4 = c6;
                                                if (i2 >= readInt32) {
                                                    break;
                                                }
                                                x1cVar2.stickers.add(hzb.a(serializedData2, serializedData2.readInt32(z14), z14));
                                                i2++;
                                                readInt32 = readInt32;
                                                c6 = c4;
                                                z14 = false;
                                            }
                                            x1cVar2.flags |= 1;
                                            serializedData2.cleanup();
                                        }
                                        if (tL_photo2.access_hash == 0) {
                                            x1cVar = x1cVar2;
                                            z7 = true;
                                        } else {
                                            ?? o1cVar = new o1c();
                                            h3c h3cVar = new h3c((byte) 0);
                                            o1cVar.id = h3cVar;
                                            h3cVar.id = tL_photo2.id;
                                            h3cVar.access_hash = tL_photo2.access_hash;
                                            byte[] bArr = tL_photo2.file_reference;
                                            h3cVar.file_reference = bArr;
                                            if (bArr == null) {
                                                h3cVar.file_reference = new byte[0];
                                            }
                                            o1cVar.spoiler = z2;
                                            x1cVar = o1cVar;
                                            z7 = false;
                                        }
                                        j = D0;
                                        k6a k6aVar2 = new k6a(this, j);
                                        k6aVar2.e = (byte) 0;
                                        k6aVar2.m = n57Var;
                                        k6aVar2.f = str4;
                                        k6aVar2.K = obj3;
                                        k6aVar2.t = x1cVar2;
                                        k6aVar2.p = z7;
                                        if (str3 != null && str3.length() > 0) {
                                            String str9 = str3;
                                            if (str9.startsWith("http")) {
                                                k6aVar2.l = str9;
                                                c1cVar3 = x1cVar;
                                                k6aVar = k6aVar2;
                                                hashMap3 = hashMap2;
                                            }
                                        }
                                        k6aVar2.g = tL_photo2.sizes.get(r10.size() - 1);
                                        k6aVar2.h = tL_photo2;
                                        c1cVar3 = x1cVar;
                                        k6aVar = k6aVar2;
                                        hashMap3 = hashMap2;
                                    } else {
                                        c4 = '\b';
                                        j = D0;
                                        if (c == 3) {
                                            w1c w1cVar2 = new w1c();
                                            w1cVar2.spoiler = z2;
                                            if (hashMap2 != null && (str5 = (String) hashMap2.get("masks")) != null) {
                                                SerializedData serializedData3 = new SerializedData(Utilities.w(str5));
                                                boolean z15 = false;
                                                int readInt322 = serializedData3.readInt32(false);
                                                int i3 = 0;
                                                while (i3 < readInt322) {
                                                    w1cVar2.stickers.add(hzb.a(serializedData3, serializedData3.readInt32(z15), z15));
                                                    i3++;
                                                    readInt322 = readInt322;
                                                    z15 = false;
                                                }
                                                w1cVar2.flags |= 1;
                                                serializedData3.cleanup();
                                            }
                                            rsb rsbVar4 = rsbVar2;
                                            w1cVar2.mime_type = rsbVar4.mime_type;
                                            w1cVar2.attributes = rsbVar4.attributes;
                                            if (n57Var.E3()) {
                                                bmfVar6 = bmfVar5;
                                            } else {
                                                if (bmfVar5 != null) {
                                                    bmfVar6 = bmfVar5;
                                                } else {
                                                    bmfVar6 = bmfVar5;
                                                }
                                                w1cVar2.nosound_video = true;
                                                boolean z16 = i21.a;
                                                xc4.b("nosound_video = true");
                                            }
                                            hashMap3 = hashMap2;
                                            if (rsbVar4.access_hash == 0) {
                                                w1cVar = w1cVar2;
                                                z8 = true;
                                            } else {
                                                ?? f1cVar = new f1c();
                                                izb izbVar = new izb((byte) 0);
                                                f1cVar.id = izbVar;
                                                izbVar.id = rsbVar4.id;
                                                izbVar.access_hash = rsbVar4.access_hash;
                                                byte[] bArr2 = rsbVar4.file_reference;
                                                izbVar.file_reference = bArr2;
                                                if (bArr2 == null) {
                                                    izbVar.file_reference = new byte[0];
                                                }
                                                f1cVar.spoiler = z2;
                                                w1cVar = f1cVar;
                                                z8 = false;
                                            }
                                            k6aVar = new k6a(this, j);
                                            k6aVar.e = (byte) 1;
                                            k6aVar.m = n57Var;
                                            k6aVar.f = str4;
                                            k6aVar.K = obj3;
                                            k6aVar.t = w1cVar2;
                                            if (!rsbVar4.thumbs.isEmpty()) {
                                                qnc qncVar2 = rsbVar4.thumbs.get(0);
                                                if (!(qncVar2 instanceof znc)) {
                                                    k6aVar.g = qncVar2;
                                                    k6aVar.h = rsbVar4;
                                                }
                                            }
                                            k6aVar.o = bmfVar6;
                                            if (qncVar instanceof ro5) {
                                                w1cVar2.video_cover = ((ro5) qncVar).b;
                                            } else if (qncVar != null && !(qncVar instanceof znc)) {
                                                k6aVar.i = qncVar;
                                                z9 = true;
                                                k6aVar.p = z8;
                                                k6aVar.q = z9;
                                                z7 = z8;
                                                z10 = z9;
                                                c1cVar4 = w1cVar;
                                                z11 = c1cVar4 instanceof h1c;
                                                c1c c1cVar6 = c1cVar4;
                                                if (z11) {
                                                    int i4 = n57Var.D;
                                                    if (i4 != 0) {
                                                        c1cVar6 = c1cVar4;
                                                    }
                                                    c1cVar6 = null;
                                                }
                                                if (focVar == null) {
                                                    tLMethod = new p7e();
                                                    focVar.input_media = c1cVar6;
                                                    tLMethod.answer = focVar;
                                                    tLMethod.msg_id = n57Var.j1();
                                                    tLMethod.peer = getMessagesController().n1(j);
                                                    if (k6aVar != null) {
                                                        k6aVar.c = tLMethod;
                                                    }
                                                } else {
                                                    if (n57Var.p3()) {
                                                        TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
                                                        tL_editMessage.id = n57.T(n57Var.j1());
                                                        tL_editMessage.receiver_id = new i6c();
                                                        tL_editMessage.welcome = true;
                                                        d9eVar = tL_editMessage;
                                                    } else {
                                                        d9e d9eVar2 = new d9e();
                                                        d9eVar2.id = n57Var.j1();
                                                        d9eVar = d9eVar2;
                                                    }
                                                    tLMethod = d9eVar;
                                                    tLMethod.peer = getMessagesController().n1(j);
                                                    a9c a9cVar3 = n57Var.k;
                                                    tLMethod.invert_media = a9cVar3.invert_media;
                                                    if (c1cVar6 != null) {
                                                        tLMethod.media = c1cVar6;
                                                    } else if (!n57Var.A1) {
                                                        tLMethod.no_webpage = true;
                                                    }
                                                    if (n57Var.r1) {
                                                        tLMethod.schedule_date = a9cVar3.date;
                                                        int i5 = tLMethod.flags;
                                                        tLMethod.flags = 32768 | i5;
                                                        int i6 = a9cVar3.schedule_repeat_period;
                                                        if (i6 != 0) {
                                                            tLMethod.schedule_repeat_period = i6;
                                                            tLMethod.flags = i5 | 294912;
                                                        }
                                                    }
                                                    if ((a9cVar3.flags & TLObject.FLAG_30) != 0) {
                                                        tLMethod.quick_reply_shortcut_id = a9cVar3.quick_reply_shortcut_id;
                                                        tLMethod.flags |= 131072;
                                                    }
                                                    CharSequence charSequence3 = n57Var.y1;
                                                    if (charSequence3 != null) {
                                                        tLMethod.message = charSequence3.toString();
                                                        tLMethod.no_webpage = !n57Var.A1;
                                                        ArrayList<wcc> arrayList5 = n57Var.z1;
                                                        if (arrayList5 != null) {
                                                            tLMethod.entities = arrayList5;
                                                            tLMethod.flags |= 8;
                                                        } else {
                                                            ArrayList<wcc> Z2 = getMediaDataController().Z(new CharSequence[]{n57Var.y1}, z5, true);
                                                            if (Z2 != null && !Z2.isEmpty()) {
                                                                tLMethod.entities = Z2;
                                                                tLMethod.flags |= 8;
                                                            }
                                                        }
                                                        n57Var.y1 = null;
                                                        n57Var.z1 = null;
                                                    }
                                                    if (k6aVar != null) {
                                                        k6aVar.c = tLMethod;
                                                    }
                                                }
                                                if (c != 1 || c == 11) {
                                                    M(tLMethod, n57Var, null, k6aVar, obj3, hashMap3, n57Var.r1);
                                                    return;
                                                }
                                                if (c == 2) {
                                                    if (z7 || z10) {
                                                        K(k6aVar);
                                                        return;
                                                    } else {
                                                        N(tLMethod, n57Var, str4, null, true, k6aVar, obj3, hashMap3, n57Var.r1);
                                                        return;
                                                    }
                                                }
                                                HashMap hashMap5 = hashMap3;
                                                if (c == 3) {
                                                    if (z7 || z10) {
                                                        K(k6aVar);
                                                        return;
                                                    } else {
                                                        M(tLMethod, n57Var, str4, k6aVar, obj3, hashMap5, n57Var.r1);
                                                        return;
                                                    }
                                                }
                                                if (c == 6) {
                                                    M(tLMethod, n57Var, str4, k6aVar, obj3, hashMap5, n57Var.r1);
                                                    return;
                                                }
                                                if (c == 7) {
                                                    if (z7 || z10) {
                                                        K(k6aVar);
                                                        return;
                                                    } else {
                                                        M(tLMethod, n57Var, str4, k6aVar, obj3, hashMap5, n57Var.r1);
                                                        return;
                                                    }
                                                }
                                                if (c != c4) {
                                                    if (c == '\n') {
                                                        M(tLMethod, n57Var, str4, k6aVar, obj3, hashMap5, n57Var.r1);
                                                        return;
                                                    }
                                                    return;
                                                } else if (z7 || z10) {
                                                    K(k6aVar);
                                                    return;
                                                } else {
                                                    M(tLMethod, n57Var, str4, k6aVar, obj3, hashMap5, n57Var.r1);
                                                    return;
                                                }
                                            }
                                            z9 = false;
                                            k6aVar.p = z8;
                                            k6aVar.q = z9;
                                            z7 = z8;
                                            z10 = z9;
                                            c1cVar4 = w1cVar;
                                            z11 = c1cVar4 instanceof h1c;
                                            c1c c1cVar62 = c1cVar4;
                                            if (z11) {
                                            }
                                            if (focVar == null) {
                                            }
                                            if (c != 1) {
                                            }
                                            M(tLMethod, n57Var, null, k6aVar, obj3, hashMap3, n57Var.r1);
                                            return;
                                        }
                                        bmf bmfVar7 = bmfVar5;
                                        rsb rsbVar5 = rsbVar2;
                                        hashMap3 = hashMap2;
                                        if (c == 7) {
                                            c1c w1cVar3 = new w1c();
                                            w1cVar3.mime_type = rsbVar5.mime_type;
                                            w1cVar3.attributes = rsbVar5.attributes;
                                            w1cVar3.spoiler = z2;
                                            if (rsbVar5.access_hash == 0) {
                                                c1cVar2 = w1cVar3;
                                                z6 = true;
                                            } else {
                                                f1c f1cVar2 = new f1c();
                                                izb izbVar2 = new izb((byte) 0);
                                                f1cVar2.id = izbVar2;
                                                izbVar2.id = rsbVar5.id;
                                                izbVar2.access_hash = rsbVar5.access_hash;
                                                byte[] bArr3 = rsbVar5.file_reference;
                                                izbVar2.file_reference = bArr3;
                                                if (bArr3 == null) {
                                                    izbVar2.file_reference = new byte[0];
                                                }
                                                f1cVar2.spoiler = z2;
                                                z6 = false;
                                                c1cVar2 = f1cVar2;
                                            }
                                            k6aVar = new k6a(this, j);
                                            k6aVar.f = str4;
                                            k6aVar.e = (byte) 2;
                                            k6aVar.m = n57Var;
                                            if (!rsbVar5.thumbs.isEmpty() && (bmfVar7 == null || !bmfVar7.O)) {
                                                qnc qncVar3 = rsbVar5.thumbs.get(0);
                                                if (!(qncVar3 instanceof znc)) {
                                                    k6aVar.g = qncVar3;
                                                    k6aVar.h = rsbVar5;
                                                }
                                            }
                                            k6aVar.K = obj3;
                                            k6aVar.t = w1cVar3;
                                            k6aVar.p = z6;
                                            c1cVar3 = c1cVar2;
                                            z7 = z6;
                                        } else if (c == '\n') {
                                            fec s1 = n57.s1(n57Var.k);
                                            if (s1 instanceof efc) {
                                                v1c v1cVar = new v1c();
                                                v1cVar.todo = ((efc) s1).todo;
                                                c1cVar = v1cVar;
                                                z7 = false;
                                                z10 = false;
                                                k6aVar = null;
                                                c1cVar4 = c1cVar;
                                                z11 = c1cVar4 instanceof h1c;
                                                c1c c1cVar622 = c1cVar4;
                                                if (z11) {
                                                }
                                                if (focVar == null) {
                                                }
                                                if (c != 1) {
                                                }
                                                M(tLMethod, n57Var, null, k6aVar, obj3, hashMap3, n57Var.r1);
                                                return;
                                            }
                                        }
                                    }
                                    z10 = false;
                                    c1cVar4 = c1cVar3;
                                    z11 = c1cVar4 instanceof h1c;
                                    c1c c1cVar6222 = c1cVar4;
                                    if (z11) {
                                    }
                                    if (focVar == null) {
                                    }
                                    if (c != 1) {
                                    }
                                    M(tLMethod, n57Var, null, k6aVar, obj3, hashMap3, n57Var.r1);
                                    return;
                                }
                                fec fecVar8 = a9cVar.media;
                                if ((fecVar8 == null || (fecVar8 instanceof nec) || (fecVar8.webpage instanceof idd)) && !n57Var.A1) {
                                    c1cVar5 = new h1c();
                                } else if (fecVar8 == null || fecVar8.webpage == null) {
                                    c4 = '\b';
                                    hashMap3 = hashMap2;
                                    j = D0;
                                } else {
                                    z1c z1cVar = new z1c();
                                    fec fecVar9 = a9cVar.media;
                                    z1cVar.url = fecVar9.webpage.url;
                                    z1cVar.force_small_media = fecVar9.force_small_media;
                                    z1cVar.force_large_media = fecVar9.force_large_media;
                                    c1cVar5 = z1cVar;
                                }
                                c1cVar = null;
                                z7 = false;
                                z10 = false;
                                k6aVar = null;
                                c1cVar4 = c1cVar;
                                z11 = c1cVar4 instanceof h1c;
                                c1c c1cVar62222 = c1cVar4;
                                if (z11) {
                                }
                                if (focVar == null) {
                                }
                                if (c != 1) {
                                }
                                M(tLMethod, n57Var, null, k6aVar, obj3, hashMap3, n57Var.r1);
                                return;
                            }
                            c1cVar5 = focVar.input_media;
                            c4 = '\b';
                            hashMap3 = hashMap2;
                            j = D0;
                            c1cVar = c1cVar5;
                            z7 = false;
                            z10 = false;
                            k6aVar = null;
                            c1cVar4 = c1cVar;
                            z11 = c1cVar4 instanceof h1c;
                            c1c c1cVar622222 = c1cVar4;
                            if (z11) {
                            }
                            if (focVar == null) {
                            }
                            if (c != 1) {
                            }
                            M(tLMethod, n57Var, null, k6aVar, obj3, hashMap3, n57Var.r1);
                            return;
                        }
                    }
                    str4 = null;
                    char c62 = '\b';
                    if (c >= 1) {
                    }
                    c3 = 11;
                    if (c != 11) {
                    }
                }
            } else {
                z3 = true;
            }
            z4 = z3;
            if (z) {
            }
            str2 = a9cVar.attachPath;
            if (str2 == null) {
            }
            a9cVar.local_id = 0;
            i = n57Var.D;
            bmfVar3 = bmfVar2;
            if (i != 3) {
            }
            n57Var.y0 = true;
            bmfVar4 = n57Var.r0;
            if (bmfVar4 != null) {
            }
            bmfVar4 = bmfVar3;
            if (z) {
            }
            if (hashMap2 != null) {
            }
            str4 = null;
            char c622 = '\b';
            if (c >= 1) {
            }
            c3 = 11;
            if (c != 11) {
            }
        } catch (Exception e) {
            xc4.f(e);
            k0(n57Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(k6a k6aVar, boolean z) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2 = k6aVar.x;
        long j = k6aVar.a;
        if (arrayList2.isEmpty()) {
            k6aVar.c();
            return;
        }
        String str = "group_" + k6aVar.F;
        int i2 = 1;
        if (k6aVar.G != ((n57) b50.g(1, k6aVar.x)).j1()) {
            if (!z) {
                boolean z2 = i21.a;
                xc4.b("final message not added");
                return;
            } else {
                boolean z3 = i21.a;
                xc4.b("final message not added, add");
                d0(str, k6aVar);
                return;
            }
        }
        if (z) {
            this.a.remove(str);
            n57 n57Var = k6aVar.m;
            if (n57Var != null && n57.r5(n57Var.k)) {
                i2 = 9;
            } else if (!k6aVar.H) {
                n57 n57Var2 = k6aVar.m;
                if ((n57Var2 == null || !n57.o4(n57Var2.k)) && ((arrayList = k6aVar.x) == null || arrayList.isEmpty() || !n57.o4(((n57) k6aVar.x.get(0)).k))) {
                    i = 0;
                    if (!k6aVar.I || k6aVar.J) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((n57) k6aVar.x.get(0));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((a9c) k6aVar.z.get(0));
                        getMessagesStorage().p1(arrayList4, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, arrayList3);
                    } else {
                        getMessagesStorage().p1(k6aVar.z, false, true, false, 0, false, i, 0L);
                        getMessagesController().E5(i, j, k6aVar.x);
                    }
                    if (!k6aVar.H) {
                        getNotificationCenter().k(jq7.r, new Object[0]);
                    }
                    boolean z4 = i21.a;
                    xc4.b("add message");
                } else {
                    i2 = 5;
                }
            }
            i = i2;
            if (k6aVar.I) {
            }
            ArrayList arrayList32 = new ArrayList();
            arrayList32.add((n57) k6aVar.x.get(0));
            ArrayList arrayList42 = new ArrayList();
            arrayList42.add((a9c) k6aVar.z.get(0));
            getMessagesStorage().p1(arrayList42, false, true, false, 0, false, i, 0L);
            getMessagesController().E5(i, j, arrayList32);
            if (!k6aVar.H) {
            }
            boolean z42 = i21.a;
            xc4.b("add message");
        }
        TLMethod tLMethod = k6aVar.c;
        if (tLMethod instanceof efe) {
            efe efeVar = (efe) tLMethod;
            while (r4 < efeVar.multi_media.size()) {
                c1c c1cVar = efeVar.multi_media.get(r4).media;
                if ((c1cVar instanceof x1c) || (c1cVar instanceof w1c)) {
                    boolean z5 = i21.a;
                    xc4.b("multi media not ready");
                    return;
                }
                if ((c1cVar instanceof f1c) && r4 < k6aVar.x.size()) {
                    n57 n57Var3 = (n57) k6aVar.x.get(r4);
                    String str2 = n57Var3.k.attachPath;
                    if (str2 == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(sc4.B(4));
                        sb.append("/");
                        str2 = tm6.s(sb, n57Var3.I0().id, ".mp4");
                    }
                    if (k6aVar.E.containsKey(str2.concat("_ct")) && c1cVar.video_cover == null) {
                        boolean z6 = i21.a;
                        xc4.b("cover media not ready");
                        return;
                    }
                }
                r4++;
            }
            k6a x = x(k6aVar.G, j);
            if (x != null) {
                x.a(k6aVar.c, k6aVar.x, k6aVar.B, k6aVar.y, k6aVar, k6aVar.H);
                ArrayList arrayList5 = k6aVar.b;
                if (arrayList5 != null) {
                    x.b.addAll(arrayList5);
                }
                boolean z7 = i21.a;
                xc4.b("has maxDelayedMessage, delay");
                return;
            }
        } else {
            if (tLMethod instanceof cfe) {
                c1c c1cVar2 = ((cfe) tLMethod).media;
                if (c1cVar2 instanceof r1c) {
                    r1c r1cVar = (r1c) c1cVar2;
                    c1c c1cVar3 = r1cVar.attached_media;
                    if (!(c1cVar3 instanceof x1c) && !(c1cVar3 instanceof w1c)) {
                        c1c c1cVar4 = r1cVar.solution_media;
                        if (!(c1cVar4 instanceof x1c) && !(c1cVar4 instanceof w1c)) {
                            int size = r1cVar.poll.answers.size();
                            while (r4 < size) {
                                c1c c0 = i88.c0(r1cVar, r4);
                                r4 = ((c0 instanceof x1c) || (c0 instanceof w1c)) ? 0 : r4 + 1;
                            }
                            k6a x2 = x(k6aVar.G, j);
                            if (x2 != null) {
                                x2.a(k6aVar.c, k6aVar.x, k6aVar.B, k6aVar.y, k6aVar, k6aVar.H);
                                ArrayList arrayList6 = k6aVar.b;
                                if (arrayList6 != null) {
                                    x2.b.addAll(arrayList6);
                                }
                                boolean z8 = i21.a;
                                xc4.b("has maxDelayedMessage, delay");
                                return;
                            }
                        }
                    }
                    boolean z9 = i21.a;
                    xc4.b("multi media not ready");
                    return;
                }
                c1c c1cVar5 = ((cfe) tLMethod).media;
                if (c1cVar5 instanceof m1c) {
                    m1c m1cVar = (m1c) c1cVar5;
                    while (r4 < m1cVar.extended_media.size()) {
                        c1c c1cVar6 = m1cVar.extended_media.get(r4);
                        if ((c1cVar6 instanceof x1c) || (c1cVar6 instanceof w1c)) {
                            boolean z10 = i21.a;
                            xc4.b("multi media not ready");
                            return;
                        }
                        r4++;
                    }
                    k6a x3 = x(k6aVar.G, j);
                    if (x3 != null) {
                        x3.a(k6aVar.c, k6aVar.x, k6aVar.B, k6aVar.y, k6aVar, k6aVar.H);
                        ArrayList arrayList7 = k6aVar.b;
                        if (arrayList7 != null) {
                            x3.b.addAll(arrayList7);
                        }
                        boolean z11 = i21.a;
                        xc4.b("has maxDelayedMessage, delay");
                        return;
                    }
                }
            }
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) k6aVar.d;
            while (r4 < tL_messages_sendEncryptedMultiMedia.files.size()) {
                if (tL_messages_sendEncryptedMultiMedia.files.get(r4) instanceof lzb) {
                    return;
                } else {
                    r4++;
                }
            }
        }
        TLMethod tLMethod2 = k6aVar.c;
        if (tLMethod2 instanceof efe) {
            O((efe) tLMethod2, k6aVar.x, k6aVar.B, k6aVar.y, k6aVar, k6aVar.H);
        } else if (tLMethod2 instanceof cfe) {
            O((cfe) tLMethod2, k6aVar.x, k6aVar.B, k6aVar.y, k6aVar, k6aVar.H);
        } else {
            getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) k6aVar.d, k6aVar);
        }
        k6aVar.d();
    }

    public final void t(n57 n57Var, e eVar, int i, int i2) {
        d9e d9eVar;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (n57.q3(n57Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = n57.T(n57Var.j1());
            tL_editMessage.receiver_id = new i6c();
            tL_editMessage.welcome = true;
            d9eVar = tL_editMessage;
        } else {
            d9e d9eVar2 = new d9e();
            d9eVar2.id = n57Var.j1();
            d9eVar = d9eVar2;
        }
        d9eVar.peer = getMessagesController().n1(n57.E0(n57Var.k));
        a9c a9cVar = n57Var.k;
        if (a9cVar != null && (a9cVar.flags & TLObject.FLAG_30) != 0) {
            d9eVar.quick_reply_shortcut_id = a9cVar.quick_reply_shortcut_id;
            d9eVar.flags |= 131072;
        }
        if (i != 0) {
            d9eVar.schedule_date = i;
            int i3 = d9eVar.flags;
            d9eVar.flags = 32768 | i3;
            if (i2 != 0) {
                d9eVar.schedule_repeat_period = i2;
                d9eVar.flags = i3 | 294912;
            }
        }
        getConnectionsManager().sendRequest(d9eVar, new k58((Object) this, (Object) eVar, (Object) d9eVar, (byte) 13));
    }

    public final void t0(dsb dsbVar, String str, long j, n57 n57Var, n57 n57Var2, i0d i0dVar, bu1 bu1Var, j57 j57Var, boolean z, int i, int i2, boolean z2, Object obj, j4a j4aVar, long j2, long j3, s77 s77Var) {
        u0(dsbVar, str, j, null, null, n57Var, n57Var2, i0dVar, bu1Var, j57Var, z, i, i2, z2, obj, j4aVar, j2, j3, s77Var, false);
    }

    public final void u(n57 n57Var, prc prcVar, ArrayList arrayList, e eVar, boolean z) {
        d9e d9eVar;
        if (n57Var == null || prcVar == null || n57Var.k == null) {
            return;
        }
        if (n57Var.m3() && n57Var.k.reqId != 0) {
            getConnectionsManager().cancelRequest(n57Var.k.reqId, true);
            n57Var.k.reqId = 0;
        }
        if (n57.q3(n57Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = n57.T(n57Var.j1());
            tL_editMessage.receiver_id = new i6c();
            tL_editMessage.welcome = true;
            d9eVar = tL_editMessage;
        } else {
            d9e d9eVar2 = new d9e();
            d9eVar2.id = n57Var.j1();
            d9eVar = d9eVar2;
        }
        d9e d9eVar3 = d9eVar;
        d9eVar3.peer = getMessagesController().n1(n57.E0(n57Var.k));
        d9eVar3.rich_message = l0(prcVar, arrayList);
        int i = d9eVar3.flags;
        int i2 = 8388608 | i;
        d9eVar3.flags = i2;
        if (n57Var.r1) {
            d9eVar3.schedule_date = n57Var.k.date;
            i2 = 8421376 | i;
            d9eVar3.flags = i2;
        }
        a9c a9cVar = n57Var.k;
        if ((a9cVar.flags & TLObject.FLAG_30) != 0) {
            d9eVar3.quick_reply_shortcut_id = a9cVar.quick_reply_shortcut_id;
            d9eVar3.flags = i2 | 131072;
        }
        a9cVar.rich_message = prcVar;
        a9cVar.send_state = 3;
        int sendRequest = getConnectionsManager().sendRequest(d9eVar3, new uf2((Object) this, z, (Object) n57Var, (Object) d9eVar3, (Object) eVar, (byte) 4));
        a9c a9cVar2 = n57Var.k;
        if (a9cVar2 != null) {
            a9cVar2.reqId = sendRequest;
        }
        getNotificationCenter().k(jq7.o0, Long.valueOf(n57.E0(n57Var.k)), tm6.u(n57Var));
    }

    public final void u0(dsb dsbVar, String str, final long j, final CharSequence charSequence, final bmf bmfVar, final n57 n57Var, final n57 n57Var2, final i0d i0dVar, final bu1 bu1Var, final j57 j57Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final j4a j4aVar, final long j2, final long j3, final s77 s77Var, final boolean z3) {
        final dsb dsbVar2;
        qnc qncVar;
        byte[] bArr;
        if (dsbVar != null) {
            HashMap hashMap = null;
            byte b = 0;
            if (pth.B(j)) {
                if (getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))) == null) {
                    return;
                }
                dsbVar2 = new wsb();
                dsbVar2.id = dsbVar.id;
                dsbVar2.access_hash = dsbVar.access_hash;
                dsbVar2.date = dsbVar.date;
                dsbVar2.mime_type = dsbVar.mime_type;
                byte[] bArr2 = dsbVar.file_reference;
                dsbVar2.file_reference = bArr2;
                if (bArr2 == null) {
                    dsbVar2.file_reference = new byte[0];
                }
                dsbVar2.size = dsbVar.size;
                dsbVar2.dc_id = dsbVar.dc_id;
                dsbVar2.attributes = new ArrayList<>();
                for (int i3 = 0; i3 < dsbVar.attributes.size(); i3++) {
                    esb esbVar = dsbVar.attributes.get(i3);
                    if (esbVar instanceof psb) {
                        qsb qsbVar = new qsb(b);
                        qsbVar.flags = esbVar.flags;
                        qsbVar.round_message = esbVar.round_message;
                        qsbVar.supports_streaming = ((psb) esbVar).supports_streaming;
                        qsbVar.duration = esbVar.duration;
                        qsbVar.w = esbVar.w;
                        qsbVar.h = esbVar.h;
                        dsbVar2.attributes.add(qsbVar);
                    } else {
                        dsbVar2.attributes.add(esbVar);
                    }
                }
                if (dsbVar2.mime_type == null) {
                    dsbVar2.mime_type = "";
                }
                qnc y = sc4.y(dsbVar.thumbs, 10, false, null, false);
                if ((y instanceof unc) || (y instanceof wnc) || (y instanceof znc)) {
                    sc4.I(this.currentAccount);
                    File M2 = sc4.M(y, null, true, true);
                    if ((y instanceof znc) || M2.exists()) {
                        try {
                            if (y instanceof znc) {
                                qncVar = new znc();
                                bArr = y.bytes;
                            } else {
                                rnc rncVar = new rnc();
                                M2.length();
                                byte[] bArr3 = new byte[(int) M2.length()];
                                new RandomAccessFile(M2, "r").readFully(bArr3);
                                qncVar = rncVar;
                                bArr = bArr3;
                            }
                            TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                            TLRPC.FileLocation fileLocation = y.location;
                            tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                            tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                            tL_fileLocation_layer82.local_id = fileLocation.local_id;
                            tL_fileLocation_layer82.secret = fileLocation.secret;
                            qncVar.location = tL_fileLocation_layer82;
                            qncVar.size = y.size;
                            qncVar.w = y.w;
                            qncVar.h = y.h;
                            qncVar.type = y.type;
                            qncVar.bytes = bArr;
                            dsbVar2.thumbs.add(qncVar);
                            dsbVar2.flags |= 1;
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                }
                if (dsbVar2.thumbs.isEmpty()) {
                    vnc vncVar = new vnc();
                    vncVar.type = "s";
                    dsbVar2.thumbs.add(vncVar);
                }
            } else {
                dsbVar2 = dsbVar;
            }
            if (n57.F3(dsbVar2, false)) {
                M.b(new Runnable() { // from class: v5a
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final dsb dsbVar3 = dsbVar2;
                        String q = vo5.b(dsbVar3).q(null, null, false);
                        String str2 = "video/mp4".equals(dsbVar3.mime_type) ? ".mp4" : "video/x-matroska".equals(dsbVar3.mime_type) ? ".mkv" : "";
                        File file = new File(sc4.B(3), vd4.r(q, str2));
                        if (!file.exists()) {
                            file = new File(sc4.B(2), vd4.r(q, str2));
                        }
                        final u6a u6aVar = u6a.this;
                        u6a.v(u6aVar.getAccountInstance(), false, dsbVar3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {u6a.C(u6aVar.getAccountInstance(), sc4.y(dsbVar3.thumbs, jq7.q5, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final bmf bmfVar2 = bmfVar;
                        final n57 n57Var3 = n57Var;
                        final n57 n57Var4 = n57Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final j57 j57Var2 = j57Var;
                        final i0d i0dVar2 = i0dVar;
                        final bu1 bu1Var2 = bu1Var;
                        final j4a j4aVar2 = j4aVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final s77 s77Var2 = s77Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        pm.h3(new Runnable() { // from class: g6a
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        uo5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                rsb rsbVar = (rsb) dsbVar3;
                                long j7 = j4;
                                s6a b2 = s6a.b(rsbVar, pth.B(j7) ? null : bmfVar2, null, j7, n57Var3, n57Var4, null, null, null, null, z4, i4, i5, 0, obj2, j57Var2, false);
                                b2.H = i0dVar2;
                                b2.J = bu1Var2;
                                b2.K = j4aVar2;
                                b2.S = j5;
                                b2.T = j6;
                                b2.V = s77Var2;
                                CharSequence charSequence3 = charSequence2;
                                b2.b = charSequence3 != null ? charSequence3.toString() : null;
                                b2.L = z5;
                                u6a.this.q0(b2);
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
            s6a b2 = s6a.b((rsb) dsbVar2, null, null, j, n57Var, n57Var2, null, null, null, hashMap, z, i, i2, 0, obj, j57Var, z2);
            b2.H = i0dVar;
            b2.J = bu1Var;
            b2.K = j4aVar;
            b2.S = j2;
            b2.T = j3;
            b2.V = s77Var;
            b2.L = z3;
            q0(b2);
        }
    }

    public final int v0(n57 n57Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (n57Var != null) {
            String str = "poll_" + n57Var.I1();
            if (!this.r.containsKey(str)) {
                kfe kfeVar = new kfe();
                kfeVar.options = new ArrayList<>();
                kfeVar.msg_id = n57Var.j1();
                kfeVar.peer = getMessagesController().n1(n57.E0(n57Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        boc bocVar = (boc) arrayList.get(i);
                        if (bocVar != null) {
                            kfeVar.options.add(bocVar.option);
                            bArr[i] = bocVar.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(kfeVar, new cv0((Object) this, (Object) n57Var, (Object) str, (Object) runnable, (byte) 18));
            }
        }
        return 0;
    }

    public final k6a x(int i, long j) {
        int j1;
        Iterator it = this.a.entrySet().iterator();
        k6a k6aVar = null;
        int i2 = TLObject.FLAG_31;
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                k6a k6aVar2 = (k6a) arrayList.get(i3);
                byte b = k6aVar2.e;
                if ((b == 4 || b == 0) && k6aVar2.a == j) {
                    n57 n57Var = k6aVar2.m;
                    if (n57Var != null) {
                        j1 = n57Var.j1();
                    } else {
                        ArrayList arrayList2 = k6aVar2.x;
                        j1 = (arrayList2 == null || arrayList2.isEmpty()) ? 0 : ((n57) b50.g(1, k6aVar2.x)).j1();
                    }
                    if (j1 != 0 && j1 > i && k6aVar == null && i2 < j1) {
                        k6aVar = k6aVar2;
                        i2 = j1;
                    }
                }
            }
        }
        return k6aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0a7a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(n57 n57Var, a9c a9cVar, int i, List list, boolean z, int i2, HashMap hashMap) {
        List list2;
        String str;
        u6a u6aVar;
        n57 n57Var2;
        a9c a9cVar2;
        boolean z2;
        fec fecVar;
        aec aecVar;
        qnc qncVar;
        aec aecVar2;
        boolean z3;
        String str2;
        String str3;
        aec aecVar3;
        String str4;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        byte[] bArr;
        a9c a9cVar3;
        String str5;
        aec aecVar4;
        String str6;
        n57 n57Var3;
        TLRPC.Photo photo;
        boolean z4;
        TLRPC.Photo photo2;
        String str7;
        String str8;
        String str9;
        qnc qncVar2;
        TLRPC.Photo photo3;
        qnc qncVar3;
        int i3;
        boolean z5;
        TLRPC.Photo photo4;
        int i4;
        String str10;
        File file;
        bmf bmfVar;
        fec fecVar2;
        String str11;
        aec aecVar5;
        qnc qncVar4;
        int i5;
        a9c a9cVar4;
        int i6;
        int i7;
        String str12;
        File file2;
        aec aecVar6;
        aec aecVar7;
        qnc qncVar5;
        TLObject tLObject;
        boolean z6;
        qnc qncVar6;
        TLObject tLObject2;
        qnc qncVar7;
        dsb dsbVar;
        TLRPC.Photo photo5;
        qnc y;
        fec fecVar3;
        xcd xcdVar;
        dsb dsbVar2;
        fec fecVar4;
        xcd xcdVar2;
        TLRPC.Photo photo6;
        fec fecVar5;
        dsb dsbVar3;
        fec fecVar6;
        TLRPC.Photo photo7;
        aec aecVar8;
        fec fecVar7;
        String sb;
        u6a u6aVar2 = this;
        a9c a9cVar5 = a9cVar;
        a9c a9cVar6 = n57Var.k;
        if (list.isEmpty() || Math.max(0, i2) >= list.size()) {
            list2 = list;
            str = null;
        } else {
            list2 = list;
            str = (String) list2.get(Math.max(0, i2));
        }
        fec fecVar8 = a9cVar5 == null ? null : a9cVar5.media;
        fec fecVar9 = a9cVar6 == null ? null : a9cVar6.media;
        fec fecVar10 = a9cVar6.media;
        if (fecVar10 != null) {
            if (fecVar10.storyItem != null) {
                a9cVar5.media = fecVar10;
            } else if (!(fecVar10 instanceof kfc)) {
                if (n57Var.Q3()) {
                    fec fecVar11 = a9cVar5.media;
                    if (fecVar11 instanceof qec) {
                        a9cVar6.media.period = fecVar11.period;
                    }
                }
                boolean h3 = n57Var.h3();
                fec fecVar12 = a9cVar6.media;
                if (h3) {
                    iec iecVar = (iec) fecVar12;
                    iec iecVar2 = (iec) a9cVar5.media;
                    iecVar.value = iecVar2.value;
                    iecVar.flags = iecVar2.flags;
                    iecVar.game_outcome = iecVar2.game_outcome;
                    nva.v(u6aVar2.currentAccount, true).L();
                } else {
                    TLRPC.Photo photo8 = fecVar12.photo;
                    if (photo8 != null) {
                        qncVar5 = sc4.y(photo8.sizes, 40, false, null, false);
                        y = (a9cVar5 == null || (fecVar6 = a9cVar5.media) == null || (photo7 = fecVar6.photo) == null) ? qncVar5 : sc4.y(photo7.sizes, 40, false, null, false);
                        tLObject = a9cVar6.media.photo;
                    } else {
                        dsb dsbVar4 = fecVar12.document;
                        if (dsbVar4 != null) {
                            qncVar5 = sc4.y(dsbVar4.thumbs, 40, false, null, false);
                            y = (a9cVar5 == null || (fecVar5 = a9cVar5.media) == null || (dsbVar3 = fecVar5.document) == null) ? qncVar5 : sc4.y(dsbVar3.thumbs, 40, false, null, false);
                            tLObject = a9cVar6.media.document;
                        } else {
                            xcd xcdVar3 = fecVar12.webpage;
                            if (xcdVar3 != null) {
                                TLRPC.Photo photo9 = xcdVar3.photo;
                                if (photo9 != null) {
                                    qncVar5 = sc4.y(photo9.sizes, 40, false, null, false);
                                    y = (a9cVar5 == null || (fecVar4 = a9cVar5.media) == null || (xcdVar2 = fecVar4.webpage) == null || (photo6 = xcdVar2.photo) == null) ? qncVar5 : sc4.y(photo6.sizes, 40, false, null, false);
                                    tLObject = a9cVar6.media.webpage.photo;
                                } else {
                                    dsb dsbVar5 = xcdVar3.document;
                                    if (dsbVar5 != null) {
                                        qncVar5 = sc4.y(dsbVar5.thumbs, 40, false, null, false);
                                        y = (a9cVar5 == null || (fecVar3 = a9cVar5.media) == null || (xcdVar = fecVar3.webpage) == null || (dsbVar2 = xcdVar.document) == null) ? qncVar5 : sc4.y(dsbVar2.thumbs, 40, false, null, false);
                                        tLObject = a9cVar6.media.webpage.document;
                                    }
                                }
                            } else if ((fecVar12 instanceof yec) && (fecVar8 instanceof yec)) {
                                yec yecVar = (yec) fecVar12;
                                yec yecVar2 = (yec) fecVar8;
                                if (yecVar.extended_media.isEmpty() || yecVar2.extended_media.isEmpty()) {
                                    return;
                                }
                                if (i2 == -1) {
                                    int i8 = 0;
                                    while (i8 < yecVar.extended_media.size()) {
                                        u6aVar2.y0(n57Var, a9cVar5, i, list2, z, i8, a9cVar5.params);
                                        i8++;
                                        u6aVar2 = u6aVar2;
                                        list2 = list;
                                    }
                                    return;
                                }
                                u6aVar = u6aVar2;
                                n57Var2 = n57Var;
                                z2 = z;
                                boolean z7 = yecVar2.extended_media.size() > 1;
                                if (i2 < 0 || i2 >= yecVar2.extended_media.size()) {
                                    return;
                                }
                                zdc zdcVar = yecVar2.extended_media.get(i2);
                                if (zdcVar instanceof aec) {
                                    aec aecVar9 = (aec) zdcVar;
                                    aecVar6 = aecVar9;
                                    fecVar8 = aecVar9.media;
                                } else {
                                    aecVar6 = null;
                                }
                                zdc zdcVar2 = yecVar.extended_media.get(i2);
                                if (zdcVar2 instanceof aec) {
                                    aec aecVar10 = (aec) zdcVar2;
                                    fecVar9 = aecVar10.media;
                                    TLRPC.Photo photo10 = fecVar9.photo;
                                    if (photo10 != null) {
                                        z6 = z7;
                                        qnc y2 = sc4.y(photo10.sizes, 40, false, null, false);
                                        qncVar = (fecVar8 == null || (photo5 = fecVar8.photo) == null) ? y2 : sc4.y(photo5.sizes, 40, false, null, false);
                                        tLObject2 = fecVar9.photo;
                                        qncVar6 = y2;
                                    } else {
                                        z6 = z7;
                                        dsb dsbVar6 = fecVar9.document;
                                        if (dsbVar6 != null) {
                                            qnc y3 = sc4.y(dsbVar6.thumbs, 40, false, null, false);
                                            if (fecVar8 == null || (dsbVar = fecVar8.document) == null) {
                                                qncVar7 = y3;
                                                qncVar = qncVar7;
                                            } else {
                                                qncVar7 = y3;
                                                qncVar = sc4.y(dsbVar.thumbs, 40, false, null, false);
                                            }
                                            tLObject2 = fecVar9.document;
                                            qncVar6 = qncVar7;
                                        } else {
                                            qncVar6 = null;
                                            qncVar = null;
                                            tLObject2 = null;
                                        }
                                    }
                                    qncVar5 = qncVar6;
                                    aecVar7 = aecVar10;
                                    TLObject tLObject3 = tLObject2;
                                    aecVar2 = aecVar6;
                                    tLObject = tLObject3;
                                    z3 = z6;
                                } else {
                                    z3 = z7;
                                    aecVar2 = aecVar6;
                                    aecVar7 = null;
                                    qncVar5 = null;
                                    tLObject = null;
                                    qncVar = null;
                                }
                                if ((qncVar instanceof znc) || !(qncVar5 instanceof znc)) {
                                    aecVar8 = aecVar7;
                                    fecVar7 = fecVar8;
                                    a9cVar2 = a9cVar6;
                                } else {
                                    StringBuilder sb2 = new StringBuilder("stripped");
                                    aecVar8 = aecVar7;
                                    sb2.append(ud4.o(n57Var2));
                                    String sb3 = sb2.toString();
                                    if (a9cVar5 != null) {
                                        sb = "stripped" + ud4.o(a9cVar5);
                                        fecVar7 = fecVar8;
                                        a9cVar2 = a9cVar6;
                                    } else {
                                        StringBuilder m = dja.m(i, "strippedmessage", "_");
                                        fecVar7 = fecVar8;
                                        a9cVar2 = a9cVar6;
                                        m.append(n57.w0(n57Var2.k));
                                        m.append("_");
                                        m.append(n57Var2.r1);
                                        sb = m.toString();
                                    }
                                    uo5.z().O(sb3, sb, vo5.f(qncVar, tLObject), z2);
                                }
                                aecVar = aecVar8;
                                fecVar = fecVar7;
                            }
                        }
                    }
                    z3 = false;
                    qncVar = y;
                    aecVar2 = null;
                    u6aVar = u6aVar2;
                    n57Var2 = n57Var;
                    aecVar7 = null;
                    z2 = z;
                    if (qncVar instanceof znc) {
                    }
                    aecVar8 = aecVar7;
                    fecVar7 = fecVar8;
                    a9cVar2 = a9cVar6;
                    aecVar = aecVar8;
                    fecVar = fecVar7;
                }
            } else if (fecVar8 instanceof kfc) {
                a9cVar6.media = fecVar8;
            }
            u6aVar = u6aVar2;
            n57Var2 = n57Var;
            z2 = z;
            aecVar7 = null;
            qncVar5 = null;
            tLObject = null;
            qncVar = null;
            aecVar2 = null;
            z3 = false;
            if (qncVar instanceof znc) {
            }
            aecVar8 = aecVar7;
            fecVar7 = fecVar8;
            a9cVar2 = a9cVar6;
            aecVar = aecVar8;
            fecVar = fecVar7;
        } else {
            u6aVar = u6aVar2;
            n57Var2 = n57Var;
            a9cVar2 = a9cVar6;
            z2 = z;
            fecVar = fecVar8;
            aecVar = null;
            qncVar = null;
            aecVar2 = null;
            z3 = false;
        }
        if (a9cVar5 == null) {
            return;
        }
        String str13 = "s";
        if (fecVar instanceof zec) {
            aec aecVar11 = aecVar2;
            if (fecVar.photo != null && (fecVar9 instanceof zec) && fecVar9.photo != null) {
                if (fecVar.ttl_seconds != 0 || n57Var2.r1 || n57.q3(a9cVar5)) {
                    str11 = "";
                    aecVar5 = aecVar;
                    qncVar4 = qncVar;
                } else {
                    boolean z8 = n57Var2.v1;
                    int i9 = fecVar.document != null ? z8 ? 8 : 2 : z8 ? 6 : 0;
                    str11 = "";
                    hg7 messagesStorage = u6aVar.getMessagesStorage();
                    aecVar5 = aecVar;
                    TLRPC.Photo photo11 = fecVar.photo;
                    StringBuilder sb4 = new StringBuilder("sent_");
                    qncVar4 = qncVar;
                    sb4.append(a9cVar5.peer_id.channel_id);
                    sb4.append("_");
                    sb4.append(a9cVar5.id);
                    sb4.append("_");
                    sb4.append(pth.n(a9cVar5.peer_id));
                    sb4.append("_1_");
                    sb4.append(n57.u1(fecVar9));
                    messagesStorage.r1(str, photo11, i9, sb4.toString());
                }
                if (fecVar9.photo.sizes.size() == 1 && (fecVar9.photo.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    fecVar9.photo.sizes = fecVar.photo.sizes;
                } else {
                    int i10 = 0;
                    while (i10 < fecVar9.photo.sizes.size()) {
                        qnc qncVar8 = fecVar9.photo.sizes.get(i10);
                        if (qncVar8 == null || qncVar8.location == null || qncVar8.type == null) {
                            i5 = i10;
                            a9cVar4 = a9cVar5;
                        } else {
                            int i11 = 0;
                            while (i11 < fecVar.photo.sizes.size()) {
                                qnc qncVar9 = fecVar.photo.sizes.get(i11);
                                if (qncVar9 == null || qncVar9.location == null || (qncVar9 instanceof vnc) || (str12 = qncVar9.type) == null) {
                                    i7 = i10;
                                } else {
                                    int i12 = i10;
                                    if ((qncVar8.location.volume_id == -2147483648L && str12.equals(qncVar8.type)) || (qncVar9.w == qncVar8.w && qncVar9.h == qncVar8.h)) {
                                        String str14 = qncVar8.location.volume_id + "_" + qncVar8.location.local_id;
                                        String str15 = qncVar9.location.volume_id + "_" + qncVar9.location.local_id;
                                        if (str14.equals(str15)) {
                                            i6 = i12;
                                        } else {
                                            File file3 = new File(sc4.B(4), str14.concat(".jpg"));
                                            if (fecVar.ttl_seconds != 0 || ((fecVar.photo.sizes.size() != 1 && qncVar9.w <= 90 && qncVar9.h <= 90) || z3)) {
                                                i6 = i12;
                                                file2 = new File(sc4.B(4), str15.concat(".jpg"));
                                            } else {
                                                sc4.I(u6aVar.currentAccount);
                                                file2 = sc4.L(qncVar9);
                                                i6 = i12;
                                            }
                                            file3.renameTo(file2);
                                            uo5.z().O(str14, str15, vo5.h(qncVar9, fecVar.photo), z2);
                                            qncVar8.location = qncVar9.location;
                                            qncVar8.size = qncVar9.size;
                                        }
                                        a9cVar4 = a9cVar;
                                        i5 = i6;
                                    } else {
                                        i7 = i12;
                                    }
                                }
                                i11++;
                                i10 = i7;
                            }
                            i6 = i10;
                            String str16 = qncVar8.location.volume_id + "_" + qncVar8.location.local_id;
                            new File(sc4.B(4), str16.concat(".jpg")).delete();
                            if ("s".equals(qncVar8.type) && qncVar4 != null) {
                                i5 = i6;
                                qnc qncVar10 = qncVar4;
                                fecVar9.photo.sizes.set(i5, qncVar10);
                                vo5 h = vo5.h(qncVar10, fecVar.photo);
                                a9cVar4 = a9cVar;
                                uo5.z().O(str16, h.q(a9cVar4, null, false), h, z2);
                            }
                            a9cVar4 = a9cVar;
                            i5 = i6;
                        }
                        i10 = i5 + 1;
                        a9cVar5 = a9cVar4;
                    }
                }
                a9c a9cVar7 = a9cVar5;
                if (!n57Var2.R3()) {
                    a9c a9cVar8 = a9cVar2;
                    aec aecVar12 = aecVar5;
                    if (!z3) {
                        a9cVar8.message = a9cVar7.message;
                        a9cVar7.attachPath = a9cVar8.attachPath;
                    } else if (aecVar12 != null && aecVar11 != null) {
                        aecVar12.attachPath = aecVar11.attachPath;
                    }
                    TLRPC.Photo photo12 = fecVar9.photo;
                    TLRPC.Photo photo13 = fecVar.photo;
                    photo12.id = photo13.id;
                    photo12.dc_id = photo13.dc_id;
                    photo12.access_hash = photo13.access_hash;
                    return;
                }
                String str17 = n57Var2.k.attachPath;
                String str18 = hashMap != null ? (String) Map.-EL.getOrDefault(hashMap, "imagePath", null) : null;
                TLRPC.Photo photo14 = fecVar9.photo;
                TLRPC.Photo photo15 = fecVar.photo;
                photo14.id = photo15.id;
                photo14.dc_id = photo15.dc_id;
                photo14.access_hash = photo15.access_hash;
                if (str18 != null && str18.startsWith(sc4.B(4).getAbsolutePath())) {
                    File file4 = new File(str18);
                    sc4.I(u6aVar.currentAccount);
                    if (file4.renameTo(sc4.M(fecVar.photo, null, fecVar.ttl_seconds != 0, true))) {
                        n57Var2.z0 = n57Var2.y0;
                        n57Var2.y0 = false;
                    }
                }
                dsb dsbVar7 = a9cVar7.media.document;
                if (dsbVar7 != null) {
                    fec fecVar13 = n57Var2.k.media;
                    fecVar13.flags |= 16;
                    fecVar13.document = dsbVar7;
                }
                if (str17 == null || !str17.startsWith(sc4.B(4).getAbsolutePath())) {
                    a9c a9cVar9 = a9cVar2;
                    aec aecVar13 = aecVar5;
                    if (aecVar13 != null) {
                        aecVar13.attachPath = str17;
                        return;
                    } else {
                        a9cVar7.attachPath = str17;
                        a9cVar7.message = a9cVar9.message;
                        return;
                    }
                }
                File file5 = new File(str17);
                sc4.I(u6aVar.currentAccount);
                File M2 = sc4.M(fecVar.document, null, fecVar.ttl_seconds != 0, true);
                if (file5.renameTo(M2)) {
                    a9c a9cVar10 = a9cVar2;
                    aec aecVar14 = aecVar5;
                    n57Var2.z0 = n57Var2.y0;
                    n57Var2.y0 = false;
                    String str19 = str11;
                    if (aecVar14 != null) {
                        aecVar14.attachPath = str19;
                        return;
                    } else {
                        a9cVar10.attachPath = str19;
                        return;
                    }
                }
                aec aecVar15 = aecVar5;
                if (file5.exists()) {
                    if (aecVar5 != null) {
                        aecVar15.attachPath = str17;
                    } else {
                        a9cVar7.attachPath = str17;
                    }
                } else if (aecVar15 == null) {
                    n57Var2.y0 = false;
                }
                if (aecVar15 == null) {
                    n57Var2.z0 = M2.exists();
                }
                a9cVar7.message = a9cVar2.message;
                return;
            }
        }
        aec aecVar16 = aecVar;
        a9c a9cVar11 = a9cVar2;
        if (!(fecVar instanceof kec) || fecVar.document == null || !(fecVar9 instanceof kec) || fecVar9.document == null) {
            fec fecVar14 = a9cVar5.media;
            if ((fecVar14 instanceof gec) && (a9cVar11.media instanceof gec)) {
                a9cVar11.media = fecVar14;
                return;
            }
            if (fecVar14 instanceof ifc) {
                a9cVar11.media = fecVar14;
                return;
            }
            if (fecVar14 instanceof pec) {
                dwb dwbVar = fecVar14.geo;
                dwb dwbVar2 = a9cVar11.media.geo;
                dwbVar.lat = dwbVar2.lat;
                dwbVar._long = dwbVar2._long;
                return;
            }
            if (!(fecVar14 instanceof oec) && !(fecVar14 instanceof wec)) {
                if (fecVar14 instanceof bfc) {
                    a9cVar11.media = fecVar14;
                    return;
                }
                return;
            }
            a9cVar11.media = fecVar14;
            if (!TextUtils.isEmpty(a9cVar5.message)) {
                a9cVar11.entities = a9cVar5.entities;
                a9cVar11.message = a9cVar5.message;
            }
            rqc rqcVar = a9cVar5.reply_markup;
            if (rqcVar != null) {
                a9cVar11.reply_markup = rqcVar;
                a9cVar11.flags |= 64;
                return;
            }
            return;
        }
        if (fecVar.ttl_seconds == 0 && ((bmfVar = n57Var2.r0) == null || (bmfVar.H == null && TextUtils.isEmpty(bmfVar.C) && n57Var2.r0.I == null))) {
            boolean Z4 = n57.Z4(a9cVar5);
            if (Z4 || n57.H3(a9cVar5)) {
                str2 = "";
                if (n57.F3(fecVar.document, false) == n57.F3(fecVar9.document, false)) {
                    if (n57Var2.r1 || n57.q3(a9cVar5)) {
                        str3 = ".jpg";
                        fecVar2 = fecVar;
                        aecVar3 = aecVar16;
                    } else {
                        n57 n57Var4 = new n57(u6aVar.currentAccount, a9cVar5, false, false);
                        hg7 messagesStorage2 = u6aVar.getMessagesStorage();
                        dsb dsbVar8 = fecVar.document;
                        aecVar3 = aecVar16;
                        StringBuilder sb5 = new StringBuilder("sent_");
                        str3 = ".jpg";
                        fecVar2 = fecVar;
                        sb5.append(a9cVar5.peer_id.channel_id);
                        sb5.append("_");
                        sb5.append(a9cVar5.id);
                        sb5.append("_");
                        sb5.append(pth.n(a9cVar5.peer_id));
                        sb5.append("_");
                        sb5.append(n57Var4.D);
                        sb5.append("_");
                        sb5.append(n57Var4.a2());
                        messagesStorage2.r1(str, dsbVar8, 2, sb5.toString());
                    }
                    if (Z4) {
                        a9cVar5.attachPath = a9cVar11.attachPath;
                    }
                    fecVar = fecVar2;
                }
            } else {
                str2 = "";
            }
            str3 = ".jpg";
            fecVar2 = fecVar;
            aecVar3 = aecVar16;
            if (!n57.f5(a9cVar5) && !n57.w4(a9cVar5) && !n57Var2.r1 && !n57.q3(a9cVar5)) {
                n57 n57Var5 = new n57(u6aVar.currentAccount, a9cVar5, false, false);
                fecVar = fecVar2;
                u6aVar.getMessagesStorage().r1(str, fecVar.document, 1, "sent_" + a9cVar5.peer_id.channel_id + "_" + a9cVar5.id + "_" + pth.n(a9cVar5.peer_id) + "_" + n57Var5.D + "_" + n57Var5.a2());
            }
            fecVar = fecVar2;
        } else {
            str2 = "";
            str3 = ".jpg";
            aecVar3 = aecVar16;
        }
        TLRPC.Photo photo16 = fecVar9.video_cover;
        if (photo16 == null || (photo = fecVar.video_cover) == null) {
            boolean z9 = z2;
            str4 = str;
            String str20 = str3;
            qnc y4 = sc4.y(fecVar9.document.thumbs, jq7.q5, false, null, false);
            qnc y5 = sc4.y(fecVar.document.thumbs, jq7.q5, false, null, false);
            if (y4 != null && (fileLocation2 = y4.location) != null && fileLocation2.volume_id == -2147483648L && y5 != null && y5.location != null && !(y5 instanceof vnc) && !(y4 instanceof vnc)) {
                String str21 = y4.location.volume_id + "_" + y4.location.local_id;
                String str22 = y5.location.volume_id + "_" + y5.location.local_id;
                if (!str21.equals(str22)) {
                    new File(sc4.B(4), str21.concat(str20)).renameTo(new File(sc4.B(4), str22.concat(str20)));
                    uo5.z().O(str21, str22, vo5.c(y5, fecVar.document), z9);
                    y4.location = y5.location;
                    y4.size = y5.size;
                }
            } else if (y5 != null && y4 != null && n57.J4(a9cVar5) && (fileLocation = y4.location) != null) {
                y5.location = fileLocation;
            } else if (y4 == null || (y4.location instanceof TLRPC.TL_fileLocationUnavailable) || (y4 instanceof vnc)) {
                fecVar9.document.thumbs = fecVar.document.thumbs;
            }
        } else {
            sc4.y(photo16.sizes, 40, false, null, false);
            qnc y6 = sc4.y(photo.sizes, 40, false, null, false);
            if (photo16.sizes.size() == 1 && (photo16.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                photo16.sizes = photo.sizes;
            } else {
                int i13 = 0;
                while (i13 < photo16.sizes.size()) {
                    qnc qncVar11 = photo16.sizes.get(i13);
                    if (qncVar11 == null || qncVar11.location == null || qncVar11.type == null) {
                        z4 = z2;
                        photo2 = photo16;
                        str7 = str13;
                        str8 = str;
                        str9 = str3;
                        qncVar2 = y6;
                    } else {
                        str8 = str;
                        int i14 = 0;
                        while (i14 < photo.sizes.size()) {
                            qnc qncVar12 = photo.sizes.get(i14);
                            if (qncVar12 != null) {
                                i4 = i14;
                                if (qncVar12.location == null || (qncVar12 instanceof vnc) || (str10 = qncVar12.type) == null) {
                                    z5 = z2;
                                    photo4 = photo16;
                                    qncVar3 = y6;
                                    i3 = i13;
                                } else {
                                    qncVar3 = y6;
                                    i3 = i13;
                                    if ((qncVar11.location.volume_id == -2147483648L && str10.equals(qncVar11.type)) || (qncVar12.w == qncVar11.w && qncVar12.h == qncVar11.h)) {
                                        StringBuilder sb6 = new StringBuilder();
                                        TLRPC.Photo photo17 = photo16;
                                        sb6.append(qncVar11.location.volume_id);
                                        sb6.append("_");
                                        sb6.append(qncVar11.location.local_id);
                                        String sb7 = sb6.toString();
                                        String str23 = qncVar12.location.volume_id + "_" + qncVar12.location.local_id;
                                        if (sb7.equals(str23)) {
                                            z4 = z;
                                            photo3 = photo17;
                                            str9 = str3;
                                        } else {
                                            photo3 = photo17;
                                            str9 = str3;
                                            File file6 = new File(sc4.B(4), sb7.concat(str9));
                                            if (fecVar.ttl_seconds != 0 || ((photo.sizes.size() != 1 && qncVar12.w <= 90 && qncVar12.h <= 90) || z3)) {
                                                file = new File(sc4.B(4), str23.concat(str9));
                                            } else {
                                                sc4.I(u6aVar.currentAccount);
                                                file = sc4.M(qncVar12, null, true, true);
                                            }
                                            file6.renameTo(file);
                                            z4 = z;
                                            uo5.z().O(sb7, str23, vo5.h(qncVar12, photo), z4);
                                            qncVar11.location = qncVar12.location;
                                            qncVar11.size = qncVar12.size;
                                        }
                                        qncVar2 = qncVar3;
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
                                qncVar3 = y6;
                                i3 = i13;
                                i4 = i14;
                            }
                            y6 = qncVar3;
                            i13 = i3;
                            photo16 = photo4;
                            str3 = str3;
                            i14 = i4 + 1;
                            z2 = z5;
                            u6aVar = this;
                        }
                        z4 = z2;
                        photo3 = photo16;
                        qncVar3 = y6;
                        i3 = i13;
                        str9 = str3;
                        String str24 = qncVar11.location.volume_id + "_" + qncVar11.location.local_id;
                        new File(sc4.B(4), str24.concat(str9)).delete();
                        if (str13.equals(qncVar11.type) && qncVar3 != null) {
                            photo2 = photo3;
                            i13 = i3;
                            photo2.sizes.set(i13, qncVar3);
                            vo5 h2 = vo5.h(qncVar3, photo);
                            str7 = str13;
                            qncVar2 = qncVar3;
                            uo5.z().O(str24, h2.q(a9cVar5, null, false), h2, z4);
                        }
                        qncVar2 = qncVar3;
                        i13 = i3;
                        photo2 = photo3;
                        str7 = str13;
                    }
                    i13++;
                    str13 = str7;
                    z2 = z4;
                    photo16 = photo2;
                    str = str8;
                    y6 = qncVar2;
                    u6aVar = this;
                    str3 = str9;
                }
            }
            TLRPC.Photo photo18 = photo16;
            str4 = str;
            photo18.id = photo.id;
            photo18.dc_id = photo.dc_id;
            photo18.access_hash = photo.access_hash;
        }
        dsb dsbVar9 = fecVar9.document;
        dsb dsbVar10 = fecVar.document;
        dsbVar9.dc_id = dsbVar10.dc_id;
        dsbVar9.id = dsbVar10.id;
        dsbVar9.access_hash = dsbVar10.access_hash;
        int i15 = 0;
        while (true) {
            if (i15 >= fecVar9.document.attributes.size()) {
                bArr = null;
                break;
            }
            esb esbVar = fecVar9.document.attributes.get(i15);
            if (esbVar instanceof gsb) {
                bArr = esbVar.waveform;
                break;
            }
            i15++;
        }
        fecVar9.document.attributes = fecVar.document.attributes;
        if (bArr != null) {
            for (int i16 = 0; i16 < fecVar9.document.attributes.size(); i16++) {
                esb esbVar2 = fecVar9.document.attributes.get(i16);
                if (esbVar2 instanceof gsb) {
                    esbVar2.waveform = bArr;
                    esbVar2.flags |= 4;
                }
            }
        }
        dsb dsbVar11 = fecVar9.document;
        dsb dsbVar12 = fecVar.document;
        dsbVar11.size = dsbVar12.size;
        dsbVar11.mime_type = dsbVar12.mime_type;
        if ((a9cVar5.flags & 4) == 0 && ((a9cVar5.out || a9cVar5.dialog_id == getUserConfig().e()) && !n57.o4(a9cVar5))) {
            boolean a4 = n57.a4(fecVar.document);
            dsb dsbVar13 = fecVar.document;
            if (a4) {
                if (n57.j3(dsbVar13) ? getMessagesController().r4.c1.f : true) {
                    getMediaDataController().c(fecVar.document, a9cVar5.date, true);
                }
            } else if (n57.H4(dsbVar13) || n57.W2(fecVar.document, true)) {
                ut6 mediaDataController = getMediaDataController();
                dsb dsbVar14 = fecVar.document;
                int i17 = a9cVar5.date;
                a9cVar3 = a9cVar5;
                str5 = str2;
                mediaDataController.d(0, a9cVar3, dsbVar14, i17, false);
                aecVar4 = aecVar3;
                str6 = aecVar3 == null ? aecVar4.attachPath : a9cVar11.attachPath;
                if (str6 != null || !str6.startsWith(sc4.B(4).getAbsolutePath()) || n57.F3(fecVar.document, false)) {
                    if (aecVar4 == null) {
                        aecVar4.attachPath = str6;
                        return;
                    } else {
                        a9cVar3.attachPath = str6;
                        a9cVar3.message = a9cVar11.message;
                        return;
                    }
                }
                File file7 = new File(str6);
                sc4.I(this.currentAccount);
                File M3 = sc4.M(fecVar.document, null, fecVar.ttl_seconds != 0, true);
                if (!file7.renameTo(M3)) {
                    if (file7.exists()) {
                        if (aecVar4 != null) {
                            aecVar4.attachPath = str6;
                        } else {
                            a9cVar3.attachPath = str6;
                        }
                        n57Var3 = n57Var;
                    } else {
                        n57Var3 = n57Var;
                        if (aecVar4 == null) {
                            n57Var3.y0 = false;
                        }
                    }
                    if (aecVar4 == null) {
                        n57Var3.z0 = M3.exists();
                    }
                    a9cVar3.message = a9cVar11.message;
                    return;
                }
                if (n57.Z4(a9cVar3)) {
                    n57Var.y0 = true;
                    return;
                }
                n57Var.z0 = n57Var.y0;
                n57Var.y0 = false;
                if (aecVar4 != null) {
                    aecVar4.attachPath = str5;
                } else {
                    a9cVar11.attachPath = str5;
                }
                if (str4 != null) {
                    String str25 = str4;
                    if (str25.startsWith("http")) {
                        hg7 messagesStorage3 = getMessagesStorage();
                        String file8 = M3.toString();
                        dsb dsbVar15 = fecVar9.document;
                        messagesStorage3.getClass();
                        if (str25.length() != 0) {
                            if ((file8 == null || file8.length() == 0) && dsbVar15 == null) {
                                return;
                            }
                            messagesStorage3.a.b(new az6(messagesStorage3, dsbVar15, str25, file8, (byte) 12));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        a9cVar3 = a9cVar5;
        str5 = str2;
        aecVar4 = aecVar3;
        if (aecVar3 == null) {
        }
        if (str6 != null) {
        }
        if (aecVar4 == null) {
        }
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        qnc U;
        Bitmap H = uo5.H(str, uri, pm.b1(z), pm.b1(z), true);
        if (H == null) {
            H = uo5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<qnc> arrayList = new ArrayList<>();
        qnc W = uo5.W(bitmap, 90.0f, 90.0f, 55, true);
        if (W != null) {
            arrayList.add(W);
        }
        if (z) {
            U = uo5.U(null, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(z), pm.b1(z), 99, false, 101, 101, false);
        } else {
            U = uo5.U(null, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(z), pm.b1(z), 80, false, 101, 101, false);
        }
        if (U != null) {
            arrayList.add(U);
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

    public final void z0(k6a k6aVar, c1c c1cVar, kzb kzbVar, String str) {
        int i = jq7.Y1;
        byte b = 0;
        if (c1cVar == null) {
            if (kzbVar != null) {
                TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) k6aVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                        break;
                    }
                    if (tL_messages_sendEncryptedMultiMedia.files.get(i2) == kzbVar) {
                        e0((a9c) k6aVar.z.get(i2), k6aVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    }
                    i2++;
                }
                s0(k6aVar, false);
                return;
            }
            return;
        }
        rge rgeVar = new rge();
        rgeVar.media = c1cVar;
        TLMethod tLMethod = k6aVar.c;
        if (tLMethod instanceof efe) {
            efe efeVar = (efe) tLMethod;
            rgeVar.peer = efeVar.peer;
            int i3 = 0;
            while (true) {
                if (i3 >= efeVar.multi_media.size()) {
                    break;
                }
                if (efeVar.multi_media.get(i3).media == c1cVar) {
                    e0((a9c) k6aVar.z.get(i3), k6aVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                }
                i3++;
            }
        } else {
            if (tLMethod instanceof cfe) {
                cfe cfeVar = (cfe) tLMethod;
                c1c c1cVar2 = cfeVar.media;
                if (c1cVar2 instanceof m1c) {
                    rgeVar.peer = cfeVar.peer;
                    m1c m1cVar = (m1c) c1cVar2;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= m1cVar.extended_media.size()) {
                            break;
                        }
                        if (m1cVar.extended_media.get(i4) == c1cVar) {
                            e0((a9c) k6aVar.z.get(i4), k6aVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i4++;
                    }
                } else {
                    cfe cfeVar2 = (cfe) tLMethod;
                    c1c c1cVar3 = cfeVar2.media;
                    if (c1cVar3 instanceof r1c) {
                        rgeVar.peer = cfeVar2.peer;
                        int V = i88.V((r1c) c1cVar3, c1cVar);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= k6aVar.C.size()) {
                                break;
                            }
                            if (((Integer) k6aVar.C.get(i5)).intValue() == V) {
                                e0((a9c) k6aVar.z.get(i5), k6aVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
            if (tLMethod instanceof d6e) {
                d6e d6eVar = (d6e) tLMethod;
                c1c c1cVar4 = d6eVar.media;
                if (c1cVar4 instanceof m1c) {
                    rgeVar.peer = d6eVar.peer;
                    m1c m1cVar2 = (m1c) c1cVar4;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= m1cVar2.extended_media.size()) {
                            break;
                        }
                        if (m1cVar2.extended_media.get(i6) == c1cVar) {
                            e0((a9c) k6aVar.z.get(i6), k6aVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i6++;
                    }
                } else {
                    d6e d6eVar2 = (d6e) tLMethod;
                    c1c c1cVar5 = d6eVar2.media;
                    if (c1cVar5 instanceof r1c) {
                        rgeVar.peer = d6eVar2.peer;
                        int V2 = i88.V((r1c) c1cVar5, c1cVar);
                        int i7 = 0;
                        while (true) {
                            if (i7 >= k6aVar.C.size()) {
                                break;
                            }
                            if (((Integer) k6aVar.C.get(i7)).intValue() == V2) {
                                e0((a9c) k6aVar.z.get(i7), k6aVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i7++;
                        }
                    }
                }
            }
        }
        getConnectionsManager().sendRequest(rgeVar, new i5a(this, c1cVar, k6aVar, b));
    }
}
