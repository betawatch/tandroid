// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cc4 extends FrameLayout implements h0c {
    public int E;
    public int F;
    public CharSequence G;
    public int H;
    public float I;
    public final k0c J;
    public boolean K;
    public int L;
    public int M;
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final w69 d;
    public final TextView e;
    public TLRPC.StickerSetCovered f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int x;
    public final Paint y;

    public cc4(int i, k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = znc.t0;
        this.y = new Paint(1);
        this.a = z2;
        this.J = k0cVar;
        TextView textView = new TextView(context);
        this.b = textView;
        xu2.s(textView, p0c.Ef, k0cVar, 1, 17.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        addView(textView, z ? o6f.i(-2.0f, -2.0f, 8388659, i, 8.0f, 40.0f, 0.0f) : o6f.d(-2, -2.0f, 51, i, 8.0f, 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        r1c.X(textView2, p0c.If, k0cVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        addView(textView2, z ? o6f.i(-2.0f, -2.0f, 8388659, i, 30.0f, 100.0f, 0.0f) : o6f.d(-2, -2.0f, 51, i, 30.0f, 100.0f, 0.0f));
        if (z2) {
            w69 w69Var = new w69(context);
            this.d = w69Var;
            r1c.X(w69Var, p0c.Bi, k0cVar);
            w69Var.setText(wi6.M0(2131754479, null));
            addView(w69Var, z ? o6f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f) : o6f.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.e = textView3;
            textView3.setGravity(17);
            xu2.s(textView3, p0c.Ai, k0cVar, 1, 14.0f);
            textView3.setText(wi6.M0(2131744336, null));
            addView(textView3, z ? o6f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f) : o6f.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f));
        }
        setWillNotDraw(false);
        updateColors();
    }

    public static void a(ArrayList arrayList, s1c s1cVar) {
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.wi));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.xi));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.zi));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.k6));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, p0c.If));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.Ci));
    }

    public final void b(boolean z, boolean z2) {
        if (this.a) {
            this.d.a(z, z2);
        }
    }

    public final void c(TLRPC.StickerSetCovered stickerSetCovered, boolean z, boolean z2, int i, int i2, boolean z3) {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (this.f != stickerSetCovered) {
            this.I = z ? 1.0f : 0.0f;
            invalidate();
        }
        this.f = stickerSetCovered;
        this.E = i;
        this.F = i2;
        TextView textView = this.b;
        if (i2 == 0) {
            textView.setText(stickerSetCovered.set.title);
        } else if (i2 != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f.set.title);
            try {
                fs4 fs4Var = new fs4(p0c.k6, this.J);
                int i3 = this.E;
                spannableStringBuilder.setSpan(fs4Var, i3, this.F + i3, 33);
            } catch (Exception unused) {
            }
            textView.setText(spannableStringBuilder);
        }
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z4 = stickerSet.emojis;
        int i4 = stickerSet.count;
        TextView textView2 = this.c;
        if (z4) {
            textView2.setText(wi6.G(i4, "EmojiCount", new Object[0]));
        } else {
            textView2.setText(wi6.G(i4, "Stickers", new Object[0]));
        }
        this.w = z;
        if (this.a) {
            boolean z5 = this.s;
            w69 w69Var = this.d;
            if (!z5) {
                w69Var.setVisibility(8);
                return;
            }
            w69Var.setVisibility(0);
            boolean z6 = z3 || uz6.e0(this.x).E0(stickerSetCovered.set.id, true);
            this.r = z6;
            TextView textView3 = this.e;
            if (!z2) {
                if (z6) {
                    textView3.setVisibility(0);
                    textView3.setAlpha(1.0f);
                    textView3.setScaleX(1.0f);
                    textView3.setScaleY(1.0f);
                    w69Var.setVisibility(4);
                    w69Var.setAlpha(0.0f);
                    w69Var.setScaleX(0.0f);
                    w69Var.setScaleY(0.0f);
                    return;
                }
                w69Var.setVisibility(0);
                w69Var.setAlpha(1.0f);
                w69Var.setScaleX(1.0f);
                w69Var.setScaleY(1.0f);
                textView3.setVisibility(4);
                textView3.setAlpha(0.0f);
                textView3.setScaleX(0.0f);
                textView3.setScaleY(0.0f);
                return;
            }
            if (z6) {
                textView3.setVisibility(0);
            } else {
                w69Var.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.h = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.h;
            float[] fArr = {this.r ? 1.0f : 0.0f};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr);
            float[] fArr2 = {this.r ? 1.0f : 0.0f};
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr2);
            float[] fArr3 = {this.r ? 1.0f : 0.0f};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property, this.r ? 0.0f : 1.0f), ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property2, this.r ? 0.0f : 1.0f), ObjectAnimator.ofFloat(w69Var, (Property<w69, Float>) property3, this.r ? 0.0f : 1.0f));
            this.h.addListener(new ac4(this));
            this.h.setInterpolator(new OvershootInterpolator(1.02f));
            this.h.start();
        }
    }

    public final void d(int i, CharSequence charSequence) {
        this.G = charSequence;
        this.H = i;
        k0c k0cVar = this.J;
        if (charSequence != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.G);
            try {
                spannableStringBuilder.setSpan(new bc4(p0c.k6, k0cVar), 0, this.H, 33);
                spannableStringBuilder.setSpan(new bc4(p0c.If, k0cVar), this.H, this.G.length(), 33);
            } catch (Exception unused) {
            }
            this.c.setText(spannableStringBuilder);
        }
    }

    public TLRPC.StickerSetCovered getStickerSet() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        boolean z = this.w;
        float f = this.I;
        k0c k0cVar = this.J;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    float f2 = f - 0.16f;
                    this.I = f2;
                    if (f2 < 0.0f) {
                        this.I = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            if (this.n) {
                return;
            }
            canvas.drawLine(0.0f, 0.0f, getWidth(), 0.0f, p0c.U0(k0cVar));
            return;
        }
        if (f != 1.0f) {
            float f3 = f + 0.16f;
            this.I = f3;
            if (f3 > 1.0f) {
                this.I = 1.0f;
            } else {
                invalidate();
            }
        }
        int u0 = p0c.u0(p0c.Ci, k0cVar);
        Paint paint = this.y;
        paint.setColor(u0);
        canvas.drawCircle(bm.M(12.0f) + this.b.getRight(), bm.M(20.0f), bm.M(4.0f) * this.I, paint);
        if (this.n) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
        if (this.a) {
            int measuredWidth = this.d.getMeasuredWidth();
            TextView textView = this.e;
            int measuredWidth2 = textView.getMeasuredWidth();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            if (measuredWidth2 < measuredWidth) {
                layoutParams.rightMargin = vu8.h(measuredWidth, measuredWidth2, 2, bm.M(14.0f));
            } else {
                layoutParams.rightMargin = bm.M(14.0f);
            }
            measureChildWithMargins(this.b, i, measuredWidth, i2, 0);
        }
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        if (this.a) {
            this.s = true;
            this.d.setOnClickListener(onClickListener);
            this.e.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.n = z;
    }

    @Override // h0c
    public final void updateColors() {
        w69 w69Var;
        if (this.a && (w69Var = this.d) != null) {
            int i = p0c.wi;
            k0c k0cVar = this.J;
            w69Var.setProgressColor(p0c.u0(i, k0cVar));
            int u0 = p0c.u0(p0c.xi, k0cVar);
            int u02 = p0c.u0(p0c.zi, k0cVar);
            if (!this.K || this.L != u0 || this.M != u02) {
                this.K = true;
                this.L = u0;
                this.M = u02;
                w69Var.setBackground(g0c.e(u0, 14.0f));
            }
            w69Var.invalidate();
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.invalidate();
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.invalidate();
        }
    }
}
