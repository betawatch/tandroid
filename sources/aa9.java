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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aa9 extends FrameLayout implements zxb {
    public final ad0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final yi2 e;
    private final Path f;
    public final Paint h;
    public final cyb n;
    public final int[] r;
    public boolean s;

    public aa9(Context context, cyb cybVar) {
        super(context);
        this.a = new ad0((cyb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = cybVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        izb.X(textView, gyb.A6, cybVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = ki6.a0;
        addView(textView, l3f.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        izb.X(textView2, gyb.t6, cybVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = ki6.a0;
        addView(textView2, l3f.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        yi2 yi2Var = new yi2(21, cybVar, getContext());
        this.e = yi2Var;
        yi2Var.b(-1, gyb.X5, gyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, l3f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ki6.a0 ? getMeasuredWidth() - bm.M(65.0f) : bm.M(9.0f);
        float M = bm.M(11.33f);
        float M2 = bm.M(56.0f);
        float M3 = bm.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint T0 = gyb.T0(this.n);
            if (T0 == null) {
                T0 = gyb.h0;
            }
            canvas.drawRect(bm.M(ki6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - bm.M(ki6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(gyb.p1(0.85f, gyb.u0(gyb.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = ki6.a0 ? bm.O(29.66f) : getMeasuredWidth() - bm.O(24.33f);
        this.f.moveTo(O, measuredHeight - bm.O(5.66f));
        this.f.lineTo((bm.O(5.33f) * (ki6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, bm.O(5.66f) + measuredHeight);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.h.setColor(gyb.p1(0.85f, gyb.u0(gyb.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
