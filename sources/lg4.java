// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lg4 implements nl2 {
    public final File a;
    public final xfa b;
    public final wv5 c;
    public final hg4 d;
    public final AtomicBoolean e;
    public final qo7 f;

    public lg4(File file, xfa xfaVar, wv5 wv5Var, hg4 hg4Var) {
        xfaVar.getClass();
        wv5Var.getClass();
        this.a = file;
        this.b = xfaVar;
        this.c = wv5Var;
        this.d = hg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new qo7();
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
    public final Object a(ba3 ba3Var, cz2 cz2Var) {
        jg4 jg4Var;
        int i;
        boolean e;
        Throwable th;
        sf4 sf4Var;
        lg4 lg4Var;
        boolean z;
        if (cz2Var instanceof jg4) {
            jg4Var = (jg4) cz2Var;
            int i2 = jg4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jg4Var.f = i2 - TLObject.FLAG_31;
                Object obj = jg4Var.d;
                i = jg4Var.f;
                if (i != 0) {
                    i6f.b(obj);
                    if (this.e.get()) {
                        fpb.c("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        sf4 sf4Var2 = new sf4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            jg4Var.a = this;
                            jg4Var.b = sf4Var2;
                            jg4Var.c = e;
                            jg4Var.f = 1;
                            Object a = ba3Var.a(sf4Var2, valueOf, jg4Var);
                            Object obj2 = xz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            lg4Var = this;
                            z = e;
                            obj = a;
                            sf4Var = sf4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            sf4Var = sf4Var2;
                            sf4Var.close();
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
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = jg4Var.c;
                    sf4Var = jg4Var.b;
                    lg4Var = jg4Var.a;
                    try {
                        i6f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = lg4Var;
                        th = th4;
                        try {
                            sf4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            bte.a(th, th5);
                            throw th;
                        }
                    }
                }
                sf4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        lg4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = lg4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        jg4Var = new jg4(this, cz2Var);
        Object obj3 = jg4Var.d;
        i = jg4Var.f;
        if (i != 0) {
        }
        sf4Var.close();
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
    public final Object b(ra3 ra3Var, cz2 cz2Var) {
        kg4 kg4Var;
        int i;
        xz2 xz2Var;
        File file;
        oo7 oo7Var;
        ov4 ov4Var;
        wg4 wg4Var;
        Throwable th;
        wg4 wg4Var2;
        lg4 lg4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (cz2Var instanceof kg4) {
                            kg4Var = (kg4) cz2Var;
                            int i2 = kg4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                kg4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = kg4Var.e;
                                i = kg4Var.h;
                                xz2Var = xz2.a;
                                if (i != 0) {
                                    i6f.b(obj);
                                    if (this.e.get()) {
                                        fpb.c("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            pg.e(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    kg4Var.a = this;
                                    kg4Var.b = ra3Var;
                                    qo7 qo7Var = this.f;
                                    kg4Var.c = qo7Var;
                                    kg4Var.h = 1;
                                    if (qo7Var.d(kg4Var) != xz2Var) {
                                        oo7Var = qo7Var;
                                        ov4Var = ra3Var;
                                    }
                                    return xz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    wg4Var2 = kg4Var.d;
                                    file2 = (File) kg4Var.c;
                                    oo7Var = (oo7) kg4Var.b;
                                    lg4Var = kg4Var.a;
                                    try {
                                        i6f.b(obj);
                                        try {
                                            wg4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = lg4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? m10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + lg4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((qo7) oo7Var).f(null);
                                        return chc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            wg4Var2.close();
                                        } catch (Throwable th4) {
                                            bte.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                oo7 oo7Var2 = (oo7) kg4Var.c;
                                ov4 ov4Var2 = (ov4) kg4Var.b;
                                lg4 lg4Var2 = kg4Var.a;
                                i6f.b(obj);
                                oo7Var = oo7Var2;
                                this = lg4Var2;
                                ov4Var = ov4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                xfa xfaVar = this.b;
                                xfaVar.getClass();
                                wg4Var = new wg4(file, xfaVar);
                                kg4Var.a = this;
                                kg4Var.b = oo7Var;
                                kg4Var.c = file;
                                kg4Var.d = wg4Var;
                                kg4Var.h = 2;
                                if (ov4Var.invoke(wg4Var, kg4Var) != xz2Var) {
                                    lg4Var = this;
                                    file2 = file;
                                    wg4Var2 = wg4Var;
                                    wg4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return xz2Var;
                            }
                        }
                        kg4Var.a = this;
                        kg4Var.b = oo7Var;
                        kg4Var.c = file;
                        kg4Var.d = wg4Var;
                        kg4Var.h = 2;
                        if (ov4Var.invoke(wg4Var, kg4Var) != xz2Var) {
                        }
                        return xz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        wg4Var2 = wg4Var;
                        wg4Var2.close();
                        throw th;
                    }
                    xfa xfaVar2 = this.b;
                    xfaVar2.getClass();
                    wg4Var = new wg4(file, xfaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((qo7) oo7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = ra3Var;
        }
        kg4Var = new kg4(this, cz2Var);
        Object obj2 = kg4Var.e;
        i = kg4Var.h;
        xz2Var = xz2.a;
    }

    @Override // nl2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
