// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nh4 extends jg4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, rz2 rz2Var) {
        mh4 mh4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (rz2Var instanceof mh4) {
            mh4Var = (mh4) rz2Var;
            int i2 = mh4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mh4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = mh4Var.c;
                i = mh4Var.e;
                fjc fjcVar = fjc.a;
                if (i != 0) {
                    q8f.b(obj2);
                    if (this.c.get()) {
                        irb.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        pha phaVar = this.b;
                        mic micVar = new mic(fileOutputStream3);
                        mh4Var.a = fileOutputStream3;
                        mh4Var.b = fileOutputStream3;
                        mh4Var.e = 1;
                        phaVar.h(obj, micVar);
                        m03 m03Var = m03.a;
                        if (fjcVar == m03Var) {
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
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = mh4Var.b;
                    fileOutputStream = mh4Var.a;
                    try {
                        q8f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            y6e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                y6e.a(fileOutputStream, null);
                return fjcVar;
            }
        }
        mh4Var = new mh4(this, rz2Var);
        Object obj22 = mh4Var.c;
        i = mh4Var.e;
        fjc fjcVar2 = fjc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        y6e.a(fileOutputStream, null);
        return fjcVar2;
    }
}
