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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ug4 extends FrameLayout implements w6c {
    public int H;
    public int I;
    public CharSequence J;
    public int K;
    public float L;
    public final z6c M;
    public boolean N;
    public int O;
    public int P;
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final mc9 d;
    public final TextView e;
    public TLRPC.StickerSetCovered f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int x;
    public final Paint y;

    public ug4(int i, z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = yuc.w0;
        this.y = new Paint(1);
        this.a = z2;
        this.M = z6cVar;
        TextView textView = new TextView(context);
        this.b = textView;
        pl4.w(textView, d7c.Ef, z6cVar, 1, 17.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        addView(textView, z ? eff.i(-2.0f, -2.0f, 8388659, i, 8.0f, 40.0f, 0.0f) : eff.d(-2, -2.0f, 51, i, 8.0f, 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        f8c.X(textView2, d7c.If, z6cVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        addView(textView2, z ? eff.i(-2.0f, -2.0f, 8388659, i, 30.0f, 100.0f, 0.0f) : eff.d(-2, -2.0f, 51, i, 30.0f, 100.0f, 0.0f));
        if (z2) {
            mc9 mc9Var = new mc9(context);
            this.d = mc9Var;
            f8c.X(mc9Var, d7c.Bi, z6cVar);
            mc9Var.setText(uo6.M0(2131754479, null));
            addView(mc9Var, z ? eff.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f) : eff.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f));
            TextView textView3 = new TextView(context);
            this.e = textView3;
            textView3.setGravity(17);
            pl4.w(textView3, d7c.Ai, z6cVar, 1, 14.0f);
            textView3.setText(uo6.M0(2131744308, null));
            addView(textView3, z ? eff.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f) : eff.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f));
        }
        setWillNotDraw(false);
        updateColors();
    }

    public static void a(ArrayList arrayList, g8c g8cVar) {
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.wi));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.xi));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.zi));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.k6));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, d7c.If));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.Ci));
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
            this.L = z ? 1.0f : 0.0f;
            invalidate();
        }
        this.f = stickerSetCovered;
        this.H = i;
        this.I = i2;
        TextView textView = this.b;
        if (i2 == 0) {
            textView.setText(stickerSetCovered.set.title);
        } else if (i2 != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f.set.title);
            try {
                dx4 dx4Var = new dx4(d7c.k6, this.M);
                int i3 = this.H;
                spannableStringBuilder.setSpan(dx4Var, i3, this.I + i3, 33);
            } catch (Exception unused) {
            }
            textView.setText(spannableStringBuilder);
        }
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z4 = stickerSet.emojis;
        int i4 = stickerSet.count;
        TextView textView2 = this.c;
        if (z4) {
            textView2.setText(uo6.G(i4, "EmojiCount", new Object[0]));
        } else {
            textView2.setText(uo6.G(i4, "Stickers", new Object[0]));
        }
        this.w = z;
        if (this.a) {
            boolean z5 = this.s;
            mc9 mc9Var = this.d;
            if (!z5) {
                mc9Var.setVisibility(8);
                return;
            }
            mc9Var.setVisibility(0);
            boolean z6 = z3 || i57.e0(this.x).E0(stickerSetCovered.set.id, true);
            this.r = z6;
            TextView textView3 = this.e;
            if (!z2) {
                if (z6) {
                    textView3.setVisibility(0);
                    textView3.setAlpha(1.0f);
                    textView3.setScaleX(1.0f);
                    textView3.setScaleY(1.0f);
                    mc9Var.setVisibility(4);
                    mc9Var.setAlpha(0.0f);
                    mc9Var.setScaleX(0.0f);
                    mc9Var.setScaleY(0.0f);
                    return;
                }
                mc9Var.setVisibility(0);
                mc9Var.setAlpha(1.0f);
                mc9Var.setScaleX(1.0f);
                mc9Var.setScaleY(1.0f);
                textView3.setVisibility(4);
                textView3.setAlpha(0.0f);
                textView3.setScaleX(0.0f);
                textView3.setScaleY(0.0f);
                return;
            }
            if (z6) {
                textView3.setVisibility(0);
            } else {
                mc9Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property, this.r ? 0.0f : 1.0f), ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property2, this.r ? 0.0f : 1.0f), ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property3, this.r ? 0.0f : 1.0f));
            this.h.addListener(new sg4(this));
            this.h.setInterpolator(new OvershootInterpolator(1.02f));
            this.h.start();
        }
    }

    public final void d(int i, CharSequence charSequence) {
        this.J = charSequence;
        this.K = i;
        z6c z6cVar = this.M;
        if (charSequence != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.J);
            try {
                spannableStringBuilder.setSpan(new tg4(d7c.k6, z6cVar), 0, this.K, 33);
                spannableStringBuilder.setSpan(new tg4(d7c.If, z6cVar), this.K, this.J.length(), 33);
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
        float f = this.L;
        z6c z6cVar = this.M;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    float f2 = f - 0.16f;
                    this.L = f2;
                    if (f2 < 0.0f) {
                        this.L = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            if (this.n) {
                return;
            }
            canvas.drawLine(0.0f, 0.0f, getWidth(), 0.0f, d7c.V0(z6cVar));
            return;
        }
        if (f != 1.0f) {
            float f3 = f + 0.16f;
            this.L = f3;
            if (f3 > 1.0f) {
                this.L = 1.0f;
            } else {
                invalidate();
            }
        }
        int u0 = d7c.u0(d7c.Ci, z6cVar);
        Paint paint = this.y;
        paint.setColor(u0);
        canvas.drawCircle(cn.M(12.0f) + this.b.getRight(), cn.M(20.0f), cn.M(4.0f) * this.L, paint);
        if (this.n) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), TLObject.FLAG_30));
        if (this.a) {
            int measuredWidth = this.d.getMeasuredWidth();
            TextView textView = this.e;
            int measuredWidth2 = textView.getMeasuredWidth();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            if (measuredWidth2 < measuredWidth) {
                layoutParams.rightMargin = k09.h(measuredWidth, measuredWidth2, 2, cn.M(14.0f));
            } else {
                layoutParams.rightMargin = cn.M(14.0f);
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

    @Override // w6c
    public final void updateColors() {
        mc9 mc9Var;
        if (this.a && (mc9Var = this.d) != null) {
            int i = d7c.wi;
            z6c z6cVar = this.M;
            mc9Var.setProgressColor(d7c.u0(i, z6cVar));
            int u0 = d7c.u0(d7c.xi, z6cVar);
            int u02 = d7c.u0(d7c.zi, z6cVar);
            if (!this.N || this.O != u0 || this.P != u02) {
                this.N = true;
                this.O = u0;
                this.P = u02;
                mc9Var.setBackground(v6c.e(u0, 14.0f));
            }
            mc9Var.invalidate();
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
