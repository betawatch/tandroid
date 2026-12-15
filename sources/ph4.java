// default package

import java.io.FileOutputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ph4 extends lg4 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, rz2 rz2Var) {
        oh4 oh4Var;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (rz2Var instanceof oh4) {
            oh4Var = (oh4) rz2Var;
            int i2 = oh4Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                oh4Var.e = i2 - TLObject.FLAG_31;
                Object obj2 = oh4Var.c;
                i = oh4Var.e;
                mjc mjcVar = mjc.a;
                if (i != 0) {
                    a9f.b(obj2);
                    if (this.c.get()) {
                        prb.b("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        sha shaVar = this.b;
                        tic ticVar = new tic(fileOutputStream3);
                        oh4Var.a = fileOutputStream3;
                        oh4Var.b = fileOutputStream3;
                        oh4Var.e = 1;
                        shaVar.h(obj, ticVar);
                        m03 m03Var = m03.a;
                        if (mjcVar == m03Var) {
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
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = oh4Var.b;
                    fileOutputStream = oh4Var.a;
                    try {
                        a9f.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            i7e.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                i7e.a(fileOutputStream, null);
                return mjcVar;
            }
        }
        oh4Var = new oh4(this, rz2Var);
        Object obj22 = oh4Var.c;
        i = oh4Var.e;
        mjc mjcVar2 = mjc.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        i7e.a(fileOutputStream, null);
        return mjcVar2;
    }
}
