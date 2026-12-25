// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class cl4 implements ho2 {
    public final File a;
    public final jqa b;
    public final AtomicBoolean c;

    public cl4(File file, jqa jqaVar) {
        jqaVar.getClass();
        this.a = file;
        this.b = jqaVar;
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
    /* JADX WARN: Type inference failed for: r1v11, types: [cl4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(cl4 cl4Var, w13 w13Var) {
        bl4 bl4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (w13Var instanceof bl4) {
            bl4Var = (bl4) w13Var;
            int i = bl4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                bl4Var.e = i - TLObject.FLAG_31;
                Object obj = bl4Var.c;
                r1 = bl4Var.e;
                r23 r23Var = r23.a;
                if (r1 != 0) {
                    blf.b(obj);
                    if (cl4Var.c.get()) {
                        qac.g("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(cl4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = cl4Var.a;
                        jqa jqaVar = cl4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        jqa jqaVar2 = cl4Var.b;
                        bl4Var.a = cl4Var;
                        bl4Var.b = fileInputStream2;
                        bl4Var.e = 1;
                        Object l = jqaVar2.l(fileInputStream2);
                        if (l != r23Var) {
                            fileInputStream = fileInputStream2;
                            obj = l;
                        }
                        return r23Var;
                    } catch (Throwable th2) {
                        r1 = cl4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) bl4Var.a;
                    try {
                        blf.b(obj);
                        hke.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = bl4Var.b;
                r1 = (cl4) bl4Var.a;
                try {
                    blf.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                hke.a(fileInputStream, null);
                return obj;
            }
        }
        bl4Var = new bl4(cl4Var, w13Var);
        Object obj2 = bl4Var.c;
        r1 = bl4Var.e;
        r23 r23Var2 = r23.a;
        if (r1 != 0) {
        }
        hke.a(fileInputStream, null);
        return obj2;
    }

    @Override // ho2
    public final void close() {
        this.c.set(true);
    }
}
