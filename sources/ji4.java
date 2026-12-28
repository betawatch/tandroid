// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ji4 extends eh4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, vy2 vy2Var) {
        ii4 ii4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (vy2Var instanceof ii4) {
            ii4Var = (ii4) vy2Var;
            int i2 = ii4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ii4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = ii4Var.c;
                i = ii4Var.e;
                j4f j4fVar = j4f.a;
                if (i != 0) {
                    gwh.b(obj2);
                    if (this.c.get()) {
                        vce.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        yga ygaVar = this.b;
                        q3f q3fVar = new q3f(fileOutputStream3);
                        ii4Var.a = fileOutputStream3;
                        ii4Var.b = fileOutputStream3;
                        ii4Var.e = 1;
                        ygaVar.h(obj, q3fVar);
                        qz2 qz2Var = qz2.a;
                        if (j4fVar == qz2Var) {
                            return qz2Var;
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
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = ii4Var.b;
                    fileOutputStream = ii4Var.a;
                    try {
                        gwh.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            u1h.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                u1h.a(fileOutputStream, null);
                return j4fVar;
            }
        }
        ii4Var = new ii4(this, vy2Var);
        Object obj22 = ii4Var.c;
        i = ii4Var.e;
        j4f j4fVar2 = j4f.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        u1h.a(fileOutputStream, null);
        return j4fVar2;
    }
}
