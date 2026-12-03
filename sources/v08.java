// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v08 extends lc9 implements zr7 {
    private Path f3;
    public lv2 g3;

    public v08(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new u86());
        setAdapter(new u08());
        setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        setClipToPadding(false);
    }

    @Override // lc9
    public final Integer a1(int i) {
        return 285212671;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.F5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        lv2 lv2Var = this.g3;
        if (lv2Var != null) {
            lv2Var.accept(this.f3);
            canvas.save();
            canvas.clipPath(this.f3);
        }
        super.draw(canvas);
        if (this.g3 != null) {
            canvas.restore();
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.F5);
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.e().n(this, ds7.F5);
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, np8.E(16.0f, ol.M(48.0f) * Math.min(t08.a().size(), 6), TLObject.FLAG_30));
    }

    public void setMaskProvider(lv2 lv2Var) {
        this.g3 = lv2Var;
        invalidate();
    }
}
