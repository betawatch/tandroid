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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kc9 extends Dialog {
    public final RectF H;
    public final eb5 I;
    public final jo0 J;
    public Bitmap K;
    public x26 L;
    public float M;
    public float N;
    public boolean O;
    public final z63 P;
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
    public final v89 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final ic9 h;
    public final jc9 n;
    public final kdd r;
    public final dfd s;
    public final s79 w;
    public final TextView x;
    public final Paint y;

    public kc9(final e eVar, v89 v89Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        final byte b;
        int i;
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        eb5 eb5Var = new eb5();
        this.I = eb5Var;
        this.L = x26.e;
        this.P = new z63((byte) 13);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = v89Var;
        boolean z = user != null && user.id == yuc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !cq7.w1(eVar.getCurrentAccount()).r4.B0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        v89Var.getLocationOnScreen(new int[2]);
        rectF.set(v89Var.w);
        rectF.offset(r13[0], r13[1]);
        cn.T(getWindow());
        ic9 ic9Var = new ic9(this, getContext());
        this.h = ic9Var;
        jc9 jc9Var = new jc9(this, getContext());
        this.n = jc9Var;
        jc9Var.setAlpha(0.0f);
        ic9Var.addView(jc9Var, eff.c(-1.0f, -1));
        ic9Var.setClipChildren(false);
        ic9Var.setClipToPadding(false);
        ic9Var.setOnClickListener(new uy8(this, (byte) 10));
        dc8 dc8Var = new dc8(this, (byte) 24);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(ic9Var, dc8Var);
        kdd kddVar = new kdd(getContext());
        this.r = kddVar;
        kddVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = lvc.r(user);
        Locale locale = Locale.ROOT;
        kddVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            kddVar.setCardNumber(kdd.d(cardVar.address.toUpperCase(locale)));
        }
        long j = cardVar.totalBalance();
        kddVar.j(currentAccount, j);
        CharSequence s = c.F(currentAccount).s(j, false);
        if (!TextUtils.isEmpty(s)) {
            kddVar.S.c(s, false, true);
        }
        kddVar.k(cardVar.hasStakedBalance() ? cardVar.staked_balance : 0L, (cardVar.hasStakedBalance() && cardVar.hasMonthlyProfit()) ? Math.max(0L, cardVar.monthly_profit) : 0L);
        final byte b2 = 0;
        kddVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: hc9
            public final /* synthetic */ kc9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                kc9 kc9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!kc9Var.V) {
                            if (!kc9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ycd.Z0(kc9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !kc9Var.c ? null : new m98((Object) kc9Var, (Object) eVar2, (Object) cardVar2, (byte) 29), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ycd.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), kc9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!kc9Var.V) {
                            if (kc9Var.e) {
                                kc9Var.Y = new p89(eVar2, (byte) 3);
                            } else if (kc9Var.d) {
                                kc9Var.Y = new p89(eVar2, (byte) 4);
                            } else if (kc9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                kc9Var.Y = new ec9(eVar2, cardVar2, (byte) 1);
                            }
                            kc9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        kddVar.setOnClickListener(new q30((byte) 1));
        kddVar.setAlpha(0.0f);
        ic9Var.addView(kddVar, eff.c(-2.0f, -2));
        dfd dfdVar = new dfd(eVar, kddVar, null, cardVar);
        this.s = dfdVar;
        ic9Var.addView(dfdVar, eff.c(-1.0f, -1));
        jo0 jo0Var = new jo0(eb5Var, eb5Var, eb5Var);
        this.J = jo0Var;
        jo0Var.h = new r4d(ic9Var);
        jo0Var.i = ic9Var;
        s79 s79Var = new s79(getContext());
        this.w = s79Var;
        ho0 c = jo0Var.c(s79Var, new ao0(d7c.X5, eVar.getResourceProvider()), false);
        c.r(cn.M(8.0f));
        c.s(cn.M(22.0f));
        s79Var.setBackground(c);
        slf.b(s79Var, 0.02f, 1.2f);
        d81 d81Var = new d81(eVar.getResourceProvider(), getContext(), true);
        d81Var.setUseWrapContent(true);
        d81Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        d81Var.setRoundRadius(19);
        CharSequence M0 = uo6.M0(z ? 2131742484 : z2 ? 2131742439 : 2131748918, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            nr2 nr2Var = new nr2(R.drawable.mini_gram_24, 0);
            nr2Var.c(cn.M(20.0f));
            nr2Var.y = -1;
            b = 1;
            append.setSpan(nr2Var, 0, 1, 33);
            d81Var.i(append, false, true);
        } else {
            d81Var.i(M0, false, true);
            b = 1;
        }
        d81Var.setStateListAnimator(null);
        s79Var.addView(d81Var, eff.e(-2, -1, 17));
        s79Var.setContentDescription(M0);
        s79Var.setOnClickListener(new View.OnClickListener(this) { // from class: hc9
            public final /* synthetic */ kc9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                kc9 kc9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!kc9Var.V) {
                            if (!kc9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ycd.Z0(kc9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !kc9Var.c ? null : new m98((Object) kc9Var, (Object) eVar2, (Object) cardVar2, (byte) 29), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ycd.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), kc9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!kc9Var.V) {
                            if (kc9Var.e) {
                                kc9Var.Y = new p89(eVar2, (byte) 3);
                            } else if (kc9Var.d) {
                                kc9Var.Y = new p89(eVar2, (byte) 4);
                            } else if (kc9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                kc9Var.Y = new ec9(eVar2, cardVar2, (byte) 1);
                            }
                            kc9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        s79Var.setAlpha(0.0f);
        s79Var.setVisibility(c() ? 0 : 8);
        ic9Var.addView(s79Var, eff.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(uo6.M0(2131742465, null));
        } else if (user != null) {
            String k = lvc.k(user, true);
            long j2 = cardVar.totalBalance();
            boolean z3 = new BigDecimal(c.v(j2, false)).signum() == 0;
            String replace = c.z(kdd.e(j2).toString()).toString().replace(' ', (char) 160);
            if (z3) {
                a0 = cardVar.hasStakedBalance() ? uo6.a0(null, null, 2131742467, k) : null;
                i = 0;
            } else {
                if (cardVar.hasStakedBalance()) {
                    long j3 = cardVar.staked_balance;
                    if (j3 > 0) {
                        i = 0;
                        a0 = uo6.a0(null, null, 2131742468, k, replace, c.z(dhd.d(j3)).toString().replace(' ', (char) 160));
                    }
                }
                i = 0;
                a0 = uo6.a0(null, null, 2131742469, k, replace);
            }
            if (a0 != null) {
                textView.setText(ss5.b(a0, textView.getPaint()));
            }
            textView.setVisibility((user != null || TextUtils.isEmpty(textView.getText())) ? 8 : i);
            ic9Var.addView(textView, eff.e(-2, -2, 49));
        }
        i = 0;
        textView.setVisibility((user != null || TextUtils.isEmpty(textView.getText())) ? 8 : i);
        ic9Var.addView(textView, eff.e(-2, -2, 49));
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
        kdd kddVar = this.r;
        kddVar.getClass();
        kddVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new fc9(this, (byte) 1));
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
        boolean o = d7c.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            ic9 ic9Var = this.h;
            if (ic9Var.getWidth() > 0 && ic9Var.getHeight() > 0) {
                o = cn.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) ic9Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) ic9Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(d7c.q1(0.41f, o ? -1 : -16777216));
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
        float interpolation = k93.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = yw2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = k93.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        kdd kddVar = this.r;
        float width = kddVar.getWidth();
        float height = kddVar.getHeight();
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
        float V12 = cn.V1(centerX, kddVar.getLeft() + f4, f);
        float V13 = cn.V1((f3 * interpolation) + (f2 - (f3 / 2.0f)), kddVar.getTop() + f5, f);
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
        kddVar.setPivotX(V14);
        kddVar.setPivotY(V15);
        kddVar.setScaleX(V1);
        kddVar.setScaleY(V1);
        kddVar.setRotation(f7);
        kddVar.setRotationX(35.0f * f6);
        kddVar.setTranslationX((((cos * f12) - (sin * f13)) * V1) + ((V12 - kddVar.getLeft()) - V14));
        kddVar.setTranslationY(bs1.g(cos, f13, sin * f12, V1, (V13 - kddVar.getTop()) - V15));
        kddVar.setAlpha(this.M > 0.0f ? 1.0f : 0.0f);
        kddVar.setUseGyroscope(this.U * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        s79 s79Var = this.w;
        s79Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-cn.M(8.0f)) * f14);
        s79Var.setTranslationY(cn.M(16.0f) * f14);
        s79Var.setScaleX(cn.V1(0.8f, 1.0f, interpolation2));
        s79Var.setScaleY(cn.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ic9 ic9Var = this.h;
        setContentView(ic9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = v28.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ic9Var.setSystemUiVisibility(1792);
        cn.n3(ic9Var, !d7c.I.o());
        cn.r3(window, !d7c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            qba.d(new my8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = b3d.a;
            r2d.c(this.h);
        }
    }
}
