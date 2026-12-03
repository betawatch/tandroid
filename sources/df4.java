// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class df4 implements il2 {
    public final File a;
    public final eea b;
    public final AtomicBoolean c;

    public df4(File file, eea eeaVar) {
        eeaVar.getClass();
        this.a = file;
        this.b = eeaVar;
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
        r7 = r1.q(r8);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [df4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(df4 df4Var, xy2 xy2Var) {
        cf4 cf4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (xy2Var instanceof cf4) {
            cf4Var = (cf4) xy2Var;
            int i = cf4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                cf4Var.e = i - TLObject.FLAG_31;
                Object obj = cf4Var.c;
                r1 = cf4Var.e;
                sz2 sz2Var = sz2.a;
                if (r1 != 0) {
                    j4f.b(obj);
                    if (df4Var.c.get()) {
                        jnb.g("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(df4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = df4Var.a;
                        eea eeaVar = df4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        eea eeaVar2 = df4Var.b;
                        cf4Var.a = df4Var;
                        cf4Var.b = fileInputStream2;
                        cf4Var.e = 1;
                        Object q = eeaVar2.q(fileInputStream2);
                        if (q != sz2Var) {
                            fileInputStream = fileInputStream2;
                            obj = q;
                        }
                        return sz2Var;
                    } catch (Throwable th2) {
                        r1 = df4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) cf4Var.a;
                    try {
                        j4f.b(obj);
                        y2e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = cf4Var.b;
                r1 = (df4) cf4Var.a;
                try {
                    j4f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                y2e.a(fileInputStream, null);
                return obj;
            }
        }
        cf4Var = new cf4(df4Var, xy2Var);
        Object obj2 = cf4Var.c;
        r1 = cf4Var.e;
        sz2 sz2Var2 = sz2.a;
        if (r1 != 0) {
        }
        y2e.a(fileInputStream, null);
        return obj2;
    }

    @Override // il2
    public final void close() {
        this.c.set(true);
    }
}
