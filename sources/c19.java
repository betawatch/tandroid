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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class c19 extends Dialog {
    public final RectF E;
    public final x25 F;
    public final im0 G;
    public Bitmap H;
    public fu5 I;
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
    public final tx8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final a19 h;
    public final b19 n;
    public final lxc r;
    public final ezc s;
    public final sw8 w;
    public final TextView x;
    public final Paint y;

    public c19(final e eVar, tx8 tx8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        int i;
        RectF rectF = new RectF();
        this.f = rectF;
        byte b = 3;
        this.y = new Paint(3);
        this.E = new RectF();
        x25 x25Var = new x25();
        this.F = x25Var;
        this.I = fu5.e;
        this.M = new no3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = tx8Var;
        final byte b2 = 1;
        final byte b3 = 0;
        boolean z = user != null && user.id == ygc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !zg7.s1(eVar.getCurrentAccount()).l4.v0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        tx8Var.getLocationOnScreen(new int[2]);
        rectF.set(tx8Var.w);
        rectF.offset(r14[0], r14[1]);
        ol.T(getWindow());
        a19 a19Var = new a19(this, getContext());
        this.h = a19Var;
        b19 b19Var = new b19(this, getContext());
        this.n = b19Var;
        b19Var.setAlpha(0.0f);
        a19Var.addView(b19Var, tye.c(-1.0f, -1));
        a19Var.setClipChildren(false);
        a19Var.setClipToPadding(false);
        a19Var.setOnClickListener(new xs8(this, b));
        i48 i48Var = new i48((Object) this, (byte) 20);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(a19Var, i48Var);
        lxc lxcVar = new lxc(getContext());
        this.r = lxcVar;
        lxcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = mhc.r(user);
        Locale locale = Locale.ROOT;
        lxcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            lxcVar.setCardNumber(lxc.d(cardVar.address.toUpperCase(locale)));
        }
        lxcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            lxcVar.P.c(q, false, true);
        }
        lxcVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: z09
            public final /* synthetic */ c19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                c19 c19Var = this.b;
                switch (b4) {
                    case 0:
                        if (!c19Var.S) {
                            if (!c19Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ywc.P0(c19Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !c19Var.c ? null : new bb8((Object) c19Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ywc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), c19Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!c19Var.S) {
                            if (c19Var.e) {
                                c19Var.V = new nx8(eVar2, (byte) 22);
                            } else if (c19Var.d) {
                                c19Var.V = new nx8(eVar2, (byte) 23);
                            } else if (c19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                c19Var.V = new w09(eVar2, cardVar2, (byte) 1);
                            }
                            c19Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        lxcVar.setOnClickListener(new v10(b2));
        lxcVar.setAlpha(0.0f);
        a19Var.addView(lxcVar, tye.c(-2.0f, -2));
        ezc ezcVar = new ezc(eVar, lxcVar, null, cardVar);
        this.s = ezcVar;
        a19Var.addView(ezcVar, tye.c(-1.0f, -1));
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        this.G = im0Var;
        im0Var.h = new zoc(a19Var);
        im0Var.i = a19Var;
        sw8 sw8Var = new sw8(getContext());
        this.w = sw8Var;
        gm0 c = im0Var.c(sw8Var, new zl0(xtb.d6, eVar.getResourceProvider()), false);
        c.r(ol.M(8.0f));
        c.s(ol.M(22.0f));
        sw8Var.setBackground(c);
        e5f.b(sw8Var, 0.02f, 1.2f);
        a61 a61Var = new a61(eVar.getResourceProvider(), getContext(), true);
        a61Var.setUseWrapContent(true);
        a61Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        a61Var.setRoundRadius(19);
        CharSequence M0 = pf6.M0(z ? 2131742678 : z2 ? 2131742634 : 2131749022, null);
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
        sw8Var.addView(a61Var, tye.e(-2, i, 17));
        sw8Var.setContentDescription(M0);
        sw8Var.setOnClickListener(new View.OnClickListener(this) { // from class: z09
            public final /* synthetic */ c19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                c19 c19Var = this.b;
                switch (b4) {
                    case 0:
                        if (!c19Var.S) {
                            if (!c19Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ywc.P0(c19Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !c19Var.c ? null : new bb8((Object) c19Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ywc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), c19Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!c19Var.S) {
                            if (c19Var.e) {
                                c19Var.V = new nx8(eVar2, (byte) 22);
                            } else if (c19Var.d) {
                                c19Var.V = new nx8(eVar2, (byte) 23);
                            } else if (c19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                c19Var.V = new w09(eVar2, cardVar2, (byte) 1);
                            }
                            c19Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        sw8Var.setAlpha(0.0f);
        sw8Var.setVisibility(c() ? 0 : 8);
        a19Var.addView(sw8Var, tye.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setLineSpacing(ol.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(pf6.M0(2131742660, null));
        } else if (user != null) {
            String k = mhc.k(user, true);
            textView.setText(fk5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? pf6.a0(null, null, 2131742662, k) : pf6.a0(null, null, 2131742663, k, c.x(lxc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        a19Var.addView(textView, tye.e(-2, -2, 49));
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
        lxc lxcVar = this.r;
        lxcVar.getClass();
        lxcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new x09(this, (byte) 1));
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
        boolean o = xtb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            a19 a19Var = this.h;
            if (a19Var.getWidth() > 0 && a19Var.getHeight() > 0) {
                o = ol.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) a19Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) a19Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(xtb.p1(0.41f, o ? -1 : -16777216));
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
        lxc lxcVar = this.r;
        float width = lxcVar.getWidth();
        float height = lxcVar.getHeight();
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
        float S12 = ol.S1(centerX, lxcVar.getLeft() + f4, f);
        float S13 = ol.S1((f3 * interpolation) + (f2 - (f3 / 2.0f)), lxcVar.getTop() + f5, f);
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
        lxcVar.setPivotX(S14);
        lxcVar.setPivotY(S15);
        lxcVar.setScaleX(S1);
        lxcVar.setScaleY(S1);
        lxcVar.setRotation(f7);
        lxcVar.setRotationX(35.0f * f6);
        lxcVar.setTranslationX((((cos * f12) - (sin * f13)) * S1) + ((S12 - lxcVar.getLeft()) - S14));
        lxcVar.setTranslationY(cq1.g(cos, f13, sin * f12, S1, (S13 - lxcVar.getTop()) - S15));
        lxcVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        lxcVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        sw8 sw8Var = this.w;
        sw8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-ol.M(8.0f)) * f14);
        sw8Var.setTranslationY(ol.M(16.0f) * f14);
        sw8Var.setScaleX(ol.S1(0.8f, 1.0f, interpolation2));
        sw8Var.setScaleY(ol.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        a19 a19Var = this.h;
        setContentView(a19Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = es7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        a19Var.setSystemUiVisibility(1792);
        ol.k3(a19Var, !xtb.I.o());
        ol.o3(window, !xtb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ol.L1(getContext())) {
            wz9.d(new rn8(this, (byte) 6));
            super.show();
            WeakHashMap weakHashMap = knc.a;
            anc.c(this.h);
        }
    }
}
