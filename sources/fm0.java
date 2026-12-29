// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fm0 {
    public static int A;
    public static wq B;
    public static boolean v;
    public static volatile boolean x;
    public static ThreadPoolExecutor z;
    public final dm0 a;
    public final int b;
    public final int c;
    public final AtomicInteger d = new AtomicInteger(0);
    public final ArrayList e;
    public final boolean f;
    public byte[] g;
    public final Object h;
    public int i;
    public boolean j;
    public volatile boolean k;
    public final byte l;
    public final File m;
    public int n;
    public final AtomicBoolean o;
    public final o1 p;
    public volatile boolean q;
    public volatile boolean r;
    public RandomAccessFile s;
    public BitmapFactory.Options t;
    public Bitmap u;
    public static final ConcurrentHashMap w = new ConcurrentHashMap();
    public static final int y = Utilities.j(Runtime.getRuntime().availableProcessors() - 2, 6, 1);

    public fm0(File file, dm0 dm0Var, cm0 cm0Var, int i, int i2, boolean z2, int i3) {
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.h = new Object();
        this.o = new AtomicBoolean(false);
        this.p = new o1(this, (byte) 10);
        this.a = dm0Var;
        this.b = i;
        this.c = i2;
        this.l = cm0Var.a;
        String name = file.getName();
        if (z == null) {
            int i4 = y;
            z = new ThreadPoolExecutor(i4, i4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        File file2 = new File(pg4.k(4), "acache");
        if (!v) {
            file2.mkdir();
            v = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append("_");
        sb.append(i);
        sb.append("_");
        sb.append(i2);
        sb.append(z2 ? "_nolimit" : " ");
        File file3 = new File(file2, h50.k(sb, i3 != 0 ? mob.j(i3, "_fitz") : "", ".pcache2"));
        this.m = file3;
        this.f = i < nm.M(60.0f) && i2 < nm.M(60.0f);
        if (apa.o() < 2) {
            this.k = false;
            this.q = false;
            return;
        }
        this.k = file3.exists();
        if (!this.k) {
            return;
        }
        try {
            try {
                randomAccessFile = new RandomAccessFile(file3, "r");
                try {
                    this.q = randomAccessFile.readBoolean();
                    if (this.q && arrayList.isEmpty()) {
                        randomAccessFile.seek(randomAccessFile.readInt());
                        int readInt = randomAccessFile.readInt();
                        e(randomAccessFile, readInt > 10000 ? 0 : readInt);
                        if (arrayList.size() == 0) {
                            this.q = false;
                            this.k = false;
                            file3.delete();
                        } else {
                            if (this.s != randomAccessFile) {
                                b();
                            }
                            this.s = randomAccessFile;
                        }
                    }
                    if (this.s != randomAccessFile) {
                        randomAccessFile.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        this.m.delete();
                        this.k = false;
                        if (this.s == randomAccessFile || randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.close();
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void a(CountDownLatch[] countDownLatchArr) {
        for (CountDownLatch countDownLatch : countDownLatchArr) {
            if (countDownLatch != null) {
                boolean z2 = false;
                while (true) {
                    try {
                        countDownLatch.await();
                        break;
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void d() {
        int i = A - 1;
        A = i;
        if (i <= 0) {
            A = 0;
            ic9.V0.postRunnable(new sd((byte) 9));
        }
    }

    public final void b() {
        RandomAccessFile randomAccessFile = this.s;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0104, code lost:
    
        a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x010b, code lost:
    
        if (r2.get() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x010d, code lost:
    
        r2.set(true);
        a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0115, code lost:
    
        r0 = (int) r6.length();
        java.util.Collections.sort(r7, j$.util.Comparator$-CC.comparingInt(new tn(2)));
        r15[0].b();
        r3 = r7.size();
        r15[0].d(r3);
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x013a, code lost:
    
        if (r4 >= r7.size()) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x013c, code lost:
    
        r15[0].d(((em0) r7.get(r4)).c);
        r15[0].d(((em0) r7.get(r4)).b);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0159, code lost:
    
        r6.write(r15[0].a, 0, (r3 << 3) + 4);
        r15[0].b();
        r6.seek(0);
        r6.writeBoolean(true);
        r6.writeInt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0174, code lost:
    
        r2.set(true);
        a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x017a, code lost:
    
        r6.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0085 A[Catch: IOException -> 0x01fb, FileNotFoundException -> 0x0200, all -> 0x020a, TryCatch #15 {FileNotFoundException -> 0x0200, IOException -> 0x01fb, blocks: (B:3:0x0002, B:21:0x004b, B:34:0x0061, B:42:0x006f, B:51:0x0078, B:53:0x0085, B:54:0x008c, B:105:0x010d, B:113:0x0174, B:116:0x017d, B:96:0x01f1, B:99:0x01fa, B:131:0x01dd), top: B:2:0x0002, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        RandomAccessFile randomAccessFile;
        wq wqVar;
        Bitmap[] bitmapArr;
        xu5[] xu5VarArr;
        ArrayList arrayList;
        CountDownLatch[] countDownLatchArr;
        AtomicBoolean atomicBoolean;
        CountDownLatch[] countDownLatchArr2;
        int i;
        CountDownLatch countDownLatch;
        RandomAccessFile randomAccessFile2;
        try {
            try {
                try {
                    if (this.m.exists()) {
                        RandomAccessFile randomAccessFile3 = null;
                        try {
                            try {
                                randomAccessFile2 = new RandomAccessFile(this.m, "r");
                                try {
                                    this.q = randomAccessFile2.readBoolean();
                                } catch (Throwable unused) {
                                    randomAccessFile3 = randomAccessFile2;
                                    try {
                                        this.m.delete();
                                    } catch (Throwable unused2) {
                                    }
                                    if (this.s != randomAccessFile3 && randomAccessFile3 != null) {
                                        randomAccessFile3.close();
                                    }
                                    randomAccessFile = new RandomAccessFile(this.m, "rw");
                                    wqVar = B;
                                    if (wqVar == null) {
                                    }
                                    wqVar.b(this.c, this.b);
                                    wq wqVar2 = B;
                                    bitmapArr = (Bitmap[]) wqVar2.d;
                                    xu5VarArr = (xu5[]) wqVar2.c;
                                    CountDownLatch[] countDownLatchArr3 = new CountDownLatch[y];
                                    arrayList = new ArrayList();
                                    countDownLatchArr = countDownLatchArr3;
                                    atomicBoolean = new AtomicBoolean(false);
                                    randomAccessFile.writeBoolean(false);
                                    randomAccessFile.writeInt(0);
                                    this.a.b();
                                    int i2 = 0;
                                    i = 0;
                                    while (true) {
                                        countDownLatch = countDownLatchArr[i];
                                        if (countDownLatch != null) {
                                        }
                                        if (!this.o.get()) {
                                            break;
                                        } else {
                                            break;
                                        }
                                        countDownLatchArr = countDownLatchArr2;
                                    }
                                    countDownLatchArr2 = countDownLatchArr;
                                    boolean z2 = z21.a;
                                    ug4.b("cancelled cache generation");
                                    atomicBoolean.set(true);
                                    a(countDownLatchArr2);
                                    randomAccessFile.close();
                                    return;
                                }
                            } catch (Throwable unused3) {
                            }
                        } catch (Throwable unused4) {
                        }
                        if (this.q) {
                            this.e.clear();
                            randomAccessFile2.seek(randomAccessFile2.readInt());
                            int readInt = randomAccessFile2.readInt();
                            if (readInt > 10000) {
                                readInt = 0;
                            }
                            if (readInt > 0) {
                                e(randomAccessFile2, readInt);
                                randomAccessFile2.seek(0L);
                                if (this.s != randomAccessFile2) {
                                    b();
                                }
                                this.s = randomAccessFile2;
                                this.k = true;
                                if (this.s != randomAccessFile2) {
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused5) {
                                    }
                                }
                                return;
                            }
                            this.k = false;
                            this.q = false;
                        }
                        if (!this.q) {
                            this.m.delete();
                        }
                        if (this.s != randomAccessFile2) {
                            randomAccessFile2.close();
                        }
                    }
                    randomAccessFile.writeBoolean(false);
                    randomAccessFile.writeInt(0);
                    this.a.b();
                    int i22 = 0;
                    i = 0;
                    while (true) {
                        countDownLatch = countDownLatchArr[i];
                        if (countDownLatch != null) {
                            boolean z3 = false;
                            while (true) {
                                try {
                                    countDownLatch.await();
                                    break;
                                } catch (InterruptedException unused6) {
                                    z3 = true;
                                }
                            }
                            if (z3) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        if (!this.o.get() || atomicBoolean.get()) {
                            break;
                        }
                        CountDownLatch[] countDownLatchArr4 = countDownLatchArr;
                        try {
                            Bitmap bitmap = bitmapArr[i];
                            try {
                                xu5 xu5Var = xu5VarArr[i];
                                if (bitmap == null || bitmap.isRecycled() || xu5Var == null) {
                                    countDownLatchArr2 = countDownLatchArr4;
                                    atomicBoolean.set(true);
                                } else {
                                    int a = this.a.a(bitmap);
                                    if (a == -1) {
                                        atomicBoolean.set(true);
                                        countDownLatchArr2 = countDownLatchArr4;
                                    } else {
                                        if (a != 1) {
                                            break;
                                        }
                                        countDownLatchArr2 = countDownLatchArr4;
                                        try {
                                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                                            countDownLatchArr2[i] = countDownLatch2;
                                            z.execute(new am0(this, atomicBoolean, bitmap, xu5Var, i22, randomAccessFile, arrayList, countDownLatch2));
                                            int i3 = i + 1;
                                            i22++;
                                            i = i3 >= y ? 0 : i3;
                                            this.d.set(i22);
                                        } catch (Throwable th) {
                                            th = th;
                                            atomicBoolean.set(true);
                                            a(countDownLatchArr2);
                                            try {
                                                randomAccessFile.close();
                                            } catch (Exception unused7) {
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                countDownLatchArr = countDownLatchArr2;
                            } catch (Throwable th2) {
                                th = th2;
                                countDownLatchArr2 = countDownLatchArr4;
                                atomicBoolean.set(true);
                                a(countDownLatchArr2);
                                randomAccessFile.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            countDownLatchArr2 = countDownLatchArr4;
                        }
                    }
                    countDownLatchArr2 = countDownLatchArr;
                    boolean z22 = z21.a;
                    ug4.b("cancelled cache generation");
                    atomicBoolean.set(true);
                    a(countDownLatchArr2);
                    randomAccessFile.close();
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    countDownLatchArr2 = countDownLatchArr;
                }
                randomAccessFile = new RandomAccessFile(this.m, "rw");
                wqVar = B;
                if (wqVar == null) {
                    wqVar = new wq((byte) 1);
                    B = wqVar;
                }
                wqVar.b(this.c, this.b);
                wq wqVar22 = B;
                bitmapArr = (Bitmap[]) wqVar22.d;
                xu5VarArr = (xu5[]) wqVar22.c;
                CountDownLatch[] countDownLatchArr32 = new CountDownLatch[y];
                arrayList = new ArrayList();
                countDownLatchArr = countDownLatchArr32;
                atomicBoolean = new AtomicBoolean(false);
            } finally {
                this.a.c();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.e.clear();
        this.e.addAll(arrayList);
        b();
        this.s = new RandomAccessFile(this.m, "r");
        this.q = true;
        this.k = true;
    }

    public final void e(RandomAccessFile randomAccessFile, int i) {
        if (i != 0) {
            byte[] bArr = new byte[i << 3];
            randomAccessFile.read(bArr);
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            for (int i2 = 0; i2 < i; i2++) {
                em0 em0Var = new em0(i2);
                em0Var.c = wrap.getInt();
                em0Var.b = wrap.getInt();
                this.e.add(em0Var);
            }
        }
    }

    public final byte[] f(em0 em0Var) {
        boolean z2 = this.f && Thread.currentThread().getName().startsWith("DispatchQueuePoolThreadSafety_");
        byte[] bArr = z2 ? (byte[]) w.get(Thread.currentThread()) : this.g;
        if (bArr != null && bArr.length >= em0Var.b) {
            return bArr;
        }
        byte[] bArr2 = new byte[(int) (em0Var.b * 1.3f)];
        if (!z2) {
            this.g = bArr2;
            return bArr2;
        }
        w.put(Thread.currentThread(), bArr2);
        if (!x) {
            x = true;
            nm.i3(this.p, 5000L);
        }
        return bArr2;
    }

    public final int g(int i, Bitmap bitmap) {
        RandomAccessFile randomAccessFile;
        BitmapFactory.Options options;
        if (!this.j) {
            RandomAccessFile randomAccessFile2 = null;
            try {
                if (this.q || this.k) {
                    if (!this.q || (randomAccessFile = this.s) == null) {
                        randomAccessFile = new RandomAccessFile(this.m, "r");
                        try {
                            this.q = randomAccessFile.readBoolean();
                            if (this.q && this.e.isEmpty()) {
                                randomAccessFile.seek(randomAccessFile.readInt());
                                e(randomAccessFile, randomAccessFile.readInt());
                            }
                            if (this.e.size() == 0) {
                                this.q = false;
                            }
                            if (!this.q) {
                                randomAccessFile.close();
                                return -1;
                            }
                        } catch (FileNotFoundException unused) {
                            randomAccessFile2 = randomAccessFile;
                            if (this.j && randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            return -1;
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile2 = randomAccessFile;
                            ug4.g(th, false);
                            int i2 = this.n + 1;
                            this.n = i2;
                            if (i2 > 10) {
                                this.j = true;
                            }
                            if (this.j) {
                                randomAccessFile2.close();
                            }
                            return -1;
                        }
                    }
                    if (this.e.size() != 0) {
                        em0 em0Var = (em0) this.e.get(Utilities.j(i, this.e.size() - 1, 0));
                        randomAccessFile.seek(em0Var.c);
                        byte[] f = f(em0Var);
                        randomAccessFile.readFully(f, 0, em0Var.b);
                        if (this.r) {
                            this.s = null;
                            randomAccessFile.close();
                        } else {
                            if (this.s != randomAccessFile) {
                                b();
                            }
                            this.s = randomAccessFile;
                        }
                        if (this.t == null) {
                            this.t = new BitmapFactory.Options();
                        }
                        boolean z2 = bitmap.getConfig() == Bitmap.Config.ALPHA_8;
                        if (z2) {
                            Bitmap bitmap2 = this.u;
                            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || this.u.getHeight() != bitmap.getHeight()) {
                                this.u = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                            }
                            options = this.t;
                            options.inBitmap = this.u;
                        } else {
                            options = this.t;
                            options.inBitmap = bitmap;
                        }
                        BitmapFactory.decodeByteArray(f, 0, em0Var.b, options);
                        if (z2) {
                            Utilities.extractAlpha(this.u, bitmap);
                        }
                        this.t.inBitmap = null;
                        return 0;
                    }
                }
            } catch (FileNotFoundException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return -1;
    }

    public final boolean h() {
        return (this.q && this.k) ? false : true;
    }
}
