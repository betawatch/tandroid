// default package

import android.graphics.Canvas;
import android.text.Layout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class swb extends vwb {
    public final ghb p0;

    public swb(ghb ghbVar, s83 s83Var) {
        this.p0 = ghbVar;
        this.g0 = s83Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = gyb.u0(gyb.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override // vwb
    public final void h(int i, nl2 nl2Var, boolean z) {
        nl2Var.d = this.p0.getStaticTextLayout();
        nl2Var.b = 0.0f;
        nl2Var.c = 0.0f;
        nl2Var.a = 0;
    }

    @Override // vwb
    public final int j(int i, int i2, int i3, int i4, qwb qwbVar, boolean z) {
        rwb rwbVar = (rwb) qwbVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = rwbVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        nl2 nl2Var = this.a0;
        Layout layout = (Layout) nl2Var.d;
        if (layout != null) {
            int i5 = (int) (i - nl2Var.c);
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
                    return nl2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
        return -1;
    }

    @Override // vwb
    public final int l() {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        return staticTextLayout.getLineBottom(0) - staticTextLayout.getLineTop(0);
    }
}
