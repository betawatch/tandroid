// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fl4 extends ak4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, w03 w03Var) {
        el4 el4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (w03Var instanceof el4) {
            el4Var = (el4) w03Var;
            int i2 = el4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                el4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = el4Var.c;
                i = el4Var.e;
                fsc fscVar = fsc.a;
                if (i != 0) {
                    wjf.b(obj2);
                    if (this.c.get()) {
                        wzb.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        spa spaVar = this.b;
                        mrc mrcVar = new mrc(fileOutputStream3);
                        el4Var.a = fileOutputStream3;
                        el4Var.b = fileOutputStream3;
                        el4Var.e = 1;
                        spaVar.e(obj, mrcVar);
                        r13 r13Var = r13.a;
                        if (fscVar == r13Var) {
                            return r13Var;
                        }
                        fileOutputStream2 = fileOutputStream3;
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream3;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = el4Var.b;
                    fileOutputStream = el4Var.a;
                    try {
                        wjf.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            iie.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                iie.a(fileOutputStream, null);
                return fscVar;
            }
        }
        el4Var = new el4(this, w03Var);
        Object obj22 = el4Var.c;
        i = el4Var.e;
        fsc fscVar2 = fsc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        iie.a(fileOutputStream, null);
        return fscVar2;
    }
}
