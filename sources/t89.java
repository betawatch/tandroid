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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t89 extends FrameLayout implements bwb {
    public final zc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final mi2 e;
    private final Path f;
    public final Paint h;
    public final ewb n;
    public final int[] r;
    public boolean s;

    public t89(Context context, ewb ewbVar) {
        super(context);
        this.a = new zc0((ewb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = ewbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        hxb.X(textView, jwb.G6, ewbVar);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 16.0f);
        boolean z = jh6.a0;
        addView(textView, b1f.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        hxb.X(textView2, jwb.z6, ewbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = jh6.a0;
        addView(textView2, b1f.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        mi2 mi2Var = new mi2(21, ewbVar, getContext());
        this.e = mi2Var;
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, b1f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = jh6.a0 ? getMeasuredWidth() - am.M(65.0f) : am.M(9.0f);
        float M = am.M(11.33f);
        float M2 = am.M(56.0f);
        float M3 = am.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = jwb.V0("paintDivider", this.n);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            canvas.drawRect(am.M(jh6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - am.M(jh6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(am.O(1.66f));
        paint.setColor(jwb.r1(0.85f, jwb.w0(jwb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = jh6.a0 ? am.O(29.66f) : getMeasuredWidth() - am.O(24.33f);
        this.f.moveTo(O, measuredHeight - am.O(5.66f));
        this.f.lineTo((am.O(5.33f) * (jh6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, am.O(5.66f) + measuredHeight);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.h.setColor(jwb.r1(0.85f, jwb.w0(jwb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
