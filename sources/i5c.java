// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i5c extends FrameLayout implements qrb {
    public boolean E;
    public boolean F;
    public int G;
    public SpannableStringBuilder H;
    public SpannableStringBuilder I;
    public int J;
    public boolean K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public long O;
    public boolean P;
    public boolean Q;
    public dd6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final trb b;
    public lga c;
    public final f7 d;
    public final FrameLayout.LayoutParams e;
    public final hn f;
    public final c81 h;
    public final de0 n;
    public b5c r;
    public final rb0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public i5c(int i, trb trbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = xrb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = trbVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, rwe.d(-1, -1.0f, lq7.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        c3f.a(f7Var);
        hn hnVar = new hn(false, false, false);
        this.f = hnVar;
        hnVar.w(hl.M(11.0f));
        hnVar.x(hl.o());
        hnVar.u(xrb.v0(xrb.W8, trbVar));
        hnVar.N = hl.q.x;
        hnVar.b = 17;
        c81 c81Var = new c81(this, context, trbVar);
        this.h = c81Var;
        c81Var.setWillNotDraw(false);
        c81Var.setPadding(0, hl.M(4.0f), 0, 0);
        f7Var.addView(c81Var, rwe.r(-1, -2, 17));
        de0 de0Var = new de0(context);
        this.n = de0Var;
        FrameLayout.LayoutParams e = rwe.e(34, 34, 17);
        this.e = e;
        c81Var.addView(de0Var, e);
        this.s = new rb0((trb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int v0 = xrb.v0(xrb.z6, trbVar);
        int i2 = xrb.Fi;
        textView.setTextColor(fn2.f(this.V, v0, xrb.v0(i2, trbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(hl.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, rwe.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, hl.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = xrb.b0(hl.M(2.33f), xrb.v0(i2, trbVar));
        rsb M = vsb.M(i2);
        imageView.setBackground(b0);
        vsb.j(imageView, b0, M, null, trbVar);
        addView(imageView, rwe.d(6, -1.0f, lq7.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-hl.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.n.setRoundRadius(hl.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, hl.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? hl.M(28.0f) : hl.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? hl.M(28.0f) : hl.M(30.0f);
    }

    public final void a(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.O;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.Q = false;
        this.O = j3;
        this.P = false;
        String str = tL_forumTopic.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = tL_forumTopic.id;
        de0 de0Var = this.n;
        if (i == 1) {
            this.Q = true;
            de0Var.b();
            de0Var.setAnimatedEmojiDrawable(null);
            de0Var.setImageResource(R.drawable.msg_filled_general);
            de0Var.setScaleX(0.66f);
            de0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            de0Var.b();
            de0Var.setAnimatedEmojiDrawable(wl.m(wec.t0, tL_forumTopic.icon_emoji_id, null, 3));
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        } else {
            de0Var.setAnimatedEmojiDrawable(null);
            de0Var.setImageDrawable(up4.f(tL_forumTopic));
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, ef7.s1(this.a).p2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.F != z3) {
            this.F = z3;
        }
        h();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = xd6.M0(2131747997, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        de0 de0Var = this.n;
        de0Var.b();
        de0Var.setAnimatedEmojiDrawable(null);
        de0Var.setImageResource(R.drawable.emoji_tabs_new3);
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        setLayout(z2);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        String M0 = xd6.M0(z ? 2131753049 : 2131754273, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        de0 de0Var = this.n;
        de0Var.b();
        de0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            b5c b5cVar = new b5c(getContext());
            b5cVar.b.setColor(xrb.v0(xrb.Fi, this.b));
            de0Var.setImageDrawable(b5cVar);
            this.r = b5cVar;
        } else {
            de0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        hn hnVar = this.f;
        byte b = 1;
        if (z3) {
            this.G = xrb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                gn2 gn2Var = new gn2(R.drawable.mini_like_filled, 0);
                gn2Var.I = 0.8f;
                gn2Var.J = 0.8f;
                gn2Var.H = 0.5f;
                gn2Var.r = -hl.M(3.0f);
                gn2Var.s = 0.0f;
                spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            hnVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.G = z ? xrb.V8 : xrb.U8;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                gn2 gn2Var2 = new gn2(R.drawable.mini_mention_filled_16, 0);
                gn2Var2.I = 0.8f;
                gn2Var2.J = 0.8f;
                gn2Var2.H = 0.5f;
                gn2Var2.r = -hl.M(3.0f);
                gn2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(gn2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            hnVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.G = z ? xrb.V8 : xrb.U8;
            hnVar.t(xd6.E(i, ','), z4, true);
        } else {
            this.G = xrb.V8;
            hnVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new g5c(this, b));
            this.N.addListener(new mqb(this, (byte) 7));
            b00.o(2.0f, this.N);
            this.N.setDuration(200L);
            this.N.start();
        }
        this.J = i;
        this.K = z2;
        this.L = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = hl.M(38.0f);
        TextView textView = this.w;
        gd6 gd6Var = new gd6(M, textView);
        gd6Var.e = 0.75f;
        spannableStringBuilder.setSpan(gd6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        de0 de0Var = this.n;
        de0Var.b();
        de0Var.setAnimatedEmojiDrawable(null);
        dd6 dd6Var = this.R;
        if (dd6Var == null) {
            trb trbVar = this.b;
            dd6 dd6Var2 = new dd6(trbVar);
            this.R = dd6Var2;
            dd6Var2.j(38.0f);
            this.R.setCallback(de0Var);
            int v0 = xrb.v0(xrb.z6, trbVar);
            this.R.g(xrb.p1(0.15f, v0), xrb.p1(0.5f, v0), xrb.p1(0.6f, v0), xrb.p1(0.15f, v0));
            dd6Var = this.R;
            dd6Var.n = false;
        }
        de0Var.setImageDrawable(dd6Var);
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
        h();
    }

    public final void f(TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        this.P = false;
        this.Q = false;
        long n = ig3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.O;
        this.O = n;
        String k = ig3.k(wec.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        de0 de0Var = this.n;
        rb0 rb0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(n));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
        } else {
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-n));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.F) {
            this.F = false;
        }
    }

    public final void g() {
        int i = xrb.z6;
        trb trbVar = this.b;
        int f = fn2.f(this.P ? 1.0f : this.V, xrb.v0(i, trbVar), xrb.v0(xrb.Fi, trbVar));
        this.S = true;
        this.U = f;
        boolean z = this.Q;
        this.T = z;
        de0 de0Var = this.n;
        if (z) {
            de0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            de0Var.setColorFilter(null);
        }
        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        de0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.V) * (-hl.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.V <= 0.0f ? 8 : 0);
        int i = xrb.z6;
        trb trbVar = this.b;
        this.w.setTextColor(fn2.f(this.P ? 1.0f : this.V, xrb.v0(i, trbVar), xrb.v0(xrb.Fi, trbVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(64.0f), TLObject.FLAG_30), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, z ? 1.0f : 0.0f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new g5c(this, (byte) 0));
        this.a0.addListener(new a5a((byte) 11, this, z));
        this.a0.setInterpolator(v43.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override // qrb
    public final void updateColors() {
        try {
            TextView textView = this.w;
            trb trbVar = this.b;
            if (textView != null) {
                textView.setTextColor(fn2.f(this.P ? 1.0f : this.V, xrb.v0(xrb.z6, trbVar), xrb.v0(xrb.Fi, trbVar)));
            }
            de0 de0Var = this.n;
            if (de0Var != null) {
                int f = fn2.f(this.P ? 1.0f : this.V, xrb.v0(xrb.z6, trbVar), xrb.v0(xrb.Fi, trbVar));
                if (!this.S || f != this.U || this.Q != this.T) {
                    g();
                }
            }
            b5c b5cVar = this.r;
            if (b5cVar != null) {
                b5cVar.b.setColor(xrb.v0(xrb.Fi, trbVar));
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
            if (this.R != null) {
                int v0 = xrb.v0(xrb.z6, trbVar);
                this.R.g(xrb.p1(0.15f, v0), xrb.p1(0.5f, v0), xrb.p1(0.6f, v0), xrb.p1(0.15f, v0));
                this.R.n = false;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
