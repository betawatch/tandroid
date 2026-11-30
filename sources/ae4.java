// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ae4 implements bk2 {
    public final File a;
    public final fba b;
    public final ns5 c;
    public final wd4 d;
    public final AtomicBoolean e;
    public final hl7 f;

    public ae4(File file, fba fbaVar, ns5 ns5Var, wd4 wd4Var) {
        fbaVar.getClass();
        ns5Var.getClass();
        this.a = file;
        this.b = fbaVar;
        this.c = ns5Var;
        this.d = wd4Var;
        this.e = new AtomicBoolean(false);
        this.f = new hl7();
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
    public final Object a(g83 g83Var, jx2 jx2Var) {
        yd4 yd4Var;
        int i;
        boolean e;
        Throwable th;
        hd4 hd4Var;
        ae4 ae4Var;
        boolean z;
        if (jx2Var instanceof yd4) {
            yd4Var = (yd4) jx2Var;
            int i2 = yd4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yd4Var.f = i2 - TLObject.FLAG_31;
                Object obj = yd4Var.d;
                i = yd4Var.f;
                if (i != 0) {
                    k0f.b(obj);
                    if (this.e.get()) {
                        wtb.i("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        hd4 hd4Var2 = new hd4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            yd4Var.a = this;
                            yd4Var.b = hd4Var2;
                            yd4Var.c = e;
                            yd4Var.f = 1;
                            Object a = g83Var.a(hd4Var2, valueOf, yd4Var);
                            Object obj2 = ey2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            ae4Var = this;
                            z = e;
                            obj = a;
                            hd4Var = hd4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            hd4Var = hd4Var2;
                            hd4Var.close();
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
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = yd4Var.c;
                    hd4Var = yd4Var.b;
                    ae4Var = yd4Var.a;
                    try {
                        k0f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = ae4Var;
                        th = th4;
                        try {
                            hd4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            hne.a(th, th5);
                            throw th;
                        }
                    }
                }
                hd4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        ae4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = ae4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        yd4Var = new yd4(this, jx2Var);
        Object obj3 = yd4Var.d;
        i = yd4Var.f;
        if (i != 0) {
        }
        hd4Var.close();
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
    public final Object b(w83 w83Var, jx2 jx2Var) {
        zd4 zd4Var;
        int i;
        ey2 ey2Var;
        File file;
        fl7 fl7Var;
        ft4 ft4Var;
        le4 le4Var;
        Throwable th;
        le4 le4Var2;
        ae4 ae4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (jx2Var instanceof zd4) {
                            zd4Var = (zd4) jx2Var;
                            int i2 = zd4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                zd4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = zd4Var.e;
                                i = zd4Var.h;
                                ey2Var = ey2.a;
                                if (i != 0) {
                                    k0f.b(obj);
                                    if (this.e.get()) {
                                        wtb.i("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            ag.e(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    zd4Var.a = this;
                                    zd4Var.b = w83Var;
                                    hl7 hl7Var = this.f;
                                    zd4Var.c = hl7Var;
                                    zd4Var.h = 1;
                                    if (hl7Var.d(zd4Var) != ey2Var) {
                                        fl7Var = hl7Var;
                                        ft4Var = w83Var;
                                    }
                                    return ey2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    le4Var2 = zd4Var.d;
                                    file2 = (File) zd4Var.c;
                                    fl7Var = (fl7) zd4Var.b;
                                    ae4Var = zd4Var.a;
                                    try {
                                        k0f.b(obj);
                                        try {
                                            le4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = ae4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? i00.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + ae4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((hl7) fl7Var).f(null);
                                        return xbc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            le4Var2.close();
                                        } catch (Throwable th4) {
                                            hne.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                fl7 fl7Var2 = (fl7) zd4Var.c;
                                ft4 ft4Var2 = (ft4) zd4Var.b;
                                ae4 ae4Var2 = zd4Var.a;
                                k0f.b(obj);
                                fl7Var = fl7Var2;
                                this = ae4Var2;
                                ft4Var = ft4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                fba fbaVar = this.b;
                                fbaVar.getClass();
                                le4Var = new le4(file, fbaVar);
                                zd4Var.a = this;
                                zd4Var.b = fl7Var;
                                zd4Var.c = file;
                                zd4Var.d = le4Var;
                                zd4Var.h = 2;
                                if (ft4Var.invoke(le4Var, zd4Var) != ey2Var) {
                                    ae4Var = this;
                                    file2 = file;
                                    le4Var2 = le4Var;
                                    le4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return ey2Var;
                            }
                        }
                        zd4Var.a = this;
                        zd4Var.b = fl7Var;
                        zd4Var.c = file;
                        zd4Var.d = le4Var;
                        zd4Var.h = 2;
                        if (ft4Var.invoke(le4Var, zd4Var) != ey2Var) {
                        }
                        return ey2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        le4Var2 = le4Var;
                        le4Var2.close();
                        throw th;
                    }
                    fba fbaVar2 = this.b;
                    fbaVar2.getClass();
                    le4Var = new le4(file, fbaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((hl7) fl7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = w83Var;
        }
        zd4Var = new zd4(this, jx2Var);
        Object obj2 = zd4Var.e;
        i = zd4Var.h;
        ey2Var = ey2.a;
    }

    @Override // bk2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
