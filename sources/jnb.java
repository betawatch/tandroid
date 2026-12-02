// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jnb extends TableLayout {
    public final /* synthetic */ atb a;
    public final /* synthetic */ lnb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jnb(lnb lnbVar, Context context, atb atbVar) {
        super(context);
        this.b = lnbVar;
        this.a = atbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        lnb lnbVar = this.b;
        RectF rectF = lnbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = lnbVar.s;
        path.rewind();
        path2 = lnbVar.s;
        path2.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = lnbVar.r;
        paint.setColor(yn2.f(0.1f, etb.v0(etb.d7, this.a), -1));
        paint.setStrokeWidth(gl.M(1.0f));
        float height = getHeight() / (lnbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = ue6.a0;
        TextView textView = lnbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(gl.M(2.0f));
        path3 = lnbVar.s;
        canvas.drawPath(path3, paint);
    }
}
