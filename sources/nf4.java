// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nf4 extends je4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, ey2 ey2Var) {
        mf4 mf4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (ey2Var instanceof mf4) {
            mf4Var = (mf4) ey2Var;
            int i2 = mf4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mf4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = mf4Var.c;
                i = mf4Var.e;
                jec jecVar = jec.a;
                if (i != 0) {
                    l3f.b(obj2);
                    if (this.c.get()) {
                        qmb.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        pda pdaVar = this.b;
                        sdc sdcVar = new sdc(fileOutputStream3);
                        mf4Var.a = fileOutputStream3;
                        mf4Var.b = fileOutputStream3;
                        mf4Var.e = 1;
                        pdaVar.k(obj, sdcVar);
                        zy2 zy2Var = zy2.a;
                        if (jecVar == zy2Var) {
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
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = mf4Var.b;
                    fileOutputStream = mf4Var.a;
                    try {
                        l3f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            y1e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                y1e.a(fileOutputStream, null);
                return jecVar;
            }
        }
        mf4Var = new mf4(this, ey2Var);
        Object obj22 = mf4Var.c;
        i = mf4Var.e;
        jec jecVar2 = jec.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        y1e.a(fileOutputStream, null);
        return jecVar2;
    }
}
