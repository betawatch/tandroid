// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ks0 extends TextView {
    public final /* synthetic */ byte a;
    public final Paint b;
    public final /* synthetic */ ave c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(Context context, ave aveVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = aveVar;
                super(context);
                this.b = new Paint(1);
                break;
            default:
                this.c = aveVar;
                this.b = new Paint(1);
                break;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        ave aveVar = this.c;
        switch (b) {
            case 0:
                int M = pm.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, pm.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    int q1 = eve.q1(0.45f, eve.u0(eve.s6, aveVar));
                    Paint paint = this.b;
                    paint.setColor(q1);
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + pm.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + pm.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                break;
            default:
                int q12 = eve.q1(0.8f, eve.u0(eve.t6, aveVar));
                Paint paint2 = this.b;
                paint2.setColor(q12);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout2 = getLayout();
                int i = 0;
                for (int i2 = 0; i2 < layout2.getLineCount(); i2++) {
                    i = Math.max(i, (int) layout2.getLineWidth(i2));
                }
                float f5 = i / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f5) - pm.M(8.0f), height, paint2);
                canvas.drawLine((getWidth() / 2.0f) + f5 + pm.M(8.0f), height, getWidth(), height, paint2);
                super.dispatchDraw(canvas);
                break;
        }
    }
}
