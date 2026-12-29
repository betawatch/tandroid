// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class fh4 implements nl2 {
    public final File a;
    public final sia b;
    public final AtomicBoolean c;

    public fh4(File file, sia siaVar) {
        siaVar.getClass();
        this.a = file;
        this.b = siaVar;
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
        r7 = r1.n0(r8);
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
    /* JADX WARN: Type inference failed for: r1v11, types: [fh4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(fh4 fh4Var, xy2 xy2Var) {
        eh4 eh4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (xy2Var instanceof eh4) {
            eh4Var = (eh4) xy2Var;
            int i = eh4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                eh4Var.e = i - TLObject.FLAG_31;
                Object obj = eh4Var.c;
                r1 = eh4Var.e;
                sz2 sz2Var = sz2.a;
                if (r1 != 0) {
                    wzh.b(obj);
                    if (fh4Var.c.get()) {
                        rfe.b("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(fh4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = fh4Var.a;
                        sia siaVar = fh4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        sia siaVar2 = fh4Var.b;
                        eh4Var.a = fh4Var;
                        eh4Var.b = fileInputStream2;
                        eh4Var.e = 1;
                        Object n0 = siaVar2.n0(fileInputStream2);
                        if (n0 != sz2Var) {
                            fileInputStream = fileInputStream2;
                            obj = n0;
                        }
                        return sz2Var;
                    } catch (Throwable th2) {
                        r1 = fh4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) eh4Var.a;
                    try {
                        wzh.b(obj);
                        i0h.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = eh4Var.b;
                r1 = (fh4) eh4Var.a;
                try {
                    wzh.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                i0h.a(fileInputStream, null);
                return obj;
            }
        }
        eh4Var = new eh4(fh4Var, xy2Var);
        Object obj2 = eh4Var.c;
        r1 = eh4Var.e;
        sz2 sz2Var2 = sz2.a;
        if (r1 != 0) {
        }
        i0h.a(fileInputStream, null);
        return obj2;
    }

    @Override // nl2
    public final void close() {
        this.c.set(true);
    }
}
