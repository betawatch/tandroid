// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ch4 implements dm2 {
    public final File a;
    public final rja b;
    public final ky5 c;
    public final yg4 d;
    public final AtomicBoolean e;
    public final or7 f;

    public ch4(File file, rja rjaVar, ky5 ky5Var, yg4 yg4Var) {
        rjaVar.getClass();
        ky5Var.getClass();
        this.a = file;
        this.b = rjaVar;
        this.c = ky5Var;
        this.d = yg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new or7();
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
    public final Object a(na3 na3Var, oz2 oz2Var) {
        ah4 ah4Var;
        int i;
        boolean e;
        Throwable th;
        jg4 jg4Var;
        ch4 ch4Var;
        boolean z;
        if (oz2Var instanceof ah4) {
            ah4Var = (ah4) oz2Var;
            int i2 = ah4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ah4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ah4Var.d;
                i = ah4Var.f;
                if (i != 0) {
                    jcf.b(obj);
                    if (this.e.get()) {
                        cub.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        jg4 jg4Var2 = new jg4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ah4Var.a = this;
                            ah4Var.b = jg4Var2;
                            ah4Var.c = e;
                            ah4Var.f = 1;
                            Object a = na3Var.a(jg4Var2, valueOf, ah4Var);
                            Object obj2 = j03.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            ch4Var = this;
                            z = e;
                            obj = a;
                            jg4Var = jg4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            jg4Var = jg4Var2;
                            jg4Var.close();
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
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ah4Var.c;
                    jg4Var = ah4Var.b;
                    ch4Var = ah4Var.a;
                    try {
                        jcf.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = ch4Var;
                        th = th4;
                        try {
                            jg4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            aze.a(th, th5);
                            throw th;
                        }
                    }
                }
                jg4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        ch4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = ch4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ah4Var = new ah4(this, oz2Var);
        Object obj3 = ah4Var.d;
        i = ah4Var.f;
        if (i != 0) {
        }
        jg4Var.close();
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
    public final Object b(db3 db3Var, oz2 oz2Var) {
        bh4 bh4Var;
        int i;
        j03 j03Var;
        File file;
        mr7 mr7Var;
        ow4 ow4Var;
        nh4 nh4Var;
        Throwable th;
        nh4 nh4Var2;
        ch4 ch4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (oz2Var instanceof bh4) {
                            bh4Var = (bh4) oz2Var;
                            int i2 = bh4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                bh4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = bh4Var.e;
                                i = bh4Var.h;
                                j03Var = j03.a;
                                if (i != 0) {
                                    jcf.b(obj);
                                    if (this.e.get()) {
                                        cub.b("StorageConnection has already been disposed.");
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
                                    bh4Var.a = this;
                                    bh4Var.b = db3Var;
                                    or7 or7Var = this.f;
                                    bh4Var.c = or7Var;
                                    bh4Var.h = 1;
                                    if (or7Var.d(bh4Var) != j03Var) {
                                        mr7Var = or7Var;
                                        ow4Var = db3Var;
                                    }
                                    return j03Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        cub.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    nh4Var2 = bh4Var.d;
                                    file2 = (File) bh4Var.c;
                                    mr7Var = (mr7) bh4Var.b;
                                    ch4Var = bh4Var.a;
                                    try {
                                        jcf.b(obj);
                                        try {
                                            nh4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = ch4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? q10.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + ch4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((or7) mr7Var).f(null);
                                        return emc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            nh4Var2.close();
                                        } catch (Throwable th4) {
                                            aze.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                mr7 mr7Var2 = (mr7) bh4Var.c;
                                ow4 ow4Var2 = (ow4) bh4Var.b;
                                ch4 ch4Var2 = bh4Var.a;
                                jcf.b(obj);
                                mr7Var = mr7Var2;
                                this = ch4Var2;
                                ow4Var = ow4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                rja rjaVar = this.b;
                                rjaVar.getClass();
                                nh4Var = new nh4(file, rjaVar);
                                bh4Var.a = this;
                                bh4Var.b = mr7Var;
                                bh4Var.c = file;
                                bh4Var.d = nh4Var;
                                bh4Var.h = 2;
                                if (ow4Var.invoke(nh4Var, bh4Var) != j03Var) {
                                    ch4Var = this;
                                    file2 = file;
                                    nh4Var2 = nh4Var;
                                    nh4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return j03Var;
                            }
                        }
                        bh4Var.a = this;
                        bh4Var.b = mr7Var;
                        bh4Var.c = file;
                        bh4Var.d = nh4Var;
                        bh4Var.h = 2;
                        if (ow4Var.invoke(nh4Var, bh4Var) != j03Var) {
                        }
                        return j03Var;
                    } catch (Throwable th5) {
                        th = th5;
                        nh4Var2 = nh4Var;
                        nh4Var2.close();
                        throw th;
                    }
                    rja rjaVar2 = this.b;
                    rjaVar2.getClass();
                    nh4Var = new nh4(file, rjaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((or7) mr7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = db3Var;
        }
        bh4Var = new bh4(this, oz2Var);
        Object obj2 = bh4Var.e;
        i = bh4Var.h;
        j03Var = j03.a;
    }

    @Override // dm2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
