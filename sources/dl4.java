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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dl4 extends FrameLayout implements vxb {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final vva a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final cl4 n;
    public boolean r;
    public final nh6 s;
    public boolean w;
    public float x;
    public qi7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        yxb yxbVar;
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
        int i = cyb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.s(imageView, i, null, mode);
        imageView.setContentDescription(hi6.M0(2131750664, null));
        imageView.setClickable(true);
        addView(imageView, h3f.d(48, 48.0f, (hi6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, h3f.d(20, 20.0f, (hi6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        vvaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        ezb.W(vvaVar, cyb.A6, null);
        vvaVar.setTextSize(16);
        vvaVar.setMaxLines(1);
        vvaVar.setGravity((hi6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        ezb.x(this, drawable, i, null, mode);
        vvaVar.i(drawable);
        int i2 = cyb.xi;
        yxbVar = ((e) filtersSetupActivity).resourceProvider;
        vvaVar.setEmojiColor(cyb.u0(i2, yxbVar));
        boolean z = hi6.a0;
        addView(vvaVar, h3f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ezb.X(textView, cyb.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(hi6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = hi6.a0;
        addView(textView, h3f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        nh6 nh6Var = new nh6();
        this.s = nh6Var;
        nh6Var.D = true;
        nh6Var.t = 2.0f;
        int i3 = cyb.c6;
        int v0 = cyb.v0(null, i3, false);
        nh6Var.h(cyb.p1(0.4f, v0), cyb.p1(1.0f, v0), cyb.p1(0.9f, v0), cyb.p1(1.7f, v0));
        int M = bm.M(1.0f);
        nh6Var.x.setStrokeWidth(M);
        nh6Var.k(40.0f);
        cl4 cl4Var = new cl4(this, context, M, (byte) 0);
        this.n = cl4Var;
        nh6Var.setCallback(cl4Var);
        cl4Var.setFocusable(false);
        cl4Var.setScaleType(scaleType);
        wv9 c0 = cyb.c0(v0, 1, -1);
        azb M2 = ezb.M(i3);
        cl4Var.setBackground(c0);
        ezb.j(cl4Var, c0, null, M2, null);
        ezb.s(cl4Var, i, null, mode);
        cl4Var.setContentDescription(hi6.M0(2131750663, null));
        cl4Var.setVisibility(8);
        cl4Var.setImageResource(R.drawable.msg_link_folder);
        ezb.s(cl4Var, i, null, mode);
        boolean z3 = hi6.a0;
        addView(cl4Var, h3f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        cl4Var.setOnClickListener(new vh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        wv9 c02 = cyb.c0(cyb.v0(null, i3, false), 1, -1);
        azb M3 = ezb.M(i3);
        imageView2.setBackground(c02);
        ezb.j(imageView2, c02, null, M3, null);
        ezb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(hi6.M0(2131754834, null));
        addView(imageView2, h3f.d(40, 40.0f, (hi6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public qi7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int v0 = cyb.v0(null, cyb.X5, false);
            Paint paint = this.H;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(bm.M(12.0f) * d, 0.0f, bm.M(3.0f), cyb.p1(d, 301989888));
            float M = bm.M(8.0f) * d;
            float M2 = bm.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = cyb.h0.getAlpha();
            cyb.h0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(62.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
            cyb.h0.setAlpha(alpha);
        }
        qi7 qi7Var = this.y;
        if (qi7Var != null) {
            boolean z = qi7Var.p;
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
        vva vvaVar = this.a;
        vvaVar.setRightDrawableScale(i);
        vvaVar.invalidate();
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

    @Override // vxb
    public final void updateColors() {
        yxb yxbVar;
        try {
            vva vvaVar = this.a;
            if (vvaVar != null) {
                int i = cyb.xi;
                yxbVar = ((e) this.I).resourceProvider;
                vvaVar.setEmojiColor(cyb.u0(i, yxbVar));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
