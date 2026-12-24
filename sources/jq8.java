// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jq8 extends FrameLayout {
    public hq8[] a;
    public q17[] b;
    public int c;
    public iq8 d;
    public Paint e;

    public final void a(int i, q17 q17Var) {
        this.b[i] = q17Var;
        hq8[] hq8VarArr = this.a;
        if (q17Var == null) {
            hq8VarArr[i].setVisibility(4);
            return;
        }
        a27 a27Var = q17Var.d;
        hq8 hq8Var = hq8VarArr[i];
        yg0 yg0Var = (yg0) hq8Var.b;
        yg0Var.r();
        if (a27Var == null || a27Var.I == null) {
            yg0Var.setImageDrawable(l8c.L4);
        } else {
            yg0Var.s(a27Var.J, a27Var.K, true);
            boolean z = a27Var.b;
            int i2 = a27Var.C;
            if (z) {
                StringBuilder k = xyb.k(i2, "vthumb://", ":");
                k.append(a27Var.I);
                yg0Var.p(k.toString(), null, l8c.L4);
            } else {
                StringBuilder k2 = xyb.k(i2, "thumb://", ":");
                k2.append(a27Var.I);
                yg0Var.p(k2.toString(), null, l8c.L4);
            }
        }
        ((TextView) hq8Var.c).setText(q17Var.c);
        ((TextView) hq8Var.d).setText(String.format("%d", Integer.valueOf(q17Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = cn.S1() ? ((cn.M(490.0f) - cn.M(12.0f)) - (cn.M(4.0f) * (this.c - 1))) / this.c : ((cn.q.x - cn.M(12.0f)) - (cn.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = cn.M(4.0f);
            layoutParams.leftMargin = (cn.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            hq8[] hq8VarArr = this.a;
            if (i2 >= hq8VarArr.length) {
                this.c = i;
                return;
            } else {
                hq8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(iq8 iq8Var) {
        this.d = iq8Var;
    }
}
