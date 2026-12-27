// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g75 extends d01 {
    public boolean A1;
    public final e75 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public f75 E1;
    public boolean F1;
    public final jeb k1;
    public final g2f l1;
    public final gb5 m1;
    public final go0 n1;
    public final era o1;
    public final wd2 p1;
    public final eaf q1;
    public final c75 r1;
    public final FrameLayout s1;
    public final wk2 t1;
    public final TextView u1;
    public final ip v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public g75(Context context, krd krdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((krd) null, context, true, true);
        rx1 rx1Var;
        this.l1 = new g2f();
        this.o1 = new era();
        final byte b = 0;
        eaf eafVar = new eaf(new y65(this, b));
        this.q1 = eafVar;
        this.A1 = true;
        an.T(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = kq7.w1(this.a).r4.V1.f();
        a75 a75Var = new a75(this, krdVar);
        gb5 gb5Var = new gb5();
        this.m1 = gb5Var;
        go0 go0Var = new go0(gb5Var, gb5Var, gb5Var);
        this.n1 = go0Var;
        b75 b75Var = new b75(this, context, krdVar);
        this.b = b75Var;
        int i = this.v0;
        b75Var.setPadding(i, 0, i, 0);
        ipe ipeVar = new ipe(this.b);
        ViewGroup viewGroup = this.b;
        go0Var.h = ipeVar;
        go0Var.i = viewGroup;
        u8f u8fVar = new u8f(this.c);
        ViewGroup viewGroup2 = this.b;
        eafVar.H = u8fVar;
        eafVar.I = viewGroup2;
        u8fVar.d.add(eafVar);
        Drawable d = n39.d(null, this.a, j, ord.I.o());
        this.x1 = d;
        b75Var.O(d);
        jeb jebVar = new jeb(this.a, krdVar, context);
        this.k1 = jebVar;
        jebVar.a(tL_starGiftUnique, mfe.h(this.a).e(), null, qo6.M0(2131749593, null), false);
        jebVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        jebVar.setLayoutBackground(ord.f0(an.M(18.0f), jebVar, this.b, a75Var));
        b75Var.addView(jebVar, tzg.e(-2, -2, 48));
        wd2 wd2Var = new wd2(context);
        this.p1 = wd2Var;
        wd2Var.setClipChildren(false);
        wd2Var.setWindowInsetsProvider(eafVar);
        wd2Var.setInputIslandBubbleDrawable(go0Var.c(wd2Var, r1g.b(krdVar), false));
        wd2Var.setUnderKeyboardBackgroundDrawable(go0Var.c(wd2Var, r1g.b(krdVar), false));
        FrameLayout inputIslandBubbleContainer = wd2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = wd2Var.getInAppKeyboardBubbleContainer();
        c75 c75Var = new c75(this, an.v0(), b75Var);
        this.r1 = c75Var;
        c75Var.setInAppInsetsController(eafVar);
        c75Var.setOverrideHint(qo6.M0(2131749598, null));
        c75Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        c75Var.a3 = !an.E && ((rx1Var = c75Var.H3) == null || !rx1Var.isInBubbleMode());
        c75Var.M1(false, false, false);
        c75Var.X1(true, false);
        c75Var.r2.setPadding(0, an.M(1.0f), an.M(20.0f), 0);
        c75Var.getSendButton().setAlpha(0.0f);
        c75Var.getEditField().setMaxLines(3);
        c75Var.setCustomWindowView(this.c);
        c75Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(c75Var, tzg.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(wd2Var.getFadeView(), tzg.c(-1.0f, -1));
        this.b.addView(wd2Var, tzg.c(-1.0f, -1));
        c75Var.setDelegate(new d75(this, tL_starGiftUnique));
        p02 p02Var = c75Var.I0;
        wy1 wy1Var = new wy1(b);
        InputFilter[] filters = p02Var.getFilters();
        if (filters == null) {
            p02Var.setFilters(new InputFilter[]{wy1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = wy1Var;
            p02Var.setFilters(inputFilterArr);
        }
        ip ipVar = new ip(context, false, false, false);
        this.v1 = ipVar;
        ipVar.setAllowCancel(true);
        ipVar.setScaleProperty(0.6f);
        ipVar.setVisibility(8);
        ipVar.setTextSize(an.M(15.0f));
        qsd.U(ipVar, ord.s6, krdVar);
        ipVar.setTypeface(an.o());
        ipVar.setGravity(17);
        this.b.addView(ipVar, tzg.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        e75 e75Var = new e75(R.drawable.send_plane_24, krdVar, context, false);
        this.B1 = e75Var;
        int M = an.M(38.0f);
        int M2 = an.M(38.0f);
        e75Var.O = M;
        e75Var.P = M2;
        float M3 = an.M(6.0f);
        float M4 = an.M(8.0f);
        e75Var.S = M3;
        e75Var.T = M4;
        e75Var.w0 = true;
        this.b.addView(e75Var, tzg.e(e38.u1, 54, 85));
        e75Var.setScrimViewBackgroundColor(ord.u0(ord.X5, this.K0));
        e75Var.setOnClickListener(new View.OnClickListener(this) { // from class: z65
            public final /* synthetic */ g75 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                g75 g75Var = this.b;
                switch (b2) {
                    case 0:
                        if (g75Var.y1 - g75Var.z1 >= 0) {
                            f75 f75Var = g75Var.E1;
                            if (f75Var != null) {
                                f75Var.a(g75Var.r1.getTextWithEntities(), g75Var.A1);
                                break;
                            }
                        } else {
                            an.E3(g75Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = g75Var.A1;
                        g75Var.A1 = !z;
                        g75Var.t1.a(z, true);
                        break;
                    default:
                        g75Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = ord.Tc;
        kl4.w(textView, i2, krdVar, 1, 14.0f);
        textView.setText(qo6.M0(2131749594, null));
        textView.setGravity(17);
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        final byte b2 = 2;
        textView.setBackground(ord.f0(an.M(23.0f) / 2, textView, this.b, a75Var));
        this.b.addView(textView, tzg.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        qsd.X(textView2, i2, krdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(qo6.M0(2131749595, null));
        frameLayout.addView(textView2, tzg.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        wk2 wk2Var = new wk2(18, krdVar, context);
        this.t1 = wk2Var;
        wk2Var.getCheckBoxBase().j(true);
        wk2Var.getCheckBoxBase().e = 0.9f;
        wk2Var.b(i2, i2, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(!this.A1, false);
        jebVar.getLayout().V = new y65(this, (byte) 1);
        jebVar.getLayout().U = new y65(this, b2);
        wk2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(wk2Var, tzg.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(ord.f0(an.M(16.0f), frameLayout, this.b, a75Var));
        final byte b3 = 1;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: z65
            public final /* synthetic */ g75 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                g75 g75Var = this.b;
                switch (b22) {
                    case 0:
                        if (g75Var.y1 - g75Var.z1 >= 0) {
                            f75 f75Var = g75Var.E1;
                            if (f75Var != null) {
                                f75Var.a(g75Var.r1.getTextWithEntities(), g75Var.A1);
                                break;
                            }
                        } else {
                            an.E3(g75Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = g75Var.A1;
                        g75Var.A1 = !z;
                        g75Var.t1.a(z, true);
                        break;
                    default:
                        g75Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, tzg.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        gca f0 = ord.f0(an.M(16.0f), imageView, this.b, a75Var);
        int M5 = an.M(32.0f);
        int M6 = an.M(32.0f);
        Matrix matrix = rn0.a;
        imageView.setBackground(new qn0(M5, M6, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z65
            public final /* synthetic */ g75 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                g75 g75Var = this.b;
                switch (b22) {
                    case 0:
                        if (g75Var.y1 - g75Var.z1 >= 0) {
                            f75 f75Var = g75Var.E1;
                            if (f75Var != null) {
                                f75Var.a(g75Var.r1.getTextWithEntities(), g75Var.A1);
                                break;
                            }
                        } else {
                            an.E3(g75Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = g75Var.A1;
                        g75Var.A1 = !z;
                        g75Var.t1.a(z, true);
                        break;
                    default:
                        g75Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, tzg.e(56, 56, 53));
        m6h.b(frameLayout, 0.05f, 1.2f);
        m6h.a(imageView);
        ViewGroup viewGroup3 = this.b;
        t55 t55Var = new t55((Object) this, (byte) 1);
        WeakHashMap weakHashMap = sne.a;
        kne.i(viewGroup3, t55Var);
    }

    public final void A0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        this.r1.m1();
    }

    @Override // d01
    public final void j0() {
        o0(false);
        i00 i00Var = new i00(this, (byte) 12);
        uz0 uz0Var = this.c;
        q51.a(uz0Var, i00Var);
        ps5 ps5Var = ps5.s;
        if (ps5Var.c()) {
            ps5Var.b();
            TLObject f2 = kq7.w1(this.a).f2(this.D1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.C1.title);
            sb.append(" #");
            new x51(uz0Var, this.K0).V(Arrays.asList(f2), qo6.M0(2131749597, null), an.X2(qo6.a0(null, null, 2131749599, dm3.t(f2), qz6.l(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            e75 e75Var = this.B1;
            if (e75Var != null) {
                e75Var.setScrimViewBackgroundColor(ord.u0(ord.X5, this.K0));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        c75 c75Var = this.r1;
        if (c75Var == null || !c75Var.Z0()) {
            super.onBackPressed();
        } else {
            c75Var.Q0(true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0() {
        eaf eafVar = this.q1;
        int i = eafVar.f(647).b;
        float M = an.M(36.0f) + i;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + eafVar.d() + an.M(9.0f);
        int height = this.b.getHeight();
        jeb jebVar = this.k1;
        FrameLayout frameLayout = this.s1;
        jebVar.setTranslationY(Math.min(((M - (an.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - jebVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - an.M(14.0f)) - frameLayout.getHeight()) - an.M(10.0f)) - jebVar.getHeight()));
        jebVar.invalidate();
        float y = jebVar.getY() - an.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + an.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }
}
