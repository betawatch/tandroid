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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p79 extends FrameLayout implements rle {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public zoa d;
    public Drawable e;
    public final ki2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p79(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        ane.X(textView, yle.A6, null);
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((fj6.a0 ? 5 : 3) | 16);
        boolean z = fj6.a0;
        addView(textView, euh.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(nm.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = fj6.a0;
        addView(textView2, euh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        ane.s(imageView, yle.u6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(fj6.M0(2131751258, null));
        addView(imageView, euh.d(48, 48.0f, (fj6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new xs8(this, (byte) 11));
        ki2 ki2Var = new ki2(21, null, context);
        this.f = ki2Var;
        ki2Var.b(yle.c7, yle.a7, yle.e7);
        ki2Var.setDrawBackgroundAsArc(14);
        ki2Var.setVisibility(8);
        addView(ki2Var, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = fj6.a0 ? -nm.M(32.0f) : nm.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(i63.f);
            duration.addUpdateListener(new bo1(this, M, (byte) 8));
            duration.addListener(new wl4(this, z, (byte) 25));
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
        boolean z3 = fj6.a0;
        int M2 = nm.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        ki2 ki2Var = this.f;
        ki2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        ki2Var.setVisibility(z ? 0 : 8);
        ki2Var.setAlpha(1.0f);
        ki2Var.setScaleX(1.0f);
        ki2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        zoa zoaVar = apa.x1;
        zoa zoaVar2 = this.d;
        TextView textView = this.b;
        if (zoaVar == zoaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = yle.m6;
                    if (zoaVar2.b != 0) {
                        textView.setText(fj6.M0(2131751735, null) + ", " + fj6.a0("Ping", null, 2131746767, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(fj6.M0(2131751735, null));
                    }
                    zoa zoaVar3 = this.d;
                    if (!zoaVar3.c && !zoaVar3.d) {
                        zoaVar3.e = 0L;
                    }
                } else {
                    i = yle.t6;
                    textView.setText(fj6.M0(2131751732, null));
                }
                this.r = yle.v0(null, i, false);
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
        if (zoaVar2.c) {
            textView.setText(fj6.M0(2131752064, null));
            i = yle.t6;
        } else if (zoaVar2.d) {
            if (zoaVar2.b != 0) {
                textView.setText(fj6.M0(2131753715, null) + ", " + fj6.a0("Ping", null, 2131746767, Long.valueOf(this.d.b)));
            } else {
                textView.setText(fj6.M0(2131753715, null));
            }
            i = yle.q6;
        } else {
            textView.setText(fj6.M0(2131743328, null));
            i = yle.j7;
        }
        this.r = yle.v0(null, i, false);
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
        canvas.drawLine(fj6.a0 ? 0.0f : nm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(20.0f) : 0), getMeasuredHeight() - 1, yle.h0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + 1, TLObject.FLAG_30));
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
        boolean z2 = fj6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(zoa zoaVar) {
        String str;
        r79 r79Var = zoaVar.a;
        if (r79Var.a == 3) {
            str = h50.k(new StringBuilder(), r79Var.b, " (WEB)");
        } else {
            str = r79Var.b + ":" + zoaVar.a.c;
        }
        this.a.setText(str);
        this.d = zoaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // rle
    public final void updateColors() {
        int v0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (v0 = yle.v0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = v0;
                textView.setTextColor(v0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
