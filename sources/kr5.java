// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.TypedValue;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class kr5 extends EditTextBoldCursor {
    public final TextPaint Q1;
    public String R1;
    public final Rect S1;

    public kr5(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.Q1 = textPaint;
        this.S1 = new Rect();
        textPaint.setColor(j6c.v0(null, j6c.B6, false));
    }

    public String getHintText() {
        return this.R1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.R1 != null && length() < this.R1.length()) {
            int i = 0;
            float f = 0.0f;
            while (i < this.R1.length()) {
                int length = length();
                TextPaint textPaint = this.Q1;
                float measureText = i < length ? getPaint().measureText(getText(), i, i + 1) : textPaint.measureText(this.R1, i, i + 1);
                if (i < length()) {
                    f += measureText;
                    canvas2 = canvas;
                } else {
                    int color = textPaint.getColor();
                    canvas.save();
                    String str = this.R1;
                    textPaint.getTextBounds(str, 0, str.length(), this.S1);
                    B(i);
                    canvas2 = canvas;
                    canvas2.drawText(this.R1, i, i + 1, f, (r5.height() + getHeight()) / 2.0f, (Paint) textPaint);
                    f += measureText;
                    canvas2.restore();
                    textPaint.setColor(color);
                }
                i++;
                canvas = canvas2;
            }
        }
        super.onDraw(canvas);
    }

    @Override // pz3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        invalidate();
    }

    public void setHintText(String str) {
        this.R1 = str;
        invalidate();
        setText(getText());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.Q1.setTextSize(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
    }

    public void B(int i) {
    }
}
