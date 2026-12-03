// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ig4 extends ef4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, xy2 xy2Var) {
        hg4 hg4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (xy2Var instanceof hg4) {
            hg4Var = (hg4) xy2Var;
            int i2 = hg4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hg4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = hg4Var.c;
                i = hg4Var.e;
                gfc gfcVar = gfc.a;
                if (i != 0) {
                    k4f.b(obj2);
                    if (this.c.get()) {
                        knb.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        fea feaVar = this.b;
                        pec pecVar = new pec(fileOutputStream3);
                        hg4Var.a = fileOutputStream3;
                        hg4Var.b = fileOutputStream3;
                        hg4Var.e = 1;
                        feaVar.m(obj, pecVar);
                        sz2 sz2Var = sz2.a;
                        if (gfcVar == sz2Var) {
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
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = hg4Var.b;
                    fileOutputStream = hg4Var.a;
                    try {
                        k4f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            z2e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                z2e.a(fileOutputStream, null);
                return gfcVar;
            }
        }
        hg4Var = new hg4(this, xy2Var);
        Object obj22 = hg4Var.c;
        i = hg4Var.e;
        gfc gfcVar2 = gfc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        z2e.a(fileOutputStream, null);
        return gfcVar2;
    }
}
