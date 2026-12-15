// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class di8 extends FrameLayout {
    public bi8[] a;
    public ju6[] b;
    public int c;
    public ci8 d;
    public Paint e;

    public final void a(int i, ju6 ju6Var) {
        this.b[i] = ju6Var;
        bi8[] bi8VarArr = this.a;
        if (ju6Var == null) {
            bi8VarArr[i].setVisibility(4);
            return;
        }
        uu6 uu6Var = ju6Var.d;
        bi8 bi8Var = bi8VarArr[i];
        mf0 mf0Var = (mf0) bi8Var.b;
        mf0Var.r();
        if (uu6Var == null || uu6Var.I == null) {
            mf0Var.setImageDrawable(eyb.L4);
        } else {
            mf0Var.s(uu6Var.J, uu6Var.K, true);
            boolean z = uu6Var.b;
            int i2 = uu6Var.C;
            if (z) {
                StringBuilder l = qs9.l(i2, "vthumb://", ":");
                l.append(uu6Var.I);
                mf0Var.p(l.toString(), null, eyb.L4);
            } else {
                StringBuilder l2 = qs9.l(i2, "thumb://", ":");
                l2.append(uu6Var.I);
                mf0Var.p(l2.toString(), null, eyb.L4);
            }
        }
        ((TextView) bi8Var.c).setText(ju6Var.c);
        ((TextView) bi8Var.d).setText(String.format("%d", Integer.valueOf(ju6Var.e.size())));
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            bi8[] bi8VarArr = this.a;
            if (i2 >= bi8VarArr.length) {
                this.c = i;
                return;
            } else {
                bi8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(ci8 ci8Var) {
        this.d = ci8Var;
    }
}
