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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f75 extends d01 {
    public boolean A1;
    public final d75 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public e75 E1;
    public boolean F1;
    public final kdb k1;
    public final r0f l1;
    public final fb5 m1;
    public final go0 n1;
    public final fqa o1;
    public final vd2 p1;
    public final p8f q1;
    public final b75 r1;
    public final FrameLayout s1;
    public final vk2 t1;
    public final TextView u1;
    public final ip v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public f75(Context context, bqd bqdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((bqd) null, context, true, true);
        qx1 qx1Var;
        this.l1 = new r0f();
        this.o1 = new fqa();
        final byte b = 0;
        p8f p8fVar = new p8f(new x65(this, b));
        this.q1 = p8fVar;
        this.A1 = true;
        an.T(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = wp7.w1(this.a).r4.U1.f();
        z65 z65Var = new z65(this, bqdVar);
        fb5 fb5Var = new fb5();
        this.m1 = fb5Var;
        go0 go0Var = new go0(fb5Var, fb5Var, fb5Var);
        this.n1 = go0Var;
        a75 a75Var = new a75(this, context, bqdVar);
        this.b = a75Var;
        int i = this.v0;
        a75Var.setPadding(i, 0, i, 0);
        tne tneVar = new tne(this.b);
        ViewGroup viewGroup = this.b;
        go0Var.h = tneVar;
        go0Var.i = viewGroup;
        f7f f7fVar = new f7f(this.c);
        ViewGroup viewGroup2 = this.b;
        p8fVar.H = f7fVar;
        p8fVar.I = viewGroup2;
        f7fVar.d.add(p8fVar);
        Drawable d = n29.d(null, this.a, j, fqd.I.o());
        this.x1 = d;
        a75Var.O(d);
        kdb kdbVar = new kdb(this.a, bqdVar, context);
        this.k1 = kdbVar;
        kdbVar.a(tL_starGiftUnique, aee.h(this.a).e(), null, oo6.M0(2131749593, null), false);
        kdbVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        kdbVar.setLayoutBackground(fqd.f0(an.M(18.0f), kdbVar, this.b, z65Var));
        a75Var.addView(kdbVar, hyg.e(-2, -2, 48));
        vd2 vd2Var = new vd2(context);
        this.p1 = vd2Var;
        vd2Var.setClipChildren(false);
        vd2Var.setWindowInsetsProvider(p8fVar);
        vd2Var.setInputIslandBubbleDrawable(go0Var.c(vd2Var, d0g.b(bqdVar), false));
        vd2Var.setUnderKeyboardBackgroundDrawable(go0Var.c(vd2Var, d0g.b(bqdVar), false));
        FrameLayout inputIslandBubbleContainer = vd2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = vd2Var.getInAppKeyboardBubbleContainer();
        b75 b75Var = new b75(this, an.v0(), a75Var);
        this.r1 = b75Var;
        b75Var.setInAppInsetsController(p8fVar);
        b75Var.setOverrideHint(oo6.M0(2131749598, null));
        b75Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        b75Var.a3 = !an.E && ((qx1Var = b75Var.H3) == null || !qx1Var.isInBubbleMode());
        b75Var.M1(false, false, false);
        b75Var.X1(true, false);
        b75Var.r2.setPadding(0, an.M(1.0f), an.M(20.0f), 0);
        b75Var.getSendButton().setAlpha(0.0f);
        b75Var.getEditField().setMaxLines(3);
        b75Var.setCustomWindowView(this.c);
        b75Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(b75Var, hyg.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(vd2Var.getFadeView(), hyg.c(-1.0f, -1));
        this.b.addView(vd2Var, hyg.c(-1.0f, -1));
        b75Var.setDelegate(new c75(this, tL_starGiftUnique));
        o02 o02Var = b75Var.I0;
        vy1 vy1Var = new vy1(b);
        InputFilter[] filters = o02Var.getFilters();
        if (filters == null) {
            o02Var.setFilters(new InputFilter[]{vy1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = vy1Var;
            o02Var.setFilters(inputFilterArr);
        }
        ip ipVar = new ip(context, false, false, false);
        this.v1 = ipVar;
        ipVar.setAllowCancel(true);
        ipVar.setScaleProperty(0.6f);
        ipVar.setVisibility(8);
        ipVar.setTextSize(an.M(15.0f));
        hrd.U(ipVar, fqd.s6, bqdVar);
        ipVar.setTypeface(an.o());
        ipVar.setGravity(17);
        this.b.addView(ipVar, hyg.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        d75 d75Var = new d75(R.drawable.send_plane_24, bqdVar, context, false);
        this.B1 = d75Var;
        int M = an.M(38.0f);
        int M2 = an.M(38.0f);
        d75Var.O = M;
        d75Var.P = M2;
        float M3 = an.M(6.0f);
        float M4 = an.M(8.0f);
        d75Var.S = M3;
        d75Var.T = M4;
        d75Var.w0 = true;
        this.b.addView(d75Var, hyg.e(q28.u1, 54, 85));
        d75Var.setScrimViewBackgroundColor(fqd.u0(fqd.X5, this.K0));
        d75Var.setOnClickListener(new View.OnClickListener(this) { // from class: y65
            public final /* synthetic */ f75 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                f75 f75Var = this.b;
                switch (b2) {
                    case 0:
                        if (f75Var.y1 - f75Var.z1 >= 0) {
                            e75 e75Var = f75Var.E1;
                            if (e75Var != null) {
                                e75Var.a(f75Var.r1.getTextWithEntities(), f75Var.A1);
                                break;
                            }
                        } else {
                            an.E3(f75Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f75Var.A1;
                        f75Var.A1 = !z;
                        f75Var.t1.a(z, true);
                        break;
                    default:
                        f75Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = fqd.Tc;
        jl4.w(textView, i2, bqdVar, 1, 14.0f);
        textView.setText(oo6.M0(2131749594, null));
        textView.setGravity(17);
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        final byte b2 = 2;
        textView.setBackground(fqd.f0(an.M(23.0f) / 2, textView, this.b, z65Var));
        this.b.addView(textView, hyg.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        hrd.X(textView2, i2, bqdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setText(oo6.M0(2131749595, null));
        frameLayout.addView(textView2, hyg.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        vk2 vk2Var = new vk2(18, bqdVar, context);
        this.t1 = vk2Var;
        vk2Var.getCheckBoxBase().j(true);
        vk2Var.getCheckBoxBase().e = 0.9f;
        vk2Var.b(i2, i2, fqd.e7);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(!this.A1, false);
        kdbVar.getLayout().V = new x65(this, (byte) 1);
        kdbVar.getLayout().U = new x65(this, b2);
        vk2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(vk2Var, hyg.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(fqd.f0(an.M(16.0f), frameLayout, this.b, z65Var));
        final byte b3 = 1;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: y65
            public final /* synthetic */ f75 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                f75 f75Var = this.b;
                switch (b22) {
                    case 0:
                        if (f75Var.y1 - f75Var.z1 >= 0) {
                            e75 e75Var = f75Var.E1;
                            if (e75Var != null) {
                                e75Var.a(f75Var.r1.getTextWithEntities(), f75Var.A1);
                                break;
                            }
                        } else {
                            an.E3(f75Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f75Var.A1;
                        f75Var.A1 = !z;
                        f75Var.t1.a(z, true);
                        break;
                    default:
                        f75Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, hyg.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        hba f0 = fqd.f0(an.M(16.0f), imageView, this.b, z65Var);
        int M5 = an.M(32.0f);
        int M6 = an.M(32.0f);
        Matrix matrix = rn0.a;
        imageView.setBackground(new qn0(M5, M6, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: y65
            public final /* synthetic */ f75 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                f75 f75Var = this.b;
                switch (b22) {
                    case 0:
                        if (f75Var.y1 - f75Var.z1 >= 0) {
                            e75 e75Var = f75Var.E1;
                            if (e75Var != null) {
                                e75Var.a(f75Var.r1.getTextWithEntities(), f75Var.A1);
                                break;
                            }
                        } else {
                            an.E3(f75Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f75Var.A1;
                        f75Var.A1 = !z;
                        f75Var.t1.a(z, true);
                        break;
                    default:
                        f75Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, hyg.e(56, 56, 53));
        y4h.b(frameLayout, 0.05f, 1.2f);
        y4h.a(imageView);
        ViewGroup viewGroup3 = this.b;
        s55 s55Var = new s55((Object) this, (byte) 1);
        WeakHashMap weakHashMap = dme.a;
        vle.i(viewGroup3, s55Var);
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
        p51.a(uz0Var, i00Var);
        ns5 ns5Var = ns5.s;
        if (ns5Var.c()) {
            ns5Var.b();
            TLObject f2 = wp7.w1(this.a).f2(this.D1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.C1.title);
            sb.append(" #");
            new w51(uz0Var, this.K0).V(Arrays.asList(f2), oo6.M0(2131749597, null), an.X2(oo6.a0(null, null, 2131749599, cm3.t(f2), cz6.l(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            d75 d75Var = this.B1;
            if (d75Var != null) {
                d75Var.setScrimViewBackgroundColor(fqd.u0(fqd.X5, this.K0));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        b75 b75Var = this.r1;
        if (b75Var == null || !b75Var.Z0()) {
            super.onBackPressed();
        } else {
            b75Var.Q0(true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0() {
        p8f p8fVar = this.q1;
        int i = p8fVar.f(647).b;
        float M = an.M(36.0f) + i;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + p8fVar.d() + an.M(9.0f);
        int height = this.b.getHeight();
        kdb kdbVar = this.k1;
        FrameLayout frameLayout = this.s1;
        kdbVar.setTranslationY(Math.min(((M - (an.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - kdbVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - an.M(14.0f)) - frameLayout.getHeight()) - an.M(10.0f)) - kdbVar.getHeight()));
        kdbVar.invalidate();
        float y = kdbVar.getY() - an.M(33.0f);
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
