// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mm7 implements ou5 {
    public static final mge j = new mge();
    public final qy2 a;
    public final File b;
    public final xi1 c;
    public final String d;
    public final String e;
    public final String f;
    public final jn7 g;
    public final vlb h;
    public final vlb i;

    public mm7(qy2 qy2Var, File file) {
        qy2Var.getClass();
        this.a = qy2Var;
        this.b = file;
        Object obj = pm7.b;
        this.c = new xi1(new g93(file, null, (byte) 1), d44.a, -2, j11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new jn7();
        this.h = new vlb(new jm7(this, (byte) 1));
        this.i = new vlb(new jm7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ag.g(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // ou5
    public final Object a(t93 t93Var) {
        if (this.i.b == qi5.d) {
            return j0e.c(this.a, new im7(this, null, (byte) 1), t93Var);
        }
        return new Integer(wja.b.nativeIncrementAndGetCounterValue(((wja) this.i.getValue()).a));
    }

    @Override // ou5
    public final Object b(dy2 dy2Var) {
        if (this.i.b == qi5.d) {
            return j0e.c(this.a, new im7(this, null, (byte) 0), dy2Var);
        }
        return new Integer(wja.b.nativeGetCounterValue(((wja) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [hn7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, tt4] */
    @Override // ou5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(tt4 tt4Var, dy2 dy2Var) {
        km7 km7Var;
        Object obj;
        int i;
        zy2 zy2Var;
        jn7 jn7Var;
        tt4 tt4Var2;
        Throwable th;
        Object h;
        hn7 hn7Var;
        tt4 tt4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        hn7 hn7Var2;
        try {
            try {
                try {
                    if (dy2Var instanceof km7) {
                        km7Var = (km7) dy2Var;
                        int i2 = km7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            km7Var.f = i2 - TLObject.FLAG_31;
                            obj = km7Var.d;
                            i = km7Var.f;
                            zy2Var = zy2.a;
                            if (i != 0) {
                                l3f.b(obj);
                                km7Var.a = this;
                                km7Var.b = tt4Var;
                                jn7Var = this.g;
                                km7Var.c = jn7Var;
                                km7Var.f = 1;
                                tt4Var2 = tt4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) km7Var.c;
                                        closeable = (Closeable) km7Var.b;
                                        hn7Var2 = (hn7) km7Var.a;
                                        try {
                                            l3f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                y1e.a(closeable, null);
                                                ((jn7) hn7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = hn7Var2;
                                                ((jn7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) km7Var.c;
                                    hn7Var = (hn7) km7Var.b;
                                    tt4Var3 = (tt4) km7Var.a;
                                    try {
                                        l3f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            km7Var.a = hn7Var;
                                            km7Var.b = closeable;
                                            km7Var.c = fileLock2;
                                            km7Var.f = 3;
                                            invoke = tt4Var3.invoke(km7Var);
                                            if (invoke != zy2Var) {
                                                hn7Var2 = hn7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                y1e.a(closeable, null);
                                                ((jn7) hn7Var2).f(null);
                                                return obj;
                                            }
                                            return zy2Var;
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
                                ?? r8 = (hn7) km7Var.c;
                                tt4 tt4Var4 = (tt4) km7Var.b;
                                mm7 mm7Var = (mm7) km7Var.a;
                                l3f.b(obj);
                                jn7Var = r8;
                                this = mm7Var;
                                tt4Var2 = tt4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            mge mgeVar = j;
                            km7Var.a = tt4Var2;
                            km7Var.b = jn7Var;
                            km7Var.c = fileOutputStream;
                            km7Var.f = 2;
                            h = mgeVar.h(fileOutputStream, km7Var);
                            if (h != zy2Var) {
                                jn7 jn7Var2 = jn7Var;
                                obj = h;
                                hn7Var = jn7Var2;
                                tt4Var3 = tt4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                km7Var.a = hn7Var;
                                km7Var.b = closeable;
                                km7Var.c = fileLock2;
                                km7Var.f = 3;
                                invoke = tt4Var3.invoke(km7Var);
                                if (invoke != zy2Var) {
                                }
                            }
                            return zy2Var;
                        }
                    }
                    mge mgeVar2 = j;
                    km7Var.a = tt4Var2;
                    km7Var.b = jn7Var;
                    km7Var.c = fileOutputStream;
                    km7Var.f = 2;
                    h = mgeVar2.h(fileOutputStream, km7Var);
                    if (h != zy2Var) {
                    }
                    return zy2Var;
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
            obj = km7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                y1e.a(tt4Var, th8);
                throw th9;
            }
        }
        km7Var = new km7(this, dy2Var);
        obj = km7Var.d;
        i = km7Var.f;
        zy2Var = zy2.a;
    }

    @Override // ou5
    public final mo4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [hu4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, lm7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [jn7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ou5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hu4 hu4Var, dy2 dy2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        jn7 jn7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (dy2Var instanceof lm7) {
                lm7 lm7Var = (lm7) dy2Var;
                int i = lm7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    lm7Var.h = i - TLObject.FLAG_31;
                    r3 = lm7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            jn7Var = r3.a;
                            try {
                                l3f.b(obj);
                                z = r1;
                                if (z) {
                                    jn7Var.f(null);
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
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        jn7 jn7Var2 = r3.a;
                        try {
                            l3f.b(obj);
                            r1 = z2;
                            r3 = jn7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                y1e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                jn7Var = r3;
                                if (r1 != 0) {
                                    jn7Var.f(null);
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
                    l3f.b(obj);
                    jn7 jn7Var3 = this.g;
                    boolean e = jn7Var3.e();
                    zy2 zy2Var = zy2.a;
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
                                r3.a = jn7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = hu4Var.invoke(valueOf, r3);
                                if (obj != zy2Var) {
                                    fileLock2 = fileLock;
                                    r3 = jn7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    y1e.a(fileInputStream, null);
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
                            r3.a = jn7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = hu4Var.invoke(bool, r3);
                            if (obj != zy2Var) {
                                jn7Var = jn7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return zy2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        jn7Var = jn7Var3;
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
                    y1e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    jn7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new lm7(this, dy2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
