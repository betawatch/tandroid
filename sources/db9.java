// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class db9 extends FrameLayout implements rle {
    public final sd0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final ki2 e;
    private final Path f;
    public final Paint h;
    public final ule n;
    public final int[] r;
    public boolean s;

    public db9(Context context, ule uleVar) {
        super(context);
        this.a = new sd0((ule) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = uleVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        ane.X(textView, yle.A6, uleVar);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = fj6.a0;
        addView(textView, euh.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        ane.X(textView2, yle.t6, uleVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = fj6.a0;
        addView(textView2, euh.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        ki2 ki2Var = new ki2(21, uleVar, getContext());
        this.e = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        addView(ki2Var, euh.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = fj6.a0 ? getMeasuredWidth() - nm.M(65.0f) : nm.M(9.0f);
        float M = nm.M(11.33f);
        float M2 = nm.M(56.0f);
        float M3 = nm.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = yle.V0(this.n);
            if (V0 == null) {
                V0 = yle.h0;
            }
            canvas.drawRect(nm.M(fj6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - nm.M(fj6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(nm.O(1.66f));
        paint.setColor(yle.q1(0.85f, yle.u0(yle.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = fj6.a0 ? nm.O(29.66f) : getMeasuredWidth() - nm.O(24.33f);
        this.f.moveTo(O, measuredHeight - nm.O(5.66f));
        this.f.lineTo((nm.O(5.33f) * (fj6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, nm.O(5.66f) + measuredHeight);
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.h.setColor(yle.q1(0.85f, yle.u0(yle.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
