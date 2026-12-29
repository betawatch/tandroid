// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sq7 implements oy5 {
    public static final d8i j = new d8i(23);
    public final jz2 a;
    public final File b;
    public final yj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final tr7 g;
    public final grb h;
    public final grb i;

    public sq7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = vq7.b;
        this.c = new yj1(new ba3(file, null, (byte) 1), a64.a, -2, r21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new tr7();
        this.h = new grb(new pq7(this, (byte) 1));
        this.i = new grb(new pq7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                jz.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // oy5
    public final Object a(oa3 oa3Var) {
        if (this.i.b == ach.c) {
            return uwg.c(this.a, new oq7(this, null, (byte) 1), oa3Var);
        }
        return new Integer(bpa.b.nativeIncrementAndGetCounterValue(((bpa) this.i.getValue()).a));
    }

    @Override // oy5
    public final Object b(wy2 wy2Var) {
        if (this.i.b == ach.c) {
            return uwg.c(this.a, new oq7(this, null, (byte) 0), wy2Var);
        }
        return new Integer(bpa.b.nativeGetCounterValue(((bpa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [rr7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, xw4] */
    @Override // oy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(xw4 xw4Var, wy2 wy2Var) {
        qq7 qq7Var;
        Object obj;
        int i;
        sz2 sz2Var;
        tr7 tr7Var;
        xw4 xw4Var2;
        Throwable th;
        Object d;
        rr7 rr7Var;
        xw4 xw4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        rr7 rr7Var2;
        try {
            try {
                try {
                    if (wy2Var instanceof qq7) {
                        qq7Var = (qq7) wy2Var;
                        int i2 = qq7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            qq7Var.f = i2 - TLObject.FLAG_31;
                            obj = qq7Var.d;
                            i = qq7Var.f;
                            sz2Var = sz2.a;
                            if (i != 0) {
                                wzh.b(obj);
                                qq7Var.a = this;
                                qq7Var.b = xw4Var;
                                tr7Var = this.g;
                                qq7Var.c = tr7Var;
                                qq7Var.f = 1;
                                xw4Var2 = xw4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) qq7Var.c;
                                        closeable = (Closeable) qq7Var.b;
                                        rr7Var2 = (rr7) qq7Var.a;
                                        try {
                                            wzh.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                i0h.a(closeable, null);
                                                ((tr7) rr7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = rr7Var2;
                                                ((tr7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) qq7Var.c;
                                    rr7Var = (rr7) qq7Var.b;
                                    xw4Var3 = (xw4) qq7Var.a;
                                    try {
                                        wzh.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            qq7Var.a = rr7Var;
                                            qq7Var.b = closeable;
                                            qq7Var.c = fileLock2;
                                            qq7Var.f = 3;
                                            invoke = xw4Var3.invoke(qq7Var);
                                            if (invoke != sz2Var) {
                                                rr7Var2 = rr7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                i0h.a(closeable, null);
                                                ((tr7) rr7Var2).f(null);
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
                                ?? r8 = (rr7) qq7Var.c;
                                xw4 xw4Var4 = (xw4) qq7Var.b;
                                sq7 sq7Var = (sq7) qq7Var.a;
                                wzh.b(obj);
                                tr7Var = r8;
                                this = sq7Var;
                                xw4Var2 = xw4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            d8i d8iVar = j;
                            qq7Var.a = xw4Var2;
                            qq7Var.b = tr7Var;
                            qq7Var.c = fileOutputStream;
                            qq7Var.f = 2;
                            d = d8iVar.d(fileOutputStream, qq7Var);
                            if (d != sz2Var) {
                                tr7 tr7Var2 = tr7Var;
                                obj = d;
                                rr7Var = tr7Var2;
                                xw4Var3 = xw4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                qq7Var.a = rr7Var;
                                qq7Var.b = closeable;
                                qq7Var.c = fileLock2;
                                qq7Var.f = 3;
                                invoke = xw4Var3.invoke(qq7Var);
                                if (invoke != sz2Var) {
                                }
                            }
                            return sz2Var;
                        }
                    }
                    d8i d8iVar2 = j;
                    qq7Var.a = xw4Var2;
                    qq7Var.b = tr7Var;
                    qq7Var.c = fileOutputStream;
                    qq7Var.f = 2;
                    d = d8iVar2.d(fileOutputStream, qq7Var);
                    if (d != sz2Var) {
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
            obj = qq7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                i0h.a(xw4Var, th8);
                throw th9;
            }
        }
        qq7Var = new qq7(this, wy2Var);
        obj = qq7Var.d;
        i = qq7Var.f;
        sz2Var = sz2.a;
    }

    @Override // oy5
    public final fr4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [lx4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, rq7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [tr7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // oy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(lx4 lx4Var, wy2 wy2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        tr7 tr7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (wy2Var instanceof rq7) {
                rq7 rq7Var = (rq7) wy2Var;
                int i = rq7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    rq7Var.h = i - TLObject.FLAG_31;
                    r3 = rq7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            tr7Var = r3.a;
                            try {
                                wzh.b(obj);
                                z = r1;
                                if (z) {
                                    tr7Var.f(null);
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
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        tr7 tr7Var2 = r3.a;
                        try {
                            wzh.b(obj);
                            r1 = z2;
                            r3 = tr7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                i0h.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                tr7Var = r3;
                                if (r1 != 0) {
                                    tr7Var.f(null);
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
                    wzh.b(obj);
                    tr7 tr7Var3 = this.g;
                    boolean e = tr7Var3.e();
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
                                r3.a = tr7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = lx4Var.invoke(valueOf, r3);
                                if (obj != sz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = tr7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    i0h.a(fileInputStream, null);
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
                            r3.a = tr7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = lx4Var.invoke(bool, r3);
                            if (obj != sz2Var) {
                                tr7Var = tr7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return sz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        tr7Var = tr7Var3;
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
                    i0h.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    tr7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new rq7(this, wy2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
