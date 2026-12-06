// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class sf4 implements nl2 {
    public final File a;
    public final xfa b;
    public final AtomicBoolean c;

    public sf4(File file, xfa xfaVar) {
        xfaVar.getClass();
        this.a = file;
        this.b = xfaVar;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|47|48|(1:50)|51)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:21)|(0)|(1:36))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0083, code lost:
    
        r8 = new java.io.FileInputStream(r7.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x008a, code lost:
    
        r0.a = r8;
        r0.b = null;
        r0.e = 2;
        r7 = r1.p(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0094, code lost:
    
        if (r7 != r5) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0097, code lost:
    
        r8 = r7;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x009e, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x009f, code lost:
    
        r8 = r7;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ac, code lost:
    
        return r1.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0078, code lost:
    
        r7 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [sf4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(sf4 sf4Var, cz2 cz2Var) {
        rf4 rf4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (cz2Var instanceof rf4) {
            rf4Var = (rf4) cz2Var;
            int i = rf4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                rf4Var.e = i - TLObject.FLAG_31;
                Object obj = rf4Var.c;
                r1 = rf4Var.e;
                xz2 xz2Var = xz2.a;
                if (r1 != 0) {
                    i6f.b(obj);
                    if (sf4Var.c.get()) {
                        fpb.c("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(sf4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = sf4Var.a;
                        xfa xfaVar = sf4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        xfa xfaVar2 = sf4Var.b;
                        rf4Var.a = sf4Var;
                        rf4Var.b = fileInputStream2;
                        rf4Var.e = 1;
                        Object p = xfaVar2.p(fileInputStream2);
                        if (p != xz2Var) {
                            fileInputStream = fileInputStream2;
                            obj = p;
                        }
                        return xz2Var;
                    } catch (Throwable th2) {
                        r1 = sf4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) rf4Var.a;
                    try {
                        i6f.b(obj);
                        t4e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = rf4Var.b;
                r1 = (sf4) rf4Var.a;
                try {
                    i6f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                t4e.a(fileInputStream, null);
                return obj;
            }
        }
        rf4Var = new rf4(sf4Var, cz2Var);
        Object obj2 = rf4Var.c;
        r1 = rf4Var.e;
        xz2 xz2Var2 = xz2.a;
        if (r1 != 0) {
        }
        t4e.a(fileInputStream, null);
        return obj2;
    }

    @Override // nl2
    public final void close() {
        this.c.set(true);
    }
}
