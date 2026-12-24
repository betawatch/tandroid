// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uub extends TableLayout {
    public final /* synthetic */ k0c a;
    public final /* synthetic */ wub b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uub(wub wubVar, Context context, k0c k0cVar) {
        super(context);
        this.b = wubVar;
        this.a = k0cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        wub wubVar = this.b;
        RectF rectF = wubVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = wubVar.s;
        path.rewind();
        path2 = wubVar.s;
        path2.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = wubVar.r;
        paint.setColor(fp2.f(0.1f, p0c.u0(p0c.X6, this.a), -1));
        paint.setStrokeWidth(bm.M(1.0f));
        float height = getHeight() / (wubVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = wi6.a0;
        TextView textView = wubVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(bm.M(2.0f));
        path3 = wubVar.s;
        canvas.drawPath(path3, paint);
    }
}
