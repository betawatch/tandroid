// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kk7 implements ns5 {
    public static final pde j = new pde();
    public final vx2 a;
    public final File b;
    public final li1 c;
    public final String d;
    public final String e;
    public final String f;
    public final hl7 g;
    public final jjb h;
    public final jjb i;

    public kk7(vx2 vx2Var, File file) {
        vx2Var.getClass();
        this.a = vx2Var;
        this.b = file;
        Object obj = nk7.b;
        this.c = new li1(new j83(file, null, (byte) 1), d34.a, -2, y01.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new hl7();
        this.h = new jjb(new hk7(this, (byte) 1));
        this.i = new jjb(new hk7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ag.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // ns5
    public final Object a(w83 w83Var) {
        if (this.i.b == og5.d) {
            return cxd.c(this.a, new gk7(this, null, (byte) 1), w83Var);
        }
        return new Integer(lha.b.nativeIncrementAndGetCounterValue(((lha) this.i.getValue()).a));
    }

    @Override // ns5
    public final Object b(ix2 ix2Var) {
        if (this.i.b == og5.d) {
            return cxd.c(this.a, new gk7(this, null, (byte) 0), ix2Var);
        }
        return new Integer(lha.b.nativeGetCounterValue(((lha) this.i.getValue()).a));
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
    /* JADX WARN: Type inference failed for: r8v21, types: [fl7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, rs4] */
    @Override // ns5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(rs4 rs4Var, ix2 ix2Var) {
        ik7 ik7Var;
        Object obj;
        int i;
        ey2 ey2Var;
        hl7 hl7Var;
        rs4 rs4Var2;
        Throwable th;
        Object h;
        fl7 fl7Var;
        rs4 rs4Var3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        fl7 fl7Var2;
        try {
            try {
                try {
                    if (ix2Var instanceof ik7) {
                        ik7Var = (ik7) ix2Var;
                        int i2 = ik7Var.f;
                        if ((i2 & TLObject.FLAG_31) != 0) {
                            ik7Var.f = i2 - TLObject.FLAG_31;
                            obj = ik7Var.d;
                            i = ik7Var.f;
                            ey2Var = ey2.a;
                            if (i != 0) {
                                k0f.b(obj);
                                ik7Var.a = this;
                                ik7Var.b = rs4Var;
                                hl7Var = this.g;
                                ik7Var.c = hl7Var;
                                ik7Var.f = 1;
                                rs4Var2 = rs4Var;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) ik7Var.c;
                                        closeable = (Closeable) ik7Var.b;
                                        fl7Var2 = (fl7) ik7Var.a;
                                        try {
                                            k0f.b(obj);
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                ryd.a(closeable, null);
                                                ((hl7) fl7Var2).f(null);
                                                return obj;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = fl7Var2;
                                                ((hl7) obj).f(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) ik7Var.c;
                                    fl7Var = (fl7) ik7Var.b;
                                    rs4Var3 = (rs4) ik7Var.a;
                                    try {
                                        k0f.b(obj);
                                        fileLock2 = (FileLock) obj;
                                        try {
                                            ik7Var.a = fl7Var;
                                            ik7Var.b = closeable;
                                            ik7Var.c = fileLock2;
                                            ik7Var.f = 3;
                                            invoke = rs4Var3.invoke(ik7Var);
                                            if (invoke != ey2Var) {
                                                fl7Var2 = fl7Var;
                                                fileLock = fileLock2;
                                                obj = invoke;
                                                if (fileLock != null) {
                                                }
                                                ryd.a(closeable, null);
                                                ((hl7) fl7Var2).f(null);
                                                return obj;
                                            }
                                            return ey2Var;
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
                                ?? r8 = (fl7) ik7Var.c;
                                rs4 rs4Var4 = (rs4) ik7Var.b;
                                kk7 kk7Var = (kk7) ik7Var.a;
                                k0f.b(obj);
                                hl7Var = r8;
                                this = kk7Var;
                                rs4Var2 = rs4Var4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.h.getValue());
                            pde pdeVar = j;
                            ik7Var.a = rs4Var2;
                            ik7Var.b = hl7Var;
                            ik7Var.c = fileOutputStream;
                            ik7Var.f = 2;
                            h = pdeVar.h(fileOutputStream, ik7Var);
                            if (h != ey2Var) {
                                hl7 hl7Var2 = hl7Var;
                                obj = h;
                                fl7Var = hl7Var2;
                                rs4Var3 = rs4Var2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj;
                                ik7Var.a = fl7Var;
                                ik7Var.b = closeable;
                                ik7Var.c = fileLock2;
                                ik7Var.f = 3;
                                invoke = rs4Var3.invoke(ik7Var);
                                if (invoke != ey2Var) {
                                }
                            }
                            return ey2Var;
                        }
                    }
                    pde pdeVar2 = j;
                    ik7Var.a = rs4Var2;
                    ik7Var.b = hl7Var;
                    ik7Var.c = fileOutputStream;
                    ik7Var.f = 2;
                    h = pdeVar2.h(fileOutputStream, ik7Var);
                    if (h != ey2Var) {
                    }
                    return ey2Var;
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
            obj = ik7Var;
            try {
                throw th8;
            } catch (Throwable th9) {
                ryd.a(rs4Var, th8);
                throw th9;
            }
        }
        ik7Var = new ik7(this, ix2Var);
        obj = ik7Var.d;
        i = ik7Var.f;
        ey2Var = ey2.a;
    }

    @Override // ns5
    public final jn4 d() {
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
    /* JADX WARN: Type inference failed for: r18v0, types: [ft4] */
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
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, jk7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [hl7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // ns5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ft4 ft4Var, ix2 ix2Var) {
        ?? r3;
        ?? r4;
        ?? r1;
        hl7 hl7Var;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean z;
        try {
            if (ix2Var instanceof jk7) {
                jk7 jk7Var = (jk7) ix2Var;
                int i = jk7Var.h;
                if ((i & TLObject.FLAG_31) != 0) {
                    jk7Var.h = i - TLObject.FLAG_31;
                    r3 = jk7Var;
                    Object obj = r3.e;
                    r4 = r3.h;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.d;
                            hl7Var = r3.a;
                            try {
                                k0f.b(obj);
                                z = r1;
                                if (z) {
                                    hl7Var.f(null);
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
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.d;
                        fileLock2 = r3.c;
                        fileInputStream = r3.b;
                        hl7 hl7Var2 = r3.a;
                        try {
                            k0f.b(obj);
                            r1 = z2;
                            r3 = hl7Var2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                ryd.a(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.f(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                hl7Var = r3;
                                if (r1 != 0) {
                                    hl7Var.f(null);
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
                    k0f.b(obj);
                    hl7 hl7Var3 = this.g;
                    boolean e = hl7Var3.e();
                    ey2 ey2Var = ey2.a;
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
                                r3.a = hl7Var3;
                                r3.b = fileInputStream2;
                                r3.c = fileLock;
                                r3.d = e;
                                r3.h = 2;
                                obj = ft4Var.invoke(valueOf, r3);
                                if (obj != ey2Var) {
                                    fileLock2 = fileLock;
                                    r3 = hl7Var3;
                                    r1 = e;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    ryd.a(fileInputStream, null);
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
                            r3.a = hl7Var3;
                            r3.d = e;
                            r3.h = 1;
                            obj = ft4Var.invoke(bool, r3);
                            if (obj != ey2Var) {
                                hl7Var = hl7Var3;
                                z = e;
                                if (z) {
                                }
                                return obj;
                            }
                        }
                        return ey2Var;
                    } catch (Throwable th6) {
                        th = th6;
                        hl7Var = hl7Var3;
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
                    ryd.a(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    hl7Var = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new jk7(this, ix2Var);
        Object obj2 = r3.e;
        r4 = r3.h;
    }
}
