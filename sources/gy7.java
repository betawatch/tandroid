// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gy7 extends d01 {
    public final yt1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy7(Context context, bqd bqdVar, View... viewArr) {
        super(1, bqdVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        ey7 ey7Var = new ey7(this, context);
        this.b = ey7Var;
        yt1 yt1Var = new yt1((byte) 3, context, this);
        this.k1 = yt1Var;
        int i = this.v0;
        yt1Var.setPadding(i, 0, i, an.n);
        ey7Var.addView(yt1Var, hyg.e(-1, -1, q28.D1));
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        p0(i);
        E(i);
        ((ey7) this.b).invalidate();
    }

    @Override // d01
    public final boolean B(MotionEvent motionEvent) {
        return this.k1.getCurrentPosition() == 0;
    }

    public final void B0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, hyg.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, hyg.e(-1, -2, 80));
        yt1 yt1Var = this.k1;
        int i = this.v0;
        yt1Var.setPadding(i, 0, i, 0);
        ((ey7) this.b).requestLayout();
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        yt1 yt1Var = this.k1;
        if (yt1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : yt1Var.getViewPages()) {
            if (view != null) {
                an.x1(view);
            }
        }
        yt1Var.E(yt1Var.getCurrentPosition() - 1);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new wq2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            u0(num.intValue());
        }
    }

    @Override // d01
    public final boolean z() {
        return this.k1.getCurrentPosition() == 0;
    }

    public final void z0(fy7 fy7Var) {
        this.l1.add(fy7Var);
        if (this.m1) {
            yt1 yt1Var = this.k1;
            yt1Var.D(false);
            yt1Var.m(false);
        }
    }
}
