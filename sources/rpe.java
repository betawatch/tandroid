// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rpe extends TableLayout {
    public final /* synthetic */ ave a;
    public final /* synthetic */ tpe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpe(tpe tpeVar, Context context, ave aveVar) {
        super(context);
        this.b = tpeVar;
        this.a = aveVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        tpe tpeVar = this.b;
        RectF rectF = tpeVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = tpeVar.s;
        path.rewind();
        path2 = tpeVar.s;
        path2.addRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = tpeVar.r;
        paint.setColor(im2.f(0.1f, eve.u0(eve.X6, this.a), -1));
        paint.setStrokeWidth(pm.M(1.0f));
        float height = getHeight() / (tpeVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = md6.a0;
        TextView textView = tpeVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(pm.M(2.0f));
        path3 = tpeVar.s;
        canvas.drawPath(path3, paint);
    }
}
