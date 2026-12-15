// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o48 extends gg9 implements qv7 {
    private Path g3;
    public fw2 h3;

    public o48(Context context) {
        super(context, null);
        this.g3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new qb6());
        setAdapter(new n48());
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        setClipToPadding(false);
    }

    @Override // gg9
    public final Integer c1(int i) {
        return 285212671;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.H5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        fw2 fw2Var = this.h3;
        if (fw2Var != null) {
            fw2Var.accept(this.g3);
            canvas.save();
            canvas.clipPath(this.g3);
        }
        super.draw(canvas);
        if (this.h3 != null) {
            canvas.restore();
        }
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.e().b(this, uv7.H5);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.e().n(this, uv7.H5);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(16.0f) + (bm.M(48.0f) * Math.min(m48.a().size(), 6)), TLObject.FLAG_30));
    }

    public void setMaskProvider(fw2 fw2Var) {
        this.h3 = fw2Var;
        invalidate();
    }
}
