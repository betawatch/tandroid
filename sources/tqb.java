// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tqb extends TableLayout {
    public final /* synthetic */ iwb a;
    public final /* synthetic */ vqb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqb(vqb vqbVar, Context context, iwb iwbVar) {
        super(context);
        this.b = vqbVar;
        this.a = iwbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        vqb vqbVar = this.b;
        RectF rectF = vqbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = vqbVar.s;
        path.rewind();
        path2 = vqbVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = vqbVar.r;
        paint.setColor(vo2.f(0.1f, nwb.w0(nwb.d7, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight() / (vqbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = kh6.a0;
        TextView textView = vqbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = vqbVar.s;
        canvas.drawPath(path3, paint);
    }
}
