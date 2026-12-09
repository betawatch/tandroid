// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ah4 extends wf4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, hz2 hz2Var) {
        zg4 zg4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (hz2Var instanceof zg4) {
            zg4Var = (zg4) hz2Var;
            int i2 = zg4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zg4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = zg4Var.c;
                i = zg4Var.e;
                whc whcVar = whc.a;
                if (i != 0) {
                    f7f.b(obj2);
                    if (this.c.get()) {
                        bqb.d("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        sga sgaVar = this.b;
                        fhc fhcVar = new fhc(fileOutputStream3);
                        zg4Var.a = fileOutputStream3;
                        zg4Var.b = fileOutputStream3;
                        zg4Var.e = 1;
                        sgaVar.n(obj, fhcVar);
                        c03 c03Var = c03.a;
                        if (whcVar == c03Var) {
                            return c03Var;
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
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = zg4Var.b;
                    fileOutputStream = zg4Var.a;
                    try {
                        f7f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            m5e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                m5e.a(fileOutputStream, null);
                return whcVar;
            }
        }
        zg4Var = new zg4(this, hz2Var);
        Object obj22 = zg4Var.c;
        i = zg4Var.e;
        whc whcVar2 = whc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        m5e.a(fileOutputStream, null);
        return whcVar2;
    }
}
