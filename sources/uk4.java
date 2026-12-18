// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uk4 implements gn2 {
    public final File a;
    public final spa b;
    public final c36 c;
    public final qk4 d;
    public final AtomicBoolean e;
    public final lw7 f;

    public uk4(File file, spa spaVar, c36 c36Var, qk4 qk4Var) {
        spaVar.getClass();
        c36Var.getClass();
        this.a = file;
        this.b = spaVar;
        this.c = c36Var;
        this.d = qk4Var;
        this.e = new AtomicBoolean(false);
        this.f = new lw7();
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
    public final Object a(yb3 yb3Var, w03 w03Var) {
        sk4 sk4Var;
        int i;
        boolean e;
        Throwable th;
        ak4 ak4Var;
        uk4 uk4Var;
        boolean z;
        if (w03Var instanceof sk4) {
            sk4Var = (sk4) w03Var;
            int i2 = sk4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sk4Var.f = i2 - TLObject.FLAG_31;
                Object obj = sk4Var.d;
                i = sk4Var.f;
                if (i != 0) {
                    wjf.b(obj);
                    if (this.e.get()) {
                        wzb.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        ak4 ak4Var2 = new ak4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            sk4Var.a = this;
                            sk4Var.b = ak4Var2;
                            sk4Var.c = e;
                            sk4Var.f = 1;
                            Object a = yb3Var.a(ak4Var2, valueOf, sk4Var);
                            Object obj2 = r13.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            uk4Var = this;
                            z = e;
                            obj = a;
                            ak4Var = ak4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            ak4Var = ak4Var2;
                            ak4Var.close();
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
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = sk4Var.c;
                    ak4Var = sk4Var.b;
                    uk4Var = sk4Var.a;
                    try {
                        wjf.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = uk4Var;
                        th = th4;
                        try {
                            ak4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            v6f.a(th, th5);
                            throw th;
                        }
                    }
                }
                ak4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        uk4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = uk4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        sk4Var = new sk4(this, w03Var);
        Object obj3 = sk4Var.d;
        i = sk4Var.f;
        if (i != 0) {
        }
        ak4Var.close();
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
    public final Object b(oc3 oc3Var, w03 w03Var) {
        tk4 tk4Var;
        int i;
        r13 r13Var;
        File file;
        jw7 jw7Var;
        l05 l05Var;
        fl4 fl4Var;
        Throwable th;
        fl4 fl4Var2;
        uk4 uk4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (w03Var instanceof tk4) {
                            tk4Var = (tk4) w03Var;
                            int i2 = tk4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                tk4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = tk4Var.e;
                                i = tk4Var.h;
                                r13Var = r13.a;
                                if (i != 0) {
                                    wjf.b(obj);
                                    if (this.e.get()) {
                                        wzb.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            wg.e(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    tk4Var.a = this;
                                    tk4Var.b = oc3Var;
                                    lw7 lw7Var = this.f;
                                    tk4Var.c = lw7Var;
                                    tk4Var.h = 1;
                                    if (lw7Var.d(tk4Var) != r13Var) {
                                        jw7Var = lw7Var;
                                        l05Var = oc3Var;
                                    }
                                    return r13Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    fl4Var2 = tk4Var.d;
                                    file2 = (File) tk4Var.c;
                                    jw7Var = (jw7) tk4Var.b;
                                    uk4Var = tk4Var.a;
                                    try {
                                        wjf.b(obj);
                                        try {
                                            fl4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = uk4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? a20.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + uk4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((lw7) jw7Var).f(null);
                                        return fsc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            fl4Var2.close();
                                        } catch (Throwable th4) {
                                            v6f.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                jw7 jw7Var2 = (jw7) tk4Var.c;
                                l05 l05Var2 = (l05) tk4Var.b;
                                uk4 uk4Var2 = tk4Var.a;
                                wjf.b(obj);
                                jw7Var = jw7Var2;
                                this = uk4Var2;
                                l05Var = l05Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                spa spaVar = this.b;
                                spaVar.getClass();
                                fl4Var = new fl4(file, spaVar);
                                tk4Var.a = this;
                                tk4Var.b = jw7Var;
                                tk4Var.c = file;
                                tk4Var.d = fl4Var;
                                tk4Var.h = 2;
                                if (l05Var.invoke(fl4Var, tk4Var) != r13Var) {
                                    uk4Var = this;
                                    file2 = file;
                                    fl4Var2 = fl4Var;
                                    fl4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return r13Var;
                            }
                        }
                        tk4Var.a = this;
                        tk4Var.b = jw7Var;
                        tk4Var.c = file;
                        tk4Var.d = fl4Var;
                        tk4Var.h = 2;
                        if (l05Var.invoke(fl4Var, tk4Var) != r13Var) {
                        }
                        return r13Var;
                    } catch (Throwable th5) {
                        th = th5;
                        fl4Var2 = fl4Var;
                        fl4Var2.close();
                        throw th;
                    }
                    spa spaVar2 = this.b;
                    spaVar2.getClass();
                    fl4Var = new fl4(file, spaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((lw7) jw7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = oc3Var;
        }
        tk4Var = new tk4(this, w03Var);
        Object obj2 = tk4Var.e;
        i = tk4Var.h;
        r13Var = r13.a;
    }

    @Override // gn2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
