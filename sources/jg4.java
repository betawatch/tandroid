// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class jg4 implements dm2 {
    public final File a;
    public final rja b;
    public final AtomicBoolean c;

    public jg4(File file, rja rjaVar) {
        rjaVar.getClass();
        this.a = file;
        this.b = rjaVar;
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
        r7 = r1.m(r8);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [jg4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(jg4 jg4Var, oz2 oz2Var) {
        ig4 ig4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (oz2Var instanceof ig4) {
            ig4Var = (ig4) oz2Var;
            int i = ig4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                ig4Var.e = i - TLObject.FLAG_31;
                Object obj = ig4Var.c;
                r1 = ig4Var.e;
                j03 j03Var = j03.a;
                if (r1 != 0) {
                    jcf.b(obj);
                    if (jg4Var.c.get()) {
                        cub.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(jg4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = jg4Var.a;
                        rja rjaVar = jg4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        rja rjaVar2 = jg4Var.b;
                        ig4Var.a = jg4Var;
                        ig4Var.b = fileInputStream2;
                        ig4Var.e = 1;
                        Object m = rjaVar2.m(fileInputStream2);
                        if (m != j03Var) {
                            fileInputStream = fileInputStream2;
                            obj = m;
                        }
                        return j03Var;
                    } catch (Throwable th2) {
                        r1 = jg4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) ig4Var.a;
                    try {
                        jcf.b(obj);
                        nae.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = ig4Var.b;
                r1 = (jg4) ig4Var.a;
                try {
                    jcf.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                nae.a(fileInputStream, null);
                return obj;
            }
        }
        ig4Var = new ig4(jg4Var, oz2Var);
        Object obj2 = ig4Var.c;
        r1 = ig4Var.e;
        j03 j03Var2 = j03.a;
        if (r1 != 0) {
        }
        nae.a(fileInputStream, null);
        return obj2;
    }

    @Override // dm2
    public final void close() {
        this.c.set(true);
    }
}
