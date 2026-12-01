// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class mf4 extends ie4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, ey2 ey2Var) {
        lf4 lf4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (ey2Var instanceof lf4) {
            lf4Var = (lf4) ey2Var;
            int i2 = lf4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lf4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = lf4Var.c;
                i = lf4Var.e;
                lec lecVar = lec.a;
                if (i != 0) {
                    m3f.b(obj2);
                    if (this.c.get()) {
                        rmb.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        qda qdaVar = this.b;
                        udc udcVar = new udc(fileOutputStream3);
                        lf4Var.a = fileOutputStream3;
                        lf4Var.b = fileOutputStream3;
                        lf4Var.e = 1;
                        qdaVar.k(obj, udcVar);
                        zy2 zy2Var = zy2.a;
                        if (lecVar == zy2Var) {
                            return zy2Var;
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
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = lf4Var.b;
                    fileOutputStream = lf4Var.a;
                    try {
                        m3f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            z1e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                z1e.a(fileOutputStream, null);
                return lecVar;
            }
        }
        lf4Var = new lf4(this, ey2Var);
        Object obj22 = lf4Var.c;
        i = lf4Var.e;
        lec lecVar2 = lec.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        z1e.a(fileOutputStream, null);
        return lecVar2;
    }
}
