// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bz7 extends ra9 implements hq7 {
    private Path f3;
    public yt2 g3;

    public bz7(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new e76());
        setAdapter(new az7());
        setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        setClipToPadding(false);
    }

    @Override // ra9
    public final Integer Z0(int i) {
        return 285212671;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.F5) {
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

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.F5);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.F5);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, tn8.E(16.0f, hl.M(48.0f) * Math.min(zy7.a().size(), 6), TLObject.FLAG_30));
    }

    public void setMaskProvider(yt2 yt2Var) {
        this.g3 = yt2Var;
        invalidate();
    }
}
