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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dkc extends FrameLayout implements c6c {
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
    public um6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final f6c b;
    public float b0;
    public bua c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final jo f;
    public final ga1 h;
    public final xf0 n;
    public wjc r;
    public final ld0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public dkc(int i, f6c f6cVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = j6c.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = f6cVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, zdf.d(-1, -1.0f, v18.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        nkf.a(h7Var);
        jo joVar = new jo(false, false, false);
        this.f = joVar;
        joVar.w(cm.M(11.0f));
        joVar.x(cm.o());
        joVar.u(j6c.u0(j6c.Q8, f6cVar));
        joVar.N = cm.q.x;
        joVar.b = 17;
        ga1 ga1Var = new ga1(this, context, f6cVar);
        this.h = ga1Var;
        ga1Var.setWillNotDraw(false);
        ga1Var.setPadding(0, cm.M(4.0f), 0, 0);
        h7Var.addView(ga1Var, zdf.r(-1, -2, 17));
        xf0 xf0Var = new xf0(context);
        this.n = xf0Var;
        FrameLayout.LayoutParams e = zdf.e(34, 34, 17);
        this.e = e;
        ga1Var.addView(xf0Var, e);
        this.s = new ld0((f6c) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = j6c.u0(j6c.t6, f6cVar);
        int i2 = j6c.xi;
        textView.setTextColor(lq2.f(this.b0, u0, j6c.u0(i2, f6cVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(cm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, zdf.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, cm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Y = j6c.Y(cm.M(2.33f), j6c.u0(i2, f6cVar));
        i7c M = m7c.M(i2);
        imageView.setBackground(Y);
        m7c.j(imageView, Y, M, null, f6cVar);
        addView(imageView, zdf.d(6, -1.0f, v18.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-cm.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.n.setRoundRadius(cm.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, cm.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? cm.M(28.0f) : cm.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? cm.M(28.0f) : cm.M(30.0f);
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
        xf0 xf0Var = this.n;
        if (i == 1) {
            this.T = true;
            xf0Var.c();
            xf0Var.setAnimatedEmojiDrawable(null);
            xf0Var.setImageResource(R.drawable.msg_filled_general);
            xf0Var.setScaleX(0.66f);
            xf0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            xf0Var.c();
            xf0Var.setAnimatedEmojiDrawable(rm.m(ztc.w0, tL_forumTopic.icon_emoji_id, null, 3));
            xf0Var.setScaleX(1.0f);
            xf0Var.setScaleY(1.0f);
        } else {
            xf0Var.setAnimatedEmojiDrawable(null);
            xf0Var.setImageDrawable(lw4.e(tL_forumTopic));
            xf0Var.setScaleX(1.0f);
            xf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, ep7.s1(this.a).p2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.I != z3) {
            this.I = z3;
        }
        h();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = on6.M0(2131747926, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        xf0 xf0Var = this.n;
        xf0Var.c();
        xf0Var.setAnimatedEmojiDrawable(null);
        xf0Var.setImageResource(R.drawable.emoji_tabs_new3);
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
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
        String M0 = on6.M0(z ? 2131753051 : 2131754273, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        xf0 xf0Var = this.n;
        xf0Var.c();
        xf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            wjc wjcVar = new wjc(getContext());
            wjcVar.b.setColor(j6c.u0(j6c.xi, this.b));
            xf0Var.setImageDrawable(wjcVar);
            this.r = wjcVar;
        } else {
            xf0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        jo joVar = this.f;
        byte b = 1;
        if (z3) {
            this.J = j6c.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                mq2 mq2Var = new mq2(R.drawable.mini_like_filled, 0);
                mq2Var.L = 0.8f;
                mq2Var.M = 0.8f;
                mq2Var.K = 0.5f;
                mq2Var.r = -cm.M(3.0f);
                mq2Var.s = 0.0f;
                spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            joVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.J = z ? j6c.P8 : j6c.O8;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                mq2 mq2Var2 = new mq2(R.drawable.mini_mention_filled_16, 0);
                mq2Var2.L = 0.8f;
                mq2Var2.M = 0.8f;
                mq2Var2.K = 0.5f;
                mq2Var2.r = -cm.M(3.0f);
                mq2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(mq2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            joVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.J = z ? j6c.P8 : j6c.O8;
            joVar.t(on6.E(i, ','), z4, true);
        } else {
            this.J = j6c.P8;
            joVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new bkc(this, b));
            this.Q.addListener(new ckb(this, (byte) 17));
            y40.p(2.0f, this.Q);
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
        int M = cm.M(38.0f);
        TextView textView = this.w;
        xm6 xm6Var = new xm6(M, textView);
        xm6Var.e = 0.75f;
        spannableStringBuilder.setSpan(xm6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        xf0 xf0Var = this.n;
        xf0Var.c();
        xf0Var.setAnimatedEmojiDrawable(null);
        um6 um6Var = this.U;
        if (um6Var == null) {
            f6c f6cVar = this.b;
            um6 um6Var2 = new um6(f6cVar);
            this.U = um6Var2;
            um6Var2.k(38.0f);
            this.U.setCallback(xf0Var);
            int u0 = j6c.u0(j6c.t6, f6cVar);
            this.U.h(j6c.p1(0.15f, u0), j6c.p1(0.5f, u0), j6c.p1(0.6f, u0), j6c.p1(0.15f, u0));
            um6Var = this.U;
            um6Var.n = false;
        }
        xf0Var.setImageDrawable(um6Var);
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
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
        long n = gl3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.R;
        this.R = n;
        String k = gl3.k(ztc.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        xf0 xf0Var = this.n;
        ld0 ld0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(n));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-n));
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
        }
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        int i = j6c.t6;
        f6c f6cVar = this.b;
        int f = lq2.f(this.S ? 1.0f : this.b0, j6c.u0(i, f6cVar), j6c.u0(j6c.xi, f6cVar));
        this.V = true;
        this.a0 = f;
        boolean z = this.T;
        this.W = z;
        xf0 xf0Var = this.n;
        if (z) {
            xf0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            xf0Var.setColorFilter(null);
        }
        xf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        xf0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.b0) * (-cm.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.b0 <= 0.0f ? 8 : 0);
        int i = j6c.t6;
        f6c f6cVar = this.b;
        this.w.setTextColor(lq2.f(this.S ? 1.0f : this.b0, j6c.u0(i, f6cVar), j6c.u0(j6c.xi, f6cVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(64.0f), TLObject.FLAG_30), i2);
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
        ofFloat.addUpdateListener(new bkc(this, (byte) 0));
        this.d0.addListener(new tsa((byte) 10, this, z));
        this.d0.setInterpolator(i83.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override // c6c
    public final void updateColors() {
        try {
            TextView textView = this.w;
            f6c f6cVar = this.b;
            if (textView != null) {
                textView.setTextColor(lq2.f(this.S ? 1.0f : this.b0, j6c.u0(j6c.t6, f6cVar), j6c.u0(j6c.xi, f6cVar)));
            }
            xf0 xf0Var = this.n;
            if (xf0Var != null) {
                int f = lq2.f(this.S ? 1.0f : this.b0, j6c.u0(j6c.t6, f6cVar), j6c.u0(j6c.xi, f6cVar));
                if (!this.V || f != this.a0 || this.T != this.W) {
                    g();
                }
            }
            wjc wjcVar = this.r;
            if (wjcVar != null) {
                wjcVar.b.setColor(j6c.u0(j6c.xi, f6cVar));
                if (xf0Var != null) {
                    xf0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u0 = j6c.u0(j6c.t6, f6cVar);
                this.U.h(j6c.p1(0.15f, u0), j6c.p1(0.5f, u0), j6c.p1(0.6f, u0), j6c.p1(0.15f, u0));
                this.U.n = false;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
