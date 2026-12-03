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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e69 extends FrameLayout implements otb {
    public final oc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final di2 e;
    private final Path f;
    public final Paint h;
    public final rtb n;
    public final int[] r;
    public boolean s;

    public e69(Context context, rtb rtbVar) {
        super(context);
        this.a = new oc0((rtb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = rtbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        uub.X(textView, wtb.G6, rtbVar);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 16.0f);
        boolean z = of6.a0;
        addView(textView, sye.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        uub.X(textView2, wtb.z6, rtbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = of6.a0;
        addView(textView2, sye.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        di2 di2Var = new di2(21, rtbVar, getContext());
        this.e = di2Var;
        di2Var.b(-1, wtb.d6, wtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, sye.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = of6.a0 ? getMeasuredWidth() - ol.M(65.0f) : ol.M(9.0f);
        float M = ol.M(11.33f);
        float M2 = ol.M(56.0f);
        float M3 = ol.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = wtb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(ol.M(of6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - ol.M(of6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ol.O(1.66f));
        paint.setColor(wtb.p1(0.85f, wtb.v0(wtb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = of6.a0 ? ol.O(29.66f) : getMeasuredWidth() - ol.O(24.33f);
        this.f.moveTo(O, measuredHeight - ol.O(5.66f));
        this.f.lineTo((ol.O(5.33f) * (of6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, ol.O(5.66f) + measuredHeight);
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.h.setColor(wtb.p1(0.85f, wtb.v0(wtb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
