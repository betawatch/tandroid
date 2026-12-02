// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class ie4 implements vk2 {
    public final File a;
    public final qda b;
    public final AtomicBoolean c;

    public ie4(File file, qda qdaVar) {
        qdaVar.getClass();
        this.a = file;
        this.b = qdaVar;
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
        r7 = r1.o(r8);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [ie4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ie4 ie4Var, ey2 ey2Var) {
        he4 he4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (ey2Var instanceof he4) {
            he4Var = (he4) ey2Var;
            int i = he4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                he4Var.e = i - TLObject.FLAG_31;
                Object obj = he4Var.c;
                r1 = he4Var.e;
                zy2 zy2Var = zy2.a;
                if (r1 != 0) {
                    m3f.b(obj);
                    if (ie4Var.c.get()) {
                        rmb.g("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(ie4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = ie4Var.a;
                        qda qdaVar = ie4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        qda qdaVar2 = ie4Var.b;
                        he4Var.a = ie4Var;
                        he4Var.b = fileInputStream2;
                        he4Var.e = 1;
                        Object o = qdaVar2.o(fileInputStream2);
                        if (o != zy2Var) {
                            fileInputStream = fileInputStream2;
                            obj = o;
                        }
                        return zy2Var;
                    } catch (Throwable th2) {
                        r1 = ie4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) he4Var.a;
                    try {
                        m3f.b(obj);
                        z1e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = he4Var.b;
                r1 = (ie4) he4Var.a;
                try {
                    m3f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                z1e.a(fileInputStream, null);
                return obj;
            }
        }
        he4Var = new he4(ie4Var, ey2Var);
        Object obj2 = he4Var.c;
        r1 = he4Var.e;
        zy2 zy2Var2 = zy2.a;
        if (r1 != 0) {
        }
        z1e.a(fileInputStream, null);
        return obj2;
    }

    @Override // vk2
    public final void close() {
        this.c.set(true);
    }
}
