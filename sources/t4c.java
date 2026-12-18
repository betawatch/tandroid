// default package

import android.graphics.Canvas;
import android.text.Layout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class t4c extends w4c {
    public final yob p0;

    public t4c(yob yobVar, y93 y93Var) {
        this.p0 = yobVar;
        this.g0 = y93Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = j6c.u0(j6c.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override // w4c
    public final void h(int i, qm2 qm2Var, boolean z) {
        qm2Var.d = this.p0.getStaticTextLayout();
        qm2Var.b = 0.0f;
        qm2Var.c = 0.0f;
        qm2Var.a = 0;
    }

    @Override // w4c
    public final int j(int i, int i2, int i3, int i4, r4c r4cVar, boolean z) {
        s4c s4cVar = (s4c) r4cVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = s4cVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        qm2 qm2Var = this.a0;
        Layout layout = (Layout) qm2Var.d;
        if (layout != null) {
            int i5 = (int) (i - qm2Var.c);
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
                    return qm2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        return -1;
    }

    @Override // w4c
    public final int l() {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        return staticTextLayout.getLineBottom(0) - staticTextLayout.getLineTop(0);
    }
}
