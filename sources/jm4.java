// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jm4 extends el4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, y13 y13Var) {
        im4 im4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (y13Var instanceof im4) {
            im4Var = (im4) y13Var;
            int i2 = im4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                im4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = im4Var.c;
                i = im4Var.e;
                nuc nucVar = nuc.a;
                if (i != 0) {
                    jmf.b(obj2);
                    if (this.c.get()) {
                        w5c.h("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        jra jraVar = this.b;
                        utc utcVar = new utc(fileOutputStream3);
                        im4Var.a = fileOutputStream3;
                        im4Var.b = fileOutputStream3;
                        im4Var.e = 1;
                        jraVar.e(obj, utcVar);
                        t23 t23Var = t23.a;
                        if (nucVar == t23Var) {
                            return t23Var;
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
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = im4Var.b;
                    fileOutputStream = im4Var.a;
                    try {
                        jmf.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            yke.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                yke.a(fileOutputStream, null);
                return nucVar;
            }
        }
        im4Var = new im4(this, y13Var);
        Object obj22 = im4Var.c;
        i = im4Var.e;
        nuc nucVar2 = nuc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        yke.a(fileOutputStream, null);
        return nucVar2;
    }
}
