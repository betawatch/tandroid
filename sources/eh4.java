// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class eh4 implements ml2 {
    public final File a;
    public final yga b;
    public final AtomicBoolean c;

    public eh4(File file, yga ygaVar) {
        ygaVar.getClass();
        this.a = file;
        this.b = ygaVar;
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
        r7 = r1.o0(r8);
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
    
        return r1.f();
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
    /* JADX WARN: Type inference failed for: r1v11, types: [eh4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(eh4 eh4Var, vy2 vy2Var) {
        dh4 dh4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (vy2Var instanceof dh4) {
            dh4Var = (dh4) vy2Var;
            int i = dh4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                dh4Var.e = i - TLObject.FLAG_31;
                Object obj = dh4Var.c;
                r1 = dh4Var.e;
                qz2 qz2Var = qz2.a;
                if (r1 != 0) {
                    gwh.b(obj);
                    if (eh4Var.c.get()) {
                        vce.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(eh4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = eh4Var.a;
                        yga ygaVar = eh4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        yga ygaVar2 = eh4Var.b;
                        dh4Var.a = eh4Var;
                        dh4Var.b = fileInputStream2;
                        dh4Var.e = 1;
                        Object o0 = ygaVar2.o0(fileInputStream2);
                        if (o0 != qz2Var) {
                            fileInputStream = fileInputStream2;
                            obj = o0;
                        }
                        return qz2Var;
                    } catch (Throwable th2) {
                        r1 = eh4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) dh4Var.a;
                    try {
                        gwh.b(obj);
                        u1h.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = dh4Var.b;
                r1 = (eh4) dh4Var.a;
                try {
                    gwh.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                u1h.a(fileInputStream, null);
                return obj;
            }
        }
        dh4Var = new dh4(eh4Var, vy2Var);
        Object obj2 = dh4Var.c;
        r1 = dh4Var.e;
        qz2 qz2Var2 = qz2.a;
        if (r1 != 0) {
        }
        u1h.a(fileInputStream, null);
        return obj2;
    }

    @Override // ml2
    public final void close() {
        this.c.set(true);
    }
}
