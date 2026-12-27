// default package

import android.graphics.Canvas;
import android.text.Layout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class qod extends tod {
    public final qpb p0;

    public qod(qpb qpbVar, ta3 ta3Var) {
        this.p0 = qpbVar;
        this.g0 = ta3Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = fqd.u0(fqd.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override // tod
    public final void h(int i, kn2 kn2Var, boolean z) {
        kn2Var.d = this.p0.getStaticTextLayout();
        kn2Var.b = 0.0f;
        kn2Var.c = 0.0f;
        kn2Var.a = 0;
    }

    @Override // tod
    public final int j(int i, int i2, int i3, int i4, ood oodVar, boolean z) {
        pod podVar = (pod) oodVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = podVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        kn2 kn2Var = this.a0;
        Layout layout = (Layout) kn2Var.d;
        if (layout != null) {
            int i5 = (int) (i - kn2Var.c);
            int i6 = 0;
            while (true) {
                if (i6 >= layout.getLineCount()) {
                    i6 = -1;
                    break;
                }
                if (i2 > layout.getLineTop(i6) + i4 && i2 < layout.getLineBottom(i6) + i4) {
                    break;
                }
                i6++;
            }
            if (i6 >= 0) {
                try {
                    return kn2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
        return -1;
    }

    @Override // tod
    public final int l() {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        return staticTextLayout.getLineBottom(0) - staticTextLayout.getLineTop(0);
    }
}
