// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cn7 implements iv5 {
    public static final lhe j = new lhe();
    public final jz2 a;
    public final File b;
    public final kj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final zn7 g;
    public final pmb h;
    public final pmb i;

    public cn7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = fn7.b;
        this.c = new kj1(new z93(file, null, (byte) 1), x44.a, -2, v11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new zn7();
        this.h = new pmb(new zm7(this, (byte) 1));
        this.i = new pmb(new zm7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ig.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // iv5
    public final Object a(ma3 ma3Var) {
        if (this.i.b == kj5.d) {
            return k1e.c(this.a, new ym7(this, null, (byte) 1), ma3Var);
        }
        return new Integer(nka.b.nativeIncrementAndGetCounterValue(((nka) this.i.getValue()).a));
    }

    @Override // iv5
    public final Object b(wy2 wy2Var) {
        if (this.i.b == kj5.d) {
            return k1e.c(this.a, new ym7(this, null, (byte) 0), wy2Var);
        }
        return new Integer(nka.b.nativeGetCounterValue(((nka) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [xn7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, mu4] */
    @Override // iv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(mu4 mu4Var, wy2 wy2Var) {
        an7 an7Var;
        Object obj;
        int i;
        sz2 sz2Var;
        zn7 zn7Var;
        mu4 mu4Var2;
        Throwable th;
        Object i2;
        xn7 xn7Var;
        mu4 mu4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        xn7 xn7Var2;
        try {
            try {
                try {
                    if (wy2Var instanceof an7) {
                        an7Var = (an7) wy2Var;
                        int i3 = an7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            an7Var.f = i3 - TLObject.FLAG_31;
                            obj = an7Var.d;
                            i = an7Var.f;
                            sz2Var = sz2.a;
                            if (i != 0) {
                                k4f.b(obj);
                                an7Var.a = this;
                                an7Var.b = mu4Var;
                                zn7Var = this.g;
                                an7Var.c = zn7Var;
                                an7Var.f = 1;
                                mu4Var2 = mu4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            knb.g("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) an7Var.c;
                                        closeable = (Closeable) an7Var.b;
                                        xn7Var2 = (xn7) an7Var.a;
                                        try {
                                            k4f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                z2e.a(closeable, null);
                                                ((zn7) xn7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = xn7Var2;
                                                ((zn7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) an7Var.c;
                                    xn7Var = (xn7) an7Var.b;
                                    mu4Var3 = (mu4) an7Var.a;
                                    try {
                                        k4f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            an7Var.a = xn7Var;
                                            an7Var.b = closeable;
                                            an7Var.c = fileLock2;
                                            an7Var.f = 3;
                                            invoke = mu4Var3.invoke(an7Var);
                                            if (invoke != sz2Var) {
                                                xn7Var2 = xn7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                z2e.a(closeable, null);
                                                ((zn7) xn7Var2).f(null);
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
                                ?? r8 = (xn7) an7Var.c;
                                mu4 mu4Var4 = (mu4) an7Var.b;
                                cn7 cn7Var = (cn7) an7Var.a;
                                k4f.b(obj);
                                zn7Var = r8;
                                this = cn7Var;
                                mu4Var2 = mu4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            lhe lheVar = j;
                            an7Var.a = mu4Var2;
                            an7Var.b = zn7Var;
                            an7Var.c = fileOutputStream;
                            an7Var.f = 2;
                            i2 = lheVar.i(fileOutputStream, an7Var);
                            if (i2 != sz2Var) {
                                zn7 zn7Var2 = zn7Var;
                                obj = i2;
                                xn7Var = zn7Var2;
                                mu4Var3 = mu4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                an7Var.a = xn7Var;
                                an7Var.b = closeable;
                                an7Var.c = fileLock2;
                                an7Var.f = 3;
                                invoke = mu4Var3.invoke(an7Var);
                                if (invoke != sz2Var) {
                                }
                            }
                            return sz2Var;
                        }
                    }
                    lhe lheVar2 = j;
                    an7Var.a = mu4Var2;
                    an7Var.b = zn7Var;
                    an7Var.c = fileOutputStream;
                    an7Var.f = 2;
                    i2 = lheVar2.i(fileOutputStream, an7Var);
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
            obj = an7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                z2e.a(mu4Var, th8);
                throw th9;
            }
        }
        an7Var = new an7(this, wy2Var);
        obj = an7Var.d;
        i = an7Var.f;
        sz2Var = sz2.a;
    }

    @Override // iv5
    public final fp4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [av4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [bn7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [zn7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // iv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(av4 av4Var, wy2 wy2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        zn7 zn7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (wy2Var instanceof bn7) {
                bn7 bn7Var = (bn7) wy2Var;
                int i = bn7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    bn7Var.h = i - TLObject.FLAG_31;
                    r3 = bn7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            zn7Var = r3.a;
                            try {
                                k4f.b(obj);
                                z = r1;
                                if (z) {
                                    zn7Var.f(null);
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
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        zn7 zn7Var2 = r3.a;
                        try {
                            k4f.b(obj);
                            r1 = z2;
                            r3 = zn7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                z2e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                zn7Var = r3;
                                if (r1 != 0) {
                                    zn7Var.f(null);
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
                    k4f.b(obj);
                    zn7 zn7Var3 = this.g;
                    boolean e = zn7Var3.e();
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
                                r3.a = zn7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = av4Var.invoke(valueOf, r3);
                                if (obj != sz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = zn7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    z2e.a(fileInputStream, null);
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
                            r3.a = zn7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = av4Var.invoke(bool, r3);
                            if (obj != sz2Var) {
                                zn7Var = zn7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return sz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        zn7Var = zn7Var3;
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
                    z2e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    zn7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new bn7(this, wy2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
