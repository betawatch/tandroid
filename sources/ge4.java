// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ge4 implements ck2 {
    public final File a;
    public final lca b;
    public final qt5 c;
    public final ce4 d;
    public final AtomicBoolean e;
    public final jm7 f;

    public ge4(File file, lca lcaVar, qt5 qt5Var, ce4 ce4Var) {
        lcaVar.getClass();
        qt5Var.getClass();
        this.a = file;
        this.b = lcaVar;
        this.c = qt5Var;
        this.d = ce4Var;
        this.e = new AtomicBoolean(false);
        this.f = new jm7();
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
    public final Object a(j83 j83Var, lx2 lx2Var) {
        ee4 ee4Var;
        int i;
        boolean e;
        Throwable th;
        nd4 nd4Var;
        ge4 ge4Var;
        boolean z;
        if (lx2Var instanceof ee4) {
            ee4Var = (ee4) lx2Var;
            int i2 = ee4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ee4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ee4Var.d;
                i = ee4Var.f;
                if (i != 0) {
                    e2f.b(obj);
                    if (this.e.get()) {
                        llb.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        nd4 nd4Var2 = new nd4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ee4Var.a = this;
                            ee4Var.b = nd4Var2;
                            ee4Var.c = e;
                            ee4Var.f = 1;
                            Object a = j83Var.a(nd4Var2, valueOf, ee4Var);
                            Object obj2 = gy2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            ge4Var = this;
                            z = e;
                            obj = a;
                            nd4Var = nd4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            nd4Var = nd4Var2;
                            nd4Var.close();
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
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ee4Var.c;
                    nd4Var = ee4Var.b;
                    ge4Var = ee4Var.a;
                    try {
                        e2f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = ge4Var;
                        th = th4;
                        try {
                            nd4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            epe.a(th, th5);
                            throw th;
                        }
                    }
                }
                nd4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        ge4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = ge4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ee4Var = new ee4(this, lx2Var);
        Object obj3 = ee4Var.d;
        i = ee4Var.f;
        if (i != 0) {
        }
        nd4Var.close();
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
    public final Object b(z83 z83Var, lx2 lx2Var) {
        fe4 fe4Var;
        int i;
        gy2 gy2Var;
        File file;
        hm7 hm7Var;
        kt4 kt4Var;
        re4 re4Var;
        Throwable th;
        re4 re4Var2;
        ge4 ge4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (lx2Var instanceof fe4) {
                            fe4Var = (fe4) lx2Var;
                            int i2 = fe4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                fe4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = fe4Var.e;
                                i = fe4Var.h;
                                gy2Var = gy2.a;
                                if (i != 0) {
                                    e2f.b(obj);
                                    if (this.e.get()) {
                                        llb.g("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            bg.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    fe4Var.a = this;
                                    fe4Var.b = z83Var;
                                    jm7 jm7Var = this.f;
                                    fe4Var.c = jm7Var;
                                    fe4Var.h = 1;
                                    if (jm7Var.d(fe4Var) != gy2Var) {
                                        hm7Var = jm7Var;
                                        kt4Var = z83Var;
                                    }
                                    return gy2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        llb.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    re4Var2 = fe4Var.d;
                                    file2 = (File) fe4Var.c;
                                    hm7Var = (hm7) fe4Var.b;
                                    ge4Var = fe4Var.a;
                                    try {
                                        e2f.b(obj);
                                        try {
                                            re4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = ge4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? i00.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + ge4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((jm7) hm7Var).f(null);
                                        return edc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            re4Var2.close();
                                        } catch (Throwable th4) {
                                            epe.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                hm7 hm7Var2 = (hm7) fe4Var.c;
                                kt4 kt4Var2 = (kt4) fe4Var.b;
                                ge4 ge4Var2 = fe4Var.a;
                                e2f.b(obj);
                                hm7Var = hm7Var2;
                                this = ge4Var2;
                                kt4Var = kt4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                lca lcaVar = this.b;
                                lcaVar.getClass();
                                re4Var = new re4(file, lcaVar);
                                fe4Var.a = this;
                                fe4Var.b = hm7Var;
                                fe4Var.c = file;
                                fe4Var.d = re4Var;
                                fe4Var.h = 2;
                                if (kt4Var.invoke(re4Var, fe4Var) != gy2Var) {
                                    ge4Var = this;
                                    file2 = file;
                                    re4Var2 = re4Var;
                                    re4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return gy2Var;
                            }
                        }
                        fe4Var.a = this;
                        fe4Var.b = hm7Var;
                        fe4Var.c = file;
                        fe4Var.d = re4Var;
                        fe4Var.h = 2;
                        if (kt4Var.invoke(re4Var, fe4Var) != gy2Var) {
                        }
                        return gy2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        re4Var2 = re4Var;
                        re4Var2.close();
                        throw th;
                    }
                    lca lcaVar2 = this.b;
                    lcaVar2.getClass();
                    re4Var = new re4(file, lcaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((jm7) hm7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = z83Var;
        }
        fe4Var = new fe4(this, lx2Var);
        Object obj2 = fe4Var.e;
        i = fe4Var.h;
        gy2Var = gy2.a;
    }

    @Override // ck2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
