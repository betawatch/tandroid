// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class eh4 implements dm2 {
    public final File a;
    public final sha b;
    public final wx5 c;
    public final ah4 d;
    public final AtomicBoolean e;
    public final jq7 f;

    public eh4(File file, sha shaVar, wx5 wx5Var, ah4 ah4Var) {
        shaVar.getClass();
        wx5Var.getClass();
        this.a = file;
        this.b = shaVar;
        this.c = wx5Var;
        this.d = ah4Var;
        this.e = new AtomicBoolean(false);
        this.f = new jq7();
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
        ch4 ch4Var;
        int i;
        boolean e;
        Throwable th;
        lg4 lg4Var;
        eh4 eh4Var;
        boolean z;
        if (rz2Var instanceof ch4) {
            ch4Var = (ch4) rz2Var;
            int i2 = ch4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ch4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ch4Var.d;
                i = ch4Var.f;
                if (i != 0) {
                    a9f.b(obj);
                    if (this.e.get()) {
                        prb.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        lg4 lg4Var2 = new lg4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ch4Var.a = this;
                            ch4Var.b = lg4Var2;
                            ch4Var.c = e;
                            ch4Var.f = 1;
                            Object a = sa3Var.a(lg4Var2, valueOf, ch4Var);
                            Object obj2 = m03.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            eh4Var = this;
                            z = e;
                            obj = a;
                            lg4Var = lg4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            lg4Var = lg4Var2;
                            lg4Var.close();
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
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ch4Var.c;
                    lg4Var = ch4Var.b;
                    eh4Var = ch4Var.a;
                    try {
                        a9f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = eh4Var;
                        th = th4;
                        try {
                            lg4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            uve.a(th, th5);
                            throw th;
                        }
                    }
                }
                lg4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        eh4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = eh4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ch4Var = new ch4(this, rz2Var);
        Object obj3 = ch4Var.d;
        i = ch4Var.f;
        if (i != 0) {
        }
        lg4Var.close();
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
        dh4 dh4Var;
        int i;
        m03 m03Var;
        File file;
        hq7 hq7Var;
        gw4 gw4Var;
        ph4 ph4Var;
        Throwable th;
        ph4 ph4Var2;
        eh4 eh4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (rz2Var instanceof dh4) {
                            dh4Var = (dh4) rz2Var;
                            int i2 = dh4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                dh4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = dh4Var.e;
                                i = dh4Var.h;
                                m03Var = m03.a;
                                if (i != 0) {
                                    a9f.b(obj);
                                    if (this.e.get()) {
                                        prb.b("StorageConnection has already been disposed.");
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
                                    dh4Var.a = this;
                                    dh4Var.b = ib3Var;
                                    jq7 jq7Var = this.f;
                                    dh4Var.c = jq7Var;
                                    dh4Var.h = 1;
                                    if (jq7Var.d(dh4Var) != m03Var) {
                                        hq7Var = jq7Var;
                                        gw4Var = ib3Var;
                                    }
                                    return m03Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        prb.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ph4Var2 = dh4Var.d;
                                    file2 = (File) dh4Var.c;
                                    hq7Var = (hq7) dh4Var.b;
                                    eh4Var = dh4Var.a;
                                    try {
                                        a9f.b(obj);
                                        try {
                                            ph4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = eh4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? q10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + eh4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((jq7) hq7Var).f(null);
                                        return mjc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            ph4Var2.close();
                                        } catch (Throwable th4) {
                                            uve.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                hq7 hq7Var2 = (hq7) dh4Var.c;
                                gw4 gw4Var2 = (gw4) dh4Var.b;
                                eh4 eh4Var2 = dh4Var.a;
                                a9f.b(obj);
                                hq7Var = hq7Var2;
                                this = eh4Var2;
                                gw4Var = gw4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                sha shaVar = this.b;
                                shaVar.getClass();
                                ph4Var = new ph4(file, shaVar);
                                dh4Var.a = this;
                                dh4Var.b = hq7Var;
                                dh4Var.c = file;
                                dh4Var.d = ph4Var;
                                dh4Var.h = 2;
                                if (gw4Var.invoke(ph4Var, dh4Var) != m03Var) {
                                    eh4Var = this;
                                    file2 = file;
                                    ph4Var2 = ph4Var;
                                    ph4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return m03Var;
                            }
                        }
                        dh4Var.a = this;
                        dh4Var.b = hq7Var;
                        dh4Var.c = file;
                        dh4Var.d = ph4Var;
                        dh4Var.h = 2;
                        if (gw4Var.invoke(ph4Var, dh4Var) != m03Var) {
                        }
                        return m03Var;
                    } catch (Throwable th5) {
                        th = th5;
                        ph4Var2 = ph4Var;
                        ph4Var2.close();
                        throw th;
                    }
                    sha shaVar2 = this.b;
                    shaVar2.getClass();
                    ph4Var = new ph4(file, shaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((jq7) hq7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = ib3Var;
        }
        dh4Var = new dh4(this, rz2Var);
        Object obj2 = dh4Var.e;
        i = dh4Var.h;
        m03Var = m03.a;
    }

    @Override // dm2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
