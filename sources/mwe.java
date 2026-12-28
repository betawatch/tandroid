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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mwe extends FrameLayout implements tie {
    public boolean H;
    public boolean I;
    public int J;
    public SpannableStringBuilder K;
    public SpannableStringBuilder L;
    public int M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public long R;
    public boolean S;
    public boolean T;
    public qh6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final wie b;
    public float b0;
    public zka c;
    public boolean c0;
    public final f7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final uo f;
    public final u91 h;
    public final cg0 n;
    public fwe r;
    public final sd0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public mwe(int i, wie wieVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = aje.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = wieVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, nqh.d(-1, -1.0f, yv7.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        cxh.a(f7Var);
        uo uoVar = new uo(false, false, false);
        this.f = uoVar;
        uoVar.w(nm.M(11.0f));
        uoVar.x(nm.o());
        uoVar.u(aje.u0(aje.Q8, wieVar));
        uoVar.N = nm.q.x;
        uoVar.b = 17;
        u91 u91Var = new u91(this, context, wieVar);
        this.h = u91Var;
        u91Var.setWillNotDraw(false);
        u91Var.setPadding(0, nm.M(4.0f), 0, 0);
        f7Var.addView(u91Var, nqh.r(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        this.n = cg0Var;
        FrameLayout.LayoutParams e = nqh.e(34, 34, 17);
        this.e = e;
        u91Var.addView(cg0Var, e);
        this.s = new sd0((wie) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = aje.u0(aje.t6, wieVar);
        int i2 = aje.xi;
        textView.setTextColor(ro2.f(this.b0, u0, aje.u0(i2, wieVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, nqh.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, nm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = aje.Z(nm.M(2.33f), aje.u0(i2, wieVar));
        yje M = cke.M(i2);
        imageView.setBackground(Z);
        cke.j(imageView, Z, M, null, wieVar);
        addView(imageView, nqh.d(6, -1.0f, yv7.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-nm.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.n.setRoundRadius(nm.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, nm.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? nm.M(28.0f) : nm.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? nm.M(28.0f) : nm.M(30.0f);
    }

    public final void a(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.R;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.T = false;
        this.R = j3;
        this.S = false;
        String str = tL_forumTopic.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = tL_forumTopic.id;
        cg0 cg0Var = this.n;
        if (i == 1) {
            this.T = true;
            cg0Var.c();
            cg0Var.setAnimatedEmojiDrawable(null);
            cg0Var.setImageResource(R.drawable.msg_filled_general);
            cg0Var.setScaleX(0.66f);
            cg0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            cg0Var.c();
            cg0Var.setAnimatedEmojiDrawable(cn.m(b6f.w0, tL_forumTopic.icon_emoji_id, null, 3));
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        } else {
            cg0Var.setAnimatedEmojiDrawable(null);
            cg0Var.setImageDrawable(kt4.e(tL_forumTopic));
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, gj7.w1(this.a).t2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.I != z3) {
            this.I = z3;
        }
        h();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = ki6.M0(2131747885, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        cg0Var.setImageResource(R.drawable.emoji_tabs_new3);
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        setLayout(z2);
        this.R = -1L;
        this.T = true;
        this.S = false;
        String M0 = ki6.M0(z ? 2131753019 : 2131754241, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            fwe fweVar = new fwe(getContext());
            fweVar.b.setColor(aje.u0(aje.xi, this.b));
            cg0Var.setImageDrawable(fweVar);
            this.r = fweVar;
        } else {
            cg0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        uo uoVar = this.f;
        byte b = 1;
        if (z3) {
            this.J = aje.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                so2 so2Var = new so2(R.drawable.mini_like_filled, 0);
                so2Var.L = 0.8f;
                so2Var.M = 0.8f;
                so2Var.K = 0.5f;
                so2Var.r = -nm.M(3.0f);
                so2Var.s = 0.0f;
                spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            uoVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.J = z ? aje.P8 : aje.O8;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                so2 so2Var2 = new so2(R.drawable.mini_mention_filled_16, 0);
                so2Var2.L = 0.8f;
                so2Var2.M = 0.8f;
                so2Var2.K = 0.5f;
                so2Var2.r = -nm.M(3.0f);
                so2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(so2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            uoVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.J = z ? aje.P8 : aje.O8;
            uoVar.t(ki6.E(i, ','), z4, true);
        } else {
            this.J = aje.P8;
            uoVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new kwe(this, b));
            this.Q.addListener(new jxa(this, (byte) 21));
            h50.p(2.0f, this.Q);
            this.Q.setDuration(200L);
            this.Q.start();
        }
        this.M = i;
        this.N = z2;
        this.O = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.R = -1L;
        this.T = true;
        this.S = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = nm.M(38.0f);
        TextView textView = this.w;
        th6 th6Var = new th6(M, textView);
        th6Var.e = 0.75f;
        spannableStringBuilder.setSpan(th6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        qh6 qh6Var = this.U;
        if (qh6Var == null) {
            wie wieVar = this.b;
            qh6 qh6Var2 = new qh6(wieVar);
            this.U = qh6Var2;
            qh6Var2.k(38.0f);
            this.U.setCallback(cg0Var);
            int u0 = aje.u0(aje.t6, wieVar);
            this.U.h(aje.q1(0.15f, u0), aje.q1(0.5f, u0), aje.q1(0.6f, u0), aje.q1(0.15f, u0));
            qh6Var = this.U;
            qh6Var.n = false;
        }
        cg0Var.setImageDrawable(qh6Var);
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
        h();
    }

    public final void f(TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        this.S = false;
        this.T = false;
        long n = fj3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.R;
        this.R = n;
        String k = fj3.k(b6f.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        cg0 cg0Var = this.n;
        sd0 sd0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(n));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-n));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        int i = aje.t6;
        wie wieVar = this.b;
        int f = ro2.f(this.S ? 1.0f : this.b0, aje.u0(i, wieVar), aje.u0(aje.xi, wieVar));
        this.V = true;
        this.a0 = f;
        boolean z = this.T;
        this.W = z;
        cg0 cg0Var = this.n;
        if (z) {
            cg0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            cg0Var.setColorFilter(null);
        }
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        cg0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.b0) * (-nm.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.b0 <= 0.0f ? 8 : 0);
        int i = aje.t6;
        wie wieVar = this.b;
        this.w.setTextColor(ro2.f(this.S ? 1.0f : this.b0, aje.u0(i, wieVar), aje.u0(aje.xi, wieVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(64.0f), TLObject.FLAG_30), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new kwe(this, (byte) 0));
        this.d0.addListener(new bpa(this, z, (byte) 9));
        this.d0.setInterpolator(h63.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override // tie
    public final void updateColors() {
        try {
            TextView textView = this.w;
            wie wieVar = this.b;
            if (textView != null) {
                textView.setTextColor(ro2.f(this.S ? 1.0f : this.b0, aje.u0(aje.t6, wieVar), aje.u0(aje.xi, wieVar)));
            }
            cg0 cg0Var = this.n;
            if (cg0Var != null) {
                int f = ro2.f(this.S ? 1.0f : this.b0, aje.u0(aje.t6, wieVar), aje.u0(aje.xi, wieVar));
                if (!this.V || f != this.a0 || this.T != this.W) {
                    g();
                }
            }
            fwe fweVar = this.r;
            if (fweVar != null) {
                fweVar.b.setColor(aje.u0(aje.xi, wieVar));
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u0 = aje.u0(aje.t6, wieVar);
                this.U.h(aje.q1(0.15f, u0), aje.q1(0.5f, u0), aje.q1(0.6f, u0), aje.q1(0.15f, u0));
                this.U.n = false;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
