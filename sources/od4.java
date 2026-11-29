// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class od4 implements al2 {
    public final File a;
    public final lba b;
    public final AtomicBoolean c;

    public od4(File file, lba lbaVar) {
        lbaVar.getClass();
        this.a = file;
        this.b = lbaVar;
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
    /* JADX WARN: Type inference failed for: r1v11, types: [od4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(od4 od4Var, gy2 gy2Var) {
        nd4 nd4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (gy2Var instanceof nd4) {
            nd4Var = (nd4) gy2Var;
            int i = nd4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                nd4Var.e = i - TLObject.FLAG_31;
                Object obj = nd4Var.c;
                r1 = nd4Var.e;
                bz2 bz2Var = bz2.a;
                if (r1 != 0) {
                    w0f.b(obj);
                    if (od4Var.c.get()) {
                        okb.g("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(od4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = od4Var.a;
                        lba lbaVar = od4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        lba lbaVar2 = od4Var.b;
                        nd4Var.a = od4Var;
                        nd4Var.b = fileInputStream2;
                        nd4Var.e = 1;
                        Object p = lbaVar2.p(fileInputStream2);
                        if (p != bz2Var) {
                            fileInputStream = fileInputStream2;
                            obj = p;
                        }
                        return bz2Var;
                    } catch (Throwable th2) {
                        r1 = od4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) nd4Var.a;
                    try {
                        w0f.b(obj);
                        jzd.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = nd4Var.b;
                r1 = (od4) nd4Var.a;
                try {
                    w0f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                jzd.a(fileInputStream, null);
                return obj;
            }
        }
        nd4Var = new nd4(od4Var, gy2Var);
        Object obj2 = nd4Var.c;
        r1 = nd4Var.e;
        bz2 bz2Var2 = bz2.a;
        if (r1 != 0) {
        }
        jzd.a(fileInputStream, null);
        return obj2;
    }

    @Override // al2
    public final void close() {
        this.c.set(true);
    }
}
