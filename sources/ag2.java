// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class ag2 extends FrameLayout {
    public nwc a;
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
        ofFloat.addUpdateListener(new a02(this, (byte) 10));
        this.e.setInterpolator(a73.h);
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
        nwc nwcVar = this.a;
        if (nwcVar != null) {
            nwcVar.setPivotX(nwcVar.getWidth() / 2.0f);
            this.a.setPivotY(0.0f);
            this.a.setScaleX(bm.V1(0.8f, 1.0f, f));
            this.a.setScaleY(bm.V1(0.8f, 1.0f, f));
        }
        setAlpha(f);
        invalidate();
    }

    public void setTabs(nwc nwcVar) {
        this.a = nwcVar;
        addView(nwcVar, n6f.c(-1.0f, -1));
    }
}
