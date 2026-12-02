// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bf4 implements vk2 {
    public final File a;
    public final qda b;
    public final nu5 c;
    public final xe4 d;
    public final AtomicBoolean e;
    public final jn7 f;

    public bf4(File file, qda qdaVar, nu5 nu5Var, xe4 xe4Var) {
        qdaVar.getClass();
        nu5Var.getClass();
        this.a = file;
        this.b = qdaVar;
        this.c = nu5Var;
        this.d = xe4Var;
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
        ze4 ze4Var;
        int i;
        boolean e;
        Throwable th;
        ie4 ie4Var;
        bf4 bf4Var;
        boolean z;
        if (ey2Var instanceof ze4) {
            ze4Var = (ze4) ey2Var;
            int i2 = ze4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ze4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ze4Var.d;
                i = ze4Var.f;
                if (i != 0) {
                    m3f.b(obj);
                    if (this.e.get()) {
                        rmb.g("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        ie4 ie4Var2 = new ie4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ze4Var.a = this;
                            ze4Var.b = ie4Var2;
                            ze4Var.c = e;
                            ze4Var.f = 1;
                            Object a = d93Var.a(ie4Var2, valueOf, ze4Var);
                            Object obj2 = zy2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            bf4Var = this;
                            z = e;
                            obj = a;
                            ie4Var = ie4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            ie4Var = ie4Var2;
                            ie4Var.close();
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
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ze4Var.c;
                    ie4Var = ze4Var.b;
                    bf4Var = ze4Var.a;
                    try {
                        m3f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = bf4Var;
                        th = th4;
                        try {
                            ie4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            iqe.a(th, th5);
                            throw th;
                        }
                    }
                }
                ie4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        bf4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = bf4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ze4Var = new ze4(this, ey2Var);
        Object obj3 = ze4Var.d;
        i = ze4Var.f;
        if (i != 0) {
        }
        ie4Var.close();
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
        af4 af4Var;
        int i;
        zy2 zy2Var;
        File file;
        hn7 hn7Var;
        gu4 gu4Var;
        mf4 mf4Var;
        Throwable th;
        mf4 mf4Var2;
        bf4 bf4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (ey2Var instanceof af4) {
                            af4Var = (af4) ey2Var;
                            int i2 = af4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                af4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = af4Var.e;
                                i = af4Var.h;
                                zy2Var = zy2.a;
                                if (i != 0) {
                                    m3f.b(obj);
                                    if (this.e.get()) {
                                        rmb.g("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            ag.f(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    af4Var.a = this;
                                    af4Var.b = t93Var;
                                    jn7 jn7Var = this.f;
                                    af4Var.c = jn7Var;
                                    af4Var.h = 1;
                                    if (jn7Var.d(af4Var) != zy2Var) {
                                        hn7Var = jn7Var;
                                        gu4Var = t93Var;
                                    }
                                    return zy2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    mf4Var2 = af4Var.d;
                                    file2 = (File) af4Var.c;
                                    hn7Var = (hn7) af4Var.b;
                                    bf4Var = af4Var.a;
                                    try {
                                        m3f.b(obj);
                                        try {
                                            mf4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = bf4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? t00.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + bf4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((jn7) hn7Var).f(null);
                                        return lec.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            mf4Var2.close();
                                        } catch (Throwable th4) {
                                            iqe.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                hn7 hn7Var2 = (hn7) af4Var.c;
                                gu4 gu4Var2 = (gu4) af4Var.b;
                                bf4 bf4Var2 = af4Var.a;
                                m3f.b(obj);
                                hn7Var = hn7Var2;
                                this = bf4Var2;
                                gu4Var = gu4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                qda qdaVar = this.b;
                                qdaVar.getClass();
                                mf4Var = new mf4(file, qdaVar);
                                af4Var.a = this;
                                af4Var.b = hn7Var;
                                af4Var.c = file;
                                af4Var.d = mf4Var;
                                af4Var.h = 2;
                                if (gu4Var.invoke(mf4Var, af4Var) != zy2Var) {
                                    bf4Var = this;
                                    file2 = file;
                                    mf4Var2 = mf4Var;
                                    mf4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return zy2Var;
                            }
                        }
                        af4Var.a = this;
                        af4Var.b = hn7Var;
                        af4Var.c = file;
                        af4Var.d = mf4Var;
                        af4Var.h = 2;
                        if (gu4Var.invoke(mf4Var, af4Var) != zy2Var) {
                        }
                        return zy2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        mf4Var2 = mf4Var;
                        mf4Var2.close();
                        throw th;
                    }
                    qda qdaVar2 = this.b;
                    qdaVar2.getClass();
                    mf4Var = new mf4(file, qdaVar2);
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
        af4Var = new af4(this, ey2Var);
        Object obj2 = af4Var.e;
        i = af4Var.h;
        zy2Var = zy2.a;
    }

    @Override // vk2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
