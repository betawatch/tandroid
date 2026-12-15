// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class lg4 implements dm2 {
    public final File a;
    public final sha b;
    public final AtomicBoolean c;

    public lg4(File file, sha shaVar) {
        shaVar.getClass();
        this.a = file;
        this.b = shaVar;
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
        r7 = r1.l(r8);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [lg4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(lg4 lg4Var, rz2 rz2Var) {
        kg4 kg4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (rz2Var instanceof kg4) {
            kg4Var = (kg4) rz2Var;
            int i = kg4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                kg4Var.e = i - TLObject.FLAG_31;
                Object obj = kg4Var.c;
                r1 = kg4Var.e;
                m03 m03Var = m03.a;
                if (r1 != 0) {
                    a9f.b(obj);
                    if (lg4Var.c.get()) {
                        prb.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(lg4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = lg4Var.a;
                        sha shaVar = lg4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        sha shaVar2 = lg4Var.b;
                        kg4Var.a = lg4Var;
                        kg4Var.b = fileInputStream2;
                        kg4Var.e = 1;
                        Object l = shaVar2.l(fileInputStream2);
                        if (l != m03Var) {
                            fileInputStream = fileInputStream2;
                            obj = l;
                        }
                        return m03Var;
                    } catch (Throwable th2) {
                        r1 = lg4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) kg4Var.a;
                    try {
                        a9f.b(obj);
                        i7e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = kg4Var.b;
                r1 = (lg4) kg4Var.a;
                try {
                    a9f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                i7e.a(fileInputStream, null);
                return obj;
            }
        }
        kg4Var = new kg4(lg4Var, rz2Var);
        Object obj2 = kg4Var.c;
        r1 = kg4Var.e;
        m03 m03Var2 = m03.a;
        if (r1 != 0) {
        }
        i7e.a(fileInputStream, null);
        return obj2;
    }

    @Override // dm2
    public final void close() {
        this.c.set(true);
    }
}
