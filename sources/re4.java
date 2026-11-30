// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class re4 extends nd4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, lx2 lx2Var) {
        qe4 qe4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (lx2Var instanceof qe4) {
            qe4Var = (qe4) lx2Var;
            int i2 = qe4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qe4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = qe4Var.c;
                i = qe4Var.e;
                edc edcVar = edc.a;
                if (i != 0) {
                    e2f.b(obj2);
                    if (this.c.get()) {
                        llb.g("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        lca lcaVar = this.b;
                        ncc nccVar = new ncc(fileOutputStream3);
                        qe4Var.a = fileOutputStream3;
                        qe4Var.b = fileOutputStream3;
                        qe4Var.e = 1;
                        lcaVar.n(obj, nccVar);
                        gy2 gy2Var = gy2.a;
                        if (edcVar == gy2Var) {
                            return gy2Var;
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
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = qe4Var.b;
                    fileOutputStream = qe4Var.a;
                    try {
                        e2f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            q0e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                q0e.a(fileOutputStream, null);
                return edcVar;
            }
        }
        qe4Var = new qe4(this, lx2Var);
        Object obj22 = qe4Var.c;
        i = qe4Var.e;
        edc edcVar2 = edc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        q0e.a(fileOutputStream, null);
        return edcVar2;
    }
}
