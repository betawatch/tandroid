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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kd9 extends Dialog {
    public final RectF H;
    public final gb5 I;
    public final ko0 J;
    public Bitmap K;
    public b36 L;
    public float M;
    public float N;
    public boolean O;
    public final b73 P;
    public final RectF Q;
    public final RectF R;
    public ValueAnimator S;
    public ValueAnimator T;
    public float U;
    public boolean V;
    public boolean W;
    public boolean X;
    public Runnable Y;
    public final int[] Z;
    public final e a;
    public final u99 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final id9 h;
    public final jd9 n;
    public final ved r;
    public final mgd s;
    public final p89 w;
    public final TextView x;
    public final Paint y;

    public kd9(final e eVar, u99 u99Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        final byte b;
        int i;
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        gb5 gb5Var = new gb5();
        this.I = gb5Var;
        this.L = b36.e;
        this.P = new b73((byte) 13);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = u99Var;
        boolean z = user != null && user.id == hwc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !pq7.v1(eVar.getCurrentAccount()).r4.B0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        u99Var.getLocationOnScreen(new int[2]);
        rectF.set(u99Var.w);
        rectF.offset(r13[0], r13[1]);
        cn.T(getWindow());
        id9 id9Var = new id9(this, getContext());
        this.h = id9Var;
        jd9 jd9Var = new jd9(this, getContext());
        this.n = jd9Var;
        jd9Var.setAlpha(0.0f);
        id9Var.addView(jd9Var, mgf.c(-1.0f, -1));
        id9Var.setClipChildren(false);
        id9Var.setClipToPadding(false);
        id9Var.setOnClickListener(new h29(this, (byte) 9));
        xc8 xc8Var = new xc8(this, (byte) 25);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(id9Var, xc8Var);
        ved vedVar = new ved(getContext());
        this.r = vedVar;
        vedVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = uwc.r(user);
        Locale locale = Locale.ROOT;
        vedVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            vedVar.setCardNumber(ved.d(cardVar.address.toUpperCase(locale)));
        }
        long j = cardVar.totalBalance();
        vedVar.j(currentAccount, j);
        CharSequence s = c.F(currentAccount).s(j, false);
        if (!TextUtils.isEmpty(s)) {
            vedVar.S.c(s, false, true);
        }
        vedVar.k(cardVar.hasStakedBalance() ? cardVar.staked_balance : 0L, (cardVar.hasStakedBalance() && cardVar.hasMonthlyProfit()) ? Math.max(0L, cardVar.monthly_profit) : 0L);
        final byte b2 = 0;
        vedVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: hd9
            public final /* synthetic */ kd9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                kd9 kd9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!kd9Var.V) {
                            if (!kd9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ied.X0(kd9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !kd9Var.c ? null : new dd9(kd9Var, eVar2, cardVar2, (byte) 0), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ied.W0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), kd9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!kd9Var.V) {
                            if (kd9Var.e) {
                                kd9Var.Y = new o99(eVar2, (byte) 3);
                            } else if (kd9Var.d) {
                                kd9Var.Y = new o99(eVar2, (byte) 4);
                            } else if (kd9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                kd9Var.Y = new ed9(eVar2, cardVar2, (byte) 1);
                            }
                            kd9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        vedVar.setOnClickListener(new q30((byte) 1));
        vedVar.setAlpha(0.0f);
        id9Var.addView(vedVar, mgf.c(-2.0f, -2));
        mgd mgdVar = new mgd(eVar, vedVar, null, cardVar);
        this.s = mgdVar;
        id9Var.addView(mgdVar, mgf.c(-1.0f, -1));
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.J = ko0Var;
        ko0Var.h = new c6d(id9Var);
        ko0Var.i = id9Var;
        p89 p89Var = new p89(getContext());
        this.w = p89Var;
        io0 c = ko0Var.c(p89Var, new bo0(l8c.X5, eVar.getResourceProvider()), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        p89Var.setBackground(c);
        anf.b(p89Var, 0.02f, 1.2f);
        f81 f81Var = new f81(eVar.getResourceProvider(), getContext(), true);
        f81Var.setUseWrapContent(true);
        f81Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        f81Var.setRoundRadius(19);
        CharSequence M0 = xo6.M0(z ? 2131742481 : z2 ? 2131742436 : 2131748915, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            pr2 pr2Var = new pr2(R.drawable.mini_gram_24, 0);
            pr2Var.c(cn.M(20.0f));
            pr2Var.y = -1;
            b = 1;
            append.setSpan(pr2Var, 0, 1, 33);
            f81Var.i(append, false, true);
        } else {
            f81Var.i(M0, false, true);
            b = 1;
        }
        f81Var.setStateListAnimator(null);
        p89Var.addView(f81Var, mgf.e(-2, -1, 17));
        p89Var.setContentDescription(M0);
        p89Var.setOnClickListener(new View.OnClickListener(this) { // from class: hd9
            public final /* synthetic */ kd9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                kd9 kd9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!kd9Var.V) {
                            if (!kd9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ied.X0(kd9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !kd9Var.c ? null : new dd9(kd9Var, eVar2, cardVar2, (byte) 0), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ied.W0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), kd9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!kd9Var.V) {
                            if (kd9Var.e) {
                                kd9Var.Y = new o99(eVar2, (byte) 3);
                            } else if (kd9Var.d) {
                                kd9Var.Y = new o99(eVar2, (byte) 4);
                            } else if (kd9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                kd9Var.Y = new ed9(eVar2, cardVar2, (byte) 1);
                            }
                            kd9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        p89Var.setAlpha(0.0f);
        p89Var.setVisibility(c() ? 0 : 8);
        id9Var.addView(p89Var, mgf.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(xo6.M0(2131742462, null));
        } else if (user != null) {
            String k = uwc.k(user, true);
            long j2 = cardVar.totalBalance();
            boolean z3 = new BigDecimal(c.v(j2, false)).signum() == 0;
            String replace = c.z(ved.e(j2).toString()).toString().replace(' ', (char) 160);
            if (z3) {
                a0 = cardVar.hasStakedBalance() ? xo6.a0(null, null, 2131742464, k) : null;
                i = 0;
            } else {
                if (cardVar.hasStakedBalance()) {
                    long j3 = cardVar.staked_balance;
                    if (j3 > 0) {
                        i = 0;
                        a0 = xo6.a0(null, null, 2131742465, k, replace, c.z(mid.d(j3)).toString().replace(' ', (char) 160));
                    }
                }
                i = 0;
                a0 = xo6.a0(null, null, 2131742466, k, replace);
            }
            if (a0 != null) {
                textView.setText(ws5.b(a0, textView.getPaint()));
            }
            textView.setVisibility((user != null || TextUtils.isEmpty(textView.getText())) ? 8 : i);
            id9Var.addView(textView, mgf.e(-2, -2, 49));
        }
        i = 0;
        textView.setVisibility((user != null || TextUtils.isEmpty(textView.getText())) ? 8 : i);
        id9Var.addView(textView, mgf.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (f != 1.0f) {
            z = false;
        } else {
            if (this.X) {
                return;
            }
            this.X = true;
            z = true;
        }
        this.O = z;
        ved vedVar = this.r;
        vedVar.getClass();
        vedVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new fd9(this, (byte) 1));
        this.S.addListener(new v7(this, f, (byte) 5));
        this.S.start();
    }

    public final void b() {
        if (this.W) {
            return;
        }
        this.W = true;
        this.r.setLayerType(0, null);
        this.b.setEjectProgress(0.0f);
        super.dismiss();
        this.s.p();
        this.I.b(null);
        this.K = null;
        if (this.Y == null || this.a.getParentActivity() == null) {
            return;
        }
        Runnable runnable = this.Y;
        this.Y = null;
        cn.g3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = l8c.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            id9 id9Var = this.h;
            if (id9Var.getWidth() > 0 && id9Var.getHeight() > 0) {
                o = cn.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) id9Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) id9Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(l8c.q1(0.41f, o ? -1 : -16777216));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.W || this.V) {
            return;
        }
        this.V = true;
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.w.setEnabled(false);
        if (!this.h.isAttachedToWindow() || this.M == 0.0f) {
            b();
        } else {
            a(0.0f);
        }
    }

    public final void e() {
        float f;
        float interpolation = m93.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = ax2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = m93.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        ved vedVar = this.r;
        float width = vedVar.getWidth();
        float height = vedVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = cn.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float V12 = cn.V1(centerX, vedVar.getLeft() + f4, f);
        float V13 = cn.V1((f3 * interpolation) + (f2 - (f3 / 2.0f)), vedVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - V12;
        float f9 = f2 - V13;
        float f10 = (((sin * f9) + (cos * f8)) / V1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / V1) + f5;
        float V14 = cn.V1(f10, f4, interpolation2);
        float V15 = cn.V1(f11, f5, interpolation2);
        float f12 = V14 - f4;
        float f13 = V15 - f5;
        vedVar.setPivotX(V14);
        vedVar.setPivotY(V15);
        vedVar.setScaleX(V1);
        vedVar.setScaleY(V1);
        vedVar.setRotation(f7);
        vedVar.setRotationX(35.0f * f6);
        vedVar.setTranslationX((((cos * f12) - (sin * f13)) * V1) + ((V12 - vedVar.getLeft()) - V14));
        vedVar.setTranslationY(ds1.g(cos, f13, sin * f12, V1, (V13 - vedVar.getTop()) - V15));
        vedVar.setAlpha(this.M > 0.0f ? 1.0f : 0.0f);
        vedVar.setUseGyroscope(this.U * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        p89 p89Var = this.w;
        p89Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-cn.M(8.0f)) * f14);
        p89Var.setTranslationY(cn.M(16.0f) * f14);
        p89Var.setScaleX(cn.V1(0.8f, 1.0f, interpolation2));
        p89Var.setScaleY(cn.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        id9 id9Var = this.h;
        setContentView(id9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = j38.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        id9Var.setSystemUiVisibility(1792);
        cn.n3(id9Var, !l8c.I.o());
        cn.r3(window, !l8c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            qca.d(new mz8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = m4d.a;
            c4d.c(this.h);
        }
    }
}
