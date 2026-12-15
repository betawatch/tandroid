// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qh4 extends mg4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, rz2 rz2Var) {
        ph4 ph4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (rz2Var instanceof ph4) {
            ph4Var = (ph4) rz2Var;
            int i2 = ph4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ph4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = ph4Var.c;
                i = ph4Var.e;
                qjc qjcVar = qjc.a;
                if (i != 0) {
                    e9f.b(obj2);
                    if (this.c.get()) {
                        vrb.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        vha vhaVar = this.b;
                        xic xicVar = new xic(fileOutputStream3);
                        ph4Var.a = fileOutputStream3;
                        ph4Var.b = fileOutputStream3;
                        ph4Var.e = 1;
                        vhaVar.h(obj, xicVar);
                        m03 m03Var = m03.a;
                        if (qjcVar == m03Var) {
                            return m03Var;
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
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = ph4Var.b;
                    fileOutputStream = ph4Var.a;
                    try {
                        e9f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            m7e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                m7e.a(fileOutputStream, null);
                return qjcVar;
            }
        }
        ph4Var = new ph4(this, rz2Var);
        Object obj22 = ph4Var.c;
        i = ph4Var.e;
        qjc qjcVar2 = qjc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        m7e.a(fileOutputStream, null);
        return qjcVar2;
    }
}
