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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u3e extends FrameLayout implements ypd {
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
    public final bqd b;
    public jua c;
    public final nj6 d;
    public final hp e;
    public final dd f;
    public final ImageView h;
    public boolean n;
    public final go r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public u3e(int i, bqd bqdVar, Context context) {
        super(context);
        this.r = new go(360L, this, c93.h);
        this.s = false;
        this.y = false;
        this.H = false;
        this.M = fqd.O8;
        this.P = 0;
        this.a = i;
        this.b = bqdVar;
        setClipChildren(false);
        setClipToPadding(false);
        nj6 nj6Var = new nj6(context, bqdVar);
        this.d = nj6Var;
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setTypeface(an.o());
        addView(nj6Var, hyg.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        y4h.a(nj6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, hyg.e(34, 34, 17));
        hp hpVar = new hp(false, false, false);
        this.e = hpVar;
        hpVar.w(an.M(11.0f));
        hpVar.x(an.o());
        hpVar.N = an.q.x;
        hpVar.b = 17;
        dd ddVar = new dd(this, context, bqdVar);
        this.f = ddVar;
        addView(ddVar, hyg.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        y4h.a(ddVar);
        h();
    }

    private int getMeasuringWidth() {
        float M = an.M(16.66f);
        hp hpVar = this.e;
        return an.M(11.0f) + this.d.getMeasuredWidth() + an.M(11.0f) + (hpVar.d > 0.0f ? an.M(4.66f) + ((int) Math.max(M, hpVar.d + an.M(10.0f))) : 0) + this.P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = fqd.t6;
        bqd bqdVar = this.b;
        return fr2.f(this.y ? 1.0f : this.J, fqd.u0(i, bqdVar), fqd.u0(fqd.xi, bqdVar));
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.xi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        nj6 nj6Var = this.d;
        nj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            gr2 gr2Var = new gr2(R.drawable.msg_filled_general, 0);
            gr2Var.L = 0.66f;
            gr2Var.M = 0.66f;
            spannableStringBuilder.setSpan(gr2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new ao(tL_forumTopic.icon_emoji_id, nj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        nj6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, wp7.w1(this.a).t2(j, this.x, null), z2);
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
        nj6 nj6Var = this.d;
        nj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new gr2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        nj6Var.setText(spannableStringBuilder);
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
            r3e r3eVar = new r3e(getContext());
            r3eVar.b.setColor(fqd.u0(fqd.xi, this.b));
            imageView.setImageDrawable(r3eVar);
            i = 2131753019;
        } else {
            i = 2131754242;
        }
        String M0 = oo6.M0(i, null);
        nj6 nj6Var = this.d;
        nj6Var.setText(M0);
        nj6Var.setVisibility(z ? 8 : 0);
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
                this.c = new jua(this);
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
            this.M = z ? fqd.P8 : fqd.O8;
            hpVar.t(oo6.E(i, ','), z2, true);
        } else {
            this.M = fqd.P8;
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
            ofFloat.addUpdateListener(new s3e(this, (byte) 0));
            this.O.addListener(new xbb(this, (byte) 19));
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
        nj6 nj6Var = this.d;
        nj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        xn6 xn6Var = new xn6(an.M(42.0f), nj6Var);
        xn6Var.e = 0.95f;
        spannableStringBuilder.setSpan(xn6Var, 0, 1, 33);
        nj6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = cm3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        nj6 nj6Var = this.d;
        nj6Var.setVisibility(0);
        ye0 ye0Var = this.I;
        int i = this.a;
        if (ye0Var == null) {
            ye0 ye0Var2 = new ye0(18.0f, i, nj6Var);
            this.I = ye0Var2;
            ye0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject f2 = wp7.w1(i).f2(n);
        if (f2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            ye0 ye0Var3 = this.I;
            je0 je0Var = ye0Var3.c;
            je0Var.o(f2);
            ye0Var3.b.T(f2, je0Var, null);
            spannableStringBuilder.setSpan(this.I, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) cm3.k(aee.w0, n));
        nj6Var.setText(TextUtils.ellipsize(spannableStringBuilder, nj6Var.getPaint(), an.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, wp7.w1(i).t2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        nj6 nj6Var = this.d;
        nj6Var.setTextColor(textColor);
        nj6Var.setEmojiColor(textColor);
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
        nj6 nj6Var = this.d;
        nj6Var.layout(M, i7 - (nj6Var.getMeasuredHeight() / 2), nj6Var.getMeasuredWidth() + an.M(11.0f), (nj6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        dd ddVar = this.f;
        if (f > 0.0f) {
            ddVar.layout(((i5 - an.M(11.0f)) - this.P) - ddVar.getMeasuredWidth(), i7 - (ddVar.getMeasuredHeight() / 2), (i5 - an.M(11.0f)) - this.P, (ddVar.getMeasuredHeight() / 2) + i7);
        } else {
            ddVar.layout(an.M(4.66f) + nj6Var.getMeasuredWidth() + an.M(11.0f), i7 - (ddVar.getMeasuredHeight() / 2), ddVar.getMeasuredWidth() + an.M(4.66f) + nj6Var.getMeasuredWidth() + an.M(11.0f), (ddVar.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && ddVar.getLeft() != this.w) {
            ddVar.setTranslationX((-ddVar.getLeft()) + this.w);
            ddVar.animate().translationX(0.0f).setDuration(320L).setInterpolator(c93.h).start();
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
        ofFloat.addUpdateListener(new s3e(this, (byte) 1));
        this.L.addListener(new tya((byte) 8, this, z));
        this.L.setInterpolator(c93.h);
        this.L.setDuration(320L);
        this.L.start();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof r3e)) {
                return;
            }
            r3e r3eVar = (r3e) imageView.getDrawable();
            r3eVar.b.setColor(fqd.u0(fqd.xi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
