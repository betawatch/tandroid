// default package

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ql4 implements ao2 {
    public final File a;
    public final cqa b;
    public final z36 c;
    public final ml4 d;
    public final AtomicBoolean e;
    public final ex7 f;

    public ql4(File file, cqa cqaVar, z36 z36Var, ml4 ml4Var) {
        cqaVar.getClass();
        z36Var.getClass();
        this.a = file;
        this.b = cqaVar;
        this.c = z36Var;
        this.d = ml4Var;
        this.e = new AtomicBoolean(false);
        this.f = new ex7();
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
    public final Object a(tc3 tc3Var, p13 p13Var) {
        ol4 ol4Var;
        int i;
        boolean e;
        Throwable th;
        wk4 wk4Var;
        ql4 ql4Var;
        boolean z;
        if (p13Var instanceof ol4) {
            ol4Var = (ol4) p13Var;
            int i2 = ol4Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ol4Var.f = i2 - TLObject.FLAG_31;
                Object obj = ol4Var.d;
                i = ol4Var.f;
                if (i != 0) {
                    c4h.b(obj);
                    if (this.e.get()) {
                        ujd.b("StorageConnection has already been disposed.");
                        return null;
                    }
                    e = this.f.e();
                    try {
                        wk4 wk4Var2 = new wk4(this.a, this.b);
                        try {
                            Object valueOf = Boolean.valueOf(e);
                            ol4Var.a = this;
                            ol4Var.b = wk4Var2;
                            ol4Var.c = e;
                            ol4Var.f = 1;
                            Object a = tc3Var.a(wk4Var2, valueOf, ol4Var);
                            Object obj2 = k23.a;
                            if (a == obj2) {
                                return obj2;
                            }
                            ql4Var = this;
                            z = e;
                            obj = a;
                            wk4Var = wk4Var2;
                        } catch (Throwable th2) {
                            th = th2;
                            wk4Var = wk4Var2;
                            wk4Var.close();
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
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ol4Var.c;
                    wk4Var = ol4Var.b;
                    ql4Var = ol4Var.a;
                    try {
                        c4h.b(obj);
                    } catch (Throwable th4) {
                        e = z;
                        this = ql4Var;
                        th = th4;
                        try {
                            wk4Var.close();
                            throw th;
                        } catch (Throwable th5) {
                            hrg.a(th, th5);
                            throw th;
                        }
                    }
                }
                wk4Var.close();
                th = null;
                if (th != null) {
                    if (z) {
                        ql4Var.f.f(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    e = z;
                    this = ql4Var;
                    if (e) {
                    }
                    throw th;
                }
            }
        }
        ol4Var = new ol4(this, p13Var);
        Object obj3 = ol4Var.d;
        i = ol4Var.f;
        if (i != 0) {
        }
        wk4Var.close();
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
    public final Object b(jd3 jd3Var, p13 p13Var) {
        pl4 pl4Var;
        int i;
        k23 k23Var;
        File file;
        cx7 cx7Var;
        j15 j15Var;
        bm4 bm4Var;
        Throwable th;
        bm4 bm4Var2;
        ql4 ql4Var;
        File file2;
        try {
            try {
                try {
                    try {
                        if (p13Var instanceof pl4) {
                            pl4Var = (pl4) p13Var;
                            int i2 = pl4Var.h;
                            if ((i2 & TLObject.FLAG_31) != 0) {
                                pl4Var.h = i2 - TLObject.FLAG_31;
                                Object obj = pl4Var.e;
                                i = pl4Var.h;
                                k23Var = k23.a;
                                if (i != 0) {
                                    c4h.b(obj);
                                    if (this.e.get()) {
                                        ujd.b("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.a;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            yz.b(file3, "Unable to create parent directories of ");
                                            return null;
                                        }
                                    }
                                    pl4Var.a = this;
                                    pl4Var.b = jd3Var;
                                    ex7 ex7Var = this.f;
                                    pl4Var.c = ex7Var;
                                    pl4Var.h = 1;
                                    if (ex7Var.d(pl4Var) != k23Var) {
                                        cx7Var = ex7Var;
                                        j15Var = jd3Var;
                                    }
                                    return k23Var;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    bm4Var2 = pl4Var.d;
                                    file2 = (File) pl4Var.c;
                                    cx7Var = (cx7) pl4Var.b;
                                    ql4Var = pl4Var.a;
                                    try {
                                        c4h.b(obj);
                                        try {
                                            bm4Var2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            File file4 = ql4Var.a;
                                            if (!(Build.VERSION.SDK_INT >= 26 ? z20.g(file2, file4) : file2.renameTo(file4))) {
                                                throw new IOException("Unable to rename " + file2 + " to " + ql4Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                            }
                                        }
                                        ((ex7) cx7Var).f(null);
                                        return fce.a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            bm4Var2.close();
                                        } catch (Throwable th4) {
                                            hrg.a(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                cx7 cx7Var2 = (cx7) pl4Var.c;
                                j15 j15Var2 = (j15) pl4Var.b;
                                ql4 ql4Var2 = pl4Var.a;
                                c4h.b(obj);
                                cx7Var = cx7Var2;
                                this = ql4Var2;
                                j15Var = j15Var2;
                                file = new File(this.a.getAbsolutePath() + ".tmp");
                                cqa cqaVar = this.b;
                                cqaVar.getClass();
                                bm4Var = new bm4(file, cqaVar);
                                pl4Var.a = this;
                                pl4Var.b = cx7Var;
                                pl4Var.c = file;
                                pl4Var.d = bm4Var;
                                pl4Var.h = 2;
                                if (j15Var.invoke(bm4Var, pl4Var) != k23Var) {
                                    ql4Var = this;
                                    file2 = file;
                                    bm4Var2 = bm4Var;
                                    bm4Var2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return k23Var;
                            }
                        }
                        pl4Var.a = this;
                        pl4Var.b = cx7Var;
                        pl4Var.c = file;
                        pl4Var.d = bm4Var;
                        pl4Var.h = 2;
                        if (j15Var.invoke(bm4Var, pl4Var) != k23Var) {
                        }
                        return k23Var;
                    } catch (Throwable th5) {
                        th = th5;
                        bm4Var2 = bm4Var;
                        bm4Var2.close();
                        throw th;
                    }
                    cqa cqaVar2 = this.b;
                    cqaVar2.getClass();
                    bm4Var = new bm4(file, cqaVar2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((ex7) cx7Var).f(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = jd3Var;
        }
        pl4Var = new pl4(this, p13Var);
        Object obj2 = pl4Var.e;
        i = pl4Var.h;
        k23Var = k23.a;
    }

    @Override // ao2
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
