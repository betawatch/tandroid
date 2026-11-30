// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bx extends FrameLayout {
    public final m2a a;
    public final byte b;
    public final byte c;
    public int d;
    public final TextPaint e;
    public final /* synthetic */ o f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(o oVar, Context context) {
        super(context);
        this.f = oVar;
        this.b = (byte) 12;
        this.c = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(hl.M(16.0f));
        m2a m2aVar = new m2a(null, context, false);
        this.a = m2aVar;
        m2aVar.setReportChanges(true);
        m2aVar.setSeparatorsCount(19);
        m2aVar.setDelegate(new o15(this));
        addView(m2aVar, rwe.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = xrb.w0(null, xrb.I6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(qia.V0), getMeasuredWidth() - hl.M(39.0f), hl.M(28.0f), textPaint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.d != size) {
            int i3 = qia.V0;
            byte b = this.b;
            this.a.setProgress((i3 - b) / (this.c - b));
            this.d = size;
        }
    }
}
