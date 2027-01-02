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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b8f extends FrameLayout implements xue {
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
    public ec6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ave b;
    public float b0;
    public vba c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final wo f;
    public final a10 h;
    public final vf0 n;
    public u7f r;
    public final md0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public b8f(int i, ave aveVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = eve.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = aveVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, f2i.d(-1, -1.0f, jq7.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        bai.a(h7Var);
        wo woVar = new wo(false, false, false);
        this.f = woVar;
        woVar.w(pm.M(11.0f));
        woVar.x(pm.o());
        woVar.u(eve.u0(eve.Q8, aveVar));
        woVar.N = pm.q.x;
        woVar.b = 17;
        a10 a10Var = new a10(this, context, aveVar);
        this.h = a10Var;
        a10Var.setWillNotDraw(false);
        a10Var.setPadding(0, pm.M(4.0f), 0, 0);
        h7Var.addView(a10Var, f2i.r(-1, -2, 17));
        vf0 vf0Var = new vf0(context);
        this.n = vf0Var;
        FrameLayout.LayoutParams e = f2i.e(34, 34, 17);
        this.e = e;
        a10Var.addView(vf0Var, e);
        this.s = new md0((ave) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = eve.u0(eve.t6, aveVar);
        int i2 = eve.xi;
        textView.setTextColor(im2.f(this.b0, u0, eve.u0(i2, aveVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, f2i.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, pm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = eve.Z(pm.M(2.33f), eve.u0(i2, aveVar));
        bwe M = fwe.M(i2);
        imageView.setBackground(Z);
        fwe.j(imageView, Z, M, null, aveVar);
        addView(imageView, f2i.d(6, -1.0f, jq7.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-pm.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.n.setRoundRadius(pm.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, pm.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? pm.M(28.0f) : pm.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? pm.M(28.0f) : pm.M(30.0f);
    }

    public final void a(long j, xvb xvbVar, boolean z) {
        setLayout(false);
        long j2 = this.R;
        long j3 = xvbVar.id;
        boolean z2 = j2 == j3;
        this.T = false;
        this.R = j3;
        this.S = false;
        String str = xvbVar.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = xvbVar.id;
        vf0 vf0Var = this.n;
        if (i == 1) {
            this.T = true;
            vf0Var.c();
            vf0Var.setAnimatedEmojiDrawable(null);
            vf0Var.setImageResource(R.drawable.msg_filled_general);
            vf0Var.setScaleX(0.66f);
            vf0Var.setScaleY(0.66f);
        } else if (xvbVar.icon_emoji_id != 0) {
            vf0Var.c();
            vf0Var.setAnimatedEmojiDrawable(en.m(yhf.w0, xvbVar.icon_emoji_id, null, 3));
            vf0Var.setScaleX(1.0f);
            vf0Var.setScaleY(1.0f);
        } else {
            vf0Var.setAnimatedEmojiDrawable(null);
            vf0Var.setImageDrawable(dp4.e(xvbVar));
            vf0Var.setScaleX(1.0f);
            vf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(xvbVar.unread_count, rd7.w1(this.a).t2(j, xvbVar.id, null), xvbVar.unread_mentions_count > 0, xvbVar.unread_reactions_count > 0, z2);
        boolean z3 = xvbVar.pinned;
        if (this.I != z3) {
            this.I = z3;
        }
        h();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = md6.M0(2131747852, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        vf0 vf0Var = this.n;
        vf0Var.c();
        vf0Var.setAnimatedEmojiDrawable(null);
        vf0Var.setImageResource(R.drawable.emoji_tabs_new3);
        vf0Var.setScaleX(1.0f);
        vf0Var.setScaleY(1.0f);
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
        String M0 = md6.M0(z ? 2131753019 : 2131754241, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        vf0 vf0Var = this.n;
        vf0Var.c();
        vf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            u7f u7fVar = new u7f(getContext());
            u7fVar.b.setColor(eve.u0(eve.xi, this.b));
            vf0Var.setImageDrawable(u7fVar);
            this.r = u7fVar;
        } else {
            vf0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        vf0Var.setScaleX(1.0f);
        vf0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        wo woVar = this.f;
        byte b = 1;
        if (z3) {
            this.J = eve.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                jm2 jm2Var = new jm2(R.drawable.mini_like_filled, 0);
                jm2Var.L = 0.8f;
                jm2Var.M = 0.8f;
                jm2Var.K = 0.5f;
                jm2Var.r = -pm.M(3.0f);
                jm2Var.s = 0.0f;
                spannableStringBuilder.setSpan(jm2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            woVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.J = z ? eve.P8 : eve.O8;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                jm2 jm2Var2 = new jm2(R.drawable.mini_mention_filled_16, 0);
                jm2Var2.L = 0.8f;
                jm2Var2.M = 0.8f;
                jm2Var2.K = 0.5f;
                jm2Var2.r = -pm.M(3.0f);
                jm2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(jm2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            woVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.J = z ? eve.P8 : eve.O8;
            woVar.t(md6.E(i, ','), z4, true);
        } else {
            this.J = eve.P8;
            woVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new z7f(this, b));
            this.Q.addListener(new qna(this, (byte) 21));
            b50.p(2.0f, this.Q);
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
        int M = pm.M(38.0f);
        TextView textView = this.w;
        hc6 hc6Var = new hc6(M, textView);
        hc6Var.e = 0.75f;
        spannableStringBuilder.setSpan(hc6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        vf0 vf0Var = this.n;
        vf0Var.c();
        vf0Var.setAnimatedEmojiDrawable(null);
        ec6 ec6Var = this.U;
        if (ec6Var == null) {
            ave aveVar = this.b;
            ec6 ec6Var2 = new ec6(aveVar);
            this.U = ec6Var2;
            ec6Var2.j(38.0f);
            this.U.setCallback(vf0Var);
            int u0 = eve.u0(eve.t6, aveVar);
            this.U.g(eve.q1(0.15f, u0), eve.q1(0.5f, u0), eve.q1(0.6f, u0), eve.q1(0.15f, u0));
            ec6Var = this.U;
            ec6Var.n = false;
        }
        vf0Var.setImageDrawable(ec6Var);
        vf0Var.setScaleX(1.0f);
        vf0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
        h();
    }

    public final void f(xvb xvbVar, boolean z) {
        setLayout(true);
        this.S = false;
        this.T = false;
        long n = pth.n(xvbVar.from_id);
        boolean z2 = n == this.R;
        this.R = n;
        String k = pth.k(yhf.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        vf0 vf0Var = this.n;
        md0 md0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(n));
            md0Var.p(b2);
            vf0Var.h(b2, md0Var);
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-n));
            md0Var.o(O0);
            vf0Var.h(O0, md0Var);
        }
        vf0Var.setScaleX(1.0f);
        vf0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(xvbVar.unread_count, false, false, xvbVar.unread_reactions_count > 0, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        int i = eve.t6;
        ave aveVar = this.b;
        int f = im2.f(this.S ? 1.0f : this.b0, eve.u0(i, aveVar), eve.u0(eve.xi, aveVar));
        this.V = true;
        this.a0 = f;
        boolean z = this.T;
        this.W = z;
        vf0 vf0Var = this.n;
        if (z) {
            vf0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            vf0Var.setColorFilter(null);
        }
        vf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        vf0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.b0) * (-pm.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.b0 <= 0.0f ? 8 : 0);
        int i = eve.t6;
        ave aveVar = this.b;
        this.w.setTextColor(im2.f(this.S ? 1.0f : this.b0, eve.u0(i, aveVar), eve.u0(eve.xi, aveVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(64.0f), TLObject.FLAG_30), i2);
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
        ofFloat.addUpdateListener(new z7f(this, (byte) 0));
        this.d0.addListener(new qfa(this, z, (byte) 9));
        this.d0.setInterpolator(q33.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override // xue
    public final void updateColors() {
        try {
            TextView textView = this.w;
            ave aveVar = this.b;
            if (textView != null) {
                textView.setTextColor(im2.f(this.S ? 1.0f : this.b0, eve.u0(eve.t6, aveVar), eve.u0(eve.xi, aveVar)));
            }
            vf0 vf0Var = this.n;
            if (vf0Var != null) {
                int f = im2.f(this.S ? 1.0f : this.b0, eve.u0(eve.t6, aveVar), eve.u0(eve.xi, aveVar));
                if (!this.V || f != this.a0 || this.T != this.W) {
                    g();
                }
            }
            u7f u7fVar = this.r;
            if (u7fVar != null) {
                u7fVar.b.setColor(eve.u0(eve.xi, aveVar));
                if (vf0Var != null) {
                    vf0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u0 = eve.u0(eve.t6, aveVar);
                this.U.g(eve.q1(0.15f, u0), eve.q1(0.5f, u0), eve.q1(0.6f, u0), eve.q1(0.15f, u0));
                this.U.n = false;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
