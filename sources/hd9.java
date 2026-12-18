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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hd9 extends FrameLayout implements c6c {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public gwa d;
    public Drawable e;
    public final ck2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd9(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, j6c.A6, null);
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        boolean z = on6.a0;
        addView(textView, zdf.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(on6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(cm.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = on6.a0;
        addView(textView2, zdf.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        m7c.s(imageView, j6c.u6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(on6.M0(2131751294, null));
        addView(imageView, zdf.d(48, 48.0f, (on6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new b19(this, (byte) 9));
        ck2 ck2Var = new ck2(21, null, context);
        this.f = ck2Var;
        ck2Var.b(j6c.c7, j6c.a7, j6c.e7);
        ck2Var.setDrawBackgroundAsArc(14);
        ck2Var.setVisibility(8);
        addView(ck2Var, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = on6.a0 ? -cm.M(32.0f) : cm.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(i83.f);
            duration.addUpdateListener(new to1(this, M, (byte) 8));
            duration.addListener(new ro4((byte) 25, this, z));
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
        boolean z3 = on6.a0;
        int M2 = cm.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        ck2 ck2Var = this.f;
        ck2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        ck2Var.setVisibility(z ? 0 : 8);
        ck2Var.setAlpha(1.0f);
        ck2Var.setScaleX(1.0f);
        ck2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        gwa gwaVar = hwa.x1;
        gwa gwaVar2 = this.d;
        TextView textView = this.b;
        if (gwaVar == gwaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = j6c.m6;
                    if (gwaVar2.b != 0) {
                        textView.setText(on6.M0(2131751771, null) + ", " + on6.a0("Ping", null, 2131746842, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(on6.M0(2131751771, null));
                    }
                    gwa gwaVar3 = this.d;
                    if (!gwaVar3.c && !gwaVar3.d) {
                        gwaVar3.e = 0L;
                    }
                } else {
                    i = j6c.t6;
                    textView.setText(on6.M0(2131751768, null));
                }
                this.r = j6c.v0(null, i, false);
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
        if (gwaVar2.c) {
            textView.setText(on6.M0(2131752100, null));
            i = j6c.t6;
        } else if (gwaVar2.d) {
            if (gwaVar2.b != 0) {
                textView.setText(on6.M0(2131753747, null) + ", " + on6.a0("Ping", null, 2131746842, Long.valueOf(this.d.b)));
            } else {
                textView.setText(on6.M0(2131753747, null));
            }
            i = j6c.q6;
        } else {
            textView.setText(on6.M0(2131743435, null));
            i = j6c.j7;
        }
        this.r = j6c.v0(null, i, false);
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
        canvas.drawLine(on6.a0 ? 0.0f : cm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(20.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + 1, TLObject.FLAG_30));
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
        boolean z2 = on6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(gwa gwaVar) {
        String str;
        jd9 jd9Var = gwaVar.a;
        if (jd9Var.a == 3) {
            str = y40.k(new StringBuilder(), jd9Var.b, " (WEB)");
        } else {
            str = jd9Var.b + ":" + gwaVar.a.c;
        }
        this.a.setText(str);
        this.d = gwaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // c6c
    public final void updateColors() {
        int v0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (v0 = j6c.v0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = v0;
                textView.setTextColor(v0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
