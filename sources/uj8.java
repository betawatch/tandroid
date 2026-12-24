// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uj8 extends FrameLayout {
    public sj8[] a;
    public mv6[] b;
    public int c;
    public tj8 d;
    public Paint e;

    public final void a(int i, mv6 mv6Var) {
        this.b[i] = mv6Var;
        sj8[] sj8VarArr = this.a;
        if (mv6Var == null) {
            sj8VarArr[i].setVisibility(4);
            return;
        }
        xv6 xv6Var = mv6Var.d;
        sj8 sj8Var = sj8VarArr[i];
        mf0 mf0Var = (mf0) sj8Var.b;
        mf0Var.r();
        if (xv6Var == null || xv6Var.I == null) {
            mf0Var.setImageDrawable(p0c.L4);
        } else {
            mf0Var.s(xv6Var.J, xv6Var.K, true);
            boolean z = xv6Var.b;
            int i2 = xv6Var.C;
            if (z) {
                StringBuilder m = nu9.m(i2, "vthumb://", ":");
                m.append(xv6Var.I);
                mf0Var.p(m.toString(), null, p0c.L4);
            } else {
                StringBuilder m2 = nu9.m(i2, "thumb://", ":");
                m2.append(xv6Var.I);
                mf0Var.p(m2.toString(), null, p0c.L4);
            }
        }
        ((TextView) sj8Var.c).setText(mv6Var.c);
        ((TextView) sj8Var.d).setText(String.format("%d", Integer.valueOf(mv6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = bm.S1() ? ((bm.M(490.0f) - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c : ((bm.q.x - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = bm.M(4.0f);
            layoutParams.leftMargin = (bm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            sj8[] sj8VarArr = this.a;
            if (i2 >= sj8VarArr.length) {
                this.c = i;
                return;
            } else {
                sj8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(tj8 tj8Var) {
        this.d = tj8Var;
    }
}
