// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cob extends TableLayout {
    public final /* synthetic */ stb a;
    public final /* synthetic */ eob b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cob(eob eobVar, Context context, stb stbVar) {
        super(context);
        this.b = eobVar;
        this.a = stbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        eob eobVar = this.b;
        RectF rectF = eobVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = eobVar.s;
        path.rewind();
        path2 = eobVar.s;
        path2.addRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = eobVar.r;
        paint.setColor(mo2.f(0.1f, wtb.v0(wtb.d7, this.a), -1));
        paint.setStrokeWidth(pl.M(1.0f));
        float height = getHeight() / (eobVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = qf6.a0;
        TextView textView = eobVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(pl.M(2.0f));
        path3 = eobVar.s;
        canvas.drawPath(path3, paint);
    }
}
