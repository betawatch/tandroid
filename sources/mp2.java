// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mp2 extends FrameLayout {
    public final fy a;
    public ip2 b;
    public ege c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public mp2(Activity activity, ft4 ft4Var) {
        super(activity);
        fy fyVar = new fy(this, activity);
        this.a = fyVar;
        fyVar.setAdapter(new kp2(this, activity, ft4Var, (byte) 0));
        fyVar.setLayoutManager(new vh6(0, false));
        fyVar.setClipToPadding(false);
        fyVar.setVisibility(8);
        fyVar.setWillNotDraw(false);
        fyVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(fyVar, hyg.c(56.0f, -1));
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
        fy fyVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            fyVar.invalidate();
            fyVar.setVisibility(z ? 0 : 8);
            return;
        }
        fyVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new uu1(this, (byte) 17));
        this.f.addListener(new a8((byte) 20, (Object) this, z));
        this.f.setInterpolator(c93.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(ege egeVar) {
        this.c = egeVar;
    }

    public void setSelected(ip2 ip2Var) {
        this.b = ip2Var;
        an.a4(this.a);
    }
}
