// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ki4 extends fh4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, xy2 xy2Var) {
        ji4 ji4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (xy2Var instanceof ji4) {
            ji4Var = (ji4) xy2Var;
            int i2 = ji4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ji4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = ji4Var.c;
                i = ji4Var.e;
                a8f a8fVar = a8f.a;
                if (i != 0) {
                    wzh.b(obj2);
                    if (this.c.get()) {
                        rfe.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        sia siaVar = this.b;
                        i7f i7fVar = new i7f(fileOutputStream3);
                        ji4Var.a = fileOutputStream3;
                        ji4Var.b = fileOutputStream3;
                        ji4Var.e = 1;
                        siaVar.h(obj, i7fVar);
                        sz2 sz2Var = sz2.a;
                        if (a8fVar == sz2Var) {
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
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = ji4Var.b;
                    fileOutputStream = ji4Var.a;
                    try {
                        wzh.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            i0h.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                i0h.a(fileOutputStream, null);
                return a8fVar;
            }
        }
        ji4Var = new ji4(this, xy2Var);
        Object obj22 = ji4Var.c;
        i = ji4Var.e;
        a8f a8fVar2 = a8f.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        i0h.a(fileOutputStream, null);
        return a8fVar2;
    }
}
