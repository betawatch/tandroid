// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class hd4 implements bk2 {
    public final File a;
    public final fba b;
    public final AtomicBoolean c;

    public hd4(File file, fba fbaVar) {
        fbaVar.getClass();
        this.a = file;
        this.b = fbaVar;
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
    /* JADX WARN: Type inference failed for: r1v11, types: [hd4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(hd4 hd4Var, jx2 jx2Var) {
        gd4 gd4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (jx2Var instanceof gd4) {
            gd4Var = (gd4) jx2Var;
            int i = gd4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                gd4Var.e = i - TLObject.FLAG_31;
                Object obj = gd4Var.c;
                r1 = gd4Var.e;
                ey2 ey2Var = ey2.a;
                if (r1 != 0) {
                    k0f.b(obj);
                    if (hd4Var.c.get()) {
                        wtb.i("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(hd4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = hd4Var.a;
                        fba fbaVar = hd4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        fba fbaVar2 = hd4Var.b;
                        gd4Var.a = hd4Var;
                        gd4Var.b = fileInputStream2;
                        gd4Var.e = 1;
                        Object q = fbaVar2.q(fileInputStream2);
                        if (q != ey2Var) {
                            fileInputStream = fileInputStream2;
                            obj = q;
                        }
                        return ey2Var;
                    } catch (Throwable th2) {
                        r1 = hd4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) gd4Var.a;
                    try {
                        k0f.b(obj);
                        ryd.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = gd4Var.b;
                r1 = (hd4) gd4Var.a;
                try {
                    k0f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                ryd.a(fileInputStream, null);
                return obj;
            }
        }
        gd4Var = new gd4(hd4Var, jx2Var);
        Object obj2 = gd4Var.c;
        r1 = gd4Var.e;
        ey2 ey2Var2 = ey2.a;
        if (r1 != 0) {
        }
        ryd.a(fileInputStream, null);
        return obj2;
    }

    @Override // bk2
    public final void close() {
        this.c.set(true);
    }
}
