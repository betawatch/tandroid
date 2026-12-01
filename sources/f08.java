// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f08 extends tb9 implements jr7 {
    private Path f3;
    public su2 g3;

    public f08(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new b86());
        setAdapter(new e08());
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        setClipToPadding(false);
    }

    @Override // tb9
    public final Integer a1(int i) {
        return 285212671;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.F5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        su2 su2Var = this.g3;
        if (su2Var != null) {
            su2Var.accept(this.f3);
            canvas.save();
            canvas.clipPath(this.f3);
        }
        super.draw(canvas);
        if (this.g3 != null) {
            canvas.restore();
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.F5);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.F5);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, yo8.E(16.0f, gl.M(48.0f) * Math.min(d08.a().size(), 6), TLObject.FLAG_30));
    }

    public void setMaskProvider(su2 su2Var) {
        this.g3 = su2Var;
        invalidate();
    }
}
