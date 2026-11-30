// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class hz8 extends Dialog {
    public final RectF E;
    public final f15 F;
    public final ll0 G;
    public Bitmap H;
    public os5 I;
    public float J;
    public float K;
    public boolean L;
    public final cn3 M;
    public final RectF N;
    public final RectF O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public float R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Runnable V;
    public final int[] W;
    public final e a;
    public final yv8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final fz8 h;
    public final gz8 n;
    public final lvc r;
    public final dxc s;
    public final xu8 w;
    public final TextView x;
    public final Paint y;

    public hz8(final e eVar, yv8 yv8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        int i;
        RectF rectF = new RectF();
        this.f = rectF;
        byte b = 3;
        this.y = new Paint(3);
        this.E = new RectF();
        f15 f15Var = new f15();
        this.F = f15Var;
        this.I = os5.e;
        this.M = new cn3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = yv8Var;
        final byte b2 = 1;
        final byte b3 = 0;
        boolean z = user != null && user.id == wec.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !ef7.s1(eVar.getCurrentAccount()).l4.v0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        yv8Var.getLocationOnScreen(new int[2]);
        rectF.set(yv8Var.w);
        rectF.offset(r14[0], r14[1]);
        hl.T(getWindow());
        fz8 fz8Var = new fz8(this, getContext());
        this.h = fz8Var;
        gz8 gz8Var = new gz8(this, getContext());
        this.n = gz8Var;
        gz8Var.setAlpha(0.0f);
        fz8Var.addView(gz8Var, rwe.c(-1.0f, -1));
        fz8Var.setClipChildren(false);
        fz8Var.setClipToPadding(false);
        fz8Var.setOnClickListener(new cr8(this, b));
        o28 o28Var = new o28((Object) this, (byte) 20);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(fz8Var, o28Var);
        lvc lvcVar = new lvc(getContext());
        this.r = lvcVar;
        lvcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = jfc.r(user);
        Locale locale = Locale.ROOT;
        lvcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            lvcVar.setCardNumber(lvc.d(cardVar.address.toUpperCase(locale)));
        }
        lvcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            lvcVar.P.c(q, false, true);
        }
        lvcVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: ez8
            public final /* synthetic */ hz8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                hz8 hz8Var = this.b;
                switch (b4) {
                    case 0:
                        if (!hz8Var.S) {
                            if (!hz8Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    zuc.O0(hz8Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !hz8Var.c ? null : new h98((Object) hz8Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                zuc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), hz8Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!hz8Var.S) {
                            if (hz8Var.e) {
                                hz8Var.V = new sv8(eVar2, (byte) 22);
                            } else if (hz8Var.d) {
                                hz8Var.V = new sv8(eVar2, (byte) 23);
                            } else if (hz8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                hz8Var.V = new bz8(eVar2, cardVar2, (byte) 1);
                            }
                            hz8Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        lvcVar.setOnClickListener(new x00(b2));
        lvcVar.setAlpha(0.0f);
        fz8Var.addView(lvcVar, rwe.c(-2.0f, -2));
        dxc dxcVar = new dxc(eVar, lvcVar, null, cardVar);
        this.s = dxcVar;
        fz8Var.addView(dxcVar, rwe.c(-1.0f, -1));
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.G = ll0Var;
        ll0Var.h = new xmc(fz8Var);
        ll0Var.i = fz8Var;
        xu8 xu8Var = new xu8(getContext());
        this.w = xu8Var;
        jl0 c = ll0Var.c(xu8Var, new cl0(xrb.d6, eVar.getResourceProvider()), false);
        c.r(hl.M(8.0f));
        c.s(hl.M(22.0f));
        xu8Var.setBackground(c);
        c3f.b(xu8Var, 0.02f, 1.2f);
        d51 d51Var = new d51(eVar.getResourceProvider(), getContext(), true);
        d51Var.setUseWrapContent(true);
        d51Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        d51Var.setRoundRadius(19);
        CharSequence M0 = xd6.M0(z ? 2131742684 : z2 ? 2131742640 : 2131749022, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            gn2 gn2Var = new gn2(R.drawable.mini_gram_24, 0);
            gn2Var.c(hl.M(20.0f));
            i = -1;
            gn2Var.y = -1;
            append.setSpan(gn2Var, 0, 1, 33);
            d51Var.i(append, false, true);
        } else {
            d51Var.i(M0, false, true);
            i = -1;
        }
        d51Var.setStateListAnimator(null);
        xu8Var.addView(d51Var, rwe.e(-2, i, 17));
        xu8Var.setContentDescription(M0);
        xu8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ez8
            public final /* synthetic */ hz8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                hz8 hz8Var = this.b;
                switch (b4) {
                    case 0:
                        if (!hz8Var.S) {
                            if (!hz8Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    zuc.O0(hz8Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !hz8Var.c ? null : new h98((Object) hz8Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                zuc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), hz8Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!hz8Var.S) {
                            if (hz8Var.e) {
                                hz8Var.V = new sv8(eVar2, (byte) 22);
                            } else if (hz8Var.d) {
                                hz8Var.V = new sv8(eVar2, (byte) 23);
                            } else if (hz8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                hz8Var.V = new bz8(eVar2, cardVar2, (byte) 1);
                            }
                            hz8Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        xu8Var.setAlpha(0.0f);
        xu8Var.setVisibility(c() ? 0 : 8);
        fz8Var.addView(xu8Var, rwe.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setLineSpacing(hl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(xd6.M0(2131742666, null));
        } else if (user != null) {
            String k = jfc.k(user, true);
            textView.setText(ni5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? xd6.a0(null, null, 2131742668, k) : xd6.a0(null, null, 2131742669, k, c.x(lvc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        fz8Var.addView(textView, rwe.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (f != 1.0f) {
            z = false;
        } else {
            if (this.U) {
                return;
            }
            this.U = true;
            z = true;
        }
        this.L = z;
        lvc lvcVar = this.r;
        lvcVar.getClass();
        lvcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new cz8(this, (byte) 1));
        this.P.addListener(new t7(this, f, (byte) 5));
        this.P.start();
    }

    public final void b() {
        if (this.T) {
            return;
        }
        this.T = true;
        this.r.setLayerType(0, null);
        this.b.setEjectProgress(0.0f);
        super.dismiss();
        this.s.p();
        this.F.a(null);
        this.H = null;
        if (this.V == null || this.a.getParentActivity() == null) {
            return;
        }
        Runnable runnable = this.V;
        this.V = null;
        hl.d3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = xrb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            fz8 fz8Var = this.h;
            if (fz8Var.getWidth() > 0 && fz8Var.getHeight() > 0) {
                o = hl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) fz8Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) fz8Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(xrb.p1(0.41f, o ? -1 : -16777216));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.T || this.S) {
            return;
        }
        this.S = true;
        ValueAnimator valueAnimator = this.Q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.w.setEnabled(false);
        if (!this.h.isAttachedToWindow() || this.J == 0.0f) {
            b();
        } else {
            a(0.0f);
        }
    }

    public final void e() {
        float f;
        float interpolation = v43.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = v43.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        lvc lvcVar = this.r;
        float width = lvcVar.getWidth();
        float height = lvcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = hl.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float S12 = hl.S1(centerX, lvcVar.getLeft() + f4, f);
        float S13 = hl.S1((f3 * interpolation) + (f2 - (f3 / 2.0f)), lvcVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - S12;
        float f9 = f2 - S13;
        float f10 = (((sin * f9) + (cos * f8)) / S1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / S1) + f5;
        float S14 = hl.S1(f10, f4, interpolation2);
        float S15 = hl.S1(f11, f5, interpolation2);
        float f12 = S14 - f4;
        float f13 = S15 - f5;
        lvcVar.setPivotX(S14);
        lvcVar.setPivotY(S15);
        lvcVar.setScaleX(S1);
        lvcVar.setScaleY(S1);
        lvcVar.setRotation(f7);
        lvcVar.setRotationX(35.0f * f6);
        lvcVar.setTranslationX((((cos * f12) - (sin * f13)) * S1) + ((S12 - lvcVar.getLeft()) - S14));
        lvcVar.setTranslationY(dp1.g(cos, f13, sin * f12, S1, (S13 - lvcVar.getTop()) - S15));
        lvcVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        lvcVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        xu8 xu8Var = this.w;
        xu8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-hl.M(8.0f)) * f14);
        xu8Var.setTranslationY(hl.M(16.0f) * f14);
        xu8Var.setScaleX(hl.S1(0.8f, 1.0f, interpolation2));
        xu8Var.setScaleY(hl.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fz8 fz8Var = this.h;
        setContentView(fz8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = lq7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        fz8Var.setSystemUiVisibility(1792);
        hl.k3(fz8Var, !xrb.I.o());
        hl.o3(window, !xrb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (hl.L1(getContext())) {
            dy9.d(new wl8(this, (byte) 6));
            super.show();
            WeakHashMap weakHashMap = hlc.a;
            xkc.c(this.h);
        }
    }
}
