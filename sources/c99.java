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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c99 extends FrameLayout implements fwb {
    public final zc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final mi2 e;
    private final Path f;
    public final Paint h;
    public final iwb n;
    public final int[] r;
    public boolean s;

    public c99(Context context, iwb iwbVar) {
        super(context);
        this.a = new zc0((iwb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = iwbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        lxb.X(textView, nwb.G6, iwbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = kh6.a0;
        addView(textView, k1f.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        lxb.X(textView2, nwb.z6, iwbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = kh6.a0;
        addView(textView2, k1f.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        mi2 mi2Var = new mi2(21, iwbVar, getContext());
        this.e = mi2Var;
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, k1f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = kh6.a0 ? getMeasuredWidth() - bm.M(65.0f) : bm.M(9.0f);
        float M = bm.M(11.33f);
        float M2 = bm.M(56.0f);
        float M3 = bm.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = nwb.V0("paintDivider", this.n);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            canvas.drawRect(bm.M(kh6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - bm.M(kh6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), V0);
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
        paint.setColor(nwb.r1(0.85f, nwb.w0(nwb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = kh6.a0 ? bm.O(29.66f) : getMeasuredWidth() - bm.O(24.33f);
        this.f.moveTo(O, measuredHeight - bm.O(5.66f));
        this.f.lineTo((bm.O(5.33f) * (kh6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, bm.O(5.66f) + measuredHeight);
    }

    @Override // fwb
    public final void updateColors() {
        try {
            this.h.setColor(nwb.r1(0.85f, nwb.w0(nwb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
