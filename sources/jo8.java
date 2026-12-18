// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jo8 extends bn9 {
    public final Paint j3;
    public final Paint k3;
    public boolean l3;
    public boolean m3;
    public final hn n3;
    public final hn o3;

    public jo8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.j3 = paint;
        Paint paint2 = new Paint(1);
        this.k3 = paint2;
        this.n3 = new hn(this);
        this.o3 = new hn(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int e = (int) (this.n3.e(false, this.l3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint = this.j3;
        paint.setAlpha(e);
        canvas.drawRect(0.0f, 0.0f, getWidth(), cm.M(8.0f), paint);
        int e2 = (int) (this.o3.e(false, this.m3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint2 = this.k3;
        paint2.setAlpha(e2);
        canvas.save();
        canvas.translate(0.0f, getHeight() - cm.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), cm.M(8.0f), paint2);
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        boolean canScrollVertically = canScrollVertically(-1);
        boolean canScrollVertically2 = canScrollVertically(1);
        if (canScrollVertically == this.l3 && canScrollVertically2 == this.m3) {
            return;
        }
        this.l3 = canScrollVertically;
        this.m3 = canScrollVertically2;
        invalidate();
    }
}
