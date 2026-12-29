// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class pf2 extends FrameLayout {
    public pjf a;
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
        ofFloat.addUpdateListener(new jt1(this, (byte) 12));
        this.e.setInterpolator(i63.h);
        this.e.setDuration(320L);
        this.e.addListener(new y7((Object) this, z, (byte) 18));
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
        pjf pjfVar = this.a;
        if (pjfVar != null) {
            pjfVar.setPivotX(pjfVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(nm.V1(0.8f, 1.0f, f));
            this.a.setScaleY(nm.V1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(pjf pjfVar) {
        this.a = pjfVar;
        addView(pjfVar, euh.c(-1.0f, -1));
    }
}
