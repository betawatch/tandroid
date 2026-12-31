// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mpe extends TableLayout {
    public final /* synthetic */ wue a;
    public final /* synthetic */ ope b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpe(ope opeVar, Context context, wue wueVar) {
        super(context);
        this.b = opeVar;
        this.a = wueVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        ope opeVar = this.b;
        RectF rectF = opeVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = opeVar.s;
        path.rewind();
        path2 = opeVar.s;
        path2.addRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = opeVar.r;
        paint.setColor(en2.f(0.1f, ave.u0(ave.X6, this.a), -1));
        paint.setStrokeWidth(pm.M(1.0f));
        float height = getHeight() / (opeVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = rf6.a0;
        TextView textView = opeVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(pm.M(2.0f));
        path3 = opeVar.s;
        canvas.drawPath(path3, paint);
    }
}
