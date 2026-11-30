// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class dm7 extends nx0 {
    public final kr1 l1;
    public final ArrayList m1;
    public boolean n1;
    public FrameLayout o1;
    public Integer p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm7(Context context, kqb kqbVar, View... viewArr) {
        super(1, kqbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        bm7 bm7Var = new bm7(this, context);
        this.b = bm7Var;
        kr1 kr1Var = new kr1((byte) 3, context, this);
        this.l1 = kr1Var;
        int i = this.u0;
        kr1Var.setPadding(i, 0, i, gl.n);
        bm7Var.addView(kr1Var, que.e(-1, -1, ep7.D1));
    }

    @Override // nx0
    public final boolean D() {
        return this.l1.getCurrentPosition() == 0;
    }

    public final void E0(cm7 cm7Var) {
        this.m1.add(cm7Var);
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
        s0(i);
        K(i);
        ((bm7) this.b).invalidate();
    }

    public final void G0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.o1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.o1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.o1.setClipToPadding(false);
            this.b.addView(this.o1, que.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.o1.addView(linearLayout, que.e(-1, -2, 80));
        kr1 kr1Var = this.l1;
        int i = this.u0;
        kr1Var.setPadding(i, 0, i, 0);
        ((bm7) this.b).requestLayout();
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
                gl.u1(view);
            }
        }
        kr1Var.F(kr1Var.getCurrentPosition() - 1);
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        if (!this.n1) {
            this.n1 = true;
            this.l1.setAdapter(new vm2(this, (byte) 3));
        }
        super.show();
        Integer num = this.p1;
        if (num != null) {
            y0(num.intValue());
        }
    }
}
