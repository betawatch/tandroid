// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fi8 extends FrameLayout {
    public di8[] a;
    public lu6[] b;
    public int c;
    public ei8 d;
    public Paint e;

    public final void a(int i, lu6 lu6Var) {
        this.b[i] = lu6Var;
        di8[] di8VarArr = this.a;
        if (lu6Var == null) {
            di8VarArr[i].setVisibility(4);
            return;
        }
        wu6 wu6Var = lu6Var.d;
        di8 di8Var = di8VarArr[i];
        mf0 mf0Var = (mf0) di8Var.b;
        mf0Var.r();
        if (wu6Var == null || wu6Var.I == null) {
            mf0Var.setImageDrawable(gyb.L4);
        } else {
            mf0Var.s(wu6Var.J, wu6Var.K, true);
            boolean z = wu6Var.b;
            int i2 = wu6Var.C;
            if (z) {
                StringBuilder l = ss9.l(i2, "vthumb://", ":");
                l.append(wu6Var.I);
                mf0Var.p(l.toString(), null, gyb.L4);
            } else {
                StringBuilder l2 = ss9.l(i2, "thumb://", ":");
                l2.append(wu6Var.I);
                mf0Var.p(l2.toString(), null, gyb.L4);
            }
        }
        ((TextView) di8Var.c).setText(lu6Var.c);
        ((TextView) di8Var.d).setText(String.format("%d", Integer.valueOf(lu6Var.e.size())));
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
            di8[] di8VarArr = this.a;
            if (i2 >= di8VarArr.length) {
                this.c = i;
                return;
            } else {
                di8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(ei8 ei8Var) {
        this.d = ei8Var;
    }
}
