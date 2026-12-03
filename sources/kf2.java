// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class kf2 extends FrameLayout {
    public voc a;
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
        ofFloat.addUpdateListener(new ht1(this, (byte) 11));
        this.e.setInterpolator(k63.h);
        this.e.setDuration(320L);
        this.e.addListener(new y7((byte) 19, (Object) this, z));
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
        voc vocVar = this.a;
        if (vocVar != null) {
            vocVar.setPivotX(vocVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(pl.T1(0.8f, 1.0f, f));
            this.a.setScaleY(pl.T1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(voc vocVar) {
        this.a = vocVar;
        addView(vocVar, sye.c(-1.0f, -1));
    }
}
