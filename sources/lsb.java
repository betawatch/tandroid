// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lsb extends TableLayout {
    public final /* synthetic */ ayb a;
    public final /* synthetic */ nsb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsb(nsb nsbVar, Context context, ayb aybVar) {
        super(context);
        this.b = nsbVar;
        this.a = aybVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        nsb nsbVar = this.b;
        RectF rectF = nsbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = nsbVar.s;
        path.rewind();
        path2 = nsbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = nsbVar.r;
        paint.setColor(hp2.f(0.1f, eyb.u0(eyb.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight() / (nsbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = ii6.a0;
        TextView textView = nsbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = nsbVar.s;
        canvas.drawPath(path3, paint);
    }
}
