// default package

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qg3 implements lef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg3 b;

    public /* synthetic */ qg3(xg3 xg3Var, byte b) {
        this.a = b;
        this.b = xg3Var;
    }

    @Override // lef
    public final void run() {
        byte b = this.a;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                qm4 qm4Var = xg3Var.k;
                yk9 yk9Var = xg3Var.v;
                String str = lbf.a;
                boolean z = yk9Var.j == 0;
                ype[] ypeVarArr = yk9Var.i;
                long j = z ? -9223372036854775807L : ypeVarArr[0].b;
                ConcurrentLinkedQueue concurrentLinkedQueue = qm4Var.k;
                qm4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    qm4Var.u.I(((ype) concurrentLinkedQueue.remove()).a);
                }
                if (yk9Var.j != 0) {
                    ype ypeVar = ypeVarArr[0];
                    yk9Var.c.l1(ypeVar.a, ypeVar.b);
                    if (yk9Var.j > 1) {
                        ype ypeVar2 = ypeVarArr[1];
                        yk9Var.c.l1(ypeVar2.a, ypeVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xg3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = xg3Var.e;
                g55 g55Var = xg3Var.c;
                boolean z2 = xg3Var.d;
                ArrayList arrayList = xg3Var.l;
                try {
                    try {
                        xg3Var.f.d();
                        yk9 yk9Var2 = xg3Var.v;
                        if (yk9Var2 != null) {
                            yk9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((m55) arrayList.get(i2)).release();
                        }
                        xg3Var.k.release();
                    } catch (Exception e) {
                        tgg.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            g55Var.s(eGLDisplay);
                            return;
                        } catch (p55 e2) {
                            tgg.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            g55Var.s(eGLDisplay);
                        } catch (p55 e3) {
                            tgg.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = xg3.z;
                xg3Var.c();
                return;
        }
    }
}
