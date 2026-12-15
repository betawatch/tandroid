// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pp7 implements zx5 {
    public static final yle j = new yle();
    public final d03 a;
    public final File b;
    public final vj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final mq7 g;
    public final arb h;
    public final arb i;

    public pp7(d03 d03Var, File file) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = file;
        Object obj = sp7.b;
        this.c = new vj1(new va3(file, null, (byte) 1), v54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new mq7();
        this.h = new arb(new mp7(this, (byte) 1));
        this.i = new arb(new mp7(this, (byte) 0));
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

    @Override // zx5
    public final Object a(ib3 ib3Var) {
        if (this.i.b == cm5.d) {
            return w5e.c(this.a, new lp7(this, null, (byte) 1), ib3Var);
        }
        return new Integer(koa.b.nativeIncrementAndGetCounterValue(((koa) this.i.getValue()).a));
    }

    @Override // zx5
    public final Object b(qz2 qz2Var) {
        if (this.i.b == cm5.d) {
            return w5e.c(this.a, new lp7(this, null, (byte) 0), qz2Var);
        }
        return new Integer(koa.b.nativeGetCounterValue(((koa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [kq7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, vv4] */
    @Override // zx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vv4 vv4Var, qz2 qz2Var) {
        np7 np7Var;
        Object obj;
        int i;
        m03 m03Var;
        mq7 mq7Var;
        vv4 vv4Var2;
        Throwable th;
        Object i2;
        kq7 kq7Var;
        vv4 vv4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        kq7 kq7Var2;
        try {
            try {
                try {
                    if (qz2Var instanceof np7) {
                        np7Var = (np7) qz2Var;
                        int i3 = np7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            np7Var.f = i3 - TLObject.FLAG_31;
                            obj = np7Var.d;
                            i = np7Var.f;
                            m03Var = m03.a;
                            if (i != 0) {
                                e9f.b(obj);
                                np7Var.a = this;
                                np7Var.b = vv4Var;
                                mq7Var = this.g;
                                np7Var.c = mq7Var;
                                np7Var.f = 1;
                                vv4Var2 = vv4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) np7Var.c;
                                        closeable = (Closeable) np7Var.b;
                                        kq7Var2 = (kq7) np7Var.a;
                                        try {
                                            e9f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                m7e.a(closeable, null);
                                                ((mq7) kq7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = kq7Var2;
                                                ((mq7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) np7Var.c;
                                    kq7Var = (kq7) np7Var.b;
                                    vv4Var3 = (vv4) np7Var.a;
                                    try {
                                        e9f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            np7Var.a = kq7Var;
                                            np7Var.b = closeable;
                                            np7Var.c = fileLock2;
                                            np7Var.f = 3;
                                            invoke = vv4Var3.invoke(np7Var);
                                            if (invoke != m03Var) {
                                                kq7Var2 = kq7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                m7e.a(closeable, null);
                                                ((mq7) kq7Var2).f(null);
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
                                ?? r8 = (kq7) np7Var.c;
                                vv4 vv4Var4 = (vv4) np7Var.b;
                                pp7 pp7Var = (pp7) np7Var.a;
                                e9f.b(obj);
                                mq7Var = r8;
                                this = pp7Var;
                                vv4Var2 = vv4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            yle yleVar = j;
                            np7Var.a = vv4Var2;
                            np7Var.b = mq7Var;
                            np7Var.c = fileOutputStream;
                            np7Var.f = 2;
                            i2 = yleVar.i(fileOutputStream, np7Var);
                            if (i2 != m03Var) {
                                mq7 mq7Var2 = mq7Var;
                                obj = i2;
                                kq7Var = mq7Var2;
                                vv4Var3 = vv4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                np7Var.a = kq7Var;
                                np7Var.b = closeable;
                                np7Var.c = fileLock2;
                                np7Var.f = 3;
                                invoke = vv4Var3.invoke(np7Var);
                                if (invoke != m03Var) {
                                }
                            }
                            return m03Var;
                        }
                    }
                    yle yleVar2 = j;
                    np7Var.a = vv4Var2;
                    np7Var.b = mq7Var;
                    np7Var.c = fileOutputStream;
                    np7Var.f = 2;
                    i2 = yleVar2.i(fileOutputStream, np7Var);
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
            obj = np7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                m7e.a(vv4Var, th8);
                throw th9;
            }
        }
        np7Var = new np7(this, qz2Var);
        obj = np7Var.d;
        i = np7Var.f;
        m03Var = m03.a;
    }

    @Override // zx5
    public final kq4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [jw4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, op7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [mq7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // zx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jw4 jw4Var, qz2 qz2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        mq7 mq7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (qz2Var instanceof op7) {
                op7 op7Var = (op7) qz2Var;
                int i = op7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    op7Var.h = i - TLObject.FLAG_31;
                    r3 = op7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            mq7Var = r3.a;
                            try {
                                e9f.b(obj);
                                z = r1;
                                if (z) {
                                    mq7Var.f(null);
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
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        mq7 mq7Var2 = r3.a;
                        try {
                            e9f.b(obj);
                            r1 = z2;
                            r3 = mq7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                m7e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                mq7Var = r3;
                                if (r1 != 0) {
                                    mq7Var.f(null);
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
                    e9f.b(obj);
                    mq7 mq7Var3 = this.g;
                    boolean e = mq7Var3.e();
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
                                r3.a = mq7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = jw4Var.invoke(valueOf, r3);
                                if (obj != m03Var) {
                                    fileLock2 = fileLock;
                                    r3 = mq7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    m7e.a(fileInputStream, null);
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
                            r3.a = mq7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = jw4Var.invoke(bool, r3);
                            if (obj != m03Var) {
                                mq7Var = mq7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return m03Var;
                    } catch (Throwable th6) {
                        th = th6;
                        mq7Var = mq7Var3;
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
                    m7e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    mq7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new op7(this, qz2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
