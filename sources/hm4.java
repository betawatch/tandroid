// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hm4 extends cl4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, w13 w13Var) {
        gm4 gm4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (w13Var instanceof gm4) {
            gm4Var = (gm4) w13Var;
            int i2 = gm4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gm4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = gm4Var.c;
                i = gm4Var.e;
                etc etcVar = etc.a;
                if (i != 0) {
                    blf.b(obj2);
                    if (this.c.get()) {
                        qac.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        jqa jqaVar = this.b;
                        lsc lscVar = new lsc(fileOutputStream3);
                        gm4Var.a = fileOutputStream3;
                        gm4Var.b = fileOutputStream3;
                        gm4Var.e = 1;
                        jqaVar.e(obj, lscVar);
                        r23 r23Var = r23.a;
                        if (etcVar == r23Var) {
                            return r23Var;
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
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = gm4Var.b;
                    fileOutputStream = gm4Var.a;
                    try {
                        blf.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            hke.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                hke.a(fileOutputStream, null);
                return etcVar;
            }
        }
        gm4Var = new gm4(this, w13Var);
        Object obj22 = gm4Var.c;
        i = gm4Var.e;
        etc etcVar2 = etc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        hke.a(fileOutputStream, null);
        return etcVar2;
    }
}
