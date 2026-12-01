// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hm2 extends FrameLayout {
    public final gw a;
    public dm2 b;
    public vhc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public hm2(Activity activity, pm4 pm4Var) {
        super(activity);
        gw gwVar = new gw(this, activity);
        this.a = gwVar;
        gwVar.setAdapter(new fm2(this, activity, pm4Var, (byte) 0));
        gwVar.setLayoutManager(new a86(0, false));
        gwVar.setClipToPadding(false);
        gwVar.setVisibility(8);
        gwVar.setWillNotDraw(false);
        gwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(gwVar, vxe.c(56.0f, -1));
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
        gw gwVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            gwVar.invalidate();
            gwVar.setVisibility(z ? 0 : 8);
            return;
        }
        gwVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new ts1(this, (byte) 16));
        this.f.addListener(new y7((byte) 21, (Object) this, z));
        this.f.setInterpolator(q53.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(vhc vhcVar) {
        this.c = vhcVar;
    }

    public void setSelected(dm2 dm2Var) {
        this.b = dm2Var;
        gl.W3(this.a);
    }
}
