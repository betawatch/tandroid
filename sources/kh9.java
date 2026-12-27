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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kh9 extends FrameLayout implements ypd {
    public final je0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final vk2 e;
    private final Path f;
    public final Paint h;
    public final bqd n;
    public final int[] r;
    public boolean s;

    public kh9(Context context, bqd bqdVar) {
        super(context);
        this.a = new je0((bqd) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = bqdVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        hrd.X(textView, fqd.A6, bqdVar);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        boolean z = oo6.a0;
        addView(textView, hyg.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        hrd.X(textView2, fqd.t6, bqdVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = oo6.a0;
        addView(textView2, hyg.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        vk2 vk2Var = new vk2(21, bqdVar, getContext());
        this.e = vk2Var;
        vk2Var.b(-1, fqd.X5, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(3);
        addView(vk2Var, hyg.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = oo6.a0 ? getMeasuredWidth() - an.M(65.0f) : an.M(9.0f);
        float M = an.M(11.33f);
        float M2 = an.M(56.0f);
        float M3 = an.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = fqd.V0(this.n);
            if (V0 == null) {
                V0 = fqd.h0;
            }
            canvas.drawRect(an.M(oo6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - an.M(oo6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(an.O(1.66f));
        paint.setColor(fqd.q1(0.85f, fqd.u0(fqd.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = oo6.a0 ? an.O(29.66f) : getMeasuredWidth() - an.O(24.33f);
        this.f.moveTo(O, measuredHeight - an.O(5.66f));
        this.f.lineTo((an.O(5.33f) * (oo6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, an.O(5.66f) + measuredHeight);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.h.setColor(fqd.q1(0.85f, fqd.u0(fqd.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
