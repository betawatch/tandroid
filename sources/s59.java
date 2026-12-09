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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s59 extends FrameLayout implements fwb {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public ana d;
    public Drawable e;
    public final mi2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s59(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        lxb.X(textView, nwb.G6, null);
        js8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
        boolean z = kh6.a0;
        addView(textView, k1f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(kh6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(bm.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = kh6.a0;
        addView(textView2, k1f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        lxb.s(imageView, nwb.A6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(kh6.M0(2131751293, null));
        addView(imageView, k1f.d(48, 48.0f, (kh6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new zt8(this, (byte) 7));
        mi2 mi2Var = new mi2(21, null, context);
        this.f = mi2Var;
        mi2Var.b(nwb.i7, nwb.g7, nwb.k7);
        mi2Var.setDrawBackgroundAsArc(14);
        mi2Var.setVisibility(8);
        addView(mi2Var, k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = kh6.a0 ? -bm.M(32.0f) : bm.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(t63.f);
            duration.addUpdateListener(new co1(this, M, (byte) 7));
            duration.addListener(new si4((byte) 26, this, z));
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
        boolean z3 = kh6.a0;
        int M2 = bm.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        mi2 mi2Var = this.f;
        mi2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        mi2Var.setVisibility(z ? 0 : 8);
        mi2Var.setAlpha(1.0f);
        mi2Var.setScaleX(1.0f);
        mi2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        ana anaVar = bna.w1;
        ana anaVar2 = this.d;
        TextView textView = this.b;
        if (anaVar == anaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = nwb.s6;
                    if (anaVar2.b != 0) {
                        textView.setText(kh6.M0(2131751770, null) + ", " + kh6.a0("Ping", null, 2131746902, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(kh6.M0(2131751770, null));
                    }
                    ana anaVar3 = this.d;
                    if (!anaVar3.c && !anaVar3.d) {
                        anaVar3.e = 0L;
                    }
                } else {
                    i = nwb.z6;
                    textView.setText(kh6.M0(2131751767, null));
                }
                this.r = nwb.x0(null, i, false);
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
        if (anaVar2.c) {
            textView.setText(kh6.M0(2131752099, null));
            i = nwb.z6;
        } else if (anaVar2.d) {
            if (anaVar2.b != 0) {
                textView.setText(kh6.M0(2131753746, null) + ", " + kh6.a0("Ping", null, 2131746902, Long.valueOf(this.d.b)));
            } else {
                textView.setText(kh6.M0(2131753746, null));
            }
            i = nwb.w6;
        } else {
            textView.setText(kh6.M0(2131743501, null));
            i = nwb.p7;
        }
        this.r = nwb.x0(null, i, false);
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
        canvas.drawLine(kh6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), js8.B(64.0f, 1, TLObject.FLAG_30));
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
        boolean z2 = kh6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(ana anaVar) {
        String str;
        u59 u59Var = anaVar.a;
        if (u59Var.a == 3) {
            str = k10.k(new StringBuilder(), u59Var.b, " (WEB)");
        } else {
            str = u59Var.b + ":" + anaVar.a.c;
        }
        this.a.setText(str);
        this.d = anaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // fwb
    public final void updateColors() {
        int x0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (x0 = nwb.x0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = x0;
                textView.setTextColor(x0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
