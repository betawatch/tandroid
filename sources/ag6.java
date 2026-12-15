// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ag6 extends TextView {
    public int a;
    public final jp3 b;

    public ag6(Context context) {
        super(context);
        this.a = -1;
        this.b = new jp3((byte) 8);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.a;
        if (i < 0) {
            i = getLayout() == null ? 0 : (int) getLayout().getLineWidth(0);
            this.a = i;
        }
        if (i <= bm.M(100.0f)) {
            super.onDraw(canvas);
            return;
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        RectF rectF = bm.P;
        rectF.set(getWidth() - bm.M(15.0f), 0.0f, getWidth(), getHeight());
        this.b.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_31), i2);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.a = -1;
    }
}
