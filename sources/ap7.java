// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ap7 implements ax5 {
    public static final yje j = new yje();
    public final tz2 a;
    public final File b;
    public final uj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final xp7 g;
    public final gpb h;
    public final gpb i;

    public ap7(tz2 tz2Var, File file) {
        tz2Var.getClass();
        this.a = tz2Var;
        this.b = file;
        Object obj = dp7.b;
        this.c = new uj1(new ja3(file, null, (byte) 1), g54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new xp7();
        this.h = new gpb(new xo7(this, (byte) 1));
        this.i = new gpb(new xo7(this, (byte) 0));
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

    @Override // ax5
    public final Object a(wa3 wa3Var) {
        if (this.i.b == dl5.d) {
            return x3e.c(this.a, new wo7(this, null, (byte) 1), wa3Var);
        }
        return new Integer(cna.b.nativeIncrementAndGetCounterValue(((cna) this.i.getValue()).a));
    }

    @Override // ax5
    public final Object b(gz2 gz2Var) {
        if (this.i.b == dl5.d) {
            return x3e.c(this.a, new wo7(this, null, (byte) 0), gz2Var);
        }
        return new Integer(cna.b.nativeGetCounterValue(((cna) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [vp7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [fv4, java.io.Closeable, java.lang.Object] */
    @Override // ax5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fv4 fv4Var, gz2 gz2Var) {
        yo7 yo7Var;
        Object obj;
        int i;
        c03 c03Var;
        xp7 xp7Var;
        fv4 fv4Var2;
        Throwable th;
        Object h;
        vp7 vp7Var;
        fv4 fv4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        vp7 vp7Var2;
        try {
            try {
                try {
                    if (gz2Var instanceof yo7) {
                        yo7Var = (yo7) gz2Var;
                        int i2 = yo7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            yo7Var.f = i2 - TLObject.FLAG_31;
                            obj = yo7Var.d;
                            i = yo7Var.f;
                            c03Var = c03.a;
                            if (i != 0) {
                                f7f.b(obj);
                                yo7Var.a = this;
                                yo7Var.b = fv4Var;
                                xp7Var = this.g;
                                yo7Var.c = xp7Var;
                                yo7Var.f = 1;
                                fv4Var2 = fv4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) yo7Var.c;
                                        closeable = (Closeable) yo7Var.b;
                                        vp7Var2 = (vp7) yo7Var.a;
                                        try {
                                            f7f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                m5e.a(closeable, null);
                                                ((xp7) vp7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = vp7Var2;
                                                ((xp7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) yo7Var.c;
                                    vp7Var = (vp7) yo7Var.b;
                                    fv4Var3 = (fv4) yo7Var.a;
                                    try {
                                        f7f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            yo7Var.a = vp7Var;
                                            yo7Var.b = closeable;
                                            yo7Var.c = fileLock2;
                                            yo7Var.f = 3;
                                            invoke = fv4Var3.invoke(yo7Var);
                                            if (invoke != c03Var) {
                                                vp7Var2 = vp7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                m5e.a(closeable, null);
                                                ((xp7) vp7Var2).f(null);
                                                return obj;
                                            }
                                            return c03Var;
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
                                ?? r8 = (vp7) yo7Var.c;
                                fv4 fv4Var4 = (fv4) yo7Var.b;
                                ap7 ap7Var = (ap7) yo7Var.a;
                                f7f.b(obj);
                                xp7Var = r8;
                                this = ap7Var;
                                fv4Var2 = fv4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            yje yjeVar = j;
                            yo7Var.a = fv4Var2;
                            yo7Var.b = xp7Var;
                            yo7Var.c = fileOutputStream;
                            yo7Var.f = 2;
                            h = yjeVar.h(fileOutputStream, yo7Var);
                            if (h != c03Var) {
                                xp7 xp7Var2 = xp7Var;
                                obj = h;
                                vp7Var = xp7Var2;
                                fv4Var3 = fv4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                yo7Var.a = vp7Var;
                                yo7Var.b = closeable;
                                yo7Var.c = fileLock2;
                                yo7Var.f = 3;
                                invoke = fv4Var3.invoke(yo7Var);
                                if (invoke != c03Var) {
                                }
                            }
                            return c03Var;
                        }
                    }
                    yje yjeVar2 = j;
                    yo7Var.a = fv4Var2;
                    yo7Var.b = xp7Var;
                    yo7Var.c = fileOutputStream;
                    yo7Var.f = 2;
                    h = yjeVar2.h(fileOutputStream, yo7Var);
                    if (h != c03Var) {
                    }
                    return c03Var;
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
            obj = yo7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                m5e.a(fv4Var, th8);
                throw th9;
            }
        }
        yo7Var = new yo7(this, gz2Var);
        obj = yo7Var.d;
        i = yo7Var.f;
        c03Var = c03.a;
    }

    @Override // ax5
    public final wp4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [tv4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, zo7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [xp7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ax5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(tv4 tv4Var, gz2 gz2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        xp7 xp7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (gz2Var instanceof zo7) {
                zo7 zo7Var = (zo7) gz2Var;
                int i = zo7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    zo7Var.h = i - TLObject.FLAG_31;
                    r3 = zo7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            xp7Var = r3.a;
                            try {
                                f7f.b(obj);
                                z = r1;
                                if (z) {
                                    xp7Var.f(null);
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
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        xp7 xp7Var2 = r3.a;
                        try {
                            f7f.b(obj);
                            r1 = z2;
                            r3 = xp7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                m5e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                xp7Var = r3;
                                if (r1 != 0) {
                                    xp7Var.f(null);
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
                    f7f.b(obj);
                    xp7 xp7Var3 = this.g;
                    boolean e = xp7Var3.e();
                    c03 c03Var = c03.a;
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
                                r3.a = xp7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = tv4Var.invoke(valueOf, r3);
                                if (obj != c03Var) {
                                    fileLock2 = fileLock;
                                    r3 = xp7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    m5e.a(fileInputStream, null);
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
                            r3.a = xp7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = tv4Var.invoke(bool, r3);
                            if (obj != c03Var) {
                                xp7Var = xp7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return c03Var;
                    } catch (Throwable th6) {
                        th = th6;
                        xp7Var = xp7Var3;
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
                    m5e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    xp7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new zo7(this, gz2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
