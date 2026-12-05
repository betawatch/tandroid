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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class j29 extends Dialog {
    public final RectF E;
    public final g35 F;
    public final jm0 G;
    public Bitmap H;
    public nu5 I;
    public float J;
    public float K;
    public boolean L;
    public final oo3 M;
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
    public final bz8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final h29 h;
    public final i29 n;
    public final czc r;
    public final t0d s;
    public final yx8 w;
    public final TextView x;
    public final Paint y;

    public j29(final e eVar, bz8 bz8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        g35 g35Var = new g35();
        this.F = g35Var;
        this.I = nu5.e;
        this.M = new oo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = bz8Var;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = user != null && user.id == nic.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !kh7.s1(eVar.getCurrentAccount()).n4.x0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        bz8Var.getLocationOnScreen(new int[2]);
        rectF.set(bz8Var.w);
        rectF.offset(r13[0], r13[1]);
        pl.T(getWindow());
        h29 h29Var = new h29(this, getContext());
        this.h = h29Var;
        i29 i29Var = new i29(this, getContext());
        this.n = i29Var;
        i29Var.setAlpha(0.0f);
        h29Var.addView(i29Var, j0f.c(-1.0f, -1));
        h29Var.setClipChildren(false);
        h29Var.setClipToPadding(false);
        h29Var.setOnClickListener(new au8(this, (byte) 4));
        r58 r58Var = new r58((Object) this, (byte) 20);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(h29Var, r58Var);
        czc czcVar = new czc(getContext());
        this.r = czcVar;
        czcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = bjc.r(user);
        Locale locale = Locale.ROOT;
        czcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            czcVar.setCardNumber(czc.d(cardVar.address.toUpperCase(locale)));
        }
        czcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            czcVar.P.c(q, false, true);
        }
        czcVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: g29
            public final /* synthetic */ j29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                j29 j29Var = this.b;
                switch (b3) {
                    case 0:
                        if (!j29Var.S) {
                            if (!j29Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    pyc.P0(j29Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !j29Var.c ? null : new bc8((Object) j29Var, (Object) eVar2, (Object) cardVar2, (byte) 19), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                pyc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), j29Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!j29Var.S) {
                            if (j29Var.e) {
                                j29Var.V = new vy8(eVar2, (byte) 2);
                            } else if (j29Var.d) {
                                j29Var.V = new vy8(eVar2, (byte) 3);
                            } else if (j29Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                j29Var.V = new d29(eVar2, cardVar2, (byte) 1);
                            }
                            j29Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        czcVar.setOnClickListener(new w10(b));
        czcVar.setAlpha(0.0f);
        h29Var.addView(czcVar, j0f.c(-2.0f, -2));
        t0d t0dVar = new t0d(eVar, czcVar, null, cardVar);
        this.s = t0dVar;
        h29Var.addView(t0dVar, j0f.c(-1.0f, -1));
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.G = jm0Var;
        jm0Var.h = new pqc(h29Var);
        jm0Var.i = h29Var;
        yx8 yx8Var = new yx8(getContext());
        this.w = yx8Var;
        hm0 c = jm0Var.c(yx8Var, new am0(lvb.d6, eVar.getResourceProvider()), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(22.0f));
        yx8Var.setBackground(c);
        x6f.b(yx8Var, 0.02f, 1.2f);
        b61 b61Var = new b61(eVar.getResourceProvider(), getContext(), true);
        b61Var.setUseWrapContent(true);
        b61Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        b61Var.setRoundRadius(19);
        CharSequence M0 = ag6.M0(z ? 2131742633 : z2 ? 2131742589 : 2131749022, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            no2 no2Var = new no2(R.drawable.mini_gram_24, 0);
            no2Var.c(pl.M(20.0f));
            no2Var.y = -1;
            append.setSpan(no2Var, 0, 1, 33);
            b61Var.i(append, false, true);
        } else {
            b61Var.i(M0, false, true);
        }
        b61Var.setStateListAnimator(null);
        yx8Var.addView(b61Var, j0f.e(-2, -1, 17));
        yx8Var.setContentDescription(M0);
        yx8Var.setOnClickListener(new View.OnClickListener(this) { // from class: g29
            public final /* synthetic */ j29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                j29 j29Var = this.b;
                switch (b3) {
                    case 0:
                        if (!j29Var.S) {
                            if (!j29Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    pyc.P0(j29Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !j29Var.c ? null : new bc8((Object) j29Var, (Object) eVar2, (Object) cardVar2, (byte) 19), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                pyc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), j29Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!j29Var.S) {
                            if (j29Var.e) {
                                j29Var.V = new vy8(eVar2, (byte) 2);
                            } else if (j29Var.d) {
                                j29Var.V = new vy8(eVar2, (byte) 3);
                            } else if (j29Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                j29Var.V = new d29(eVar2, cardVar2, (byte) 1);
                            }
                            j29Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        yx8Var.setAlpha(0.0f);
        yx8Var.setVisibility(c() ? 0 : 8);
        h29Var.addView(yx8Var, j0f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setLineSpacing(pl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ag6.M0(2131742615, null));
        } else if (user != null) {
            String k = bjc.k(user, true);
            textView.setText(ok5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? ag6.a0(null, null, 2131742617, k) : ag6.a0(null, null, 2131742618, k, c.x(czc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        h29Var.addView(textView, j0f.e(-2, -2, 49));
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
        czc czcVar = this.r;
        czcVar.getClass();
        czcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new e29(this, (byte) 1));
        this.P.addListener(new u7(this, f, (byte) 5));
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
        pl.e3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = lvb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            h29 h29Var = this.h;
            if (h29Var.getWidth() > 0 && h29Var.getHeight() > 0) {
                o = pl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) h29Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) h29Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(lvb.p1(0.41f, o ? -1 : -16777216));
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
        float i = zt2.i(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = j63.h.getInterpolation(i);
        if (this.L) {
            double d = 6.614378f * i;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * i)));
        } else {
            f = interpolation2;
        }
        czc czcVar = this.r;
        float width = czcVar.getWidth();
        float height = czcVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float T1 = pl.T1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float T12 = pl.T1(centerX, czcVar.getLeft() + f4, f);
        float T13 = pl.T1((f3 * interpolation) + (f2 - (f3 / 2.0f)), czcVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - T12;
        float f9 = f2 - T13;
        float f10 = (((sin * f9) + (cos * f8)) / T1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / T1) + f5;
        float T14 = pl.T1(f10, f4, interpolation2);
        float T15 = pl.T1(f11, f5, interpolation2);
        float f12 = T14 - f4;
        float f13 = T15 - f5;
        czcVar.setPivotX(T14);
        czcVar.setPivotY(T15);
        czcVar.setScaleX(T1);
        czcVar.setScaleY(T1);
        czcVar.setRotation(f7);
        czcVar.setRotationX(35.0f * f6);
        czcVar.setTranslationX((((cos * f12) - (sin * f13)) * T1) + ((T12 - czcVar.getLeft()) - T14));
        czcVar.setTranslationY(cq1.h(cos, f13, sin * f12, T1, (T13 - czcVar.getTop()) - T15));
        czcVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        czcVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        yx8 yx8Var = this.w;
        yx8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-pl.M(8.0f)) * f14);
        yx8Var.setTranslationY(pl.M(16.0f) * f14);
        yx8Var.setScaleX(pl.T1(0.8f, 1.0f, interpolation2));
        yx8Var.setScaleY(pl.T1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        h29 h29Var = this.h;
        setContentView(h29Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = rt7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        h29Var.setSystemUiVisibility(1792);
        pl.l3(h29Var, !lvb.I.o());
        pl.p3(window, !lvb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            d1a.d(new zo8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = zoc.a;
            poc.c(this.h);
        }
    }
}
