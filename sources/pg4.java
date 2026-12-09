// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pg4 implements rl2 {
    public final File a;
    public final sga b;
    public final ax5 c;
    public final lg4 d;
    public final AtomicBoolean e;
    public final xp7 f;

    public pg4(File file, sga sgaVar, ax5 ax5Var, lg4 lg4Var) {
        sgaVar.getClass();
        ax5Var.getClass();
        this.a = file;
        this.b = sgaVar;
        this.c = ax5Var;
        this.d = lg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new xp7();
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
    public final Object a(ga3 ga3Var, hz2 hz2Var) {
        ng4 ng4Var;
        int i;
        boolean e;
        Throwable th;
        wf4 wf4Var;
        pg4 pg4Var;
        boolean z;
        if (hz2Var instanceof ng4) {
            ng4Var = (ng4) hz2Var;
            int i2 = ng4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ng4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ng4Var.d;
                i = ng4Var.f;
                if (i != 0) {
                    f7f.b(obj);
                    if (this.e.get()) {
                        bqb.d("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        wf4 wf4Var2 = new wf4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ng4Var.a = this;
                            ng4Var.b = wf4Var2;
                            ng4Var.c = e;
                            ng4Var.f = 1;
                            Object a = ga3Var.a(wf4Var2, valueOf, ng4Var);
                            Object obj2 = c03.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            pg4Var = this;
                            z = e;
                            obj = a;
                            wf4Var = wf4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            wf4Var = wf4Var2;
                            wf4Var.close();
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
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ng4Var.c;
                    wf4Var = ng4Var.b;
                    pg4Var = ng4Var.a;
                    try {
                        f7f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = pg4Var;
                        th = th4;
                        try {
                            wf4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            ute.a(th, th5);
                            throw th;
                        }
                    }
                }
                wf4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        pg4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = pg4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ng4Var = new ng4(this, hz2Var);
        Object obj3 = ng4Var.d;
        i = ng4Var.f;
        if (i != 0) {
        }
        wf4Var.close();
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
    public final Object b(wa3 wa3Var, hz2 hz2Var) {
        og4 og4Var;
        int i;
        c03 c03Var;
        File file;
        vp7 vp7Var;
        tv4 tv4Var;
        ah4 ah4Var;
        Throwable th;
        ah4 ah4Var2;
        pg4 pg4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (hz2Var instanceof og4) {
                            og4Var = (og4) hz2Var;
                            int i2 = og4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                og4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = og4Var.e;
                                i = og4Var.h;
                                c03Var = c03.a;
                                if (i != 0) {
                                    f7f.b(obj);
                                    if (this.e.get()) {
                                        bqb.d("StorageConnection has already been disposed.");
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
                                    og4Var.a = this;
                                    og4Var.b = wa3Var;
                                    xp7 xp7Var = this.f;
                                    og4Var.c = xp7Var;
                                    og4Var.h = 1;
                                    if (xp7Var.d(og4Var) != c03Var) {
                                        vp7Var = xp7Var;
                                        tv4Var = wa3Var;
                                    }
                                    return c03Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ah4Var2 = og4Var.d;
                                    file2 = (File) og4Var.c;
                                    vp7Var = (vp7) og4Var.b;
                                    pg4Var = og4Var.a;
                                    try {
                                        f7f.b(obj);
                                        try {
                                            ah4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = pg4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? r10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + pg4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((xp7) vp7Var).f(null);
                                        return whc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            ah4Var2.close();
                                        } catch (Throwable th4) {
                                            ute.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                vp7 vp7Var2 = (vp7) og4Var.c;
                                tv4 tv4Var2 = (tv4) og4Var.b;
                                pg4 pg4Var2 = og4Var.a;
                                f7f.b(obj);
                                vp7Var = vp7Var2;
                                this = pg4Var2;
                                tv4Var = tv4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                sga sgaVar = this.b;
                                sgaVar.getClass();
                                ah4Var = new ah4(file, sgaVar);
                                og4Var.a = this;
                                og4Var.b = vp7Var;
                                og4Var.c = file;
                                og4Var.d = ah4Var;
                                og4Var.h = 2;
                                if (tv4Var.invoke(ah4Var, og4Var) != c03Var) {
                                    pg4Var = this;
                                    file2 = file;
                                    ah4Var2 = ah4Var;
                                    ah4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return c03Var;
                            }
                        }
                        og4Var.a = this;
                        og4Var.b = vp7Var;
                        og4Var.c = file;
                        og4Var.d = ah4Var;
                        og4Var.h = 2;
                        if (tv4Var.invoke(ah4Var, og4Var) != c03Var) {
                        }
                        return c03Var;
                    } catch (Throwable th5) {
                        th = th5;
                        ah4Var2 = ah4Var;
                        ah4Var2.close();
                        throw th;
                    }
                    sga sgaVar2 = this.b;
                    sgaVar2.getClass();
                    ah4Var = new ah4(file, sgaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((xp7) vp7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = wa3Var;
        }
        og4Var = new og4(this, hz2Var);
        Object obj2 = og4Var.e;
        i = og4Var.h;
        c03Var = c03.a;
    }

    @Override // rl2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
