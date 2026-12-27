// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rw7 implements b46 {
    public static final ju7 j = new ju7();
    public final c23 a;
    public final File b;
    public final il1 c;
    public final String d;
    public final String e;
    public final String f;
    public final sx7 g;
    public final w0c h;
    public final w0c i;

    public rw7(c23 c23Var, File file) {
        c23Var.getClass();
        this.a = c23Var;
        this.b = file;
        Object obj = uw7.b;
        this.c = new il1(new xc3(file, null, (byte) 1), p94.a, -2, s31.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new sx7();
        this.h = new w0c(new ow7(this, (byte) 1));
        this.i = new w0c(new ow7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                yz.b(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // b46
    public final Object a(kd3 kd3Var) {
        if (this.i.b == yhg.c) {
            return i2g.c(this.a, new nw7(this, null, (byte) 1), kd3Var);
        }
        return new Integer(qxa.b.nativeIncrementAndGetCounterValue(((qxa) this.i.getValue()).a));
    }

    @Override // b46
    public final Object b(p13 p13Var) {
        if (this.i.b == yhg.c) {
            return i2g.c(this.a, new nw7(this, null, (byte) 0), p13Var);
        }
        return new Integer(qxa.b.nativeGetCounterValue(((qxa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [qx7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, w05] */
    @Override // b46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(w05 w05Var, p13 p13Var) {
        pw7 pw7Var;
        Object obj;
        int i;
        l23 l23Var;
        sx7 sx7Var;
        w05 w05Var2;
        Throwable th;
        Object i2;
        qx7 qx7Var;
        w05 w05Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        qx7 qx7Var2;
        try {
            try {
                try {
                    if (p13Var instanceof pw7) {
                        pw7Var = (pw7) p13Var;
                        int i3 = pw7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            pw7Var.f = i3 - TLObject.FLAG_31;
                            obj = pw7Var.d;
                            i = pw7Var.f;
                            l23Var = l23.a;
                            if (i != 0) {
                                q5h.b(obj);
                                pw7Var.a = this;
                                pw7Var.b = w05Var;
                                sx7Var = this.g;
                                pw7Var.c = sx7Var;
                                pw7Var.f = 1;
                                w05Var2 = w05Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            dld.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) pw7Var.c;
                                        closeable = (Closeable) pw7Var.b;
                                        qx7Var2 = (qx7) pw7Var.a;
                                        try {
                                            q5h.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                w4g.a(closeable, null);
                                                ((sx7) qx7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = qx7Var2;
                                                ((sx7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) pw7Var.c;
                                    qx7Var = (qx7) pw7Var.b;
                                    w05Var3 = (w05) pw7Var.a;
                                    try {
                                        q5h.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            pw7Var.a = qx7Var;
                                            pw7Var.b = closeable;
                                            pw7Var.c = fileLock2;
                                            pw7Var.f = 3;
                                            invoke = w05Var3.invoke(pw7Var);
                                            if (invoke != l23Var) {
                                                qx7Var2 = qx7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                w4g.a(closeable, null);
                                                ((sx7) qx7Var2).f(null);
                                                return obj;
                                            }
                                            return l23Var;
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
                                ?? r8 = (qx7) pw7Var.c;
                                w05 w05Var4 = (w05) pw7Var.b;
                                rw7 rw7Var = (rw7) pw7Var.a;
                                q5h.b(obj);
                                sx7Var = r8;
                                this = rw7Var;
                                w05Var2 = w05Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            ju7 ju7Var = j;
                            pw7Var.a = w05Var2;
                            pw7Var.b = sx7Var;
                            pw7Var.c = fileOutputStream;
                            pw7Var.f = 2;
                            i2 = ju7Var.i(fileOutputStream, pw7Var);
                            if (i2 != l23Var) {
                                sx7 sx7Var2 = sx7Var;
                                obj = i2;
                                qx7Var = sx7Var2;
                                w05Var3 = w05Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                pw7Var.a = qx7Var;
                                pw7Var.b = closeable;
                                pw7Var.c = fileLock2;
                                pw7Var.f = 3;
                                invoke = w05Var3.invoke(pw7Var);
                                if (invoke != l23Var) {
                                }
                            }
                            return l23Var;
                        }
                    }
                    ju7 ju7Var2 = j;
                    pw7Var.a = w05Var2;
                    pw7Var.b = sx7Var;
                    pw7Var.c = fileOutputStream;
                    pw7Var.f = 2;
                    i2 = ju7Var2.i(fileOutputStream, pw7Var);
                    if (i2 != l23Var) {
                    }
                    return l23Var;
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
            obj = pw7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                w4g.a(w05Var, th8);
                throw th9;
            }
        }
        pw7Var = new pw7(this, p13Var);
        obj = pw7Var.d;
        i = pw7Var.f;
        l23Var = l23.a;
    }

    @Override // b46
    public final cv4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [k15] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, qw7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [sx7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // b46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(k15 k15Var, p13 p13Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        sx7 sx7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (p13Var instanceof qw7) {
                qw7 qw7Var = (qw7) p13Var;
                int i = qw7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    qw7Var.h = i - TLObject.FLAG_31;
                    r3 = qw7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            sx7Var = r3.a;
                            try {
                                q5h.b(obj);
                                z = r1;
                                if (z) {
                                    sx7Var.f(null);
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
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        sx7 sx7Var2 = r3.a;
                        try {
                            q5h.b(obj);
                            r1 = z2;
                            r3 = sx7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                w4g.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                sx7Var = r3;
                                if (r1 != 0) {
                                    sx7Var.f(null);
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
                    q5h.b(obj);
                    sx7 sx7Var3 = this.g;
                    boolean e = sx7Var3.e();
                    l23 l23Var = l23.a;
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
                                r3.a = sx7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = k15Var.invoke(valueOf, r3);
                                if (obj != l23Var) {
                                    fileLock2 = fileLock;
                                    r3 = sx7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    w4g.a(fileInputStream, null);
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
                            r3.a = sx7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = k15Var.invoke(bool, r3);
                            if (obj != l23Var) {
                                sx7Var = sx7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return l23Var;
                    } catch (Throwable th6) {
                        th = th6;
                        sx7Var = sx7Var3;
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
                    w4g.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    sx7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new qw7(this, p13Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
