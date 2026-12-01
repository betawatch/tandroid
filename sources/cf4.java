// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cf4 implements vk2 {
    public final File a;
    public final pda b;
    public final ou5 c;
    public final ye4 d;
    public final AtomicBoolean e;
    public final jn7 f;

    public cf4(File file, pda pdaVar, ou5 ou5Var, ye4 ye4Var) {
        pdaVar.getClass();
        ou5Var.getClass();
        this.a = file;
        this.b = pdaVar;
        this.c = ou5Var;
        this.d = ye4Var;
        this.e = new AtomicBoolean(false);
        this.f = new jn7();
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
    public final Object a(d93 d93Var, ey2 ey2Var) {
        af4 af4Var;
        int i;
        boolean e;
        Throwable th;
        je4 je4Var;
        cf4 cf4Var;
        boolean z;
        if (ey2Var instanceof af4) {
            af4Var = (af4) ey2Var;
            int i2 = af4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                af4Var.f = i2 - TLObject.FLAG_31;
                Object obj = af4Var.d;
                i = af4Var.f;
                if (i != 0) {
                    l3f.b(obj);
                    if (this.e.get()) {
                        qmb.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        je4 je4Var2 = new je4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            af4Var.a = this;
                            af4Var.b = je4Var2;
                            af4Var.c = e;
                            af4Var.f = 1;
                            Object a = d93Var.a(je4Var2, valueOf, af4Var);
                            Object obj2 = zy2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            cf4Var = this;
                            z = e;
                            obj = a;
                            je4Var = je4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            je4Var = je4Var2;
                            je4Var.close();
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
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = af4Var.c;
                    je4Var = af4Var.b;
                    cf4Var = af4Var.a;
                    try {
                        l3f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = cf4Var;
                        th = th4;
                        try {
                            je4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            hqe.a(th, th5);
                            throw th;
                        }
                    }
                }
                je4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        cf4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = cf4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        af4Var = new af4(this, ey2Var);
        Object obj3 = af4Var.d;
        i = af4Var.f;
        if (i != 0) {
        }
        je4Var.close();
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
    public final Object b(t93 t93Var, ey2 ey2Var) {
        bf4 bf4Var;
        int i;
        zy2 zy2Var;
        File file;
        hn7 hn7Var;
        hu4 hu4Var;
        nf4 nf4Var;
        Throwable th;
        nf4 nf4Var2;
        cf4 cf4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (ey2Var instanceof bf4) {
                            bf4Var = (bf4) ey2Var;
                            int i2 = bf4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                bf4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = bf4Var.e;
                                i = bf4Var.h;
                                zy2Var = zy2.a;
                                if (i != 0) {
                                    l3f.b(obj);
                                    if (this.e.get()) {
                                        qmb.g("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            ag.g(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    bf4Var.a = this;
                                    bf4Var.b = t93Var;
                                    jn7 jn7Var = this.f;
                                    bf4Var.c = jn7Var;
                                    bf4Var.h = 1;
                                    if (jn7Var.d(bf4Var) != zy2Var) {
                                        hn7Var = jn7Var;
                                        hu4Var = t93Var;
                                    }
                                    return zy2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    nf4Var2 = bf4Var.d;
                                    file2 = (File) bf4Var.c;
                                    hn7Var = (hn7) bf4Var.b;
                                    cf4Var = bf4Var.a;
                                    try {
                                        l3f.b(obj);
                                        try {
                                            nf4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = cf4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? t00.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + cf4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((jn7) hn7Var).f(null);
                                        return jec.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            nf4Var2.close();
                                        } catch (Throwable th4) {
                                            hqe.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                hn7 hn7Var2 = (hn7) bf4Var.c;
                                hu4 hu4Var2 = (hu4) bf4Var.b;
                                cf4 cf4Var2 = bf4Var.a;
                                l3f.b(obj);
                                hn7Var = hn7Var2;
                                this = cf4Var2;
                                hu4Var = hu4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                pda pdaVar = this.b;
                                pdaVar.getClass();
                                nf4Var = new nf4(file, pdaVar);
                                bf4Var.a = this;
                                bf4Var.b = hn7Var;
                                bf4Var.c = file;
                                bf4Var.d = nf4Var;
                                bf4Var.h = 2;
                                if (hu4Var.invoke(nf4Var, bf4Var) != zy2Var) {
                                    cf4Var = this;
                                    file2 = file;
                                    nf4Var2 = nf4Var;
                                    nf4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return zy2Var;
                            }
                        }
                        bf4Var.a = this;
                        bf4Var.b = hn7Var;
                        bf4Var.c = file;
                        bf4Var.d = nf4Var;
                        bf4Var.h = 2;
                        if (hu4Var.invoke(nf4Var, bf4Var) != zy2Var) {
                        }
                        return zy2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        nf4Var2 = nf4Var;
                        nf4Var2.close();
                        throw th;
                    }
                    pda pdaVar2 = this.b;
                    pdaVar2.getClass();
                    nf4Var = new nf4(file, pdaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((jn7) hn7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = t93Var;
        }
        bf4Var = new bf4(this, ey2Var);
        Object obj2 = bf4Var.e;
        i = bf4Var.h;
        zy2Var = zy2.a;
    }

    @Override // vk2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
