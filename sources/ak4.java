// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ak4 implements gn2 {
    public final File a;
    public final spa b;
    public final AtomicBoolean c;

    public ak4(File file, spa spaVar) {
        spaVar.getClass();
        this.a = file;
        this.b = spaVar;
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
        r7 = r1.f(r8);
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
    
        return r1.c();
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
    /* JADX WARN: Type inference failed for: r1v11, types: [ak4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ak4 ak4Var, w03 w03Var) {
        zj4 zj4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (w03Var instanceof zj4) {
            zj4Var = (zj4) w03Var;
            int i = zj4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                zj4Var.e = i - TLObject.FLAG_31;
                Object obj = zj4Var.c;
                r1 = zj4Var.e;
                r13 r13Var = r13.a;
                if (r1 != 0) {
                    wjf.b(obj);
                    if (ak4Var.c.get()) {
                        wzb.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(ak4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = ak4Var.a;
                        spa spaVar = ak4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        spa spaVar2 = ak4Var.b;
                        zj4Var.a = ak4Var;
                        zj4Var.b = fileInputStream2;
                        zj4Var.e = 1;
                        Object f = spaVar2.f(fileInputStream2);
                        if (f != r13Var) {
                            fileInputStream = fileInputStream2;
                            obj = f;
                        }
                        return r13Var;
                    } catch (Throwable th2) {
                        r1 = ak4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) zj4Var.a;
                    try {
                        wjf.b(obj);
                        iie.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = zj4Var.b;
                r1 = (ak4) zj4Var.a;
                try {
                    wjf.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                iie.a(fileInputStream, null);
                return obj;
            }
        }
        zj4Var = new zj4(ak4Var, w03Var);
        Object obj2 = zj4Var.c;
        r1 = zj4Var.e;
        r13 r13Var2 = r13.a;
        if (r1 != 0) {
        }
        iie.a(fileInputStream, null);
        return obj2;
    }

    @Override // gn2
    public final void close() {
        this.c.set(true);
    }
}
