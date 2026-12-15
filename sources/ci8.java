// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ci8 extends FrameLayout {
    public ai8[] a;
    public iu6[] b;
    public int c;
    public bi8 d;
    public Paint e;

    public final void a(int i, iu6 iu6Var) {
        this.b[i] = iu6Var;
        ai8[] ai8VarArr = this.a;
        if (iu6Var == null) {
            ai8VarArr[i].setVisibility(4);
            return;
        }
        tu6 tu6Var = iu6Var.d;
        ai8 ai8Var = ai8VarArr[i];
        mf0 mf0Var = (mf0) ai8Var.b;
        mf0Var.r();
        if (tu6Var == null || tu6Var.I == null) {
            mf0Var.setImageDrawable(cyb.L4);
        } else {
            mf0Var.s(tu6Var.J, tu6Var.K, true);
            boolean z = tu6Var.b;
            int i2 = tu6Var.C;
            if (z) {
                StringBuilder l = ps9.l(i2, "vthumb://", ":");
                l.append(tu6Var.I);
                mf0Var.p(l.toString(), null, cyb.L4);
            } else {
                StringBuilder l2 = ps9.l(i2, "thumb://", ":");
                l2.append(tu6Var.I);
                mf0Var.p(l2.toString(), null, cyb.L4);
            }
        }
        ((TextView) ai8Var.c).setText(iu6Var.c);
        ((TextView) ai8Var.d).setText(String.format("%d", Integer.valueOf(iu6Var.e.size())));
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
            ai8[] ai8VarArr = this.a;
            if (i2 >= ai8VarArr.length) {
                this.c = i;
                return;
            } else {
                ai8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(bi8 bi8Var) {
        this.d = bi8Var;
    }
}
