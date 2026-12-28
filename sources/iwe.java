// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iwe extends FrameLayout implements tie {
    public boolean H;
    public fe0 I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public int M;
    public int N;
    public ValueAnimator O;
    public int P;
    public final int a;
    public final wie b;
    public zka c;
    public final kd6 d;
    public final uo e;
    public final zc f;
    public final ImageView h;
    public boolean n;
    public final sn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public iwe(int i, wie wieVar, Context context) {
        super(context);
        this.r = new sn(360L, this, h63.h);
        this.s = false;
        this.y = false;
        this.H = false;
        this.M = aje.O8;
        this.P = 0;
        this.a = i;
        this.b = wieVar;
        setClipChildren(false);
        setClipToPadding(false);
        kd6 kd6Var = new kd6(context, wieVar);
        this.d = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setTypeface(nm.o());
        addView(kd6Var, nqh.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        cxh.a(kd6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, nqh.e(34, 34, 17));
        uo uoVar = new uo(false, false, false);
        this.e = uoVar;
        uoVar.w(nm.M(11.0f));
        uoVar.x(nm.o());
        uoVar.N = nm.q.x;
        uoVar.b = 17;
        zc zcVar = new zc(this, context, wieVar);
        this.f = zcVar;
        addView(zcVar, nqh.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        cxh.a(zcVar);
        h();
    }

    private int getMeasuringWidth() {
        float M = nm.M(16.66f);
        uo uoVar = this.e;
        return nm.M(11.0f) + this.d.getMeasuredWidth() + nm.M(11.0f) + (uoVar.d > 0.0f ? nm.M(4.66f) + ((int) Math.max(M, uoVar.d + nm.M(10.0f))) : 0) + this.P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = aje.t6;
        wie wieVar = this.b;
        return ro2.f(this.y ? 1.0f : this.J, aje.u0(i, wieVar), aje.u0(aje.xi, wieVar));
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.xi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        kd6 kd6Var = this.d;
        kd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            so2 so2Var = new so2(R.drawable.msg_filled_general, 0);
            so2Var.L = 0.66f;
            so2Var.M = 0.66f;
            spannableStringBuilder.setSpan(so2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new nn(tL_forumTopic.icon_emoji_id, kd6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        kd6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, gj7.w1(this.a).t2(j, this.x, null), z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.s != z3) {
            this.s = z3;
        }
    }

    public final void c() {
        setLayout(false);
        this.x = 0L;
        this.y = true;
        this.h.setVisibility(8);
        kd6 kd6Var = this.d;
        kd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new so2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        kd6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void d(boolean z, boolean z2, boolean z3) {
        int i;
        setLayout(z2);
        this.x = 0L;
        this.y = false;
        int i2 = z ? 0 : 8;
        ImageView imageView = this.h;
        imageView.setVisibility(i2);
        if (z) {
            fwe fweVar = new fwe(getContext());
            fweVar.b.setColor(aje.u0(aje.xi, this.b));
            imageView.setImageDrawable(fweVar);
            i = 2131753019;
        } else {
            i = 2131754242;
        }
        String M0 = ki6.M0(i, null);
        kd6 kd6Var = this.d;
        kd6Var.setText(M0);
        kd6Var.setVisibility(z ? 8 : 0);
        setSelected(z3);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float e = this.r.e(this.n);
        if (e > 0.0f) {
            if (this.c == null) {
                this.c = new zka(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.c.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, boolean z, boolean z2) {
        uo uoVar = this.e;
        if (i > 0) {
            this.M = z ? aje.P8 : aje.O8;
            uoVar.t(ki6.E(i, ','), z2, true);
        } else {
            this.M = aje.P8;
            uoVar.t("", z2, true);
        }
        if (z2 && this.N < i) {
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.O = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.O = ofFloat;
            ofFloat.addUpdateListener(new gwe(this, (byte) 0));
            this.O.addListener(new jxa(this, (byte) 20));
            h50.p(2.0f, this.O);
            this.O.setDuration(200L);
            this.O.start();
        }
        this.N = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        kd6 kd6Var = this.d;
        kd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        th6 th6Var = new th6(nm.M(42.0f), kd6Var);
        th6Var.e = 0.95f;
        spannableStringBuilder.setSpan(th6Var, 0, 1, 33);
        kd6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = fj3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        kd6 kd6Var = this.d;
        kd6Var.setVisibility(0);
        fe0 fe0Var = this.I;
        int i = this.a;
        if (fe0Var == null) {
            fe0 fe0Var2 = new fe0(18.0f, i, kd6Var);
            this.I = fe0Var2;
            fe0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject f2 = gj7.w1(i).f2(n);
        if (f2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            fe0 fe0Var3 = this.I;
            sd0 sd0Var = fe0Var3.c;
            sd0Var.q(f2);
            fe0Var3.b.S(f2, sd0Var, null);
            spannableStringBuilder.setSpan(this.I, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) fj3.k(b6f.w0, n));
        kd6Var.setText(TextUtils.ellipsize(spannableStringBuilder, kd6Var.getPaint(), nm.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, gj7.w1(i).t2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        kd6 kd6Var = this.d;
        kd6Var.setTextColor(textColor);
        kd6Var.setEmojiColor(textColor);
        this.f.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ImageView imageView = this.h;
        int measuredWidth = (i5 - imageView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
        imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        int M = nm.M(11.0f);
        int i7 = i6 / 2;
        kd6 kd6Var = this.d;
        kd6Var.layout(M, i7 - (kd6Var.getMeasuredHeight() / 2), kd6Var.getMeasuredWidth() + nm.M(11.0f), (kd6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        zc zcVar = this.f;
        if (f > 0.0f) {
            zcVar.layout(((i5 - nm.M(11.0f)) - this.P) - zcVar.getMeasuredWidth(), i7 - (zcVar.getMeasuredHeight() / 2), (i5 - nm.M(11.0f)) - this.P, (zcVar.getMeasuredHeight() / 2) + i7);
        } else {
            zcVar.layout(nm.M(4.66f) + kd6Var.getMeasuredWidth() + nm.M(11.0f), i7 - (zcVar.getMeasuredHeight() / 2), zcVar.getMeasuredWidth() + nm.M(4.66f) + kd6Var.getMeasuredWidth() + nm.M(11.0f), (zcVar.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && zcVar.getLeft() != this.w) {
            zcVar.setTranslationX((-zcVar.getLeft()) + this.w);
            zcVar.animate().translationX(0.0f).setDuration(320L).setInterpolator(h63.h).start();
        }
        this.w = zcVar.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.K == z) {
            return;
        }
        this.K = z;
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z ? 1.0f : 0.0f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new gwe(this, (byte) 1));
        this.L.addListener(new bpa(this, z, (byte) 8));
        this.L.setInterpolator(h63.h);
        this.L.setDuration(320L);
        this.L.start();
    }

    @Override // tie
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof fwe)) {
                return;
            }
            fwe fweVar = (fwe) imageView.getDrawable();
            fweVar.b.setColor(aje.u0(aje.xi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
