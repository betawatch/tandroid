// default package

import android.app.ActivityManager;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uo5 {
    public static Bitmap M;
    public final ConcurrentHashMap A;
    public final LinkedList B;
    public final HashMap C;
    public final HashMap D;
    public int E;
    public String F;
    public int G;
    public File H;
    public final bo5 b;
    public final bo5 c;
    public final co5 d;
    public final bo5 e;
    public final bw2 p;
    public final kp3 q;
    public final kp3 r;
    public final kp3 s;
    public final HashMap t;
    public final ConcurrentHashMap u;
    public final HashMap v;
    public final HashMap w;
    public int x;
    public int y;
    public final boolean z;
    public static final ThreadLocal I = new ThreadLocal();
    public static final ThreadLocal J = new ThreadLocal();
    public static final byte[] K = new byte[12];
    public static final byte[] L = new byte[12];
    public static volatile uo5 N = null;
    public final HashMap a = new HashMap();
    public final ArrayList f = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public final ConcurrentHashMap i = new ConcurrentHashMap();
    public final HashSet j = new HashSet();
    public final SparseArray k = new SparseArray();
    public final HashMap l = new HashMap();
    public final SparseArray m = new SparseArray();
    public final LinkedList n = new LinkedList();
    public final LinkedList o = new LinkedList();

    /* JADX WARN: Multi-variable type inference failed */
    public uo5() {
        byte b = 1;
        bw2 bw2Var = new bw2(b);
        bw2Var.b = new np3(bw2Var, new PriorityBlockingQueue(10, new wv6((byte) 6)));
        this.p = bw2Var;
        this.q = new kp3("cacheThumbOutQueue");
        kp3 kp3Var = new kp3("thumbGeneratingQueue");
        this.r = kp3Var;
        this.s = new kp3("imageLoadQueue");
        this.t = new HashMap();
        this.u = new ConcurrentHashMap();
        this.v = new HashMap();
        this.w = new HashMap();
        Object[] objArr = 0;
        this.x = 0;
        this.y = 0;
        this.A = new ConcurrentHashMap();
        this.B = new LinkedList();
        this.C = new HashMap();
        this.D = new HashMap();
        this.E = 0;
        this.F = null;
        this.G = 0;
        this.H = null;
        kp3Var.setPriority(1);
        int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
        boolean z = memoryClass >= 192;
        this.z = z;
        int min = Math.min(z ? 30 : 15, memoryClass / 7) << 20;
        float f = min;
        this.c = new bo5(this, (int) (0.8f * f), objArr == true ? 1 : 0);
        this.b = new bo5(this, (int) (f * 0.2f), b);
        this.d = new co5(min / 4);
        this.e = new bo5(this);
        SparseArray sparseArray = new SparseArray();
        File F0 = pm.F0();
        if (!F0.isDirectory()) {
            try {
                F0.mkdirs();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        pm.H(new File(F0, ".nomedia"));
        sparseArray.put(4, F0);
        for (int i = 0; i < 4; i++) {
            sc4.I(i).I = new pe((Object) this, i, (byte) 8);
        }
        sc4.O = sparseArray;
        il ilVar = new il(this, (byte) 5);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        intentFilter.addAction("android.intent.action.MEDIA_CHECKING");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_NOFS");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_SHARED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTABLE");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addDataScheme("file");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                a.b.registerReceiver(ilVar, intentFilter, 4);
            } else {
                a.b.registerReceiver(ilVar, intentFilter);
            }
        } catch (Throwable unused) {
        }
        e(null);
    }

    public static File A() {
        File file = a.b.getExternalMediaDirs()[0];
        if (!TextUtils.isEmpty(yda.c0)) {
            for (int i = 0; i < a.b.getExternalMediaDirs().length; i++) {
                File file2 = a.b.getExternalMediaDirs()[i];
                if (file2 != null && file2.getPath().startsWith(yda.c0)) {
                    file = a.b.getExternalMediaDirs()[i];
                }
            }
        }
        return file;
    }

    public static Bitmap B(String str, byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return C();
        }
        try {
            int length = bArr.length;
            byte[] bArr2 = py2.a;
            byte[] bArr3 = py2.b;
            int i = length + 622;
            ThreadLocal threadLocal = I;
            byte[] bArr4 = (byte[]) threadLocal.get();
            if (bArr4 == null || bArr4.length < i) {
                bArr4 = null;
            }
            if (bArr4 == null) {
                bArr4 = new byte[i];
                threadLocal.set(bArr4);
            }
            System.arraycopy(bArr2, 0, bArr4, 0, 623);
            System.arraycopy(bArr, 3, bArr4, 623, bArr.length - 3);
            System.arraycopy(bArr3, 0, bArr4, bArr.length + 620, 2);
            bArr4[164] = bArr[1];
            bArr4[166] = bArr[2];
            BitmapFactory.Options options = new BitmapFactory.Options();
            boolean z = !TextUtils.isEmpty(str) && str.contains("r");
            options.inPreferredConfig = (yda.j() || z) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr4, 0, i, options);
            if (decodeByteArray == null) {
                return C();
            }
            if (z) {
                Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray.getWidth(), decodeByteArray.getHeight(), decodeByteArray.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.scale(1.2f, 1.2f, decodeByteArray.getWidth() / 2.0f, decodeByteArray.getHeight() / 2.0f);
                canvas.drawBitmap(decodeByteArray, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                Path path = new Path();
                path.addCircle(decodeByteArray.getWidth() / 2.0f, decodeByteArray.getHeight() / 2.0f, Math.min(decodeByteArray.getWidth(), decodeByteArray.getHeight()) / 2.0f, Path.Direction.CW);
                canvas.clipPath(path);
                canvas.drawBitmap(decodeByteArray, 0.0f, 0.0f, (Paint) null);
                decodeByteArray.recycle();
                decodeByteArray = createBitmap;
            }
            if (!TextUtils.isEmpty(str) && str.contains("b")) {
                Utilities.blurBitmap(decodeByteArray, 3);
            }
            return decodeByteArray;
        } catch (Exception e) {
            xc4.g(e, true);
            return C();
        }
    }

    public static synchronized Bitmap C() {
        Bitmap bitmap;
        synchronized (uo5.class) {
            Bitmap bitmap2 = M;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                M = createBitmap;
                createBitmap.eraseColor(-16777216);
            }
            bitmap = M;
        }
        return bitmap;
    }

    public static boolean E(String str) {
        return str != null && str.endsWith("avatar");
    }

    public static boolean G(URL url) {
        InetAddress[] allByName;
        int i;
        byte[] address;
        int i2;
        String protocol = url.getProtocol();
        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
            String host = url.getHost();
            if (!TextUtils.isEmpty(host) && (allByName = InetAddress.getAllByName(host)) != null && allByName.length != 0) {
                for (InetAddress inetAddress : allByName) {
                    i = (inetAddress.isAnyLocalAddress() || inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isSiteLocalAddress() || inetAddress.isMulticastAddress() || ((address = inetAddress.getAddress()) != null && ((address.length == 4 && ((i2 = address[0] & 255) == 0 || (i2 == 100 && (address[1] & 192) == 64))) || (address.length == 16 && (address[0] & 254) == 252)))) ? 0 : i + 1;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:0|1|(27:6|(1:8)(2:154|(2:158|159))|9|10|(1:12)(1:(19:147|148|149|14|(1:16)(1:145)|17|(1:19)|20|(3:22|(2:23|(1:25)(1:26))|27)|28|29|(4:33|34|36|37)|44|(10:126|128|129|(5:131|(1:133)(1:138)|134|(1:136)|137)|139|(1:141)|49|(2:(1:52)|53)|54|(5:92|93|(3:97|98|(3:100|101|102))|95|96)(1:(7:57|58|(3:69|70|(5:72|73|61|62|64))|60|61|62|64)(1:91)))|48|49|(0)|54|(0)(0)))|13|14|(0)(0)|17|(0)|20|(0)|28|29|(5:31|33|34|36|37)|44|(1:46)|126|128|129|(0)|139|(0)|49|(0)|54|(0)(0))|163|10|(0)(0)|13|14|(0)(0)|17|(0)|20|(0)|28|29|(0)|44|(0)|126|128|129|(0)|139|(0)|49|(0)|54|(0)(0)|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        if (r10 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c9, code lost:
    
        if (r10 == null) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00f1 A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:129:0x00e7, B:131:0x00f1, B:134:0x0100, B:137:0x010b, B:139:0x010e, B:141:0x0118), top: B:128:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0118 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #3 {all -> 0x0126, blocks: (B:129:0x00e7, B:131:0x00f1, B:134:0x0100, B:137:0x010b, B:139:0x010e, B:141:0x0118), top: B:128:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #1 {all -> 0x0125, blocks: (B:29:0x009f, B:31:0x00ad, B:39:0x00cb, B:44:0x00ce, B:46:0x00d8, B:126:0x00e2), top: B:28:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:29:0x009f, B:31:0x00ad, B:39:0x00cb, B:44:0x00ce, B:46:0x00d8, B:126:0x00e2), top: B:28:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap H(String str, Uri uri, float f, float f2, boolean z) {
        String str2;
        InputStream openInputStream;
        float max;
        int i;
        Matrix matrix;
        float f3;
        Bitmap bitmap;
        Bitmap decodeStream;
        Bitmap createBitmap;
        Pair P0;
        InputStream inputStream;
        String V0;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str == null && uri != null && uri.getScheme() != null) {
            if (uri.getScheme().contains("file")) {
                V0 = uri.getPath();
            } else if (Build.VERSION.SDK_INT < 30 || !"content".equals(uri.getScheme())) {
                try {
                    V0 = pm.V0(uri);
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
            str2 = V0;
            Bitmap bitmap2 = null;
            if (str2 == null) {
                BitmapFactory.decodeFile(str2, options);
            } else if (uri != null) {
                try {
                    InputStream openInputStream2 = a.b.getContentResolver().openInputStream(uri);
                    BitmapFactory.decodeStream(openInputStream2, null, options);
                    openInputStream2.close();
                    openInputStream = a.b.getContentResolver().openInputStream(uri);
                    float f4 = options.outWidth / f;
                    float f5 = options.outHeight / f2;
                    max = z ? Math.max(f4, f5) : Math.min(f4, f5);
                    if (max < 1.0f) {
                        max = 1.0f;
                    }
                    options.inJustDecodeBounds = false;
                    i = (int) max;
                    options.inSampleSize = i;
                    if (i % 2 != 0) {
                        int i2 = 1;
                        while (true) {
                            int i3 = i2 << 1;
                            if (i3 >= options.inSampleSize) {
                                break;
                            }
                            i2 = i3;
                        }
                        options.inSampleSize = i2;
                    }
                    P0 = pm.P0(str2);
                    if (((Integer) P0.first).intValue() == 0 && ((Integer) P0.second).intValue() == 0) {
                        try {
                            inputStream = a.b.getContentResolver().openInputStream(uri);
                            try {
                                P0 = pm.O0(inputStream);
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            inputStream = null;
                        }
                    }
                    if (((Integer) P0.first).intValue() == 0 || ((Integer) P0.second).intValue() != 0) {
                        matrix = new Matrix();
                        if (((Integer) P0.second).intValue() != 0) {
                            matrix.postScale(((Integer) P0.second).intValue() == 1 ? -1.0f : 1.0f, ((Integer) P0.second).intValue() != 2 ? 1.0f : -1.0f);
                        }
                        if (((Integer) P0.first).intValue() != 0) {
                            matrix.postRotate(((Integer) P0.first).intValue());
                        }
                        f3 = max / options.inSampleSize;
                        if (f3 > 1.0f) {
                            if (matrix == null) {
                                matrix = new Matrix();
                            }
                            float f6 = 1.0f / f3;
                            matrix.postScale(f6, f6);
                        }
                        Matrix matrix2 = matrix;
                        if (str2 == null) {
                            try {
                                bitmap = BitmapFactory.decodeFile(str2, options);
                                if (bitmap != null) {
                                    try {
                                        Bitmap createBitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                        if (createBitmap2 != bitmap) {
                                            bitmap.recycle();
                                            return createBitmap2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bitmap2 = bitmap;
                                        xc4.g(th, true);
                                        z().f();
                                        if (bitmap2 == null) {
                                            try {
                                                bitmap2 = BitmapFactory.decodeFile(str2, options);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                xc4.g(th, true);
                                                return bitmap2;
                                            }
                                        }
                                        bitmap = bitmap2;
                                        if (bitmap != null) {
                                            try {
                                                Bitmap createBitmap3 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                                if (createBitmap3 != bitmap) {
                                                    bitmap.recycle();
                                                    bitmap = createBitmap3;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bitmap2 = bitmap;
                                                xc4.g(th, true);
                                                return bitmap2;
                                            }
                                        }
                                        return bitmap;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                            return bitmap;
                        }
                        if (uri == null) {
                            return null;
                        }
                        try {
                            decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        try {
                            if (decodeStream != null) {
                                try {
                                    createBitmap = Bitmap.createBitmap(decodeStream, 0, 0, decodeStream.getWidth(), decodeStream.getHeight(), matrix2, true);
                                } catch (Throwable th7) {
                                    th = th7;
                                    bitmap2 = decodeStream;
                                    try {
                                        xc4.g(th, true);
                                        openInputStream.close();
                                        return bitmap2;
                                    } finally {
                                    }
                                }
                                if (createBitmap != decodeStream) {
                                    decodeStream.recycle();
                                    bitmap2 = createBitmap;
                                    openInputStream.close();
                                    return bitmap2;
                                }
                            }
                            openInputStream.close();
                            return bitmap2;
                        } catch (Throwable th8) {
                            xc4.g(th8, true);
                            return bitmap2;
                        }
                        bitmap2 = decodeStream;
                    }
                    matrix = null;
                    f3 = max / options.inSampleSize;
                    if (f3 > 1.0f) {
                    }
                    Matrix matrix22 = matrix;
                    if (str2 == null) {
                    }
                } catch (Throwable th9) {
                    xc4.g(th9, true);
                    return null;
                }
            }
            openInputStream = null;
            float f42 = options.outWidth / f;
            float f52 = options.outHeight / f2;
            if (z) {
            }
            if (max < 1.0f) {
            }
            options.inJustDecodeBounds = false;
            i = (int) max;
            options.inSampleSize = i;
            if (i % 2 != 0) {
            }
            P0 = pm.P0(str2);
            if (((Integer) P0.first).intValue() == 0) {
                inputStream = a.b.getContentResolver().openInputStream(uri);
                P0 = pm.O0(inputStream);
            }
            if (((Integer) P0.first).intValue() == 0) {
            }
            matrix = new Matrix();
            if (((Integer) P0.second).intValue() != 0) {
            }
            if (((Integer) P0.first).intValue() != 0) {
            }
            f3 = max / options.inSampleSize;
            if (f3 > 1.0f) {
            }
            Matrix matrix222 = matrix;
            if (str2 == null) {
            }
        }
        str2 = str;
        Bitmap bitmap22 = null;
        if (str2 == null) {
        }
        openInputStream = null;
        float f422 = options.outWidth / f;
        float f522 = options.outHeight / f2;
        if (z) {
        }
        if (max < 1.0f) {
        }
        options.inJustDecodeBounds = false;
        i = (int) max;
        options.inSampleSize = i;
        if (i % 2 != 0) {
        }
        P0 = pm.P0(str2);
        if (((Integer) P0.first).intValue() == 0) {
        }
        if (((Integer) P0.first).intValue() == 0) {
        }
        matrix = new Matrix();
        if (((Integer) P0.second).intValue() != 0) {
        }
        if (((Integer) P0.first).intValue() != 0) {
        }
        f3 = max / options.inSampleSize;
        if (f3 > 1.0f) {
        }
        Matrix matrix2222 = matrix;
        if (str2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void S(a9c a9cVar) {
        byte[] bArr;
        boolean z;
        qnc yncVar;
        fec fecVar;
        fec fecVar2;
        qnc qncVar;
        qnc qncVar2;
        byte[] bArr2;
        TLRPC.FileLocation fileLocation;
        File M2;
        int i;
        qnc yncVar2;
        fec fecVar3 = a9cVar.media;
        if (fecVar3 != null) {
            long j = -2147483648L;
            int i2 = 50;
            int i3 = 0;
            if (!(fecVar3 instanceof yec)) {
                qnc p = p(a9cVar);
                if (p == null || (bArr = p.bytes) == null || bArr.length == 0) {
                    return;
                }
                TLRPC.FileLocation fileLocation2 = p.location;
                if (fileLocation2 == null || (fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
                    p.location = tL_fileLocationToBeDeprecated;
                    tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
                    tL_fileLocationToBeDeprecated.local_id = yda.p();
                }
                if (p.h > 50 || p.w > 50) {
                    sc4.I(yhf.w0);
                    File M3 = sc4.M(p, null, true, true);
                    if (n57.h6(a9cVar)) {
                        M3 = new File(M3.getAbsolutePath() + ".enc");
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M3.exists()) {
                        i2 = 0;
                    } else {
                        try {
                            if (z) {
                                try {
                                    RandomAccessFile randomAccessFile = new RandomAccessFile(new File(a.b.getCacheDir(), M3.getName() + ".key"), "rws");
                                    long length = randomAccessFile.length();
                                    byte[] bArr3 = new byte[32];
                                    byte[] bArr4 = new byte[16];
                                    if (length > 0) {
                                        if (length % 48 == 0) {
                                            i2 = 0;
                                            randomAccessFile.read(bArr3, 0, 32);
                                            randomAccessFile.read(bArr4, 0, 16);
                                            randomAccessFile.close();
                                            Utilities.aesCtrDecryptionByteArray(p.bytes, bArr3, bArr4, 0, r4.length, 0);
                                        }
                                    }
                                    i2 = 0;
                                    SecureRandom secureRandom = Utilities.b;
                                    secureRandom.nextBytes(bArr3);
                                    secureRandom.nextBytes(bArr4);
                                    randomAccessFile.write(bArr3);
                                    randomAccessFile.write(bArr4);
                                    randomAccessFile.close();
                                    Utilities.aesCtrDecryptionByteArray(p.bytes, bArr3, bArr4, 0, r4.length, 0);
                                } catch (Exception e) {
                                    e = e;
                                    i2 = 0;
                                    xc4.g(e, true);
                                    yncVar = new ync();
                                    yncVar.w = p.w;
                                    yncVar.h = p.h;
                                    yncVar.location = p.location;
                                    yncVar.size = p.size;
                                    yncVar.type = p.type;
                                    fecVar = a9cVar.media;
                                    if (!(fecVar instanceof zec)) {
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(M3, "rws");
                            randomAccessFile2.write(p.bytes);
                            randomAccessFile2.close();
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    yncVar = new ync();
                    yncVar.w = p.w;
                    yncVar.h = p.h;
                    yncVar.location = p.location;
                    yncVar.size = p.size;
                    yncVar.type = p.type;
                } else {
                    yncVar = new znc();
                    yncVar.location = p.location;
                    yncVar.bytes = p.bytes;
                    yncVar.h = p.h;
                    yncVar.w = p.w;
                    i2 = 0;
                }
                fecVar = a9cVar.media;
                if (!(fecVar instanceof zec)) {
                    int size = fecVar.photo.sizes.size();
                    for (int i4 = i2; i4 < size; i4++) {
                        if (a9cVar.media.photo.sizes.get(i4) instanceof rnc) {
                            a9cVar.media.photo.sizes.set(i4, yncVar);
                            return;
                        }
                    }
                    return;
                }
                if (fecVar instanceof kec) {
                    int size2 = fecVar.document.thumbs.size();
                    for (int i5 = i2; i5 < size2; i5++) {
                        if (a9cVar.media.document.thumbs.get(i5) instanceof rnc) {
                            a9cVar.media.document.thumbs.set(i5, yncVar);
                            return;
                        }
                    }
                    return;
                }
                if (fecVar instanceof ifc) {
                    int size3 = fecVar.webpage.photo.sizes.size();
                    for (int i6 = i2; i6 < size3; i6++) {
                        if (a9cVar.media.webpage.photo.sizes.get(i6) instanceof rnc) {
                            a9cVar.media.webpage.photo.sizes.set(i6, yncVar);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            yec yecVar = (yec) fecVar3;
            int i7 = 0;
            while (i7 < yecVar.extended_media.size()) {
                zdc zdcVar = yecVar.extended_media.get(i7);
                if ((zdcVar instanceof aec) && (fecVar2 = ((aec) zdcVar).media) != null) {
                    boolean z2 = fecVar2 instanceof zec;
                    if (z2) {
                        int size4 = fecVar2.photo.sizes.size();
                        for (int i8 = i3; i8 < size4; i8++) {
                            qncVar = fecVar2.photo.sizes.get(i8);
                            if (qncVar instanceof rnc) {
                                break;
                            }
                        }
                        qncVar = null;
                        if (qncVar != null && (bArr2 = qncVar.bytes) != null && bArr2.length != 0) {
                            fileLocation = qncVar.location;
                            if (fileLocation != null || (fileLocation instanceof TLRPC.TL_fileLocationUnavailable)) {
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = new TLRPC.TL_fileLocationToBeDeprecated();
                                qncVar.location = tL_fileLocationToBeDeprecated2;
                                tL_fileLocationToBeDeprecated2.volume_id = j;
                                tL_fileLocationToBeDeprecated2.local_id = yda.p();
                            }
                            if (qncVar.h <= i2 || qncVar.w > i2) {
                                sc4.I(yhf.w0);
                                M2 = sc4.M(qncVar, null, true, true);
                                if (n57.h6(a9cVar)) {
                                    i = i3;
                                } else {
                                    M2 = new File(M2.getAbsolutePath() + ".enc");
                                    i = 1;
                                }
                                if (!M2.exists()) {
                                    if (i != 0) {
                                        try {
                                            RandomAccessFile randomAccessFile3 = new RandomAccessFile(new File(a.b.getCacheDir(), M2.getName() + ".key"), "rws");
                                            long length2 = randomAccessFile3.length();
                                            byte[] bArr5 = new byte[32];
                                            byte[] bArr6 = new byte[16];
                                            if (length2 <= 0 || length2 % 48 != 0) {
                                                SecureRandom secureRandom2 = Utilities.b;
                                                secureRandom2.nextBytes(bArr5);
                                                secureRandom2.nextBytes(bArr6);
                                                randomAccessFile3.write(bArr5);
                                                randomAccessFile3.write(bArr6);
                                            } else {
                                                randomAccessFile3.read(bArr5, 0, 32);
                                                randomAccessFile3.read(bArr6, 0, 16);
                                            }
                                            randomAccessFile3.close();
                                            Utilities.aesCtrDecryptionByteArray(qncVar.bytes, bArr5, bArr6, 0, r4.length, 0);
                                        } catch (Exception e3) {
                                            xc4.g(e3, true);
                                        }
                                    }
                                    RandomAccessFile randomAccessFile4 = new RandomAccessFile(M2, "rws");
                                    randomAccessFile4.write(qncVar.bytes);
                                    randomAccessFile4.close();
                                }
                                yncVar2 = new ync();
                                yncVar2.w = qncVar.w;
                                yncVar2.h = qncVar.h;
                                yncVar2.location = qncVar.location;
                                yncVar2.size = qncVar.size;
                                yncVar2.type = qncVar.type;
                            } else {
                                yncVar2 = new znc();
                                yncVar2.location = qncVar.location;
                                yncVar2.bytes = qncVar.bytes;
                                yncVar2.h = qncVar.h;
                                yncVar2.w = qncVar.w;
                            }
                            if (!z2) {
                                int size5 = fecVar2.photo.sizes.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size5) {
                                        break;
                                    }
                                    if (fecVar2.photo.sizes.get(i9) instanceof rnc) {
                                        fecVar2.photo.sizes.set(i9, yncVar2);
                                        break;
                                    }
                                    i9++;
                                }
                            } else if (fecVar2 instanceof kec) {
                                int size6 = fecVar2.document.thumbs.size();
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= size6) {
                                        break;
                                    }
                                    if (fecVar2.document.thumbs.get(i10) instanceof rnc) {
                                        fecVar2.document.thumbs.set(i10, yncVar2);
                                        break;
                                    }
                                    i10++;
                                }
                            } else if (fecVar2 instanceof ifc) {
                                int size7 = fecVar2.webpage.photo.sizes.size();
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size7) {
                                        break;
                                    }
                                    if (fecVar2.webpage.photo.sizes.get(i11) instanceof rnc) {
                                        fecVar2.webpage.photo.sizes.set(i11, yncVar2);
                                        break;
                                    }
                                    i11++;
                                }
                            }
                        }
                    } else {
                        if (fecVar2 instanceof kec) {
                            dsb dsbVar = fecVar2.document;
                            if (dsbVar != null) {
                                int size8 = dsbVar.thumbs.size();
                                for (int i12 = i3; i12 < size8; i12++) {
                                    qncVar2 = fecVar2.document.thumbs.get(i12);
                                    if (qncVar2 instanceof rnc) {
                                        qncVar = qncVar2;
                                        break;
                                    }
                                }
                            }
                            qncVar = null;
                        } else {
                            if (fecVar2 instanceof ifc) {
                                TLRPC.Photo photo = fecVar2.webpage.photo;
                                if (photo != null) {
                                    int size9 = photo.sizes.size();
                                    for (int i13 = i3; i13 < size9; i13++) {
                                        qncVar2 = fecVar2.webpage.photo.sizes.get(i13);
                                        if (qncVar2 instanceof rnc) {
                                            qncVar = qncVar2;
                                            break;
                                        }
                                    }
                                }
                            } else if ((fecVar2 instanceof wec) && !fecVar2.extended_media.isEmpty() && (fecVar2.extended_media.get(i3) instanceof bec)) {
                                qncVar = ((bec) fecVar2.extended_media.get(i3)).thumb;
                            }
                            qncVar = null;
                        }
                        if (qncVar != null) {
                            fileLocation = qncVar.location;
                            if (fileLocation != null) {
                            }
                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated22 = new TLRPC.TL_fileLocationToBeDeprecated();
                            qncVar.location = tL_fileLocationToBeDeprecated22;
                            tL_fileLocationToBeDeprecated22.volume_id = j;
                            tL_fileLocationToBeDeprecated22.local_id = yda.p();
                            if (qncVar.h <= i2) {
                            }
                            sc4.I(yhf.w0);
                            M2 = sc4.M(qncVar, null, true, true);
                            if (n57.h6(a9cVar)) {
                            }
                            if (!M2.exists()) {
                            }
                            yncVar2 = new ync();
                            yncVar2.w = qncVar.w;
                            yncVar2.h = qncVar.h;
                            yncVar2.location = qncVar.location;
                            yncVar2.size = qncVar.size;
                            yncVar2.type = qncVar.type;
                            if (!z2) {
                            }
                        }
                    }
                }
                i7++;
                i3 = 0;
                j = -2147483648L;
                i2 = 50;
            }
        }
    }

    public static void T(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            S((a9c) arrayList.get(i));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r4 < r25) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qnc U(qnc qncVar, Bitmap bitmap, Bitmap.CompressFormat compressFormat, float f, float f2, int i, boolean z, int i2, int i3, boolean z2) {
        boolean z3;
        float f3;
        int i4;
        int i5;
        float f4;
        if (bitmap != null) {
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            if (width != 0.0f && height != 0.0f) {
                float max = Math.max(width / f, height / f2);
                if (i2 != 0 && i3 != 0) {
                    float f5 = i2;
                    if (width < f5) {
                        if (height > i3) {
                            f4 = width / f5;
                            max = f4;
                            z3 = true;
                            f3 = max;
                            i4 = (int) (width / f3);
                            i5 = (int) (height / f3);
                            if (i5 != 0 && i4 != 0) {
                                try {
                                    return Y(qncVar, bitmap, compressFormat, i4, i5, f3, i, z, z3, z2);
                                } catch (Throwable th) {
                                    xc4.g(th, true);
                                    z().f();
                                    System.gc();
                                    try {
                                        return Y(qncVar, bitmap, compressFormat, i4, i5, f3, i, z, z3, z2);
                                    } catch (Throwable th2) {
                                        xc4.g(th2, true);
                                    }
                                }
                            }
                        }
                    }
                    if (width > f5) {
                        float f6 = i3;
                        if (height < f6) {
                            f4 = height / f6;
                            max = f4;
                            z3 = true;
                            f3 = max;
                            i4 = (int) (width / f3);
                            i5 = (int) (height / f3);
                            if (i5 != 0) {
                                return Y(qncVar, bitmap, compressFormat, i4, i5, f3, i, z, z3, z2);
                            }
                        }
                    }
                    f4 = Math.max(width / f5, height / i3);
                    max = f4;
                    z3 = true;
                    f3 = max;
                    i4 = (int) (width / f3);
                    i5 = (int) (height / f3);
                    if (i5 != 0) {
                    }
                }
                z3 = false;
                f3 = max;
                i4 = (int) (width / f3);
                i5 = (int) (height / f3);
                if (i5 != 0) {
                }
            }
        }
        return null;
    }

    public static qnc V(Bitmap bitmap, float f, float f2, int i, int i2, int i3) {
        return U(null, bitmap, Bitmap.CompressFormat.JPEG, f, f2, i, false, i2, i3, false);
    }

    public static qnc W(Bitmap bitmap, float f, float f2, int i, boolean z) {
        return U(null, bitmap, Bitmap.CompressFormat.JPEG, f, f2, i, z, 0, 0, false);
    }

    public static qnc X(Bitmap bitmap, Bitmap.CompressFormat compressFormat, float f, float f2, int i) {
        return U(null, bitmap, compressFormat, f, f2, i, false, 101, 101, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qnc Y(qnc qncVar, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, int i2, float f, int i3, boolean z, boolean z2, boolean z3) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        Bitmap createScaledBitmap = (f > 1.0f || z2) ? Bitmap.createScaledBitmap(bitmap, i, i2, true) : bitmap;
        if (qncVar != null) {
            TLRPC.FileLocation fileLocation = qncVar.location;
            if (fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated) {
                tL_fileLocationToBeDeprecated = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
                int i4 = fo5.a[compressFormat.ordinal()];
                String str = (i4 != 1 || i4 == 2 || i4 == 3) ? ".webp" : ".jpg";
                StringBuilder sb = new StringBuilder();
                sb.append(tL_fileLocationToBeDeprecated.volume_id);
                sb.append("_");
                FileOutputStream fileOutputStream = new FileOutputStream(new File(!z3 ? sc4.B(4) : tL_fileLocationToBeDeprecated.volume_id != -2147483648L ? sc4.B(0) : sc4.B(4), dja.k(sb, tL_fileLocationToBeDeprecated.local_id, str)));
                createScaledBitmap.compress(compressFormat, i3, fileOutputStream);
                if (!z) {
                    qncVar.size = (int) fileOutputStream.getChannel().size();
                }
                fileOutputStream.close();
                if (z) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createScaledBitmap.compress(compressFormat, i3, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    qncVar.bytes = byteArray;
                    qncVar.size = byteArray.length;
                    byteArrayOutputStream.close();
                }
                if (createScaledBitmap != bitmap) {
                    createScaledBitmap.recycle();
                }
                return qncVar;
            }
        }
        tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
        tL_fileLocationToBeDeprecated.dc_id = TLObject.FLAG_31;
        tL_fileLocationToBeDeprecated.local_id = yda.p();
        tL_fileLocationToBeDeprecated.file_reference = new byte[0];
        qncVar = new ync();
        qncVar.location = tL_fileLocationToBeDeprecated;
        qncVar.w = createScaledBitmap.getWidth();
        int height = createScaledBitmap.getHeight();
        qncVar.h = height;
        int i5 = qncVar.w;
        if (i5 <= 100 && height <= 100) {
            qncVar.type = "s";
        } else if (i5 <= 320 && height <= 320) {
            qncVar.type = "m";
        } else if (i5 <= 800 && height <= 800) {
            qncVar.type = "x";
        } else if (i5 > 1280 || height > 1280) {
            qncVar.type = "w";
        } else {
            qncVar.type = "y";
        }
        int i42 = fo5.a[compressFormat.ordinal()];
        if (i42 != 1) {
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(tL_fileLocationToBeDeprecated.volume_id);
        sb2.append("_");
        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(!z3 ? sc4.B(4) : tL_fileLocationToBeDeprecated.volume_id != -2147483648L ? sc4.B(0) : sc4.B(4), dja.k(sb2, tL_fileLocationToBeDeprecated.local_id, str)));
        createScaledBitmap.compress(compressFormat, i3, fileOutputStream2);
        if (!z) {
        }
        fileOutputStream2.close();
        if (z) {
        }
        if (createScaledBitmap != bitmap) {
        }
        return qncVar;
    }

    public static boolean Z(Uri uri, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str == null && uri != null && uri.getScheme() != null) {
            if (uri.getScheme().contains("file")) {
                str = uri.getPath();
            } else {
                try {
                    str = pm.V0(uri);
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
        }
        if (str != null) {
            BitmapFactory.decodeFile(str, options);
        } else if (uri != null) {
            try {
                InputStream openInputStream = a.b.getContentResolver().openInputStream(uri);
                BitmapFactory.decodeStream(openInputStream, null, options);
                openInputStream.close();
            } catch (Throwable th2) {
                xc4.g(th2, true);
                return false;
            }
        }
        float f = options.outWidth;
        float f2 = options.outHeight;
        return f / f2 > 10.0f || f2 / f > 10.0f;
    }

    public static int a0(BitmapDrawable bitmapDrawable) {
        if (bitmapDrawable instanceof tn) {
            tn tnVar = (tn) bitmapDrawable;
            return (Math.max(tnVar.getIntrinsicHeight() * tnVar.getIntrinsicWidth(), tnVar.n0 * tnVar.m0) << 2) * 3;
        }
        if (!(bitmapDrawable instanceof n39)) {
            return bitmapDrawable.getBitmap().getByteCount();
        }
        n39 n39Var = (n39) bitmapDrawable;
        int i = n39Var.b * n39Var.c;
        return n39Var.K ? i << 1 : i << 3;
    }

    public static boolean b(File file, File file2, int i) {
        File file3;
        File file4;
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                if (i == 0) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else if (i == 3 || i == 5 || i == 6) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else if (i == 1) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else if (i == 2) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else {
                    file4 = null;
                    file3 = null;
                }
                bArr = new byte[1024];
                file3.createNewFile();
                randomAccessFile = new RandomAccessFile(file3, "rws");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            randomAccessFile.write(bArr);
            randomAccessFile.close();
            boolean renameTo = file3.renameTo(file4);
            file3.delete();
            file4.delete();
            return renameTo;
        } catch (Exception e2) {
            e = e2;
            randomAccessFile2 = randomAccessFile;
            xc4.g(e, true);
            if (randomAccessFile2 == null) {
                return false;
            }
            try {
                randomAccessFile2.close();
                return false;
            } catch (Exception e3) {
                xc4.g(e3, true);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception e4) {
                    xc4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static boolean b0(vo5 vo5Var, String str) {
        if (str.endsWith("_firstframe") || str.endsWith("_lastframe")) {
            return false;
        }
        return (vo5Var != null && (n57.W2(vo5Var.i, true) || vo5Var.p == 1 || n57.b5(vo5Var.i))) || E(str);
    }

    public static BitmapDrawable i(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) instanceof znc) {
                return new BitmapDrawable(a.b.getResources(), B("b", ((znc) arrayList.get(i)).bytes));
            }
        }
        return null;
    }

    public static String j(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(64);
        return indexOf >= 0 ? str.substring(0, indexOf) : str;
    }

    public static String k(File file) {
        StringBuilder sb = new StringBuilder();
        if (file == null) {
            return "";
        }
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file));
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, "UTF-8"));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            String sb2 = sb.toString();
                            bufferedReader.close();
                            gZIPInputStream.close();
                            return sb2;
                        }
                        sb.append(readLine);
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static ync m(String str) {
        if (str == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
            tL_fileLocationToBeDeprecated.dc_id = TLObject.FLAG_31;
            tL_fileLocationToBeDeprecated.local_id = yda.p();
            tL_fileLocationToBeDeprecated.file_reference = new byte[0];
            ync yncVar = new ync();
            yncVar.location = tL_fileLocationToBeDeprecated;
            yncVar.w = i;
            yncVar.h = i2;
            if (i <= 100 && i2 <= 100) {
                yncVar.type = "s";
            } else if (i <= 320 && i2 <= 320) {
                yncVar.type = "m";
            } else if (i <= 800 && i2 <= 800) {
                yncVar.type = "x";
            } else if (i > 1280 || i2 > 1280) {
                yncVar.type = "w";
            } else {
                yncVar.type = "y";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(tL_fileLocationToBeDeprecated.volume_id);
            sb.append("_");
            File file = new File(tL_fileLocationToBeDeprecated.volume_id != -2147483648L ? sc4.B(0) : sc4.B(4), dja.k(sb, tL_fileLocationToBeDeprecated.local_id, ".jpg"));
            new File(str).renameTo(file);
            yncVar.size = (int) file.length();
            return yncVar;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public static void n(qnc qncVar) {
        if (qncVar != null) {
            byte[] bArr = qncVar.bytes;
            if (bArr == null || bArr.length == 0) {
                sc4.I(yhf.w0);
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(sc4.M(qncVar, null, true, true), "r");
                    if (((int) randomAccessFile.length()) < 20000) {
                        int length = (int) randomAccessFile.length();
                        byte[] bArr2 = new byte[length];
                        qncVar.bytes = bArr2;
                        randomAccessFile.readFully(bArr2, 0, length);
                    }
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
        }
    }

    public static Drawable o(String str, List list) {
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            ImageReceiver imageReceiver = (ImageReceiver) list.get(i);
            if (str.equals(imageReceiver.U)) {
                return imageReceiver.W;
            }
            if (str.equals(imageReceiver.l0)) {
                return imageReceiver.n0;
            }
        }
        return null;
    }

    public static qnc p(a9c a9cVar) {
        fec fecVar = a9cVar.media;
        int i = 0;
        if (fecVar instanceof zec) {
            int size = fecVar.photo.sizes.size();
            while (i < size) {
                qnc qncVar = a9cVar.media.photo.sizes.get(i);
                if (qncVar instanceof rnc) {
                    return qncVar;
                }
                i++;
            }
            return null;
        }
        if (fecVar instanceof kec) {
            dsb dsbVar = fecVar.document;
            if (dsbVar == null) {
                return null;
            }
            int size2 = dsbVar.thumbs.size();
            while (i < size2) {
                qnc qncVar2 = a9cVar.media.document.thumbs.get(i);
                if (qncVar2 instanceof rnc) {
                    return qncVar2;
                }
                i++;
            }
            return null;
        }
        if (!(fecVar instanceof ifc)) {
            if ((fecVar instanceof wec) && !fecVar.extended_media.isEmpty() && (a9cVar.media.extended_media.get(0) instanceof bec)) {
                return ((bec) a9cVar.media.extended_media.get(0)).thumb;
            }
            return null;
        }
        TLRPC.Photo photo = fecVar.webpage.photo;
        if (photo == null) {
            return null;
        }
        int size3 = photo.sizes.size();
        while (i < size3) {
            qnc qncVar3 = a9cVar.media.webpage.photo.sizes.get(i);
            if (qncVar3 instanceof rnc) {
                return qncVar3;
            }
            i++;
        }
        return null;
    }

    public static qo5 q(a9c a9cVar) {
        int i;
        int i2;
        Bitmap B;
        byte[] bArr;
        qnc p = p(a9cVar);
        if (p == null || (bArr = p.bytes) == null || bArr.length == 0) {
            fec fecVar = a9cVar.media;
            if (fecVar instanceof kec) {
                int size = fecVar.document.thumbs.size();
                for (int i3 = 0; i3 < size; i3++) {
                    qnc qncVar = a9cVar.media.document.thumbs.get(i3);
                    if (qncVar instanceof znc) {
                        qnc y = sc4.y(a9cVar.media.document.thumbs, jq7.q5, false, null, false);
                        if (y == null) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= a9cVar.media.document.attributes.size()) {
                                    i = 0;
                                    i2 = 0;
                                    break;
                                }
                                if (a9cVar.media.document.attributes.get(i4) instanceof psb) {
                                    psb psbVar = (psb) a9cVar.media.document.attributes.get(i4);
                                    i2 = psbVar.h;
                                    i = psbVar.w;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            i2 = y.h;
                            i = y.w;
                        }
                        PointF Y1 = nb2.Y1(i, i2, 0, 0);
                        Locale locale = Locale.US;
                        String s = vo5.s(a9cVar, a9cVar, qncVar);
                        float f = Y1.x;
                        float f2 = pm.p;
                        String str = s + "_false@" + ((int) (f / f2)) + "_" + ((int) (Y1.y / f2)) + "_b";
                        if (!z().F(str, false) && (B = B(null, qncVar.bytes)) != null) {
                            Utilities.blurBitmap(B, 3);
                            float f3 = Y1.x;
                            float f4 = pm.p;
                            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(B, (int) (f3 / f4), (int) (Y1.y / f4), true);
                            if (createScaledBitmap != B) {
                                B.recycle();
                                B = createScaledBitmap;
                            }
                            return new qo5(str, new BitmapDrawable(B));
                        }
                    }
                }
            }
        } else {
            sc4.I(yhf.w0);
            File M2 = sc4.M(p, null, true, true);
            ync yncVar = new ync();
            yncVar.w = p.w;
            yncVar.h = p.h;
            yncVar.location = p.location;
            yncVar.size = p.size;
            yncVar.type = p.type;
            if (M2.exists() && a9cVar.grouped_id == 0) {
                PointF Y12 = nb2.Y1(p.w, p.h, 0, 0);
                Locale locale2 = Locale.US;
                TLRPC.FileLocation fileLocation = p.location;
                long j = fileLocation.volume_id;
                int i5 = fileLocation.local_id;
                float f5 = Y12.x;
                float f6 = pm.p;
                String str2 = j + "_" + i5 + "@" + ((int) (f5 / f6)) + "_" + ((int) (Y12.y / f6)) + "_b";
                if (!z().F(str2, false)) {
                    String path = M2.getPath();
                    float f7 = Y12.x;
                    float f8 = pm.p;
                    Bitmap H = H(path, null, (int) (f7 / f8), (int) (Y12.y / f8), false);
                    if (H != null) {
                        Utilities.blurBitmap(H, 3);
                        float f9 = Y12.x;
                        float f10 = pm.p;
                        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(H, (int) (f9 / f10), (int) (Y12.y / f10), true);
                        if (createScaledBitmap2 != H) {
                            H.recycle();
                            H = createScaledBitmap2;
                        }
                        return new qo5(str2, new BitmapDrawable(H));
                    }
                }
            }
        }
        return null;
    }

    public static File w(String str) {
        String x = x(str, "jpg");
        return new File(sc4.B(4), Utilities.a(str) + "." + x);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String x(String str, String str2) {
        String str3;
        int indexOf;
        if (str != null && !str.isEmpty() && str.charAt(str.length() - 1) != '/' && str.indexOf(37) < 0 && str.indexOf(63) < 0 && str.indexOf(35) < 0) {
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0) {
                indexOf = str.startsWith("//") ? str.indexOf(47, 2) : 0;
            } else if (str.startsWith("//", indexOf2 + 1)) {
                indexOf = str.indexOf(47, indexOf2 + 3);
            }
            if (indexOf >= 0) {
                int lastIndexOf = str.lastIndexOf(47);
                str3 = lastIndexOf < indexOf ? str.substring(indexOf) : str.substring(lastIndexOf + 1);
                if (str3 == null) {
                    str3 = Uri.parse(str).getLastPathSegment();
                }
                if (!TextUtils.isEmpty(str3) && str3.length() > 1) {
                    str = str3;
                }
                int lastIndexOf2 = str.lastIndexOf(46);
                String substring = lastIndexOf2 != -1 ? str.substring(lastIndexOf2 + 1) : null;
                return (substring != null || substring.length() == 0 || substring.length() > 4) ? str2 : substring;
            }
        }
        str3 = null;
        if (str3 == null) {
        }
        if (!TextUtils.isEmpty(str3)) {
            str = str3;
        }
        int lastIndexOf22 = str.lastIndexOf(46);
        if (lastIndexOf22 != -1) {
        }
        if (substring != null) {
        }
    }

    public static uo5 z() {
        uo5 uo5Var;
        uo5 uo5Var2 = N;
        if (uo5Var2 != null) {
            return uo5Var2;
        }
        synchronized (uo5.class) {
            uo5Var = N;
            if (uo5Var == null) {
                uo5Var = new uo5();
                N = uo5Var;
            }
        }
        return uo5Var;
    }

    public final void D(String str) {
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            hashMap.put(str, 1);
        } else {
            hashMap.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    public final boolean F(String str, boolean z) {
        return z ? u(str) != null : v(str) != null;
    }

    public final void I(int i, String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        HashMap hashMap = this.C;
        if (hashMap.containsKey(str)) {
            return;
        }
        String x = x(str, str2);
        File file = new File(sc4.B(4), Utilities.a(str) + "_temp." + x);
        file.delete();
        lo5 lo5Var = new lo5(this, str, file, x, i);
        this.B.add(lo5Var);
        hashMap.put(str, lo5Var);
        pm.h3(new oc4((Object) this, (Object) null, 0, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x022f, code lost:
    
        if (r4.local_id >= 0) goto L193;
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x030d A[EDGE_INSN: B:182:0x030d->B:183:0x030d BREAK  A[LOOP:0: B:96:0x01a6->B:105:0x0301], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x036d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0375 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x037d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x038c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x039e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(ImageReceiver imageReceiver, List list) {
        int i;
        String str;
        boolean z;
        boolean z2;
        String str2;
        boolean z3;
        String str3;
        int i2;
        boolean z4;
        Object obj;
        vo5 vo5Var;
        String str4;
        vo5 vo5Var2;
        vo5 vo5Var3;
        vo5 vo5Var4;
        boolean z5;
        String str5;
        String str6;
        vo5 vo5Var5;
        String str7;
        String str8;
        int i3;
        int i4;
        vo5 vo5Var6;
        String str9;
        int i5;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        int i6;
        String str18;
        ImageReceiver imageReceiver2;
        int i7;
        String str19;
        vo5 vo5Var7;
        boolean z6;
        vo5 vo5Var8;
        vo5 vo5Var9;
        String str20;
        Drawable drawable;
        Drawable o;
        String str21 = imageReceiver.l0;
        int i8 = imageReceiver.t0 + 1;
        imageReceiver.t0 = i8;
        co5 co5Var = this.d;
        bo5 bo5Var = this.b;
        bo5 bo5Var2 = this.c;
        if (str21 != null) {
            vo5 vo5Var10 = imageReceiver.j0;
            Drawable o2 = o(str21, list);
            if (o2 == null) {
                if (b0(vo5Var10, str21)) {
                    o2 = u(str21);
                } else {
                    Drawable drawable2 = (Drawable) bo5Var2.j(str21);
                    if (drawable2 != null) {
                        bo5Var2.k(str21);
                    } else {
                        drawable2 = (Drawable) bo5Var.j(str21);
                        if (drawable2 != null) {
                            bo5Var.k(str21);
                        }
                    }
                    o2 = drawable2;
                    if (o2 == null && (o2 = (Drawable) co5Var.j(str21)) != null) {
                        co5Var.k(str21);
                    }
                }
            }
            Drawable drawable3 = o2;
            if ((drawable3 instanceof n39 ? ((n39) drawable3).q() : drawable3 instanceof tn ? ((tn) drawable3).s() : true) && drawable3 != null) {
                d(imageReceiver, true);
                imageReceiver.f0(drawable3, str21, 3, true, i8);
                if (!imageReceiver.W0) {
                    return;
                }
                z = true;
                i = i8;
                z2 = false;
                str = str21;
            } else if (drawable3 != null) {
                i = i8;
                imageReceiver.f0(drawable3, str21, 3, true, i);
                str = str21;
                z2 = true;
                z = false;
            }
            str2 = imageReceiver.U;
            if (!z && str2 != null) {
                vo5 vo5Var11 = imageReceiver.S;
                o = o(str2, list);
                if (o == null && b0(vo5Var11, str2)) {
                    o = u(str2);
                }
                if (o == null) {
                    Drawable drawable4 = (Drawable) bo5Var2.j(str2);
                    if (drawable4 != null) {
                        bo5Var2.k(str2);
                    } else {
                        drawable4 = (Drawable) bo5Var.j(str2);
                        if (drawable4 != null) {
                            bo5Var.k(str2);
                        }
                    }
                    o = drawable4;
                    if (o == null && (o = (Drawable) co5Var.j(str2)) != null) {
                        co5Var.k(str2);
                    }
                }
                if (o != null) {
                    d(imageReceiver, true);
                    imageReceiver.f0(o, str2, 0, true, i);
                    if (!imageReceiver.W0 && (str == null || z2)) {
                        return;
                    }
                    z3 = true;
                    str3 = imageReceiver.c0;
                    if (str3 != null) {
                        if (b0(imageReceiver.a0, str3)) {
                            drawable = u(str3);
                        } else {
                            drawable = (Drawable) bo5Var2.j(str3);
                            if (drawable != null) {
                                bo5Var2.k(str3);
                            } else {
                                drawable = (Drawable) bo5Var.j(str3);
                                if (drawable != null) {
                                    bo5Var.k(str3);
                                }
                            }
                            if (drawable == null && (drawable = (Drawable) co5Var.j(str3)) != null) {
                                co5Var.k(str3);
                            }
                        }
                        if (drawable != null) {
                            imageReceiver.f0(drawable, str3, 1, true, i);
                            i2 = i;
                            d(imageReceiver, false);
                            if (z3 && imageReceiver.W0) {
                                return;
                            }
                            z4 = true;
                            obj = imageReceiver.h;
                            dsb dsbVar = imageReceiver.L0;
                            vo5Var = imageReceiver.a0;
                            str4 = imageReceiver.b0;
                            vo5Var2 = imageReceiver.j0;
                            String str22 = imageReceiver.k0;
                            vo5Var3 = imageReceiver.S;
                            String str23 = imageReceiver.T;
                            if (vo5Var3 == null && imageReceiver.J0 && imageReceiver.M0) {
                                if (!(obj instanceof n57)) {
                                    vo5Var4 = vo5.b(((n57) obj).I0());
                                } else if (dsbVar != null) {
                                    vo5Var4 = vo5.b(dsbVar);
                                }
                                z5 = true;
                                String str24 = null;
                                String str25 = (vo5Var4 == null && vo5Var4.p == 2) ? "mp4" : null;
                                str5 = (vo5Var2 == null && vo5Var2.p == 2) ? "mp4" : null;
                                str6 = imageReceiver.r0;
                                if (str6 == null) {
                                    str6 = "jpg";
                                }
                                String str26 = str25 != null ? str6 : str25;
                                if (str5 == null) {
                                    str5 = str6;
                                }
                                boolean z7 = z4;
                                vo5Var5 = vo5Var2;
                                boolean z8 = z5;
                                vo5 vo5Var12 = vo5Var3;
                                str7 = null;
                                str8 = null;
                                String str27 = null;
                                String str28 = null;
                                i3 = 0;
                                boolean z9 = false;
                                while (true) {
                                    i4 = i2;
                                    if (i3 < 2) {
                                        break;
                                    }
                                    if (i3 == 0) {
                                        vo5Var7 = vo5Var4;
                                        i7 = i3;
                                        str19 = str26;
                                    } else {
                                        i7 = i3;
                                        str19 = str5;
                                        vo5Var7 = vo5Var5;
                                    }
                                    boolean z10 = z2;
                                    if (vo5Var7 == null) {
                                        z6 = z3;
                                    } else {
                                        z6 = z3;
                                        String q = vo5Var7.q(obj, vo5Var5 != null ? vo5Var5 : vo5Var4, false);
                                        if (q != null) {
                                            if (vo5Var5 != null) {
                                                vo5Var9 = vo5Var4;
                                                vo5Var8 = vo5Var5;
                                            } else {
                                                vo5Var8 = vo5Var4;
                                                vo5Var9 = vo5Var8;
                                            }
                                            String q2 = vo5Var7.q(obj, vo5Var8, true);
                                            if (vo5Var7.g != null) {
                                                q2 = q2 + "." + x(vo5Var7.g, "jpg");
                                                str20 = str4;
                                            } else {
                                                qnc qncVar = vo5Var7.k;
                                                str20 = str4;
                                                if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
                                                    q2 = vd4.s(q2, ".", str19);
                                                } else {
                                                    if (vo5Var7.f != null) {
                                                        q2 = vd4.s(q2, ".", str19);
                                                        if (imageReceiver.r0 == null) {
                                                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vo5Var7.f;
                                                            if (tL_fileLocationToBeDeprecated.key == null) {
                                                                if (tL_fileLocationToBeDeprecated.volume_id == -2147483648L) {
                                                                }
                                                            }
                                                        }
                                                        z9 = true;
                                                    } else {
                                                        k6g k6gVar = vo5Var7.v;
                                                        if (k6gVar != null) {
                                                            q2 = q2 + "." + x(vo5Var7.v.a, sc4.J(k6gVar.e));
                                                        } else if (vo5Var7.h != null) {
                                                            q2 = vd4.s(q2, ".", str19);
                                                        } else if (vo5Var7.i != null) {
                                                            if (i7 == 0 && z8) {
                                                                q = "q_".concat(q);
                                                            }
                                                            String D = sc4.D(vo5Var7.i);
                                                            int lastIndexOf = D.lastIndexOf(46);
                                                            String str29 = "";
                                                            String substring = lastIndexOf == -1 ? "" : D.substring(lastIndexOf);
                                                            if (substring.length() > 1) {
                                                                str29 = substring;
                                                            } else if ("video/mp4".equals(vo5Var7.i.mime_type)) {
                                                                str29 = ".mp4";
                                                            } else if ("video/x-matroska".equals(vo5Var7.i.mime_type)) {
                                                                str29 = ".mkv";
                                                            }
                                                            q2 = vd4.r(q2, str29);
                                                            if (n57.Y4(vo5Var7.i) || n57.F3(vo5Var7.i, false) || n57.v4(vo5Var7.i) || n57.y(vo5Var7.i)) {
                                                                z9 = false;
                                                            }
                                                            z9 = true;
                                                        } else if (obj instanceof uzc) {
                                                            q2 = vd4.s(q2, ".", str19);
                                                        }
                                                    }
                                                    i3 = i7 + 1;
                                                    i2 = i4;
                                                    z2 = z10;
                                                    z3 = z6;
                                                    str4 = str20;
                                                }
                                            }
                                            if (i7 == 0) {
                                                str8 = q;
                                                str27 = q2;
                                            } else {
                                                str7 = q;
                                                str28 = q2;
                                            }
                                            if (vo5Var7 == vo5Var) {
                                                if (i7 == 0) {
                                                    vo5Var4 = null;
                                                    str8 = null;
                                                    str27 = null;
                                                    i3 = i7 + 1;
                                                    i2 = i4;
                                                    z2 = z10;
                                                    z3 = z6;
                                                    str4 = str20;
                                                } else {
                                                    str7 = null;
                                                    vo5Var5 = null;
                                                    str28 = null;
                                                }
                                            }
                                            vo5Var4 = vo5Var9;
                                            i3 = i7 + 1;
                                            i2 = i4;
                                            z2 = z10;
                                            z3 = z6;
                                            str4 = str20;
                                        }
                                    }
                                    str20 = str4;
                                    i3 = i7 + 1;
                                    i2 = i4;
                                    z2 = z10;
                                    z3 = z6;
                                    str4 = str20;
                                }
                                vo5Var6 = vo5Var4;
                                str9 = str4;
                                boolean z11 = z2;
                                boolean z12 = z3;
                                if (vo5Var == null) {
                                    vo5 vo5Var13 = imageReceiver.R;
                                    if (vo5Var13 == null) {
                                        if (vo5Var5 != null) {
                                            vo5Var12 = vo5Var5;
                                        }
                                        vo5Var13 = vo5Var12;
                                    }
                                    String q3 = vo5Var.q(obj, vo5Var13, false);
                                    i5 = 1;
                                    String q4 = vo5Var.q(obj, vo5Var13, true);
                                    if (vo5Var.g != null) {
                                        q4 = q4 + "." + x(vo5Var.g, "jpg");
                                    } else {
                                        qnc qncVar2 = vo5Var.k;
                                        if ((qncVar2 instanceof znc) || (qncVar2 instanceof tnc)) {
                                            q4 = vd4.s(q4, ".", str6);
                                        } else if (vo5Var.f != null) {
                                            q4 = vd4.s(q4, ".", str6);
                                        }
                                    }
                                    str24 = q4;
                                    str10 = q3;
                                } else {
                                    i5 = 1;
                                    str10 = null;
                                }
                                if (str7 != null && str22 != null) {
                                    str7 = tm6.p(str7, "@", str22);
                                }
                                if (str8 != null && str23 != null) {
                                    str8 = tm6.p(str8, "@", str23);
                                }
                                if (str10 != null || str9 == null) {
                                    str11 = str9;
                                } else {
                                    str11 = str9;
                                    str10 = tm6.p(str10, "@", str11);
                                }
                                if (imageReceiver.y1 != null && str8 != null) {
                                    str8 = b50.k(new StringBuilder(), imageReceiver.y1, str8);
                                }
                                String str30 = str8;
                                if (imageReceiver.y1 != null && str7 != null) {
                                    str7 = b50.k(new StringBuilder(), imageReceiver.y1, str7);
                                }
                                String str31 = str7;
                                if (vo5Var6 != null) {
                                    str12 = str6;
                                    str13 = str10;
                                    str14 = str30;
                                    str15 = str24;
                                    str16 = str26;
                                    str17 = str27;
                                    i6 = i4;
                                } else {
                                    if (vo5Var6.g != null) {
                                        g(imageReceiver, str10, str24, str6, vo5Var, str11, 0L, 1, 1, z7 ? 2 : i5, i4);
                                        g(imageReceiver, str30, str27, str26, vo5Var6, str23, imageReceiver.u0, 1, 0, 0, i4);
                                        return;
                                    }
                                    vo5Var6 = vo5Var6;
                                    str13 = str10;
                                    str14 = str30;
                                    str15 = str24;
                                    str16 = str26;
                                    str17 = str27;
                                    i6 = i4;
                                    str12 = str6;
                                }
                                int i9 = imageReceiver.v0;
                                if (vo5Var5 != null) {
                                    int i10 = (i9 == 0 && z9) ? i5 : i9;
                                    g(imageReceiver, str13, str15, str12, vo5Var, str11, 0L, i10 == 0 ? i5 : i10, 1, z7 ? 2 : i5, i6);
                                    g(imageReceiver, str14, str17, str16, vo5Var6, str23, imageReceiver.u0, i10, 0, 0, i6);
                                    return;
                                }
                                int i11 = (i9 == 0 && z9) ? i5 : i9;
                                int i12 = i11 == 0 ? i5 : i11;
                                if (z7) {
                                    str18 = str22;
                                } else {
                                    str18 = str22;
                                    g(imageReceiver, str13, str15, str12, vo5Var, str11, 0L, i12, 1, 1, i6);
                                }
                                if (z12) {
                                    imageReceiver2 = imageReceiver;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    g(imageReceiver2, str14, str17, str16, vo5Var6, str23, 0L, 1, 0, 0, i6);
                                }
                                if (z11) {
                                    return;
                                }
                                g(imageReceiver2, str31, str28, str5, vo5Var5, str18, imageReceiver2.u0, i11, 3, 0, i6);
                                return;
                            }
                            vo5Var4 = vo5Var3;
                            z5 = false;
                            String str242 = null;
                            String str252 = (vo5Var4 == null && vo5Var4.p == 2) ? "mp4" : null;
                            if (vo5Var2 == null) {
                            }
                            str6 = imageReceiver.r0;
                            if (str6 == null) {
                            }
                            if (str252 != null) {
                            }
                            if (str5 == null) {
                            }
                            boolean z72 = z4;
                            vo5Var5 = vo5Var2;
                            boolean z82 = z5;
                            vo5 vo5Var122 = vo5Var3;
                            str7 = null;
                            str8 = null;
                            String str272 = null;
                            String str282 = null;
                            i3 = 0;
                            boolean z92 = false;
                            while (true) {
                                i4 = i2;
                                if (i3 < 2) {
                                }
                                i3 = i7 + 1;
                                i2 = i4;
                                z2 = z10;
                                z3 = z6;
                                str4 = str20;
                            }
                            vo5Var6 = vo5Var4;
                            str9 = str4;
                            boolean z112 = z2;
                            boolean z122 = z3;
                            if (vo5Var == null) {
                            }
                            if (str7 != null) {
                                str7 = tm6.p(str7, "@", str22);
                            }
                            if (str8 != null) {
                                str8 = tm6.p(str8, "@", str23);
                            }
                            if (str10 != null) {
                            }
                            str11 = str9;
                            if (imageReceiver.y1 != null) {
                                str8 = b50.k(new StringBuilder(), imageReceiver.y1, str8);
                            }
                            String str302 = str8;
                            if (imageReceiver.y1 != null) {
                                str7 = b50.k(new StringBuilder(), imageReceiver.y1, str7);
                            }
                            String str312 = str7;
                            if (vo5Var6 != null) {
                            }
                            int i92 = imageReceiver.v0;
                            if (vo5Var5 != null) {
                            }
                        }
                    }
                    i2 = i;
                    z4 = false;
                    obj = imageReceiver.h;
                    dsb dsbVar2 = imageReceiver.L0;
                    vo5Var = imageReceiver.a0;
                    str4 = imageReceiver.b0;
                    vo5Var2 = imageReceiver.j0;
                    String str222 = imageReceiver.k0;
                    vo5Var3 = imageReceiver.S;
                    String str232 = imageReceiver.T;
                    if (vo5Var3 == null) {
                        if (!(obj instanceof n57)) {
                        }
                        z5 = true;
                        String str2422 = null;
                        String str2522 = (vo5Var4 == null && vo5Var4.p == 2) ? "mp4" : null;
                        if (vo5Var2 == null) {
                        }
                        str6 = imageReceiver.r0;
                        if (str6 == null) {
                        }
                        if (str2522 != null) {
                        }
                        if (str5 == null) {
                        }
                        boolean z722 = z4;
                        vo5Var5 = vo5Var2;
                        boolean z822 = z5;
                        vo5 vo5Var1222 = vo5Var3;
                        str7 = null;
                        str8 = null;
                        String str2722 = null;
                        String str2822 = null;
                        i3 = 0;
                        boolean z922 = false;
                        while (true) {
                            i4 = i2;
                            if (i3 < 2) {
                            }
                            i3 = i7 + 1;
                            i2 = i4;
                            z2 = z10;
                            z3 = z6;
                            str4 = str20;
                        }
                        vo5Var6 = vo5Var4;
                        str9 = str4;
                        boolean z1122 = z2;
                        boolean z1222 = z3;
                        if (vo5Var == null) {
                        }
                        if (str7 != null) {
                        }
                        if (str8 != null) {
                        }
                        if (str10 != null) {
                        }
                        str11 = str9;
                        if (imageReceiver.y1 != null) {
                        }
                        String str3022 = str8;
                        if (imageReceiver.y1 != null) {
                        }
                        String str3122 = str7;
                        if (vo5Var6 != null) {
                        }
                        int i922 = imageReceiver.v0;
                        if (vo5Var5 != null) {
                        }
                    }
                    vo5Var4 = vo5Var3;
                    z5 = false;
                    String str24222 = null;
                    String str25222 = (vo5Var4 == null && vo5Var4.p == 2) ? "mp4" : null;
                    if (vo5Var2 == null) {
                    }
                    str6 = imageReceiver.r0;
                    if (str6 == null) {
                    }
                    if (str25222 != null) {
                    }
                    if (str5 == null) {
                    }
                    boolean z7222 = z4;
                    vo5Var5 = vo5Var2;
                    boolean z8222 = z5;
                    vo5 vo5Var12222 = vo5Var3;
                    str7 = null;
                    str8 = null;
                    String str27222 = null;
                    String str28222 = null;
                    i3 = 0;
                    boolean z9222 = false;
                    while (true) {
                        i4 = i2;
                        if (i3 < 2) {
                        }
                        i3 = i7 + 1;
                        i2 = i4;
                        z2 = z10;
                        z3 = z6;
                        str4 = str20;
                    }
                    vo5Var6 = vo5Var4;
                    str9 = str4;
                    boolean z11222 = z2;
                    boolean z12222 = z3;
                    if (vo5Var == null) {
                    }
                    if (str7 != null) {
                    }
                    if (str8 != null) {
                    }
                    if (str10 != null) {
                    }
                    str11 = str9;
                    if (imageReceiver.y1 != null) {
                    }
                    String str30222 = str8;
                    if (imageReceiver.y1 != null) {
                    }
                    String str31222 = str7;
                    if (vo5Var6 != null) {
                    }
                    int i9222 = imageReceiver.v0;
                    if (vo5Var5 != null) {
                    }
                }
            }
            z3 = z;
            str3 = imageReceiver.c0;
            if (str3 != null) {
            }
            i2 = i;
            z4 = false;
            obj = imageReceiver.h;
            dsb dsbVar22 = imageReceiver.L0;
            vo5Var = imageReceiver.a0;
            str4 = imageReceiver.b0;
            vo5Var2 = imageReceiver.j0;
            String str2222 = imageReceiver.k0;
            vo5Var3 = imageReceiver.S;
            String str2322 = imageReceiver.T;
            if (vo5Var3 == null) {
            }
            vo5Var4 = vo5Var3;
            z5 = false;
            String str242222 = null;
            String str252222 = (vo5Var4 == null && vo5Var4.p == 2) ? "mp4" : null;
            if (vo5Var2 == null) {
            }
            str6 = imageReceiver.r0;
            if (str6 == null) {
            }
            if (str252222 != null) {
            }
            if (str5 == null) {
            }
            boolean z72222 = z4;
            vo5Var5 = vo5Var2;
            boolean z82222 = z5;
            vo5 vo5Var122222 = vo5Var3;
            str7 = null;
            str8 = null;
            String str272222 = null;
            String str282222 = null;
            i3 = 0;
            boolean z92222 = false;
            while (true) {
                i4 = i2;
                if (i3 < 2) {
                }
                i3 = i7 + 1;
                i2 = i4;
                z2 = z10;
                z3 = z6;
                str4 = str20;
            }
            vo5Var6 = vo5Var4;
            str9 = str4;
            boolean z112222 = z2;
            boolean z122222 = z3;
            if (vo5Var == null) {
            }
            if (str7 != null) {
            }
            if (str8 != null) {
            }
            if (str10 != null) {
            }
            str11 = str9;
            if (imageReceiver.y1 != null) {
            }
            String str302222 = str8;
            if (imageReceiver.y1 != null) {
            }
            String str312222 = str7;
            if (vo5Var6 != null) {
            }
            int i92222 = imageReceiver.v0;
            if (vo5Var5 != null) {
            }
        }
        i = i8;
        str = str21;
        z = false;
        z2 = false;
        str2 = imageReceiver.U;
        if (!z) {
            vo5 vo5Var112 = imageReceiver.S;
            o = o(str2, list);
            if (o == null) {
                o = u(str2);
            }
            if (o == null) {
            }
            if (o != null) {
            }
        }
        z3 = z;
        str3 = imageReceiver.c0;
        if (str3 != null) {
        }
        i2 = i;
        z4 = false;
        obj = imageReceiver.h;
        dsb dsbVar222 = imageReceiver.L0;
        vo5Var = imageReceiver.a0;
        str4 = imageReceiver.b0;
        vo5Var2 = imageReceiver.j0;
        String str22222 = imageReceiver.k0;
        vo5Var3 = imageReceiver.S;
        String str23222 = imageReceiver.T;
        if (vo5Var3 == null) {
        }
        vo5Var4 = vo5Var3;
        z5 = false;
        String str2422222 = null;
        String str2522222 = (vo5Var4 == null && vo5Var4.p == 2) ? "mp4" : null;
        if (vo5Var2 == null) {
        }
        str6 = imageReceiver.r0;
        if (str6 == null) {
        }
        if (str2522222 != null) {
        }
        if (str5 == null) {
        }
        boolean z722222 = z4;
        vo5Var5 = vo5Var2;
        boolean z822222 = z5;
        vo5 vo5Var1222222 = vo5Var3;
        str7 = null;
        str8 = null;
        String str2722222 = null;
        String str2822222 = null;
        i3 = 0;
        boolean z922222 = false;
        while (true) {
            i4 = i2;
            if (i3 < 2) {
            }
            i3 = i7 + 1;
            i2 = i4;
            z2 = z10;
            z3 = z6;
            str4 = str20;
        }
        vo5Var6 = vo5Var4;
        str9 = str4;
        boolean z1122222 = z2;
        boolean z1222222 = z3;
        if (vo5Var == null) {
        }
        if (str7 != null) {
        }
        if (str8 != null) {
        }
        if (str10 != null) {
        }
        str11 = str9;
        if (imageReceiver.y1 != null) {
        }
        String str3022222 = str8;
        if (imageReceiver.y1 != null) {
        }
        String str3122222 = str7;
        if (vo5Var6 != null) {
        }
        int i922222 = imageReceiver.v0;
        if (vo5Var5 != null) {
        }
    }

    public final void K(String str, String str2) {
        bo5 bo5Var = this.c;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) bo5Var.j(str);
        if (bitmapDrawable == null) {
            bo5Var = this.b;
            bitmapDrawable = (BitmapDrawable) bo5Var.j(str);
        }
        this.t.put(str, str2);
        if (bitmapDrawable != null) {
            BitmapDrawable bitmapDrawable2 = (BitmapDrawable) bo5Var.j(str2);
            if (bitmapDrawable2 != null && bitmapDrawable2.getBitmap() != null && bitmapDrawable.getBitmap() != null) {
                Bitmap bitmap = bitmapDrawable2.getBitmap();
                Bitmap bitmap2 = bitmapDrawable.getBitmap();
                if (bitmap.getWidth() > bitmap2.getWidth() || bitmap.getHeight() > bitmap2.getHeight()) {
                    bo5Var.s(str);
                }
            }
            this.F = str;
            bo5Var.s(str);
            bo5Var.q(str2, bitmapDrawable);
            this.F = null;
        }
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            hashMap.put(str2, num);
            hashMap.remove(str);
        }
    }

    public final void L(BitmapDrawable bitmapDrawable, String str, boolean z) {
        if (str.endsWith("_nocache")) {
            return;
        }
        if (z) {
            this.b.q(str, bitmapDrawable);
        } else {
            this.c.q(str, bitmapDrawable);
        }
    }

    public final void M(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            L(((qo5) arrayList.get(i)).a, ((qo5) arrayList.get(i)).b, true);
        }
    }

    public final void N(String str) {
        this.a.remove(str);
        this.c.s(str);
        this.b.s(str);
    }

    public final void O(String str, String str2, vo5 vo5Var, boolean z) {
        if (z) {
            pm.h3(new x95((Object) this, str, (Serializable) str2, (Object) vo5Var, (byte) 6));
        } else {
            P(str, str2, vo5Var);
        }
    }

    public final void P(String str, String str2, vo5 vo5Var) {
        for (int i = 0; i < 2; i++) {
            ArrayList arrayList = null;
            if (i == 0) {
                ArrayList arrayList2 = (ArrayList) ((LinkedHashMap) this.c.d).get(str);
                if (arrayList2 != null) {
                    arrayList = new ArrayList(arrayList2);
                }
            } else {
                ArrayList arrayList3 = (ArrayList) ((LinkedHashMap) this.b.d).get(str);
                if (arrayList3 != null) {
                    arrayList = new ArrayList(arrayList3);
                }
            }
            int i2 = jq7.v4;
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String str3 = (String) arrayList.get(i3);
                    String p = tm6.p(str, "@", str3);
                    String str4 = str2 + "@" + str3;
                    K(p, str4);
                    jq7.e().k(i2, p, str4, vo5Var);
                }
            } else {
                K(str, str2);
                jq7.e().k(i2, str, str2, vo5Var);
            }
        }
    }

    public final void Q(boolean z) {
        if (z) {
            this.y--;
        }
        while (this.y < 4) {
            LinkedList linkedList = this.o;
            if (linkedList.isEmpty()) {
                return;
            }
            try {
                ((ho5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                this.y++;
            } catch (Throwable unused) {
                Q(false);
            }
        }
    }

    public final void R(boolean z) {
        if (z) {
            this.x--;
        }
        while (this.x < 4) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                return;
            }
            po5 po5Var = (po5) linkedList.poll();
            if (po5Var != null) {
                po5Var.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                this.x++;
            }
        }
    }

    public final void a(String str, k6g k6gVar) {
        if (str == null || k6gVar == null) {
            return;
        }
        this.A.put(str, k6gVar);
    }

    public final void c(String str) {
        HashMap hashMap = this.C;
        lo5 lo5Var = (lo5) hashMap.get(str);
        if (lo5Var != null) {
            lo5Var.cancel(true);
            hashMap.remove(str);
            this.B.remove(lo5Var);
        }
        Runnable runnable = (Runnable) this.D.get(str);
        if (runnable != null) {
            pm.r(runnable);
        }
        pm.h3(new oc4((Object) this, (Object) null, 0, (byte) 4));
    }

    public final void d(ImageReceiver imageReceiver, boolean z) {
        ArrayList arrayList = imageReceiver.z1;
        HashMap hashMap = t6g.f;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                ArrayList arrayList2 = (ArrayList) entry.getValue();
                int i = 0;
                while (true) {
                    if (i >= arrayList2.size()) {
                        break;
                    }
                    if (((Pair) arrayList2.get(i)).first == imageReceiver) {
                        arrayList2.remove(i);
                        break;
                    }
                    i++;
                }
                if (arrayList2.isEmpty()) {
                    t6g.f.remove(str);
                    break;
                }
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        kp3 kp3Var = this.s;
        if (!isEmpty) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                kp3Var.a((Runnable) arrayList.get(i2));
            }
            arrayList.clear();
        }
        arrayList.add(null);
        kp3Var.b(new xa7((Object) this, z, (Object) imageReceiver, (byte) 25));
    }

    public final void e(Runnable runnable) {
        ((np3) this.p.b).execute(new f65(this, runnable, (byte) 16));
    }

    public final void f() {
        this.b.z(-1, null);
        this.c.z(-1, null);
        this.e.z(-1, null);
    }

    public final void g(final ImageReceiver imageReceiver, final String str, final String str2, final String str3, final vo5 vo5Var, final String str4, final long j, final int i, final int i2, final int i3, final int i4) {
        if (str2 == null || str == null || vo5Var == null) {
            return;
        }
        int z = imageReceiver.z(i2);
        if (z == 0) {
            z = this.G;
            if (i2 == 1) {
                imageReceiver.d0 = z;
            } else if (i2 == 3) {
                imageReceiver.m0 = z;
            } else {
                imageReceiver.V = z;
            }
            int i5 = z + 1;
            this.G = i5;
            if (i5 == Integer.MAX_VALUE) {
                this.G = 0;
            }
        }
        final int i6 = z;
        final boolean z2 = imageReceiver.J0;
        final Object obj = imageReceiver.h;
        final dsb dsbVar = imageReceiver.L0;
        final boolean z3 = imageReceiver.K0;
        final int i7 = imageReceiver.d;
        final boolean z4 = i2 == 0 && imageReceiver.M0;
        Runnable runnable = new Runnable() { // from class: ao5
            /* JADX WARN: Code restructure failed: missing block: B:100:0x0611, code lost:
            
                if (r13.equals(r7) != false) goto L298;
             */
            /* JADX WARN: Code restructure failed: missing block: B:102:0x0617, code lost:
            
                if (uo5.E(r7) == false) goto L299;
             */
            /* JADX WARN: Code restructure failed: missing block: B:103:0x0620, code lost:
            
                r0 = r4;
                r1 = r32;
                r3 = r33;
             */
            /* JADX WARN: Code restructure failed: missing block: B:166:0x0619, code lost:
            
                r0 = r4;
                r1 = r32;
                r3 = r33;
                r15 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:167:0x0604, code lost:
            
                r0 = false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:173:0x05f3, code lost:
            
                if (uo5.E(r7) != false) goto L286;
             */
            /* JADX WARN: Code restructure failed: missing block: B:267:0x056d, code lost:
            
                if (r1.equals(r7) != false) goto L262;
             */
            /* JADX WARN: Code restructure failed: missing block: B:273:0x057a, code lost:
            
                if (r15.exists() == false) goto L269;
             */
            /* JADX WARN: Code restructure failed: missing block: B:92:0x05f5, code lost:
            
                r6.l = 2;
                r6.k = r2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:93:0x05fa, code lost:
            
                if (r7 == null) goto L291;
             */
            /* JADX WARN: Code restructure failed: missing block: B:95:0x0600, code lost:
            
                if (r7.endsWith("pframe") == false) goto L291;
             */
            /* JADX WARN: Code restructure failed: missing block: B:96:0x0602, code lost:
            
                r0 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:97:0x0605, code lost:
            
                r6.c = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:98:0x060b, code lost:
            
                if ("g".equals(r7) != false) goto L298;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0657  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x065c  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x067f A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:13:0x00be A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:159:0x078e  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x0796  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x00cc A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:279:0x0626  */
            /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:311:0x0223  */
            /* JADX WARN: Removed duplicated region for block: B:315:0x0233  */
            /* JADX WARN: Removed duplicated region for block: B:317:0x0237  */
            /* JADX WARN: Removed duplicated region for block: B:330:0x028b  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x02b7  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0347  */
            /* JADX WARN: Type inference failed for: r3v16, types: [op3] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z5;
                long j2;
                boolean z6;
                String str5;
                String str6;
                String str7;
                byte b;
                int i8;
                String str8;
                Object obj2;
                String str9;
                File file;
                boolean z7;
                boolean z8;
                String str10;
                int i9;
                dsb dsbVar2;
                File file2;
                File file3;
                boolean z9;
                File file4;
                String str11;
                uo5 uo5Var;
                byte b2;
                ImageReceiver imageReceiver2;
                String str12;
                int i10;
                String str13;
                long j3;
                File file5;
                boolean z10;
                byte b3;
                byte b4;
                String str14;
                String str15;
                boolean z11;
                File file6;
                long j4;
                String str16;
                int i11;
                String str17;
                String str18;
                File file7;
                File file8;
                io5 io5Var;
                uo5 uo5Var2 = uo5.this;
                byte b5 = i3;
                String str19 = str2;
                String str20 = str;
                int i12 = i6;
                ImageReceiver imageReceiver3 = imageReceiver;
                int i13 = i4;
                String str21 = str4;
                byte b6 = i2;
                vo5 vo5Var2 = vo5Var;
                boolean z12 = z4;
                Object obj3 = obj;
                int i14 = i7;
                dsb dsbVar3 = dsbVar;
                boolean z13 = z2;
                boolean z14 = z3;
                String str22 = str3;
                int i15 = i;
                long j5 = j;
                if (b5 != 2) {
                    io5 io5Var2 = (io5) uo5Var2.g.get(str19);
                    z5 = z13;
                    io5 io5Var3 = (io5) uo5Var2.i.get(str20);
                    io5 io5Var4 = (io5) uo5Var2.k.get(i12);
                    if (io5Var4 != null) {
                        j2 = j5;
                        if (io5Var4 == io5Var3) {
                            int indexOf = io5Var4.v.indexOf(imageReceiver3);
                            if (indexOf != -1) {
                                io5Var4.w.set(indexOf, Integer.valueOf(i13));
                            }
                        } else if (io5Var4 != io5Var2) {
                            io5Var = io5Var2;
                            io5Var4.b(imageReceiver3);
                        } else if (io5Var3 == null) {
                            ArrayList arrayList = io5Var4.v;
                            io5Var = io5Var2;
                            int indexOf2 = arrayList.indexOf(imageReceiver3);
                            if (indexOf2 != -1 && (((Integer) io5Var4.z.get(indexOf2)).intValue() == b6 || (indexOf2 = arrayList.subList(indexOf2 + 1, arrayList.size()).indexOf(imageReceiver3)) != -1)) {
                                io5Var4.w.set(indexOf2, Integer.valueOf(i13));
                                io5Var4.x.set(indexOf2, str20);
                                io5Var4.y.set(indexOf2, str21);
                            }
                            z6 = true;
                            if (!z6 || io5Var3 == null) {
                                i13 = i13;
                            } else {
                                i13 = i13;
                                io5Var3.a(imageReceiver3, str20, str21, b6, i13);
                                z6 = true;
                            }
                            if (!z6 && io5Var != null) {
                                io5Var.a(imageReceiver3, str20, str21, b6, i13);
                                z6 = true;
                            }
                        }
                        io5Var = io5Var2;
                        z6 = true;
                        if (z6) {
                        }
                        i13 = i13;
                        if (!z6) {
                            io5Var.a(imageReceiver3, str20, str21, b6, i13);
                            z6 = true;
                        }
                    } else {
                        io5Var = io5Var2;
                        j2 = j5;
                    }
                    z6 = false;
                    if (z6) {
                    }
                    i13 = i13;
                    if (!z6) {
                    }
                } else {
                    z5 = z13;
                    j2 = j5;
                    z6 = false;
                }
                if (z6) {
                    return;
                }
                String str23 = vo5Var2.g;
                if (str23 != null) {
                    if (str23.startsWith("http") || str23.startsWith("athumb")) {
                        z7 = false;
                        file = null;
                    } else if (str23.startsWith("thumb://")) {
                        int indexOf3 = str23.indexOf(":", 8);
                        if (indexOf3 >= 0) {
                            file = new File(str23.substring(indexOf3 + 1));
                            z7 = true;
                        }
                        file = null;
                        z7 = true;
                    } else {
                        if (str23.startsWith("vthumb://")) {
                            int indexOf4 = str23.indexOf(":", 9);
                            if (indexOf4 >= 0) {
                                file = new File(str23.substring(indexOf4 + 1));
                            }
                            file = null;
                        } else {
                            file = new File(str23);
                        }
                        z7 = true;
                    }
                    str5 = str19;
                    str6 = "_";
                    str7 = str20;
                    b = b6;
                    i8 = i13;
                    str8 = str22;
                    obj2 = obj3;
                    str9 = "athumb";
                } else if (b5 == 0 && z12) {
                    if (obj3 instanceof n57) {
                        n57 n57Var = (n57) obj3;
                        dsb I0 = n57Var.I0();
                        i8 = i13;
                        String str24 = n57Var.k.attachPath;
                        sc4.I(i14);
                        str9 = "athumb";
                        file2 = sc4.P(n57Var.k, false, true);
                        str10 = str24;
                        i9 = n57.Z4(n57Var.k) ? 2 : n57.f5(n57Var.k) ? 1 : n57.s1(n57Var.k) instanceof kec ? 3 : n57.s1(n57Var.k) instanceof zec ? 0 : 4;
                        dsbVar2 = I0;
                        z8 = false;
                    } else {
                        i8 = i13;
                        str9 = "athumb";
                        if (dsbVar3 != null) {
                            sc4.I(i14);
                            File M2 = sc4.M(dsbVar3, null, true, true);
                            int i16 = n57.Y4(dsbVar3) ? 2 : 3;
                            dsbVar2 = dsbVar3;
                            file2 = M2;
                            z8 = true;
                            i9 = i16;
                            str10 = null;
                        } else {
                            z8 = false;
                            str10 = null;
                            i9 = 0;
                            dsbVar2 = null;
                            file2 = null;
                        }
                    }
                    if (dsbVar2 != null) {
                        if (z5) {
                            obj2 = obj3;
                            str7 = str20;
                            File B = sc4.B(4);
                            b = b6;
                            str5 = str19;
                            StringBuilder sb = new StringBuilder("q_");
                            sb.append(dsbVar2.dc_id);
                            sb.append("_");
                            str6 = "_";
                            str8 = str22;
                            file3 = new File(B, tm6.s(sb, dsbVar2.id, ".jpg"));
                            if (file3.exists()) {
                                z9 = true;
                                if (!TextUtils.isEmpty(str10)) {
                                    File file9 = new File(str10);
                                    if (file9.exists()) {
                                        file4 = file9;
                                        if (file4 == null) {
                                            file4 = file2;
                                        }
                                        if (file3 == null) {
                                            String t = sc4.t(null, dsbVar2);
                                            so5 so5Var = (so5) uo5Var2.l.get(t);
                                            if (so5Var == null) {
                                                so5Var = new so5();
                                                so5Var.c = new ArrayList();
                                                so5Var.d = new ArrayList();
                                                so5Var.a = dsbVar2;
                                                so5Var.b = str21;
                                                so5Var.e = z8;
                                                uo5Var2.l.put(t, so5Var);
                                            }
                                            if (!so5Var.c.contains(imageReceiver3)) {
                                                so5Var.c.add(imageReceiver3);
                                                so5Var.d.add(Integer.valueOf(i8));
                                            }
                                            uo5Var2.m.put(i12, t);
                                            if (file4.exists() && z14) {
                                                uo5Var2.r(i9, file4, so5Var);
                                                return;
                                            }
                                            return;
                                        }
                                        file = file3;
                                        z7 = true;
                                        if (b5 != 2) {
                                            return;
                                        }
                                        boolean z15 = vo5Var2.c != null;
                                        io5 io5Var5 = new io5(uo5Var2);
                                        io5Var5.a = imageReceiver3.w != 0;
                                        if (!z12) {
                                            byte b7 = 2;
                                            if (vo5Var2.p == 2) {
                                                str11 = str8;
                                            } else if (n57.G3(vo5Var2.v) || n57.F3(vo5Var2.i, false) || n57.v4(vo5Var2.i) || n57.b5(vo5Var2.i)) {
                                                str11 = str8;
                                                b7 = 2;
                                            } else {
                                                String str25 = vo5Var2.g;
                                                if (str25 != null && !str25.startsWith("vthumb") && !str25.startsWith("thumb")) {
                                                    String x = uo5.x(str25, "jpg");
                                                    if (x.equalsIgnoreCase("webm") || x.equalsIgnoreCase("mp4") || x.equalsIgnoreCase("gif")) {
                                                        str11 = str8;
                                                        io5Var5.l = (byte) 2;
                                                    } else {
                                                        str11 = str8;
                                                        if ("tgs".equals(str11)) {
                                                            io5Var5.l = (byte) 1;
                                                        }
                                                    }
                                                    if (file == null) {
                                                        qnc qncVar = vo5Var2.k;
                                                        j3 = 0;
                                                        if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
                                                            uo5Var = uo5Var2;
                                                            b2 = b5;
                                                            imageReceiver2 = imageReceiver3;
                                                            str14 = "gl";
                                                            str12 = str11;
                                                            i10 = i15;
                                                            str13 = str5;
                                                            str15 = str6;
                                                            z11 = z9;
                                                            file6 = file;
                                                            j4 = 0;
                                                            z10 = true;
                                                        } else {
                                                            cy9 cy9Var = vo5Var2.h;
                                                            if (cy9Var != null) {
                                                                io5Var5.h = cy9Var;
                                                                boolean z16 = cy9Var.b.dc_id == Integer.MIN_VALUE;
                                                                str13 = str5;
                                                                uo5Var = uo5Var2;
                                                                b2 = b5;
                                                                z11 = z9;
                                                                imageReceiver2 = imageReceiver3;
                                                                str14 = "gl";
                                                                str12 = str11;
                                                                file6 = new File(sc4.B(4), str13);
                                                                j4 = 0;
                                                                i10 = i15;
                                                                str15 = str6;
                                                                z10 = z16;
                                                            } else {
                                                                str13 = str5;
                                                                boolean z17 = z7;
                                                                b2 = b5;
                                                                z11 = z9;
                                                                if ("g".equals(str21) || "gl".equals(str21) || uo5.E(str21) || (i15 == 0 && j2 > 0 && vo5Var2.g == null && !z15)) {
                                                                    imageReceiver2 = imageReceiver3;
                                                                    dsb dsbVar4 = vo5Var2.i;
                                                                    if (dsbVar4 != null) {
                                                                        if (dsbVar4 instanceof TLRPC.TL_documentEncrypted) {
                                                                            uo5Var = uo5Var2;
                                                                            file7 = new File(sc4.B(4), str13);
                                                                        } else {
                                                                            uo5Var = uo5Var2;
                                                                            file7 = n57.Y4(dsbVar4) ? new File(sc4.B(2), str13) : new File(sc4.B(3), str13);
                                                                        }
                                                                        if ((uo5.E(str21) || "g".equals(str21) || "gl".equals(str21)) && !file7.exists()) {
                                                                            File B2 = sc4.B(4);
                                                                            str12 = str11;
                                                                            StringBuilder sb2 = new StringBuilder();
                                                                            str14 = "gl";
                                                                            sb2.append(dsbVar4.dc_id);
                                                                            str15 = str6;
                                                                            sb2.append(str15);
                                                                            str17 = str21;
                                                                            i11 = i15;
                                                                            file8 = new File(B2, tm6.s(sb2, dsbVar4.id, ".temp"));
                                                                        } else {
                                                                            i11 = i15;
                                                                            str14 = "gl";
                                                                            str12 = str11;
                                                                            str15 = str6;
                                                                            str17 = str21;
                                                                            file8 = file7;
                                                                        }
                                                                        if (dsbVar4 instanceof bq3) {
                                                                            if (((bq3) dsbVar4).b == null) {
                                                                                z17 = true;
                                                                            }
                                                                            io5Var5.l = (byte) 5;
                                                                        } else if ("application/x-tgsdice".equals(vo5Var2.i.mime_type)) {
                                                                            io5Var5.l = (byte) 1;
                                                                            z17 = true;
                                                                        } else if ("application/x-tgsticker".equals(dsbVar4.mime_type)) {
                                                                            io5Var5.l = (byte) 1;
                                                                        } else if ("application/x-tgwallpattern".equals(dsbVar4.mime_type)) {
                                                                            io5Var5.l = (byte) 3;
                                                                        } else if (sc4.D(vo5Var2.i).endsWith(".svg")) {
                                                                            io5Var5.l = (byte) 3;
                                                                        }
                                                                        j4 = dsbVar4.size;
                                                                        file6 = file8;
                                                                    } else {
                                                                        uo5Var = uo5Var2;
                                                                        i11 = i15;
                                                                        str14 = "gl";
                                                                        str12 = str11;
                                                                        str15 = str6;
                                                                        str17 = str21;
                                                                        if (vo5Var2.v != null) {
                                                                            file6 = new File(sc4.B(3), str13);
                                                                            j4 = 0;
                                                                        } else {
                                                                            i10 = i11;
                                                                            File file10 = i10 == 1 ? new File(sc4.B(4), str13) : new File(sc4.B(0), str13);
                                                                            str21 = str17;
                                                                            if (uo5.E(str17)) {
                                                                                str18 = str14;
                                                                            } else {
                                                                                if ("g".equals(str21)) {
                                                                                    str18 = str14;
                                                                                } else {
                                                                                    str18 = str14;
                                                                                }
                                                                                if (vo5Var2.f != null) {
                                                                                }
                                                                                str14 = str18;
                                                                                file6 = file10;
                                                                                j4 = 0;
                                                                                z10 = z17;
                                                                            }
                                                                            File B3 = sc4.B(4);
                                                                            StringBuilder sb3 = new StringBuilder();
                                                                            str14 = str18;
                                                                            sb3.append(vo5Var2.f.volume_id);
                                                                            sb3.append(str15);
                                                                            file10 = new File(B3, dja.k(sb3, vo5Var2.f.local_id, ".temp"));
                                                                            file6 = file10;
                                                                            j4 = 0;
                                                                            z10 = z17;
                                                                        }
                                                                    }
                                                                    z10 = z17;
                                                                    str21 = str17;
                                                                    i10 = i11;
                                                                } else {
                                                                    file6 = new File(sc4.B(4), str13);
                                                                    if (file6.exists()) {
                                                                        imageReceiver2 = imageReceiver3;
                                                                        i10 = i15;
                                                                        z11 = true;
                                                                    } else {
                                                                        i10 = i15;
                                                                        if (i10 == 2) {
                                                                            imageReceiver2 = imageReceiver3;
                                                                            file6 = new File(sc4.B(4), vd4.r(str13, ".enc"));
                                                                        } else {
                                                                            imageReceiver2 = imageReceiver3;
                                                                        }
                                                                    }
                                                                    dsb dsbVar5 = vo5Var2.i;
                                                                    if (dsbVar5 != null) {
                                                                        if (dsbVar5 instanceof bq3) {
                                                                            if (((bq3) dsbVar5).b == null) {
                                                                                z17 = true;
                                                                            }
                                                                            io5Var5.l = (byte) 5;
                                                                        } else if ("application/x-tgsdice".equals(dsbVar5.mime_type)) {
                                                                            io5Var5.l = (byte) 1;
                                                                            uo5Var = uo5Var2;
                                                                            z10 = true;
                                                                            str14 = "gl";
                                                                            str12 = str11;
                                                                            j4 = 0;
                                                                            str15 = str6;
                                                                        } else if ("application/x-tgsticker".equals(vo5Var2.i.mime_type)) {
                                                                            io5Var5.l = (byte) 1;
                                                                        } else if ("application/x-tgwallpattern".equals(vo5Var2.i.mime_type)) {
                                                                            io5Var5.l = (byte) 3;
                                                                        } else if (sc4.D(vo5Var2.i).endsWith(".svg")) {
                                                                            io5Var5.l = (byte) 3;
                                                                        }
                                                                    }
                                                                    uo5Var = uo5Var2;
                                                                    str14 = "gl";
                                                                    str12 = str11;
                                                                    j4 = 0;
                                                                    z10 = z17;
                                                                    str15 = str6;
                                                                }
                                                            }
                                                        }
                                                        if (str21 != null) {
                                                            String[] split = str21.split(str15);
                                                            int i17 = 0;
                                                            while (i17 < split.length) {
                                                                if (!"g".equals(split[i17])) {
                                                                    str16 = str14;
                                                                    if (str16.equals(split[i17]) || "pframe".equals(split[i17])) {
                                                                        break;
                                                                    }
                                                                    i17++;
                                                                    str14 = str16;
                                                                } else {
                                                                    str16 = str14;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        str16 = str14;
                                                    } else {
                                                        boolean z18 = z7;
                                                        uo5Var = uo5Var2;
                                                        b2 = b5;
                                                        imageReceiver2 = imageReceiver3;
                                                        str12 = str11;
                                                        i10 = i15;
                                                        str13 = str5;
                                                        j3 = 0;
                                                        file5 = file;
                                                        z10 = z18;
                                                        b3 = b;
                                                    }
                                                    io5Var5.m = b3;
                                                    String str26 = str7;
                                                    io5Var5.d = str26;
                                                    io5Var5.n = i10;
                                                    io5Var5.f = str21;
                                                    io5Var5.i = vo5Var2;
                                                    String str27 = str12;
                                                    io5Var5.g = str27;
                                                    io5Var5.o = i14;
                                                    Object obj4 = obj2;
                                                    io5Var5.j = obj4;
                                                    b4 = vo5Var2.p;
                                                    if (b4 != 0) {
                                                        io5Var5.l = b4;
                                                    }
                                                    if (i10 == 2) {
                                                        Pattern pattern = sc4.M;
                                                        io5Var5.r = new File(a.b.getCacheDir(), vd4.r(str13, ".enc.key"));
                                                    }
                                                    int i18 = i10;
                                                    ImageReceiver imageReceiver4 = imageReceiver2;
                                                    io5Var5.a(imageReceiver4, str26, str21, b3, i8);
                                                    if (!z10 || z9 || file5.exists()) {
                                                        uo5 uo5Var3 = uo5Var;
                                                        io5Var5.p = file5;
                                                        io5Var5.i = vo5Var2;
                                                        io5Var5.u = new jo5(uo5Var3, io5Var5);
                                                        uo5Var3.i.put(str26, io5Var5);
                                                        uo5Var3.j.add(uo5.j(str26));
                                                        if (b2 != 0) {
                                                            uo5Var3.q.b(io5Var5.u);
                                                            return;
                                                        }
                                                        bw2 bw2Var = uo5Var3.p;
                                                        jo5 jo5Var = io5Var5.u;
                                                        boolean z19 = io5Var5.a;
                                                        if (!z19) {
                                                            bw2Var.getClass();
                                                            jo5Var = new op3(z19 ? 1 : 0, jo5Var);
                                                        }
                                                        ((np3) bw2Var.b).execute(jo5Var);
                                                        io5Var5.b = jo5Var;
                                                        return;
                                                    }
                                                    io5Var5.e = str13;
                                                    uo5 uo5Var4 = uo5Var;
                                                    uo5Var4.g.put(str13, io5Var5);
                                                    if (io5Var5.c) {
                                                        uo5Var4.h.put(str13, io5Var5);
                                                    }
                                                    String str28 = vo5Var2.g;
                                                    if (str28 != null) {
                                                        io5Var5.q = new File(sc4.B(4), vd4.r(Utilities.a(str28), "_temp.jpg"));
                                                        io5Var5.p = file5;
                                                        if (vo5Var2.g.startsWith(str9)) {
                                                            ho5 ho5Var = new ho5(uo5Var4, io5Var5);
                                                            io5Var5.s = ho5Var;
                                                            uo5Var4.o.add(ho5Var);
                                                            uo5Var4.Q(false);
                                                            return;
                                                        }
                                                        po5 po5Var = new po5(uo5Var4, io5Var5, j2);
                                                        io5Var5.t = po5Var;
                                                        uo5Var4.n.add(po5Var);
                                                        uo5Var4.R(false);
                                                        return;
                                                    }
                                                    long j6 = j2;
                                                    byte b8 = b2 != 0 ? (byte) 3 : imageReceiver4.w;
                                                    if (vo5Var2.f != null) {
                                                        sc4.I(i14).Y(vo5Var2, obj4, str27, b8, (i18 != 0 || (j6 > j3 && vo5Var2.c == null)) ? i18 : 1);
                                                    } else {
                                                        byte b9 = b8;
                                                        if (vo5Var2.i != null) {
                                                            sc4.I(i14).a0(vo5Var2.i, obj4, b9, i18);
                                                        } else if (vo5Var2.h != null) {
                                                            sc4 I2 = sc4.I(i14);
                                                            cy9 cy9Var2 = vo5Var2.h;
                                                            if (cy9Var2 != null) {
                                                                I2.Z(null, cy9Var2, null, null, null, null, null, 0L, b9, 1);
                                                            }
                                                        } else if (vo5Var2.v != null) {
                                                            sc4.I(i14).Z(null, null, vo5Var2.v, null, null, null, null, 0L, b9, i18);
                                                        }
                                                    }
                                                    if (imageReceiver4.r) {
                                                        uo5Var4.w.put(io5Var5.d, 0);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            io5Var5.l = b7;
                                            if (file == null) {
                                            }
                                            io5Var5.m = b3;
                                            String str262 = str7;
                                            io5Var5.d = str262;
                                            io5Var5.n = i10;
                                            io5Var5.f = str21;
                                            io5Var5.i = vo5Var2;
                                            String str272 = str12;
                                            io5Var5.g = str272;
                                            io5Var5.o = i14;
                                            Object obj42 = obj2;
                                            io5Var5.j = obj42;
                                            b4 = vo5Var2.p;
                                            if (b4 != 0) {
                                            }
                                            if (i10 == 2) {
                                            }
                                            int i182 = i10;
                                            ImageReceiver imageReceiver42 = imageReceiver2;
                                            io5Var5.a(imageReceiver42, str262, str21, b3, i8);
                                            if (z10) {
                                            }
                                            uo5 uo5Var32 = uo5Var;
                                            io5Var5.p = file5;
                                            io5Var5.i = vo5Var2;
                                            io5Var5.u = new jo5(uo5Var32, io5Var5);
                                            uo5Var32.i.put(str262, io5Var5);
                                            uo5Var32.j.add(uo5.j(str262));
                                            if (b2 != 0) {
                                            }
                                        }
                                        str11 = str8;
                                        if (file == null) {
                                        }
                                        io5Var5.m = b3;
                                        String str2622 = str7;
                                        io5Var5.d = str2622;
                                        io5Var5.n = i10;
                                        io5Var5.f = str21;
                                        io5Var5.i = vo5Var2;
                                        String str2722 = str12;
                                        io5Var5.g = str2722;
                                        io5Var5.o = i14;
                                        Object obj422 = obj2;
                                        io5Var5.j = obj422;
                                        b4 = vo5Var2.p;
                                        if (b4 != 0) {
                                        }
                                        if (i10 == 2) {
                                        }
                                        int i1822 = i10;
                                        ImageReceiver imageReceiver422 = imageReceiver2;
                                        io5Var5.a(imageReceiver422, str2622, str21, b3, i8);
                                        if (z10) {
                                        }
                                        uo5 uo5Var322 = uo5Var;
                                        io5Var5.p = file5;
                                        io5Var5.i = vo5Var2;
                                        io5Var5.u = new jo5(uo5Var322, io5Var5);
                                        uo5Var322.i.put(str2622, io5Var5);
                                        uo5Var322.j.add(uo5.j(str2622));
                                        if (b2 != 0) {
                                        }
                                    }
                                }
                                file4 = null;
                                if (file4 == null) {
                                }
                                if (file3 == null) {
                                }
                            }
                        } else {
                            str5 = str19;
                            str6 = "_";
                            str7 = str20;
                            b = b6;
                            str8 = str22;
                            obj2 = obj3;
                        }
                        z9 = false;
                        file3 = null;
                        if (!TextUtils.isEmpty(str10)) {
                        }
                        file4 = null;
                        if (file4 == null) {
                        }
                        if (file3 == null) {
                        }
                    } else {
                        str5 = str19;
                        str6 = "_";
                        str7 = str20;
                        b = b6;
                        str8 = str22;
                        obj2 = obj3;
                        file = null;
                        z7 = true;
                    }
                } else {
                    str5 = str19;
                    str6 = "_";
                    str7 = str20;
                    b = b6;
                    i8 = i13;
                    str8 = str22;
                    obj2 = obj3;
                    str9 = "athumb";
                    file = null;
                    z7 = false;
                }
                z9 = false;
                if (b5 != 2) {
                }
            }
        };
        this.s.c(runnable, imageReceiver.w == 0 ? 0L : 1L);
        imageReceiver.z1.add(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0153, code lost:
    
        if (r2.canWrite() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x014d, code lost:
    
        if (r2.mkdirs() != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03c3 A[Catch: Exception -> 0x03d6, TRY_LEAVE, TryCatch #3 {Exception -> 0x03d6, blocks: (B:97:0x03a6, B:99:0x03b4, B:101:0x03ba, B:103:0x03c3), top: B:96:0x03a6, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0187 A[Catch: Exception -> 0x03f1, TryCatch #6 {Exception -> 0x03f1, blocks: (B:8:0x0047, B:10:0x0053, B:12:0x0061, B:16:0x006e, B:18:0x009c, B:21:0x009f, B:23:0x00ab, B:26:0x00b4, B:28:0x00b7, B:30:0x00bb, B:32:0x00d7, B:36:0x00da, B:198:0x011a, B:44:0x017c, B:46:0x0187, B:49:0x0190, B:51:0x0193, B:53:0x0197, B:55:0x019c, B:56:0x01a1, B:58:0x01a6, B:62:0x01ab, B:63:0x01b0, B:65:0x01b6, B:66:0x01bd, B:68:0x01c4, B:70:0x01cc, B:72:0x01d4, B:75:0x01e0, B:77:0x01eb, B:81:0x01ee, B:168:0x0367, B:170:0x0326, B:172:0x02e5, B:174:0x02a4, B:176:0x0264, B:85:0x036c, B:106:0x03d7, B:108:0x03a3, B:109:0x03e4, B:178:0x0230, B:201:0x0117, B:39:0x0128, B:41:0x0130, B:43:0x0174, B:179:0x013c, B:181:0x0142, B:184:0x014f, B:186:0x0155, B:187:0x0149, B:208:0x03db, B:210:0x03df, B:114:0x01ff, B:116:0x020f, B:118:0x0215, B:120:0x021c, B:97:0x03a6, B:99:0x03b4, B:101:0x03ba, B:103:0x03c3, B:159:0x0329, B:161:0x033b, B:163:0x0342, B:165:0x0351, B:150:0x02e8, B:152:0x02fa, B:154:0x0301, B:156:0x0310, B:141:0x02a7, B:143:0x02b9, B:145:0x02c0, B:147:0x02cf, B:132:0x0267, B:134:0x0279, B:136:0x027f, B:138:0x028e, B:123:0x0233, B:125:0x0243, B:127:0x0249, B:129:0x0250, B:88:0x0372, B:90:0x0380, B:92:0x0386, B:94:0x038f), top: B:7:0x0047, inners: #0, #3, #7, #8, #9, #10, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x038f A[Catch: Exception -> 0x03a2, TRY_LEAVE, TryCatch #12 {Exception -> 0x03a2, blocks: (B:88:0x0372, B:90:0x0380, B:92:0x0386, B:94:0x038f), top: B:87:0x0372, outer: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SparseArray h() {
        File file;
        File file2;
        File file3;
        File file4;
        File[] externalFilesDirs;
        SparseArray sparseArray = new SparseArray();
        File F0 = pm.F0();
        if (!F0.isDirectory()) {
            try {
                F0.mkdirs();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        pm.H(new File(F0, ".nomedia"));
        sparseArray.put(4, F0);
        if (i21.a) {
            xc4.b("cache path = " + F0);
        }
        s98.q(yda.c0, new StringBuilder("selected SD card = "));
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                ArrayList arrayList = null;
                if (!TextUtils.isEmpty(yda.c0)) {
                    ArrayList g1 = pm.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file5 = (File) g1.get(i);
                        xc4.b("root dir " + i + " " + file5);
                        if (file5.getAbsolutePath().startsWith(yda.c0)) {
                            externalStorageDirectory = file5;
                            break;
                        }
                        i++;
                    }
                    if (!externalStorageDirectory.getAbsolutePath().startsWith(yda.c0) && (externalFilesDirs = a.b.getExternalFilesDirs(null)) != null) {
                        for (int i2 = 0; i2 < externalFilesDirs.length; i2++) {
                            if (externalFilesDirs[i2] != null) {
                                xc4.b("dirsDebug " + i2 + " " + externalFilesDirs[i2]);
                            }
                        }
                    }
                }
                xc4.b("external storage = " + externalStorageDirectory);
                if (Build.VERSION.SDK_INT >= 30) {
                    try {
                        if (a.b.getExternalMediaDirs().length > 0) {
                            File A = A();
                            try {
                                file = new File(A, "Telegram");
                            } catch (Exception e2) {
                                file = A;
                                e = e2;
                            }
                            try {
                                file.mkdirs();
                            } catch (Exception e3) {
                                e = e3;
                                xc4.g(e, true);
                                file2 = new File(a.b.getExternalFilesDir(null), "Telegram");
                                this.H = file2;
                                file2.mkdirs();
                                if (!this.H.isDirectory()) {
                                }
                                if (this.H.isDirectory()) {
                                }
                                if (file != null) {
                                    try {
                                        file4 = new File(file, "Telegram Images");
                                        file4.mkdir();
                                        if (file4.isDirectory()) {
                                            sparseArray.put(100, file4);
                                            if (i21.a) {
                                            }
                                        }
                                    } catch (Exception e4) {
                                        xc4.g(e4, true);
                                    }
                                    try {
                                        file3 = new File(file, "Telegram Video");
                                        file3.mkdir();
                                        if (file3.isDirectory()) {
                                            sparseArray.put(101, file3);
                                            if (i21.a) {
                                            }
                                        }
                                    } catch (Exception e5) {
                                        xc4.g(e5, true);
                                    }
                                }
                                Utilities.e.b(new ph6((byte) 28));
                                return sparseArray;
                            }
                        } else {
                            file = null;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        file = null;
                    }
                    file2 = new File(a.b.getExternalFilesDir(null), "Telegram");
                    this.H = file2;
                } else {
                    if (TextUtils.isEmpty(yda.c0) || !externalStorageDirectory.getAbsolutePath().startsWith(yda.c0)) {
                        if (externalStorageDirectory.exists()) {
                            if (externalStorageDirectory.isDirectory()) {
                            }
                            xc4.b("can't write to this directory = " + externalStorageDirectory + " use files dir");
                            externalStorageDirectory = a.b.getExternalFilesDir(null);
                        }
                    }
                    file2 = new File(externalStorageDirectory, "Telegram");
                    this.H = file2;
                    file = null;
                }
                file2.mkdirs();
                if (!this.H.isDirectory()) {
                    File[] externalFilesDirs2 = a.b.getExternalFilesDirs(null);
                    if (externalFilesDirs2 != null) {
                        for (int i3 = 0; i3 < externalFilesDirs2.length; i3++) {
                            File file6 = externalFilesDirs2[i3];
                            if (file6 != null) {
                                file6.getAbsolutePath();
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(externalFilesDirs2[i3]);
                            }
                        }
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.add(Environment.getExternalStorageDirectory());
                    }
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            break;
                        }
                        File file7 = (File) arrayList.get(i4);
                        if (file7 != null && !TextUtils.isEmpty(yda.c0) && file7.getAbsolutePath().startsWith(yda.c0)) {
                            File file8 = new File(file7, "Telegram");
                            this.H = file8;
                            file8.mkdirs();
                            break;
                        }
                        i4++;
                    }
                }
                if (this.H.isDirectory()) {
                    try {
                        File file9 = new File(this.H, "Telegram Images");
                        file9.mkdir();
                        if (file9.isDirectory() && b(F0, file9, 0)) {
                            sparseArray.put(0, file9);
                            if (i21.a) {
                                xc4.b("image path = " + file9);
                            }
                        }
                    } catch (Exception e7) {
                        xc4.g(e7, true);
                    }
                    try {
                        File file10 = new File(this.H, "Telegram Video");
                        file10.mkdir();
                        if (file10.isDirectory() && b(F0, file10, 2)) {
                            sparseArray.put(2, file10);
                            if (i21.a) {
                                xc4.b("video path = " + file10);
                            }
                        }
                    } catch (Exception e8) {
                        xc4.g(e8, true);
                    }
                    try {
                        File file11 = new File(this.H, "Telegram Audio");
                        file11.mkdir();
                        if (file11.isDirectory() && b(F0, file11, 1)) {
                            pm.H(new File(file11, ".nomedia"));
                            sparseArray.put(1, file11);
                            if (i21.a) {
                                xc4.b("audio path = " + file11);
                            }
                        }
                    } catch (Exception e9) {
                        xc4.g(e9, true);
                    }
                    try {
                        File file12 = new File(this.H, "Telegram Documents");
                        file12.mkdir();
                        if (file12.isDirectory() && b(F0, file12, 3)) {
                            pm.H(new File(file12, ".nomedia"));
                            sparseArray.put(3, file12);
                            if (i21.a) {
                                xc4.b("documents path = " + file12);
                            }
                        }
                    } catch (Exception e10) {
                        xc4.g(e10, true);
                    }
                    try {
                        File file13 = new File(this.H, "Telegram Files");
                        file13.mkdir();
                        if (file13.isDirectory() && b(F0, file13, 5)) {
                            pm.H(new File(file13, ".nomedia"));
                            sparseArray.put(5, file13);
                            if (i21.a) {
                                xc4.b("files path = " + file13);
                            }
                        }
                    } catch (Exception e11) {
                        xc4.g(e11, true);
                    }
                    try {
                        File file14 = new File(this.H, "Telegram Stories");
                        file14.mkdir();
                        if (file14.isDirectory() && b(F0, file14, 6)) {
                            pm.H(new File(file14, ".nomedia"));
                            sparseArray.put(6, file14);
                            if (i21.a) {
                                xc4.b("stories path = " + file14);
                            }
                        }
                    } catch (Exception e12) {
                        xc4.g(e12, true);
                    }
                }
                if (file != null && file.isDirectory()) {
                    file4 = new File(file, "Telegram Images");
                    file4.mkdir();
                    if (file4.isDirectory() && b(F0, file4, 0)) {
                        sparseArray.put(100, file4);
                        if (i21.a) {
                            xc4.b("image path = " + file4);
                        }
                    }
                    file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (file3.isDirectory() && b(F0, file3, 2)) {
                        sparseArray.put(101, file3);
                        if (i21.a) {
                            xc4.b("video path = " + file3);
                        }
                    }
                }
            } else if (i21.a) {
                xc4.b("this Android can't rename files");
            }
            Utilities.e.b(new ph6((byte) 28));
        } catch (Exception e13) {
            xc4.g(e13, true);
        }
        return sparseArray;
    }

    public final boolean l(String str) {
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            return true;
        }
        if (num.intValue() == 1) {
            hashMap.remove(str);
            return true;
        }
        hashMap.put(str, Integer.valueOf(num.intValue() - 1));
        return false;
    }

    public final void r(int i, File file, so5 so5Var) {
        if ((i == 0 || i == 2 || i == 3) && file != null) {
            if (((to5) this.v.get(sc4.t(null, so5Var.a))) == null) {
                this.r.b(new to5(this, i, file, so5Var));
            }
        }
    }

    public final Float s(String str) {
        long[] jArr;
        if (str == null || (jArr = (long[]) this.u.get(str)) == null) {
            return null;
        }
        long j = jArr[1];
        return j == 0 ? Float.valueOf(0.0f) : Float.valueOf(Math.min(1.0f, jArr[0] / j));
    }

    public final long[] t(String str) {
        if (str == null) {
            return null;
        }
        return (long[]) this.u.get(str);
    }

    public final BitmapDrawable u(String str) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e.j(str);
        if (!(bitmapDrawable instanceof tn)) {
            return bitmapDrawable;
        }
        tn tnVar = (tn) bitmapDrawable;
        if (!tnVar.g0 && tnVar.I0 < 15) {
            return bitmapDrawable;
        }
        this.e.s(str);
        return null;
    }

    public final BitmapDrawable v(String str) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.c.j(str);
        if (bitmapDrawable == null) {
            bitmapDrawable = (BitmapDrawable) this.b.j(str);
        }
        if (bitmapDrawable == null) {
            bitmapDrawable = (BitmapDrawable) this.d.j(str);
        }
        return bitmapDrawable == null ? u(str) : bitmapDrawable;
    }

    public final BitmapDrawable y(TLObject tLObject) {
        String str = null;
        if (tLObject == null) {
            return null;
        }
        if (tLObject instanceof TLRPC.FileLocation) {
            TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) tLObject;
            str = fileLocation.volume_id + "_" + fileLocation.local_id;
        } else if (tLObject instanceof dsb) {
            dsb dsbVar = (dsb) tLObject;
            str = dsbVar.dc_id + "_" + dsbVar.id;
        } else if (tLObject instanceof cy9) {
            ktc ktcVar = ((cy9) tLObject).b;
            str = ktcVar.dc_id + "_" + ktcVar.id;
        } else if (tLObject instanceof k6g) {
            str = Utilities.a(((k6g) tLObject).a);
        }
        return v(str + "@50_50");
    }
}
