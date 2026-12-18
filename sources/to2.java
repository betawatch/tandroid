// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class to2 extends FrameLayout {
    public final gx a;
    public po2 b;
    public yvc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public to2(Activity activity, hs4 hs4Var) {
        super(activity);
        gx gxVar = new gx(this, activity);
        this.a = gxVar;
        gxVar.setAdapter(new ro2(this, activity, hs4Var, (byte) 0));
        gxVar.setLayoutManager(new ug6(0, false));
        gxVar.setClipToPadding(false);
        gxVar.setVisibility(8);
        gxVar.setWillNotDraw(false);
        gxVar.setOnItemClickListener(new t(this, (byte) 14));
        addView(gxVar, zdf.c(56.0f, -1));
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
        gx gxVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            gxVar.invalidate();
            gxVar.setVisibility(z ? 0 : 8);
            return;
        }
        gxVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new h12(this, (byte) 16));
        this.f.addListener(new a8((byte) 20, (Object) this, z));
        this.f.setInterpolator(i83.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(yvc yvcVar) {
        this.c = yvcVar;
    }

    public void setSelected(po2 po2Var) {
        this.b = po2Var;
        cm.Y3(this.a);
    }
}
