// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class rf2 extends FrameLayout {
    public brc a;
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
        ofFloat.addUpdateListener(new h02(this, (byte) 10));
        this.e.setInterpolator(r63.h);
        this.e.setDuration(320L);
        this.e.addListener(new a8((byte) 19, (Object) this, z));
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
        brc brcVar = this.a;
        if (brcVar != null) {
            brcVar.setPivotX(brcVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(am.U1(0.8f, 1.0f, f));
            this.a.setScaleY(am.U1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(brc brcVar) {
        this.a = brcVar;
        addView(brcVar, b1f.c(-1.0f, -1));
    }
}
