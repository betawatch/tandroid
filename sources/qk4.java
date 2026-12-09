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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qk4 extends FrameLayout implements fwb {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final qua a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final pk4 n;
    public boolean r;
    public final qg6 s;
    public boolean w;
    public float x;
    public di7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        iwb iwbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new gn(this, 0L, 420L, t63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = nwb.Ji;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i, null, mode);
        imageView.setContentDescription(kh6.M0(2131750663, null));
        imageView.setClickable(true);
        addView(imageView, k1f.d(48, 48.0f, (kh6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, k1f.d(20, 20.0f, (kh6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        qua quaVar = new qua(context);
        this.a = quaVar;
        quaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setTextSize(16);
        quaVar.setMaxLines(1);
        quaVar.setGravity((kh6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        lxb.x(this, drawable, i, null, mode);
        quaVar.i(drawable);
        int i2 = nwb.Di;
        iwbVar = ((e) filtersSetupActivity).resourceProvider;
        quaVar.setEmojiColor(nwb.w0(i2, iwbVar));
        boolean z = kh6.a0;
        addView(quaVar, k1f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        lxb.X(textView, nwb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(kh6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = kh6.a0;
        addView(textView, k1f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        qg6 qg6Var = new qg6();
        this.s = qg6Var;
        qg6Var.D = true;
        qg6Var.t = 2.0f;
        int i3 = nwb.i6;
        int x0 = nwb.x0(null, i3, false);
        qg6Var.g(nwb.r1(0.4f, x0), nwb.r1(1.0f, x0), nwb.r1(0.9f, x0), nwb.r1(1.7f, x0));
        int M = bm.M(1.0f);
        qg6Var.x.setStrokeWidth(M);
        qg6Var.j(40.0f);
        pk4 pk4Var = new pk4(this, context, M, (byte) 0);
        this.n = pk4Var;
        qg6Var.setCallback(pk4Var);
        pk4Var.setFocusable(false);
        pk4Var.setScaleType(scaleType);
        pg0 f0 = nwb.f0(x0, 1, -1);
        hxb M2 = lxb.M(i3);
        pk4Var.setBackground(f0);
        lxb.j(pk4Var, f0, null, M2, null);
        lxb.s(pk4Var, i, null, mode);
        pk4Var.setContentDescription(kh6.M0(2131750662, null));
        pk4Var.setVisibility(8);
        pk4Var.setImageResource(R.drawable.msg_link_folder);
        lxb.s(pk4Var, i, null, mode);
        boolean z3 = kh6.a0;
        addView(pk4Var, k1f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        pk4Var.setOnClickListener(new kh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        pg0 f02 = nwb.f0(nwb.x0(null, i3, false), 1, -1);
        hxb M3 = lxb.M(i3);
        imageView2.setBackground(f02);
        lxb.j(imageView2, f02, null, M3, null);
        lxb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(kh6.M0(2131754834, null));
        addView(imageView2, k1f.d(40, 40.0f, (kh6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public di7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int x0 = nwb.x0(null, nwb.d6, false);
            Paint paint = this.H;
            paint.setColor(x0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(bm.M(12.0f) * d, 0.0f, bm.M(3.0f), nwb.r1(d, 301989888));
            float M = bm.M(8.0f) * d;
            float M2 = bm.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = nwb.j0.getAlpha();
            nwb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(62.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
            nwb.j0.setAlpha(alpha);
        }
        di7 di7Var = this.y;
        if (di7Var != null) {
            boolean z = di7Var.p;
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
        qua quaVar = this.a;
        quaVar.setRightDrawableScale(i);
        quaVar.invalidate();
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

    @Override // fwb
    public final void updateColors() {
        iwb iwbVar;
        try {
            qua quaVar = this.a;
            if (quaVar != null) {
                int i = nwb.Di;
                iwbVar = ((e) this.I).resourceProvider;
                quaVar.setEmojiColor(nwb.w0(i, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
