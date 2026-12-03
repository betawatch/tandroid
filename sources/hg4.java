// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hg4 extends df4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, xy2 xy2Var) {
        gg4 gg4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (xy2Var instanceof gg4) {
            gg4Var = (gg4) xy2Var;
            int i2 = gg4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gg4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = gg4Var.c;
                i = gg4Var.e;
                ffc ffcVar = ffc.a;
                if (i != 0) {
                    j4f.b(obj2);
                    if (this.c.get()) {
                        jnb.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        eea eeaVar = this.b;
                        oec oecVar = new oec(fileOutputStream3);
                        gg4Var.a = fileOutputStream3;
                        gg4Var.b = fileOutputStream3;
                        gg4Var.e = 1;
                        eeaVar.m(obj, oecVar);
                        sz2 sz2Var = sz2.a;
                        if (ffcVar == sz2Var) {
                            return sz2Var;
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
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = gg4Var.b;
                    fileOutputStream = gg4Var.a;
                    try {
                        j4f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            y2e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                y2e.a(fileOutputStream, null);
                return ffcVar;
            }
        }
        gg4Var = new gg4(this, xy2Var);
        Object obj22 = gg4Var.c;
        i = gg4Var.e;
        ffc ffcVar2 = ffc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        y2e.a(fileOutputStream, null);
        return ffcVar2;
    }
}
