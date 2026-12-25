// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ae9 extends FrameLayout implements w6c {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public wwa d;
    public Drawable e;
    public final dl2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae9(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        f8c.X(textView, d7c.A6, null);
        k09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        boolean z = uo6.a0;
        addView(textView, eff.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(uo6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(cn.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = uo6.a0;
        addView(textView2, eff.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        f8c.s(imageView, d7c.u6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(uo6.M0(2131751258, null));
        addView(imageView, eff.d(48, 48.0f, (uo6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new uy8(this, (byte) 11));
        dl2 dl2Var = new dl2(21, null, context);
        this.f = dl2Var;
        dl2Var.b(d7c.c7, d7c.a7, d7c.e7);
        dl2Var.setDrawBackgroundAsArc(14);
        dl2Var.setVisibility(8);
        addView(dl2Var, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = uo6.a0 ? -cn.M(32.0f) : cn.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(k93.f);
            duration.addUpdateListener(new pp1(this, M, (byte) 8));
            duration.addListener(new wp4((byte) 25, this, z));
            duration.start();
            return;
        }
        if (!z) {
            M = 0.0f;
        }
        this.a.setTranslationX(M);
        this.b.setTranslationX(M);
        ImageView imageView = this.c;
        imageView.setTranslationX(M);
        boolean z3 = uo6.a0;
        int M2 = cn.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        dl2 dl2Var = this.f;
        dl2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        dl2Var.setVisibility(z ? 0 : 8);
        dl2Var.setAlpha(1.0f);
        dl2Var.setScaleX(1.0f);
        dl2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        wwa wwaVar = xwa.x1;
        wwa wwaVar2 = this.d;
        TextView textView = this.b;
        if (wwaVar == wwaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = d7c.m6;
                    if (wwaVar2.b != 0) {
                        textView.setText(uo6.M0(2131751735, null) + ", " + uo6.a0("Ping", null, 2131746800, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(uo6.M0(2131751735, null));
                    }
                    wwa wwaVar3 = this.d;
                    if (!wwaVar3.c && !wwaVar3.d) {
                        wwaVar3.e = 0L;
                    }
                } else {
                    i = d7c.t6;
                    textView.setText(uo6.M0(2131751732, null));
                }
                this.r = d7c.v0(null, i, false);
                textView.setTag(Integer.valueOf(i));
                textView.setTextColor(this.r);
                drawable = this.e;
                if (drawable == null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
            }
        }
        if (wwaVar2.c) {
            textView.setText(uo6.M0(2131752064, null));
            i = d7c.t6;
        } else if (wwaVar2.d) {
            if (wwaVar2.b != 0) {
                textView.setText(uo6.M0(2131753715, null) + ", " + uo6.a0("Ping", null, 2131746800, Long.valueOf(this.d.b)));
            } else {
                textView.setText(uo6.M0(2131753715, null));
            }
            i = d7c.q6;
        } else {
            textView.setText(uo6.M0(2131743362, null));
            i = d7c.j7;
        }
        this.r = d7c.v0(null, i, false);
        textView.setTag(Integer.valueOf(i));
        textView.setTextColor(this.r);
        drawable = this.e;
        if (drawable == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(uo6.a0 ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + 1, TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        TextView textView = this.b;
        if (!z) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        Drawable drawable = this.e;
        if (drawable == null) {
            drawable = getResources().getDrawable(R.drawable.proxy_check).mutate();
            this.e = drawable;
        }
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
        }
        boolean z2 = uo6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(wwa wwaVar) {
        String str;
        ce9 ce9Var = wwaVar.a;
        if (ce9Var.a == 3) {
            str = y50.k(new StringBuilder(), ce9Var.b, " (WEB)");
        } else {
            str = ce9Var.b + ":" + wwaVar.a.c;
        }
        this.a.setText(str);
        this.d = wwaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // w6c
    public final void updateColors() {
        int v0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (v0 = d7c.v0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = v0;
                textView.setTextColor(v0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
