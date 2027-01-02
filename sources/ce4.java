// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ce4 implements ej2 {
    public final File a;
    public final y7a b;
    public final ft5 c;
    public final yd4 d;
    public final AtomicBoolean e;
    public final zk7 f;

    public ce4(File file, y7a y7aVar, ft5 ft5Var, yd4 yd4Var) {
        y7aVar.getClass();
        ft5Var.getClass();
        this.a = file;
        this.b = y7aVar;
        this.c = ft5Var;
        this.d = yd4Var;
        this.e = new AtomicBoolean(false);
        this.f = new zk7();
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
    public final Object a(f73 f73Var, jw2 jw2Var) {
        ae4 ae4Var;
        int i;
        boolean e;
        Throwable th;
        id4 id4Var;
        ce4 ce4Var;
        boolean z;
        if (jw2Var instanceof ae4) {
            ae4Var = (ae4) jw2Var;
            int i2 = ae4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ae4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ae4Var.d;
                i = ae4Var.f;
                if (i != 0) {
                    d8i.b(obj);
                    if (this.e.get()) {
                        fce.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        id4 id4Var2 = new id4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ae4Var.a = this;
                            ae4Var.b = id4Var2;
                            ae4Var.c = e;
                            ae4Var.f = 1;
                            Object a = f73Var.a(id4Var2, valueOf, ae4Var);
                            Object obj2 = dx2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            ce4Var = this;
                            z = e;
                            obj = a;
                            id4Var = id4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            id4Var = id4Var2;
                            id4Var.close();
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
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ae4Var.c;
                    id4Var = ae4Var.b;
                    ce4Var = ae4Var.a;
                    try {
                        d8i.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = ce4Var;
                        th = th4;
                        try {
                            id4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            ewh.a(th, th5);
                            throw th;
                        }
                    }
                }
                id4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        ce4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = ce4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ae4Var = new ae4(this, jw2Var);
        Object obj3 = ae4Var.d;
        i = ae4Var.f;
        if (i != 0) {
        }
        id4Var.close();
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
    public final Object b(v73 v73Var, jw2 jw2Var) {
        be4 be4Var;
        int i;
        dx2 dx2Var;
        File file;
        xk7 xk7Var;
        bt4 bt4Var;
        ne4 ne4Var;
        Throwable th;
        ne4 ne4Var2;
        ce4 ce4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (jw2Var instanceof be4) {
                            be4Var = (be4) jw2Var;
                            int i2 = be4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                be4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = be4Var.e;
                                i = be4Var.h;
                                dx2Var = dx2.a;
                                if (i != 0) {
                                    d8i.b(obj);
                                    if (this.e.get()) {
                                        fce.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            ez.e(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    be4Var.a = this;
                                    be4Var.b = v73Var;
                                    zk7 zk7Var = this.f;
                                    be4Var.c = zk7Var;
                                    be4Var.h = 1;
                                    if (zk7Var.d(be4Var) != dx2Var) {
                                        xk7Var = zk7Var;
                                        bt4Var = v73Var;
                                    }
                                    return dx2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        fce.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ne4Var2 = be4Var.d;
                                    file2 = (File) be4Var.c;
                                    xk7Var = (xk7) be4Var.b;
                                    ce4Var = be4Var.a;
                                    try {
                                        d8i.b(obj);
                                        try {
                                            ne4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = ce4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? e20.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + ce4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((zk7) xk7Var).f(null);
                                        return egf.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            ne4Var2.close();
                                        } catch (Throwable th4) {
                                            ewh.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                xk7 xk7Var2 = (xk7) be4Var.c;
                                bt4 bt4Var2 = (bt4) be4Var.b;
                                ce4 ce4Var2 = be4Var.a;
                                d8i.b(obj);
                                xk7Var = xk7Var2;
                                this = ce4Var2;
                                bt4Var = bt4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                y7a y7aVar = this.b;
                                y7aVar.getClass();
                                ne4Var = new ne4(file, y7aVar);
                                be4Var.a = this;
                                be4Var.b = xk7Var;
                                be4Var.c = file;
                                be4Var.d = ne4Var;
                                be4Var.h = 2;
                                if (bt4Var.invoke(ne4Var, be4Var) != dx2Var) {
                                    ce4Var = this;
                                    file2 = file;
                                    ne4Var2 = ne4Var;
                                    ne4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return dx2Var;
                            }
                        }
                        be4Var.a = this;
                        be4Var.b = xk7Var;
                        be4Var.c = file;
                        be4Var.d = ne4Var;
                        be4Var.h = 2;
                        if (bt4Var.invoke(ne4Var, be4Var) != dx2Var) {
                        }
                        return dx2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        ne4Var2 = ne4Var;
                        ne4Var2.close();
                        throw th;
                    }
                    y7a y7aVar2 = this.b;
                    y7aVar2.getClass();
                    ne4Var = new ne4(file, y7aVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((zk7) xk7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = v73Var;
        }
        be4Var = new be4(this, jw2Var);
        Object obj2 = be4Var.e;
        i = be4Var.h;
        dx2Var = dx2.a;
    }

    @Override // ej2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
