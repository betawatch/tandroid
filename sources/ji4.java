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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ji4 extends FrameLayout implements tqb {
    public ValueAnimator E;
    public boolean F;
    public final mn G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final yoa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ii4 n;
    public boolean r;
    public final uc6 s;
    public boolean w;
    public float x;
    public ee7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        wqb wqbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new mn(this, 0L, 420L, r53.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = brb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i, null, mode);
        imageView.setContentDescription(nd6.M0(2131750638, null));
        imageView.setClickable(true);
        addView(imageView, dve.d(48, 48.0f, (nd6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, dve.d(20, 20.0f, (nd6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(16);
        yoaVar.setMaxLines(1);
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        asb.x(this, drawable, i, null, mode);
        yoaVar.i(drawable);
        int i2 = brb.Fi;
        wqbVar = ((e) filtersSetupActivity).resourceProvider;
        yoaVar.setEmojiColor(brb.v0(i2, wqbVar));
        boolean z = nd6.a0;
        addView(yoaVar, dve.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        asb.X(textView, brb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(nd6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = nd6.a0;
        addView(textView, dve.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        uc6 uc6Var = new uc6();
        this.s = uc6Var;
        uc6Var.D = true;
        uc6Var.t = 2.0f;
        int i3 = brb.i6;
        int w0 = brb.w0(null, i3, false);
        uc6Var.g(brb.p1(0.4f, w0), brb.p1(1.0f, w0), brb.p1(0.9f, w0), brb.p1(1.7f, w0));
        int L = hm.L(1.0f);
        uc6Var.x.setStrokeWidth(L);
        uc6Var.j(40.0f);
        ii4 ii4Var = new ii4(this, context, L, (byte) 0);
        this.n = ii4Var;
        uc6Var.setCallback(ii4Var);
        ii4Var.setFocusable(false);
        ii4Var.setScaleType(scaleType);
        hg0 f0 = brb.f0(w0, 1, -1);
        wrb M = asb.M(i3);
        ii4Var.setBackground(f0);
        asb.j(ii4Var, f0, null, M, null);
        asb.s(ii4Var, i, null, mode);
        ii4Var.setContentDescription(nd6.M0(2131750637, null));
        ii4Var.setVisibility(8);
        ii4Var.setImageResource(R.drawable.msg_link_folder);
        asb.s(ii4Var, i, null, mode);
        boolean z3 = nd6.a0;
        addView(ii4Var, dve.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        ii4Var.setOnClickListener(new jg3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        hg0 f02 = brb.f0(brb.w0(null, i3, false), 1, -1);
        wrb M2 = asb.M(i3);
        imageView2.setBackground(f02);
        asb.j(imageView2, f02, null, M2, null);
        asb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(nd6.M0(2131754834, null));
        addView(imageView2, dve.d(40, 40.0f, (nd6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ee7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int w0 = brb.w0(null, brb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(hm.L(12.0f) * d, 0.0f, hm.L(3.0f), brb.p1(d, 301989888));
            float L = hm.L(8.0f) * d;
            float L2 = hm.L(12.0f) * d;
            canvas.drawRoundRect(L, 0.0f, getWidth() - L, getHeight(), L2, L2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = brb.j0.getAlpha();
            brb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(62.0f) : 0), getMeasuredHeight() - 1, brb.j0);
            brb.j0.setAlpha(alpha);
        }
        ee7 ee7Var = this.y;
        if (ee7Var != null) {
            boolean z = ee7Var.p;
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
        yoa yoaVar = this.a;
        yoaVar.setRightDrawableScale(i);
        yoaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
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

    @Override // tqb
    public final void updateColors() {
        wqb wqbVar;
        try {
            yoa yoaVar = this.a;
            if (yoaVar != null) {
                int i = brb.Fi;
                wqbVar = ((e) this.I).resourceProvider;
                yoaVar.setEmojiColor(brb.v0(i, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
