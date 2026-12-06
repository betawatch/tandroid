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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class im5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final nvb a;
    public final zm b;
    public final zm c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public im5(Context context, nvb nvbVar) {
        super(context);
        final byte b = 1;
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = nvbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        final byte b2 = 0;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, n0f.x(-1, -1, 8388611));
        textPaint.setTextSize(ul.M(13.0f));
        textPaint.setTypeface(ul.o());
        zm zmVar = new zm(new Runnable(this) { // from class: hm5
            public final /* synthetic */ im5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                im5 im5Var = this.b;
                switch (b3) {
                    case 0:
                        im5Var.invalidate();
                        LinearLayout linearLayout2 = im5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        im5Var.invalidate();
                        LinearLayout linearLayout3 = im5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.b = zmVar;
        zmVar.g = 180L;
        zm zmVar2 = new zm(new Runnable(this) { // from class: hm5
            public final /* synthetic */ im5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                int i = 0;
                im5 im5Var = this.b;
                switch (b3) {
                    case 0:
                        im5Var.invalidate();
                        LinearLayout linearLayout2 = im5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        im5Var.invalidate();
                        LinearLayout linearLayout3 = im5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.c = zmVar2;
        zmVar2.g = 180L;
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

    public final void b(ArrayList arrayList, zj7 zj7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            vb vbVar = new vb(getContext(), (byte) 16);
            vbVar.setDrawingCacheEnabled(false);
            vbVar.setOnClickListener(new oe((Object) this, i, (Object) zj7Var, (byte) 8));
            vbVar.setPadding(ul.M(12.0f), ul.M(5.0f), ul.M(12.0f), ul.M(5.0f));
            LinearLayout.LayoutParams o = n0f.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = ul.M(4.0f);
            }
            vbVar.b = new hsb(charSequence, this.f);
            linearLayout.addView(vbVar, o);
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
        float M = ul.M(13.0f);
        float M2 = ul.M(13.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        this.r.close();
        this.s.rewind();
        Path path2 = this.s;
        LinearLayout linearLayout = this.d;
        path2.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        nvb nvbVar = this.a;
        int r1 = z ? svb.r1(0.1f, svb.w0(svb.Di, nvbVar)) : svb.w0(svb.y6, nvbVar) & 520093695;
        Paint paint = this.e;
        paint.setColor(r1);
        canvas.drawPath(this.r, paint);
        int w0 = svb.w0(svb.y6, nvbVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        textPaint.setColor(this.h ? svb.w0(svb.Di, nvbVar) : svb.w0(svb.Y8, nvbVar));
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
