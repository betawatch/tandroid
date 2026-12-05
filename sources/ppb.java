// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ppb extends TableLayout {
    public final /* synthetic */ hvb a;
    public final /* synthetic */ rpb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ppb(rpb rpbVar, Context context, hvb hvbVar) {
        super(context);
        this.b = rpbVar;
        this.a = hvbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        rpb rpbVar = this.b;
        RectF rectF = rpbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = rpbVar.s;
        path.rewind();
        path2 = rpbVar.s;
        path2.addRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = rpbVar.r;
        paint.setColor(mo2.f(0.1f, lvb.v0(lvb.d7, this.a), -1));
        paint.setStrokeWidth(pl.M(1.0f));
        float height = getHeight() / (rpbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = ag6.a0;
        TextView textView = rpbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(pl.M(2.0f));
        path3 = rpbVar.s;
        canvas.drawPath(path3, paint);
    }
}
