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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hmc extends FrameLayout implements e8c {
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
    public do6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final h8c b;
    public float b0;
    public rva c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final jp f;
    public final fb1 h;
    public final yg0 n;
    public amc r;
    public final le0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public hmc(int i, h8c h8cVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = l8c.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = h8cVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, mgf.d(-1, -1.0f, j38.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        anf.a(h7Var);
        jp jpVar = new jp(false, false, false);
        this.f = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.x(cn.o());
        jpVar.u(l8c.u0(l8c.Q8, h8cVar));
        jpVar.N = cn.q.x;
        jpVar.b = 17;
        fb1 fb1Var = new fb1(this, context, h8cVar);
        this.h = fb1Var;
        fb1Var.setWillNotDraw(false);
        fb1Var.setPadding(0, cn.M(4.0f), 0, 0);
        h7Var.addView(fb1Var, mgf.r(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        this.n = yg0Var;
        FrameLayout.LayoutParams e = mgf.e(34, 34, 17);
        this.e = e;
        fb1Var.addView(yg0Var, e);
        this.s = new le0((h8c) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = l8c.u0(l8c.t6, h8cVar);
        int i2 = l8c.xi;
        textView.setTextColor(or2.f(this.b0, u0, l8c.u0(i2, h8cVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, mgf.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, cn.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = l8c.Z(cn.M(2.33f), l8c.u0(i2, h8cVar));
        j9c M = n9c.M(i2);
        imageView.setBackground(Z);
        n9c.j(imageView, Z, M, null, h8cVar);
        addView(imageView, mgf.d(6, -1.0f, j38.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-cn.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.n.setRoundRadius(cn.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, cn.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? cn.M(28.0f) : cn.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? cn.M(28.0f) : cn.M(30.0f);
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
        yg0 yg0Var = this.n;
        if (i == 1) {
            this.T = true;
            yg0Var.c();
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageResource(R.drawable.msg_filled_general);
            yg0Var.setScaleX(0.66f);
            yg0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            yg0Var.c();
            yg0Var.setAnimatedEmojiDrawable(rn.m(hwc.w0, tL_forumTopic.icon_emoji_id, null, 3));
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        } else {
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageDrawable(px4.e(tL_forumTopic));
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, pq7.v1(this.a).s2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.I != z3) {
            this.I = z3;
        }
        h();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = xo6.M0(2131747882, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        yg0Var.setImageResource(R.drawable.emoji_tabs_new3);
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        String M0 = xo6.M0(z ? 2131753019 : 2131754241, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            amc amcVar = new amc(getContext());
            amcVar.b.setColor(l8c.u0(l8c.xi, this.b));
            yg0Var.setImageDrawable(amcVar);
            this.r = amcVar;
        } else {
            yg0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        jp jpVar = this.f;
        byte b = 1;
        if (z3) {
            this.J = l8c.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                pr2 pr2Var = new pr2(R.drawable.mini_like_filled, 0);
                pr2Var.L = 0.8f;
                pr2Var.M = 0.8f;
                pr2Var.K = 0.5f;
                pr2Var.r = -cn.M(3.0f);
                pr2Var.s = 0.0f;
                spannableStringBuilder.setSpan(pr2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            jpVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.J = z ? l8c.P8 : l8c.O8;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                pr2 pr2Var2 = new pr2(R.drawable.mini_mention_filled_16, 0);
                pr2Var2.L = 0.8f;
                pr2Var2.M = 0.8f;
                pr2Var2.K = 0.5f;
                pr2Var2.r = -cn.M(3.0f);
                pr2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(pr2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            jpVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.J = z ? l8c.P8 : l8c.O8;
            jpVar.t(xo6.E(i, ','), z4, true);
        } else {
            this.J = l8c.P8;
            jpVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new fmc(this, b));
            this.Q.addListener(new qib(this, (byte) 19));
            y50.p(2.0f, this.Q);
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
        int M = cn.M(38.0f);
        TextView textView = this.w;
        go6 go6Var = new go6(M, textView);
        go6Var.e = 0.75f;
        spannableStringBuilder.setSpan(go6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        do6 do6Var = this.U;
        if (do6Var == null) {
            h8c h8cVar = this.b;
            do6 do6Var2 = new do6(h8cVar);
            this.U = do6Var2;
            do6Var2.k(38.0f);
            this.U.setCallback(yg0Var);
            int u0 = l8c.u0(l8c.t6, h8cVar);
            this.U.h(l8c.q1(0.15f, u0), l8c.q1(0.5f, u0), l8c.q1(0.6f, u0), l8c.q1(0.15f, u0));
            do6Var = this.U;
            do6Var.n = false;
        }
        yg0Var.setImageDrawable(do6Var);
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        long n = km3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.R;
        this.R = n;
        String k = km3.k(hwc.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        le0 le0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(n));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-n));
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
        }
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        int i = l8c.t6;
        h8c h8cVar = this.b;
        int f = or2.f(this.S ? 1.0f : this.b0, l8c.u0(i, h8cVar), l8c.u0(l8c.xi, h8cVar));
        this.V = true;
        this.a0 = f;
        boolean z = this.T;
        this.W = z;
        yg0 yg0Var = this.n;
        if (z) {
            yg0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            yg0Var.setColorFilter(null);
        }
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        yg0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.b0) * (-cn.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.b0 <= 0.0f ? 8 : 0);
        int i = l8c.t6;
        h8c h8cVar = this.b;
        this.w.setTextColor(or2.f(this.S ? 1.0f : this.b0, l8c.u0(i, h8cVar), l8c.u0(l8c.xi, h8cVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), TLObject.FLAG_30), i2);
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
        ofFloat.addUpdateListener(new fmc(this, (byte) 0));
        this.d0.addListener(new kua((byte) 10, this, z));
        this.d0.setInterpolator(m93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override // e8c
    public final void updateColors() {
        try {
            TextView textView = this.w;
            h8c h8cVar = this.b;
            if (textView != null) {
                textView.setTextColor(or2.f(this.S ? 1.0f : this.b0, l8c.u0(l8c.t6, h8cVar), l8c.u0(l8c.xi, h8cVar)));
            }
            yg0 yg0Var = this.n;
            if (yg0Var != null) {
                int f = or2.f(this.S ? 1.0f : this.b0, l8c.u0(l8c.t6, h8cVar), l8c.u0(l8c.xi, h8cVar));
                if (!this.V || f != this.a0 || this.T != this.W) {
                    g();
                }
            }
            amc amcVar = this.r;
            if (amcVar != null) {
                amcVar.b.setColor(l8c.u0(l8c.xi, h8cVar));
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u0 = l8c.u0(l8c.t6, h8cVar);
                this.U.h(l8c.q1(0.15f, u0), l8c.q1(0.5f, u0), l8c.q1(0.6f, u0), l8c.q1(0.15f, u0));
                this.U.n = false;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
