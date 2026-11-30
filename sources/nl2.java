// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nl2 extends FrameLayout {
    public final hw a;
    public jl2 b;
    public gfc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public nl2(Activity activity, nl4 nl4Var) {
        super(activity);
        hw hwVar = new hw(this, activity);
        this.a = hwVar;
        hwVar.setAdapter(new ll2(this, activity, nl4Var, (byte) 0));
        hwVar.setLayoutManager(new a66(0, false));
        hwVar.setClipToPadding(false);
        hwVar.setVisibility(8);
        hwVar.setWillNotDraw(false);
        hwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(hwVar, que.c(56.0f, -1));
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
        this.f.setInterpolator(t43.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(gfc gfcVar) {
        this.c = gfcVar;
    }

    public void setSelected(jl2 jl2Var) {
        this.b = jl2Var;
        gl.W3(this.a);
    }
}
