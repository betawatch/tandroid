// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jf8 extends td9 {
    public final Paint f3;
    public final Paint g3;
    public boolean h3;
    public boolean i3;
    public final um j3;
    public final um k3;

    public jf8(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.f3 = paint;
        Paint paint2 = new Paint(1);
        this.g3 = paint2;
        this.j3 = new um(this);
        this.k3 = new um(this);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override // td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int e = (int) (this.j3.e(false, this.h3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint = this.f3;
        paint.setAlpha(e);
        canvas.drawRect(0.0f, 0.0f, getWidth(), pl.M(8.0f), paint);
        int e2 = (int) (this.k3.e(false, this.i3 ? 1.0f : 0.0f) * 255.0f);
        Paint paint2 = this.g3;
        paint2.setAlpha(e2);
        canvas.save();
        canvas.translate(0.0f, getHeight() - pl.M(8.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), pl.M(8.0f), paint2);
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
