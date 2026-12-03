// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bn7 implements hv5 {
    public static final khe j = new khe();
    public final jz2 a;
    public final File b;
    public final kj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final yn7 g;
    public final omb h;
    public final omb i;

    public bn7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = en7.b;
        this.c = new kj1(new z93(file, null, (byte) 1), x44.a, -2, v11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new yn7();
        this.h = new omb(new ym7(this, (byte) 1));
        this.i = new omb(new ym7(this, (byte) 0));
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

    @Override // hv5
    public final Object a(ma3 ma3Var) {
        if (this.i.b == jj5.d) {
            return j1e.c(this.a, new xm7(this, null, (byte) 1), ma3Var);
        }
        return new Integer(mka.b.nativeIncrementAndGetCounterValue(((mka) this.i.getValue()).a));
    }

    @Override // hv5
    public final Object b(wy2 wy2Var) {
        if (this.i.b == jj5.d) {
            return j1e.c(this.a, new xm7(this, null, (byte) 0), wy2Var);
        }
        return new Integer(mka.b.nativeGetCounterValue(((mka) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [wn7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, lu4] */
    @Override // hv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(lu4 lu4Var, wy2 wy2Var) {
        zm7 zm7Var;
        Object obj;
        int i;
        sz2 sz2Var;
        yn7 yn7Var;
        lu4 lu4Var2;
        Throwable th;
        Object i2;
        wn7 wn7Var;
        lu4 lu4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        wn7 wn7Var2;
        try {
            try {
                try {
                    if (wy2Var instanceof zm7) {
                        zm7Var = (zm7) wy2Var;
                        int i3 = zm7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            zm7Var.f = i3 - TLObject.FLAG_31;
                            obj = zm7Var.d;
                            i = zm7Var.f;
                            sz2Var = sz2.a;
                            if (i != 0) {
                                j4f.b(obj);
                                zm7Var.a = this;
                                zm7Var.b = lu4Var;
                                yn7Var = this.g;
                                zm7Var.c = yn7Var;
                                zm7Var.f = 1;
                                lu4Var2 = lu4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) zm7Var.c;
                                        closeable = (Closeable) zm7Var.b;
                                        wn7Var2 = (wn7) zm7Var.a;
                                        try {
                                            j4f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                y2e.a(closeable, null);
                                                ((yn7) wn7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = wn7Var2;
                                                ((yn7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) zm7Var.c;
                                    wn7Var = (wn7) zm7Var.b;
                                    lu4Var3 = (lu4) zm7Var.a;
                                    try {
                                        j4f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            zm7Var.a = wn7Var;
                                            zm7Var.b = closeable;
                                            zm7Var.c = fileLock2;
                                            zm7Var.f = 3;
                                            invoke = lu4Var3.invoke(zm7Var);
                                            if (invoke != sz2Var) {
                                                wn7Var2 = wn7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                y2e.a(closeable, null);
                                                ((yn7) wn7Var2).f(null);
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
                                ?? r8 = (wn7) zm7Var.c;
                                lu4 lu4Var4 = (lu4) zm7Var.b;
                                bn7 bn7Var = (bn7) zm7Var.a;
                                j4f.b(obj);
                                yn7Var = r8;
                                this = bn7Var;
                                lu4Var2 = lu4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            khe kheVar = j;
                            zm7Var.a = lu4Var2;
                            zm7Var.b = yn7Var;
                            zm7Var.c = fileOutputStream;
                            zm7Var.f = 2;
                            i2 = kheVar.i(fileOutputStream, zm7Var);
                            if (i2 != sz2Var) {
                                yn7 yn7Var2 = yn7Var;
                                obj = i2;
                                wn7Var = yn7Var2;
                                lu4Var3 = lu4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                zm7Var.a = wn7Var;
                                zm7Var.b = closeable;
                                zm7Var.c = fileLock2;
                                zm7Var.f = 3;
                                invoke = lu4Var3.invoke(zm7Var);
                                if (invoke != sz2Var) {
                                }
                            }
                            return sz2Var;
                        }
                    }
                    khe kheVar2 = j;
                    zm7Var.a = lu4Var2;
                    zm7Var.b = yn7Var;
                    zm7Var.c = fileOutputStream;
                    zm7Var.f = 2;
                    i2 = kheVar2.i(fileOutputStream, zm7Var);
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
            obj = zm7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                y2e.a(lu4Var, th8);
                throw th9;
            }
        }
        zm7Var = new zm7(this, wy2Var);
        obj = zm7Var.d;
        i = zm7Var.f;
        sz2Var = sz2.a;
    }

    @Override // hv5
    public final ep4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [zu4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [an7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [yn7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // hv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(zu4 zu4Var, wy2 wy2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        yn7 yn7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (wy2Var instanceof an7) {
                an7 an7Var = (an7) wy2Var;
                int i = an7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    an7Var.h = i - TLObject.FLAG_31;
                    r3 = an7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            yn7Var = r3.a;
                            try {
                                j4f.b(obj);
                                z = r1;
                                if (z) {
                                    yn7Var.f(null);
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
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        yn7 yn7Var2 = r3.a;
                        try {
                            j4f.b(obj);
                            r1 = z2;
                            r3 = yn7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                y2e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                yn7Var = r3;
                                if (r1 != 0) {
                                    yn7Var.f(null);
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
                    j4f.b(obj);
                    yn7 yn7Var3 = this.g;
                    boolean e = yn7Var3.e();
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
                                r3.a = yn7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = zu4Var.invoke(valueOf, r3);
                                if (obj != sz2Var) {
                                    fileLock2 = fileLock;
                                    r3 = yn7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    y2e.a(fileInputStream, null);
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
                            r3.a = yn7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = zu4Var.invoke(bool, r3);
                            if (obj != sz2Var) {
                                yn7Var = yn7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return sz2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        yn7Var = yn7Var3;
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
                    y2e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    yn7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new an7(this, wy2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
