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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class b19 extends Dialog {
    public final RectF E;
    public final w25 F;
    public final im0 G;
    public Bitmap H;
    public eu5 I;
    public float J;
    public float K;
    public boolean L;
    public final no3 M;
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
    public final sx8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final z09 h;
    public final a19 n;
    public final kxc r;
    public final dzc s;
    public final rw8 w;
    public final TextView x;
    public final Paint y;

    public b19(final e eVar, sx8 sx8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        int i;
        RectF rectF = new RectF();
        this.f = rectF;
        byte b = 3;
        this.y = new Paint(3);
        this.E = new RectF();
        w25 w25Var = new w25();
        this.F = w25Var;
        this.I = eu5.e;
        this.M = new no3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = sx8Var;
        final byte b2 = 1;
        final byte b3 = 0;
        boolean z = user != null && user.id == xgc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !yg7.s1(eVar.getCurrentAccount()).l4.w0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        sx8Var.getLocationOnScreen(new int[2]);
        rectF.set(sx8Var.w);
        rectF.offset(r14[0], r14[1]);
        ol.T(getWindow());
        z09 z09Var = new z09(this, getContext());
        this.h = z09Var;
        a19 a19Var = new a19(this, getContext());
        this.n = a19Var;
        a19Var.setAlpha(0.0f);
        z09Var.addView(a19Var, sye.c(-1.0f, -1));
        z09Var.setClipChildren(false);
        z09Var.setClipToPadding(false);
        z09Var.setOnClickListener(new ws8(this, b));
        h48 h48Var = new h48((Object) this, (byte) 20);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z09Var, h48Var);
        kxc kxcVar = new kxc(getContext());
        this.r = kxcVar;
        kxcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = lhc.r(user);
        Locale locale = Locale.ROOT;
        kxcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            kxcVar.setCardNumber(kxc.d(cardVar.address.toUpperCase(locale)));
        }
        kxcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            kxcVar.P.c(q, false, true);
        }
        kxcVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: y09
            public final /* synthetic */ b19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                b19 b19Var = this.b;
                switch (b4) {
                    case 0:
                        if (!b19Var.S) {
                            if (!b19Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    xwc.P0(b19Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !b19Var.c ? null : new ab8((Object) b19Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                xwc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), b19Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!b19Var.S) {
                            if (b19Var.e) {
                                b19Var.V = new mx8(eVar2, (byte) 22);
                            } else if (b19Var.d) {
                                b19Var.V = new mx8(eVar2, (byte) 23);
                            } else if (b19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                b19Var.V = new v09(eVar2, cardVar2, (byte) 1);
                            }
                            b19Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        kxcVar.setOnClickListener(new v10(b2));
        kxcVar.setAlpha(0.0f);
        z09Var.addView(kxcVar, sye.c(-2.0f, -2));
        dzc dzcVar = new dzc(eVar, kxcVar, null, cardVar);
        this.s = dzcVar;
        z09Var.addView(dzcVar, sye.c(-1.0f, -1));
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.G = im0Var;
        im0Var.h = new yoc(z09Var);
        im0Var.i = z09Var;
        rw8 rw8Var = new rw8(getContext());
        this.w = rw8Var;
        gm0 c = im0Var.c(rw8Var, new zl0(wtb.d6, eVar.getResourceProvider()), false);
        c.r(ol.M(8.0f));
        c.s(ol.M(22.0f));
        rw8Var.setBackground(c);
        d5f.b(rw8Var, 0.02f, 1.2f);
        a61 a61Var = new a61(eVar.getResourceProvider(), getContext(), true);
        a61Var.setUseWrapContent(true);
        a61Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        a61Var.setRoundRadius(19);
        CharSequence M0 = of6.M0(z ? 2131742678 : z2 ? 2131742634 : 2131749022, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            mo2 mo2Var = new mo2(R.drawable.mini_gram_24, 0);
            mo2Var.c(ol.M(20.0f));
            i = -1;
            mo2Var.y = -1;
            append.setSpan(mo2Var, 0, 1, 33);
            a61Var.i(append, false, true);
        } else {
            a61Var.i(M0, false, true);
            i = -1;
        }
        a61Var.setStateListAnimator(null);
        rw8Var.addView(a61Var, sye.e(-2, i, 17));
        rw8Var.setContentDescription(M0);
        rw8Var.setOnClickListener(new View.OnClickListener(this) { // from class: y09
            public final /* synthetic */ b19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                b19 b19Var = this.b;
                switch (b4) {
                    case 0:
                        if (!b19Var.S) {
                            if (!b19Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    xwc.P0(b19Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !b19Var.c ? null : new ab8((Object) b19Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                xwc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), b19Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!b19Var.S) {
                            if (b19Var.e) {
                                b19Var.V = new mx8(eVar2, (byte) 22);
                            } else if (b19Var.d) {
                                b19Var.V = new mx8(eVar2, (byte) 23);
                            } else if (b19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                b19Var.V = new v09(eVar2, cardVar2, (byte) 1);
                            }
                            b19Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        rw8Var.setAlpha(0.0f);
        rw8Var.setVisibility(c() ? 0 : 8);
        z09Var.addView(rw8Var, sye.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setLineSpacing(ol.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(of6.M0(2131742660, null));
        } else if (user != null) {
            String k = lhc.k(user, true);
            textView.setText(ek5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? of6.a0(null, null, 2131742662, k) : of6.a0(null, null, 2131742663, k, c.x(kxc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        z09Var.addView(textView, sye.e(-2, -2, 49));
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
        kxc kxcVar = this.r;
        kxcVar.getClass();
        kxcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new w09(this, (byte) 1));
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
        ol.d3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = wtb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            z09 z09Var = this.h;
            if (z09Var.getWidth() > 0 && z09Var.getHeight() > 0) {
                o = ol.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) z09Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) z09Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(wtb.p1(0.41f, o ? -1 : -16777216));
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
        float interpolation = j63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = j63.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        kxc kxcVar = this.r;
        float width = kxcVar.getWidth();
        float height = kxcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = ol.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float S12 = ol.S1(centerX, kxcVar.getLeft() + f4, f);
        float S13 = ol.S1((f3 * interpolation) + (f2 - (f3 / 2.0f)), kxcVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - S12;
        float f9 = f2 - S13;
        float f10 = (((sin * f9) + (cos * f8)) / S1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / S1) + f5;
        float S14 = ol.S1(f10, f4, interpolation2);
        float S15 = ol.S1(f11, f5, interpolation2);
        float f12 = S14 - f4;
        float f13 = S15 - f5;
        kxcVar.setPivotX(S14);
        kxcVar.setPivotY(S15);
        kxcVar.setScaleX(S1);
        kxcVar.setScaleY(S1);
        kxcVar.setRotation(f7);
        kxcVar.setRotationX(35.0f * f6);
        kxcVar.setTranslationX((((cos * f12) - (sin * f13)) * S1) + ((S12 - kxcVar.getLeft()) - S14));
        kxcVar.setTranslationY(cq1.g(cos, f13, sin * f12, S1, (S13 - kxcVar.getTop()) - S15));
        kxcVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        kxcVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        rw8 rw8Var = this.w;
        rw8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-ol.M(8.0f)) * f14);
        rw8Var.setTranslationY(ol.M(16.0f) * f14);
        rw8Var.setScaleX(ol.S1(0.8f, 1.0f, interpolation2));
        rw8Var.setScaleY(ol.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        z09 z09Var = this.h;
        setContentView(z09Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = ds7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        z09Var.setSystemUiVisibility(1792);
        ol.k3(z09Var, !wtb.I.o());
        ol.o3(window, !wtb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ol.L1(getContext())) {
            vz9.d(new qn8(this, (byte) 6));
            super.show();
            WeakHashMap weakHashMap = jnc.a;
            zmc.c(this.h);
        }
    }
}
