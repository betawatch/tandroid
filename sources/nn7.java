// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nn7 implements rv5 {
    public static final aje j = new aje();
    public final jz2 a;
    public final File b;
    public final kj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final ko7 g;
    public final cob h;
    public final cob i;

    public nn7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = qn7.b;
        this.c = new kj1(new z93(file, null, (byte) 1), y44.a, -2, w11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new ko7();
        this.h = new cob(new kn7(this, (byte) 1));
        this.i = new cob(new kn7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                jg.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // rv5
    public final Object a(ma3 ma3Var) {
        if (this.i.b == tj5.d) {
            return z2e.c(this.a, new jn7(this, null, (byte) 1), ma3Var);
        }
        return new Integer(ula.b.nativeIncrementAndGetCounterValue(((ula) this.i.getValue()).a));
    }

    @Override // rv5
    public final Object b(wy2 wy2Var) {
        if (this.i.b == tj5.d) {
            return z2e.c(this.a, new jn7(this, null, (byte) 0), wy2Var);
        }
        return new Integer(ula.b.nativeGetCounterValue(((ula) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [io7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, vu4] */
    @Override // rv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vu4 vu4Var, wy2 wy2Var) {
        ln7 ln7Var;
        Object obj;
        int i;
        sz2 sz2Var;
        ko7 ko7Var;
        vu4 vu4Var2;
        Throwable th;
        Object i2;
        io7 io7Var;
        vu4 vu4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        io7 io7Var2;
        try {
            try {
                try {
                    if (wy2Var instanceof ln7) {
                        ln7Var = (ln7) wy2Var;
                        int i3 = ln7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            ln7Var.f = i3 - TLObject.FLAG_31;
                            obj = ln7Var.d;
                            i = ln7Var.f;
                            sz2Var = sz2.a;
                            if (i != 0) {
                                e6f.b(obj);
                                ln7Var.a = this;
                                ln7Var.b = vu4Var;
                                ko7Var = this.g;
                                ln7Var.c = ko7Var;
                                ln7Var.f = 1;
                                vu4Var2 = vu4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            xob.c("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) ln7Var.c;
                                        closeable = (Closeable) ln7Var.b;
                                        io7Var2 = (io7) ln7Var.a;
                                        try {
                                            e6f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                o4e.a(closeable, null);
                                                ((ko7) io7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = io7Var2;
                                                ((ko7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) ln7Var.c;
                                    io7Var = (io7) ln7Var.b;
                                    vu4Var3 = (vu4) ln7Var.a;
                                    try {
                                        e6f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            ln7Var.a = io7Var;
                                            ln7Var.b = closeable;
                                            ln7Var.c = fileLock2;
                                            ln7Var.f = 3;
                                            invoke = vu4Var3.invoke(ln7Var);
                                            if (invoke != sz2Var) {
                                                io7Var2 = io7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                o4e.a(closeable, null);
                                                ((ko7) io7Var2).f(null);
                                                return obj;
                                            }
                                            return sz2Var;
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
                                ?? r8 = (io7) ln7Var.c;
                                vu4 vu4Var4 = (vu4) ln7Var.b;
                                nn7 nn7Var = (nn7) ln7Var.a;
                                e6f.b(obj);
                                ko7Var = r8;
                                this = nn7Var;
                                vu4Var2 = vu4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            aje ajeVar = j;
                            ln7Var.a = vu4Var2;
                            ln7Var.b = ko7Var;
                            ln7Var.c = fileOutputStream;
                            ln7Var.f = 2;
                            i2 = ajeVar.i(fileOutputStream, ln7Var);
                            if (i2 != sz2Var) {
                                ko7 ko7Var2 = ko7Var;
                                obj = i2;
                                io7Var = ko7Var2;
                                vu4Var3 = vu4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                ln7Var.a = io7Var;
                                ln7Var.b = closeable;
                                ln7Var.c = fileLock2;
                                ln7Var.f = 3;
                                invoke = vu4Var3.invoke(ln7Var);
                                if (invoke != sz2Var) {
                                }
                            }
                            return sz2Var;
                        }
                    }
                    aje ajeVar2 = j;
                    ln7Var.a = vu4Var2;
                    ln7Var.b = ko7Var;
                    ln7Var.c = fileOutputStream;
                    ln7Var.f = 2;
                    i2 = ajeVar2.i(fileOutputStream, ln7Var);
                    if (i2 != sz2Var) {
                    }
                    return sz2Var;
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
            obj = ln7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                o4e.a(vu4Var, th8);
                throw th9;
            }
        }
        ln7Var = new ln7(this, wy2Var);
        obj = ln7Var.d;
        i = ln7Var.f;
        sz2Var = sz2.a;
    }

    @Override // rv5
    public final op4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [jv4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, mn7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [ko7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // rv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jv4 jv4Var, wy2 wy2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        ko7 ko7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (wy2Var instanceof mn7) {
                mn7 mn7Var = (mn7) wy2Var;
                int i = mn7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    mn7Var.h = i - TLObject.FLAG_31;
                    r3 = mn7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            ko7Var = r3.a;
                            try {
                                e6f.b(obj);
                                z = r1;
                                if (z) {
                                    ko7Var.f(null);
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
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        ko7 ko7Var2 = r3.a;
                        try {
                            e6f.b(obj);
                            r1 = z2;
                            r3 = ko7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                o4e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                ko7Var = r3;
                                if (r1 != 0) {
                                    ko7Var.f(null);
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
                    e6f.b(obj);
                    ko7 ko7Var3 = this.g;
                    boolean e = ko7Var3.e();
                    sz2 sz2Var = sz2.a;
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
                                r3.a = ko7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = jv4Var.invoke(valueOf, r3);
                                if (obj != sz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = ko7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    o4e.a(fileInputStream, null);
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
                            r3.a = ko7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = jv4Var.invoke(bool, r3);
                            if (obj != sz2Var) {
                                ko7Var = ko7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return sz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        ko7Var = ko7Var3;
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
                    o4e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    ko7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new mn7(this, wy2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
