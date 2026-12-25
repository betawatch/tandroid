// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hw7 implements g46 {
    public static final zt7 j = new zt7();
    public final i23 a;
    public final File b;
    public final ml1 c;
    public final String d;
    public final String e;
    public final String f;
    public final ix7 g;
    public final wzb h;
    public final wzb i;

    public hw7(i23 i23Var, File file) {
        i23Var.getClass();
        this.a = i23Var;
        this.b = file;
        Object obj = kw7.b;
        this.c = new ml1(new dd3(file, null, (byte) 1), t94.a, -2, w31.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new ix7();
        this.h = new wzb(new ew7(this, (byte) 1));
        this.i = new wzb(new ew7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                a00.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // g46
    public final Object a(qd3 qd3Var) {
        if (this.i.b == jxe.c) {
            return the.c(this.a, new dw7(this, null, (byte) 1), qd3Var);
        }
        return new Integer(ywa.b.nativeIncrementAndGetCounterValue(((ywa) this.i.getValue()).a));
    }

    @Override // g46
    public final Object b(v13 v13Var) {
        if (this.i.b == jxe.c) {
            return the.c(this.a, new dw7(this, null, (byte) 0), v13Var);
        }
        return new Integer(ywa.b.nativeGetCounterValue(((ywa) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [gx7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [a15, java.io.Closeable, java.lang.Object] */
    @Override // g46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(a15 a15Var, v13 v13Var) {
        fw7 fw7Var;
        Object obj;
        int i;
        r23 r23Var;
        ix7 ix7Var;
        a15 a15Var2;
        Throwable th;
        Object i2;
        gx7 gx7Var;
        a15 a15Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        gx7 gx7Var2;
        try {
            try {
                try {
                    if (v13Var instanceof fw7) {
                        fw7Var = (fw7) v13Var;
                        int i3 = fw7Var.f;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            fw7Var.f = i3 - TLObject.FLAG_31;
                            obj = fw7Var.d;
                            i = fw7Var.f;
                            r23Var = r23.a;
                            if (i != 0) {
                                blf.b(obj);
                                fw7Var.a = this;
                                fw7Var.b = a15Var;
                                ix7Var = this.g;
                                fw7Var.c = ix7Var;
                                fw7Var.f = 1;
                                a15Var2 = a15Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            qac.g("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) fw7Var.c;
                                        closeable = (Closeable) fw7Var.b;
                                        gx7Var2 = (gx7) fw7Var.a;
                                        try {
                                            blf.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                hke.a(closeable, null);
                                                ((ix7) gx7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = gx7Var2;
                                                ((ix7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) fw7Var.c;
                                    gx7Var = (gx7) fw7Var.b;
                                    a15Var3 = (a15) fw7Var.a;
                                    try {
                                        blf.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            fw7Var.a = gx7Var;
                                            fw7Var.b = closeable;
                                            fw7Var.c = fileLock2;
                                            fw7Var.f = 3;
                                            invoke = a15Var3.invoke(fw7Var);
                                            if (invoke != r23Var) {
                                                gx7Var2 = gx7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                hke.a(closeable, null);
                                                ((ix7) gx7Var2).f(null);
                                                return obj;
                                            }
                                            return r23Var;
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
                                ?? r8 = (gx7) fw7Var.c;
                                a15 a15Var4 = (a15) fw7Var.b;
                                hw7 hw7Var = (hw7) fw7Var.a;
                                blf.b(obj);
                                ix7Var = r8;
                                this = hw7Var;
                                a15Var2 = a15Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            zt7 zt7Var = j;
                            fw7Var.a = a15Var2;
                            fw7Var.b = ix7Var;
                            fw7Var.c = fileOutputStream;
                            fw7Var.f = 2;
                            i2 = zt7Var.i(fileOutputStream, fw7Var);
                            if (i2 != r23Var) {
                                ix7 ix7Var2 = ix7Var;
                                obj = i2;
                                gx7Var = ix7Var2;
                                a15Var3 = a15Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                fw7Var.a = gx7Var;
                                fw7Var.b = closeable;
                                fw7Var.c = fileLock2;
                                fw7Var.f = 3;
                                invoke = a15Var3.invoke(fw7Var);
                                if (invoke != r23Var) {
                                }
                            }
                            return r23Var;
                        }
                    }
                    zt7 zt7Var2 = j;
                    fw7Var.a = a15Var2;
                    fw7Var.b = ix7Var;
                    fw7Var.c = fileOutputStream;
                    fw7Var.f = 2;
                    i2 = zt7Var2.i(fileOutputStream, fw7Var);
                    if (i2 != r23Var) {
                    }
                    return r23Var;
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
            obj = fw7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                hke.a(a15Var, th8);
                throw th9;
            }
        }
        fw7Var = new fw7(this, v13Var);
        obj = fw7Var.d;
        i = fw7Var.f;
        r23Var = r23.a;
    }

    @Override // g46
    public final gv4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [o15] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [gw7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [ix7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // g46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(o15 o15Var, v13 v13Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        ix7 ix7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (v13Var instanceof gw7) {
                gw7 gw7Var = (gw7) v13Var;
                int i = gw7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    gw7Var.h = i - TLObject.FLAG_31;
                    r3 = gw7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            ix7Var = r3.a;
                            try {
                                blf.b(obj);
                                z = r1;
                                if (z) {
                                    ix7Var.f(null);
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
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        ix7 ix7Var2 = r3.a;
                        try {
                            blf.b(obj);
                            r1 = z2;
                            r3 = ix7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                hke.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                ix7Var = r3;
                                if (r1 != 0) {
                                    ix7Var.f(null);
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
                    blf.b(obj);
                    ix7 ix7Var3 = this.g;
                    boolean e = ix7Var3.e();
                    r23 r23Var = r23.a;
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
                                r3.a = ix7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = o15Var.invoke(valueOf, r3);
                                if (obj != r23Var) {
                                    fileLock2 = fileLock;
                                    r3 = ix7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    hke.a(fileInputStream, null);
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
                            r3.a = ix7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = o15Var.invoke(bool, r3);
                            if (obj != r23Var) {
                                ix7Var = ix7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return r23Var;
                    } catch (Throwable th6) {
                        th = th6;
                        ix7Var = ix7Var3;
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
                    hke.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    ix7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new gw7(this, v13Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
