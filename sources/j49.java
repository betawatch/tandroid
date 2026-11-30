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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j49 extends FrameLayout implements qrb {
    public final rb0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final yg2 e;
    private final Path f;
    public final Paint h;
    public final trb n;
    public final int[] r;
    public boolean s;

    public j49(Context context, trb trbVar) {
        super(context);
        this.a = new rb0((trb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = trbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        vsb.X(textView, xrb.G6, trbVar);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 16.0f);
        boolean z = xd6.a0;
        addView(textView, rwe.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        vsb.X(textView2, xrb.z6, trbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = xd6.a0;
        addView(textView2, rwe.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        yg2 yg2Var = new yg2(21, trbVar, getContext());
        this.e = yg2Var;
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(3);
        addView(yg2Var, rwe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = xd6.a0 ? getMeasuredWidth() - hl.M(65.0f) : hl.M(9.0f);
        float M = hl.M(11.33f);
        float M2 = hl.M(56.0f);
        float M3 = hl.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = xrb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            canvas.drawRect(hl.M(xd6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - hl.M(xd6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hl.O(1.66f));
        paint.setColor(xrb.p1(0.85f, xrb.v0(xrb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = xd6.a0 ? hl.O(29.66f) : getMeasuredWidth() - hl.O(24.33f);
        this.f.moveTo(O, measuredHeight - hl.O(5.66f));
        this.f.lineTo((hl.O(5.33f) * (xd6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, hl.O(5.66f) + measuredHeight);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.h.setColor(xrb.p1(0.85f, xrb.v0(xrb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
