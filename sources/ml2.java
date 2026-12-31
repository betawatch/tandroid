// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ml2 extends FrameLayout {
    public final mx a;
    public il2 b;
    public yjf c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public ml2(Activity activity, xm4 xm4Var) {
        super(activity);
        mx mxVar = new mx(this, activity);
        this.a = mxVar;
        mxVar.setAdapter(new kl2(this, activity, xm4Var, (byte) 0));
        mxVar.setLayoutManager(new l86(0, false));
        mxVar.setClipToPadding(false);
        mxVar.setVisibility(8);
        mxVar.setWillNotDraw(false);
        mxVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(mxVar, g2i.c(56.0f, -1));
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
        mx mxVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            mxVar.invalidate();
            mxVar.setVisibility(z ? 0 : 8);
            return;
        }
        mxVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new ls1(this, (byte) 17));
        this.f.addListener(new a8((Object) this, z, (byte) 20));
        this.f.setInterpolator(t43.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(yjf yjfVar) {
        this.c = yjfVar;
    }

    public void setSelected(il2 il2Var) {
        this.b = il2Var;
        pm.a4(this.a);
    }
}
