// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ch4 implements dm2 {
    public final File a;
    public final pha b;
    public final ux5 c;
    public final yg4 d;
    public final AtomicBoolean e;
    public final gq7 f;

    public ch4(File file, pha phaVar, ux5 ux5Var, yg4 yg4Var) {
        phaVar.getClass();
        ux5Var.getClass();
        this.a = file;
        this.b = phaVar;
        this.c = ux5Var;
        this.d = yg4Var;
        this.e = new AtomicBoolean(false);
        this.f = new gq7();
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
    public final Object a(sa3 sa3Var, rz2 rz2Var) {
        ah4 ah4Var;
        int i;
        boolean e;
        Throwable th;
        jg4 jg4Var;
        ch4 ch4Var;
        boolean z;
        if (rz2Var instanceof ah4) {
            ah4Var = (ah4) rz2Var;
            int i2 = ah4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ah4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ah4Var.d;
                i = ah4Var.f;
                if (i != 0) {
                    q8f.b(obj);
                    if (this.e.get()) {
                        irb.b("StorageConnection has already been disposed.");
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
                            Object a = sa3Var.a(jg4Var2, valueOf, ah4Var);
                            Object obj2 = m03.a;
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
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ah4Var.c;
                    jg4Var = ah4Var.b;
                    ch4Var = ah4Var.a;
                    try {
                        q8f.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = ch4Var;
                        th = th4;
                        try {
                            jg4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            kve.a(th, th5);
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
        ah4Var = new ah4(this, rz2Var);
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
    public final Object b(ib3 ib3Var, rz2 rz2Var) {
        bh4 bh4Var;
        int i;
        m03 m03Var;
        File file;
        eq7 eq7Var;
        ew4 ew4Var;
        nh4 nh4Var;
        Throwable th;
        nh4 nh4Var2;
        ch4 ch4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (rz2Var instanceof bh4) {
                            bh4Var = (bh4) rz2Var;
                            int i2 = bh4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                bh4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = bh4Var.e;
                                i = bh4Var.h;
                                m03Var = m03.a;
                                if (i != 0) {
                                    q8f.b(obj);
                                    if (this.e.get()) {
                                        irb.b("StorageConnection has already been disposed.");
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
                                    bh4Var.b = ib3Var;
                                    gq7 gq7Var = this.f;
                                    bh4Var.c = gq7Var;
                                    bh4Var.h = 1;
                                    if (gq7Var.d(bh4Var) != m03Var) {
                                        eq7Var = gq7Var;
                                        ew4Var = ib3Var;
                                    }
                                    return m03Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        irb.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    nh4Var2 = bh4Var.d;
                                    file2 = (File) bh4Var.c;
                                    eq7Var = (eq7) bh4Var.b;
                                    ch4Var = bh4Var.a;
                                    try {
                                        q8f.b(obj);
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
                                        ((gq7) eq7Var).f(null);
                                        return fjc.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            nh4Var2.close();
                                        } catch (Throwable th4) {
                                            kve.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                eq7 eq7Var2 = (eq7) bh4Var.c;
                                ew4 ew4Var2 = (ew4) bh4Var.b;
                                ch4 ch4Var2 = bh4Var.a;
                                q8f.b(obj);
                                eq7Var = eq7Var2;
                                this = ch4Var2;
                                ew4Var = ew4Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                pha phaVar = this.b;
                                phaVar.getClass();
                                nh4Var = new nh4(file, phaVar);
                                bh4Var.a = this;
                                bh4Var.b = eq7Var;
                                bh4Var.c = file;
                                bh4Var.d = nh4Var;
                                bh4Var.h = 2;
                                if (ew4Var.invoke(nh4Var, bh4Var) != m03Var) {
                                    ch4Var = this;
                                    file2 = file;
                                    nh4Var2 = nh4Var;
                                    nh4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return m03Var;
                            }
                        }
                        bh4Var.a = this;
                        bh4Var.b = eq7Var;
                        bh4Var.c = file;
                        bh4Var.d = nh4Var;
                        bh4Var.h = 2;
                        if (ew4Var.invoke(nh4Var, bh4Var) != m03Var) {
                        }
                        return m03Var;
                    } catch (Throwable th5) {
                        th = th5;
                        nh4Var2 = nh4Var;
                        nh4Var2.close();
                        throw th;
                    }
                    pha phaVar2 = this.b;
                    phaVar2.getClass();
                    nh4Var = new nh4(file, phaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((gq7) eq7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = ib3Var;
        }
        bh4Var = new bh4(this, rz2Var);
        Object obj2 = bh4Var.e;
        i = bh4Var.h;
        m03Var = m03.a;
    }

    @Override // dm2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
