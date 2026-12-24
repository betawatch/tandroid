// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rq7 implements ky5 {
    public static final gpe j = new gpe();
    public final a03 a;
    public final File b;
    public final sj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final or7 g;
    public final gtb h;
    public final gtb i;

    public rq7(a03 a03Var, File file) {
        a03Var.getClass();
        this.a = a03Var;
        this.b = file;
        Object obj = uq7.b;
        this.c = new sj1(new qa3(file, null, (byte) 1), t54.a, -2, d21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new or7();
        this.h = new gtb(new oq7(this, (byte) 1));
        this.i = new gtb(new oq7(this, (byte) 0));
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

    @Override // ky5
    public final Object a(db3 db3Var) {
        if (this.i.b == nm5.d) {
            return y8e.c(this.a, new nq7(this, null, (byte) 1), db3Var);
        }
        return new Integer(iqa.b.nativeIncrementAndGetCounterValue(((iqa) this.i.getValue()).a));
    }

    @Override // ky5
    public final Object b(nz2 nz2Var) {
        if (this.i.b == nm5.d) {
            return y8e.c(this.a, new nq7(this, null, (byte) 0), nz2Var);
        }
        return new Integer(iqa.b.nativeGetCounterValue(((iqa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [mr7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [aw4, java.io.Closeable, java.lang.Object] */
    @Override // ky5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aw4 aw4Var, nz2 nz2Var) {
        pq7 pq7Var;
        Object obj;
        int i;
        j03 j03Var;
        or7 or7Var;
        aw4 aw4Var2;
        Throwable th;
        Object i2;
        mr7 mr7Var;
        aw4 aw4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        mr7 mr7Var2;
        try {
            try {
                try {
                    if (nz2Var instanceof pq7) {
                        pq7Var = (pq7) nz2Var;
                        int i3 = pq7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            pq7Var.f = i3 - TLObject.FLAG_31;
                            obj = pq7Var.d;
                            i = pq7Var.f;
                            j03Var = j03.a;
                            if (i != 0) {
                                icf.b(obj);
                                pq7Var.a = this;
                                pq7Var.b = aw4Var;
                                or7Var = this.g;
                                pq7Var.c = or7Var;
                                pq7Var.f = 1;
                                aw4Var2 = aw4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            cub.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) pq7Var.c;
                                        closeable = (Closeable) pq7Var.b;
                                        mr7Var2 = (mr7) pq7Var.a;
                                        try {
                                            icf.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                nae.a(closeable, null);
                                                ((or7) mr7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = mr7Var2;
                                                ((or7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) pq7Var.c;
                                    mr7Var = (mr7) pq7Var.b;
                                    aw4Var3 = (aw4) pq7Var.a;
                                    try {
                                        icf.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            pq7Var.a = mr7Var;
                                            pq7Var.b = closeable;
                                            pq7Var.c = fileLock2;
                                            pq7Var.f = 3;
                                            invoke = aw4Var3.invoke(pq7Var);
                                            if (invoke != j03Var) {
                                                mr7Var2 = mr7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                nae.a(closeable, null);
                                                ((or7) mr7Var2).f(null);
                                                return obj;
                                            }
                                            return j03Var;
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
                                ?? r8 = (mr7) pq7Var.c;
                                aw4 aw4Var4 = (aw4) pq7Var.b;
                                rq7 rq7Var = (rq7) pq7Var.a;
                                icf.b(obj);
                                or7Var = r8;
                                this = rq7Var;
                                aw4Var2 = aw4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            gpe gpeVar = j;
                            pq7Var.a = aw4Var2;
                            pq7Var.b = or7Var;
                            pq7Var.c = fileOutputStream;
                            pq7Var.f = 2;
                            i2 = gpeVar.i(fileOutputStream, pq7Var);
                            if (i2 != j03Var) {
                                or7 or7Var2 = or7Var;
                                obj = i2;
                                mr7Var = or7Var2;
                                aw4Var3 = aw4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                pq7Var.a = mr7Var;
                                pq7Var.b = closeable;
                                pq7Var.c = fileLock2;
                                pq7Var.f = 3;
                                invoke = aw4Var3.invoke(pq7Var);
                                if (invoke != j03Var) {
                                }
                            }
                            return j03Var;
                        }
                    }
                    gpe gpeVar2 = j;
                    pq7Var.a = aw4Var2;
                    pq7Var.b = or7Var;
                    pq7Var.c = fileOutputStream;
                    pq7Var.f = 2;
                    i2 = gpeVar2.i(fileOutputStream, pq7Var);
                    if (i2 != j03Var) {
                    }
                    return j03Var;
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
            obj = pq7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                nae.a(aw4Var, th8);
                throw th9;
            }
        }
        pq7Var = new pq7(this, nz2Var);
        obj = pq7Var.d;
        i = pq7Var.f;
        j03Var = j03.a;
    }

    @Override // ky5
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
    /* JADX WARN: Type inference failed for: r18v0, types: [ow4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, qq7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [or7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ky5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ow4 ow4Var, nz2 nz2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        or7 or7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (nz2Var instanceof qq7) {
                qq7 qq7Var = (qq7) nz2Var;
                int i = qq7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    qq7Var.h = i - TLObject.FLAG_31;
                    r3 = qq7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            or7Var = r3.a;
                            try {
                                icf.b(obj);
                                z = r1;
                                if (z) {
                                    or7Var.f(null);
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
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        or7 or7Var2 = r3.a;
                        try {
                            icf.b(obj);
                            r1 = z2;
                            r3 = or7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                nae.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                or7Var = r3;
                                if (r1 != 0) {
                                    or7Var.f(null);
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
                    icf.b(obj);
                    or7 or7Var3 = this.g;
                    boolean e = or7Var3.e();
                    j03 j03Var = j03.a;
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
                                r3.a = or7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = ow4Var.invoke(valueOf, r3);
                                if (obj != j03Var) {
                                    fileLock2 = fileLock;
                                    r3 = or7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    nae.a(fileInputStream, null);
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
                            r3.a = or7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = ow4Var.invoke(bool, r3);
                            if (obj != j03Var) {
                                or7Var = or7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return j03Var;
                    } catch (Throwable th6) {
                        th = th6;
                        or7Var = or7Var3;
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
                    nae.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    or7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new qq7(this, nz2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
