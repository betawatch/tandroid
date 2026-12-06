// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tn7 implements wv5 {
    public static final fje j = new fje();
    public final oz2 a;
    public final File b;
    public final qj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final qo7 g;
    public final kob h;
    public final kob i;

    public tn7(oz2 oz2Var, File file) {
        oz2Var.getClass();
        this.a = oz2Var;
        this.b = file;
        Object obj = wn7.b;
        this.c = new qj1(new ea3(file, null, (byte) 1), c54.a, -2, b21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new qo7();
        this.h = new kob(new qn7(this, (byte) 1));
        this.i = new kob(new qn7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                pg.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // wv5
    public final Object a(ra3 ra3Var) {
        if (this.i.b == zj5.d) {
            return e3e.c(this.a, new pn7(this, null, (byte) 1), ra3Var);
        }
        return new Integer(gma.b.nativeIncrementAndGetCounterValue(((gma) this.i.getValue()).a));
    }

    @Override // wv5
    public final Object b(bz2 bz2Var) {
        if (this.i.b == zj5.d) {
            return e3e.c(this.a, new pn7(this, null, (byte) 0), bz2Var);
        }
        return new Integer(gma.b.nativeGetCounterValue(((gma) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [oo7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [av4, java.io.Closeable, java.lang.Object] */
    @Override // wv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(av4 av4Var, bz2 bz2Var) {
        rn7 rn7Var;
        Object obj;
        int i;
        xz2 xz2Var;
        qo7 qo7Var;
        av4 av4Var2;
        Throwable th;
        Object h;
        oo7 oo7Var;
        av4 av4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        oo7 oo7Var2;
        try {
            try {
                try {
                    if (bz2Var instanceof rn7) {
                        rn7Var = (rn7) bz2Var;
                        int i2 = rn7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            rn7Var.f = i2 - TLObject.FLAG_31;
                            obj = rn7Var.d;
                            i = rn7Var.f;
                            xz2Var = xz2.a;
                            if (i != 0) {
                                i6f.b(obj);
                                rn7Var.a = this;
                                rn7Var.b = av4Var;
                                qo7Var = this.g;
                                rn7Var.c = qo7Var;
                                rn7Var.f = 1;
                                av4Var2 = av4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) rn7Var.c;
                                        closeable = (Closeable) rn7Var.b;
                                        oo7Var2 = (oo7) rn7Var.a;
                                        try {
                                            i6f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                t4e.a(closeable, null);
                                                ((qo7) oo7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = oo7Var2;
                                                ((qo7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) rn7Var.c;
                                    oo7Var = (oo7) rn7Var.b;
                                    av4Var3 = (av4) rn7Var.a;
                                    try {
                                        i6f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            rn7Var.a = oo7Var;
                                            rn7Var.b = closeable;
                                            rn7Var.c = fileLock2;
                                            rn7Var.f = 3;
                                            invoke = av4Var3.invoke(rn7Var);
                                            if (invoke != xz2Var) {
                                                oo7Var2 = oo7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                t4e.a(closeable, null);
                                                ((qo7) oo7Var2).f(null);
                                                return obj;
                                            }
                                            return xz2Var;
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
                                ?? r8 = (oo7) rn7Var.c;
                                av4 av4Var4 = (av4) rn7Var.b;
                                tn7 tn7Var = (tn7) rn7Var.a;
                                i6f.b(obj);
                                qo7Var = r8;
                                this = tn7Var;
                                av4Var2 = av4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            fje fjeVar = j;
                            rn7Var.a = av4Var2;
                            rn7Var.b = qo7Var;
                            rn7Var.c = fileOutputStream;
                            rn7Var.f = 2;
                            h = fjeVar.h(fileOutputStream, rn7Var);
                            if (h != xz2Var) {
                                qo7 qo7Var2 = qo7Var;
                                obj = h;
                                oo7Var = qo7Var2;
                                av4Var3 = av4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                rn7Var.a = oo7Var;
                                rn7Var.b = closeable;
                                rn7Var.c = fileLock2;
                                rn7Var.f = 3;
                                invoke = av4Var3.invoke(rn7Var);
                                if (invoke != xz2Var) {
                                }
                            }
                            return xz2Var;
                        }
                    }
                    fje fjeVar2 = j;
                    rn7Var.a = av4Var2;
                    rn7Var.b = qo7Var;
                    rn7Var.c = fileOutputStream;
                    rn7Var.f = 2;
                    h = fjeVar2.h(fileOutputStream, rn7Var);
                    if (h != xz2Var) {
                    }
                    return xz2Var;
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
            obj = rn7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                t4e.a(av4Var, th8);
                throw th9;
            }
        }
        rn7Var = new rn7(this, bz2Var);
        obj = rn7Var.d;
        i = rn7Var.f;
        xz2Var = xz2.a;
    }

    @Override // wv5
    public final qp4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [ov4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, sn7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [qo7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // wv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ov4 ov4Var, bz2 bz2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        qo7 qo7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (bz2Var instanceof sn7) {
                sn7 sn7Var = (sn7) bz2Var;
                int i = sn7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    sn7Var.h = i - TLObject.FLAG_31;
                    r3 = sn7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            qo7Var = r3.a;
                            try {
                                i6f.b(obj);
                                z = r1;
                                if (z) {
                                    qo7Var.f(null);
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
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        qo7 qo7Var2 = r3.a;
                        try {
                            i6f.b(obj);
                            r1 = z2;
                            r3 = qo7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                t4e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                qo7Var = r3;
                                if (r1 != 0) {
                                    qo7Var.f(null);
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
                    i6f.b(obj);
                    qo7 qo7Var3 = this.g;
                    boolean e = qo7Var3.e();
                    xz2 xz2Var = xz2.a;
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
                                r3.a = qo7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = ov4Var.invoke(valueOf, r3);
                                if (obj != xz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = qo7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    t4e.a(fileInputStream, null);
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
                            r3.a = qo7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = ov4Var.invoke(bool, r3);
                            if (obj != xz2Var) {
                                qo7Var = qo7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return xz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        qo7Var = qo7Var3;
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
                    t4e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    qo7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new sn7(this, bz2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
