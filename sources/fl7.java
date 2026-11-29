// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fl7 implements it5 {
    public static final dee j = new dee();
    public final sy2 a;
    public final File b;
    public final jj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final cm7 g;
    public final tjb h;
    public final tjb i;

    public fl7(sy2 sy2Var, File file) {
        sy2Var.getClass();
        this.a = sy2Var;
        this.b = file;
        Object obj = il7.b;
        this.c = new jj1(new i93(file, null, (byte) 1), z34.a, -2, x11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new cm7();
        this.h = new tjb(new cl7(this, (byte) 1));
        this.i = new tjb(new cl7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                bh.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // it5
    public final Object a(v93 v93Var) {
        if (this.i.b == jh5.d) {
            return vxd.c(this.a, new bl7(this, null, (byte) 1), v93Var);
        }
        return new Integer(sha.b.nativeIncrementAndGetCounterValue(((sha) this.i.getValue()).a));
    }

    @Override // it5
    public final Object b(fy2 fy2Var) {
        if (this.i.b == jh5.d) {
            return vxd.c(this.a, new bl7(this, null, (byte) 0), fy2Var);
        }
        return new Integer(sha.b.nativeGetCounterValue(((sha) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [am7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, ws4] */
    @Override // it5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ws4 ws4Var, fy2 fy2Var) {
        dl7 dl7Var;
        Object obj;
        int i;
        bz2 bz2Var;
        cm7 cm7Var;
        ws4 ws4Var2;
        Throwable th;
        Object i2;
        am7 am7Var;
        ws4 ws4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        am7 am7Var2;
        try {
            try {
                try {
                    if (fy2Var instanceof dl7) {
                        dl7Var = (dl7) fy2Var;
                        int i3 = dl7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            dl7Var.f = i3 - TLObject.FLAG_31;
                            obj = dl7Var.d;
                            i = dl7Var.f;
                            bz2Var = bz2.a;
                            if (i != 0) {
                                w0f.b(obj);
                                dl7Var.a = this;
                                dl7Var.b = ws4Var;
                                cm7Var = this.g;
                                dl7Var.c = cm7Var;
                                dl7Var.f = 1;
                                ws4Var2 = ws4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            okb.g("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) dl7Var.c;
                                        closeable = (Closeable) dl7Var.b;
                                        am7Var2 = (am7) dl7Var.a;
                                        try {
                                            w0f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                jzd.a(closeable, null);
                                                ((cm7) am7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = am7Var2;
                                                ((cm7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) dl7Var.c;
                                    am7Var = (am7) dl7Var.b;
                                    ws4Var3 = (ws4) dl7Var.a;
                                    try {
                                        w0f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            dl7Var.a = am7Var;
                                            dl7Var.b = closeable;
                                            dl7Var.c = fileLock2;
                                            dl7Var.f = 3;
                                            invoke = ws4Var3.invoke(dl7Var);
                                            if (invoke != bz2Var) {
                                                am7Var2 = am7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                jzd.a(closeable, null);
                                                ((cm7) am7Var2).f(null);
                                                return obj;
                                            }
                                            return bz2Var;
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
                                ?? r8 = (am7) dl7Var.c;
                                ws4 ws4Var4 = (ws4) dl7Var.b;
                                fl7 fl7Var = (fl7) dl7Var.a;
                                w0f.b(obj);
                                cm7Var = r8;
                                this = fl7Var;
                                ws4Var2 = ws4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            dee deeVar = j;
                            dl7Var.a = ws4Var2;
                            dl7Var.b = cm7Var;
                            dl7Var.c = fileOutputStream;
                            dl7Var.f = 2;
                            i2 = deeVar.i(fileOutputStream, dl7Var);
                            if (i2 != bz2Var) {
                                cm7 cm7Var2 = cm7Var;
                                obj = i2;
                                am7Var = cm7Var2;
                                ws4Var3 = ws4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                dl7Var.a = am7Var;
                                dl7Var.b = closeable;
                                dl7Var.c = fileLock2;
                                dl7Var.f = 3;
                                invoke = ws4Var3.invoke(dl7Var);
                                if (invoke != bz2Var) {
                                }
                            }
                            return bz2Var;
                        }
                    }
                    dee deeVar2 = j;
                    dl7Var.a = ws4Var2;
                    dl7Var.b = cm7Var;
                    dl7Var.c = fileOutputStream;
                    dl7Var.f = 2;
                    i2 = deeVar2.i(fileOutputStream, dl7Var);
                    if (i2 != bz2Var) {
                    }
                    return bz2Var;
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
            obj = dl7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                jzd.a(ws4Var, th8);
                throw th9;
            }
        }
        dl7Var = new dl7(this, fy2Var);
        obj = dl7Var.d;
        i = dl7Var.f;
        bz2Var = bz2.a;
    }

    @Override // it5
    public final pn4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [kt4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [el7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [cm7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // it5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kt4 kt4Var, fy2 fy2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        cm7 cm7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (fy2Var instanceof el7) {
                el7 el7Var = (el7) fy2Var;
                int i = el7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    el7Var.h = i - TLObject.FLAG_31;
                    r3 = el7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            cm7Var = r3.a;
                            try {
                                w0f.b(obj);
                                z = r1;
                                if (z) {
                                    cm7Var.f(null);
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
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        cm7 cm7Var2 = r3.a;
                        try {
                            w0f.b(obj);
                            r1 = z2;
                            r3 = cm7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                jzd.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                cm7Var = r3;
                                if (r1 != 0) {
                                    cm7Var.f(null);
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
                    w0f.b(obj);
                    cm7 cm7Var3 = this.g;
                    boolean e = cm7Var3.e();
                    bz2 bz2Var = bz2.a;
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
                                r3.a = cm7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = kt4Var.invoke(valueOf, r3);
                                if (obj != bz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = cm7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    jzd.a(fileInputStream, null);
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
                            r3.a = cm7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = kt4Var.invoke(bool, r3);
                            if (obj != bz2Var) {
                                cm7Var = cm7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return bz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        cm7Var = cm7Var3;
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
                    jzd.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    cm7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new el7(this, fy2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
