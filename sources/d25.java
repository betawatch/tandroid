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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d25 extends vy0 {
    public c25 A1;
    public boolean B1;
    public final y4b h1;
    public final c6d i1;
    public final q55 j1;
    public final tm0 k1;
    public final ac2 l1;
    public final zdd m1;
    public final z15 n1;
    public final FrameLayout o1;
    public final yi2 p1;
    public final TextView q1;
    public final jo r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final b25 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d25(Context context, cyb cybVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((cyb) null, context, true, true);
        gw1 gw1Var;
        final byte b = 1;
        this.i1 = new c6d();
        final byte b2 = 0;
        zdd zddVar = new zdd(new w15(this, b2));
        this.m1 = zddVar;
        bm.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = oj7.s1(this.a).n4.N1.f();
        q55 q55Var = new q55();
        this.j1 = q55Var;
        tm0 tm0Var = new tm0(q55Var, q55Var, q55Var);
        this.k1 = tm0Var;
        y15 y15Var = new y15(this, context);
        this.b = y15Var;
        int i = this.s0;
        y15Var.setPadding(i, 0, i, 0);
        ktc ktcVar = new ktc(this.b);
        ViewGroup viewGroup = this.b;
        tm0Var.h = ktcVar;
        tm0Var.i = viewGroup;
        pcd pcdVar = new pcd(this.c);
        ViewGroup viewGroup2 = this.b;
        zddVar.E = pcdVar;
        zddVar.F = viewGroup2;
        pcdVar.d.add(zddVar);
        Drawable d = mv8.d(null, this.a, j, gyb.I.o());
        this.t1 = d;
        y15Var.P(d);
        y4b y4bVar = new y4b(this.a, cybVar, context);
        this.h1 = y4bVar;
        y4bVar.a(tL_starGiftUnique, ilc.h(this.a).e(), null, ki6.M0(2131749660, null), false);
        y4bVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        y4bVar.setLayoutBackground(gyb.e0(bm.M(18.0f), y4bVar, this.b, cybVar));
        y15Var.addView(y4bVar, l3f.e(-2, -2, 48));
        ac2 ac2Var = new ac2(context);
        this.l1 = ac2Var;
        ac2Var.setClipChildren(false);
        ac2Var.setWindowInsetsProvider(zddVar);
        ac2Var.setInputIslandBubbleDrawable(tm0Var.c(ac2Var, u4e.b(cybVar), false));
        ac2Var.setUnderKeyboardBackgroundDrawable(tm0Var.c(ac2Var, u4e.b(cybVar), false));
        FrameLayout inputIslandBubbleContainer = ac2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ac2Var.getInAppKeyboardBubbleContainer();
        z15 z15Var = new z15(this, bm.v0(), y15Var);
        this.n1 = z15Var;
        z15Var.setInAppInsetsController(zddVar);
        z15Var.setOverrideHint(ki6.M0(2131749665, null));
        z15Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        z15Var.X2 = !bm.E && ((gw1Var = z15Var.E3) == null || !gw1Var.isInBubbleMode());
        z15Var.F1(false, false, false);
        z15Var.Q1(true, false);
        z15Var.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
        z15Var.getSendButton().setAlpha(0.0f);
        z15Var.getEditField().setMaxLines(3);
        z15Var.setCustomWindowView(this.c);
        z15Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(z15Var, l3f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ac2Var.getFadeView(), l3f.c(-1.0f, -1));
        this.b.addView(ac2Var, l3f.c(-1.0f, -1));
        z15Var.setDelegate(new a25(this, tL_starGiftUnique));
        az1 az1Var = z15Var.F0;
        hx1 hx1Var = new hx1(b2);
        InputFilter[] filters = az1Var.getFilters();
        if (filters == null) {
            az1Var.setFilters(new InputFilter[]{hx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = hx1Var;
            az1Var.setFilters(inputFilterArr);
        }
        jo joVar = new jo(context, false, false, false);
        this.r1 = joVar;
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        joVar.setVisibility(8);
        joVar.setTextSize(bm.M(15.0f));
        izb.U(joVar, gyb.s6, cybVar);
        joVar.setTypeface(bm.o());
        joVar.setGravity(17);
        this.b.addView(joVar, l3f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        b25 b25Var = new b25(R.drawable.send_plane_24, cybVar, context, false);
        this.x1 = b25Var;
        int M = bm.M(38.0f);
        int M2 = bm.M(38.0f);
        b25Var.L = M;
        b25Var.M = M2;
        float M3 = bm.M(6.0f);
        float M4 = bm.M(8.0f);
        b25Var.P = M3;
        b25Var.Q = M4;
        b25Var.t0 = true;
        this.b.addView(b25Var, l3f.e(uv7.u1, 50, 85));
        b25Var.setScrimViewBackgroundColor(gyb.u0(gyb.X5, this.H0));
        b25Var.setOnClickListener(new View.OnClickListener(this) { // from class: x15
            public final /* synthetic */ d25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                d25 d25Var = this.b;
                switch (b3) {
                    case 0:
                        if (d25Var.u1 - d25Var.v1 >= 0) {
                            c25 c25Var = d25Var.A1;
                            if (c25Var != null) {
                                c25Var.b(d25Var.n1.getTextWithEntities(), d25Var.w1);
                                break;
                            }
                        } else {
                            bm.C3(d25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = d25Var.w1;
                        d25Var.w1 = !z;
                        d25Var.p1.a(z, true);
                        break;
                    default:
                        d25Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = gyb.Tc;
        zu2.s(textView, i2, cybVar, 1, 14.0f);
        textView.setText(ki6.M0(2131749661, null));
        textView.setGravity(17);
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        final byte b3 = 2;
        textView.setBackground(gyb.e0(bm.M(23.0f) / 2, textView, this.b, cybVar));
        this.b.addView(textView, l3f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        izb.X(textView2, i2, cybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(ki6.M0(2131749662, null));
        frameLayout.addView(textView2, l3f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        yi2 yi2Var = new yi2(18, cybVar, context);
        this.p1 = yi2Var;
        yi2Var.getCheckBoxBase().j(true);
        yi2Var.getCheckBoxBase().e = 0.9f;
        yi2Var.b(i2, i2, gyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(!this.w1, false);
        y4bVar.getLayout().V = new w15(this, b);
        y4bVar.getLayout().U = new w15(this, b3);
        yi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(yi2Var, l3f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(gyb.e0(bm.M(16.0f), frameLayout, this.b, cybVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: x15
            public final /* synthetic */ d25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                d25 d25Var = this.b;
                switch (b32) {
                    case 0:
                        if (d25Var.u1 - d25Var.v1 >= 0) {
                            c25 c25Var = d25Var.A1;
                            if (c25Var != null) {
                                c25Var.b(d25Var.n1.getTextWithEntities(), d25Var.w1);
                                break;
                            }
                        } else {
                            bm.C3(d25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = d25Var.w1;
                        d25Var.w1 = !z;
                        d25Var.p1.a(z, true);
                        break;
                    default:
                        d25Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, l3f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        k3a e0 = gyb.e0(bm.M(16.0f), imageView, this.b, cybVar);
        int M5 = bm.M(32.0f);
        int M6 = bm.M(32.0f);
        Matrix matrix = em0.a;
        imageView.setBackground(new dm0(M5, M6, e0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: x15
            public final /* synthetic */ d25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                d25 d25Var = this.b;
                switch (b32) {
                    case 0:
                        if (d25Var.u1 - d25Var.v1 >= 0) {
                            c25 c25Var = d25Var.A1;
                            if (c25Var != null) {
                                c25Var.b(d25Var.n1.getTextWithEntities(), d25Var.w1);
                                break;
                            }
                        } else {
                            bm.C3(d25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = d25Var.w1;
                        d25Var.w1 = !z;
                        d25Var.p1.a(z, true);
                        break;
                    default:
                        d25Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, l3f.e(56, 56, 53));
        v9f.b(frameLayout, 0.05f, 1.2f);
        v9f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        hx3 hx3Var = new hx3(this, (byte) 27);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(viewGroup3, hx3Var);
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final void F() {
        super.F();
        this.n1.f1();
    }

    @Override // vy0
    public final void i0() {
        n0(false);
        dz dzVar = new dz(this, (byte) 11);
        my0 my0Var = this.c;
        e41.a(my0Var, dzVar);
        zm5 zm5Var = zm5.s;
        if (zm5Var.c()) {
            zm5Var.b();
            TLObject b2 = oj7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.y1.title);
            sb.append(" #");
            new m41(my0Var, this.H0).V(Arrays.asList(b2), ki6.M0(2131749664, null), bm.V2(ki6.a0(null, null, 2131749666, si3.t(b2), g37.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            b25 b25Var = this.x1;
            if (b25Var != null) {
                b25Var.setScrimViewBackgroundColor(gyb.u0(gyb.X5, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        z15 z15Var = this.n1;
        if (z15Var == null || !z15Var.T0()) {
            super.onBackPressed();
        } else {
            z15Var.M0(true);
        }
    }

    public final void y0() {
        zdd zddVar = this.m1;
        int i = zddVar.f(647).b;
        float M = bm.M(36.0f) + i;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + zddVar.d() + bm.M(9.0f);
        int height = this.b.getHeight();
        y4b y4bVar = this.h1;
        FrameLayout frameLayout = this.o1;
        y4bVar.setTranslationY(Math.min(((M - (bm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - y4bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - bm.M(14.0f)) - frameLayout.getHeight()) - bm.M(10.0f)) - y4bVar.getHeight()));
        y4bVar.invalidate();
        float y = y4bVar.getY() - bm.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + bm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final void z0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }
}
