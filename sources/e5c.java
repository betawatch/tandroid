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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e5c extends FrameLayout implements qrb {
    public boolean E;
    public gc0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final trb b;
    public lga c;
    public final v86 d;
    public final hn e;
    public final xm4 f;
    public final ImageView h;
    public boolean n;
    public final mm r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public e5c(int i, trb trbVar, Context context) {
        super(context);
        this.r = new mm(360L, this, v43.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = xrb.U8;
        this.M = 0;
        this.a = i;
        this.b = trbVar;
        setClipChildren(false);
        setClipToPadding(false);
        v86 v86Var = new v86(context, trbVar);
        this.d = v86Var;
        v86Var.setTextSize(1, 14.0f);
        v86Var.setTypeface(hl.o());
        addView(v86Var, rwe.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        c3f.a(v86Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, rwe.e(34, 34, 17));
        hn hnVar = new hn(false, false, false);
        this.e = hnVar;
        hnVar.w(hl.M(11.0f));
        hnVar.x(hl.o());
        hnVar.N = hl.q.x;
        hnVar.b = 17;
        xm4 xm4Var = new xm4(this, context, trbVar);
        this.f = xm4Var;
        addView(xm4Var, rwe.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        c3f.a(xm4Var);
        h();
    }

    private int getMeasuringWidth() {
        float M = hl.M(16.66f);
        hn hnVar = this.e;
        return hl.M(11.0f) + this.d.getMeasuredWidth() + hl.M(11.0f) + (hnVar.d > 0.0f ? hl.M(4.66f) + ((int) Math.max(M, hnVar.d + hl.M(10.0f))) : 0) + this.M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = xrb.z6;
        trb trbVar = this.b;
        return fn2.f(this.y ? 1.0f : this.G, xrb.v0(i, trbVar), xrb.v0(xrb.Fi, trbVar));
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.Fi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        v86 v86Var = this.d;
        v86Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            gn2 gn2Var = new gn2(R.drawable.msg_filled_general, 0);
            gn2Var.I = 0.66f;
            gn2Var.J = 0.66f;
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new hm(tL_forumTopic.icon_emoji_id, v86Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        v86Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, ef7.s1(this.a).p2(j, this.x, null), z2);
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
        v86 v86Var = this.d;
        v86Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new gn2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        v86Var.setText(spannableStringBuilder);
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
            b5c b5cVar = new b5c(getContext());
            b5cVar.b.setColor(xrb.v0(xrb.Fi, this.b));
            imageView.setImageDrawable(b5cVar);
            i = 2131753049;
        } else {
            i = 2131754274;
        }
        String M0 = xd6.M0(i, null);
        v86 v86Var = this.d;
        v86Var.setText(M0);
        v86Var.setVisibility(z ? 8 : 0);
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
        float d = this.r.d(this.n);
        if (d > 0.0f) {
            if (this.c == null) {
                this.c = new lga(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.c.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, boolean z, boolean z2) {
        hn hnVar = this.e;
        if (i > 0) {
            this.J = z ? xrb.V8 : xrb.U8;
            hnVar.t(xd6.E(i, ','), z2, true);
        } else {
            this.J = xrb.V8;
            hnVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new c5c(this, (byte) 0));
            this.L.addListener(new mqb(this, (byte) 6));
            b00.o(2.0f, this.L);
            this.L.setDuration(200L);
            this.L.start();
        }
        this.K = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        v86 v86Var = this.d;
        v86Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        gd6 gd6Var = new gd6(hl.M(42.0f), v86Var);
        gd6Var.e = 0.95f;
        spannableStringBuilder.setSpan(gd6Var, 0, 1, 33);
        v86Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = ig3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        v86 v86Var = this.d;
        v86Var.setVisibility(0);
        gc0 gc0Var = this.F;
        int i = this.a;
        if (gc0Var == null) {
            gc0 gc0Var2 = new gc0(18.0f, i, v86Var);
            this.F = gc0Var2;
            gc0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = ef7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            gc0 gc0Var3 = this.F;
            rb0 rb0Var = gc0Var3.c;
            rb0Var.o(b2);
            gc0Var3.b.U(b2, rb0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) ig3.k(wec.t0, n));
        v86Var.setText(TextUtils.ellipsize(spannableStringBuilder, v86Var.getPaint(), hl.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, ef7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        v86 v86Var = this.d;
        v86Var.setTextColor(textColor);
        v86Var.setEmojiColor(textColor);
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
        int M = hl.M(11.0f);
        int i7 = i6 / 2;
        v86 v86Var = this.d;
        v86Var.layout(M, i7 - (v86Var.getMeasuredHeight() / 2), v86Var.getMeasuredWidth() + hl.M(11.0f), (v86Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        xm4 xm4Var = this.f;
        if (f > 0.0f) {
            xm4Var.layout(((i5 - hl.M(11.0f)) - this.M) - xm4Var.getMeasuredWidth(), i7 - (xm4Var.getMeasuredHeight() / 2), (i5 - hl.M(11.0f)) - this.M, (xm4Var.getMeasuredHeight() / 2) + i7);
        } else {
            xm4Var.layout(hl.M(4.66f) + v86Var.getMeasuredWidth() + hl.M(11.0f), i7 - (xm4Var.getMeasuredHeight() / 2), xm4Var.getMeasuredWidth() + hl.M(4.66f) + v86Var.getMeasuredWidth() + hl.M(11.0f), (xm4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && xm4Var.getLeft() != this.w) {
            xm4Var.setTranslationX((-xm4Var.getLeft()) + this.w);
            xm4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(v43.h).start();
        }
        this.w = xm4Var.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new c5c(this, (byte) 1));
        this.I.addListener(new a5a((byte) 10, this, z));
        this.I.setInterpolator(v43.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override // qrb
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof b5c)) {
                return;
            }
            b5c b5cVar = (b5c) imageView.getDrawable();
            b5cVar.b.setColor(xrb.v0(xrb.Fi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
