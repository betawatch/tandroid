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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b25 extends vy0 {
    public a25 A1;
    public boolean B1;
    public final w4b h1;
    public final a6d i1;
    public final o55 j1;
    public final tm0 k1;
    public final ac2 l1;
    public final xdd m1;
    public final x15 n1;
    public final FrameLayout o1;
    public final yi2 p1;
    public final TextView q1;
    public final jo r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final z15 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b25(Context context, ayb aybVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((ayb) null, context, true, true);
        gw1 gw1Var;
        final byte b = 1;
        this.i1 = new a6d();
        final byte b2 = 0;
        xdd xddVar = new xdd(new u15(this, b2));
        this.m1 = xddVar;
        bm.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = mj7.s1(this.a).n4.N1.f();
        o55 o55Var = new o55();
        this.j1 = o55Var;
        tm0 tm0Var = new tm0(o55Var, o55Var, o55Var);
        this.k1 = tm0Var;
        w15 w15Var = new w15(this, context);
        this.b = w15Var;
        int i = this.s0;
        w15Var.setPadding(i, 0, i, 0);
        itc itcVar = new itc(this.b);
        ViewGroup viewGroup = this.b;
        tm0Var.h = itcVar;
        tm0Var.i = viewGroup;
        ncd ncdVar = new ncd(this.c);
        ViewGroup viewGroup2 = this.b;
        xddVar.E = ncdVar;
        xddVar.F = viewGroup2;
        ncdVar.d.add(xddVar);
        Drawable d = kv8.d(null, this.a, j, eyb.I.o());
        this.t1 = d;
        w15Var.P(d);
        w4b w4bVar = new w4b(this.a, aybVar, context);
        this.h1 = w4bVar;
        w4bVar.a(tL_starGiftUnique, glc.h(this.a).e(), null, ii6.M0(2131749660, null), false);
        w4bVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        w4bVar.setLayoutBackground(eyb.e0(bm.M(18.0f), w4bVar, this.b, aybVar));
        w15Var.addView(w4bVar, j3f.e(-2, -2, 48));
        ac2 ac2Var = new ac2(context);
        this.l1 = ac2Var;
        ac2Var.setClipChildren(false);
        ac2Var.setWindowInsetsProvider(xddVar);
        ac2Var.setInputIslandBubbleDrawable(tm0Var.c(ac2Var, s4e.b(aybVar), false));
        ac2Var.setUnderKeyboardBackgroundDrawable(tm0Var.c(ac2Var, s4e.b(aybVar), false));
        FrameLayout inputIslandBubbleContainer = ac2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ac2Var.getInAppKeyboardBubbleContainer();
        x15 x15Var = new x15(this, bm.v0(), w15Var);
        this.n1 = x15Var;
        x15Var.setInAppInsetsController(xddVar);
        x15Var.setOverrideHint(ii6.M0(2131749665, null));
        x15Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        x15Var.X2 = !bm.E && ((gw1Var = x15Var.E3) == null || !gw1Var.isInBubbleMode());
        x15Var.F1(false, false, false);
        x15Var.Q1(true, false);
        x15Var.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
        x15Var.getSendButton().setAlpha(0.0f);
        x15Var.getEditField().setMaxLines(3);
        x15Var.setCustomWindowView(this.c);
        x15Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(x15Var, j3f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ac2Var.getFadeView(), j3f.c(-1.0f, -1));
        this.b.addView(ac2Var, j3f.c(-1.0f, -1));
        x15Var.setDelegate(new y15(this, tL_starGiftUnique));
        az1 az1Var = x15Var.F0;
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
        gzb.U(joVar, eyb.s6, aybVar);
        joVar.setTypeface(bm.o());
        joVar.setGravity(17);
        this.b.addView(joVar, j3f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        z15 z15Var = new z15(R.drawable.send_plane_24, aybVar, context, false);
        this.x1 = z15Var;
        int M = bm.M(38.0f);
        int M2 = bm.M(38.0f);
        z15Var.L = M;
        z15Var.M = M2;
        float M3 = bm.M(6.0f);
        float M4 = bm.M(8.0f);
        z15Var.P = M3;
        z15Var.Q = M4;
        z15Var.t0 = true;
        this.b.addView(z15Var, j3f.e(sv7.u1, 50, 85));
        z15Var.setScrimViewBackgroundColor(eyb.u0(eyb.X5, this.H0));
        z15Var.setOnClickListener(new View.OnClickListener(this) { // from class: v15
            public final /* synthetic */ b25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b25 b25Var = this.b;
                switch (b3) {
                    case 0:
                        if (b25Var.u1 - b25Var.v1 >= 0) {
                            a25 a25Var = b25Var.A1;
                            if (a25Var != null) {
                                a25Var.b(b25Var.n1.getTextWithEntities(), b25Var.w1);
                                break;
                            }
                        } else {
                            bm.C3(b25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = b25Var.w1;
                        b25Var.w1 = !z;
                        b25Var.p1.a(z, true);
                        break;
                    default:
                        b25Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = eyb.Tc;
        zu2.s(textView, i2, aybVar, 1, 14.0f);
        textView.setText(ii6.M0(2131749661, null));
        textView.setGravity(17);
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        final byte b3 = 2;
        textView.setBackground(eyb.e0(bm.M(23.0f) / 2, textView, this.b, aybVar));
        this.b.addView(textView, j3f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        gzb.X(textView2, i2, aybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(ii6.M0(2131749662, null));
        frameLayout.addView(textView2, j3f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        yi2 yi2Var = new yi2(18, aybVar, context);
        this.p1 = yi2Var;
        yi2Var.getCheckBoxBase().j(true);
        yi2Var.getCheckBoxBase().e = 0.9f;
        yi2Var.b(i2, i2, eyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(!this.w1, false);
        w4bVar.getLayout().V = new u15(this, b);
        w4bVar.getLayout().U = new u15(this, b3);
        yi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(yi2Var, j3f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(eyb.e0(bm.M(16.0f), frameLayout, this.b, aybVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: v15
            public final /* synthetic */ b25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                b25 b25Var = this.b;
                switch (b32) {
                    case 0:
                        if (b25Var.u1 - b25Var.v1 >= 0) {
                            a25 a25Var = b25Var.A1;
                            if (a25Var != null) {
                                a25Var.b(b25Var.n1.getTextWithEntities(), b25Var.w1);
                                break;
                            }
                        } else {
                            bm.C3(b25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = b25Var.w1;
                        b25Var.w1 = !z;
                        b25Var.p1.a(z, true);
                        break;
                    default:
                        b25Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, j3f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        i3a e0 = eyb.e0(bm.M(16.0f), imageView, this.b, aybVar);
        int M5 = bm.M(32.0f);
        int M6 = bm.M(32.0f);
        Matrix matrix = em0.a;
        imageView.setBackground(new dm0(M5, M6, e0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: v15
            public final /* synthetic */ b25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                b25 b25Var = this.b;
                switch (b32) {
                    case 0:
                        if (b25Var.u1 - b25Var.v1 >= 0) {
                            a25 a25Var = b25Var.A1;
                            if (a25Var != null) {
                                a25Var.b(b25Var.n1.getTextWithEntities(), b25Var.w1);
                                break;
                            }
                        } else {
                            bm.C3(b25Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = b25Var.w1;
                        b25Var.w1 = !z;
                        b25Var.p1.a(z, true);
                        break;
                    default:
                        b25Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, j3f.e(56, 56, 53));
        t9f.b(frameLayout, 0.05f, 1.2f);
        t9f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        hx3 hx3Var = new hx3(this, (byte) 27);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(viewGroup3, hx3Var);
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
        xm5 xm5Var = xm5.s;
        if (xm5Var.c()) {
            xm5Var.b();
            TLObject b2 = mj7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.y1.title);
            sb.append(" #");
            new m41(my0Var, this.H0).V(Arrays.asList(b2), ii6.M0(2131749664, null), bm.V2(ii6.a0(null, null, 2131749666, si3.t(b2), e37.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            z15 z15Var = this.x1;
            if (z15Var != null) {
                z15Var.setScrimViewBackgroundColor(eyb.u0(eyb.X5, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        x15 x15Var = this.n1;
        if (x15Var == null || !x15Var.T0()) {
            super.onBackPressed();
        } else {
            x15Var.M0(true);
        }
    }

    public final void y0() {
        xdd xddVar = this.m1;
        int i = xddVar.f(647).b;
        float M = bm.M(36.0f) + i;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + xddVar.d() + bm.M(9.0f);
        int height = this.b.getHeight();
        w4b w4bVar = this.h1;
        FrameLayout frameLayout = this.o1;
        w4bVar.setTranslationY(Math.min(((M - (bm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - w4bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - bm.M(14.0f)) - frameLayout.getHeight()) - bm.M(10.0f)) - w4bVar.getHeight()));
        w4bVar.invalidate();
        float y = w4bVar.getY() - bm.M(33.0f);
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
