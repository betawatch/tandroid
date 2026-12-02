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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r29 extends FrameLayout implements ptb {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public lka d;
    public Drawable e;
    public final di2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r29(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        vub.X(textView, xtb.G6, null);
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        boolean z = pf6.a0;
        addView(textView, tye.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(pf6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(ol.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = pf6.a0;
        addView(textView2, tye.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        vub.s(imageView, xtb.A6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(pf6.M0(2131751292, null));
        addView(imageView, tye.d(48, 48.0f, (pf6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new xs8(this, (byte) 4));
        di2 di2Var = new di2(21, null, context);
        this.f = di2Var;
        di2Var.b(xtb.i7, xtb.g7, xtb.k7);
        di2Var.setDrawBackgroundAsArc(14);
        di2Var.setVisibility(8);
        addView(di2Var, tye.d(24, 24.0f, (pf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = pf6.a0 ? -ol.M(32.0f) : ol.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new rn1(this, M, (byte) 7));
            duration.addListener(new ai4((byte) 26, this, z));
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
        boolean z3 = pf6.a0;
        int M2 = ol.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        di2 di2Var = this.f;
        di2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        di2Var.setVisibility(z ? 0 : 8);
        di2Var.setAlpha(1.0f);
        di2Var.setScaleX(1.0f);
        di2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        lka lkaVar = mka.w1;
        lka lkaVar2 = this.d;
        TextView textView = this.b;
        if (lkaVar == lkaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = xtb.s6;
                    if (lkaVar2.b != 0) {
                        textView.setText(pf6.M0(2131751769, null) + ", " + pf6.a0("Ping", null, 2131746950, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(pf6.M0(2131751769, null));
                    }
                    lka lkaVar3 = this.d;
                    if (!lkaVar3.c && !lkaVar3.d) {
                        lkaVar3.e = 0L;
                    }
                } else {
                    i = xtb.z6;
                    textView.setText(pf6.M0(2131751766, null));
                }
                this.r = xtb.w0(null, i, false);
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
        if (lkaVar2.c) {
            textView.setText(pf6.M0(2131752098, null));
            i = xtb.z6;
        } else if (lkaVar2.d) {
            if (lkaVar2.b != 0) {
                textView.setText(pf6.M0(2131753746, null) + ", " + pf6.a0("Ping", null, 2131746950, Long.valueOf(this.d.b)));
            } else {
                textView.setText(pf6.M0(2131753746, null));
            }
            i = xtb.w6;
        } else {
            textView.setText(pf6.M0(2131743554, null));
            i = xtb.p7;
        }
        this.r = xtb.w0(null, i, false);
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
        canvas.drawLine(pf6.a0 ? 0.0f : ol.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(20.0f) : 0), getMeasuredHeight() - 1, xtb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), op8.E(64.0f, 1, TLObject.FLAG_30));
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
        boolean z2 = pf6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(lka lkaVar) {
        String str;
        t29 t29Var = lkaVar.a;
        if (t29Var.a == 3) {
            str = z00.k(new StringBuilder(), t29Var.b, " (WEB)");
        } else {
            str = t29Var.b + ":" + lkaVar.a.c;
        }
        this.a.setText(str);
        this.d = lkaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // ptb
    public final void updateColors() {
        int w0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (w0 = xtb.w0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = w0;
                textView.setTextColor(w0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
