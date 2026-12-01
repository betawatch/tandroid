// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class je4 implements vk2 {
    public final File a;
    public final pda b;
    public final AtomicBoolean c;

    public je4(File file, pda pdaVar) {
        pdaVar.getClass();
        this.a = file;
        this.b = pdaVar;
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
    /* JADX WARN: Type inference failed for: r1v11, types: [je4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(je4 je4Var, ey2 ey2Var) {
        ie4 ie4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (ey2Var instanceof ie4) {
            ie4Var = (ie4) ey2Var;
            int i = ie4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                ie4Var.e = i - TLObject.FLAG_31;
                Object obj = ie4Var.c;
                r1 = ie4Var.e;
                zy2 zy2Var = zy2.a;
                if (r1 != 0) {
                    l3f.b(obj);
                    if (je4Var.c.get()) {
                        qmb.g("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(je4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = je4Var.a;
                        pda pdaVar = je4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        pda pdaVar2 = je4Var.b;
                        ie4Var.a = je4Var;
                        ie4Var.b = fileInputStream2;
                        ie4Var.e = 1;
                        Object o = pdaVar2.o(fileInputStream2);
                        if (o != zy2Var) {
                            fileInputStream = fileInputStream2;
                            obj = o;
                        }
                        return zy2Var;
                    } catch (Throwable th2) {
                        r1 = je4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) ie4Var.a;
                    try {
                        l3f.b(obj);
                        y1e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = ie4Var.b;
                r1 = (je4) ie4Var.a;
                try {
                    l3f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                y1e.a(fileInputStream, null);
                return obj;
            }
        }
        ie4Var = new ie4(je4Var, ey2Var);
        Object obj2 = ie4Var.c;
        r1 = ie4Var.e;
        zy2 zy2Var2 = zy2.a;
        if (r1 != 0) {
        }
        y1e.a(fileInputStream, null);
        return obj2;
    }

    @Override // vk2
    public final void close() {
        this.c.set(true);
    }
}
