// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e38 extends ye9 implements nu7 {
    private Path g3;
    public tv2 h3;

    public e38(Context context) {
        super(context, null);
        this.g3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new pa6());
        setAdapter(new d38());
        setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        setClipToPadding(false);
    }

    @Override // ye9
    public final Integer b1(int i) {
        return 285212671;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.H5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        tv2 tv2Var = this.h3;
        if (tv2Var != null) {
            tv2Var.accept(this.g3);
            canvas.save();
            canvas.clipPath(this.g3);
        }
        super.draw(canvas);
        if (this.h3 != null) {
            canvas.restore();
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.H5);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.H5);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, zr8.B(16.0f, am.M(48.0f) * Math.min(c38.a().size(), 6), TLObject.FLAG_30));
    }

    public void setMaskProvider(tv2 tv2Var) {
        this.h3 = tv2Var;
        invalidate();
    }
}
