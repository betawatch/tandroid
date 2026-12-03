// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class be8 extends mc9 {
    public final Paint f3;
    public final Paint g3;
    public boolean h3;
    public boolean i3;
    public final tm j3;
    public final tm k3;

    public be8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.f3 = paint;
        Paint paint2 = new Paint(1);
        this.g3 = paint2;
        this.j3 = new tm(this);
        this.k3 = new tm(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int e = (int) (this.j3.e(false, this.h3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint = this.f3;
        paint.setAlpha(e);
        canvas.drawRect(0.0f, 0.0f, getWidth(), ol.M(8.0f), paint);
        int e2 = (int) (this.k3.e(false, this.i3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint2 = this.g3;
        paint2.setAlpha(e2);
        canvas.save();
        canvas.translate(0.0f, getHeight() - ol.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), ol.M(8.0f), paint2);
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        boolean canScrollVertically = canScrollVertically(-1);
        boolean canScrollVertically2 = canScrollVertically(1);
        if (canScrollVertically == this.h3 && canScrollVertically2 == this.i3) {
            return;
        }
        this.h3 = canScrollVertically;
        this.i3 = canScrollVertically2;
        invalidate();
    }
}
