// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ij8 extends bi9 {
    public final Paint f3;
    public final Paint g3;
    public boolean h3;
    public boolean i3;
    public final gn j3;
    public final gn k3;

    public ij8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.f3 = paint;
        Paint paint2 = new Paint(1);
        this.g3 = paint2;
        this.j3 = new gn(this);
        this.k3 = new gn(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int f = (int) (this.j3.f(false, this.h3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint = this.f3;
        paint.setAlpha(f);
        canvas.drawRect(0.0f, 0.0f, getWidth(), bm.M(8.0f), paint);
        int f2 = (int) (this.k3.f(false, this.i3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint2 = this.g3;
        paint2.setAlpha(f2);
        canvas.save();
        canvas.translate(0.0f, getHeight() - bm.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), bm.M(8.0f), paint2);
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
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
