// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class nd4 implements ck2 {
    public final File a;
    public final lca b;
    public final AtomicBoolean c;

    public nd4(File file, lca lcaVar) {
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
    
        return r1.e();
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
    /* JADX WARN: Type inference failed for: r1v11, types: [nd4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(nd4 nd4Var, lx2 lx2Var) {
        md4 md4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (lx2Var instanceof md4) {
            md4Var = (md4) lx2Var;
            int i = md4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                md4Var.e = i - TLObject.FLAG_31;
                Object obj = md4Var.c;
                r1 = md4Var.e;
                gy2 gy2Var = gy2.a;
                if (r1 != 0) {
                    e2f.b(obj);
                    if (nd4Var.c.get()) {
                        llb.g("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(nd4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = nd4Var.a;
                        lca lcaVar = nd4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        lca lcaVar2 = nd4Var.b;
                        md4Var.a = nd4Var;
                        md4Var.b = fileInputStream2;
                        md4Var.e = 1;
                        Object p = lcaVar2.p(fileInputStream2);
                        if (p != gy2Var) {
                            fileInputStream = fileInputStream2;
                            obj = p;
                        }
                        return gy2Var;
                    } catch (Throwable th2) {
                        r1 = nd4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) md4Var.a;
                    try {
                        e2f.b(obj);
                        q0e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = md4Var.b;
                r1 = (nd4) md4Var.a;
                try {
                    e2f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                q0e.a(fileInputStream, null);
                return obj;
            }
        }
        md4Var = new md4(nd4Var, lx2Var);
        Object obj2 = md4Var.c;
        r1 = md4Var.e;
        gy2 gy2Var2 = gy2.a;
        if (r1 != 0) {
        }
        q0e.a(fileInputStream, null);
        return obj2;
    }

    @Override // ck2
    public final void close() {
        this.c.set(true);
    }
}
