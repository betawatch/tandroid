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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k39 extends FrameLayout implements tqb {
    public final rc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final vh2 e;
    private final Path f;
    public final Paint h;
    public final wqb n;
    public final int[] r;
    public boolean s;

    public k39(Context context, wqb wqbVar) {
        super(context);
        this.a = new rc0((wqb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = wqbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        asb.X(textView, brb.G6, wqbVar);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = nd6.a0;
        addView(textView, dve.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        asb.X(textView2, brb.z6, wqbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = nd6.a0;
        addView(textView2, dve.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, getContext());
        this.e = vh2Var;
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        addView(vh2Var, dve.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = nd6.a0 ? getMeasuredWidth() - hm.L(65.0f) : hm.L(9.0f);
        float L = hm.L(11.33f);
        float L2 = hm.L(56.0f);
        float L3 = hm.L(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, L, L2, L3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = brb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = brb.j0;
            }
            canvas.drawRect(hm.L(nd6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - hm.L(nd6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hm.N(1.66f));
        paint.setColor(brb.p1(0.85f, brb.v0(brb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float N = nd6.a0 ? hm.N(29.66f) : getMeasuredWidth() - hm.N(24.33f);
        this.f.moveTo(N, measuredHeight - hm.N(5.66f));
        this.f.lineTo((hm.N(5.33f) * (nd6.a0 ? -1 : 1)) + N, measuredHeight);
        this.f.lineTo(N, hm.N(5.66f) + measuredHeight);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.h.setColor(brb.p1(0.85f, brb.v0(brb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
