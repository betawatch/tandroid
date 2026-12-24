// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nh4 extends jg4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, oz2 oz2Var) {
        mh4 mh4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (oz2Var instanceof mh4) {
            mh4Var = (mh4) oz2Var;
            int i2 = mh4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mh4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = mh4Var.c;
                i = mh4Var.e;
                emc emcVar = emc.a;
                if (i != 0) {
                    jcf.b(obj2);
                    if (this.c.get()) {
                        cub.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        rja rjaVar = this.b;
                        llc llcVar = new llc(fileOutputStream3);
                        mh4Var.a = fileOutputStream3;
                        mh4Var.b = fileOutputStream3;
                        mh4Var.e = 1;
                        rjaVar.h(obj, llcVar);
                        j03 j03Var = j03.a;
                        if (emcVar == j03Var) {
                            return j03Var;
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
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = mh4Var.b;
                    fileOutputStream = mh4Var.a;
                    try {
                        jcf.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            nae.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                nae.a(fileOutputStream, null);
                return emcVar;
            }
        }
        mh4Var = new mh4(this, oz2Var);
        Object obj22 = mh4Var.c;
        i = mh4Var.e;
        emc emcVar2 = emc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        nae.a(fileOutputStream, null);
        return emcVar2;
    }
}
