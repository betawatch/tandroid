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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class el4 extends FrameLayout implements xxb {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final wva a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final dl4 n;
    public boolean r;
    public final oh6 s;
    public boolean w;
    public float x;
    public ri7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        ayb aybVar;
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
        int i = eyb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.s(imageView, i, null, mode);
        imageView.setContentDescription(ii6.M0(2131750664, null));
        imageView.setClickable(true);
        addView(imageView, j3f.d(48, 48.0f, (ii6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, j3f.d(20, 20.0f, (ii6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        wvaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        gzb.W(wvaVar, eyb.A6, null);
        wvaVar.setTextSize(16);
        wvaVar.setMaxLines(1);
        wvaVar.setGravity((ii6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        gzb.x(this, drawable, i, null, mode);
        wvaVar.i(drawable);
        int i2 = eyb.xi;
        aybVar = ((e) filtersSetupActivity).resourceProvider;
        wvaVar.setEmojiColor(eyb.u0(i2, aybVar));
        boolean z = ii6.a0;
        addView(wvaVar, j3f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        gzb.X(textView, eyb.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(ii6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = ii6.a0;
        addView(textView, j3f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        oh6 oh6Var = new oh6();
        this.s = oh6Var;
        oh6Var.D = true;
        oh6Var.t = 2.0f;
        int i3 = eyb.c6;
        int v0 = eyb.v0(null, i3, false);
        oh6Var.h(eyb.p1(0.4f, v0), eyb.p1(1.0f, v0), eyb.p1(0.9f, v0), eyb.p1(1.7f, v0));
        int M = bm.M(1.0f);
        oh6Var.x.setStrokeWidth(M);
        oh6Var.k(40.0f);
        dl4 dl4Var = new dl4(this, context, M, (byte) 0);
        this.n = dl4Var;
        oh6Var.setCallback(dl4Var);
        dl4Var.setFocusable(false);
        dl4Var.setScaleType(scaleType);
        xv9 c0 = eyb.c0(v0, 1, -1);
        czb M2 = gzb.M(i3);
        dl4Var.setBackground(c0);
        gzb.j(dl4Var, c0, null, M2, null);
        gzb.s(dl4Var, i, null, mode);
        dl4Var.setContentDescription(ii6.M0(2131750663, null));
        dl4Var.setVisibility(8);
        dl4Var.setImageResource(R.drawable.msg_link_folder);
        gzb.s(dl4Var, i, null, mode);
        boolean z3 = ii6.a0;
        addView(dl4Var, j3f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        dl4Var.setOnClickListener(new vh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        xv9 c02 = eyb.c0(eyb.v0(null, i3, false), 1, -1);
        czb M3 = gzb.M(i3);
        imageView2.setBackground(c02);
        gzb.j(imageView2, c02, null, M3, null);
        gzb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(ii6.M0(2131754834, null));
        addView(imageView2, j3f.d(40, 40.0f, (ii6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ri7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int v0 = eyb.v0(null, eyb.X5, false);
            Paint paint = this.H;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(bm.M(12.0f) * d, 0.0f, bm.M(3.0f), eyb.p1(d, 301989888));
            float M = bm.M(8.0f) * d;
            float M2 = bm.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = eyb.h0.getAlpha();
            eyb.h0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(62.0f) : 0), getMeasuredHeight() - 1, eyb.h0);
            eyb.h0.setAlpha(alpha);
        }
        ri7 ri7Var = this.y;
        if (ri7Var != null) {
            boolean z = ri7Var.p;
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
        wva wvaVar = this.a;
        wvaVar.setRightDrawableScale(i);
        wvaVar.invalidate();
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

    @Override // xxb
    public final void updateColors() {
        ayb aybVar;
        try {
            wva wvaVar = this.a;
            if (wvaVar != null) {
                int i = eyb.xi;
                aybVar = ((e) this.I).resourceProvider;
                wvaVar.setEmojiColor(eyb.u0(i, aybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
