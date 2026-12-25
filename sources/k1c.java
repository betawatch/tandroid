// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k1c extends TableLayout {
    public final /* synthetic */ z6c a;
    public final /* synthetic */ m1c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1c(m1c m1cVar, Context context, z6c z6cVar) {
        super(context);
        this.b = m1cVar;
        this.a = z6cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        m1c m1cVar = this.b;
        RectF rectF = m1cVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = m1cVar.s;
        path.rewind();
        path2 = m1cVar.s;
        path2.addRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = m1cVar.r;
        paint.setColor(mr2.f(0.1f, d7c.u0(d7c.X6, this.a), -1));
        paint.setStrokeWidth(cn.M(1.0f));
        float height = getHeight() / (m1cVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = uo6.a0;
        TextView textView = m1cVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(cn.M(2.0f));
        path3 = m1cVar.s;
        canvas.drawPath(path3, paint);
    }
}
