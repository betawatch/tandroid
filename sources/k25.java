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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class k25 extends ry0 {
    public j25 A1;
    public boolean B1;
    public final r6b h1;
    public final j9d i1;
    public final z55 j1;
    public final sm0 k1;
    public final zb2 l1;
    public final jhd m1;
    public final g25 n1;
    public final FrameLayout o1;
    public final yi2 p1;
    public final TextView q1;
    public final jo r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final i25 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k25(Context context, k0c k0cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((k0c) null, context, true, true);
        zv1 zv1Var;
        final byte b = 1;
        this.i1 = new j9d();
        final byte b2 = 0;
        jhd jhdVar = new jhd(new d25(this, b2));
        this.m1 = jhdVar;
        bm.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = pk7.u1(this.a).n4.T1.f();
        z55 z55Var = new z55();
        this.j1 = z55Var;
        sm0 sm0Var = new sm0(z55Var, z55Var, z55Var);
        this.k1 = sm0Var;
        f25 f25Var = new f25(this, context);
        this.b = f25Var;
        int i = this.s0;
        f25Var.setPadding(i, 0, i, 0);
        rwc rwcVar = new rwc(this.b);
        ViewGroup viewGroup = this.b;
        sm0Var.h = rwcVar;
        sm0Var.i = viewGroup;
        yfd yfdVar = new yfd(this.c);
        ViewGroup viewGroup2 = this.b;
        jhdVar.E = yfdVar;
        jhdVar.F = viewGroup2;
        yfdVar.d.add(jhdVar);
        Drawable d = cx8.d(null, this.a, j, p0c.I.o());
        this.t1 = d;
        f25Var.P(d);
        r6b r6bVar = new r6b(this.a, k0cVar, context);
        this.h1 = r6bVar;
        r6bVar.a(tL_starGiftUnique, znc.h(this.a).e(), null, wi6.M0(2131749623, null), false);
        r6bVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        r6bVar.setLayoutBackground(p0c.f0(bm.M(18.0f), r6bVar, this.b, k0cVar));
        f25Var.addView(r6bVar, o6f.e(-2, -2, 48));
        zb2 zb2Var = new zb2(context);
        this.l1 = zb2Var;
        zb2Var.setClipChildren(false);
        zb2Var.setWindowInsetsProvider(jhdVar);
        zb2Var.setInputIslandBubbleDrawable(sm0Var.c(zb2Var, v7e.b(k0cVar), false));
        zb2Var.setUnderKeyboardBackgroundDrawable(sm0Var.c(zb2Var, v7e.b(k0cVar), false));
        FrameLayout inputIslandBubbleContainer = zb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = zb2Var.getInAppKeyboardBubbleContainer();
        g25 g25Var = new g25(this, bm.v0(), f25Var);
        this.n1 = g25Var;
        g25Var.setInAppInsetsController(jhdVar);
        g25Var.setOverrideHint(wi6.M0(2131749628, null));
        g25Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        g25Var.X2 = !bm.E && ((zv1Var = g25Var.E3) == null || !zv1Var.isInBubbleMode());
        g25Var.G1(false, false, false);
        g25Var.R1(true, false);
        g25Var.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
        g25Var.getSendButton().setAlpha(0.0f);
        g25Var.getEditField().setMaxLines(3);
        g25Var.setCustomWindowView(this.c);
        g25Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(g25Var, o6f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(zb2Var.getFadeView(), o6f.c(-1.0f, -1));
        this.b.addView(zb2Var, o6f.c(-1.0f, -1));
        g25Var.setDelegate(new h25(this, tL_starGiftUnique));
        ty1 ty1Var = g25Var.F0;
        ax1 ax1Var = new ax1(b2);
        InputFilter[] filters = ty1Var.getFilters();
        if (filters == null) {
            ty1Var.setFilters(new InputFilter[]{ax1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = ax1Var;
            ty1Var.setFilters(inputFilterArr);
        }
        jo joVar = new jo(context, false, false, false);
        this.r1 = joVar;
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        joVar.setVisibility(8);
        joVar.setTextSize(bm.M(15.0f));
        r1c.U(joVar, p0c.s6, k0cVar);
        joVar.setTypeface(bm.o());
        joVar.setGravity(17);
        this.b.addView(joVar, o6f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        i25 i25Var = new i25(R.drawable.send_plane_24, k0cVar, context, false);
        this.x1 = i25Var;
        int M = bm.M(38.0f);
        int M2 = bm.M(38.0f);
        i25Var.L = M;
        i25Var.M = M2;
        float M3 = bm.M(6.0f);
        float M4 = bm.M(8.0f);
        i25Var.P = M3;
        i25Var.Q = M4;
        i25Var.t0 = true;
        this.b.addView(i25Var, o6f.e(xw7.u1, 50, 85));
        i25Var.setScrimViewBackgroundColor(p0c.u0(p0c.X5, this.H0));
        i25Var.setOnClickListener(new View.OnClickListener(this) { // from class: e25
            public final /* synthetic */ k25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                k25 k25Var = this.b;
                switch (b3) {
                    case 0:
                        if (k25Var.u1 - k25Var.v1 >= 0) {
                            j25 j25Var = k25Var.A1;
                            if (j25Var != null) {
                                j25Var.b(k25Var.n1.getTextWithEntities(), k25Var.w1);
                                break;
                            }
                        } else {
                            bm.D3(k25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = k25Var.w1;
                        k25Var.w1 = !z;
                        k25Var.p1.a(z, true);
                        break;
                    default:
                        k25Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = p0c.Tc;
        xu2.s(textView, i2, k0cVar, 1, 14.0f);
        textView.setText(wi6.M0(2131749624, null));
        textView.setGravity(17);
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        final byte b3 = 2;
        textView.setBackground(p0c.f0(bm.M(23.0f) / 2, textView, this.b, k0cVar));
        this.b.addView(textView, o6f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        r1c.X(textView2, i2, k0cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(wi6.M0(2131749625, null));
        frameLayout.addView(textView2, o6f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        yi2 yi2Var = new yi2(18, k0cVar, context);
        this.p1 = yi2Var;
        yi2Var.getCheckBoxBase().j(true);
        yi2Var.getCheckBoxBase().e = 0.9f;
        yi2Var.b(i2, i2, p0c.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(!this.w1, false);
        r6bVar.getLayout().V = new d25(this, b);
        r6bVar.getLayout().U = new d25(this, b3);
        yi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(yi2Var, o6f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(p0c.f0(bm.M(16.0f), frameLayout, this.b, k0cVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: e25
            public final /* synthetic */ k25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                k25 k25Var = this.b;
                switch (b32) {
                    case 0:
                        if (k25Var.u1 - k25Var.v1 >= 0) {
                            j25 j25Var = k25Var.A1;
                            if (j25Var != null) {
                                j25Var.b(k25Var.n1.getTextWithEntities(), k25Var.w1);
                                break;
                            }
                        } else {
                            bm.D3(k25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = k25Var.w1;
                        k25Var.w1 = !z;
                        k25Var.p1.a(z, true);
                        break;
                    default:
                        k25Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, o6f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        e5a f0 = p0c.f0(bm.M(16.0f), imageView, this.b, k0cVar);
        int M5 = bm.M(32.0f);
        int M6 = bm.M(32.0f);
        Matrix matrix = dm0.a;
        imageView.setBackground(new cm0(M5, M6, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e25
            public final /* synthetic */ k25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                k25 k25Var = this.b;
                switch (b32) {
                    case 0:
                        if (k25Var.u1 - k25Var.v1 >= 0) {
                            j25 j25Var = k25Var.A1;
                            if (j25Var != null) {
                                j25Var.b(k25Var.n1.getTextWithEntities(), k25Var.w1);
                                break;
                            }
                        } else {
                            bm.D3(k25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = k25Var.w1;
                        k25Var.w1 = !z;
                        k25Var.p1.a(z, true);
                        break;
                    default:
                        k25Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, o6f.e(56, 56, 53));
        cdf.b(frameLayout, 0.05f, 1.2f);
        cdf.a(imageView);
        ViewGroup viewGroup3 = this.b;
        dx3 dx3Var = new dx3(this, (byte) 28);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(viewGroup3, dx3Var);
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override // ry0
    public final void E() {
        super.E();
        this.n1.g1();
    }

    @Override // ry0
    public final void i0() {
        n0(false);
        dz dzVar = new dz(this, (byte) 12);
        iy0 iy0Var = this.c;
        b41.a(iy0Var, dzVar);
        kn5 kn5Var = kn5.s;
        if (kn5Var.c()) {
            kn5Var.b();
            TLObject d2 = pk7.u1(this.a).d2(this.z1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.y1.title);
            sb.append(" #");
            new j41(iy0Var, this.H0).V(Arrays.asList(d2), wi6.M0(2131749627, null), bm.W2(wi6.a0(null, null, 2131749629, qi3.t(d2), j47.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        try {
            i25 i25Var = this.x1;
            if (i25Var != null) {
                i25Var.setScrimViewBackgroundColor(p0c.u0(p0c.X5, this.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        g25 g25Var = this.n1;
        if (g25Var == null || !g25Var.U0()) {
            super.onBackPressed();
        } else {
            g25Var.N0(true);
        }
    }

    public final void z0() {
        jhd jhdVar = this.m1;
        int i = jhdVar.f(647).b;
        float M = bm.M(36.0f) + i;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + jhdVar.d() + bm.M(9.0f);
        int height = this.b.getHeight();
        r6b r6bVar = this.h1;
        FrameLayout frameLayout = this.o1;
        r6bVar.setTranslationY(Math.min(((M - (bm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - r6bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - bm.M(14.0f)) - frameLayout.getHeight()) - bm.M(10.0f)) - r6bVar.getHeight()));
        r6bVar.invalidate();
        float y = r6bVar.getY() - bm.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + bm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }
}
