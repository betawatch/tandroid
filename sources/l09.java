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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class l09 extends Dialog {
    public final RectF E;
    public final c25 F;
    public final wl0 G;
    public Bitmap H;
    public kt5 I;
    public float J;
    public float K;
    public boolean L;
    public final un3 M;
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
    public final cx8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final j09 h;
    public final k09 n;
    public final pwc r;
    public final iyc s;
    public final bw8 w;
    public final TextView x;
    public final Paint y;

    public l09(final e eVar, cx8 cx8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        int i;
        RectF rectF = new RectF();
        this.f = rectF;
        byte b = 3;
        this.y = new Paint(3);
        this.E = new RectF();
        c25 c25Var = new c25();
        this.F = c25Var;
        this.I = kt5.e;
        this.M = new un3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = cx8Var;
        final byte b2 = 1;
        final byte b3 = 0;
        boolean z = user != null && user.id == dgc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !fg7.s1(eVar.getCurrentAccount()).l4.v0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        cx8Var.getLocationOnScreen(new int[2]);
        rectF.set(cx8Var.w);
        rectF.offset(r14[0], r14[1]);
        gl.T(getWindow());
        j09 j09Var = new j09(this, getContext());
        this.h = j09Var;
        k09 k09Var = new k09(this, getContext());
        this.n = k09Var;
        k09Var.setAlpha(0.0f);
        j09Var.addView(k09Var, vxe.c(-1.0f, -1));
        j09Var.setClipChildren(false);
        j09Var.setClipToPadding(false);
        j09Var.setOnClickListener(new is8(this, b));
        s38 s38Var = new s38((Object) this, (byte) 20);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(j09Var, s38Var);
        pwc pwcVar = new pwc(getContext());
        this.r = pwcVar;
        pwcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = rgc.r(user);
        Locale locale = Locale.ROOT;
        pwcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            pwcVar.setCardNumber(pwc.d(cardVar.address.toUpperCase(locale)));
        }
        pwcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            pwcVar.P.c(q, false, true);
        }
        pwcVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: i09
            public final /* synthetic */ l09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                l09 l09Var = this.b;
                switch (b4) {
                    case 0:
                        if (!l09Var.S) {
                            if (!l09Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    dwc.P0(l09Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !l09Var.c ? null : new la8((Object) l09Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                dwc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), l09Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!l09Var.S) {
                            if (l09Var.e) {
                                l09Var.V = new ww8(eVar2, (byte) 22);
                            } else if (l09Var.d) {
                                l09Var.V = new ww8(eVar2, (byte) 23);
                            } else if (l09Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                l09Var.V = new f09(eVar2, cardVar2, (byte) 1);
                            }
                            l09Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        pwcVar.setOnClickListener(new i10(b2));
        pwcVar.setAlpha(0.0f);
        j09Var.addView(pwcVar, vxe.c(-2.0f, -2));
        iyc iycVar = new iyc(eVar, pwcVar, null, cardVar);
        this.s = iycVar;
        j09Var.addView(iycVar, vxe.c(-1.0f, -1));
        wl0 wl0Var = new wl0(c25Var, c25Var, c25Var);
        this.G = wl0Var;
        wl0Var.h = new eoc(j09Var);
        wl0Var.i = j09Var;
        bw8 bw8Var = new bw8(getContext());
        this.w = bw8Var;
        ul0 c = wl0Var.c(bw8Var, new nl0(etb.d6, eVar.getResourceProvider()), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        bw8Var.setBackground(c);
        g4f.b(bw8Var, 0.02f, 1.2f);
        o51 o51Var = new o51(eVar.getResourceProvider(), getContext(), true);
        o51Var.setUseWrapContent(true);
        o51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        o51Var.setRoundRadius(19);
        CharSequence M0 = ue6.M0(z ? 2131742679 : z2 ? 2131742635 : 2131749022, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            zn2 zn2Var = new zn2(R.drawable.mini_gram_24, 0);
            zn2Var.c(gl.M(20.0f));
            i = -1;
            zn2Var.y = -1;
            append.setSpan(zn2Var, 0, 1, 33);
            o51Var.i(append, false, true);
        } else {
            o51Var.i(M0, false, true);
            i = -1;
        }
        o51Var.setStateListAnimator(null);
        bw8Var.addView(o51Var, vxe.e(-2, i, 17));
        bw8Var.setContentDescription(M0);
        bw8Var.setOnClickListener(new View.OnClickListener(this) { // from class: i09
            public final /* synthetic */ l09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                l09 l09Var = this.b;
                switch (b4) {
                    case 0:
                        if (!l09Var.S) {
                            if (!l09Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    dwc.P0(l09Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !l09Var.c ? null : new la8((Object) l09Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                dwc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), l09Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!l09Var.S) {
                            if (l09Var.e) {
                                l09Var.V = new ww8(eVar2, (byte) 22);
                            } else if (l09Var.d) {
                                l09Var.V = new ww8(eVar2, (byte) 23);
                            } else if (l09Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                l09Var.V = new f09(eVar2, cardVar2, (byte) 1);
                            }
                            l09Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        bw8Var.setAlpha(0.0f);
        bw8Var.setVisibility(c() ? 0 : 8);
        j09Var.addView(bw8Var, vxe.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ue6.M0(2131742661, null));
        } else if (user != null) {
            String k = rgc.k(user, true);
            textView.setText(kj5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? ue6.a0(null, null, 2131742663, k) : ue6.a0(null, null, 2131742664, k, c.x(pwc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        j09Var.addView(textView, vxe.e(-2, -2, 49));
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
        pwc pwcVar = this.r;
        pwcVar.getClass();
        pwcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new g09(this, (byte) 1));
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
        gl.d3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = etb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            j09 j09Var = this.h;
            if (j09Var.getWidth() > 0 && j09Var.getHeight() > 0) {
                o = gl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) j09Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) j09Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(etb.p1(0.41f, o ? -1 : -16777216));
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
        float interpolation = q53.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = q53.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        pwc pwcVar = this.r;
        float width = pwcVar.getWidth();
        float height = pwcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = gl.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float S12 = gl.S1(centerX, pwcVar.getLeft() + f4, f);
        float S13 = gl.S1((f3 * interpolation) + (f2 - (f3 / 2.0f)), pwcVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - S12;
        float f9 = f2 - S13;
        float f10 = (((sin * f9) + (cos * f8)) / S1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / S1) + f5;
        float S14 = gl.S1(f10, f4, interpolation2);
        float S15 = gl.S1(f11, f5, interpolation2);
        float f12 = S14 - f4;
        float f13 = S15 - f5;
        pwcVar.setPivotX(S14);
        pwcVar.setPivotY(S15);
        pwcVar.setScaleX(S1);
        pwcVar.setScaleY(S1);
        pwcVar.setRotation(f7);
        pwcVar.setRotationX(35.0f * f6);
        pwcVar.setTranslationX((((cos * f12) - (sin * f13)) * S1) + ((S12 - pwcVar.getLeft()) - S14));
        pwcVar.setTranslationY(pp1.g(cos, f13, sin * f12, S1, (S13 - pwcVar.getTop()) - S15));
        pwcVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        pwcVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        bw8 bw8Var = this.w;
        bw8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-gl.M(8.0f)) * f14);
        bw8Var.setTranslationY(gl.M(16.0f) * f14);
        bw8Var.setScaleX(gl.S1(0.8f, 1.0f, interpolation2));
        bw8Var.setScaleY(gl.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        j09 j09Var = this.h;
        setContentView(j09Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = or7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        j09Var.setSystemUiVisibility(1792);
        gl.k3(j09Var, !etb.I.o());
        gl.o3(window, !etb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            gz9.d(new cn8(this, (byte) 6));
            super.show();
            WeakHashMap weakHashMap = pmc.a;
            fmc.c(this.h);
        }
    }
}
