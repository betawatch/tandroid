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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pi9 extends FrameLayout implements e8c {
    public final le0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final fl2 e;
    private final Path f;
    public final Paint h;
    public final h8c n;
    public final int[] r;
    public boolean s;

    public pi9(Context context, h8c h8cVar) {
        super(context);
        this.a = new le0((h8c) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = h8cVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        n9c.X(textView, l8c.A6, h8cVar);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        boolean z = xo6.a0;
        addView(textView, mgf.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        n9c.X(textView2, l8c.t6, h8cVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = xo6.a0;
        addView(textView2, mgf.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        fl2 fl2Var = new fl2(21, h8cVar, getContext());
        this.e = fl2Var;
        fl2Var.b(-1, l8c.X5, l8c.e7);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(3);
        addView(fl2Var, mgf.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = xo6.a0 ? getMeasuredWidth() - cn.M(65.0f) : cn.M(9.0f);
        float M = cn.M(11.33f);
        float M2 = cn.M(56.0f);
        float M3 = cn.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = l8c.V0(this.n);
            if (V0 == null) {
                V0 = l8c.h0;
            }
            canvas.drawRect(cn.M(xo6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - cn.M(xo6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cn.O(1.66f));
        paint.setColor(l8c.q1(0.85f, l8c.u0(l8c.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = xo6.a0 ? cn.O(29.66f) : getMeasuredWidth() - cn.O(24.33f);
        this.f.moveTo(O, measuredHeight - cn.O(5.66f));
        this.f.lineTo((cn.O(5.33f) * (xo6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, cn.O(5.66f) + measuredHeight);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.h.setColor(l8c.q1(0.85f, l8c.u0(l8c.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
