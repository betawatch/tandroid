// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qb8 extends un9 implements r28 {
    private Path i3;
    public my2 j3;

    public qb8(Context context) {
        super(context, null);
        this.i3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new bi6());
        setAdapter(new pb8());
        setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        setClipToPadding(false);
    }

    @Override // un9
    public final Integer d1(int i) {
        return 285212671;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.L5) {
            getAdapter().f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        my2 my2Var = this.j3;
        if (my2Var != null) {
            my2Var.accept(this.i3);
            canvas.save();
            canvas.clipPath(this.i3);
        }
        super.draw(canvas);
        if (this.j3 != null) {
            canvas.restore();
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.L5);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.L5);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(16.0f) + (cn.M(48.0f) * Math.min(ob8.a().size(), 6)), TLObject.FLAG_30));
    }

    public void setMaskProvider(my2 my2Var) {
        this.j3 = my2Var;
        invalidate();
    }
}
