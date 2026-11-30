// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ml7 implements qt5 {
    public static final jfe j = new jfe();
    public final xx2 a;
    public final File b;
    public final li1 c;
    public final String d;
    public final String e;
    public final String f;
    public final jm7 g;
    public final qkb h;
    public final qkb i;

    public ml7(xx2 xx2Var, File file) {
        xx2Var.getClass();
        this.a = xx2Var;
        this.b = file;
        Object obj = pl7.b;
        this.c = new li1(new m83(file, null, (byte) 1), g34.a, -2, y01.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new jm7();
        this.h = new qkb(new jl7(this, (byte) 1));
        this.i = new qkb(new jl7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                bg.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // qt5
    public final Object a(z83 z83Var) {
        if (this.i.b == sh5.d) {
            return czd.c(this.a, new il7(this, null, (byte) 1), z83Var);
        }
        return new Integer(ria.b.nativeIncrementAndGetCounterValue(((ria) this.i.getValue()).a));
    }

    @Override // qt5
    public final Object b(kx2 kx2Var) {
        if (this.i.b == sh5.d) {
            return czd.c(this.a, new il7(this, null, (byte) 0), kx2Var);
        }
        return new Integer(ria.b.nativeGetCounterValue(((ria) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [hm7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, ws4] */
    @Override // qt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ws4 ws4Var, kx2 kx2Var) {
        kl7 kl7Var;
        Object obj;
        int i;
        gy2 gy2Var;
        jm7 jm7Var;
        ws4 ws4Var2;
        Throwable th;
        Object h;
        hm7 hm7Var;
        ws4 ws4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        hm7 hm7Var2;
        try {
            try {
                try {
                    if (kx2Var instanceof kl7) {
                        kl7Var = (kl7) kx2Var;
                        int i2 = kl7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            kl7Var.f = i2 - TLObject.FLAG_31;
                            obj = kl7Var.d;
                            i = kl7Var.f;
                            gy2Var = gy2.a;
                            if (i != 0) {
                                e2f.b(obj);
                                kl7Var.a = this;
                                kl7Var.b = ws4Var;
                                jm7Var = this.g;
                                kl7Var.c = jm7Var;
                                kl7Var.f = 1;
                                ws4Var2 = ws4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            llb.g("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) kl7Var.c;
                                        closeable = (Closeable) kl7Var.b;
                                        hm7Var2 = (hm7) kl7Var.a;
                                        try {
                                            e2f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                q0e.a(closeable, null);
                                                ((jm7) hm7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = hm7Var2;
                                                ((jm7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) kl7Var.c;
                                    hm7Var = (hm7) kl7Var.b;
                                    ws4Var3 = (ws4) kl7Var.a;
                                    try {
                                        e2f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            kl7Var.a = hm7Var;
                                            kl7Var.b = closeable;
                                            kl7Var.c = fileLock2;
                                            kl7Var.f = 3;
                                            invoke = ws4Var3.invoke(kl7Var);
                                            if (invoke != gy2Var) {
                                                hm7Var2 = hm7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                q0e.a(closeable, null);
                                                ((jm7) hm7Var2).f(null);
                                                return obj;
                                            }
                                            return gy2Var;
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
                                ?? r8 = (hm7) kl7Var.c;
                                ws4 ws4Var4 = (ws4) kl7Var.b;
                                ml7 ml7Var = (ml7) kl7Var.a;
                                e2f.b(obj);
                                jm7Var = r8;
                                this = ml7Var;
                                ws4Var2 = ws4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            jfe jfeVar = j;
                            kl7Var.a = ws4Var2;
                            kl7Var.b = jm7Var;
                            kl7Var.c = fileOutputStream;
                            kl7Var.f = 2;
                            h = jfeVar.h(fileOutputStream, kl7Var);
                            if (h != gy2Var) {
                                jm7 jm7Var2 = jm7Var;
                                obj = h;
                                hm7Var = jm7Var2;
                                ws4Var3 = ws4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                kl7Var.a = hm7Var;
                                kl7Var.b = closeable;
                                kl7Var.c = fileLock2;
                                kl7Var.f = 3;
                                invoke = ws4Var3.invoke(kl7Var);
                                if (invoke != gy2Var) {
                                }
                            }
                            return gy2Var;
                        }
                    }
                    jfe jfeVar2 = j;
                    kl7Var.a = ws4Var2;
                    kl7Var.b = jm7Var;
                    kl7Var.c = fileOutputStream;
                    kl7Var.f = 2;
                    h = jfeVar2.h(fileOutputStream, kl7Var);
                    if (h != gy2Var) {
                    }
                    return gy2Var;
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
            obj = kl7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                q0e.a(ws4Var, th8);
                throw th9;
            }
        }
        kl7Var = new kl7(this, kx2Var);
        obj = kl7Var.d;
        i = kl7Var.f;
        gy2Var = gy2.a;
    }

    @Override // qt5
    public final on4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [kt4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, ll7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [jm7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // qt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kt4 kt4Var, kx2 kx2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        jm7 jm7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (kx2Var instanceof ll7) {
                ll7 ll7Var = (ll7) kx2Var;
                int i = ll7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    ll7Var.h = i - TLObject.FLAG_31;
                    r3 = ll7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            jm7Var = r3.a;
                            try {
                                e2f.b(obj);
                                z = r1;
                                if (z) {
                                    jm7Var.f(null);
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
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        jm7 jm7Var2 = r3.a;
                        try {
                            e2f.b(obj);
                            r1 = z2;
                            r3 = jm7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                q0e.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                jm7Var = r3;
                                if (r1 != 0) {
                                    jm7Var.f(null);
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
                    e2f.b(obj);
                    jm7 jm7Var3 = this.g;
                    boolean e = jm7Var3.e();
                    gy2 gy2Var = gy2.a;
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
                                r3.a = jm7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = kt4Var.invoke(valueOf, r3);
                                if (obj != gy2Var) {
                                    fileLock2 = fileLock;
                                    r3 = jm7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    q0e.a(fileInputStream, null);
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
                            r3.a = jm7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = kt4Var.invoke(bool, r3);
                            if (obj != gy2Var) {
                                jm7Var = jm7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return gy2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        jm7Var = jm7Var3;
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
                    q0e.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    jm7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new ll7(this, kx2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
