// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cmb extends TableLayout {
    public final /* synthetic */ trb a;
    public final /* synthetic */ emb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmb(emb embVar, Context context, trb trbVar) {
        super(context);
        this.b = embVar;
        this.a = trbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        emb embVar = this.b;
        RectF rectF = embVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = embVar.s;
        path.rewind();
        path2 = embVar.s;
        path2.addRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = embVar.r;
        paint.setColor(fn2.f(0.1f, xrb.v0(xrb.d7, this.a), -1));
        paint.setStrokeWidth(hl.M(1.0f));
        float height = getHeight() / (embVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = xd6.a0;
        TextView textView = embVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(hl.M(2.0f));
        path3 = embVar.s;
        canvas.drawPath(path3, paint);
    }
}
