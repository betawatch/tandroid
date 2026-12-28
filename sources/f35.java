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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f35 extends dz0 {
    public boolean A1;
    public final d35 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public e35 E1;
    public boolean F1;
    public final f3b k1;
    public final rsf l1;
    public final e75 m1;
    public final kn0 n1;
    public final bha o1;
    public final tb2 p1;
    public final o0g q1;
    public final b35 r1;
    public final FrameLayout s1;
    public final ji2 t1;
    public final TextView u1;
    public final vo v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public f35(Context context, wie wieVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((wie) null, context, true, true);
        yv1 yv1Var;
        this.l1 = new rsf();
        this.o1 = new bha();
        final byte b = 0;
        o0g o0gVar = new o0g(new x25(this, b));
        this.q1 = o0gVar;
        this.A1 = true;
        nm.T(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = gj7.w1(this.a).r4.U1.f();
        z25 z25Var = new z25(this, wieVar);
        e75 e75Var = new e75();
        this.m1 = e75Var;
        kn0 kn0Var = new kn0(e75Var, e75Var, e75Var);
        this.n1 = kn0Var;
        a35 a35Var = new a35(this, context, wieVar);
        this.b = a35Var;
        int i = this.v0;
        a35Var.setPadding(i, 0, i, 0);
        wff wffVar = new wff(this.b);
        ViewGroup viewGroup = this.b;
        kn0Var.h = wffVar;
        kn0Var.i = viewGroup;
        ezf ezfVar = new ezf(this.c);
        ViewGroup viewGroup2 = this.b;
        o0gVar.H = ezfVar;
        o0gVar.I = viewGroup2;
        ezfVar.d.add(o0gVar);
        Drawable d = av8.d(null, this.a, j, aje.I.o());
        this.x1 = d;
        a35Var.O(d);
        f3b f3bVar = new f3b(this.a, wieVar, context);
        this.k1 = f3bVar;
        f3bVar.a(tL_starGiftUnique, b6f.h(this.a).e(), null, ki6.M0(2131749593, null), false);
        f3bVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        f3bVar.setLayoutBackground(aje.f0(nm.M(18.0f), f3bVar, this.b, z25Var));
        a35Var.addView(f3bVar, nqh.e(-2, -2, 48));
        tb2 tb2Var = new tb2(context);
        this.p1 = tb2Var;
        tb2Var.setClipChildren(false);
        tb2Var.setWindowInsetsProvider(o0gVar);
        tb2Var.setInputIslandBubbleDrawable(kn0Var.c(tb2Var, ksg.b(wieVar), false));
        tb2Var.setUnderKeyboardBackgroundDrawable(kn0Var.c(tb2Var, ksg.b(wieVar), false));
        FrameLayout inputIslandBubbleContainer = tb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = tb2Var.getInAppKeyboardBubbleContainer();
        b35 b35Var = new b35(this, nm.v0(), a35Var);
        this.r1 = b35Var;
        b35Var.setInAppInsetsController(o0gVar);
        b35Var.setOverrideHint(ki6.M0(2131749598, null));
        b35Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        b35Var.a3 = !nm.E && ((yv1Var = b35Var.H3) == null || !yv1Var.isInBubbleMode());
        b35Var.M1(false, false, false);
        b35Var.X1(true, false);
        b35Var.r2.setPadding(0, nm.M(1.0f), nm.M(20.0f), 0);
        b35Var.getSendButton().setAlpha(0.0f);
        b35Var.getEditField().setMaxLines(3);
        b35Var.setCustomWindowView(this.c);
        b35Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(b35Var, nqh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(tb2Var.getFadeView(), nqh.c(-1.0f, -1));
        this.b.addView(tb2Var, nqh.c(-1.0f, -1));
        b35Var.setDelegate(new c35(this, tL_starGiftUnique));
        uy1 uy1Var = b35Var.I0;
        cx1 cx1Var = new cx1(b);
        InputFilter[] filters = uy1Var.getFilters();
        if (filters == null) {
            uy1Var.setFilters(new InputFilter[]{cx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = cx1Var;
            uy1Var.setFilters(inputFilterArr);
        }
        vo voVar = new vo(context, false, false, false);
        this.v1 = voVar;
        voVar.setAllowCancel(true);
        voVar.setScaleProperty(0.6f);
        voVar.setVisibility(8);
        voVar.setTextSize(nm.M(15.0f));
        cke.U(voVar, aje.s6, wieVar);
        voVar.setTypeface(nm.o());
        voVar.setGravity(17);
        this.b.addView(voVar, nqh.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        d35 d35Var = new d35(R.drawable.send_plane_24, wieVar, context, false);
        this.B1 = d35Var;
        int M = nm.M(38.0f);
        int M2 = nm.M(38.0f);
        d35Var.O = M;
        d35Var.P = M2;
        float M3 = nm.M(6.0f);
        float M4 = nm.M(8.0f);
        d35Var.S = M3;
        d35Var.T = M4;
        d35Var.w0 = true;
        this.b.addView(d35Var, nqh.e(yv7.u1, 54, 85));
        d35Var.setScrimViewBackgroundColor(aje.u0(aje.X5, this.K0));
        d35Var.setOnClickListener(new View.OnClickListener(this) { // from class: y25
            public final /* synthetic */ f35 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                f35 f35Var = this.b;
                switch (b2) {
                    case 0:
                        if (f35Var.y1 - f35Var.z1 >= 0) {
                            e35 e35Var = f35Var.E1;
                            if (e35Var != null) {
                                e35Var.b(f35Var.r1.getTextWithEntities(), f35Var.A1);
                                break;
                            }
                        } else {
                            nm.E3(f35Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f35Var.A1;
                        f35Var.A1 = !z;
                        f35Var.t1.a(z, true);
                        break;
                    default:
                        f35Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = aje.Tc;
        rh4.w(textView, i2, wieVar, 1, 14.0f);
        textView.setText(ki6.M0(2131749594, null));
        textView.setGravity(17);
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        final byte b2 = 2;
        textView.setBackground(aje.f0(nm.M(23.0f) / 2, textView, this.b, z25Var));
        this.b.addView(textView, nqh.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        cke.X(textView2, i2, wieVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setText(ki6.M0(2131749595, null));
        frameLayout.addView(textView2, nqh.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        ji2 ji2Var = new ji2(18, wieVar, context);
        this.t1 = ji2Var;
        ji2Var.getCheckBoxBase().j(true);
        ji2Var.getCheckBoxBase().e = 0.9f;
        ji2Var.b(i2, i2, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(!this.A1, false);
        f3bVar.getLayout().V = new x25(this, (byte) 1);
        f3bVar.getLayout().U = new x25(this, b2);
        ji2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(ji2Var, nqh.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(aje.f0(nm.M(16.0f), frameLayout, this.b, z25Var));
        final byte b3 = 1;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: y25
            public final /* synthetic */ f35 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                f35 f35Var = this.b;
                switch (b22) {
                    case 0:
                        if (f35Var.y1 - f35Var.z1 >= 0) {
                            e35 e35Var = f35Var.E1;
                            if (e35Var != null) {
                                e35Var.b(f35Var.r1.getTextWithEntities(), f35Var.A1);
                                break;
                            }
                        } else {
                            nm.E3(f35Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f35Var.A1;
                        f35Var.A1 = !z;
                        f35Var.t1.a(z, true);
                        break;
                    default:
                        f35Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, nqh.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        o2a f0 = aje.f0(nm.M(16.0f), imageView, this.b, z25Var);
        int M5 = nm.M(32.0f);
        int M6 = nm.M(32.0f);
        Matrix matrix = vm0.a;
        imageView.setBackground(new um0(M5, M6, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: y25
            public final /* synthetic */ f35 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                f35 f35Var = this.b;
                switch (b22) {
                    case 0:
                        if (f35Var.y1 - f35Var.z1 >= 0) {
                            e35 e35Var = f35Var.E1;
                            if (e35Var != null) {
                                e35Var.b(f35Var.r1.getTextWithEntities(), f35Var.A1);
                                break;
                            }
                        } else {
                            nm.E3(f35Var.v1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = f35Var.A1;
                        f35Var.A1 = !z;
                        f35Var.t1.a(z, true);
                        break;
                    default:
                        f35Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, nqh.e(56, 56, 53));
        cxh.b(frameLayout, 0.05f, 1.2f);
        cxh.a(imageView);
        ViewGroup viewGroup3 = this.b;
        s15 s15Var = new s15((Object) this, (byte) 1);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(viewGroup3, s15Var);
    }

    public final void A0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override // dz0
    public final void C() {
        super.C();
        this.r1.m1();
    }

    @Override // dz0
    public final void j0() {
        o0(false);
        tz tzVar = new tz(this, (byte) 12);
        uy0 uy0Var = this.c;
        n41.a(uy0Var, tzVar);
        an5 an5Var = an5.s;
        if (an5Var.c()) {
            an5Var.b();
            TLObject f2 = gj7.w1(this.a).f2(this.D1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.C1.title);
            sb.append(" #");
            new u41(uy0Var, this.K0).V(Arrays.asList(f2), ki6.M0(2131749597, null), nm.X2(ki6.a0(null, null, 2131749599, fj3.t(f2), ss6.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            d35 d35Var = this.B1;
            if (d35Var != null) {
                d35Var.setScrimViewBackgroundColor(aje.u0(aje.X5, this.K0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        b35 b35Var = this.r1;
        if (b35Var == null || !b35Var.Z0()) {
            super.onBackPressed();
        } else {
            b35Var.Q0(true);
        }
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        o0g o0gVar = this.q1;
        int i = o0gVar.f(647).b;
        float M = nm.M(36.0f) + i;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + o0gVar.d() + nm.M(9.0f);
        int height = this.b.getHeight();
        f3b f3bVar = this.k1;
        FrameLayout frameLayout = this.s1;
        f3bVar.setTranslationY(Math.min(((M - (nm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - f3bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - nm.M(14.0f)) - frameLayout.getHeight()) - nm.M(10.0f)) - f3bVar.getHeight()));
        f3bVar.invalidate();
        float y = f3bVar.getY() - nm.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + nm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }
}
