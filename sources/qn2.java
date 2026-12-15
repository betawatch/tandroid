// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qn2 extends FrameLayout {
    public final ex a;
    public mn2 b;
    public qmc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public qn2(Activity activity, mo4 mo4Var) {
        super(activity);
        ex exVar = new ex(this, activity);
        this.a = exVar;
        exVar.setAdapter(new on2(this, activity, mo4Var, (byte) 0));
        exVar.setLayoutManager(new lb6(0, false));
        exVar.setClipToPadding(false);
        exVar.setVisibility(8);
        exVar.setWillNotDraw(false);
        exVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(exVar, x2f.c(56.0f, -1));
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e == z) {
            return;
        }
        this.e = z;
        ex exVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            exVar.invalidate();
            exVar.setVisibility(z ? 0 : 8);
            return;
        }
        exVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new h02(this, (byte) 15));
        this.f.addListener(new a8((byte) 21, (Object) this, z));
        this.f.setInterpolator(f73.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(qmc qmcVar) {
        this.c = qmcVar;
    }

    public void setSelected(mn2 mn2Var) {
        this.b = mn2Var;
        bm.Y3(this.a);
    }
}
