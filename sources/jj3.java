// default package

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jj3 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj3 b;

    public /* synthetic */ jj3(qj3 qj3Var, byte b) {
        this.a = b;
        this.b = qj3Var;
    }

    @Override // pie
    public final void run() {
        byte b = this.a;
        qj3 qj3Var = this.b;
        switch (b) {
            case 0:
                iq4 iq4Var = qj3Var.k;
                lr9 lr9Var = qj3Var.v;
                String str = ufe.a;
                boolean z = lr9Var.j == 0;
                iud[] iudVarArr = lr9Var.i;
                long j = z ? -9223372036854775807L : iudVarArr[0].b;
                ConcurrentLinkedQueue concurrentLinkedQueue = iq4Var.k;
                iq4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    iq4Var.u.M(((iud) concurrentLinkedQueue.remove()).a);
                }
                if (lr9Var.j != 0) {
                    iud iudVar = iudVarArr[0];
                    lr9Var.c.G0(iudVar.a, iudVar.b);
                    if (lr9Var.j > 1) {
                        iud iudVar2 = iudVarArr[1];
                        lr9Var.c.G0(iudVar2.a, iudVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qj3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = qj3Var.e;
                g95 g95Var = qj3Var.c;
                boolean z2 = qj3Var.d;
                ArrayList arrayList = qj3Var.l;
                try {
                    try {
                        qj3Var.f.c();
                        lr9 lr9Var2 = qj3Var.v;
                        if (lr9Var2 != null) {
                            lr9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((m95) arrayList.get(i2)).release();
                        }
                        qj3Var.k.release();
                    } catch (Exception e) {
                        flf.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            g95Var.H(eGLDisplay);
                            return;
                        } catch (p95 e2) {
                            flf.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            g95Var.H(eGLDisplay);
                        } catch (p95 e3) {
                            flf.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = qj3.z;
                qj3Var.c();
                return;
        }
    }
}
