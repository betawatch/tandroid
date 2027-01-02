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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uh4 extends FrameLayout implements xue {
    public ValueAnimator H;
    public boolean I;
    public final un J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final nka a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final th4 n;
    public boolean r;
    public final ec6 s;
    public boolean w;
    public float x;
    public xc7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        ave aveVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new un(this, 0L, 420L, q33.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = eve.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i, null, mode);
        imageView.setContentDescription(md6.M0(2131750628, null));
        imageView.setClickable(true);
        addView(imageView, f2i.d(48, 48.0f, (md6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, f2i.d(20, 20.0f, (md6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        nkaVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        fwe.W(nkaVar, eve.A6, null);
        nkaVar.setTextSize(16);
        nkaVar.setMaxLines(1);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        fwe.x(this, drawable, i, null, mode);
        nkaVar.i(drawable);
        int i2 = eve.xi;
        aveVar = ((e) filtersSetupActivity).resourceProvider;
        nkaVar.setEmojiColor(eve.u0(i2, aveVar));
        boolean z = md6.a0;
        addView(nkaVar, f2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        fwe.X(textView, eve.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(md6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = md6.a0;
        addView(textView, f2i.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        ec6 ec6Var = new ec6();
        this.s = ec6Var;
        ec6Var.D = true;
        ec6Var.t = 2.0f;
        int i3 = eve.c6;
        int v0 = eve.v0(null, i3, false);
        ec6Var.g(eve.q1(0.4f, v0), eve.q1(1.0f, v0), eve.q1(0.9f, v0), eve.q1(1.7f, v0));
        int M = pm.M(1.0f);
        ec6Var.x.setStrokeWidth(M);
        ec6Var.j(40.0f);
        th4 th4Var = new th4(this, context, M, (byte) 0);
        this.n = th4Var;
        ec6Var.setCallback(th4Var);
        th4Var.setFocusable(false);
        th4Var.setScaleType(scaleType);
        km9 d0 = eve.d0(v0, 1, -1);
        bwe M2 = fwe.M(i3);
        th4Var.setBackground(d0);
        fwe.j(th4Var, d0, null, M2, null);
        fwe.s(th4Var, i, null, mode);
        th4Var.setContentDescription(md6.M0(2131750627, null));
        th4Var.setVisibility(8);
        th4Var.setImageResource(R.drawable.msg_link_folder);
        fwe.s(th4Var, i, null, mode);
        boolean z3 = md6.a0;
        addView(th4Var, f2i.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        th4Var.setOnClickListener(new af3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        km9 d02 = eve.d0(eve.v0(null, i3, false), 1, -1);
        bwe M3 = fwe.M(i3);
        imageView2.setBackground(d02);
        fwe.j(imageView2, d02, null, M3, null);
        fwe.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(md6.M0(2131754834, null));
        addView(imageView2, f2i.d(40, 40.0f, (md6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public xc7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.J.e(this.I);
        if (e > 0.0f) {
            int v0 = eve.v0(null, eve.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(pm.M(12.0f) * e, 0.0f, pm.M(3.0f), eve.q1(e, 301989888));
            float M = pm.M(8.0f) * e;
            float M2 = pm.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = eve.h0.getAlpha();
            eve.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(62.0f) : 0), getMeasuredHeight() - 1, eve.h0);
            eve.h0.setAlpha(alpha);
        }
        xc7 xc7Var = this.y;
        if (xc7Var != null) {
            boolean z = xc7Var.p;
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
        nka nkaVar = this.a;
        nkaVar.setRightDrawableScale(i);
        nkaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDragging(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar;
        try {
            nka nkaVar = this.a;
            if (nkaVar != null) {
                int i = eve.xi;
                aveVar = ((e) this.L).resourceProvider;
                nkaVar.setEmojiColor(eve.u0(i, aveVar));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
