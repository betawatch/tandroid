// default package

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class ef4 implements il2 {
    public final File a;
    public final fea b;
    public final AtomicBoolean c;

    public ef4(File file, fea feaVar) {
        feaVar.getClass();
        this.a = file;
        this.b = feaVar;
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
    /* JADX WARN: Type inference failed for: r1v11, types: [ef4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ef4 ef4Var, xy2 xy2Var) {
        df4 df4Var;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (xy2Var instanceof df4) {
            df4Var = (df4) xy2Var;
            int i = df4Var.e;
            if ((i & TLObject.FLAG_31) != 0) {
                df4Var.e = i - TLObject.FLAG_31;
                Object obj = df4Var.c;
                r1 = df4Var.e;
                sz2 sz2Var = sz2.a;
                if (r1 != 0) {
                    k4f.b(obj);
                    if (ef4Var.c.get()) {
                        knb.g("This scope has already been closed.");
                        return null;
                    }
                    try {
                        fileInputStream2 = new FileInputStream(ef4Var.a);
                    } catch (FileNotFoundException unused) {
                        File file = ef4Var.a;
                        fea feaVar = ef4Var.b;
                        if (!file.exists()) {
                        }
                    }
                    try {
                        fea feaVar2 = ef4Var.b;
                        df4Var.a = ef4Var;
                        df4Var.b = fileInputStream2;
                        df4Var.e = 1;
                        Object q = feaVar2.q(fileInputStream2);
                        if (q != sz2Var) {
                            fileInputStream = fileInputStream2;
                            obj = q;
                        }
                        return sz2Var;
                    } catch (Throwable th2) {
                        r1 = ef4Var;
                        fileInputStream = fileInputStream2;
                        th = th2;
                        throw th;
                    }
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable = (Closeable) df4Var.a;
                    try {
                        k4f.b(obj);
                        z2e.a(closeable, null);
                        return obj;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream = df4Var.b;
                r1 = (ef4) df4Var.a;
                try {
                    k4f.b(obj);
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } finally {
                    }
                }
                z2e.a(fileInputStream, null);
                return obj;
            }
        }
        df4Var = new df4(ef4Var, xy2Var);
        Object obj2 = df4Var.c;
        r1 = df4Var.e;
        sz2 sz2Var2 = sz2.a;
        if (r1 != 0) {
        }
        z2e.a(fileInputStream, null);
        return obj2;
    }

    @Override // il2
    public final void close() {
        this.c.set(true);
    }
}
