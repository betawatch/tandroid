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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h5e extends FrameLayout implements hrd {
    public boolean H;
    public ye0 I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public int M;
    public int N;
    public ValueAnimator O;
    public int P;
    public final int a;
    public final krd b;
    public jva c;
    public final pj6 d;
    public final hp e;
    public final dd f;
    public final ImageView h;
    public boolean n;
    public final go r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public h5e(int i, krd krdVar, Context context) {
        super(context);
        this.r = new go(360L, this, d93.h);
        this.s = false;
        this.y = false;
        this.H = false;
        this.M = ord.O8;
        this.P = 0;
        this.a = i;
        this.b = krdVar;
        setClipChildren(false);
        setClipToPadding(false);
        pj6 pj6Var = new pj6(context, krdVar);
        this.d = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setTypeface(an.o());
        addView(pj6Var, tzg.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        m6h.a(pj6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, tzg.e(34, 34, 17));
        hp hpVar = new hp(false, false, false);
        this.e = hpVar;
        hpVar.w(an.M(11.0f));
        hpVar.x(an.o());
        hpVar.N = an.q.x;
        hpVar.b = 17;
        dd ddVar = new dd(this, context, krdVar);
        this.f = ddVar;
        addView(ddVar, tzg.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        m6h.a(ddVar);
        h();
    }

    private int getMeasuringWidth() {
        float M = an.M(16.66f);
        hp hpVar = this.e;
        return an.M(11.0f) + this.d.getMeasuredWidth() + an.M(11.0f) + (hpVar.d > 0.0f ? an.M(4.66f) + ((int) Math.max(M, hpVar.d + an.M(10.0f))) : 0) + this.P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = ord.t6;
        krd krdVar = this.b;
        return gr2.f(this.y ? 1.0f : this.J, ord.u0(i, krdVar), ord.u0(ord.xi, krdVar));
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.xi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        pj6 pj6Var = this.d;
        pj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            hr2 hr2Var = new hr2(R.drawable.msg_filled_general, 0);
            hr2Var.L = 0.66f;
            hr2Var.M = 0.66f;
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new ao(tL_forumTopic.icon_emoji_id, pj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        pj6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, kq7.w1(this.a).t2(j, this.x, null), z2);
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
        pj6 pj6Var = this.d;
        pj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new hr2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        pj6Var.setText(spannableStringBuilder);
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
            e5e e5eVar = new e5e(getContext());
            e5eVar.b.setColor(ord.u0(ord.xi, this.b));
            imageView.setImageDrawable(e5eVar);
            i = 2131753019;
        } else {
            i = 2131754242;
        }
        String M0 = qo6.M0(i, null);
        pj6 pj6Var = this.d;
        pj6Var.setText(M0);
        pj6Var.setVisibility(z ? 8 : 0);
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
                this.c = new jva(this);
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
        hp hpVar = this.e;
        if (i > 0) {
            this.M = z ? ord.P8 : ord.O8;
            hpVar.t(qo6.E(i, ','), z2, true);
        } else {
            this.M = ord.P8;
            hpVar.t("", z2, true);
        }
        if (z2 && this.N < i) {
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.O = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.O = ofFloat;
            ofFloat.addUpdateListener(new f5e(this, (byte) 0));
            this.O.addListener(new wcb(this, (byte) 19));
            w50.p(2.0f, this.O);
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
        pj6 pj6Var = this.d;
        pj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        zn6 zn6Var = new zn6(an.M(42.0f), pj6Var);
        zn6Var.e = 0.95f;
        spannableStringBuilder.setSpan(zn6Var, 0, 1, 33);
        pj6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = dm3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        pj6 pj6Var = this.d;
        pj6Var.setVisibility(0);
        ye0 ye0Var = this.I;
        int i = this.a;
        if (ye0Var == null) {
            ye0 ye0Var2 = new ye0(18.0f, i, pj6Var);
            this.I = ye0Var2;
            ye0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject f2 = kq7.w1(i).f2(n);
        if (f2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            ye0 ye0Var3 = this.I;
            je0 je0Var = ye0Var3.c;
            je0Var.o(f2);
            ye0Var3.b.T(f2, je0Var, null);
            spannableStringBuilder.setSpan(this.I, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) dm3.k(mfe.w0, n));
        pj6Var.setText(TextUtils.ellipsize(spannableStringBuilder, pj6Var.getPaint(), an.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, kq7.w1(i).t2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        pj6 pj6Var = this.d;
        pj6Var.setTextColor(textColor);
        pj6Var.setEmojiColor(textColor);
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
        int M = an.M(11.0f);
        int i7 = i6 / 2;
        pj6 pj6Var = this.d;
        pj6Var.layout(M, i7 - (pj6Var.getMeasuredHeight() / 2), pj6Var.getMeasuredWidth() + an.M(11.0f), (pj6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        dd ddVar = this.f;
        if (f > 0.0f) {
            ddVar.layout(((i5 - an.M(11.0f)) - this.P) - ddVar.getMeasuredWidth(), i7 - (ddVar.getMeasuredHeight() / 2), (i5 - an.M(11.0f)) - this.P, (ddVar.getMeasuredHeight() / 2) + i7);
        } else {
            ddVar.layout(an.M(4.66f) + pj6Var.getMeasuredWidth() + an.M(11.0f), i7 - (ddVar.getMeasuredHeight() / 2), ddVar.getMeasuredWidth() + an.M(4.66f) + pj6Var.getMeasuredWidth() + an.M(11.0f), (ddVar.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && ddVar.getLeft() != this.w) {
            ddVar.setTranslationX((-ddVar.getLeft()) + this.w);
            ddVar.animate().translationX(0.0f).setDuration(320L).setInterpolator(d93.h).start();
        }
        this.w = ddVar.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30));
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
        ofFloat.addUpdateListener(new f5e(this, (byte) 1));
        this.L.addListener(new sza((byte) 8, this, z));
        this.L.setInterpolator(d93.h);
        this.L.setDuration(320L);
        this.L.start();
    }

    @Override // hrd
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof e5e)) {
                return;
            }
            e5e e5eVar = (e5e) imageView.getDrawable();
            e5eVar.b.setColor(ord.u0(ord.xi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
