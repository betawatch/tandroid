// default package

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg3 implements paf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg3 b;

    public /* synthetic */ pg3(wg3 wg3Var, byte b) {
        this.a = b;
        this.b = wg3Var;
    }

    @Override // paf
    public final void run() {
        byte b = this.a;
        wg3 wg3Var = this.b;
        switch (b) {
            case 0:
                pm4 pm4Var = wg3Var.k;
                gj9 gj9Var = wg3Var.v;
                String str = t7f.a;
                boolean z = gj9Var.j == 0;
                xme[] xmeVarArr = gj9Var.i;
                long j = z ? -9223372036854775807L : xmeVarArr[0].b;
                ConcurrentLinkedQueue concurrentLinkedQueue = pm4Var.k;
                pm4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    pm4Var.u.I(((xme) concurrentLinkedQueue.remove()).a);
                }
                if (gj9Var.j != 0) {
                    xme xmeVar = xmeVarArr[0];
                    gj9Var.c.i1(xmeVar.a, xmeVar.b);
                    if (gj9Var.j > 1) {
                        xme xmeVar2 = xmeVarArr[1];
                        gj9Var.c.i1(xmeVar2.a, xmeVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wg3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = wg3Var.e;
                f55 f55Var = wg3Var.c;
                boolean z2 = wg3Var.d;
                ArrayList arrayList = wg3Var.l;
                try {
                    try {
                        wg3Var.f.c();
                        gj9 gj9Var2 = wg3Var.v;
                        if (gj9Var2 != null) {
                            gj9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((l55) arrayList.get(i2)).release();
                        }
                        wg3Var.k.release();
                    } catch (Exception e) {
                        cdg.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            f55Var.s(eGLDisplay);
                            return;
                        } catch (o55 e2) {
                            cdg.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            f55Var.s(eGLDisplay);
                        } catch (o55 e3) {
                            cdg.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = wg3.z;
                wg3Var.c();
                return;
        }
    }
}
