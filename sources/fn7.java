// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class fn7 extends nx0 {
    public final kr1 l1;
    public final ArrayList m1;
    public boolean n1;
    public FrameLayout o1;
    public Integer p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn7(Context context, trb trbVar, View... viewArr) {
        super(1, trbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        dn7 dn7Var = new dn7(this, context);
        this.b = dn7Var;
        kr1 kr1Var = new kr1((byte) 3, context, this);
        this.l1 = kr1Var;
        int i = this.u0;
        kr1Var.setPadding(i, 0, i, hl.n);
        dn7Var.addView(kr1Var, rwe.e(-1, -1, lq7.D1));
    }

    @Override // nx0
    public final boolean D() {
        return this.l1.getCurrentPosition() == 0;
    }

    public final void E0(en7 en7Var) {
        this.m1.add(en7Var);
        if (this.n1) {
            kr1 kr1Var = this.l1;
            kr1Var.E(false);
            kr1Var.m(false);
        }
    }

    @Override // nx0
    public final boolean F(MotionEvent motionEvent) {
        return this.l1.getCurrentPosition() == 0;
    }

    public final void F0(int i) {
        this.p1 = Integer.valueOf(i);
        t0(i);
        K(i);
        ((dn7) this.b).invalidate();
    }

    public final void G0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.o1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.o1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.o1.setClipToPadding(false);
            this.b.addView(this.o1, rwe.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.o1.addView(linearLayout, rwe.e(-1, -2, 80));
        kr1 kr1Var = this.l1;
        int i = this.u0;
        kr1Var.setPadding(i, 0, i, 0);
        ((dn7) this.b).requestLayout();
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        kr1 kr1Var = this.l1;
        if (kr1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : kr1Var.getViewPages()) {
            if (view != null) {
                hl.u1(view);
            }
        }
        kr1Var.F(kr1Var.getCurrentPosition() - 1);
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        if (!this.n1) {
            this.n1 = true;
            this.l1.setAdapter(new wm2(this, (byte) 3));
        }
        super.show();
        Integer num = this.p1;
        if (num != null) {
            y0(num.intValue());
        }
    }
}
