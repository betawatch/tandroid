// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class id4 implements ej2 {
    public final File a;
    public final y7a b;
    public final AtomicBoolean c;

    public id4(File file, y7a y7aVar) {
        y7aVar.getClass();
        this.a = file;
        this.b = y7aVar;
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
        r7 = r1.k(r8);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [id4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(id4 id4Var, jw2 jw2Var) {
        hd4 hd4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (jw2Var instanceof hd4) {
            hd4Var = (hd4) jw2Var;
            int i = hd4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                hd4Var.e = i - TLObject.FLAG_31;
                Object obj = hd4Var.c;
                r1 = hd4Var.e;
                dx2 dx2Var = dx2.a;
                if (r1 != 0) {
                    d8i.b(obj);
                    if (id4Var.c.get()) {
                        fce.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(id4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = id4Var.a;
                        y7a y7aVar = id4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        y7a y7aVar2 = id4Var.b;
                        hd4Var.a = id4Var;
                        hd4Var.b = fileInputStream2;
                        hd4Var.e = 1;
                        Object k = y7aVar2.k(fileInputStream2);
                        if (k != dx2Var) {
                            fileInputStream = fileInputStream2;
                            obj = k;
                        }
                        return dx2Var;
                    } catch (Throwable th2) {
                        r1 = id4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) hd4Var.a;
                    try {
                        d8i.b(obj);
                        vmh.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = hd4Var.b;
                r1 = (id4) hd4Var.a;
                try {
                    d8i.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                vmh.a(fileInputStream, null);
                return obj;
            }
        }
        hd4Var = new hd4(id4Var, jw2Var);
        Object obj2 = hd4Var.c;
        r1 = hd4Var.e;
        dx2 dx2Var2 = dx2.a;
        if (r1 != 0) {
        }
        vmh.a(fileInputStream, null);
        return obj2;
    }

    @Override // ej2
    public final void close() {
        this.c.set(true);
    }
}
