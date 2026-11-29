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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l4c extends FrameLayout implements tqb {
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
    public uc6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final wqb b;
    public lfa c;
    public final f7 d;
    public final FrameLayout.LayoutParams e;
    public final io f;
    public final d91 h;
    public final df0 n;
    public e4c r;
    public final rc0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public l4c(int i, wqb wqbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = brb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = wqbVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, dve.d(-1, -1.0f, op7.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        s1f.a(f7Var);
        io ioVar = new io(false, false, false);
        this.f = ioVar;
        ioVar.w(hm.L(11.0f));
        ioVar.x(hm.o());
        ioVar.u(brb.v0(brb.W8, wqbVar));
        ioVar.N = hm.q.x;
        ioVar.b = 17;
        d91 d91Var = new d91(this, context, wqbVar);
        this.h = d91Var;
        d91Var.setWillNotDraw(false);
        d91Var.setPadding(0, hm.L(4.0f), 0, 0);
        f7Var.addView(d91Var, dve.r(-1, -2, 17));
        df0 df0Var = new df0(context);
        this.n = df0Var;
        FrameLayout.LayoutParams e = dve.e(34, 34, 17);
        this.e = e;
        d91Var.addView(df0Var, e);
        this.s = new rc0((wqb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int v0 = brb.v0(brb.z6, wqbVar);
        int i2 = brb.Fi;
        textView.setTextColor(co2.f(this.V, v0, brb.v0(i2, wqbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(hm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, dve.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, hm.L(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = brb.b0(hm.L(2.33f), brb.v0(i2, wqbVar));
        wrb M = asb.M(i2);
        imageView.setBackground(b0);
        asb.j(imageView, b0, M, null, wqbVar);
        addView(imageView, dve.d(6, -1.0f, op7.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-hm.L(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.n.setRoundRadius(hm.L(z ? 36.0f : 3.0f));
        this.h.setPadding(0, hm.L(z ? 7.0f : 4.0f), 0, 0);
        int L = z ? hm.L(28.0f) : hm.L(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = L;
        layoutParams.height = z ? hm.L(28.0f) : hm.L(30.0f);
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
        df0 df0Var = this.n;
        if (i == 1) {
            this.Q = true;
            df0Var.b();
            df0Var.setAnimatedEmojiDrawable(null);
            df0Var.setImageResource(R.drawable.msg_filled_general);
            df0Var.setScaleX(0.66f);
            df0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            df0Var.b();
            df0Var.setAnimatedEmojiDrawable(wm.m(aec.t0, tL_forumTopic.icon_emoji_id, null, 3));
            df0Var.setScaleX(1.0f);
            df0Var.setScaleY(1.0f);
        } else {
            df0Var.setAnimatedEmojiDrawable(null);
            df0Var.setImageDrawable(up4.f(tL_forumTopic));
            df0Var.setScaleX(1.0f);
            df0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, ye7.t1(this.a).q2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.F != z3) {
            this.F = z3;
        }
        h();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = nd6.M0(2131747973, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        df0 df0Var = this.n;
        df0Var.b();
        df0Var.setAnimatedEmojiDrawable(null);
        df0Var.setImageResource(R.drawable.emoji_tabs_new3);
        df0Var.setScaleX(1.0f);
        df0Var.setScaleY(1.0f);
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
        String M0 = nd6.M0(z ? 2131753025 : 2131754249, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        df0 df0Var = this.n;
        df0Var.b();
        df0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            e4c e4cVar = new e4c(getContext());
            e4cVar.b.setColor(brb.v0(brb.Fi, this.b));
            df0Var.setImageDrawable(e4cVar);
            this.r = e4cVar;
        } else {
            df0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        df0Var.setScaleX(1.0f);
        df0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        io ioVar = this.f;
        byte b = 1;
        if (z3) {
            this.G = brb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                do2 do2Var = new do2(R.drawable.mini_like_filled, 0);
                do2Var.I = 0.8f;
                do2Var.J = 0.8f;
                do2Var.H = 0.5f;
                do2Var.r = -hm.L(3.0f);
                do2Var.s = 0.0f;
                spannableStringBuilder.setSpan(do2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            ioVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.G = z ? brb.V8 : brb.U8;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                do2 do2Var2 = new do2(R.drawable.mini_mention_filled_16, 0);
                do2Var2.I = 0.8f;
                do2Var2.J = 0.8f;
                do2Var2.H = 0.5f;
                do2Var2.r = -hm.L(3.0f);
                do2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(do2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            ioVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.G = z ? brb.V8 : brb.U8;
            ioVar.t(nd6.E(i, ','), z4, true);
        } else {
            this.G = brb.V8;
            ioVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new j4c(this, b));
            this.N.addListener(new ocb(this, (byte) 9));
            b10.o(2.0f, this.N);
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
        int L = hm.L(38.0f);
        TextView textView = this.w;
        xc6 xc6Var = new xc6(L, textView);
        xc6Var.e = 0.75f;
        spannableStringBuilder.setSpan(xc6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        df0 df0Var = this.n;
        df0Var.b();
        df0Var.setAnimatedEmojiDrawable(null);
        uc6 uc6Var = this.R;
        if (uc6Var == null) {
            wqb wqbVar = this.b;
            uc6 uc6Var2 = new uc6(wqbVar);
            this.R = uc6Var2;
            uc6Var2.j(38.0f);
            this.R.setCallback(df0Var);
            int v0 = brb.v0(brb.z6, wqbVar);
            this.R.g(brb.p1(0.15f, v0), brb.p1(0.5f, v0), brb.p1(0.6f, v0), brb.p1(0.15f, v0));
            uc6Var = this.R;
            uc6Var.n = false;
        }
        df0Var.setImageDrawable(uc6Var);
        df0Var.setScaleX(1.0f);
        df0Var.setScaleY(1.0f);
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
        long n = fh3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.O;
        this.O = n;
        String k = fh3.k(aec.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        df0 df0Var = this.n;
        rc0 rc0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(n));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-n));
            rc0Var.p(N0);
            df0Var.g(N0, rc0Var);
        }
        df0Var.setScaleX(1.0f);
        df0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.F) {
            this.F = false;
        }
    }

    public final void g() {
        int i = brb.z6;
        wqb wqbVar = this.b;
        int f = co2.f(this.P ? 1.0f : this.V, brb.v0(i, wqbVar), brb.v0(brb.Fi, wqbVar));
        this.S = true;
        this.U = f;
        boolean z = this.Q;
        this.T = z;
        df0 df0Var = this.n;
        if (z) {
            df0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            df0Var.setColorFilter(null);
        }
        df0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        df0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.V) * (-hm.L(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.V <= 0.0f ? 8 : 0);
        int i = brb.z6;
        wqb wqbVar = this.b;
        this.w.setTextColor(co2.f(this.P ? 1.0f : this.V, brb.v0(i, wqbVar), brb.v0(brb.Fi, wqbVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(64.0f), TLObject.FLAG_30), i2);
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
        ofFloat.addUpdateListener(new j4c(this, (byte) 0));
        this.a0.addListener(new b4a((byte) 11, this, z));
        this.a0.setInterpolator(r53.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            TextView textView = this.w;
            wqb wqbVar = this.b;
            if (textView != null) {
                textView.setTextColor(co2.f(this.P ? 1.0f : this.V, brb.v0(brb.z6, wqbVar), brb.v0(brb.Fi, wqbVar)));
            }
            df0 df0Var = this.n;
            if (df0Var != null) {
                int f = co2.f(this.P ? 1.0f : this.V, brb.v0(brb.z6, wqbVar), brb.v0(brb.Fi, wqbVar));
                if (!this.S || f != this.U || this.Q != this.T) {
                    g();
                }
            }
            e4c e4cVar = this.r;
            if (e4cVar != null) {
                e4cVar.b.setColor(brb.v0(brb.Fi, wqbVar));
                if (df0Var != null) {
                    df0Var.invalidate();
                }
            }
            if (this.R != null) {
                int v0 = brb.v0(brb.z6, wqbVar);
                this.R.g(brb.p1(0.15f, v0), brb.p1(0.5f, v0), brb.p1(0.6f, v0), brb.p1(0.15f, v0));
                this.R.n = false;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
