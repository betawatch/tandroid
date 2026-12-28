// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class np7 implements ny5 {
    public static final k4i j = new k4i(23);
    public final hz2 a;
    public final File b;
    public final xj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final oq7 g;
    public final yob h;
    public final yob i;

    public np7(hz2 hz2Var, File file) {
        hz2Var.getClass();
        this.a = hz2Var;
        this.b = file;
        Object obj = qp7.b;
        this.c = new xj1(new aa3(file, null, (byte) 1), z54.a, -2, q21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new oq7();
        this.h = new yob(new kp7(this, (byte) 1));
        this.i = new yob(new kp7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                jz.c(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // ny5
    public final Object a(na3 na3Var) {
        if (this.i.b == g8h.c) {
            return atg.c(this.a, new jp7(this, null, (byte) 1), na3Var);
        }
        return new Integer(gna.b.nativeIncrementAndGetCounterValue(((gna) this.i.getValue()).a));
    }

    @Override // ny5
    public final Object b(uy2 uy2Var) {
        if (this.i.b == g8h.c) {
            return atg.c(this.a, new jp7(this, null, (byte) 0), uy2Var);
        }
        return new Integer(gna.b.nativeGetCounterValue(((gna) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [mq7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, ww4] */
    @Override // ny5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ww4 ww4Var, uy2 uy2Var) {
        lp7 lp7Var;
        Object obj;
        int i;
        qz2 qz2Var;
        oq7 oq7Var;
        ww4 ww4Var2;
        Throwable th;
        Object d;
        mq7 mq7Var;
        ww4 ww4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        mq7 mq7Var2;
        try {
            try {
                try {
                    if (uy2Var instanceof lp7) {
                        lp7Var = (lp7) uy2Var;
                        int i2 = lp7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            lp7Var.f = i2 - TLObject.FLAG_31;
                            obj = lp7Var.d;
                            i = lp7Var.f;
                            qz2Var = qz2.a;
                            if (i != 0) {
                                gwh.b(obj);
                                lp7Var.a = this;
                                lp7Var.b = ww4Var;
                                oq7Var = this.g;
                                lp7Var.c = oq7Var;
                                lp7Var.f = 1;
                                ww4Var2 = ww4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            vce.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) lp7Var.c;
                                        closeable = (Closeable) lp7Var.b;
                                        mq7Var2 = (mq7) lp7Var.a;
                                        try {
                                            gwh.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                u1h.a(closeable, null);
                                                ((oq7) mq7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = mq7Var2;
                                                ((oq7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) lp7Var.c;
                                    mq7Var = (mq7) lp7Var.b;
                                    ww4Var3 = (ww4) lp7Var.a;
                                    try {
                                        gwh.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            lp7Var.a = mq7Var;
                                            lp7Var.b = closeable;
                                            lp7Var.c = fileLock2;
                                            lp7Var.f = 3;
                                            invoke = ww4Var3.invoke(lp7Var);
                                            if (invoke != qz2Var) {
                                                mq7Var2 = mq7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                u1h.a(closeable, null);
                                                ((oq7) mq7Var2).f(null);
                                                return obj;
                                            }
                                            return qz2Var;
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
                                ?? r8 = (mq7) lp7Var.c;
                                ww4 ww4Var4 = (ww4) lp7Var.b;
                                np7 np7Var = (np7) lp7Var.a;
                                gwh.b(obj);
                                oq7Var = r8;
                                this = np7Var;
                                ww4Var2 = ww4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            k4i k4iVar = j;
                            lp7Var.a = ww4Var2;
                            lp7Var.b = oq7Var;
                            lp7Var.c = fileOutputStream;
                            lp7Var.f = 2;
                            d = k4iVar.d(fileOutputStream, lp7Var);
                            if (d != qz2Var) {
                                oq7 oq7Var2 = oq7Var;
                                obj = d;
                                mq7Var = oq7Var2;
                                ww4Var3 = ww4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                lp7Var.a = mq7Var;
                                lp7Var.b = closeable;
                                lp7Var.c = fileLock2;
                                lp7Var.f = 3;
                                invoke = ww4Var3.invoke(lp7Var);
                                if (invoke != qz2Var) {
                                }
                            }
                            return qz2Var;
                        }
                    }
                    k4i k4iVar2 = j;
                    lp7Var.a = ww4Var2;
                    lp7Var.b = oq7Var;
                    lp7Var.c = fileOutputStream;
                    lp7Var.f = 2;
                    d = k4iVar2.d(fileOutputStream, lp7Var);
                    if (d != qz2Var) {
                    }
                    return qz2Var;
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
            obj = lp7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                u1h.a(ww4Var, th8);
                throw th9;
            }
        }
        lp7Var = new lp7(this, uy2Var);
        obj = lp7Var.d;
        i = lp7Var.f;
        qz2Var = qz2.a;
    }

    @Override // ny5
    public final er4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [kx4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, mp7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [oq7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ny5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kx4 kx4Var, uy2 uy2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        oq7 oq7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (uy2Var instanceof mp7) {
                mp7 mp7Var = (mp7) uy2Var;
                int i = mp7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    mp7Var.h = i - TLObject.FLAG_31;
                    r3 = mp7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            oq7Var = r3.a;
                            try {
                                gwh.b(obj);
                                z = r1;
                                if (z) {
                                    oq7Var.f(null);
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
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        oq7 oq7Var2 = r3.a;
                        try {
                            gwh.b(obj);
                            r1 = z2;
                            r3 = oq7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                u1h.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                oq7Var = r3;
                                if (r1 != 0) {
                                    oq7Var.f(null);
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
                    gwh.b(obj);
                    oq7 oq7Var3 = this.g;
                    boolean e = oq7Var3.e();
                    qz2 qz2Var = qz2.a;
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
                                r3.a = oq7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = kx4Var.invoke(valueOf, r3);
                                if (obj != qz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = oq7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    u1h.a(fileInputStream, null);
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
                            r3.a = oq7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = kx4Var.invoke(bool, r3);
                            if (obj != qz2Var) {
                                oq7Var = oq7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return qz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        oq7Var = oq7Var3;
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
                    u1h.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    oq7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new mp7(this, uy2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
