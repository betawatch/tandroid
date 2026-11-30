// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ux7 extends l99 implements ap7 {
    private Path f3;
    public yt2 g3;

    public ux7(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new a66());
        setAdapter(new tx7());
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        setClipToPadding(false);
    }

    @Override // l99
    public final Integer Z0(int i) {
        return 285212671;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.F5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        yt2 yt2Var = this.g3;
        if (yt2Var != null) {
            yt2Var.accept(this.f3);
            canvas.save();
            canvas.clipPath(this.f3);
        }
        super.draw(canvas);
        if (this.g3 != null) {
            canvas.restore();
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.F5);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.F5);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, km8.E(16.0f, gl.M(48.0f) * Math.min(sx7.a().size(), 6), TLObject.FLAG_30));
    }

    public void setMaskProvider(yt2 yt2Var) {
        this.g3 = yt2Var;
        invalidate();
    }
}
