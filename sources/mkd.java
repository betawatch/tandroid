// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mkd extends TableLayout {
    public final /* synthetic */ bqd a;
    public final /* synthetic */ okd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(okd okdVar, Context context, bqd bqdVar) {
        super(context);
        this.b = okdVar;
        this.a = bqdVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        okd okdVar = this.b;
        RectF rectF = okdVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = okdVar.s;
        path.rewind();
        path2 = okdVar.s;
        path2.addRoundRect(rectF, an.M(6.0f), an.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = okdVar.r;
        paint.setColor(fr2.f(0.1f, fqd.u0(fqd.X6, this.a), -1));
        paint.setStrokeWidth(an.M(1.0f));
        float height = getHeight() / (okdVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = oo6.a0;
        TextView textView = okdVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(an.M(2.0f));
        path3 = okdVar.s;
        canvas.drawPath(path3, paint);
    }
}
