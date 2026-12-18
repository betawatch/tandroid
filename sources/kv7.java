// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kv7 implements c36 {
    public static final bt7 j = new bt7();
    public final i13 a;
    public final File b;
    public final pk1 c;
    public final String d;
    public final String e;
    public final String f;
    public final lw7 g;
    public final bzb h;
    public final bzb i;

    public kv7(i13 i13Var, File file) {
        i13Var.getClass();
        this.a = i13Var;
        this.b = file;
        Object obj = nv7.b;
        this.c = new pk1(new bc3(file, null, (byte) 1), o84.a, -2, y21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new lw7();
        this.h = new bzb(new hv7(this, (byte) 1));
        this.i = new bzb(new hv7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                wg.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // c36
    public final Object a(oc3 oc3Var) {
        if (this.i.b == ewe.c) {
            return lge.c(this.a, new gv7(this, null, (byte) 1), oc3Var);
        }
        return new Integer(iwa.b.nativeIncrementAndGetCounterValue(((iwa) this.i.getValue()).a));
    }

    @Override // c36
    public final Object b(v03 v03Var) {
        if (this.i.b == ewe.c) {
            return lge.c(this.a, new gv7(this, null, (byte) 0), v03Var);
        }
        return new Integer(iwa.b.nativeGetCounterValue(((iwa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [jw7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, xz4] */
    @Override // c36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(xz4 xz4Var, v03 v03Var) {
        iv7 iv7Var;
        Object obj;
        int i;
        r13 r13Var;
        lw7 lw7Var;
        xz4 xz4Var2;
        Throwable th;
        Object d;
        jw7 jw7Var;
        xz4 xz4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        jw7 jw7Var2;
        try {
            try {
                try {
                    if (v03Var instanceof iv7) {
                        iv7Var = (iv7) v03Var;
                        int i2 = iv7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            iv7Var.f = i2 - TLObject.FLAG_31;
                            obj = iv7Var.d;
                            i = iv7Var.f;
                            r13Var = r13.a;
                            if (i != 0) {
                                wjf.b(obj);
                                iv7Var.a = this;
                                iv7Var.b = xz4Var;
                                lw7Var = this.g;
                                iv7Var.c = lw7Var;
                                iv7Var.f = 1;
                                xz4Var2 = xz4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) iv7Var.c;
                                        closeable = (Closeable) iv7Var.b;
                                        jw7Var2 = (jw7) iv7Var.a;
                                        try {
                                            wjf.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                iie.a(closeable, null);
                                                ((lw7) jw7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = jw7Var2;
                                                ((lw7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) iv7Var.c;
                                    jw7Var = (jw7) iv7Var.b;
                                    xz4Var3 = (xz4) iv7Var.a;
                                    try {
                                        wjf.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            iv7Var.a = jw7Var;
                                            iv7Var.b = closeable;
                                            iv7Var.c = fileLock2;
                                            iv7Var.f = 3;
                                            invoke = xz4Var3.invoke(iv7Var);
                                            if (invoke != r13Var) {
                                                jw7Var2 = jw7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                iie.a(closeable, null);
                                                ((lw7) jw7Var2).f(null);
                                                return obj;
                                            }
                                            return r13Var;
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
                                ?? r8 = (jw7) iv7Var.c;
                                xz4 xz4Var4 = (xz4) iv7Var.b;
                                kv7 kv7Var = (kv7) iv7Var.a;
                                wjf.b(obj);
                                lw7Var = r8;
                                this = kv7Var;
                                xz4Var2 = xz4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            bt7 bt7Var = j;
                            iv7Var.a = xz4Var2;
                            iv7Var.b = lw7Var;
                            iv7Var.c = fileOutputStream;
                            iv7Var.f = 2;
                            d = bt7Var.d(fileOutputStream, iv7Var);
                            if (d != r13Var) {
                                lw7 lw7Var2 = lw7Var;
                                obj = d;
                                jw7Var = lw7Var2;
                                xz4Var3 = xz4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                iv7Var.a = jw7Var;
                                iv7Var.b = closeable;
                                iv7Var.c = fileLock2;
                                iv7Var.f = 3;
                                invoke = xz4Var3.invoke(iv7Var);
                                if (invoke != r13Var) {
                                }
                            }
                            return r13Var;
                        }
                    }
                    bt7 bt7Var2 = j;
                    iv7Var.a = xz4Var2;
                    iv7Var.b = lw7Var;
                    iv7Var.c = fileOutputStream;
                    iv7Var.f = 2;
                    d = bt7Var2.d(fileOutputStream, iv7Var);
                    if (d != r13Var) {
                    }
                    return r13Var;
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
            obj = iv7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                iie.a(xz4Var, th8);
                throw th9;
            }
        }
        iv7Var = new iv7(this, v03Var);
        obj = iv7Var.d;
        i = iv7Var.f;
        r13Var = r13.a;
    }

    @Override // c36
    public final du4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [l05] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, jv7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [lw7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // c36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(l05 l05Var, v03 v03Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        lw7 lw7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (v03Var instanceof jv7) {
                jv7 jv7Var = (jv7) v03Var;
                int i = jv7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    jv7Var.h = i - TLObject.FLAG_31;
                    r3 = jv7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            lw7Var = r3.a;
                            try {
                                wjf.b(obj);
                                z = r1;
                                if (z) {
                                    lw7Var.f(null);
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
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        lw7 lw7Var2 = r3.a;
                        try {
                            wjf.b(obj);
                            r1 = z2;
                            r3 = lw7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                iie.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                lw7Var = r3;
                                if (r1 != 0) {
                                    lw7Var.f(null);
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
                    wjf.b(obj);
                    lw7 lw7Var3 = this.g;
                    boolean e = lw7Var3.e();
                    r13 r13Var = r13.a;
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
                                r3.a = lw7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = l05Var.invoke(valueOf, r3);
                                if (obj != r13Var) {
                                    fileLock2 = fileLock;
                                    r3 = lw7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    iie.a(fileInputStream, null);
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
                            r3.a = lw7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = l05Var.invoke(bool, r3);
                            if (obj != r13Var) {
                                lw7Var = lw7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return r13Var;
                    } catch (Throwable th6) {
                        th = th6;
                        lw7Var = lw7Var3;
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
                    iie.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    lw7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new jv7(this, v03Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
