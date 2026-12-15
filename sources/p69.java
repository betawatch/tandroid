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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p69 extends FrameLayout implements zxb {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public ioa d;
    public Drawable e;
    public final yi2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p69(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        izb.X(textView, gyb.A6, null);
        ft8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        boolean z = ki6.a0;
        addView(textView, l3f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(bm.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ki6.a0;
        addView(textView2, l3f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        izb.s(imageView, gyb.u6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ki6.M0(2131751294, null));
        addView(imageView, l3f.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new su8(this, (byte) 8));
        yi2 yi2Var = new yi2(21, null, context);
        this.f = yi2Var;
        yi2Var.b(gyb.c7, gyb.a7, gyb.e7);
        yi2Var.setDrawBackgroundAsArc(14);
        yi2Var.setVisibility(8);
        addView(yi2Var, l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = ki6.a0 ? -bm.M(32.0f) : bm.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(f73.f);
            duration.addUpdateListener(new yn1(this, M, (byte) 7));
            duration.addListener(new gj4((byte) 26, this, z));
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
        boolean z3 = ki6.a0;
        int M2 = bm.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        yi2 yi2Var = this.f;
        yi2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        yi2Var.setVisibility(z ? 0 : 8);
        yi2Var.setAlpha(1.0f);
        yi2Var.setScaleX(1.0f);
        yi2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        ioa ioaVar = joa.x1;
        ioa ioaVar2 = this.d;
        TextView textView = this.b;
        if (ioaVar == ioaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = gyb.m6;
                    if (ioaVar2.b != 0) {
                        textView.setText(ki6.M0(2131751771, null) + ", " + ki6.a0("Ping", null, 2131746878, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(ki6.M0(2131751771, null));
                    }
                    ioa ioaVar3 = this.d;
                    if (!ioaVar3.c && !ioaVar3.d) {
                        ioaVar3.e = 0L;
                    }
                } else {
                    i = gyb.t6;
                    textView.setText(ki6.M0(2131751768, null));
                }
                this.r = gyb.v0(null, i, false);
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
        if (ioaVar2.c) {
            textView.setText(ki6.M0(2131752100, null));
            i = gyb.t6;
        } else if (ioaVar2.d) {
            if (ioaVar2.b != 0) {
                textView.setText(ki6.M0(2131753747, null) + ", " + ki6.a0("Ping", null, 2131746878, Long.valueOf(this.d.b)));
            } else {
                textView.setText(ki6.M0(2131753747, null));
            }
            i = gyb.q6;
        } else {
            textView.setText(ki6.M0(2131743471, null));
            i = gyb.j7;
        }
        this.r = gyb.v0(null, i, false);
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
        canvas.drawLine(ki6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, gyb.h0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + 1, TLObject.FLAG_30));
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
        boolean z2 = ki6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(ioa ioaVar) {
        String str;
        r69 r69Var = ioaVar.a;
        if (r69Var.a == 3) {
            str = o40.l(new StringBuilder(), r69Var.b, " (WEB)");
        } else {
            str = r69Var.b + ":" + ioaVar.a.c;
        }
        this.a.setText(str);
        this.d = ioaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // zxb
    public final void updateColors() {
        int v0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (v0 = gyb.v0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = v0;
                textView.setTextColor(v0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
