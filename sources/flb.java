// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class flb extends TableLayout {
    public final /* synthetic */ wqb a;
    public final /* synthetic */ hlb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flb(hlb hlbVar, Context context, wqb wqbVar) {
        super(context);
        this.b = hlbVar;
        this.a = wqbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        hlb hlbVar = this.b;
        RectF rectF = hlbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = hlbVar.s;
        path.rewind();
        path2 = hlbVar.s;
        path2.addRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = hlbVar.r;
        paint.setColor(co2.f(0.1f, brb.v0(brb.d7, this.a), -1));
        paint.setStrokeWidth(hm.L(1.0f));
        float height = getHeight() / (hlbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = nd6.a0;
        TextView textView = hlbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(hm.L(2.0f));
        path3 = hlbVar.s;
        canvas.drawPath(path3, paint);
    }
}
