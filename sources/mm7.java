// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mm7 implements ev5 {
    public static final wii j = new wii(23);
    public final ux2 a;
    public final File b;
    public final hj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final on7 g;
    public final vjb h;
    public final vjb i;

    public mm7(ux2 ux2Var, File file) {
        ux2Var.getClass();
        this.a = ux2Var;
        this.b = file;
        Object obj = pm7.b;
        this.c = new hj1(new m83(file, null, (byte) 1), c44.a, -2, f21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new on7();
        this.h = new vjb(new jm7(this, (byte) 1));
        this.i = new vjb(new jm7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                fz.c(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // ev5
    public final Object a(z83 z83Var) {
        if (this.i.b == ojh.d) {
            return w4h.c(this.a, new im7(this, null, (byte) 1), z83Var);
        }
        return new Integer(pia.b.nativeIncrementAndGetCounterValue(((pia) this.i.getValue()).a));
    }

    @Override // ev5
    public final Object b(hx2 hx2Var) {
        if (this.i.b == ojh.d) {
            return w4h.c(this.a, new im7(this, null, (byte) 0), hx2Var);
        }
        return new Integer(pia.b.nativeGetCounterValue(((pia) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [mn7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [hu4, java.io.Closeable, java.lang.Object] */
    @Override // ev5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(hu4 hu4Var, hx2 hx2Var) {
        km7 km7Var;
        Object obj;
        int i;
        dy2 dy2Var;
        on7 on7Var;
        hu4 hu4Var2;
        Throwable th;
        Object l;
        mn7 mn7Var;
        hu4 hu4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        mn7 mn7Var2;
        try {
            try {
                try {
                    if (hx2Var instanceof km7) {
                        km7Var = (km7) hx2Var;
                        int i2 = km7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            km7Var.f = i2 - TLObject.FLAG_31;
                            obj = km7Var.d;
                            i = km7Var.f;
                            dy2Var = dy2.a;
                            if (i != 0) {
                                x7i.b(obj);
                                km7Var.a = this;
                                km7Var.b = hu4Var;
                                on7Var = this.g;
                                km7Var.c = on7Var;
                                km7Var.f = 1;
                                hu4Var2 = hu4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            une.b("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) km7Var.c;
                                        closeable = (Closeable) km7Var.b;
                                        mn7Var2 = (mn7) km7Var.a;
                                        try {
                                            x7i.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                xmh.a(closeable, null);
                                                ((on7) mn7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = mn7Var2;
                                                ((on7) obj).f(null);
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
                                    mn7Var = (mn7) km7Var.b;
                                    hu4Var3 = (hu4) km7Var.a;
                                    try {
                                        x7i.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            km7Var.a = mn7Var;
                                            km7Var.b = closeable;
                                            km7Var.c = fileLock2;
                                            km7Var.f = 3;
                                            invoke = hu4Var3.invoke(km7Var);
                                            if (invoke != dy2Var) {
                                                mn7Var2 = mn7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                xmh.a(closeable, null);
                                                ((on7) mn7Var2).f(null);
                                                return obj;
                                            }
                                            return dy2Var;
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
                                ?? r8 = (mn7) km7Var.c;
                                hu4 hu4Var4 = (hu4) km7Var.b;
                                mm7 mm7Var = (mm7) km7Var.a;
                                x7i.b(obj);
                                on7Var = r8;
                                this = mm7Var;
                                hu4Var2 = hu4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            wii wiiVar = j;
                            km7Var.a = hu4Var2;
                            km7Var.b = on7Var;
                            km7Var.c = fileOutputStream;
                            km7Var.f = 2;
                            l = wiiVar.l(fileOutputStream, km7Var);
                            if (l != dy2Var) {
                                on7 on7Var2 = on7Var;
                                obj = l;
                                mn7Var = on7Var2;
                                hu4Var3 = hu4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                km7Var.a = mn7Var;
                                km7Var.b = closeable;
                                km7Var.c = fileLock2;
                                km7Var.f = 3;
                                invoke = hu4Var3.invoke(km7Var);
                                if (invoke != dy2Var) {
                                }
                            }
                            return dy2Var;
                        }
                    }
                    wii wiiVar2 = j;
                    km7Var.a = hu4Var2;
                    km7Var.b = on7Var;
                    km7Var.c = fileOutputStream;
                    km7Var.f = 2;
                    l = wiiVar2.l(fileOutputStream, km7Var);
                    if (l != dy2Var) {
                    }
                    return dy2Var;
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
                xmh.a(hu4Var, th8);
                throw th9;
            }
        }
        km7Var = new km7(this, hx2Var);
        obj = km7Var.d;
        i = km7Var.f;
        dy2Var = dy2.a;
    }

    @Override // ev5
    public final to4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [vu4] */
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
    /* JADX WARN: Type inference failed for: r3v7, types: [on7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ev5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(vu4 vu4Var, hx2 hx2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        on7 on7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (hx2Var instanceof lm7) {
                lm7 lm7Var = (lm7) hx2Var;
                int i = lm7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    lm7Var.h = i - TLObject.FLAG_31;
                    r3 = lm7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            on7Var = r3.a;
                            try {
                                x7i.b(obj);
                                z = r1;
                                if (z) {
                                    on7Var.f(null);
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
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        on7 on7Var2 = r3.a;
                        try {
                            x7i.b(obj);
                            r1 = z2;
                            r3 = on7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                xmh.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                on7Var = r3;
                                if (r1 != 0) {
                                    on7Var.f(null);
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
                    x7i.b(obj);
                    on7 on7Var3 = this.g;
                    boolean e = on7Var3.e();
                    dy2 dy2Var = dy2.a;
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
                                r3.a = on7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = vu4Var.invoke(valueOf, r3);
                                if (obj != dy2Var) {
                                    fileLock2 = fileLock;
                                    r3 = on7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    xmh.a(fileInputStream, null);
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
                            r3.a = on7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = vu4Var.invoke(bool, r3);
                            if (obj != dy2Var) {
                                on7Var = on7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return dy2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        on7Var = on7Var3;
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
                    xmh.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    on7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new lm7(this, hx2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
