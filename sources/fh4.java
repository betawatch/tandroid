// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fh4 implements dm2 {
    public final File a;
    public final vha b;
    public final zx5 c;
    public final bh4 d;
    public final AtomicBoolean e;
    public final mq7 f;

    public fh4(File file, vha vhaVar, zx5 zx5Var, bh4 bh4Var) {
        vhaVar.getClass();
        zx5Var.getClass();
        this.a = file;
        this.b = vhaVar;
        this.c = zx5Var;
        this.d = bh4Var;
        this.e = new AtomicBoolean(false);
        this.f = new mq7();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|(1:(3:9|10|11)(2:42|43))(2:44|(7:46|47|48|49|50|51|(1:53)(1:54))(2:58|59))|12|13|14|(2:(1:17)|18)(2:20|21)))|60|6|(0)(0)|12|13|14|(0)(0)|(2:(0)|(1:40))) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(sa3 sa3Var, rz2 rz2Var) {
        dh4 dh4Var;
        int i;
        boolean e;
        Throwable th;
        mg4 mg4Var;
        fh4 fh4Var;
        boolean z;
        if (rz2Var instanceof dh4) {
            dh4Var = (dh4) rz2Var;
            int i2 = dh4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dh4Var.f = i2 - TLObject.FLAG_31;
                Object obj = dh4Var.d;
                i = dh4Var.f;
                if (i != 0) {
                    e9f.b(obj);
                    if (this.e.get()) {
                        vrb.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        mg4 mg4Var2 = new mg4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            dh4Var.a = this;
                            dh4Var.b = mg4Var2;
                            dh4Var.c = e;
                            dh4Var.f = 1;
                            Object a = sa3Var.a(mg4Var2, valueOf, dh4Var);
                            Object obj2 = m03.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            fh4Var = this;
                            z = e;
                            obj = a;
                            mg4Var = mg4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            mg4Var = mg4Var2;
                            mg4Var.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (e) {
                            this.f.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = dh4Var.c;
                    mg4Var = dh4Var.b;
                    fh4Var = dh4Var.a;
                    try {
                        e9f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = fh4Var;
                        th = th4;
                        try {
                            mg4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            yve.a(th, th5);
                            throw th;
                        }
                    }
                }
                mg4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        fh4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = fh4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        dh4Var = new dh4(this, rz2Var);
        Object obj3 = dh4Var.d;
        i = dh4Var.f;
        if (i != 0) {
        }
        mg4Var.close();
        th = null;
        if (th != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cd A[Catch: IOException -> 0x011f, all -> 0x012c, TRY_ENTER, TryCatch #3 {IOException -> 0x011f, blocks: (B:18:0x00cd, B:20:0x00d3, B:22:0x00db, B:24:0x00e6, B:25:0x0106, B:27:0x00e0, B:30:0x0111, B:37:0x011e, B:40:0x011b), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0111 A[Catch: IOException -> 0x011f, all -> 0x012c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x011f, blocks: (B:18:0x00cd, B:20:0x00d3, B:22:0x00db, B:24:0x00e6, B:25:0x0106, B:27:0x00e0, B:30:0x0111, B:37:0x011e, B:40:0x011b), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ib3 ib3Var, rz2 rz2Var) {
        eh4 eh4Var;
        int i;
        m03 m03Var;
        File file;
        kq7 kq7Var;
        jw4 jw4Var;
        qh4 qh4Var;
        Throwable th;
        qh4 qh4Var2;
        fh4 fh4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (rz2Var instanceof eh4) {
                            eh4Var = (eh4) rz2Var;
                            int i2 = eh4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                eh4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = eh4Var.e;
                                i = eh4Var.h;
                                m03Var = m03.a;
                                if (i != 0) {
                                    e9f.b(obj);
                                    if (this.e.get()) {
                                        vrb.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            vg.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    eh4Var.a = this;
                                    eh4Var.b = ib3Var;
                                    mq7 mq7Var = this.f;
                                    eh4Var.c = mq7Var;
                                    eh4Var.h = 1;
                                    if (mq7Var.d(eh4Var) != m03Var) {
                                        kq7Var = mq7Var;
                                        jw4Var = ib3Var;
                                    }
                                    return m03Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    qh4Var2 = eh4Var.d;
                                    file2 = (File) eh4Var.c;
                                    kq7Var = (kq7) eh4Var.b;
                                    fh4Var = eh4Var.a;
                                    try {
                                        e9f.b(obj);
                                        try {
                                            qh4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = fh4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? q10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + fh4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((mq7) kq7Var).f(null);
                                        return qjc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            qh4Var2.close();
                                        } catch (Throwable th4) {
                                            yve.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                kq7 kq7Var2 = (kq7) eh4Var.c;
                                jw4 jw4Var2 = (jw4) eh4Var.b;
                                fh4 fh4Var2 = eh4Var.a;
                                e9f.b(obj);
                                kq7Var = kq7Var2;
                                this = fh4Var2;
                                jw4Var = jw4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                vha vhaVar = this.b;
                                vhaVar.getClass();
                                qh4Var = new qh4(file, vhaVar);
                                eh4Var.a = this;
                                eh4Var.b = kq7Var;
                                eh4Var.c = file;
                                eh4Var.d = qh4Var;
                                eh4Var.h = 2;
                                if (jw4Var.invoke(qh4Var, eh4Var) != m03Var) {
                                    fh4Var = this;
                                    file2 = file;
                                    qh4Var2 = qh4Var;
                                    qh4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return m03Var;
                            }
                        }
                        eh4Var.a = this;
                        eh4Var.b = kq7Var;
                        eh4Var.c = file;
                        eh4Var.d = qh4Var;
                        eh4Var.h = 2;
                        if (jw4Var.invoke(qh4Var, eh4Var) != m03Var) {
                        }
                        return m03Var;
                    } catch (Throwable th5) {
                        th = th5;
                        qh4Var2 = qh4Var;
                        qh4Var2.close();
                        throw th;
                    }
                    vha vhaVar2 = this.b;
                    vhaVar2.getClass();
                    qh4Var = new qh4(file, vhaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((mq7) kq7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = ib3Var;
        }
        eh4Var = new eh4(this, rz2Var);
        Object obj2 = eh4Var.e;
        i = eh4Var.h;
        m03Var = m03.a;
    }

    @Override // dm2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
