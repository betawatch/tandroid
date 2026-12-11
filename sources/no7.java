// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class no7 implements yw5 {
    public static final rje j = new rje();
    public final qz2 a;
    public final File b;
    public final sj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final kp7 g;
    public final cpb h;
    public final cpb i;

    public no7(qz2 qz2Var, File file) {
        qz2Var.getClass();
        this.a = qz2Var;
        this.b = file;
        Object obj = qo7.b;
        this.c = new sj1(new ha3(file, null, (byte) 1), e54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new kp7();
        this.h = new cpb(new ko7(this, (byte) 1));
        this.i = new cpb(new ko7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ug.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // yw5
    public final Object a(ua3 ua3Var) {
        if (this.i.b == cl5.d) {
            return q3e.c(this.a, new jo7(this, null, (byte) 1), ua3Var);
        }
        return new Integer(vma.b.nativeIncrementAndGetCounterValue(((vma) this.i.getValue()).a));
    }

    @Override // yw5
    public final Object b(dz2 dz2Var) {
        if (this.i.b == cl5.d) {
            return q3e.c(this.a, new jo7(this, null, (byte) 0), dz2Var);
        }
        return new Integer(vma.b.nativeGetCounterValue(((vma) this.i.getValue()).a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0078, code lost:
    
        if (r10.d(r0) != r6) goto L26;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b4 A[Catch: all -> 0x00d8, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00d8, blocks: (B:16:0x00b4, B:30:0x00d4, B:31:0x00d7), top: B:7:0x0022, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4 A[Catch: all -> 0x00d8, TRY_ENTER, TryCatch #3 {all -> 0x00d8, blocks: (B:16:0x00b4, B:30:0x00d4, B:31:0x00d7), top: B:7:0x0022, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r8v21, types: [ip7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [dv4, java.io.Closeable, java.lang.Object] */
    @Override // yw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dv4 dv4Var, dz2 dz2Var) {
        lo7 lo7Var;
        Object obj;
        int i;
        zz2 zz2Var;
        kp7 kp7Var;
        dv4 dv4Var2;
        Throwable th;
        Object h;
        ip7 ip7Var;
        dv4 dv4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        ip7 ip7Var2;
        try {
            try {
                try {
                    if (dz2Var instanceof lo7) {
                        lo7Var = (lo7) dz2Var;
                        int i2 = lo7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            lo7Var.f = i2 - TLObject.FLAG_31;
                            obj = lo7Var.d;
                            i = lo7Var.f;
                            zz2Var = zz2.a;
                            if (i != 0) {
                                w6f.b(obj);
                                lo7Var.a = this;
                                lo7Var.b = dv4Var;
                                kp7Var = this.g;
                                lo7Var.c = kp7Var;
                                lo7Var.f = 1;
                                dv4Var2 = dv4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) lo7Var.c;
                                        closeable = (Closeable) lo7Var.b;
                                        ip7Var2 = (ip7) lo7Var.a;
                                        try {
                                            w6f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                f5e.a(closeable, null);
                                                ((kp7) ip7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = ip7Var2;
                                                ((kp7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) lo7Var.c;
                                    ip7Var = (ip7) lo7Var.b;
                                    dv4Var3 = (dv4) lo7Var.a;
                                    try {
                                        w6f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            lo7Var.a = ip7Var;
                                            lo7Var.b = closeable;
                                            lo7Var.c = fileLock2;
                                            lo7Var.f = 3;
                                            invoke = dv4Var3.invoke(lo7Var);
                                            if (invoke != zz2Var) {
                                                ip7Var2 = ip7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                f5e.a(closeable, null);
                                                ((kp7) ip7Var2).f(null);
                                                return obj;
                                            }
                                            return zz2Var;
                                        } catch (Throwable th4) {
                                            fileLock = fileLock2;
                                            th = th4;
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileLock = null;
                                        if (fileLock != null) {
                                        }
                                        throw th;
                                    }
                                }
                                ?? r8 = (ip7) lo7Var.c;
                                dv4 dv4Var4 = (dv4) lo7Var.b;
                                no7 no7Var = (no7) lo7Var.a;
                                w6f.b(obj);
                                kp7Var = r8;
                                this = no7Var;
                                dv4Var2 = dv4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            rje rjeVar = j;
                            lo7Var.a = dv4Var2;
                            lo7Var.b = kp7Var;
                            lo7Var.c = fileOutputStream;
                            lo7Var.f = 2;
                            h = rjeVar.h(fileOutputStream, lo7Var);
                            if (h != zz2Var) {
                                kp7 kp7Var2 = kp7Var;
                                obj = h;
                                ip7Var = kp7Var2;
                                dv4Var3 = dv4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                lo7Var.a = ip7Var;
                                lo7Var.b = closeable;
                                lo7Var.c = fileLock2;
                                lo7Var.f = 3;
                                invoke = dv4Var3.invoke(lo7Var);
                                if (invoke != zz2Var) {
                                }
                            }
                            return zz2Var;
                        }
                    }
                    rje rjeVar2 = j;
                    lo7Var.a = dv4Var2;
                    lo7Var.b = kp7Var;
                    lo7Var.c = fileOutputStream;
                    lo7Var.f = 2;
                    h = rjeVar2.h(fileOutputStream, lo7Var);
                    if (h != zz2Var) {
                    }
                    return zz2Var;
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                    }
                    throw th;
                }
                if (i != 0) {
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream((File) this.h.getValue());
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            obj = lo7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                f5e.a(dv4Var, th8);
                throw th9;
            }
        }
        lo7Var = new lo7(this, dz2Var);
        obj = lo7Var.d;
        i = lo7Var.f;
        zz2Var = zz2.a;
    }

    @Override // yw5
    public final up4 d() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d4 A[Catch: all -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00f0, blocks: (B:15:0x00d4, B:31:0x00ec, B:32:0x00ef), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec A[Catch: all -> 0x00f0, TRY_ENTER, TryCatch #1 {all -> 0x00f0, blocks: (B:15:0x00d4, B:31:0x00ec, B:32:0x00ef), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r18v0, types: [rv4] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, mo7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [kp7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // yw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(rv4 rv4Var, dz2 dz2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        kp7 kp7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (dz2Var instanceof mo7) {
                mo7 mo7Var = (mo7) dz2Var;
                int i = mo7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    mo7Var.h = i - TLObject.FLAG_31;
                    r3 = mo7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            kp7Var = r3.a;
                            try {
                                w6f.b(obj);
                                z = r1;
                                if (z) {
                                    kp7Var.f(null);
                                }
                                return obj;
                            } catch (Throwable th) {
                                th = th;
                                if (r1 != 0) {
                                }
                                throw th;
                            }
                        }
                        if (r4 != 2) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        kp7 kp7Var2 = r3.a;
                        try {
                            w6f.b(obj);
                            r1 = z2;
                            r3 = kp7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                f5e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                kp7Var = r3;
                                if (r1 != 0) {
                                    kp7Var.f(null);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (fileLock2 != null) {
                            }
                            throw th;
                        }
                    }
                    w6f.b(obj);
                    kp7 kp7Var3 = this.g;
                    boolean e = kp7Var3.e();
                    zz2 zz2Var = zz2.a;
                    try {
                        if (e) {
                            FileInputStream fileInputStream2 = new FileInputStream((File) this.h.getValue());
                            try {
                                try {
                                    fileLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileLock2 = null;
                                    if (fileLock2 != null) {
                                    }
                                    throw th;
                                }
                            } catch (IOException e2) {
                                String message = e2.getMessage();
                                if (message != null) {
                                    String str = this.f;
                                    str.getClass();
                                    if (message.startsWith(str)) {
                                        fileLock = null;
                                    }
                                }
                                String message2 = e2.getMessage();
                                if (message2 == null || !message2.startsWith("Resource deadlock would occur")) {
                                    throw e2;
                                }
                                fileLock = null;
                            }
                            try {
                                Boolean valueOf = Boolean.valueOf(fileLock != null);
                                r3.a = kp7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = rv4Var.invoke(valueOf, r3);
                                if (obj != zz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = kp7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    f5e.a(fileInputStream, null);
                                    if (r1 != 0) {
                                    }
                                    return obj;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileLock2 = fileLock;
                                if (fileLock2 != null) {
                                    fileLock2.release();
                                }
                                throw th;
                            }
                        } else {
                            Boolean bool = Boolean.FALSE;
                            r3.a = kp7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = rv4Var.invoke(bool, r3);
                            if (obj != zz2Var) {
                                kp7Var = kp7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return zz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        kp7Var = kp7Var3;
                        r1 = e;
                        if (r1 != 0) {
                        }
                        throw th;
                    }
                }
            }
            if (r4 == 0) {
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                try {
                    f5e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    kp7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new mo7(this, dz2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
