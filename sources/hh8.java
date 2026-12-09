// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hh8 extends FrameLayout {
    public fh8[] a;
    public xt6[] b;
    public int c;
    public gh8 d;
    public Paint e;

    public final void a(int i, xt6 xt6Var) {
        this.b[i] = xt6Var;
        fh8[] fh8VarArr = this.a;
        if (xt6Var == null) {
            fh8VarArr[i].setVisibility(4);
            return;
        }
        hu6 hu6Var = xt6Var.d;
        fh8 fh8Var = fh8VarArr[i];
        lf0 lf0Var = fh8Var.a;
        lf0Var.r();
        if (hu6Var == null || hu6Var.I == null) {
            lf0Var.setImageDrawable(nwb.R4);
        } else {
            lf0Var.s(hu6Var.J, hu6Var.K, true);
            boolean z = hu6Var.b;
            int i2 = hu6Var.C;
            if (z) {
                StringBuilder m = op9.m(i2, "vthumb://", ":");
                m.append(hu6Var.I);
                lf0Var.p(m.toString(), null, nwb.R4);
            } else {
                StringBuilder m2 = op9.m(i2, "thumb://", ":");
                m2.append(hu6Var.I);
                lf0Var.p(m2.toString(), null, nwb.R4);
            }
        }
        fh8Var.b.setText(xt6Var.c);
        fh8Var.c.setText(String.format("%d", Integer.valueOf(xt6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = bm.R1() ? ((bm.M(490.0f) - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c : ((bm.q.x - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = bm.M(4.0f);
            layoutParams.leftMargin = (bm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, js8.B(4.0f, M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            fh8[] fh8VarArr = this.a;
            if (i2 >= fh8VarArr.length) {
                this.c = i;
                return;
            } else {
                fh8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(gh8 gh8Var) {
        this.d = gh8Var;
    }
}
