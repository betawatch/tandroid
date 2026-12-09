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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class d49 extends Dialog {
    public final RectF E;
    public final r45 F;
    public final sm0 G;
    public Bitmap H;
    public yv5 I;
    public float J;
    public float K;
    public boolean L;
    public final xo3 M;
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
    public final t09 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final b49 h;
    public final c49 n;
    public final b0d r;
    public final t1d s;
    public final mz8 w;
    public final TextView x;
    public final Paint y;

    public d49(final e eVar, t09 t09Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        r45 r45Var = new r45();
        this.F = r45Var;
        this.I = yv5.e;
        this.M = new xo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = t09Var;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = user != null && user.id == njc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !xi7.s1(eVar.getCurrentAccount()).n4.x0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        t09Var.getLocationOnScreen(new int[2]);
        rectF.set(t09Var.w);
        rectF.offset(r13[0], r13[1]);
        bm.T(getWindow());
        b49 b49Var = new b49(this, getContext());
        this.h = b49Var;
        c49 c49Var = new c49(this, getContext());
        this.n = c49Var;
        c49Var.setAlpha(0.0f);
        b49Var.addView(c49Var, k1f.c(-1.0f, -1));
        b49Var.setClipChildren(false);
        b49Var.setClipToPadding(false);
        b49Var.setOnClickListener(new zt8(this, (byte) 6));
        p68 p68Var = new p68((Object) this, (byte) 21);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(b49Var, p68Var);
        b0d b0dVar = new b0d(getContext());
        this.r = b0dVar;
        b0dVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = bkc.r(user);
        Locale locale = Locale.ROOT;
        b0dVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            b0dVar.setCardNumber(b0d.d(cardVar.address.toUpperCase(locale)));
        }
        b0dVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            b0dVar.P.c(q, false, true);
        }
        b0dVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: a49
            public final /* synthetic */ d49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                d49 d49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!d49Var.S) {
                            if (!d49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ozc.P0(d49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !d49Var.c ? null : new wd8((Object) d49Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ozc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), d49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!d49Var.S) {
                            if (d49Var.e) {
                                d49Var.V = new m09(eVar2, (byte) 2);
                            } else if (d49Var.d) {
                                d49Var.V = new m09(eVar2, (byte) 3);
                            } else if (d49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                d49Var.V = new x39(eVar2, cardVar2, (byte) 1);
                            }
                            d49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        b0dVar.setOnClickListener(new g20(b));
        b0dVar.setAlpha(0.0f);
        b49Var.addView(b0dVar, k1f.c(-2.0f, -2));
        t1d t1dVar = new t1d(eVar, b0dVar, null, cardVar);
        this.s = t1dVar;
        b49Var.addView(t1dVar, k1f.c(-1.0f, -1));
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.G = sm0Var;
        sm0Var.h = new prc(b49Var);
        sm0Var.i = b49Var;
        mz8 mz8Var = new mz8(getContext());
        this.w = mz8Var;
        qm0 c = sm0Var.c(mz8Var, new jm0(nwb.d6, eVar.getResourceProvider()), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        mz8Var.setBackground(c);
        w7f.b(mz8Var, 0.02f, 1.2f);
        l61 l61Var = new l61(eVar.getResourceProvider(), getContext(), true);
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        l61Var.setRoundRadius(19);
        CharSequence M0 = kh6.M0(z ? 2131742625 : z2 ? 2131742581 : 2131749014, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            wo2 wo2Var = new wo2(R.drawable.mini_gram_24, 0);
            wo2Var.c(bm.M(20.0f));
            wo2Var.y = -1;
            append.setSpan(wo2Var, 0, 1, 33);
            l61Var.i(append, false, true);
        } else {
            l61Var.i(M0, false, true);
        }
        l61Var.setStateListAnimator(null);
        mz8Var.addView(l61Var, k1f.e(-2, -1, 17));
        mz8Var.setContentDescription(M0);
        mz8Var.setOnClickListener(new View.OnClickListener(this) { // from class: a49
            public final /* synthetic */ d49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                d49 d49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!d49Var.S) {
                            if (!d49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    ozc.P0(d49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !d49Var.c ? null : new wd8((Object) d49Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                ozc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), d49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!d49Var.S) {
                            if (d49Var.e) {
                                d49Var.V = new m09(eVar2, (byte) 2);
                            } else if (d49Var.d) {
                                d49Var.V = new m09(eVar2, (byte) 3);
                            } else if (d49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                d49Var.V = new x39(eVar2, cardVar2, (byte) 1);
                            }
                            d49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        mz8Var.setAlpha(0.0f);
        mz8Var.setVisibility(c() ? 0 : 8);
        b49Var.addView(mz8Var, k1f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(kh6.M0(2131742607, null));
        } else if (user != null) {
            String k = bkc.k(user, true);
            textView.setText(yl5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? kh6.a0(null, null, 2131742609, k) : kh6.a0(null, null, 2131742610, k, c.x(b0d.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        b49Var.addView(textView, k1f.e(-2, -2, 49));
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
        b0d b0dVar = this.r;
        b0dVar.getClass();
        b0dVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new y39(this, (byte) 1));
        this.P.addListener(new v7(this, f, (byte) 5));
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
        this.F.b(null);
        this.H = null;
        if (this.V == null || this.a.getParentActivity() == null) {
            return;
        }
        Runnable runnable = this.V;
        this.V = null;
        bm.f3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = nwb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            b49 b49Var = this.h;
            if (b49Var.getWidth() > 0 && b49Var.getHeight() > 0) {
                o = bm.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) b49Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) b49Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(nwb.r1(0.41f, o ? -1 : -16777216));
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
        float interpolation = t63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float h = lu2.h(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = t63.h.getInterpolation(h);
        if (this.L) {
            double d = 6.614378f * h;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * h)));
        } else {
            f = interpolation2;
        }
        b0d b0dVar = this.r;
        float width = b0dVar.getWidth();
        float height = b0dVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float U1 = bm.U1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float U12 = bm.U1(centerX, b0dVar.getLeft() + f4, f);
        float U13 = bm.U1((f3 * interpolation) + (f2 - (f3 / 2.0f)), b0dVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - U12;
        float f9 = f2 - U13;
        float f10 = (((sin * f9) + (cos * f8)) / U1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / U1) + f5;
        float U14 = bm.U1(f10, f4, interpolation2);
        float U15 = bm.U1(f11, f5, interpolation2);
        float f12 = U14 - f4;
        float f13 = U15 - f5;
        b0dVar.setPivotX(U14);
        b0dVar.setPivotY(U15);
        b0dVar.setScaleX(U1);
        b0dVar.setScaleY(U1);
        b0dVar.setRotation(f7);
        b0dVar.setRotationX(35.0f * f6);
        b0dVar.setTranslationX((((cos * f12) - (sin * f13)) * U1) + ((U12 - b0dVar.getLeft()) - U14));
        b0dVar.setTranslationY(nq1.i(cos, f13, sin * f12, U1, (U13 - b0dVar.getTop()) - U15));
        b0dVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        b0dVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        mz8 mz8Var = this.w;
        mz8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-bm.M(8.0f)) * f14);
        mz8Var.setTranslationY(bm.M(16.0f) * f14);
        mz8Var.setScaleX(bm.U1(0.8f, 1.0f, interpolation2));
        mz8Var.setScaleY(bm.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        b49 b49Var = this.h;
        setContentView(b49Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = dv7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        b49Var.setSystemUiVisibility(1792);
        bm.m3(b49Var, !nwb.I.o());
        bm.q3(window, !nwb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            j2a.d(new mq8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = aqc.a;
            qpc.c(this.h);
        }
    }
}
