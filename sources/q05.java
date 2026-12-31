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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q05 extends sy0 {
    public boolean A1;
    public final o05 B1;
    public final nxc C1;
    public final long D1;
    public p05 E1;
    public boolean F1;
    public final cya k1;
    public final f4g l1;
    public final l45 m1;
    public final en0 n1;
    public final oca o1;
    public final ma2 p1;
    public final ybg q1;
    public final m05 r1;
    public final FrameLayout s1;
    public final xg2 t1;
    public final TextView u1;
    public final xo v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public q05(Context context, wue wueVar, nxc nxcVar, long j) {
        super((wue) null, context, true, true);
        wu1 wu1Var;
        this.l1 = new f4g();
        this.o1 = new oca();
        final byte b = 0;
        ybg ybgVar = new ybg(new i05(this, b));
        this.q1 = ybgVar;
        this.A1 = true;
        pm.T(getWindow());
        this.C1 = nxcVar;
        this.D1 = j;
        this.y1 = gg7.w1(this.a).r4.W1.f();
        k05 k05Var = new k05(this, wueVar);
        l45 l45Var = new l45();
        this.m1 = l45Var;
        en0 en0Var = new en0(l45Var, l45Var, l45Var);
        this.n1 = en0Var;
        l05 l05Var = new l05(this, context, wueVar, b);
        this.b = l05Var;
        int i = this.v0;
        l05Var.setPadding(i, 0, i, 0);
        xrf xrfVar = new xrf(this.b);
        ViewGroup viewGroup = this.b;
        en0Var.h = xrfVar;
        en0Var.i = viewGroup;
        oag oagVar = new oag(this.c);
        ViewGroup viewGroup2 = this.b;
        ybgVar.H = oagVar;
        ybgVar.I = viewGroup2;
        oagVar.d.add(ybgVar);
        Drawable d = ur8.d(null, this.a, j, ave.I.o());
        this.x1 = d;
        l05Var.O(d);
        cya cyaVar = new cya(this.a, wueVar, context);
        this.k1 = cyaVar;
        cyaVar.a(nxcVar, zhf.h(this.a).e(), null, rf6.M0(2131749593, null), false);
        cyaVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        cyaVar.setLayoutBackground(ave.f0(pm.M(18.0f), cyaVar, this.b, k05Var));
        l05Var.addView(cyaVar, g2i.e(-2, -2, 48));
        ma2 ma2Var = new ma2(context);
        this.p1 = ma2Var;
        ma2Var.setClipChildren(false);
        ma2Var.setWindowInsetsProvider(ybgVar);
        ma2Var.setInputIslandBubbleDrawable(en0Var.c(ma2Var, u3h.b(wueVar), false));
        ma2Var.setUnderKeyboardBackgroundDrawable(en0Var.c(ma2Var, u3h.b(wueVar), false));
        FrameLayout inputIslandBubbleContainer = ma2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ma2Var.getInAppKeyboardBubbleContainer();
        m05 m05Var = new m05(this, pm.v0(), l05Var);
        this.r1 = m05Var;
        m05Var.setInAppInsetsController(ybgVar);
        m05Var.setOverrideHint(rf6.M0(2131749598, null));
        m05Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        m05Var.a3 = !pm.E && ((wu1Var = m05Var.H3) == null || !wu1Var.isInBubbleMode());
        m05Var.N1(false, false, false);
        m05Var.Y1(true, false);
        m05Var.r2.setPadding(0, pm.M(1.0f), pm.M(20.0f), 0);
        m05Var.getSendButton().setAlpha(0.0f);
        m05Var.getEditField().setMaxLines(3);
        m05Var.setCustomWindowView(this.c);
        m05Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(m05Var, g2i.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ma2Var.getFadeView(), g2i.c(-1.0f, -1));
        this.b.addView(ma2Var, g2i.c(-1.0f, -1));
        m05Var.setDelegate(new n05(this, nxcVar));
        ux1 ux1Var = m05Var.I0;
        aw1 aw1Var = new aw1(b);
        InputFilter[] filters = ux1Var.getFilters();
        if (filters == null) {
            ux1Var.setFilters(new InputFilter[]{aw1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = aw1Var;
            ux1Var.setFilters(inputFilterArr);
        }
        xo xoVar = new xo(context, false, false, false);
        this.v1 = xoVar;
        xoVar.setAllowCancel(true);
        xoVar.setScaleProperty(0.6f);
        xoVar.setVisibility(8);
        xoVar.setTextSize(pm.M(15.0f));
        bwe.U(xoVar, ave.s6, wueVar);
        xoVar.setTypeface(pm.o());
        xoVar.setGravity(17);
        this.b.addView(xoVar, g2i.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        o05 o05Var = new o05(R.drawable.send_plane_24, wueVar, context, false);
        this.B1 = o05Var;
        int M = pm.M(38.0f);
        int M2 = pm.M(38.0f);
        o05Var.O = M;
        o05Var.P = M2;
        float M3 = pm.M(6.0f);
        float M4 = pm.M(8.0f);
        o05Var.S = M3;
        o05Var.T = M4;
        o05Var.w0 = true;
        this.b.addView(o05Var, g2i.e(ws7.u1, 54, 85));
        o05Var.setScrimViewBackgroundColor(ave.u0(ave.X5, this.K0));
        o05Var.setOnClickListener(new View.OnClickListener(this) { // from class: j05
            public final /* synthetic */ q05 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                q05 q05Var = this.b;
                switch (b2) {
                    case 0:
                        if (q05Var.y1 - q05Var.z1 >= 0) {
                            p05 p05Var = q05Var.E1;
                            if (p05Var != null) {
                                p05Var.b(q05Var.r1.getTextWithEntities(), q05Var.A1);
                                break;
                            }
                        } else {
                            pm.E3(q05Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = q05Var.A1;
                        q05Var.A1 = !z;
                        q05Var.t1.a(z, true);
                        break;
                    default:
                        q05Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = ave.Tc;
        of4.x(textView, i2, wueVar, 1, 14.0f);
        textView.setText(rf6.M0(2131749594, null));
        textView.setGravity(17);
        textView.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        final byte b2 = 2;
        textView.setBackground(ave.f0(pm.M(23.0f) / 2, textView, this.b, k05Var));
        this.b.addView(textView, g2i.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        bwe.X(textView2, i2, wueVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131749595, null));
        frameLayout.addView(textView2, g2i.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        xg2 xg2Var = new xg2(18, wueVar, context);
        this.t1 = xg2Var;
        xg2Var.getCheckBoxBase().j(true);
        xg2Var.getCheckBoxBase().e = 0.9f;
        xg2Var.b(i2, i2, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(!this.A1, false);
        cyaVar.getLayout().V = new i05(this, (byte) 1);
        cyaVar.getLayout().U = new i05(this, b2);
        xg2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(xg2Var, g2i.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(ave.f0(pm.M(16.0f), frameLayout, this.b, k05Var));
        final byte b3 = 1;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: j05
            public final /* synthetic */ q05 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                q05 q05Var = this.b;
                switch (b22) {
                    case 0:
                        if (q05Var.y1 - q05Var.z1 >= 0) {
                            p05 p05Var = q05Var.E1;
                            if (p05Var != null) {
                                p05Var.b(q05Var.r1.getTextWithEntities(), q05Var.A1);
                                break;
                            }
                        } else {
                            pm.E3(q05Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = q05Var.A1;
                        q05Var.A1 = !z;
                        q05Var.t1.a(z, true);
                        break;
                    default:
                        q05Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, g2i.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        ly9 f0 = ave.f0(pm.M(16.0f), imageView, this.b, k05Var);
        int M5 = pm.M(32.0f);
        int M6 = pm.M(32.0f);
        Matrix matrix = pm0.a;
        imageView.setBackground(new om0(M5, M6, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j05
            public final /* synthetic */ q05 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                q05 q05Var = this.b;
                switch (b22) {
                    case 0:
                        if (q05Var.y1 - q05Var.z1 >= 0) {
                            p05 p05Var = q05Var.E1;
                            if (p05Var != null) {
                                p05Var.b(q05Var.r1.getTextWithEntities(), q05Var.A1);
                                break;
                            }
                        } else {
                            pm.E3(q05Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = q05Var.A1;
                        q05Var.A1 = !z;
                        q05Var.t1.a(z, true);
                        break;
                    default:
                        q05Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, g2i.e(56, 56, 53));
        u8i.b(frameLayout, 0.05f, 1.2f);
        u8i.a(imageView);
        ViewGroup viewGroup3 = this.b;
        dz4 dz4Var = new dz4((Object) this, (byte) 1);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(viewGroup3, dz4Var);
    }

    @Override // sy0
    public final void C() {
        super.C();
        this.r1.n1();
    }

    @Override // sy0
    public final void i0() {
        n0(false);
        pz pzVar = new pz(this, (byte) 12);
        jy0 jy0Var = this.c;
        c41.a(jy0Var, pzVar);
        yj5 yj5Var = yj5.s;
        if (yj5Var.c()) {
            yj5Var.b();
            TLObject f2 = gg7.w1(this.a).f2(this.D1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.C1.title);
            sb.append(" #");
            new j41(jy0Var, this.K0).V(Arrays.asList(f2), rf6.M0(2131749597, null), pm.X2(rf6.a0(null, null, 2131749599, nth.t(f2), zo6.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // sy0
    public final void l0() {
        super.l0();
        try {
            o05 o05Var = this.B1;
            if (o05Var != null) {
                o05Var.setScrimViewBackgroundColor(ave.u0(ave.X5, this.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        m05 m05Var = this.r1;
        if (m05Var == null || !m05Var.a1()) {
            super.onBackPressed();
        } else {
            m05Var.R0(true);
        }
    }

    public final void y0() {
        ybg ybgVar = this.q1;
        int i = ybgVar.f(647).b;
        float M = pm.M(36.0f) + i;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + ybgVar.d() + pm.M(9.0f);
        int height = this.b.getHeight();
        cya cyaVar = this.k1;
        FrameLayout frameLayout = this.s1;
        cyaVar.setTranslationY(Math.min(((M - (pm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - cyaVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - pm.M(14.0f)) - frameLayout.getHeight()) - pm.M(10.0f)) - cyaVar.getHeight()));
        cyaVar.invalidate();
        float y = cyaVar.getY() - pm.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + pm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }
}
