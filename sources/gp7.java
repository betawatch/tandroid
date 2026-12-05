// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class gp7 extends ly0 {
    public final is1 h1;
    public final ArrayList i1;
    public boolean j1;
    public FrameLayout k1;
    public Integer l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp7(Context context, hvb hvbVar, View... viewArr) {
        super(1, hvbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        ep7 ep7Var = new ep7(this, context);
        this.b = ep7Var;
        is1 is1Var = new is1((byte) 3, context, this);
        this.h1 = is1Var;
        int i = this.s0;
        is1Var.setPadding(i, 0, i, pl.n);
        ep7Var.addView(is1Var, j0f.e(-1, -1, rt7.D1));
    }

    public final void A0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.k1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.k1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.k1.setClipToPadding(false);
            this.b.addView(this.k1, j0f.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.k1.addView(linearLayout, j0f.e(-1, -2, 80));
        is1 is1Var = this.h1;
        int i = this.s0;
        is1Var.setPadding(i, 0, i, 0);
        ((ep7) this.b).requestLayout();
    }

    @Override // ly0
    public final boolean D(MotionEvent motionEvent) {
        return this.h1.getCurrentPosition() == 0;
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        is1 is1Var = this.h1;
        if (is1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : is1Var.getViewPages()) {
            if (view != null) {
                pl.v1(view);
            }
        }
        is1Var.D(is1Var.getCurrentPosition() - 1);
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        if (!this.j1) {
            this.j1 = true;
            this.h1.setAdapter(new do2(this, (byte) 3));
        }
        super.show();
        Integer num = this.l1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(fp7 fp7Var) {
        this.i1.add(fp7Var);
        if (this.j1) {
            is1 is1Var = this.h1;
            is1Var.C(false);
            is1Var.l(false);
        }
    }

    @Override // ly0
    public final boolean z() {
        return this.h1.getCurrentPosition() == 0;
    }

    public final void z0(int i) {
        this.l1 = Integer.valueOf(i);
        o0(i);
        G(i);
        ((ep7) this.b).invalidate();
    }
}
