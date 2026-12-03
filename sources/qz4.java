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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qz4 extends ky0 {
    public pz4 A1;
    public boolean B1;
    public final t0b h1;
    public final n1d i1;
    public final c35 j1;
    public final im0 k1;
    public final ob2 l1;
    public final o9d m1;
    public final mz4 n1;
    public final FrameLayout o1;
    public final di2 p1;
    public final TextView q1;
    public final un r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final oz4 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz4(Context context, stb stbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((stb) null, context, true, true);
        bw1 bw1Var;
        final byte b = 1;
        this.i1 = new n1d();
        final byte b2 = 0;
        o9d o9dVar = new o9d(new jz4(this, b2));
        this.m1 = o9dVar;
        ol.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = zg7.s1(this.a).l4.N1.f();
        c35 c35Var = new c35();
        this.j1 = c35Var;
        im0 im0Var = new im0(c35Var, c35Var, c35Var);
        this.k1 = im0Var;
        lz4 lz4Var = new lz4(this, context);
        this.b = lz4Var;
        int i = this.s0;
        lz4Var.setPadding(i, 0, i, 0);
        zoc zocVar = new zoc(this.b);
        ViewGroup viewGroup = this.b;
        im0Var.h = zocVar;
        im0Var.i = viewGroup;
        c8d c8dVar = new c8d(this.c);
        ViewGroup viewGroup2 = this.b;
        o9dVar.E = c8dVar;
        o9dVar.F = viewGroup2;
        c8dVar.d.add(o9dVar);
        Drawable d = tr8.d(null, this.a, j, xtb.I.o());
        this.t1 = d;
        lz4Var.W(d);
        t0b t0bVar = new t0b(this.a, stbVar, context);
        this.h1 = t0bVar;
        t0bVar.a(tL_starGiftUnique, ygc.h(this.a).e(), null, pf6.M0(2131749682, null), false);
        t0bVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        t0bVar.setLayoutBackground(new uz9(t0bVar, this.b, ol.M(18.0f), z0("paintChatActionBackground")));
        lz4Var.addView(t0bVar, tye.e(-2, -2, 48));
        ob2 ob2Var = new ob2(context);
        this.l1 = ob2Var;
        ob2Var.setClipChildren(false);
        ob2Var.setWindowInsetsProvider(o9dVar);
        ob2Var.setInputIslandBubbleDrawable(im0Var.c(ob2Var, i0e.b(stbVar), false));
        ob2Var.setUnderKeyboardBackgroundDrawable(im0Var.c(ob2Var, i0e.b(stbVar), false));
        FrameLayout inputIslandBubbleContainer = ob2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ob2Var.getInAppKeyboardBubbleContainer();
        mz4 mz4Var = new mz4(this, ol.v0(), lz4Var);
        this.n1 = mz4Var;
        mz4Var.setInAppInsetsController(o9dVar);
        mz4Var.setOverrideHint(pf6.M0(2131749687, null));
        mz4Var.j6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        mz4Var.i6 = false;
        mz4Var.X2 = !ol.E && ((bw1Var = mz4Var.E3) == null || !bw1Var.isInBubbleMode());
        mz4Var.G1(false, false, false);
        mz4Var.R1(true, false);
        mz4Var.o2.setPadding(0, ol.M(1.0f), ol.M(20.0f), 0);
        mz4Var.getSendButton().setAlpha(0.0f);
        mz4Var.getEditField().setMaxLines(3);
        mz4Var.setCustomWindowView(this.c);
        mz4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(mz4Var, tye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ob2Var.getFadeView(), tye.c(-1.0f, -1));
        this.b.addView(ob2Var, tye.c(-1.0f, -1));
        mz4Var.setDelegate(new nz4(this, tL_starGiftUnique));
        vy1 vy1Var = mz4Var.F0;
        bx1 bx1Var = new bx1(b2);
        InputFilter[] filters = vy1Var.getFilters();
        if (filters == null) {
            vy1Var.setFilters(new InputFilter[]{bx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = bx1Var;
            vy1Var.setFilters(inputFilterArr);
        }
        un unVar = new un(context, false, false, false);
        this.r1 = unVar;
        unVar.setAllowCancel(true);
        unVar.setScaleProperty(0.6f);
        unVar.setVisibility(8);
        unVar.setTextSize(ol.M(15.0f));
        vub.U(unVar, xtb.y6, stbVar);
        unVar.setTypeface(ol.o());
        unVar.setGravity(17);
        this.b.addView(unVar, tye.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        oz4 oz4Var = new oz4(R.drawable.send_plane_24, stbVar, context, false);
        this.x1 = oz4Var;
        int M = ol.M(38.0f);
        int M2 = ol.M(38.0f);
        oz4Var.L = M;
        oz4Var.M = M2;
        float M3 = ol.M(6.0f);
        float M4 = ol.M(8.0f);
        oz4Var.P = M3;
        oz4Var.Q = M4;
        oz4Var.t0 = true;
        this.b.addView(oz4Var, tye.e(es7.u1, 50, 85));
        oz4Var.setScrimViewBackgroundColor(xtb.v0(xtb.d6, this.H0));
        oz4Var.setOnClickListener(new View.OnClickListener(this) { // from class: kz4
            public final /* synthetic */ qz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                qz4 qz4Var = this.b;
                switch (b3) {
                    case 0:
                        if (qz4Var.u1 - qz4Var.v1 >= 0) {
                            pz4 pz4Var = qz4Var.A1;
                            if (pz4Var != null) {
                                pz4Var.b(qz4Var.n1.getTextWithEntities(), qz4Var.w1);
                                break;
                            }
                        } else {
                            ol.A3(qz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = qz4Var.w1;
                        qz4Var.w1 = !z;
                        qz4Var.p1.a(z, true);
                        break;
                    default:
                        qz4Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = xtb.Zc;
        jg4.w(textView, i2, stbVar, 1, 14.0f);
        textView.setText(pf6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        final byte b3 = 2;
        textView.setBackground(new uz9(textView, this.b, ol.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, tye.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        vub.X(textView2, i2, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(pf6.M0(2131749684, null));
        frameLayout.addView(textView2, tye.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        di2 di2Var = new di2(18, stbVar, context);
        this.p1 = di2Var;
        di2Var.getCheckBoxBase().j(true);
        di2Var.getCheckBoxBase().e = 0.9f;
        di2Var.b(i2, i2, xtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(!this.w1, false);
        t0bVar.getLayout().V = new jz4(this, b);
        t0bVar.getLayout().U = new jz4(this, b3);
        di2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(di2Var, tye.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new uz9(frameLayout, this.b, ol.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: kz4
            public final /* synthetic */ qz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                qz4 qz4Var = this.b;
                switch (b32) {
                    case 0:
                        if (qz4Var.u1 - qz4Var.v1 >= 0) {
                            pz4 pz4Var = qz4Var.A1;
                            if (pz4Var != null) {
                                pz4Var.b(qz4Var.n1.getTextWithEntities(), qz4Var.w1);
                                break;
                            }
                        } else {
                            ol.A3(qz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = qz4Var.w1;
                        qz4Var.w1 = !z;
                        qz4Var.p1.a(z, true);
                        break;
                    default:
                        qz4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, tye.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        uz9 uz9Var = new uz9(imageView, this.b, ol.M(16.0f), z0("paintChatActionBackground"));
        int M5 = ol.M(32.0f);
        int M6 = ol.M(32.0f);
        Matrix matrix = rl0.a;
        imageView.setBackground(new ql0(M5, M6, uz9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: kz4
            public final /* synthetic */ qz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                qz4 qz4Var = this.b;
                switch (b32) {
                    case 0:
                        if (qz4Var.u1 - qz4Var.v1 >= 0) {
                            pz4 pz4Var = qz4Var.A1;
                            if (pz4Var != null) {
                                pz4Var.b(qz4Var.n1.getTextWithEntities(), qz4Var.w1);
                                break;
                            }
                        } else {
                            ol.A3(qz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = qz4Var.w1;
                        qz4Var.w1 = !z;
                        qz4Var.p1.a(z, true);
                        break;
                    default:
                        qz4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, tye.e(56, 56, 53));
        e5f.b(frameLayout, 0.05f, 1.2f);
        e5f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        iw3 iw3Var = new iw3(this, (byte) 27);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup3, iw3Var);
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override // ky0
    public final void E() {
        super.E();
        this.n1.g1();
    }

    @Override // ky0
    public final void i0() {
        n0(false);
        sy syVar = new sy(this, (byte) 10);
        by0 by0Var = this.c;
        t31.a(by0Var, syVar);
        hk5 hk5Var = hk5.s;
        if (hk5Var.c()) {
            hk5Var.b();
            TLObject b2 = zg7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.y1.title);
            sb.append(" #");
            new b41(by0Var, this.H0).V(Arrays.asList(b2), pf6.M0(2131749686, null), ol.T2(pf6.a0(null, null, 2131749688, uh3.t(b2), ny6.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            oz4 oz4Var = this.x1;
            if (oz4Var != null) {
                oz4Var.setScrimViewBackgroundColor(xtb.v0(xtb.d6, this.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        mz4 mz4Var = this.n1;
        if (mz4Var == null || !mz4Var.U0()) {
            super.onBackPressed();
        } else {
            mz4Var.N0(true);
        }
    }

    public final void y0() {
        o9d o9dVar = this.m1;
        int i = o9dVar.f(647).b;
        float M = ol.M(36.0f) + i;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + o9dVar.d() + ol.M(9.0f);
        int height = this.b.getHeight();
        t0b t0bVar = this.h1;
        FrameLayout frameLayout = this.o1;
        t0bVar.setTranslationY(Math.min(((M - (ol.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - t0bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - ol.M(14.0f)) - frameLayout.getHeight()) - ol.M(10.0f)) - t0bVar.getHeight()));
        t0bVar.invalidate();
        float y = t0bVar.getY() - ol.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + ol.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public final Paint z0(String str) {
        stb stbVar = this.H0;
        Paint e = stbVar != null ? stbVar.e("paintChatActionBackground") : null;
        return e != null ? e : xtb.T0("paintChatActionBackground");
    }
}
