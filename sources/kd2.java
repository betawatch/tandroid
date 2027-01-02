// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kd2 extends FrameLayout {
    public rrf a;
    public float b;
    public boolean c;
    public float d;
    public ValueAnimator e;

    public abstract void a(boolean z);

    public final void b(boolean z) {
        this.c = z;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            this.e = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.e = ofFloat;
        ofFloat.addUpdateListener(new ds1(this, (byte) 12));
        this.e.setInterpolator(q33.h);
        this.e.setDuration(320L);
        this.e.addListener(new a8((Object) this, z, (byte) 18));
        this.e.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.b);
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.c;
    }

    public void setShown(float f) {
        this.b = f;
        rrf rrfVar = this.a;
        if (rrfVar != null) {
            rrfVar.setPivotX(rrfVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(pm.V1(0.8f, 1.0f, f));
            this.a.setScaleY(pm.V1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(rrf rrfVar) {
        this.a = rrfVar;
        addView(rrfVar, f2i.c(-1.0f, -1));
    }
}
