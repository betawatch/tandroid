// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class se4 extends od4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, gy2 gy2Var) {
        re4 re4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (gy2Var instanceof re4) {
            re4Var = (re4) gy2Var;
            int i2 = re4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                re4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = re4Var.c;
                i = re4Var.e;
                icc iccVar = icc.a;
                if (i != 0) {
                    w0f.b(obj2);
                    if (this.c.get()) {
                        okb.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        lba lbaVar = this.b;
                        rbc rbcVar = new rbc(fileOutputStream3);
                        re4Var.a = fileOutputStream3;
                        re4Var.b = fileOutputStream3;
                        re4Var.e = 1;
                        lbaVar.n(obj, rbcVar);
                        bz2 bz2Var = bz2.a;
                        if (iccVar == bz2Var) {
                            return bz2Var;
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
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = re4Var.b;
                    fileOutputStream = re4Var.a;
                    try {
                        w0f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            jzd.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                jzd.a(fileOutputStream, null);
                return iccVar;
            }
        }
        re4Var = new re4(this, gy2Var);
        Object obj22 = re4Var.c;
        i = re4Var.e;
        icc iccVar2 = icc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        jzd.a(fileOutputStream, null);
        return iccVar2;
    }
}
