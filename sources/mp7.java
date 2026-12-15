// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mp7 implements wx5 {
    public static final ule j = new ule();
    public final d03 a;
    public final File b;
    public final vj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final jq7 g;
    public final uqb h;
    public final uqb i;

    public mp7(d03 d03Var, File file) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = file;
        Object obj = pp7.b;
        this.c = new vj1(new va3(file, null, (byte) 1), u54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new jq7();
        this.h = new uqb(new jp7(this, (byte) 1));
        this.i = new uqb(new jp7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                vg.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // wx5
    public final Object a(ib3 ib3Var) {
        if (this.i.b == zl5.d) {
            return s5e.c(this.a, new ip7(this, null, (byte) 1), ib3Var);
        }
        return new Integer(hoa.b.nativeIncrementAndGetCounterValue(((hoa) this.i.getValue()).a));
    }

    @Override // wx5
    public final Object b(qz2 qz2Var) {
        if (this.i.b == zl5.d) {
            return s5e.c(this.a, new ip7(this, null, (byte) 0), qz2Var);
        }
        return new Integer(hoa.b.nativeGetCounterValue(((hoa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [hq7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, sv4] */
    @Override // wx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(sv4 sv4Var, qz2 qz2Var) {
        kp7 kp7Var;
        Object obj;
        int i;
        m03 m03Var;
        jq7 jq7Var;
        sv4 sv4Var2;
        Throwable th;
        Object i2;
        hq7 hq7Var;
        sv4 sv4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        hq7 hq7Var2;
        try {
            try {
                try {
                    if (qz2Var instanceof kp7) {
                        kp7Var = (kp7) qz2Var;
                        int i3 = kp7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            kp7Var.f = i3 - TLObject.FLAG_31;
                            obj = kp7Var.d;
                            i = kp7Var.f;
                            m03Var = m03.a;
                            if (i != 0) {
                                a9f.b(obj);
                                kp7Var.a = this;
                                kp7Var.b = sv4Var;
                                jq7Var = this.g;
                                kp7Var.c = jq7Var;
                                kp7Var.f = 1;
                                sv4Var2 = sv4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            prb.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) kp7Var.c;
                                        closeable = (Closeable) kp7Var.b;
                                        hq7Var2 = (hq7) kp7Var.a;
                                        try {
                                            a9f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                i7e.a(closeable, null);
                                                ((jq7) hq7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = hq7Var2;
                                                ((jq7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) kp7Var.c;
                                    hq7Var = (hq7) kp7Var.b;
                                    sv4Var3 = (sv4) kp7Var.a;
                                    try {
                                        a9f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            kp7Var.a = hq7Var;
                                            kp7Var.b = closeable;
                                            kp7Var.c = fileLock2;
                                            kp7Var.f = 3;
                                            invoke = sv4Var3.invoke(kp7Var);
                                            if (invoke != m03Var) {
                                                hq7Var2 = hq7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                i7e.a(closeable, null);
                                                ((jq7) hq7Var2).f(null);
                                                return obj;
                                            }
                                            return m03Var;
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
                                ?? r8 = (hq7) kp7Var.c;
                                sv4 sv4Var4 = (sv4) kp7Var.b;
                                mp7 mp7Var = (mp7) kp7Var.a;
                                a9f.b(obj);
                                jq7Var = r8;
                                this = mp7Var;
                                sv4Var2 = sv4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            ule uleVar = j;
                            kp7Var.a = sv4Var2;
                            kp7Var.b = jq7Var;
                            kp7Var.c = fileOutputStream;
                            kp7Var.f = 2;
                            i2 = uleVar.i(fileOutputStream, kp7Var);
                            if (i2 != m03Var) {
                                jq7 jq7Var2 = jq7Var;
                                obj = i2;
                                hq7Var = jq7Var2;
                                sv4Var3 = sv4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                kp7Var.a = hq7Var;
                                kp7Var.b = closeable;
                                kp7Var.c = fileLock2;
                                kp7Var.f = 3;
                                invoke = sv4Var3.invoke(kp7Var);
                                if (invoke != m03Var) {
                                }
                            }
                            return m03Var;
                        }
                    }
                    ule uleVar2 = j;
                    kp7Var.a = sv4Var2;
                    kp7Var.b = jq7Var;
                    kp7Var.c = fileOutputStream;
                    kp7Var.f = 2;
                    i2 = uleVar2.i(fileOutputStream, kp7Var);
                    if (i2 != m03Var) {
                    }
                    return m03Var;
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
            obj = kp7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                i7e.a(sv4Var, th8);
                throw th9;
            }
        }
        kp7Var = new kp7(this, qz2Var);
        obj = kp7Var.d;
        i = kp7Var.f;
        m03Var = m03.a;
    }

    @Override // wx5
    public final jq4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [gw4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, lp7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [jq7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // wx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(gw4 gw4Var, qz2 qz2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        jq7 jq7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (qz2Var instanceof lp7) {
                lp7 lp7Var = (lp7) qz2Var;
                int i = lp7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    lp7Var.h = i - TLObject.FLAG_31;
                    r3 = lp7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            jq7Var = r3.a;
                            try {
                                a9f.b(obj);
                                z = r1;
                                if (z) {
                                    jq7Var.f(null);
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
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        jq7 jq7Var2 = r3.a;
                        try {
                            a9f.b(obj);
                            r1 = z2;
                            r3 = jq7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                i7e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                jq7Var = r3;
                                if (r1 != 0) {
                                    jq7Var.f(null);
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
                    a9f.b(obj);
                    jq7 jq7Var3 = this.g;
                    boolean e = jq7Var3.e();
                    m03 m03Var = m03.a;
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
                                r3.a = jq7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = gw4Var.invoke(valueOf, r3);
                                if (obj != m03Var) {
                                    fileLock2 = fileLock;
                                    r3 = jq7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    i7e.a(fileInputStream, null);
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
                            r3.a = jq7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = gw4Var.invoke(bool, r3);
                            if (obj != m03Var) {
                                jq7Var = jq7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return m03Var;
                    } catch (Throwable th6) {
                        th = th6;
                        jq7Var = jq7Var3;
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
                    i7e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    jq7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new lp7(this, qz2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
