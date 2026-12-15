// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jp7 implements ux5 {
    public static final kle j = new kle();
    public final d03 a;
    public final File b;
    public final vj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final gq7 g;
    public final nqb h;
    public final nqb i;

    public jp7(d03 d03Var, File file) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = file;
        Object obj = mp7.b;
        this.c = new vj1(new va3(file, null, (byte) 1), s54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new gq7();
        this.h = new nqb(new gp7(this, (byte) 1));
        this.i = new nqb(new gp7(this, (byte) 0));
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

    @Override // ux5
    public final Object a(ib3 ib3Var) {
        if (this.i.b == xl5.d) {
            return i5e.c(this.a, new fp7(this, null, (byte) 1), ib3Var);
        }
        return new Integer(eoa.b.nativeIncrementAndGetCounterValue(((eoa) this.i.getValue()).a));
    }

    @Override // ux5
    public final Object b(qz2 qz2Var) {
        if (this.i.b == xl5.d) {
            return i5e.c(this.a, new fp7(this, null, (byte) 0), qz2Var);
        }
        return new Integer(eoa.b.nativeGetCounterValue(((eoa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [eq7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, qv4] */
    @Override // ux5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(qv4 qv4Var, qz2 qz2Var) {
        hp7 hp7Var;
        Object obj;
        int i;
        m03 m03Var;
        gq7 gq7Var;
        qv4 qv4Var2;
        Throwable th;
        Object i2;
        eq7 eq7Var;
        qv4 qv4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        eq7 eq7Var2;
        try {
            try {
                try {
                    if (qz2Var instanceof hp7) {
                        hp7Var = (hp7) qz2Var;
                        int i3 = hp7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            hp7Var.f = i3 - TLObject.FLAG_31;
                            obj = hp7Var.d;
                            i = hp7Var.f;
                            m03Var = m03.a;
                            if (i != 0) {
                                q8f.b(obj);
                                hp7Var.a = this;
                                hp7Var.b = qv4Var;
                                gq7Var = this.g;
                                hp7Var.c = gq7Var;
                                hp7Var.f = 1;
                                qv4Var2 = qv4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            irb.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) hp7Var.c;
                                        closeable = (Closeable) hp7Var.b;
                                        eq7Var2 = (eq7) hp7Var.a;
                                        try {
                                            q8f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                y6e.a(closeable, null);
                                                ((gq7) eq7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = eq7Var2;
                                                ((gq7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) hp7Var.c;
                                    eq7Var = (eq7) hp7Var.b;
                                    qv4Var3 = (qv4) hp7Var.a;
                                    try {
                                        q8f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            hp7Var.a = eq7Var;
                                            hp7Var.b = closeable;
                                            hp7Var.c = fileLock2;
                                            hp7Var.f = 3;
                                            invoke = qv4Var3.invoke(hp7Var);
                                            if (invoke != m03Var) {
                                                eq7Var2 = eq7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                y6e.a(closeable, null);
                                                ((gq7) eq7Var2).f(null);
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
                                ?? r8 = (eq7) hp7Var.c;
                                qv4 qv4Var4 = (qv4) hp7Var.b;
                                jp7 jp7Var = (jp7) hp7Var.a;
                                q8f.b(obj);
                                gq7Var = r8;
                                this = jp7Var;
                                qv4Var2 = qv4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            kle kleVar = j;
                            hp7Var.a = qv4Var2;
                            hp7Var.b = gq7Var;
                            hp7Var.c = fileOutputStream;
                            hp7Var.f = 2;
                            i2 = kleVar.i(fileOutputStream, hp7Var);
                            if (i2 != m03Var) {
                                gq7 gq7Var2 = gq7Var;
                                obj = i2;
                                eq7Var = gq7Var2;
                                qv4Var3 = qv4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                hp7Var.a = eq7Var;
                                hp7Var.b = closeable;
                                hp7Var.c = fileLock2;
                                hp7Var.f = 3;
                                invoke = qv4Var3.invoke(hp7Var);
                                if (invoke != m03Var) {
                                }
                            }
                            return m03Var;
                        }
                    }
                    kle kleVar2 = j;
                    hp7Var.a = qv4Var2;
                    hp7Var.b = gq7Var;
                    hp7Var.c = fileOutputStream;
                    hp7Var.f = 2;
                    i2 = kleVar2.i(fileOutputStream, hp7Var);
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
            obj = hp7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                y6e.a(qv4Var, th8);
                throw th9;
            }
        }
        hp7Var = new hp7(this, qz2Var);
        obj = hp7Var.d;
        i = hp7Var.f;
        m03Var = m03.a;
    }

    @Override // ux5
    public final hq4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [ew4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [ip7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [gq7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ux5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ew4 ew4Var, qz2 qz2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        gq7 gq7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (qz2Var instanceof ip7) {
                ip7 ip7Var = (ip7) qz2Var;
                int i = ip7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    ip7Var.h = i - TLObject.FLAG_31;
                    r3 = ip7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            gq7Var = r3.a;
                            try {
                                q8f.b(obj);
                                z = r1;
                                if (z) {
                                    gq7Var.f(null);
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
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        gq7 gq7Var2 = r3.a;
                        try {
                            q8f.b(obj);
                            r1 = z2;
                            r3 = gq7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                y6e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                gq7Var = r3;
                                if (r1 != 0) {
                                    gq7Var.f(null);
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
                    q8f.b(obj);
                    gq7 gq7Var3 = this.g;
                    boolean e = gq7Var3.e();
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
                                r3.a = gq7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = ew4Var.invoke(valueOf, r3);
                                if (obj != m03Var) {
                                    fileLock2 = fileLock;
                                    r3 = gq7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    y6e.a(fileInputStream, null);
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
                            r3.a = gq7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = ew4Var.invoke(bool, r3);
                            if (obj != m03Var) {
                                gq7Var = gq7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return m03Var;
                    } catch (Throwable th6) {
                        th = th6;
                        gq7Var = gq7Var3;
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
                    y6e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    gq7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new ip7(this, qz2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
