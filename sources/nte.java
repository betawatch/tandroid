// default package

import android.graphics.Canvas;
import android.text.Layout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class nte extends qte {
    public final o4b p0;

    public nte(o4b o4bVar, e53 e53Var) {
        this.p0 = o4bVar;
        this.g0 = e53Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = eve.u0(eve.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override // qte
    public final void h(int i, oi2 oi2Var, boolean z) {
        oi2Var.d = this.p0.getStaticTextLayout();
        oi2Var.b = 0.0f;
        oi2Var.c = 0.0f;
        oi2Var.a = 0;
    }

    @Override // qte
    public final int j(int i, int i2, int i3, int i4, lte lteVar, boolean z) {
        mte mteVar = (mte) lteVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = mteVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        oi2 oi2Var = this.a0;
        Layout layout = (Layout) oi2Var.d;
        if (layout != null) {
            int i5 = (int) (i - oi2Var.c);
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
                    return oi2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
        return -1;
    }

    @Override // qte
    public final int l() {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        return staticTextLayout.getLineBottom(0) - staticTextLayout.getLineTop(0);
    }
}
