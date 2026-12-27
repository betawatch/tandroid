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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gc9 extends Dialog {
    public final RectF H;
    public final za5 I;
    public final go0 J;
    public Bitmap K;
    public r26 L;
    public float M;
    public float N;
    public boolean O;
    public final s63 P;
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
    public final r89 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final ec9 h;
    public final fc9 n;
    public final nwe r;
    public final gye s;
    public final l69 w;
    public final TextView x;
    public final Paint y;

    public gc9(final e eVar, r89 r89Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        final byte b;
        int i;
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        za5 za5Var = new za5();
        this.I = za5Var;
        this.L = r26.e;
        this.P = new s63((byte) 13);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = r89Var;
        boolean z = user != null && user.id == aee.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !wp7.w1(eVar.getCurrentAccount()).r4.C0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        r89Var.getLocationOnScreen(new int[2]);
        rectF.set(r89Var.w);
        rectF.offset(r13[0], r13[1]);
        an.T(getWindow());
        ec9 ec9Var = new ec9(this, getContext());
        this.h = ec9Var;
        fc9 fc9Var = new fc9(this, getContext());
        this.n = fc9Var;
        fc9Var.setAlpha(0.0f);
        ec9Var.addView(fc9Var, hyg.c(-1.0f, -1));
        ec9Var.setClipChildren(false);
        ec9Var.setClipToPadding(false);
        ec9Var.setOnClickListener(new py8(this, (byte) 10));
        yb8 yb8Var = new yb8(this, (byte) 24);
        WeakHashMap weakHashMap = dme.a;
        vle.i(ec9Var, yb8Var);
        nwe nweVar = new nwe(getContext());
        this.r = nweVar;
        nweVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = nee.r(user);
        Locale locale = Locale.ROOT;
        nweVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            nweVar.setCardNumber(nwe.d(cardVar.address.toUpperCase(locale)));
        }
        long j = cardVar.totalBalance();
        nweVar.j(currentAccount, j);
        CharSequence s = c.F(currentAccount).s(j, false);
        if (!TextUtils.isEmpty(s)) {
            nweVar.S.c(s, false, true);
        }
        nweVar.k(cardVar.hasStakedBalance() ? cardVar.staked_balance : 0L, (cardVar.hasStakedBalance() && cardVar.hasMonthlyProfit()) ? Math.max(0L, cardVar.monthly_profit) : 0L);
        final byte b2 = 0;
        nweVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: dc9
            public final /* synthetic */ gc9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                gc9 gc9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!gc9Var.V) {
                            if (!gc9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    bwe.Z0(gc9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !gc9Var.c ? null : new h98((Object) gc9Var, (Object) eVar2, (Object) cardVar2, (byte) 29), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                bwe.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), gc9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!gc9Var.V) {
                            if (gc9Var.e) {
                                gc9Var.Y = new l89(eVar2, (byte) 3);
                            } else if (gc9Var.d) {
                                gc9Var.Y = new l89(eVar2, (byte) 4);
                            } else if (gc9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                gc9Var.Y = new ac9(eVar2, cardVar2, (byte) 1);
                            }
                            gc9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        nweVar.setOnClickListener(new o30((byte) 1));
        nweVar.setAlpha(0.0f);
        ec9Var.addView(nweVar, hyg.c(-2.0f, -2));
        gye gyeVar = new gye(eVar, nweVar, null, cardVar);
        this.s = gyeVar;
        ec9Var.addView(gyeVar, hyg.c(-1.0f, -1));
        go0 go0Var = new go0(za5Var, za5Var, za5Var);
        this.J = go0Var;
        go0Var.h = new tne(ec9Var);
        go0Var.i = ec9Var;
        l69 l69Var = new l69(getContext());
        this.w = l69Var;
        eo0 c = go0Var.c(l69Var, new xn0(fqd.X5, eVar.getResourceProvider()), false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        l69Var.setBackground(c);
        y4h.b(l69Var, 0.02f, 1.2f);
        y71 y71Var = new y71(eVar.getResourceProvider(), getContext(), true);
        y71Var.setUseWrapContent(true);
        y71Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        y71Var.setRoundRadius(19);
        CharSequence M0 = oo6.M0(z ? 2131742484 : z2 ? 2131742439 : 2131748918, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            gr2 gr2Var = new gr2(R.drawable.mini_gram_24, 0);
            gr2Var.c(an.M(20.0f));
            gr2Var.y = -1;
            b = 1;
            append.setSpan(gr2Var, 0, 1, 33);
            y71Var.i(append, false, true);
        } else {
            y71Var.i(M0, false, true);
            b = 1;
        }
        y71Var.setStateListAnimator(null);
        l69Var.addView(y71Var, hyg.e(-2, -1, 17));
        l69Var.setContentDescription(M0);
        l69Var.setOnClickListener(new View.OnClickListener(this) { // from class: dc9
            public final /* synthetic */ gc9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                gc9 gc9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!gc9Var.V) {
                            if (!gc9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    bwe.Z0(gc9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !gc9Var.c ? null : new h98((Object) gc9Var, (Object) eVar2, (Object) cardVar2, (byte) 29), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                bwe.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), gc9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!gc9Var.V) {
                            if (gc9Var.e) {
                                gc9Var.Y = new l89(eVar2, (byte) 3);
                            } else if (gc9Var.d) {
                                gc9Var.Y = new l89(eVar2, (byte) 4);
                            } else if (gc9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                gc9Var.Y = new ac9(eVar2, cardVar2, (byte) 1);
                            }
                            gc9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        l69Var.setAlpha(0.0f);
        l69Var.setVisibility(c() ? 0 : 8);
        ec9Var.addView(l69Var, hyg.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setLineSpacing(an.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(oo6.M0(2131742465, null));
        } else if (user != null) {
            String k = nee.k(user, true);
            long j2 = cardVar.totalBalance();
            boolean z3 = new BigDecimal(c.v(j2, false)).signum() == 0;
            String replace = c.z(nwe.e(j2).toString()).toString().replace(' ', (char) 160);
            if (z3) {
                a0 = cardVar.hasStakedBalance() ? oo6.a0(null, null, 2131742467, k) : null;
                i = 0;
            } else {
                if (cardVar.hasStakedBalance()) {
                    long j3 = cardVar.staked_balance;
                    if (j3 > 0) {
                        i = 0;
                        a0 = oo6.a0(null, null, 2131742468, k, replace, c.z(f0f.d(j3)).toString().replace(' ', (char) 160));
                    }
                }
                i = 0;
                a0 = oo6.a0(null, null, 2131742469, k, replace);
            }
            if (a0 != null) {
                textView.setText(ls5.b(a0, textView.getPaint()));
            }
            textView.setVisibility((user != null || TextUtils.isEmpty(textView.getText())) ? 8 : i);
            ec9Var.addView(textView, hyg.e(-2, -2, 49));
        }
        i = 0;
        textView.setVisibility((user != null || TextUtils.isEmpty(textView.getText())) ? 8 : i);
        ec9Var.addView(textView, hyg.e(-2, -2, 49));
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
        nwe nweVar = this.r;
        nweVar.getClass();
        nweVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new bc9(this, (byte) 1));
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
        an.h3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = fqd.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            ec9 ec9Var = this.h;
            if (ec9Var.getWidth() > 0 && ec9Var.getHeight() > 0) {
                o = an.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) ec9Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) ec9Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(fqd.q1(0.41f, o ? -1 : -16777216));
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
        float interpolation = c93.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = rw2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = c93.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        nwe nweVar = this.r;
        float width = nweVar.getWidth();
        float height = nweVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = an.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float V12 = an.V1(centerX, nweVar.getLeft() + f4, f);
        float V13 = an.V1((f3 * interpolation) + (f2 - (f3 / 2.0f)), nweVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - V12;
        float f9 = f2 - V13;
        float f10 = (((sin * f9) + (cos * f8)) / V1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / V1) + f5;
        float V14 = an.V1(f10, f4, interpolation2);
        float V15 = an.V1(f11, f5, interpolation2);
        float f12 = V14 - f4;
        float f13 = V15 - f5;
        nweVar.setPivotX(V14);
        nweVar.setPivotY(V15);
        nweVar.setScaleX(V1);
        nweVar.setScaleY(V1);
        nweVar.setRotation(f7);
        nweVar.setRotationX(35.0f * f6);
        nweVar.setTranslationX((((cos * f12) - (sin * f13)) * V1) + ((V12 - nweVar.getLeft()) - V14));
        nweVar.setTranslationY(wr1.g(cos, f13, sin * f12, V1, (V13 - nweVar.getTop()) - V15));
        nweVar.setAlpha(this.M > 0.0f ? 1.0f : 0.0f);
        nweVar.setUseGyroscope(this.U * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        l69 l69Var = this.w;
        l69Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-an.M(8.0f)) * f14);
        l69Var.setTranslationY(an.M(16.0f) * f14);
        l69Var.setScaleX(an.V1(0.8f, 1.0f, interpolation2));
        l69Var.setScaleY(an.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ec9 ec9Var = this.h;
        setContentView(ec9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = q28.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ec9Var.setSystemUiVisibility(1792);
        an.o3(ec9Var, !fqd.I.o());
        an.s3(window, !fqd.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            jba.d(new hy8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = dme.a;
            tle.c(this.h);
        }
    }
}
