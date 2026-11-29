// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class he4 implements al2 {
    public final File a;
    public final lba b;
    public final it5 c;
    public final de4 d;
    public final AtomicBoolean e;
    public final cm7 f;

    public he4(File file, lba lbaVar, it5 it5Var, de4 de4Var) {
        lbaVar.getClass();
        it5Var.getClass();
        this.a = file;
        this.b = lbaVar;
        this.c = it5Var;
        this.d = de4Var;
        this.e = new AtomicBoolean(false);
        this.f = new cm7();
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
    public final Object a(f93 f93Var, gy2 gy2Var) {
        fe4 fe4Var;
        int i;
        boolean e;
        Throwable th;
        od4 od4Var;
        he4 he4Var;
        boolean z;
        if (gy2Var instanceof fe4) {
            fe4Var = (fe4) gy2Var;
            int i2 = fe4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fe4Var.f = i2 - TLObject.FLAG_31;
                Object obj = fe4Var.d;
                i = fe4Var.f;
                if (i != 0) {
                    w0f.b(obj);
                    if (this.e.get()) {
                        okb.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        od4 od4Var2 = new od4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            fe4Var.a = this;
                            fe4Var.b = od4Var2;
                            fe4Var.c = e;
                            fe4Var.f = 1;
                            Object a = f93Var.a(od4Var2, valueOf, fe4Var);
                            Object obj2 = bz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            he4Var = this;
                            z = e;
                            obj = a;
                            od4Var = od4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            od4Var = od4Var2;
                            od4Var.close();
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
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = fe4Var.c;
                    od4Var = fe4Var.b;
                    he4Var = fe4Var.a;
                    try {
                        w0f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = he4Var;
                        th = th4;
                        try {
                            od4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            une.a(th, th5);
                            throw th;
                        }
                    }
                }
                od4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        he4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = he4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        fe4Var = new fe4(this, gy2Var);
        Object obj3 = fe4Var.d;
        i = fe4Var.f;
        if (i != 0) {
        }
        od4Var.close();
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
    public final Object b(v93 v93Var, gy2 gy2Var) {
        ge4 ge4Var;
        int i;
        bz2 bz2Var;
        File file;
        am7 am7Var;
        kt4 kt4Var;
        se4 se4Var;
        Throwable th;
        se4 se4Var2;
        he4 he4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (gy2Var instanceof ge4) {
                            ge4Var = (ge4) gy2Var;
                            int i2 = ge4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                ge4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = ge4Var.e;
                                i = ge4Var.h;
                                bz2Var = bz2.a;
                                if (i != 0) {
                                    w0f.b(obj);
                                    if (this.e.get()) {
                                        okb.g("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            bh.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    ge4Var.a = this;
                                    ge4Var.b = v93Var;
                                    cm7 cm7Var = this.f;
                                    ge4Var.c = cm7Var;
                                    ge4Var.h = 1;
                                    if (cm7Var.d(ge4Var) != bz2Var) {
                                        am7Var = cm7Var;
                                        kt4Var = v93Var;
                                    }
                                    return bz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        okb.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    se4Var2 = ge4Var.d;
                                    file2 = (File) ge4Var.c;
                                    am7Var = (am7) ge4Var.b;
                                    he4Var = ge4Var.a;
                                    try {
                                        w0f.b(obj);
                                        try {
                                            se4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = he4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? i10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + he4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((cm7) am7Var).f(null);
                                        return icc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            se4Var2.close();
                                        } catch (Throwable th4) {
                                            une.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                am7 am7Var2 = (am7) ge4Var.c;
                                kt4 kt4Var2 = (kt4) ge4Var.b;
                                he4 he4Var2 = ge4Var.a;
                                w0f.b(obj);
                                am7Var = am7Var2;
                                this = he4Var2;
                                kt4Var = kt4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                lba lbaVar = this.b;
                                lbaVar.getClass();
                                se4Var = new se4(file, lbaVar);
                                ge4Var.a = this;
                                ge4Var.b = am7Var;
                                ge4Var.c = file;
                                ge4Var.d = se4Var;
                                ge4Var.h = 2;
                                if (kt4Var.invoke(se4Var, ge4Var) != bz2Var) {
                                    he4Var = this;
                                    file2 = file;
                                    se4Var2 = se4Var;
                                    se4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return bz2Var;
                            }
                        }
                        ge4Var.a = this;
                        ge4Var.b = am7Var;
                        ge4Var.c = file;
                        ge4Var.d = se4Var;
                        ge4Var.h = 2;
                        if (kt4Var.invoke(se4Var, ge4Var) != bz2Var) {
                        }
                        return bz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        se4Var2 = se4Var;
                        se4Var2.close();
                        throw th;
                    }
                    lba lbaVar2 = this.b;
                    lbaVar2.getClass();
                    se4Var = new se4(file, lbaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((cm7) am7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = v93Var;
        }
        ge4Var = new ge4(this, gy2Var);
        Object obj2 = ge4Var.e;
        i = ge4Var.h;
        bz2Var = bz2.a;
    }

    @Override // al2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
