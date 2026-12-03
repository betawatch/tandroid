// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jg4 extends ff4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, yy2 yy2Var) {
        ig4 ig4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (yy2Var instanceof ig4) {
            ig4Var = (ig4) yy2Var;
            int i2 = ig4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ig4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = ig4Var.c;
                i = ig4Var.e;
                gfc gfcVar = gfc.a;
                if (i != 0) {
                    j4f.b(obj2);
                    if (this.c.get()) {
                        knb.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        fea feaVar = this.b;
                        pec pecVar = new pec(fileOutputStream3);
                        ig4Var.a = fileOutputStream3;
                        ig4Var.b = fileOutputStream3;
                        ig4Var.e = 1;
                        feaVar.m(obj, pecVar);
                        tz2 tz2Var = tz2.a;
                        if (gfcVar == tz2Var) {
                            return tz2Var;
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
                    fileOutputStream2 = ig4Var.b;
                    fileOutputStream = ig4Var.a;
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
                return gfcVar;
            }
        }
        ig4Var = new ig4(this, yy2Var);
        Object obj22 = ig4Var.c;
        i = ig4Var.e;
        gfc gfcVar2 = gfc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        y2e.a(fileOutputStream, null);
        return gfcVar2;
    }
}
