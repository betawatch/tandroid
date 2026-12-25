// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jy7 extends h01 {
    public final eu1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy7(Context context, z6c z6cVar, View... viewArr) {
        super(1, z6cVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        hy7 hy7Var = new hy7(this, context);
        this.b = hy7Var;
        eu1 eu1Var = new eu1((byte) 3, context, this);
        this.k1 = eu1Var;
        int i = this.v0;
        eu1Var.setPadding(i, 0, i, cn.n);
        hy7Var.addView(eu1Var, eff.e(-1, -1, v28.D1));
    }

    @Override // h01
    public final boolean A() {
        return this.k1.getCurrentPosition() == 0;
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        o0(i);
        F(i);
        ((hy7) this.b).invalidate();
    }

    public final void B0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, eff.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, eff.e(-1, -2, 80));
        eu1 eu1Var = this.k1;
        int i = this.v0;
        eu1Var.setPadding(i, 0, i, 0);
        ((hy7) this.b).requestLayout();
    }

    @Override // h01
    public final boolean C(MotionEvent motionEvent) {
        return this.k1.getCurrentPosition() == 0;
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        eu1 eu1Var = this.k1;
        if (eu1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : eu1Var.getViewPages()) {
            if (view != null) {
                cn.x1(view);
            }
        }
        eu1Var.E(eu1Var.getCurrentPosition() - 1);
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new dr2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void z0(iy7 iy7Var) {
        this.l1.add(iy7Var);
        if (this.m1) {
            eu1 eu1Var = this.k1;
            eu1Var.D(false);
            eu1Var.n(false);
        }
    }
}
