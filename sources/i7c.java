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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class i7c extends FrameLayout implements ptb {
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
    public ve6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final stb b;
    public gia c;
    public final f7 d;
    public final FrameLayout.LayoutParams e;
    public final tn f;
    public final a91 h;
    public final af0 n;
    public b7c r;
    public final oc0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public i7c(int i, stb stbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = xtb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = stbVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, tye.d(-1, -1.0f, es7.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        e5f.a(f7Var);
        tn tnVar = new tn(false, false, false);
        this.f = tnVar;
        tnVar.w(ol.M(11.0f));
        tnVar.x(ol.o());
        tnVar.u(xtb.v0(xtb.W8, stbVar));
        tnVar.N = ol.q.x;
        tnVar.b = 17;
        a91 a91Var = new a91(this, context, stbVar);
        this.h = a91Var;
        a91Var.setWillNotDraw(false);
        a91Var.setPadding(0, ol.M(4.0f), 0, 0);
        f7Var.addView(a91Var, tye.r(-1, -2, 17));
        af0 af0Var = new af0(context);
        this.n = af0Var;
        FrameLayout.LayoutParams e = tye.e(34, 34, 17);
        this.e = e;
        a91Var.addView(af0Var, e);
        this.s = new oc0((stb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int v0 = xtb.v0(xtb.z6, stbVar);
        int i2 = xtb.Fi;
        textView.setTextColor(lo2.f(this.V, v0, xtb.v0(i2, stbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(ol.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, tye.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, ol.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = xtb.b0(ol.M(2.33f), xtb.v0(i2, stbVar));
        rub M = vub.M(i2);
        imageView.setBackground(b0);
        vub.j(imageView, b0, M, null, stbVar);
        addView(imageView, tye.d(6, -1.0f, es7.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-ol.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.n.setRoundRadius(ol.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, ol.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? ol.M(28.0f) : ol.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? ol.M(28.0f) : ol.M(30.0f);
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
        af0 af0Var = this.n;
        if (i == 1) {
            this.Q = true;
            af0Var.b();
            af0Var.setAnimatedEmojiDrawable(null);
            af0Var.setImageResource(R.drawable.msg_filled_general);
            af0Var.setScaleX(0.66f);
            af0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            af0Var.b();
            af0Var.setAnimatedEmojiDrawable(dm.m(ygc.t0, tL_forumTopic.icon_emoji_id, null, 3));
            af0Var.setScaleX(1.0f);
            af0Var.setScaleY(1.0f);
        } else {
            af0Var.setAnimatedEmojiDrawable(null);
            af0Var.setImageDrawable(kr4.f(tL_forumTopic));
            af0Var.setScaleX(1.0f);
            af0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, zg7.s1(this.a).p2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.F != z3) {
            this.F = z3;
        }
        h();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = pf6.M0(2131747994, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        af0 af0Var = this.n;
        af0Var.b();
        af0Var.setAnimatedEmojiDrawable(null);
        af0Var.setImageResource(R.drawable.emoji_tabs_new3);
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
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
        String M0 = pf6.M0(z ? 2131753049 : 2131754273, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        af0 af0Var = this.n;
        af0Var.b();
        af0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            b7c b7cVar = new b7c(getContext());
            b7cVar.b.setColor(xtb.v0(xtb.Fi, this.b));
            af0Var.setImageDrawable(b7cVar);
            this.r = b7cVar;
        } else {
            af0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        tn tnVar = this.f;
        byte b = 1;
        if (z3) {
            this.G = xtb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                mo2 mo2Var = new mo2(R.drawable.mini_like_filled, 0);
                mo2Var.I = 0.8f;
                mo2Var.J = 0.8f;
                mo2Var.H = 0.5f;
                mo2Var.r = -ol.M(3.0f);
                mo2Var.s = 0.0f;
                spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            tnVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.G = z ? xtb.V8 : xtb.U8;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                mo2 mo2Var2 = new mo2(R.drawable.mini_mention_filled_16, 0);
                mo2Var2.I = 0.8f;
                mo2Var2.J = 0.8f;
                mo2Var2.H = 0.5f;
                mo2Var2.r = -ol.M(3.0f);
                mo2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(mo2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            tnVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.G = z ? xtb.V8 : xtb.U8;
            tnVar.t(pf6.E(i, ','), z4, true);
        } else {
            this.G = xtb.V8;
            tnVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new g7c(this, b));
            this.N.addListener(new kfb(this, (byte) 9));
            z00.o(2.0f, this.N);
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
        int M = ol.M(38.0f);
        TextView textView = this.w;
        ye6 ye6Var = new ye6(M, textView);
        ye6Var.e = 0.75f;
        spannableStringBuilder.setSpan(ye6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        af0 af0Var = this.n;
        af0Var.b();
        af0Var.setAnimatedEmojiDrawable(null);
        ve6 ve6Var = this.R;
        if (ve6Var == null) {
            stb stbVar = this.b;
            ve6 ve6Var2 = new ve6(stbVar);
            this.R = ve6Var2;
            ve6Var2.j(38.0f);
            this.R.setCallback(af0Var);
            int v0 = xtb.v0(xtb.z6, stbVar);
            this.R.g(xtb.p1(0.15f, v0), xtb.p1(0.5f, v0), xtb.p1(0.6f, v0), xtb.p1(0.15f, v0));
            ve6Var = this.R;
            ve6Var.n = false;
        }
        af0Var.setImageDrawable(ve6Var);
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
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
        long n = uh3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.O;
        this.O = n;
        String k = uh3.k(ygc.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        af0 af0Var = this.n;
        oc0 oc0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(n));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-n));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.F) {
            this.F = false;
        }
    }

    public final void g() {
        int i = xtb.z6;
        stb stbVar = this.b;
        int f = lo2.f(this.P ? 1.0f : this.V, xtb.v0(i, stbVar), xtb.v0(xtb.Fi, stbVar));
        this.S = true;
        this.U = f;
        boolean z = this.Q;
        this.T = z;
        af0 af0Var = this.n;
        if (z) {
            af0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            af0Var.setColorFilter(null);
        }
        af0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        af0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.V) * (-ol.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.V <= 0.0f ? 8 : 0);
        int i = xtb.z6;
        stb stbVar = this.b;
        this.w.setTextColor(lo2.f(this.P ? 1.0f : this.V, xtb.v0(i, stbVar), xtb.v0(xtb.Fi, stbVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(64.0f), TLObject.FLAG_30), i2);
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
        ofFloat.addUpdateListener(new g7c(this, (byte) 0));
        this.a0.addListener(new t6a((byte) 11, this, z));
        this.a0.setInterpolator(j63.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override // ptb
    public final void updateColors() {
        try {
            TextView textView = this.w;
            stb stbVar = this.b;
            if (textView != null) {
                textView.setTextColor(lo2.f(this.P ? 1.0f : this.V, xtb.v0(xtb.z6, stbVar), xtb.v0(xtb.Fi, stbVar)));
            }
            af0 af0Var = this.n;
            if (af0Var != null) {
                int f = lo2.f(this.P ? 1.0f : this.V, xtb.v0(xtb.z6, stbVar), xtb.v0(xtb.Fi, stbVar));
                if (!this.S || f != this.U || this.Q != this.T) {
                    g();
                }
            }
            b7c b7cVar = this.r;
            if (b7cVar != null) {
                b7cVar.b.setColor(xtb.v0(xtb.Fi, stbVar));
                if (af0Var != null) {
                    af0Var.invalidate();
                }
            }
            if (this.R != null) {
                int v0 = xtb.v0(xtb.z6, stbVar);
                this.R.g(xtb.p1(0.15f, v0), xtb.p1(0.5f, v0), xtb.p1(0.6f, v0), xtb.p1(0.15f, v0));
                this.R.n = false;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
