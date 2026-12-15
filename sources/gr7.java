// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gr7 extends vy0 {
    public final rs1 h1;
    public final ArrayList i1;
    public boolean j1;
    public FrameLayout k1;
    public Integer l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr7(Context context, yxb yxbVar, View... viewArr) {
        super(1, yxbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        er7 er7Var = new er7(this, context);
        this.b = er7Var;
        rs1 rs1Var = new rs1((byte) 3, context, this);
        this.h1 = rs1Var;
        int i = this.s0;
        rs1Var.setPadding(i, 0, i, bm.n);
        er7Var.addView(rs1Var, h3f.e(-1, -1, rv7.D1));
    }

    @Override // vy0
    public final boolean A() {
        return this.h1.getCurrentPosition() == 0;
    }

    public final void A0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.k1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.k1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.k1.setClipToPadding(false);
            this.b.addView(this.k1, h3f.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.k1.addView(linearLayout, h3f.e(-1, -2, 80));
        rs1 rs1Var = this.h1;
        int i = this.s0;
        rs1Var.setPadding(i, 0, i, 0);
        ((er7) this.b).requestLayout();
    }

    @Override // vy0
    public final boolean D(MotionEvent motionEvent) {
        return this.h1.getCurrentPosition() == 0;
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        rs1 rs1Var = this.h1;
        if (rs1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : rs1Var.getViewPages()) {
            if (view != null) {
                bm.w1(view);
            }
        }
        rs1Var.E(rs1Var.getCurrentPosition() - 1);
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        if (!this.j1) {
            this.j1 = true;
            this.h1.setAdapter(new yo2(this, (byte) 3));
        }
        super.show();
        Integer num = this.l1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(fr7 fr7Var) {
        this.i1.add(fr7Var);
        if (this.j1) {
            rs1 rs1Var = this.h1;
            rs1Var.D(false);
            rs1Var.m(false);
        }
    }

    public final void z0(int i) {
        this.l1 = Integer.valueOf(i);
        o0(i);
        H(i);
        ((er7) this.b).invalidate();
    }
}
