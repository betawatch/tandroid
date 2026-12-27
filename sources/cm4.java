// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cm4 extends xk4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, q13 q13Var) {
        bm4 bm4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (q13Var instanceof bm4) {
            bm4Var = (bm4) q13Var;
            int i2 = bm4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bm4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = bm4Var.c;
                i = bm4Var.e;
                rde rdeVar = rde.a;
                if (i != 0) {
                    q5h.b(obj2);
                    if (this.c.get()) {
                        dld.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        bra braVar = this.b;
                        yce yceVar = new yce(fileOutputStream3);
                        bm4Var.a = fileOutputStream3;
                        bm4Var.b = fileOutputStream3;
                        bm4Var.e = 1;
                        braVar.f(obj, yceVar);
                        l23 l23Var = l23.a;
                        if (rdeVar == l23Var) {
                            return l23Var;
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
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = bm4Var.b;
                    fileOutputStream = bm4Var.a;
                    try {
                        q5h.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            w4g.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                w4g.a(fileOutputStream, null);
                return rdeVar;
            }
        }
        bm4Var = new bm4(this, q13Var);
        Object obj22 = bm4Var.c;
        i = bm4Var.e;
        rde rdeVar2 = rde.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        w4g.a(fileOutputStream, null);
        return rdeVar2;
    }
}
