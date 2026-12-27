// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rl4 implements bo2 {
    public final File a;
    public final bra b;
    public final b46 c;
    public final nl4 d;
    public final AtomicBoolean e;
    public final sx7 f;

    public rl4(File file, bra braVar, b46 b46Var, nl4 nl4Var) {
        braVar.getClass();
        b46Var.getClass();
        this.a = file;
        this.b = braVar;
        this.c = b46Var;
        this.d = nl4Var;
        this.e = new AtomicBoolean(false);
        this.f = new sx7();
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
    public final Object a(uc3 uc3Var, q13 q13Var) {
        pl4 pl4Var;
        int i;
        boolean e;
        Throwable th;
        xk4 xk4Var;
        rl4 rl4Var;
        boolean z;
        if (q13Var instanceof pl4) {
            pl4Var = (pl4) q13Var;
            int i2 = pl4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pl4Var.f = i2 - TLObject.FLAG_31;
                Object obj = pl4Var.d;
                i = pl4Var.f;
                if (i != 0) {
                    q5h.b(obj);
                    if (this.e.get()) {
                        dld.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        xk4 xk4Var2 = new xk4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            pl4Var.a = this;
                            pl4Var.b = xk4Var2;
                            pl4Var.c = e;
                            pl4Var.f = 1;
                            Object a = uc3Var.a(xk4Var2, valueOf, pl4Var);
                            Object obj2 = l23.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            rl4Var = this;
                            z = e;
                            obj = a;
                            xk4Var = xk4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            xk4Var = xk4Var2;
                            xk4Var.close();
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
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = pl4Var.c;
                    xk4Var = pl4Var.b;
                    rl4Var = pl4Var.a;
                    try {
                        q5h.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = rl4Var;
                        th = th4;
                        try {
                            xk4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            qsg.a(th, th5);
                            throw th;
                        }
                    }
                }
                xk4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        rl4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = rl4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        pl4Var = new pl4(this, q13Var);
        Object obj3 = pl4Var.d;
        i = pl4Var.f;
        if (i != 0) {
        }
        xk4Var.close();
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
    public final Object b(kd3 kd3Var, q13 q13Var) {
        ql4 ql4Var;
        int i;
        l23 l23Var;
        File file;
        qx7 qx7Var;
        k15 k15Var;
        cm4 cm4Var;
        Throwable th;
        cm4 cm4Var2;
        rl4 rl4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (q13Var instanceof ql4) {
                            ql4Var = (ql4) q13Var;
                            int i2 = ql4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                ql4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = ql4Var.e;
                                i = ql4Var.h;
                                l23Var = l23.a;
                                if (i != 0) {
                                    q5h.b(obj);
                                    if (this.e.get()) {
                                        dld.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            yz.b(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    ql4Var.a = this;
                                    ql4Var.b = kd3Var;
                                    sx7 sx7Var = this.f;
                                    ql4Var.c = sx7Var;
                                    ql4Var.h = 1;
                                    if (sx7Var.d(ql4Var) != l23Var) {
                                        qx7Var = sx7Var;
                                        k15Var = kd3Var;
                                    }
                                    return l23Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        dld.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    cm4Var2 = ql4Var.d;
                                    file2 = (File) ql4Var.c;
                                    qx7Var = (qx7) ql4Var.b;
                                    rl4Var = ql4Var.a;
                                    try {
                                        q5h.b(obj);
                                        try {
                                            cm4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = rl4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? z20.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + rl4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((sx7) qx7Var).f(null);
                                        return rde.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            cm4Var2.close();
                                        } catch (Throwable th4) {
                                            qsg.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                qx7 qx7Var2 = (qx7) ql4Var.c;
                                k15 k15Var2 = (k15) ql4Var.b;
                                rl4 rl4Var2 = ql4Var.a;
                                q5h.b(obj);
                                qx7Var = qx7Var2;
                                this = rl4Var2;
                                k15Var = k15Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                bra braVar = this.b;
                                braVar.getClass();
                                cm4Var = new cm4(file, braVar);
                                ql4Var.a = this;
                                ql4Var.b = qx7Var;
                                ql4Var.c = file;
                                ql4Var.d = cm4Var;
                                ql4Var.h = 2;
                                if (k15Var.invoke(cm4Var, ql4Var) != l23Var) {
                                    rl4Var = this;
                                    file2 = file;
                                    cm4Var2 = cm4Var;
                                    cm4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return l23Var;
                            }
                        }
                        ql4Var.a = this;
                        ql4Var.b = qx7Var;
                        ql4Var.c = file;
                        ql4Var.d = cm4Var;
                        ql4Var.h = 2;
                        if (k15Var.invoke(cm4Var, ql4Var) != l23Var) {
                        }
                        return l23Var;
                    } catch (Throwable th5) {
                        th = th5;
                        cm4Var2 = cm4Var;
                        cm4Var2.close();
                        throw th;
                    }
                    bra braVar2 = this.b;
                    braVar2.getClass();
                    cm4Var = new cm4(file, braVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((sx7) qx7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = kd3Var;
        }
        ql4Var = new ql4(this, q13Var);
        Object obj2 = ql4Var.e;
        i = ql4Var.h;
        l23Var = l23.a;
    }

    @Override // bo2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
