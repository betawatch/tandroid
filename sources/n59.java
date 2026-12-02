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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n59 extends FrameLayout implements xsb {
    public final bc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final qh2 e;
    private final Path f;
    public final Paint h;
    public final atb n;
    public final int[] r;
    public boolean s;

    public n59(Context context, atb atbVar) {
        super(context);
        this.a = new bc0((atb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = atbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        cub.X(textView, etb.G6, atbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        boolean z = ue6.a0;
        addView(textView, vxe.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        cub.X(textView2, etb.z6, atbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = ue6.a0;
        addView(textView2, vxe.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        qh2 qh2Var = new qh2(21, atbVar, getContext());
        this.e = qh2Var;
        qh2Var.b(-1, etb.d6, etb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, vxe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ue6.a0 ? getMeasuredWidth() - gl.M(65.0f) : gl.M(9.0f);
        float M = gl.M(11.33f);
        float M2 = gl.M(56.0f);
        float M3 = gl.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = etb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = etb.j0;
            }
            canvas.drawRect(gl.M(ue6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - gl.M(ue6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(gl.O(1.66f));
        paint.setColor(etb.p1(0.85f, etb.v0(etb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = ue6.a0 ? gl.O(29.66f) : getMeasuredWidth() - gl.O(24.33f);
        this.f.moveTo(O, measuredHeight - gl.O(5.66f));
        this.f.lineTo((gl.O(5.33f) * (ue6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, gl.O(5.66f) + measuredHeight);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.h.setColor(etb.p1(0.85f, etb.v0(etb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
