// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class aoa extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final /* synthetic */ noa c;

    public aoa(noa noaVar) {
        this.c = noaVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = nm.M(25.0f);
        float f = bounds.top;
        noa noaVar = this.c;
        float min = Math.min(f, noaVar.q1 - noaVar.k1.getY());
        int u0 = yle.u0(yle.b5, noaVar.K0);
        Paint paint = this.a;
        paint.setColor(u0);
        this.b.rewind();
        this.b.addRoundRect(bounds.left, min, bounds.right, bounds.bottom + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(bounds);
        canvas.drawPath(this.b, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
