// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kz7 extends a89 implements fq7 {
    private Path i3;
    public dt2 j3;

    public kz7(Context context) {
        super(context, null);
        this.i3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new h66());
        setAdapter(new jz7());
        setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        setClipToPadding(false);
    }

    @Override // a89
    public final Integer d1(int i) {
        return 285212671;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.L5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        dt2 dt2Var = this.j3;
        if (dt2Var != null) {
            dt2Var.accept(this.i3);
            canvas.save();
            canvas.clipPath(this.i3);
        }
        super.draw(canvas);
        if (this.j3 != null) {
            canvas.restore();
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.L5);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.L5);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(16.0f) + (pm.M(48.0f) * Math.min(iz7.a().size(), 6)), TLObject.FLAG_30));
    }

    public void setMaskProvider(dt2 dt2Var) {
        this.j3 = dt2Var;
        invalidate();
    }
}
