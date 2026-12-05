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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o79 extends FrameLayout implements evb {
    public final pc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final di2 e;
    private final Path f;
    public final Paint h;
    public final hvb n;
    public final int[] r;
    public boolean s;

    public o79(Context context, hvb hvbVar) {
        super(context);
        this.a = new pc0((hvb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = hvbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        jwb.X(textView, lvb.G6, hvbVar);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 16.0f);
        boolean z = ag6.a0;
        addView(textView, j0f.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        jwb.X(textView2, lvb.z6, hvbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = ag6.a0;
        addView(textView2, j0f.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        di2 di2Var = new di2(21, hvbVar, getContext());
        this.e = di2Var;
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, j0f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = ag6.a0 ? getMeasuredWidth() - pl.M(65.0f) : pl.M(9.0f);
        float M = pl.M(11.33f);
        float M2 = pl.M(56.0f);
        float M3 = pl.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = lvb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = lvb.j0;
            }
            canvas.drawRect(pl.M(ag6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - pl.M(ag6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pl.O(1.66f));
        paint.setColor(lvb.p1(0.85f, lvb.v0(lvb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = ag6.a0 ? pl.O(29.66f) : getMeasuredWidth() - pl.O(24.33f);
        this.f.moveTo(O, measuredHeight - pl.O(5.66f));
        this.f.lineTo((pl.O(5.33f) * (ag6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, pl.O(5.66f) + measuredHeight);
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.h.setColor(lvb.p1(0.85f, lvb.v0(lvb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
