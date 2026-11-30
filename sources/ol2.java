// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ol2 extends FrameLayout {
    public final hw a;
    public kl2 b;
    public ngc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public ol2(Activity activity, sl4 sl4Var) {
        super(activity);
        hw hwVar = new hw(this, activity);
        this.a = hwVar;
        hwVar.setAdapter(new ml2(this, activity, sl4Var, (byte) 0));
        hwVar.setLayoutManager(new e76(0, false));
        hwVar.setClipToPadding(false);
        hwVar.setVisibility(8);
        hwVar.setWillNotDraw(false);
        hwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(hwVar, rwe.c(56.0f, -1));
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
        hw hwVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            hwVar.invalidate();
            hwVar.setVisibility(z ? 0 : 8);
            return;
        }
        hwVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new dz1(this, (byte) 13));
        this.f.addListener(new y7((byte) 21, (Object) this, z));
        this.f.setInterpolator(v43.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(ngc ngcVar) {
        this.c = ngcVar;
    }

    public void setSelected(kl2 kl2Var) {
        this.b = kl2Var;
        hl.W3(this.a);
    }
}
