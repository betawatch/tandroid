// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bm4 extends wk4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, p13 p13Var) {
        am4 am4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (p13Var instanceof am4) {
            am4Var = (am4) p13Var;
            int i2 = am4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                am4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = am4Var.c;
                i = am4Var.e;
                fce fceVar = fce.a;
                if (i != 0) {
                    c4h.b(obj2);
                    if (this.c.get()) {
                        ujd.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        cqa cqaVar = this.b;
                        mbe mbeVar = new mbe(fileOutputStream3);
                        am4Var.a = fileOutputStream3;
                        am4Var.b = fileOutputStream3;
                        am4Var.e = 1;
                        cqaVar.f(obj, mbeVar);
                        k23 k23Var = k23.a;
                        if (fceVar == k23Var) {
                            return k23Var;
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
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = am4Var.b;
                    fileOutputStream = am4Var.a;
                    try {
                        c4h.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            z3g.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                z3g.a(fileOutputStream, null);
                return fceVar;
            }
        }
        am4Var = new am4(this, p13Var);
        Object obj22 = am4Var.c;
        i = am4Var.e;
        fce fceVar2 = fce.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        z3g.a(fileOutputStream, null);
        return fceVar2;
    }
}
