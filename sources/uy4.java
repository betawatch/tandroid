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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uy4 extends ny0 {
    public boolean A1;
    public final sy4 B1;
    public final kxc C1;
    public final long D1;
    public ty4 E1;
    public boolean F1;
    public final eta k1;
    public final c4g l1;
    public final p25 m1;
    public final bn0 n1;
    public final b8a o1;
    public final r92 p1;
    public final vbg q1;
    public final ry4 r1;
    public final FrameLayout s1;
    public final cg2 t1;
    public final TextView u1;
    public final xo v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public uy4(Context context, ave aveVar, kxc kxcVar, long j) {
        super((ave) null, context, true, true);
        ku1 ku1Var;
        this.l1 = new c4g();
        this.o1 = new b8a();
        final byte b = 0;
        vbg vbgVar = new vbg(new ny4(this, b));
        this.q1 = vbgVar;
        this.A1 = true;
        pm.T(getWindow());
        this.C1 = kxcVar;
        this.D1 = j;
        this.y1 = rd7.w1(this.a).r4.W1.f();
        py4 py4Var = new py4(this, aveVar);
        p25 p25Var = new p25();
        this.m1 = p25Var;
        bn0 bn0Var = new bn0(p25Var, p25Var, p25Var);
        this.n1 = bn0Var;
        qy4 qy4Var = new qy4(this, context, aveVar, b);
        this.b = qy4Var;
        int i = this.v0;
        qy4Var.setPadding(i, 0, i, 0);
        vrf vrfVar = new vrf(this.b);
        ViewGroup viewGroup = this.b;
        bn0Var.h = vrfVar;
        bn0Var.i = viewGroup;
        jag jagVar = new jag(this.c);
        ViewGroup viewGroup2 = this.b;
        vbgVar.H = jagVar;
        vbgVar.I = viewGroup2;
        jagVar.d.add(vbgVar);
        Drawable d = ro8.d(null, this.a, j, eve.I.o());
        this.x1 = d;
        qy4Var.O(d);
        eta etaVar = new eta(this.a, aveVar, context);
        this.k1 = etaVar;
        etaVar.a(kxcVar, yhf.h(this.a).e(), null, md6.M0(2131749593, null), false);
        etaVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        etaVar.setLayoutBackground(eve.f0(pm.M(18.0f), etaVar, this.b, py4Var));
        qy4Var.addView(etaVar, f2i.e(-2, -2, 48));
        r92 r92Var = new r92(context);
        this.p1 = r92Var;
        r92Var.setClipChildren(false);
        r92Var.setWindowInsetsProvider(vbgVar);
        r92Var.setInputIslandBubbleDrawable(bn0Var.c(r92Var, n3h.b(aveVar), false));
        r92Var.setUnderKeyboardBackgroundDrawable(bn0Var.c(r92Var, n3h.b(aveVar), false));
        FrameLayout inputIslandBubbleContainer = r92Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = r92Var.getInAppKeyboardBubbleContainer();
        ry4 ry4Var = new ry4(this, pm.v0(), qy4Var);
        this.r1 = ry4Var;
        ry4Var.setInAppInsetsController(vbgVar);
        ry4Var.setOverrideHint(md6.M0(2131749598, null));
        ry4Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        ry4Var.a3 = !pm.E && ((ku1Var = ry4Var.H3) == null || !ku1Var.isInBubbleMode());
        ry4Var.N1(false, false, false);
        ry4Var.Y1(true, false);
        ry4Var.r2.setPadding(0, pm.M(1.0f), pm.M(20.0f), 0);
        ry4Var.getSendButton().setAlpha(0.0f);
        ry4Var.getEditField().setMaxLines(3);
        ry4Var.setCustomWindowView(this.c);
        ry4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(ry4Var, f2i.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(r92Var.getFadeView(), f2i.c(-1.0f, -1));
        this.b.addView(r92Var, f2i.c(-1.0f, -1));
        ry4Var.setDelegate(new nf3((Object) this, (Object) kxcVar, (byte) 13));
        hx1 hx1Var = ry4Var.I0;
        ov1 ov1Var = new ov1(b);
        InputFilter[] filters = hx1Var.getFilters();
        if (filters == null) {
            hx1Var.setFilters(new InputFilter[]{ov1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = ov1Var;
            hx1Var.setFilters(inputFilterArr);
        }
        xo xoVar = new xo(context, false, false, false);
        this.v1 = xoVar;
        xoVar.setAllowCancel(true);
        xoVar.setScaleProperty(0.6f);
        xoVar.setVisibility(8);
        xoVar.setTextSize(pm.M(15.0f));
        fwe.U(xoVar, eve.s6, aveVar);
        xoVar.setTypeface(pm.o());
        xoVar.setGravity(17);
        this.b.addView(xoVar, f2i.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        sy4 sy4Var = new sy4(R.drawable.send_plane_24, aveVar, context, false);
        this.B1 = sy4Var;
        int M = pm.M(38.0f);
        int M2 = pm.M(38.0f);
        sy4Var.O = M;
        sy4Var.P = M2;
        float M3 = pm.M(6.0f);
        float M4 = pm.M(8.0f);
        sy4Var.S = M3;
        sy4Var.T = M4;
        sy4Var.w0 = true;
        this.b.addView(sy4Var, f2i.e(jq7.u1, 54, 85));
        sy4Var.setScrimViewBackgroundColor(eve.u0(eve.X5, this.K0));
        sy4Var.setOnClickListener(new View.OnClickListener(this) { // from class: oy4
            public final /* synthetic */ uy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                uy4 uy4Var = this.b;
                switch (b2) {
                    case 0:
                        if (uy4Var.y1 - uy4Var.z1 >= 0) {
                            ty4 ty4Var = uy4Var.E1;
                            if (ty4Var != null) {
                                ty4Var.a(uy4Var.r1.getTextWithEntities(), uy4Var.A1);
                                break;
                            }
                        } else {
                            pm.E3(uy4Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = uy4Var.A1;
                        uy4Var.A1 = !z;
                        uy4Var.t1.a(z, true);
                        break;
                    default:
                        uy4Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = eve.Tc;
        vd4.x(textView, i2, aveVar, 1, 14.0f);
        textView.setText(md6.M0(2131749594, null));
        textView.setGravity(17);
        textView.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        final byte b2 = 2;
        textView.setBackground(eve.f0(pm.M(23.0f) / 2, textView, this.b, py4Var));
        this.b.addView(textView, f2i.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        fwe.X(textView2, i2, aveVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(md6.M0(2131749595, null));
        frameLayout.addView(textView2, f2i.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        cg2 cg2Var = new cg2(18, aveVar, context);
        this.t1 = cg2Var;
        cg2Var.getCheckBoxBase().j(true);
        cg2Var.getCheckBoxBase().e = 0.9f;
        cg2Var.b(i2, i2, eve.e7);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(!this.A1, false);
        etaVar.getLayout().V = new ny4(this, (byte) 1);
        etaVar.getLayout().U = new ny4(this, b2);
        cg2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(cg2Var, f2i.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(eve.f0(pm.M(16.0f), frameLayout, this.b, py4Var));
        final byte b3 = 1;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: oy4
            public final /* synthetic */ uy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                uy4 uy4Var = this.b;
                switch (b22) {
                    case 0:
                        if (uy4Var.y1 - uy4Var.z1 >= 0) {
                            ty4 ty4Var = uy4Var.E1;
                            if (ty4Var != null) {
                                ty4Var.a(uy4Var.r1.getTextWithEntities(), uy4Var.A1);
                                break;
                            }
                        } else {
                            pm.E3(uy4Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = uy4Var.A1;
                        uy4Var.A1 = !z;
                        uy4Var.t1.a(z, true);
                        break;
                    default:
                        uy4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, f2i.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        du9 f0 = eve.f0(pm.M(16.0f), imageView, this.b, py4Var);
        int M5 = pm.M(32.0f);
        int M6 = pm.M(32.0f);
        Matrix matrix = mm0.a;
        imageView.setBackground(new lm0(M5, M6, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: oy4
            public final /* synthetic */ uy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                uy4 uy4Var = this.b;
                switch (b22) {
                    case 0:
                        if (uy4Var.y1 - uy4Var.z1 >= 0) {
                            ty4 ty4Var = uy4Var.E1;
                            if (ty4Var != null) {
                                ty4Var.a(uy4Var.r1.getTextWithEntities(), uy4Var.A1);
                                break;
                            }
                        } else {
                            pm.E3(uy4Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = uy4Var.A1;
                        uy4Var.A1 = !z;
                        uy4Var.t1.a(z, true);
                        break;
                    default:
                        uy4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, f2i.e(56, 56, 53));
        bai.b(frameLayout, 0.05f, 1.2f);
        bai.a(imageView);
        ViewGroup viewGroup3 = this.b;
        ix4 ix4Var = new ix4((Object) this, (byte) 1);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(viewGroup3, ix4Var);
    }

    public final void A0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override // ny0
    public final void C() {
        super.C();
        this.r1.n1();
    }

    @Override // ny0
    public final void j0() {
        o0(false);
        oz ozVar = new oz(this, (byte) 12);
        ey0 ey0Var = this.c;
        w31.a(ey0Var, ozVar);
        ai5 ai5Var = ai5.s;
        if (ai5Var.c()) {
            ai5Var.b();
            TLObject f2 = rd7.w1(this.a).f2(this.D1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.C1.title);
            sb.append(" #");
            new d41(ey0Var, this.K0).V(Arrays.asList(f2), md6.M0(2131749597, null), pm.X2(md6.a0(null, null, 2131749599, pth.t(f2), tm6.n(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            sy4 sy4Var = this.B1;
            if (sy4Var != null) {
                sy4Var.setScrimViewBackgroundColor(eve.u0(eve.X5, this.K0));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        ry4 ry4Var = this.r1;
        if (ry4Var == null || !ry4Var.a1()) {
            super.onBackPressed();
        } else {
            ry4Var.R0(true);
        }
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        vbg vbgVar = this.q1;
        int i = vbgVar.f(647).b;
        float M = pm.M(36.0f) + i;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + vbgVar.d() + pm.M(9.0f);
        int height = this.b.getHeight();
        eta etaVar = this.k1;
        FrameLayout frameLayout = this.s1;
        etaVar.setTranslationY(Math.min(((M - (pm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - etaVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - pm.M(14.0f)) - frameLayout.getHeight()) - pm.M(10.0f)) - etaVar.getHeight()));
        etaVar.invalidate();
        float y = etaVar.getY() - pm.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + pm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }
}
