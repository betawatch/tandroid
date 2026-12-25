// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ei2 extends FrameLayout {
    public n4d a;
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
        ofFloat.addUpdateListener(new av1(this, (byte) 12));
        this.e.setInterpolator(k93.h);
        this.e.setDuration(320L);
        this.e.addListener(new a8((byte) 18, (Object) this, z));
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
        n4d n4dVar = this.a;
        if (n4dVar != null) {
            n4dVar.setPivotX(n4dVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(cn.V1(0.8f, 1.0f, f));
            this.a.setScaleY(cn.V1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(n4d n4dVar) {
        this.a = n4dVar;
        addView(n4dVar, eff.c(-1.0f, -1));
    }
}
