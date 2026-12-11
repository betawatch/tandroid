// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class og4 implements rl2 {
    public final File a;
    public final kga b;
    public final yw5 c;
    public final kg4 d;
    public final AtomicBoolean e;
    public final kp7 f;

    public og4(File file, kga kgaVar, yw5 yw5Var, kg4 kg4Var) {
        kgaVar.getClass();
        yw5Var.getClass();
        this.a = file;
        this.b = kgaVar;
        this.c = yw5Var;
        this.d = kg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new kp7();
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
    public final Object a(ea3 ea3Var, ez2 ez2Var) {
        mg4 mg4Var;
        int i;
        boolean e;
        Throwable th;
        vf4 vf4Var;
        og4 og4Var;
        boolean z;
        if (ez2Var instanceof mg4) {
            mg4Var = (mg4) ez2Var;
            int i2 = mg4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mg4Var.f = i2 - TLObject.FLAG_31;
                Object obj = mg4Var.d;
                i = mg4Var.f;
                if (i != 0) {
                    w6f.b(obj);
                    if (this.e.get()) {
                        xpb.d("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        vf4 vf4Var2 = new vf4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            mg4Var.a = this;
                            mg4Var.b = vf4Var2;
                            mg4Var.c = e;
                            mg4Var.f = 1;
                            Object a = ea3Var.a(vf4Var2, valueOf, mg4Var);
                            Object obj2 = zz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            og4Var = this;
                            z = e;
                            obj = a;
                            vf4Var = vf4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            vf4Var = vf4Var2;
                            vf4Var.close();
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
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = mg4Var.c;
                    vf4Var = mg4Var.b;
                    og4Var = mg4Var.a;
                    try {
                        w6f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = og4Var;
                        th = th4;
                        try {
                            vf4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            mte.a(th, th5);
                            throw th;
                        }
                    }
                }
                vf4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        og4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = og4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        mg4Var = new mg4(this, ez2Var);
        Object obj3 = mg4Var.d;
        i = mg4Var.f;
        if (i != 0) {
        }
        vf4Var.close();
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
    public final Object b(ua3 ua3Var, ez2 ez2Var) {
        ng4 ng4Var;
        int i;
        zz2 zz2Var;
        File file;
        ip7 ip7Var;
        rv4 rv4Var;
        zg4 zg4Var;
        Throwable th;
        zg4 zg4Var2;
        og4 og4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (ez2Var instanceof ng4) {
                            ng4Var = (ng4) ez2Var;
                            int i2 = ng4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                ng4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = ng4Var.e;
                                i = ng4Var.h;
                                zz2Var = zz2.a;
                                if (i != 0) {
                                    w6f.b(obj);
                                    if (this.e.get()) {
                                        xpb.d("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            ug.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    ng4Var.a = this;
                                    ng4Var.b = ua3Var;
                                    kp7 kp7Var = this.f;
                                    ng4Var.c = kp7Var;
                                    ng4Var.h = 1;
                                    if (kp7Var.d(ng4Var) != zz2Var) {
                                        ip7Var = kp7Var;
                                        rv4Var = ua3Var;
                                    }
                                    return zz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    zg4Var2 = ng4Var.d;
                                    file2 = (File) ng4Var.c;
                                    ip7Var = (ip7) ng4Var.b;
                                    og4Var = ng4Var.a;
                                    try {
                                        w6f.b(obj);
                                        try {
                                            zg4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = og4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? q10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + og4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((kp7) ip7Var).f(null);
                                        return mhc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            zg4Var2.close();
                                        } catch (Throwable th4) {
                                            mte.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                ip7 ip7Var2 = (ip7) ng4Var.c;
                                rv4 rv4Var2 = (rv4) ng4Var.b;
                                og4 og4Var2 = ng4Var.a;
                                w6f.b(obj);
                                ip7Var = ip7Var2;
                                this = og4Var2;
                                rv4Var = rv4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                kga kgaVar = this.b;
                                kgaVar.getClass();
                                zg4Var = new zg4(file, kgaVar);
                                ng4Var.a = this;
                                ng4Var.b = ip7Var;
                                ng4Var.c = file;
                                ng4Var.d = zg4Var;
                                ng4Var.h = 2;
                                if (rv4Var.invoke(zg4Var, ng4Var) != zz2Var) {
                                    og4Var = this;
                                    file2 = file;
                                    zg4Var2 = zg4Var;
                                    zg4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return zz2Var;
                            }
                        }
                        ng4Var.a = this;
                        ng4Var.b = ip7Var;
                        ng4Var.c = file;
                        ng4Var.d = zg4Var;
                        ng4Var.h = 2;
                        if (rv4Var.invoke(zg4Var, ng4Var) != zz2Var) {
                        }
                        return zz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        zg4Var2 = zg4Var;
                        zg4Var2.close();
                        throw th;
                    }
                    kga kgaVar2 = this.b;
                    kgaVar2.getClass();
                    zg4Var = new zg4(file, kgaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((kp7) ip7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = ua3Var;
        }
        ng4Var = new ng4(this, ez2Var);
        Object obj2 = ng4Var.e;
        i = ng4Var.h;
        zz2Var = zz2.a;
    }

    @Override // rl2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
