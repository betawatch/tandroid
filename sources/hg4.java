// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hg4 implements il2 {
    public final File a;
    public final mfa b;
    public final rv5 c;
    public final dg4 d;
    public final AtomicBoolean e;
    public final ko7 f;

    public hg4(File file, mfa mfaVar, rv5 rv5Var, dg4 dg4Var) {
        mfaVar.getClass();
        rv5Var.getClass();
        this.a = file;
        this.b = mfaVar;
        this.c = rv5Var;
        this.d = dg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new ko7();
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
    public final Object a(w93 w93Var, xy2 xy2Var) {
        fg4 fg4Var;
        int i;
        boolean e;
        Throwable th;
        of4 of4Var;
        hg4 hg4Var;
        boolean z;
        if (xy2Var instanceof fg4) {
            fg4Var = (fg4) xy2Var;
            int i2 = fg4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fg4Var.f = i2 - TLObject.FLAG_31;
                Object obj = fg4Var.d;
                i = fg4Var.f;
                if (i != 0) {
                    e6f.b(obj);
                    if (this.e.get()) {
                        xob.c("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        of4 of4Var2 = new of4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            fg4Var.a = this;
                            fg4Var.b = of4Var2;
                            fg4Var.c = e;
                            fg4Var.f = 1;
                            Object a = w93Var.a(of4Var2, valueOf, fg4Var);
                            Object obj2 = sz2.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            hg4Var = this;
                            z = e;
                            obj = a;
                            of4Var = of4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            of4Var = of4Var2;
                            of4Var.close();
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
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = fg4Var.c;
                    of4Var = fg4Var.b;
                    hg4Var = fg4Var.a;
                    try {
                        e6f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = hg4Var;
                        th = th4;
                        try {
                            of4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            wse.a(th, th5);
                            throw th;
                        }
                    }
                }
                of4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        hg4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = hg4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        fg4Var = new fg4(this, xy2Var);
        Object obj3 = fg4Var.d;
        i = fg4Var.f;
        if (i != 0) {
        }
        of4Var.close();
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
    public final Object b(ma3 ma3Var, xy2 xy2Var) {
        gg4 gg4Var;
        int i;
        sz2 sz2Var;
        File file;
        io7 io7Var;
        jv4 jv4Var;
        sg4 sg4Var;
        Throwable th;
        sg4 sg4Var2;
        hg4 hg4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (xy2Var instanceof gg4) {
                            gg4Var = (gg4) xy2Var;
                            int i2 = gg4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                gg4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = gg4Var.e;
                                i = gg4Var.h;
                                sz2Var = sz2.a;
                                if (i != 0) {
                                    e6f.b(obj);
                                    if (this.e.get()) {
                                        xob.c("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            jg.e(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    gg4Var.a = this;
                                    gg4Var.b = ma3Var;
                                    ko7 ko7Var = this.f;
                                    gg4Var.c = ko7Var;
                                    gg4Var.h = 1;
                                    if (ko7Var.d(gg4Var) != sz2Var) {
                                        io7Var = ko7Var;
                                        jv4Var = ma3Var;
                                    }
                                    return sz2Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        xob.c("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    sg4Var2 = gg4Var.d;
                                    file2 = (File) gg4Var.c;
                                    io7Var = (io7) gg4Var.b;
                                    hg4Var = gg4Var.a;
                                    try {
                                        e6f.b(obj);
                                        try {
                                            sg4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = hg4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? h10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + hg4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((ko7) io7Var).f(null);
                                        return vgc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            sg4Var2.close();
                                        } catch (Throwable th4) {
                                            wse.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                io7 io7Var2 = (io7) gg4Var.c;
                                jv4 jv4Var2 = (jv4) gg4Var.b;
                                hg4 hg4Var2 = gg4Var.a;
                                e6f.b(obj);
                                io7Var = io7Var2;
                                this = hg4Var2;
                                jv4Var = jv4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                mfa mfaVar = this.b;
                                mfaVar.getClass();
                                sg4Var = new sg4(file, mfaVar);
                                gg4Var.a = this;
                                gg4Var.b = io7Var;
                                gg4Var.c = file;
                                gg4Var.d = sg4Var;
                                gg4Var.h = 2;
                                if (jv4Var.invoke(sg4Var, gg4Var) != sz2Var) {
                                    hg4Var = this;
                                    file2 = file;
                                    sg4Var2 = sg4Var;
                                    sg4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return sz2Var;
                            }
                        }
                        gg4Var.a = this;
                        gg4Var.b = io7Var;
                        gg4Var.c = file;
                        gg4Var.d = sg4Var;
                        gg4Var.h = 2;
                        if (jv4Var.invoke(sg4Var, gg4Var) != sz2Var) {
                        }
                        return sz2Var;
                    } catch (Throwable th5) {
                        th = th5;
                        sg4Var2 = sg4Var;
                        sg4Var2.close();
                        throw th;
                    }
                    mfa mfaVar2 = this.b;
                    mfaVar2.getClass();
                    sg4Var = new sg4(file, mfaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((ko7) io7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = ma3Var;
        }
        gg4Var = new gg4(this, xy2Var);
        Object obj2 = gg4Var.e;
        i = gg4Var.h;
        sz2Var = sz2.a;
    }

    @Override // il2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
