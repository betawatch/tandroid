// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nj8 extends FrameLayout {
    public lj8[] a;
    public rv6[] b;
    public int c;
    public mj8 d;
    public Paint e;

    public final void a(int i, rv6 rv6Var) {
        this.b[i] = rv6Var;
        lj8[] lj8VarArr = this.a;
        if (rv6Var == null) {
            lj8VarArr[i].setVisibility(4);
            return;
        }
        bw6 bw6Var = rv6Var.d;
        lj8 lj8Var = lj8VarArr[i];
        cg0 cg0Var = (cg0) lj8Var.b;
        cg0Var.r();
        if (bw6Var == null || bw6Var.I == null) {
            cg0Var.setImageDrawable(yle.L4);
        } else {
            cg0Var.s(bw6Var.J, bw6Var.K, true);
            boolean z = bw6Var.b;
            int i2 = bw6Var.C;
            if (z) {
                StringBuilder m = mob.m(i2, "vthumb://", ":");
                m.append(bw6Var.I);
                cg0Var.p(m.toString(), null, yle.L4);
            } else {
                StringBuilder m2 = mob.m(i2, "thumb://", ":");
                m2.append(bw6Var.I);
                cg0Var.p(m2.toString(), null, yle.L4);
            }
        }
        ((TextView) lj8Var.c).setText(rv6Var.c);
        ((TextView) lj8Var.d).setText(String.format("%d", Integer.valueOf(rv6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = nm.S1() ? ((nm.M(490.0f) - nm.M(12.0f)) - (nm.M(4.0f) * (this.c - 1))) / this.c : ((nm.q.x - nm.M(12.0f)) - (nm.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = nm.M(4.0f);
            layoutParams.leftMargin = (nm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            lj8[] lj8VarArr = this.a;
            if (i2 >= lj8VarArr.length) {
                this.c = i;
                return;
            } else {
                lj8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(mj8 mj8Var) {
        this.d = mj8Var;
    }
}
