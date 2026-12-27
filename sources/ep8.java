// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ep8 extends FrameLayout {
    public cp8[] a;
    public v07[] b;
    public int c;
    public dp8 d;
    public Paint e;

    public final void a(int i, v07 v07Var) {
        this.b[i] = v07Var;
        cp8[] cp8VarArr = this.a;
        if (v07Var == null) {
            cp8VarArr[i].setVisibility(4);
            return;
        }
        f17 f17Var = v07Var.d;
        cp8 cp8Var = cp8VarArr[i];
        vg0 vg0Var = (vg0) cp8Var.b;
        vg0Var.r();
        if (f17Var == null || f17Var.I == null) {
            vg0Var.setImageDrawable(fqd.L4);
        } else {
            vg0Var.s(f17Var.J, f17Var.K, true);
            boolean z = f17Var.b;
            int i2 = f17Var.C;
            if (z) {
                StringBuilder l = uwb.l(i2, "vthumb://", ":");
                l.append(f17Var.I);
                vg0Var.p(l.toString(), null, fqd.L4);
            } else {
                StringBuilder l2 = uwb.l(i2, "thumb://", ":");
                l2.append(f17Var.I);
                vg0Var.p(l2.toString(), null, fqd.L4);
            }
        }
        ((TextView) cp8Var.c).setText(v07Var.c);
        ((TextView) cp8Var.d).setText(String.format("%d", Integer.valueOf(v07Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = an.S1() ? ((an.M(490.0f) - an.M(12.0f)) - (an.M(4.0f) * (this.c - 1))) / this.c : ((an.q.x - an.M(12.0f)) - (an.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = an.M(4.0f);
            layoutParams.leftMargin = (an.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            cp8[] cp8VarArr = this.a;
            if (i2 >= cp8VarArr.length) {
                this.c = i;
                return;
            } else {
                cp8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(dp8 dp8Var) {
        this.d = dp8Var;
    }
}
