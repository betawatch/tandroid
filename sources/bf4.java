// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class bf4 implements ak2 {
    public final File a;
    public final lca b;
    public final AtomicBoolean c;

    public bf4(File file, lca lcaVar) {
        lcaVar.getClass();
        this.a = file;
        this.b = lcaVar;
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
        r7 = r1.l0(r8);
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
    
        return r1.g();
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
    /* JADX WARN: Type inference failed for: r1v11, types: [bf4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(bf4 bf4Var, ix2 ix2Var) {
        af4 af4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (ix2Var instanceof af4) {
            af4Var = (af4) ix2Var;
            int i = af4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                af4Var.e = i - TLObject.FLAG_31;
                Object obj = af4Var.c;
                r1 = af4Var.e;
                dy2 dy2Var = dy2.a;
                if (r1 != 0) {
                    x7i.b(obj);
                    if (bf4Var.c.get()) {
                        une.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(bf4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = bf4Var.a;
                        lca lcaVar = bf4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        lca lcaVar2 = bf4Var.b;
                        af4Var.a = bf4Var;
                        af4Var.b = fileInputStream2;
                        af4Var.e = 1;
                        Object l0 = lcaVar2.l0(fileInputStream2);
                        if (l0 != dy2Var) {
                            fileInputStream = fileInputStream2;
                            obj = l0;
                        }
                        return dy2Var;
                    } catch (Throwable th2) {
                        r1 = bf4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) af4Var.a;
                    try {
                        x7i.b(obj);
                        xmh.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = af4Var.b;
                r1 = (bf4) af4Var.a;
                try {
                    x7i.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                xmh.a(fileInputStream, null);
                return obj;
            }
        }
        af4Var = new af4(bf4Var, ix2Var);
        Object obj2 = af4Var.c;
        r1 = af4Var.e;
        dy2 dy2Var2 = dy2.a;
        if (r1 != 0) {
        }
        xmh.a(fileInputStream, null);
        return obj2;
    }

    @Override // ak2
    public final void close() {
        this.c.set(true);
    }
}
