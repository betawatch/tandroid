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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class j49 extends Dialog {
    public final RectF H;
    public final y65 I;
    public final kn0 J;
    public Bitmap K;
    public dx5 L;
    public float M;
    public float N;
    public boolean O;
    public final bl2 P;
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
    public final w09 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final h49 h;
    public final i49 n;
    public final oof r;
    public final hqf s;
    public final am8 w;
    public final TextView x;
    public final Paint y;

    public j49(final e eVar, w09 w09Var, qzc qzcVar, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        long j;
        final byte b;
        int i;
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        y65 y65Var = new y65();
        this.I = y65Var;
        this.L = dx5.e;
        this.P = new bl2((byte) 17);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = w09Var;
        boolean z = qzcVar != null && qzcVar.id == b6f.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (qzcVar == null || z || !gj7.w1(eVar.getCurrentAccount()).r4.C0.f) ? false : true;
        this.c = z2;
        this.d = (qzcVar == null || z || z2) ? false : true;
        w09Var.getLocationOnScreen(new int[2]);
        rectF.set(w09Var.w);
        rectF.offset(r14[0], r14[1]);
        nm.T(getWindow());
        h49 h49Var = new h49(this, getContext());
        this.h = h49Var;
        i49 i49Var = new i49(this, getContext());
        this.n = i49Var;
        i49Var.setAlpha(0.0f);
        h49Var.addView(i49Var, nqh.c(-1.0f, -1));
        h49Var.setClipChildren(false);
        h49Var.setClipToPadding(false);
        h49Var.setOnClickListener(new fr8(this, (byte) 10));
        e58 e58Var = new e58(this, (byte) 24);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(h49Var, e58Var);
        oof oofVar = new oof(getContext());
        this.r = oofVar;
        oofVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = n6f.r(qzcVar);
        Locale locale = Locale.ROOT;
        oofVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            oofVar.setCardNumber(oof.d(cardVar.address.toUpperCase(locale)));
        }
        long j2 = cardVar.totalBalance();
        oofVar.j(currentAccount, j2);
        CharSequence s = c.F(currentAccount).s(j2, false);
        if (!TextUtils.isEmpty(s)) {
            oofVar.S.c(s, false, true);
        }
        oofVar.k(cardVar.hasStakedBalance() ? cardVar.staked_balance : 0L, (cardVar.hasStakedBalance() && cardVar.hasMonthlyProfit()) ? Math.max(0L, cardVar.monthly_profit) : 0L);
        final byte b2 = 0;
        oofVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: g49
            public final /* synthetic */ j49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                j49 j49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!j49Var.V) {
                            if (!j49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    cof.Z0(j49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !j49Var.c ? null : new o28((Object) j49Var, (Object) eVar2, (Object) cardVar2, (byte) 29), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                cof.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), j49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!j49Var.V) {
                            if (j49Var.e) {
                                j49Var.Y = new q09(eVar2, (byte) 3);
                            } else if (j49Var.d) {
                                j49Var.Y = new q09(eVar2, (byte) 4);
                            } else if (j49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                j49Var.Y = new e49(eVar2, cardVar2, (byte) 1);
                            }
                            j49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        oofVar.setOnClickListener(new z20((byte) 1));
        oofVar.setAlpha(0.0f);
        h49Var.addView(oofVar, nqh.c(-2.0f, -2));
        hqf hqfVar = new hqf(eVar, oofVar, null, cardVar);
        this.s = hqfVar;
        h49Var.addView(hqfVar, nqh.c(-1.0f, -1));
        kn0 kn0Var = new kn0(y65Var, y65Var, y65Var);
        this.J = kn0Var;
        kn0Var.h = new wff(h49Var);
        kn0Var.i = h49Var;
        am8 am8Var = new am8(getContext());
        this.w = am8Var;
        in0 c = kn0Var.c(am8Var, new bn0(aje.X5, eVar.getResourceProvider()), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        am8Var.setBackground(c);
        cxh.b(am8Var, 0.02f, 1.2f);
        v61 v61Var = new v61(eVar.getResourceProvider(), getContext(), true);
        v61Var.setUseWrapContent(true);
        v61Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        v61Var.setRoundRadius(19);
        CharSequence M0 = ki6.M0(z ? 2131742484 : z2 ? 2131742439 : 2131748918, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            j = 0;
            so2 so2Var = new so2(R.drawable.mini_gram_24, 0);
            so2Var.c(nm.M(20.0f));
            so2Var.y = -1;
            b = 1;
            append.setSpan(so2Var, 0, 1, 33);
            v61Var.i(append, false, true);
        } else {
            v61Var.i(M0, false, true);
            j = 0;
            b = 1;
        }
        v61Var.setStateListAnimator(null);
        am8Var.addView(v61Var, nqh.e(-2, -1, 17));
        am8Var.setContentDescription(M0);
        am8Var.setOnClickListener(new View.OnClickListener(this) { // from class: g49
            public final /* synthetic */ j49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                j49 j49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!j49Var.V) {
                            if (!j49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    cof.Z0(j49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !j49Var.c ? null : new o28((Object) j49Var, (Object) eVar2, (Object) cardVar2, (byte) 29), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                cof.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), j49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!j49Var.V) {
                            if (j49Var.e) {
                                j49Var.Y = new q09(eVar2, (byte) 3);
                            } else if (j49Var.d) {
                                j49Var.Y = new q09(eVar2, (byte) 4);
                            } else if (j49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                j49Var.Y = new e49(eVar2, cardVar2, (byte) 1);
                            }
                            j49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        am8Var.setAlpha(0.0f);
        int i2 = 8;
        am8Var.setVisibility(c() ? 0 : 8);
        h49Var.addView(am8Var, nqh.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ki6.M0(2131742465, null));
        } else if (qzcVar != null) {
            String k = n6f.k(qzcVar, true);
            long j3 = cardVar.totalBalance();
            boolean z3 = new BigDecimal(c.v(j3, false)).signum() == 0;
            String replace = c.z(oof.e(j3).toString()).toString().replace(' ', (char) 160);
            if (z3) {
                a0 = cardVar.hasStakedBalance() ? ki6.a0(null, null, 2131742467, k) : null;
                i = 0;
            } else {
                if (cardVar.hasStakedBalance()) {
                    long j4 = cardVar.staked_balance;
                    if (j4 > j) {
                        i = 0;
                        a0 = ki6.a0(null, null, 2131742468, k, replace, c.z(gsf.d(j4)).toString().replace(' ', (char) 160));
                    }
                }
                i = 0;
                a0 = ki6.a0(null, null, 2131742469, k, replace);
            }
            if (a0 != null) {
                textView.setText(ym5.b(a0, textView.getPaint()));
            }
            if (qzcVar != null && !TextUtils.isEmpty(textView.getText())) {
                i2 = i;
            }
            textView.setVisibility(i2);
            h49Var.addView(textView, nqh.e(-2, -2, 49));
        }
        i = 0;
        if (qzcVar != null) {
            i2 = i;
        }
        textView.setVisibility(i2);
        h49Var.addView(textView, nqh.e(-2, -2, 49));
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
        oof oofVar = this.r;
        oofVar.getClass();
        oofVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new d49(this, (byte) 0));
        this.S.addListener(new t7(this, f, (byte) 5));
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
        nm.h3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = aje.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            h49 h49Var = this.h;
            if (h49Var.getWidth() > 0 && h49Var.getHeight() > 0) {
                o = nm.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) h49Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) h49Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(aje.q1(0.41f, o ? -1 : -16777216));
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
        float interpolation = h63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = du2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = h63.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        oof oofVar = this.r;
        float width = oofVar.getWidth();
        float height = oofVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = nm.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float V12 = nm.V1(centerX, oofVar.getLeft() + f4, f);
        float V13 = nm.V1((f3 * interpolation) + (f2 - (f3 / 2.0f)), oofVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - V12;
        float f9 = f2 - V13;
        float f10 = (((sin * f9) + (cos * f8)) / V1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / V1) + f5;
        float V14 = nm.V1(f10, f4, interpolation2);
        float V15 = nm.V1(f11, f5, interpolation2);
        float f12 = V14 - f4;
        float f13 = V15 - f5;
        oofVar.setPivotX(V14);
        oofVar.setPivotY(V15);
        oofVar.setScaleX(V1);
        oofVar.setScaleY(V1);
        oofVar.setRotation(f7);
        oofVar.setRotationX(35.0f * f6);
        oofVar.setTranslationX((((cos * f12) - (sin * f13)) * V1) + ((V12 - oofVar.getLeft()) - V14));
        oofVar.setTranslationY(mq1.g(cos, f13, sin * f12, V1, (V13 - oofVar.getTop()) - V15));
        oofVar.setAlpha(this.M > 0.0f ? 1.0f : 0.0f);
        oofVar.setUseGyroscope(this.U * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        am8 am8Var = this.w;
        am8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-nm.M(8.0f)) * f14);
        am8Var.setTranslationY(nm.M(16.0f) * f14);
        am8Var.setScaleX(nm.V1(0.8f, 1.0f, interpolation2));
        am8Var.setScaleY(nm.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        h49 h49Var = this.h;
        setContentView(h49Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = yv7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        h49Var.setSystemUiVisibility(1792);
        nm.o3(h49Var, !aje.I.o());
        nm.s3(window, !aje.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (nm.O1(getContext())) {
            q2a.d(new xq8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = fef.a;
            vdf.c(this.h);
        }
    }
}
