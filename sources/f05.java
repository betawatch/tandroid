// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f05 extends qy0 {
    public e05 A1;
    public boolean B1;
    public final p2b h1;
    public final k3d i1;
    public final r35 j1;
    public final nm0 k1;
    public final tb2 l1;
    public final ibd m1;
    public final b05 n1;
    public final FrameLayout o1;
    public final ii2 p1;
    public final TextView q1;
    public final ao r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final d05 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f05(Context context, nvb nvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((nvb) null, context, true, true);
        gw1 gw1Var;
        final byte b = 1;
        this.i1 = new k3d();
        final byte b2 = 0;
        ibd ibdVar = new ibd(new yz4(this, b2));
        this.m1 = ibdVar;
        ul.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = qh7.s1(this.a).n4.P1.f();
        r35 r35Var = new r35();
        this.j1 = r35Var;
        nm0 nm0Var = new nm0(r35Var, r35Var, r35Var);
        this.k1 = nm0Var;
        a05 a05Var = new a05(this, context);
        this.b = a05Var;
        int i = this.s0;
        a05Var.setPadding(i, 0, i, 0);
        wqc wqcVar = new wqc(this.b);
        ViewGroup viewGroup = this.b;
        nm0Var.h = wqcVar;
        nm0Var.i = viewGroup;
        x9d x9dVar = new x9d(this.c);
        ViewGroup viewGroup2 = this.b;
        ibdVar.E = x9dVar;
        ibdVar.F = viewGroup2;
        x9dVar.d.add(ibdVar);
        Drawable d = jt8.d(null, this.a, j, svb.I.o());
        this.t1 = d;
        a05Var.P(d);
        p2b p2bVar = new p2b(this.a, nvbVar, context);
        this.h1 = p2bVar;
        p2bVar.a(tL_starGiftUnique, uic.h(this.a).e(), null, fg6.M0(2131749683, null), false);
        p2bVar.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
        p2bVar.setLayoutBackground(new m1a(p2bVar, this.b, ul.M(18.0f), z0("paintChatActionBackground")));
        a05Var.addView(p2bVar, n0f.e(-2, -2, 48));
        tb2 tb2Var = new tb2(context);
        this.l1 = tb2Var;
        tb2Var.setClipChildren(false);
        tb2Var.setWindowInsetsProvider(ibdVar);
        tb2Var.setInputIslandBubbleDrawable(nm0Var.c(tb2Var, c2e.b(nvbVar), false));
        tb2Var.setUnderKeyboardBackgroundDrawable(nm0Var.c(tb2Var, c2e.b(nvbVar), false));
        FrameLayout inputIslandBubbleContainer = tb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = tb2Var.getInAppKeyboardBubbleContainer();
        b05 b05Var = new b05(this, ul.v0(), a05Var);
        this.n1 = b05Var;
        b05Var.setInAppInsetsController(ibdVar);
        b05Var.setOverrideHint(fg6.M0(2131749688, null));
        b05Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        b05Var.X2 = !ul.E && ((gw1Var = b05Var.E3) == null || !gw1Var.isInBubbleMode());
        b05Var.F1(false, false, false);
        b05Var.Q1(true, false);
        b05Var.o2.setPadding(0, ul.M(1.0f), ul.M(20.0f), 0);
        b05Var.getSendButton().setAlpha(0.0f);
        b05Var.getEditField().setMaxLines(3);
        b05Var.setCustomWindowView(this.c);
        b05Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(b05Var, n0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(tb2Var.getFadeView(), n0f.c(-1.0f, -1));
        this.b.addView(tb2Var, n0f.c(-1.0f, -1));
        b05Var.setDelegate(new c05(this, tL_starGiftUnique));
        az1 az1Var = b05Var.F0;
        gx1 gx1Var = new gx1(b2);
        InputFilter[] filters = az1Var.getFilters();
        if (filters == null) {
            az1Var.setFilters(new InputFilter[]{gx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = gx1Var;
            az1Var.setFilters(inputFilterArr);
        }
        ao aoVar = new ao(context, false, false, false);
        this.r1 = aoVar;
        aoVar.setAllowCancel(true);
        aoVar.setScaleProperty(0.6f);
        aoVar.setVisibility(8);
        aoVar.setTextSize(ul.M(15.0f));
        qwb.U(aoVar, svb.y6, nvbVar);
        aoVar.setTypeface(ul.o());
        aoVar.setGravity(17);
        this.b.addView(aoVar, n0f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        d05 d05Var = new d05(R.drawable.send_plane_24, nvbVar, context, false);
        this.x1 = d05Var;
        int M = ul.M(38.0f);
        int M2 = ul.M(38.0f);
        d05Var.L = M;
        d05Var.M = M2;
        float M3 = ul.M(6.0f);
        float M4 = ul.M(8.0f);
        d05Var.P = M3;
        d05Var.Q = M4;
        d05Var.t0 = true;
        this.b.addView(d05Var, n0f.e(yt7.u1, 50, 85));
        d05Var.setScrimViewBackgroundColor(svb.w0(svb.d6, this.H0));
        d05Var.setOnClickListener(new View.OnClickListener(this) { // from class: zz4
            public final /* synthetic */ f05 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                f05 f05Var = this.b;
                switch (b3) {
                    case 0:
                        if (f05Var.u1 - f05Var.v1 >= 0) {
                            e05 e05Var = f05Var.A1;
                            if (e05Var != null) {
                                e05Var.b(f05Var.n1.getTextWithEntities(), f05Var.w1);
                                break;
                            }
                        } else {
                            ul.B3(f05Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f05Var.w1;
                        f05Var.w1 = !z;
                        f05Var.p1.a(z, true);
                        break;
                    default:
                        f05Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = svb.Zc;
        xg4.w(textView, i2, nvbVar, 1, 14.0f);
        textView.setText(fg6.M0(2131749684, null));
        textView.setGravity(17);
        textView.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        final byte b3 = 2;
        textView.setBackground(new m1a(textView, this.b, ul.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, n0f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        qwb.X(textView2, i2, nvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setText(fg6.M0(2131749685, null));
        frameLayout.addView(textView2, n0f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        ii2 ii2Var = new ii2(18, nvbVar, context);
        this.p1 = ii2Var;
        ii2Var.getCheckBoxBase().j(true);
        ii2Var.getCheckBoxBase().e = 0.9f;
        ii2Var.b(i2, i2, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(!this.w1, false);
        p2bVar.getLayout().V = new yz4(this, b);
        p2bVar.getLayout().U = new yz4(this, b3);
        ii2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(ii2Var, n0f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new m1a(frameLayout, this.b, ul.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: zz4
            public final /* synthetic */ f05 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                f05 f05Var = this.b;
                switch (b32) {
                    case 0:
                        if (f05Var.u1 - f05Var.v1 >= 0) {
                            e05 e05Var = f05Var.A1;
                            if (e05Var != null) {
                                e05Var.b(f05Var.n1.getTextWithEntities(), f05Var.w1);
                                break;
                            }
                        } else {
                            ul.B3(f05Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f05Var.w1;
                        f05Var.w1 = !z;
                        f05Var.p1.a(z, true);
                        break;
                    default:
                        f05Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, n0f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        m1a m1aVar = new m1a(imageView, this.b, ul.M(16.0f), z0("paintChatActionBackground"));
        int M5 = ul.M(32.0f);
        int M6 = ul.M(32.0f);
        Matrix matrix = yl0.a;
        imageView.setBackground(new xl0(M5, M6, m1aVar));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: zz4
            public final /* synthetic */ f05 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                f05 f05Var = this.b;
                switch (b32) {
                    case 0:
                        if (f05Var.u1 - f05Var.v1 >= 0) {
                            e05 e05Var = f05Var.A1;
                            if (e05Var != null) {
                                e05Var.b(f05Var.n1.getTextWithEntities(), f05Var.w1);
                                break;
                            }
                        } else {
                            ul.B3(f05Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f05Var.w1;
                        f05Var.w1 = !z;
                        f05Var.p1.a(z, true);
                        break;
                    default:
                        f05Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, n0f.e(56, 56, 53));
        b7f.b(frameLayout, 0.05f, 1.2f);
        b7f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        ow3 ow3Var = new ow3(this, (byte) 27);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(viewGroup3, ow3Var);
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override // qy0
    public final void E() {
        super.E();
        this.n1.f1();
    }

    @Override // qy0
    public final void i0() {
        n0(false);
        yy yyVar = new yy(this, (byte) 10);
        hy0 hy0Var = this.c;
        z31.a(hy0Var, yyVar);
        wk5 wk5Var = wk5.s;
        if (wk5Var.c()) {
            wk5Var.b();
            TLObject b2 = qh7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.y1.title);
            sb.append(" #");
            new h41(hy0Var, this.H0).V(Arrays.asList(b2), fg6.M0(2131749687, null), ul.U2(fg6.a0(null, null, 2131749689, ai3.t(b2), ez6.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        try {
            d05 d05Var = this.x1;
            if (d05Var != null) {
                d05Var.setScrimViewBackgroundColor(svb.w0(svb.d6, this.H0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        b05 b05Var = this.n1;
        if (b05Var == null || !b05Var.T0()) {
            super.onBackPressed();
        } else {
            b05Var.M0(true);
        }
    }

    public final void y0() {
        ibd ibdVar = this.m1;
        int i = ibdVar.f(647).b;
        float M = ul.M(36.0f) + i;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + ibdVar.d() + ul.M(9.0f);
        int height = this.b.getHeight();
        p2b p2bVar = this.h1;
        FrameLayout frameLayout = this.o1;
        p2bVar.setTranslationY(Math.min(((M - (ul.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - p2bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - ul.M(14.0f)) - frameLayout.getHeight()) - ul.M(10.0f)) - p2bVar.getHeight()));
        p2bVar.invalidate();
        float y = p2bVar.getY() - ul.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + ul.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final Paint z0(String str) {
        nvb nvbVar = this.H0;
        Paint e = nvbVar != null ? nvbVar.e("paintChatActionBackground") : null;
        return e != null ? e : svb.U0("paintChatActionBackground");
    }
}
