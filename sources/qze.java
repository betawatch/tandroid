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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qze extends FrameLayout implements rle {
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
    public uh6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ule b;
    public float b0;
    public uma c;
    public boolean c0;
    public final f7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final uo f;
    public final v91 h;
    public final cg0 n;
    public jze r;
    public final sd0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public qze(int i, ule uleVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = yle.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = uleVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, euh.d(-1, -1.0f, ex7.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        u0i.a(f7Var);
        uo uoVar = new uo(false, false, false);
        this.f = uoVar;
        uoVar.w(nm.M(11.0f));
        uoVar.x(nm.o());
        uoVar.u(yle.u0(yle.Q8, uleVar));
        uoVar.N = nm.q.x;
        uoVar.b = 17;
        v91 v91Var = new v91(this, context, uleVar);
        this.h = v91Var;
        v91Var.setWillNotDraw(false);
        v91Var.setPadding(0, nm.M(4.0f), 0, 0);
        f7Var.addView(v91Var, euh.r(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        this.n = cg0Var;
        FrameLayout.LayoutParams e = euh.e(34, 34, 17);
        this.e = e;
        v91Var.addView(cg0Var, e);
        this.s = new sd0((ule) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = yle.u0(yle.t6, uleVar);
        int i2 = yle.xi;
        textView.setTextColor(so2.f(this.b0, u0, yle.u0(i2, uleVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, euh.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, nm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = yle.Z(nm.M(2.33f), yle.u0(i2, uleVar));
        wme M = ane.M(i2);
        imageView.setBackground(Z);
        ane.j(imageView, Z, M, null, uleVar);
        addView(imageView, euh.d(6, -1.0f, ex7.z1, -3.0f, 3.0f, 0.0f, 3.0f));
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
            cg0Var.setAnimatedEmojiDrawable(cn.m(t9f.w0, tL_forumTopic.icon_emoji_id, null, 3));
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        } else {
            cg0Var.setAnimatedEmojiDrawable(null);
            cg0Var.setImageDrawable(lt4.e(tL_forumTopic));
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, mk7.w1(this.a).t2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.I != z3) {
            this.I = z3;
        }
        h();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = fj6.M0(2131747852, null);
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
        String M0 = fj6.M0(z ? 2131753019 : 2131754241, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            jze jzeVar = new jze(getContext());
            jzeVar.b.setColor(yle.u0(yle.xi, this.b));
            cg0Var.setImageDrawable(jzeVar);
            this.r = jzeVar;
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
            this.J = yle.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                to2 to2Var = new to2(R.drawable.mini_like_filled, 0);
                to2Var.L = 0.8f;
                to2Var.M = 0.8f;
                to2Var.K = 0.5f;
                to2Var.r = -nm.M(3.0f);
                to2Var.s = 0.0f;
                spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            uoVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.J = z ? yle.P8 : yle.O8;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                to2 to2Var2 = new to2(R.drawable.mini_mention_filled_16, 0);
                to2Var2.L = 0.8f;
                to2Var2.M = 0.8f;
                to2Var2.K = 0.5f;
                to2Var2.r = -nm.M(3.0f);
                to2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(to2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            uoVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.J = z ? yle.P8 : yle.O8;
            uoVar.t(fj6.E(i, ','), z4, true);
        } else {
            this.J = yle.P8;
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
            ofFloat.addUpdateListener(new oze(this, b));
            this.Q.addListener(new eza(this, (byte) 21));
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
        xh6 xh6Var = new xh6(M, textView);
        xh6Var.e = 0.75f;
        spannableStringBuilder.setSpan(xh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        uh6 uh6Var = this.U;
        if (uh6Var == null) {
            ule uleVar = this.b;
            uh6 uh6Var2 = new uh6(uleVar);
            this.U = uh6Var2;
            uh6Var2.j(38.0f);
            this.U.setCallback(cg0Var);
            int u0 = yle.u0(yle.t6, uleVar);
            this.U.g(yle.q1(0.15f, u0), yle.q1(0.5f, u0), yle.q1(0.6f, u0), yle.q1(0.15f, u0));
            uh6Var = this.U;
            uh6Var.n = false;
        }
        cg0Var.setImageDrawable(uh6Var);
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
        long n = gj3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.R;
        this.R = n;
        String k = gj3.k(t9f.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        cg0 cg0Var = this.n;
        sd0 sd0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(n));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-n));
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
        int i = yle.t6;
        ule uleVar = this.b;
        int f = so2.f(this.S ? 1.0f : this.b0, yle.u0(i, uleVar), yle.u0(yle.xi, uleVar));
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
        int i = yle.t6;
        ule uleVar = this.b;
        this.w.setTextColor(so2.f(this.S ? 1.0f : this.b0, yle.u0(i, uleVar), yle.u0(yle.xi, uleVar)));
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
        ofFloat.addUpdateListener(new oze(this, (byte) 0));
        this.d0.addListener(new uqa(this, z, (byte) 9));
        this.d0.setInterpolator(i63.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override // rle
    public final void updateColors() {
        try {
            TextView textView = this.w;
            ule uleVar = this.b;
            if (textView != null) {
                textView.setTextColor(so2.f(this.S ? 1.0f : this.b0, yle.u0(yle.t6, uleVar), yle.u0(yle.xi, uleVar)));
            }
            cg0 cg0Var = this.n;
            if (cg0Var != null) {
                int f = so2.f(this.S ? 1.0f : this.b0, yle.u0(yle.t6, uleVar), yle.u0(yle.xi, uleVar));
                if (!this.V || f != this.a0 || this.T != this.W) {
                    g();
                }
            }
            jze jzeVar = this.r;
            if (jzeVar != null) {
                jzeVar.b.setColor(yle.u0(yle.xi, uleVar));
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u0 = yle.u0(yle.t6, uleVar);
                this.U.g(yle.q1(0.15f, u0), yle.q1(0.5f, u0), yle.q1(0.6f, u0), yle.q1(0.15f, u0));
                this.U.n = false;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
