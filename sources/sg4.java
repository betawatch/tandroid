// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sg4 extends of4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, xy2 xy2Var) {
        rg4 rg4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (xy2Var instanceof rg4) {
            rg4Var = (rg4) xy2Var;
            int i2 = rg4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rg4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = rg4Var.c;
                i = rg4Var.e;
                vgc vgcVar = vgc.a;
                if (i != 0) {
                    e6f.b(obj2);
                    if (this.c.get()) {
                        xob.c("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        mfa mfaVar = this.b;
                        egc egcVar = new egc(fileOutputStream3);
                        rg4Var.a = fileOutputStream3;
                        rg4Var.b = fileOutputStream3;
                        rg4Var.e = 1;
                        mfaVar.m(obj, egcVar);
                        sz2 sz2Var = sz2.a;
                        if (vgcVar == sz2Var) {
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
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = rg4Var.b;
                    fileOutputStream = rg4Var.a;
                    try {
                        e6f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            o4e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                o4e.a(fileOutputStream, null);
                return vgcVar;
            }
        }
        rg4Var = new rg4(this, xy2Var);
        Object obj22 = rg4Var.c;
        i = rg4Var.e;
        vgc vgcVar2 = vgc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        o4e.a(fileOutputStream, null);
        return vgcVar2;
    }
}
