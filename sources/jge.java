// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jge extends TableLayout {
    public final /* synthetic */ ule a;
    public final /* synthetic */ lge b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jge(lge lgeVar, Context context, ule uleVar) {
        super(context);
        this.b = lgeVar;
        this.a = uleVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        lge lgeVar = this.b;
        RectF rectF = lgeVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = lgeVar.s;
        path.rewind();
        path2 = lgeVar.s;
        path2.addRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = lgeVar.r;
        paint.setColor(so2.f(0.1f, yle.u0(yle.X6, this.a), -1));
        paint.setStrokeWidth(nm.M(1.0f));
        float height = getHeight() / (lgeVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = fj6.a0;
        TextView textView = lgeVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(nm.M(2.0f));
        path3 = lgeVar.s;
        canvas.drawPath(path3, paint);
    }
}
