// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bl4 extends FrameLayout implements oxb {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final sva a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final al4 n;
    public boolean r;
    public final lh6 s;
    public boolean w;
    public float x;
    public ni7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        rxb rxbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new gn(this, 0L, 420L, f73.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = vxb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.s(imageView, i, null, mode);
        imageView.setContentDescription(fi6.M0(2131750664, null));
        imageView.setClickable(true);
        addView(imageView, x2f.d(48, 48.0f, (fi6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, x2f.d(20, 20.0f, (fi6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        sva svaVar = new sva(context);
        this.a = svaVar;
        svaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        xyb.W(svaVar, vxb.A6, null);
        svaVar.setTextSize(16);
        svaVar.setMaxLines(1);
        svaVar.setGravity((fi6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        xyb.x(this, drawable, i, null, mode);
        svaVar.i(drawable);
        int i2 = vxb.xi;
        rxbVar = ((e) filtersSetupActivity).resourceProvider;
        svaVar.setEmojiColor(vxb.u0(i2, rxbVar));
        boolean z = fi6.a0;
        addView(svaVar, x2f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        xyb.X(textView, vxb.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(fi6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = fi6.a0;
        addView(textView, x2f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        lh6 lh6Var = new lh6();
        this.s = lh6Var;
        lh6Var.D = true;
        lh6Var.t = 2.0f;
        int i3 = vxb.c6;
        int v0 = vxb.v0(null, i3, false);
        lh6Var.h(vxb.p1(0.4f, v0), vxb.p1(1.0f, v0), vxb.p1(0.9f, v0), vxb.p1(1.7f, v0));
        int M = bm.M(1.0f);
        lh6Var.x.setStrokeWidth(M);
        lh6Var.k(40.0f);
        al4 al4Var = new al4(this, context, M, (byte) 0);
        this.n = al4Var;
        lh6Var.setCallback(al4Var);
        al4Var.setFocusable(false);
        al4Var.setScaleType(scaleType);
        tv9 c0 = vxb.c0(v0, 1, -1);
        tyb M2 = xyb.M(i3);
        al4Var.setBackground(c0);
        xyb.j(al4Var, c0, null, M2, null);
        xyb.s(al4Var, i, null, mode);
        al4Var.setContentDescription(fi6.M0(2131750663, null));
        al4Var.setVisibility(8);
        al4Var.setImageResource(R.drawable.msg_link_folder);
        xyb.s(al4Var, i, null, mode);
        boolean z3 = fi6.a0;
        addView(al4Var, x2f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        al4Var.setOnClickListener(new vh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        tv9 c02 = vxb.c0(vxb.v0(null, i3, false), 1, -1);
        tyb M3 = xyb.M(i3);
        imageView2.setBackground(c02);
        xyb.j(imageView2, c02, null, M3, null);
        xyb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(fi6.M0(2131754834, null));
        addView(imageView2, x2f.d(40, 40.0f, (fi6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ni7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int v0 = vxb.v0(null, vxb.X5, false);
            Paint paint = this.H;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(bm.M(12.0f) * d, 0.0f, bm.M(3.0f), vxb.p1(d, 301989888));
            float M = bm.M(8.0f) * d;
            float M2 = bm.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = vxb.h0.getAlpha();
            vxb.h0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(fi6.a0 ? 0.0f : bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(62.0f) : 0), getMeasuredHeight() - 1, vxb.h0);
            vxb.h0.setAlpha(alpha);
        }
        ni7 ni7Var = this.y;
        if (ni7Var != null) {
            boolean z = ni7Var.p;
            float f = this.x;
            if (z) {
                if (f != 1.0f) {
                    this.x = f + 0.10666667f;
                    invalidate();
                }
            } else if (f != 0.0f) {
                this.x = f - 0.10666667f;
                invalidate();
            }
        }
        float i = Utilities.i(this.x, 1.0f, 0.0f);
        this.x = i;
        sva svaVar = this.a;
        svaVar.setRightDrawableScale(i);
        svaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDragging(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override // oxb
    public final void updateColors() {
        rxb rxbVar;
        try {
            sva svaVar = this.a;
            if (svaVar != null) {
                int i = vxb.xi;
                rxbVar = ((e) this.I).resourceProvider;
                svaVar.setEmojiColor(vxb.u0(i, rxbVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
