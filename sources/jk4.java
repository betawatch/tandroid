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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jk4 extends FrameLayout implements evb {
    public ValueAnimator E;
    public boolean F;
    public final um G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final gta a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ik4 n;
    public boolean r;
    public final gf6 s;
    public boolean w;
    public float x;
    public qg7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        hvb hvbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new um(this, 0L, 420L, j63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = lvb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i, null, mode);
        imageView.setContentDescription(ag6.M0(2131750662, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, j0f.d(48, 48.0f, (ag6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, j0f.d(20, 20.0f, (ag6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(16);
        gtaVar.setMaxLines(1);
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        jwb.x(this, drawable, i, null, mode);
        gtaVar.i(drawable);
        int i2 = lvb.Fi;
        hvbVar = ((e) filtersSetupActivity).resourceProvider;
        gtaVar.setEmojiColor(lvb.v0(i2, hvbVar));
        boolean z = ag6.a0;
        addView(gtaVar, j0f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        jwb.X(textView, lvb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(ag6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = ag6.a0;
        addView(textView, j0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        gf6 gf6Var = new gf6();
        this.s = gf6Var;
        gf6Var.D = true;
        gf6Var.t = 2.0f;
        int i3 = lvb.i6;
        int w0 = lvb.w0(null, i3, false);
        gf6Var.g(lvb.p1(0.4f, w0), lvb.p1(1.0f, w0), lvb.p1(0.9f, w0), lvb.p1(1.7f, w0));
        int M = pl.M(1.0f);
        gf6Var.x.setStrokeWidth(M);
        gf6Var.j(40.0f);
        ik4 ik4Var = new ik4(this, context, M, (byte) 0);
        this.n = ik4Var;
        gf6Var.setCallback(ik4Var);
        ik4Var.setFocusable(false);
        ik4Var.setScaleType(scaleType);
        fg0 f0 = lvb.f0(w0, 1, -1);
        fwb M2 = jwb.M(i3);
        ik4Var.setBackground(f0);
        jwb.j(ik4Var, f0, null, M2, null);
        jwb.s(ik4Var, i, null, mode);
        ik4Var.setContentDescription(ag6.M0(2131750661, null));
        ik4Var.setVisibility(8);
        ik4Var.setImageResource(R.drawable.msg_link_folder);
        jwb.s(ik4Var, i, null, mode);
        boolean z3 = ag6.a0;
        addView(ik4Var, j0f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        ik4Var.setOnClickListener(new kj3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        fg0 f02 = lvb.f0(lvb.w0(null, i3, false), 1, -1);
        fwb M3 = jwb.M(i3);
        imageView2.setBackground(f02);
        jwb.j(imageView2, f02, null, M3, null);
        jwb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(ag6.M0(2131754834, null));
        addView(imageView2, j0f.d(40, 40.0f, (ag6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public qg7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int w0 = lvb.w0(null, lvb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(pl.M(12.0f) * d, 0.0f, pl.M(3.0f), lvb.p1(d, 301989888));
            float M = pl.M(8.0f) * d;
            float M2 = pl.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = lvb.j0.getAlpha();
            lvb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(62.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
            lvb.j0.setAlpha(alpha);
        }
        qg7 qg7Var = this.y;
        if (qg7Var != null) {
            boolean z = qg7Var.p;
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
        gta gtaVar = this.a;
        gtaVar.setRightDrawableScale(i);
        gtaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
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

    @Override // evb
    public final void updateColors() {
        hvb hvbVar;
        try {
            gta gtaVar = this.a;
            if (gtaVar != null) {
                int i = lvb.Fi;
                hvbVar = ((e) this.I).resourceProvider;
                gtaVar.setEmojiColor(lvb.v0(i, hvbVar));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
