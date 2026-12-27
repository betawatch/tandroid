// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dw7 implements z36 {
    public static final vt7 j = new vt7();
    public final b23 a;
    public final File b;
    public final hl1 c;
    public final String d;
    public final String e;
    public final String f;
    public final ex7 g;
    public final pzb h;
    public final pzb i;

    public dw7(b23 b23Var, File file) {
        b23Var.getClass();
        this.a = b23Var;
        this.b = file;
        Object obj = gw7.b;
        this.c = new hl1(new wc3(file, null, (byte) 1), o94.a, -2, r31.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new ex7();
        this.h = new pzb(new aw7(this, (byte) 1));
        this.i = new pzb(new aw7(this, (byte) 0));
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

    @Override // z36
    public final Object a(jd3 jd3Var) {
        if (this.i.b == jgg.c) {
            return z0g.c(this.a, new zv7(this, null, (byte) 1), jd3Var);
        }
        return new Integer(qwa.b.nativeIncrementAndGetCounterValue(((qwa) this.i.getValue()).a));
    }

    @Override // z36
    public final Object b(o13 o13Var) {
        if (this.i.b == jgg.c) {
            return z0g.c(this.a, new zv7(this, null, (byte) 0), o13Var);
        }
        return new Integer(qwa.b.nativeGetCounterValue(((qwa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [cx7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, v05] */
    @Override // z36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(v05 v05Var, o13 o13Var) {
        bw7 bw7Var;
        Object obj;
        int i;
        k23 k23Var;
        ex7 ex7Var;
        v05 v05Var2;
        Throwable th;
        Object i2;
        cx7 cx7Var;
        v05 v05Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        cx7 cx7Var2;
        try {
            try {
                try {
                    if (o13Var instanceof bw7) {
                        bw7Var = (bw7) o13Var;
                        int i3 = bw7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            bw7Var.f = i3 - TLObject.FLAG_31;
                            obj = bw7Var.d;
                            i = bw7Var.f;
                            k23Var = k23.a;
                            if (i != 0) {
                                c4h.b(obj);
                                bw7Var.a = this;
                                bw7Var.b = v05Var;
                                ex7Var = this.g;
                                bw7Var.c = ex7Var;
                                bw7Var.f = 1;
                                v05Var2 = v05Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) bw7Var.c;
                                        closeable = (Closeable) bw7Var.b;
                                        cx7Var2 = (cx7) bw7Var.a;
                                        try {
                                            c4h.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                z3g.a(closeable, null);
                                                ((ex7) cx7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = cx7Var2;
                                                ((ex7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) bw7Var.c;
                                    cx7Var = (cx7) bw7Var.b;
                                    v05Var3 = (v05) bw7Var.a;
                                    try {
                                        c4h.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            bw7Var.a = cx7Var;
                                            bw7Var.b = closeable;
                                            bw7Var.c = fileLock2;
                                            bw7Var.f = 3;
                                            invoke = v05Var3.invoke(bw7Var);
                                            if (invoke != k23Var) {
                                                cx7Var2 = cx7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                z3g.a(closeable, null);
                                                ((ex7) cx7Var2).f(null);
                                                return obj;
                                            }
                                            return k23Var;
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
                                ?? r8 = (cx7) bw7Var.c;
                                v05 v05Var4 = (v05) bw7Var.b;
                                dw7 dw7Var = (dw7) bw7Var.a;
                                c4h.b(obj);
                                ex7Var = r8;
                                this = dw7Var;
                                v05Var2 = v05Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            vt7 vt7Var = j;
                            bw7Var.a = v05Var2;
                            bw7Var.b = ex7Var;
                            bw7Var.c = fileOutputStream;
                            bw7Var.f = 2;
                            i2 = vt7Var.i(fileOutputStream, bw7Var);
                            if (i2 != k23Var) {
                                ex7 ex7Var2 = ex7Var;
                                obj = i2;
                                cx7Var = ex7Var2;
                                v05Var3 = v05Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                bw7Var.a = cx7Var;
                                bw7Var.b = closeable;
                                bw7Var.c = fileLock2;
                                bw7Var.f = 3;
                                invoke = v05Var3.invoke(bw7Var);
                                if (invoke != k23Var) {
                                }
                            }
                            return k23Var;
                        }
                    }
                    vt7 vt7Var2 = j;
                    bw7Var.a = v05Var2;
                    bw7Var.b = ex7Var;
                    bw7Var.c = fileOutputStream;
                    bw7Var.f = 2;
                    i2 = vt7Var2.i(fileOutputStream, bw7Var);
                    if (i2 != k23Var) {
                    }
                    return k23Var;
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
            obj = bw7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                z3g.a(v05Var, th8);
                throw th9;
            }
        }
        bw7Var = new bw7(this, o13Var);
        obj = bw7Var.d;
        i = bw7Var.f;
        k23Var = k23.a;
    }

    @Override // z36
    public final bv4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [j15] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [cw7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [ex7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // z36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(j15 j15Var, o13 o13Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        ex7 ex7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (o13Var instanceof cw7) {
                cw7 cw7Var = (cw7) o13Var;
                int i = cw7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    cw7Var.h = i - TLObject.FLAG_31;
                    r3 = cw7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            ex7Var = r3.a;
                            try {
                                c4h.b(obj);
                                z = r1;
                                if (z) {
                                    ex7Var.f(null);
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
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        ex7 ex7Var2 = r3.a;
                        try {
                            c4h.b(obj);
                            r1 = z2;
                            r3 = ex7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                z3g.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                ex7Var = r3;
                                if (r1 != 0) {
                                    ex7Var.f(null);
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
                    c4h.b(obj);
                    ex7 ex7Var3 = this.g;
                    boolean e = ex7Var3.e();
                    k23 k23Var = k23.a;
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
                                r3.a = ex7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = j15Var.invoke(valueOf, r3);
                                if (obj != k23Var) {
                                    fileLock2 = fileLock;
                                    r3 = ex7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    z3g.a(fileInputStream, null);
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
                            r3.a = ex7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = j15Var.invoke(bool, r3);
                            if (obj != k23Var) {
                                ex7Var = ex7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return k23Var;
                    } catch (Throwable th6) {
                        th = th6;
                        ex7Var = ex7Var3;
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
                    z3g.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    ex7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new cw7(this, o13Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
