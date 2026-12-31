// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gg4 extends bf4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, ix2 ix2Var) {
        fg4 fg4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (ix2Var instanceof fg4) {
            fg4Var = (fg4) ix2Var;
            int i2 = fg4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fg4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = fg4Var.c;
                i = fg4Var.e;
                fgf fgfVar = fgf.a;
                if (i != 0) {
                    x7i.b(obj2);
                    if (this.c.get()) {
                        une.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        lca lcaVar = this.b;
                        nff nffVar = new nff(fileOutputStream3);
                        fg4Var.a = fileOutputStream3;
                        fg4Var.b = fileOutputStream3;
                        fg4Var.e = 1;
                        lcaVar.h(obj, nffVar);
                        dy2 dy2Var = dy2.a;
                        if (fgfVar == dy2Var) {
                            return dy2Var;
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
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = fg4Var.b;
                    fileOutputStream = fg4Var.a;
                    try {
                        x7i.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            xmh.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                xmh.a(fileOutputStream, null);
                return fgfVar;
            }
        }
        fg4Var = new fg4(this, ix2Var);
        Object obj22 = fg4Var.c;
        i = fg4Var.e;
        fgf fgfVar2 = fgf.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        xmh.a(fileOutputStream, null);
        return fgfVar2;
    }
}
