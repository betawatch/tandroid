// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jp8 extends FrameLayout {
    public hp8[] a;
    public b17[] b;
    public int c;
    public ip8 d;
    public Paint e;

    public final void a(int i, b17 b17Var) {
        this.b[i] = b17Var;
        hp8[] hp8VarArr = this.a;
        if (b17Var == null) {
            hp8VarArr[i].setVisibility(4);
            return;
        }
        l17 l17Var = b17Var.d;
        hp8 hp8Var = hp8VarArr[i];
        yg0 yg0Var = (yg0) hp8Var.b;
        yg0Var.r();
        if (l17Var == null || l17Var.I == null) {
            yg0Var.setImageDrawable(d7c.L4);
        } else {
            yg0Var.s(l17Var.J, l17Var.K, true);
            boolean z = l17Var.b;
            int i2 = l17Var.C;
            if (z) {
                StringBuilder l = bxb.l(i2, "vthumb://", ":");
                l.append(l17Var.I);
                yg0Var.p(l.toString(), null, d7c.L4);
            } else {
                StringBuilder l2 = bxb.l(i2, "thumb://", ":");
                l2.append(l17Var.I);
                yg0Var.p(l2.toString(), null, d7c.L4);
            }
        }
        ((TextView) hp8Var.c).setText(b17Var.c);
        ((TextView) hp8Var.d).setText(String.format("%d", Integer.valueOf(b17Var.e.size())));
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
            hp8[] hp8VarArr = this.a;
            if (i2 >= hp8VarArr.length) {
                this.c = i;
                return;
            } else {
                hp8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(ip8 ip8Var) {
        this.d = ip8Var;
    }
}
