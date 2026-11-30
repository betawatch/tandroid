// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class le4 extends hd4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, jx2 jx2Var) {
        ke4 ke4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (jx2Var instanceof ke4) {
            ke4Var = (ke4) jx2Var;
            int i2 = ke4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ke4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = ke4Var.c;
                i = ke4Var.e;
                xbc xbcVar = xbc.a;
                if (i != 0) {
                    k0f.b(obj2);
                    if (this.c.get()) {
                        wtb.i("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        fba fbaVar = this.b;
                        gbc gbcVar = new gbc(fileOutputStream3);
                        ke4Var.a = fileOutputStream3;
                        ke4Var.b = fileOutputStream3;
                        ke4Var.e = 1;
                        fbaVar.n(obj, gbcVar);
                        ey2 ey2Var = ey2.a;
                        if (xbcVar == ey2Var) {
                            return ey2Var;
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
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = ke4Var.b;
                    fileOutputStream = ke4Var.a;
                    try {
                        k0f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            ryd.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                ryd.a(fileOutputStream, null);
                return xbcVar;
            }
        }
        ke4Var = new ke4(this, jx2Var);
        Object obj22 = ke4Var.c;
        i = ke4Var.e;
        xbc xbcVar2 = xbc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        ryd.a(fileOutputStream, null);
        return xbcVar2;
    }
}
