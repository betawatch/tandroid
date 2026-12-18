// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bb8 extends bn9 implements r18 {
    private Path j3;
    public lx2 k3;

    public bb8(Context context) {
        super(context, null);
        this.j3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new ug6());
        setAdapter(new ab8());
        setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        setClipToPadding(false);
    }

    @Override // bn9
    public final Integer c1(int i) {
        return 285212671;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.H5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        lx2 lx2Var = this.k3;
        if (lx2Var != null) {
            lx2Var.accept(this.j3);
            canvas.save();
            canvas.clipPath(this.j3);
        }
        super.draw(canvas);
        if (this.k3 != null) {
            canvas.restore();
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.H5);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.H5);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(16.0f) + (cm.M(48.0f) * Math.min(za8.a().size(), 6)), TLObject.FLAG_30));
    }

    public void setMaskProvider(lx2 lx2Var) {
        this.k3 = lx2Var;
        invalidate();
    }
}
