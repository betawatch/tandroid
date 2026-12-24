// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class el4 implements jo2 {
    public final File a;
    public final jra b;
    public final AtomicBoolean c;

    public el4(File file, jra jraVar) {
        jraVar.getClass();
        this.a = file;
        this.b = jraVar;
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
    /* JADX WARN: Type inference failed for: r1v11, types: [el4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(el4 el4Var, y13 y13Var) {
        dl4 dl4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (y13Var instanceof dl4) {
            dl4Var = (dl4) y13Var;
            int i = dl4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                dl4Var.e = i - TLObject.FLAG_31;
                Object obj = dl4Var.c;
                r1 = dl4Var.e;
                t23 t23Var = t23.a;
                if (r1 != 0) {
                    jmf.b(obj);
                    if (el4Var.c.get()) {
                        w5c.h("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(el4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = el4Var.a;
                        jra jraVar = el4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        jra jraVar2 = el4Var.b;
                        dl4Var.a = el4Var;
                        dl4Var.b = fileInputStream2;
                        dl4Var.e = 1;
                        Object l = jraVar2.l(fileInputStream2);
                        if (l != t23Var) {
                            fileInputStream = fileInputStream2;
                            obj = l;
                        }
                        return t23Var;
                    } catch (Throwable th2) {
                        r1 = el4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) dl4Var.a;
                    try {
                        jmf.b(obj);
                        yke.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = dl4Var.b;
                r1 = (el4) dl4Var.a;
                try {
                    jmf.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                yke.a(fileInputStream, null);
                return obj;
            }
        }
        dl4Var = new dl4(el4Var, y13Var);
        Object obj2 = dl4Var.c;
        r1 = dl4Var.e;
        t23 t23Var2 = t23.a;
        if (r1 != 0) {
        }
        yke.a(fileInputStream, null);
        return obj2;
    }

    @Override // jo2
    public final void close() {
        this.c.set(true);
    }
}
