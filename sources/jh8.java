// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jh8 extends kf9 {
    public final Paint i3;
    public final Paint j3;
    public boolean k3;
    public boolean l3;
    public final sn m3;
    public final sn n3;

    public jh8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.i3 = paint;
        Paint paint2 = new Paint(1);
        this.j3 = paint2;
        this.m3 = new sn(this);
        this.n3 = new sn(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int f = (int) (this.m3.f(false, this.k3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint = this.i3;
        paint.setAlpha(f);
        canvas.drawRect(0.0f, 0.0f, getWidth(), nm.M(8.0f), paint);
        int f2 = (int) (this.n3.f(false, this.l3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint2 = this.j3;
        paint2.setAlpha(f2);
        canvas.save();
        canvas.translate(0.0f, getHeight() - nm.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), nm.M(8.0f), paint2);
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollVertically = canScrollVertically(-1);
        boolean canScrollVertically2 = canScrollVertically(1);
        if (canScrollVertically == this.k3 && canScrollVertically2 == this.l3) {
            return;
        }
        this.k3 = canScrollVertically;
        this.l3 = canScrollVertically2;
        invalidate();
    }
}
