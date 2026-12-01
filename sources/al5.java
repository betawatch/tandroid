// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class al5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final ysb a;
    public final lm b;
    public final lm c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public al5(Context context, ysb ysbVar) {
        super(context);
        final byte b = 1;
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = ysbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        final byte b2 = 0;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, uxe.x(-1, -1, 8388611));
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setTypeface(gl.o());
        lm lmVar = new lm(new Runnable(this) { // from class: zk5
            public final /* synthetic */ al5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                al5 al5Var = this.b;
                switch (b3) {
                    case 0:
                        al5Var.invalidate();
                        LinearLayout linearLayout2 = al5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        al5Var.invalidate();
                        LinearLayout linearLayout3 = al5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.b = lmVar;
        lmVar.g = 180L;
        lm lmVar2 = new lm(new Runnable(this) { // from class: zk5
            public final /* synthetic */ al5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                int i = 0;
                al5 al5Var = this.b;
                switch (b3) {
                    case 0:
                        al5Var.invalidate();
                        LinearLayout linearLayout2 = al5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        al5Var.invalidate();
                        LinearLayout linearLayout3 = al5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.c = lmVar2;
        lmVar2.g = 180L;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
    }

    public final void a(int i, boolean z) {
        this.n = i;
        LinearLayout linearLayout = this.d;
        boolean z2 = !z;
        this.b.e(z2, linearLayout.getChildAt(i).getLeft());
        this.c.e(z2, linearLayout.getChildAt(i).getRight());
    }

    public final void b(ArrayList arrayList, pi7 pi7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            sb sbVar = new sb(getContext(), (byte) 16);
            sbVar.setDrawingCacheEnabled(false);
            sbVar.setOnClickListener(new zd((Object) this, i, (Object) pi7Var, (byte) 8));
            sbVar.setPadding(gl.M(12.0f), gl.M(5.0f), gl.M(12.0f), gl.M(5.0f));
            LinearLayout.LayoutParams o = uxe.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = gl.M(4.0f);
            }
            sbVar.b = new spb(charSequence, this.f);
            linearLayout.addView(sbVar, o);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float c = this.b.c();
        float c2 = this.c.c();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = w;
        rectF.set(c, 0.0f, c2, measuredHeight);
        this.r.rewind();
        Path path = this.r;
        float M = gl.M(13.0f);
        float M2 = gl.M(13.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        this.r.close();
        this.s.rewind();
        Path path2 = this.s;
        LinearLayout linearLayout = this.d;
        path2.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        ysb ysbVar = this.a;
        int p1 = z ? ctb.p1(0.1f, ctb.v0(ctb.Fi, ysbVar)) : ctb.v0(ctb.y6, ysbVar) & 520093695;
        Paint paint = this.e;
        paint.setColor(p1);
        canvas.drawPath(this.r, paint);
        int v0 = ctb.v0(ctb.y6, ysbVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(v0);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        textPaint.setColor(this.h ? ctb.v0(ctb.Fi, ysbVar) : ctb.v0(ctb.Y8, ysbVar));
        canvas.save();
        canvas.clipPath(this.r);
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View childAt = linearLayout.getChildAt(i);
            if (rectF.right >= childAt.getLeft() && rectF.left <= childAt.getRight()) {
                canvas.save();
                canvas.translate(childAt.getLeft(), childAt.getTop());
                childAt.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a(this.n, false);
    }

    public void setAccent(boolean z) {
        this.h = z;
    }
}
