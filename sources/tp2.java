// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tp2 extends FrameLayout {
    public final hy a;
    public pp2 b;
    public cxc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public tp2(Activity activity, lt4 lt4Var) {
        super(activity);
        hy hyVar = new hy(this, activity);
        this.a = hyVar;
        hyVar.setAdapter(new rp2(this, activity, lt4Var, (byte) 0));
        hyVar.setLayoutManager(new bi6(0, false));
        hyVar.setClipToPadding(false);
        hyVar.setVisibility(8);
        hyVar.setWillNotDraw(false);
        hyVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(hyVar, eff.c(56.0f, -1));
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
        hy hyVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            hyVar.invalidate();
            hyVar.setVisibility(z ? 0 : 8);
            return;
        }
        hyVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new av1(this, (byte) 17));
        this.f.addListener(new a8((byte) 20, (Object) this, z));
        this.f.setInterpolator(k93.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(cxc cxcVar) {
        this.c = cxcVar;
    }

    public void setSelected(pp2 pp2Var) {
        this.b = pp2Var;
        cn.Z3(this.a);
    }
}
