// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ne4 extends id4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, jw2 jw2Var) {
        me4 me4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (jw2Var instanceof me4) {
            me4Var = (me4) jw2Var;
            int i2 = me4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                me4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = me4Var.c;
                i = me4Var.e;
                egf egfVar = egf.a;
                if (i != 0) {
                    d8i.b(obj2);
                    if (this.c.get()) {
                        fce.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        y7a y7aVar = this.b;
                        mff mffVar = new mff(fileOutputStream3);
                        me4Var.a = fileOutputStream3;
                        me4Var.b = fileOutputStream3;
                        me4Var.e = 1;
                        y7aVar.g(obj, mffVar);
                        dx2 dx2Var = dx2.a;
                        if (egfVar == dx2Var) {
                            return dx2Var;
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
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = me4Var.b;
                    fileOutputStream = me4Var.a;
                    try {
                        d8i.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            vmh.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                vmh.a(fileOutputStream, null);
                return egfVar;
            }
        }
        me4Var = new me4(this, jw2Var);
        Object obj22 = me4Var.c;
        i = me4Var.e;
        egf egfVar2 = egf.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        vmh.a(fileOutputStream, null);
        return egfVar2;
    }
}
