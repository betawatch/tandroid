// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class on2 extends FrameLayout {
    public final ex a;
    public kn2 b;
    public cqc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public on2(Activity activity, no4 no4Var) {
        super(activity);
        ex exVar = new ex(this, activity);
        this.a = exVar;
        exVar.setAdapter(new mn2(this, activity, no4Var, (byte) 0));
        exVar.setLayoutManager(new cc6(0, false));
        exVar.setClipToPadding(false);
        exVar.setVisibility(8);
        exVar.setWillNotDraw(false);
        exVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(exVar, n6f.c(56.0f, -1));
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
        ofFloat.addUpdateListener(new a02(this, (byte) 15));
        this.f.addListener(new a8((byte) 20, (Object) this, z));
        this.f.setInterpolator(a73.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(cqc cqcVar) {
        this.c = cqcVar;
    }

    public void setSelected(kn2 kn2Var) {
        this.b = kn2Var;
        bm.Z3(this.a);
    }
}
