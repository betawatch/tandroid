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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class s39 extends Dialog {
    public final RectF E;
    public final r45 F;
    public final tm0 G;
    public Bitmap H;
    public xv5 I;
    public float J;
    public float K;
    public boolean L;
    public final wo3 M;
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
    public final j09 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final q39 h;
    public final r39 n;
    public final tzc r;
    public final k1d s;
    public final dz8 w;
    public final TextView x;
    public final Paint y;

    public s39(final e eVar, j09 j09Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        r45 r45Var = new r45();
        this.F = r45Var;
        this.I = xv5.e;
        this.M = new wo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = j09Var;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = user != null && user.id == djc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !li7.s1(eVar.getCurrentAccount()).n4.w0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        j09Var.getLocationOnScreen(new int[2]);
        rectF.set(j09Var.w);
        rectF.offset(r13[0], r13[1]);
        am.T(getWindow());
        q39 q39Var = new q39(this, getContext());
        this.h = q39Var;
        r39 r39Var = new r39(this, getContext());
        this.n = r39Var;
        r39Var.setAlpha(0.0f);
        q39Var.addView(r39Var, b1f.c(-1.0f, -1));
        q39Var.setClipChildren(false);
        q39Var.setClipToPadding(false);
        q39Var.setOnClickListener(new mt8(this, (byte) 7));
        e68 e68Var = new e68((Object) this, (byte) 21);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(q39Var, e68Var);
        tzc tzcVar = new tzc(getContext());
        this.r = tzcVar;
        tzcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = rjc.r(user);
        Locale locale = Locale.ROOT;
        tzcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            tzcVar.setCardNumber(tzc.d(cardVar.address.toUpperCase(locale)));
        }
        tzcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            tzcVar.P.c(q, false, true);
        }
        tzcVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: p39
            public final /* synthetic */ s39 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                s39 s39Var = this.b;
                switch (b3) {
                    case 0:
                        if (!s39Var.S) {
                            if (!s39Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    hzc.Q0(s39Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !s39Var.c ? null : new p98((Object) s39Var, (Object) eVar2, (Object) cardVar2, (byte) 20), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                hzc.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), s39Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!s39Var.S) {
                            if (s39Var.e) {
                                s39Var.V = new c09(eVar2, (byte) 3);
                            } else if (s39Var.d) {
                                s39Var.V = new c09(eVar2, (byte) 4);
                            } else if (s39Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                s39Var.V = new m39(eVar2, cardVar2, (byte) 1);
                            }
                            s39Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        tzcVar.setOnClickListener(new f20(b));
        tzcVar.setAlpha(0.0f);
        q39Var.addView(tzcVar, b1f.c(-2.0f, -2));
        k1d k1dVar = new k1d(eVar, tzcVar, null, cardVar);
        this.s = k1dVar;
        q39Var.addView(k1dVar, b1f.c(-1.0f, -1));
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.G = tm0Var;
        tm0Var.h = new frc(q39Var);
        tm0Var.i = q39Var;
        dz8 dz8Var = new dz8(getContext());
        this.w = dz8Var;
        rm0 c = tm0Var.c(dz8Var, new km0(jwb.d6, eVar.getResourceProvider()), false);
        c.r(am.M(8.0f));
        c.s(am.M(22.0f));
        dz8Var.setBackground(c);
        n7f.b(dz8Var, 0.02f, 1.2f);
        l61 l61Var = new l61(eVar.getResourceProvider(), getContext(), true);
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        l61Var.setRoundRadius(19);
        CharSequence M0 = jh6.M0(z ? 2131742611 : z2 ? 2131742567 : 2131749006, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            wo2 wo2Var = new wo2(R.drawable.mini_gram_24, 0);
            wo2Var.c(am.M(20.0f));
            wo2Var.y = -1;
            append.setSpan(wo2Var, 0, 1, 33);
            l61Var.i(append, false, true);
        } else {
            l61Var.i(M0, false, true);
        }
        l61Var.setStateListAnimator(null);
        dz8Var.addView(l61Var, b1f.e(-2, -1, 17));
        dz8Var.setContentDescription(M0);
        dz8Var.setOnClickListener(new View.OnClickListener(this) { // from class: p39
            public final /* synthetic */ s39 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                s39 s39Var = this.b;
                switch (b3) {
                    case 0:
                        if (!s39Var.S) {
                            if (!s39Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    hzc.Q0(s39Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !s39Var.c ? null : new p98((Object) s39Var, (Object) eVar2, (Object) cardVar2, (byte) 20), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                hzc.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), s39Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!s39Var.S) {
                            if (s39Var.e) {
                                s39Var.V = new c09(eVar2, (byte) 3);
                            } else if (s39Var.d) {
                                s39Var.V = new c09(eVar2, (byte) 4);
                            } else if (s39Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                s39Var.V = new m39(eVar2, cardVar2, (byte) 1);
                            }
                            s39Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        dz8Var.setAlpha(0.0f);
        dz8Var.setVisibility(c() ? 0 : 8);
        q39Var.addView(dz8Var, b1f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setLineSpacing(am.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(jh6.M0(2131742593, null));
        } else if (user != null) {
            String k = rjc.k(user, true);
            textView.setText(xl5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? jh6.a0(null, null, 2131742595, k) : jh6.a0(null, null, 2131742596, k, c.x(tzc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        q39Var.addView(textView, b1f.e(-2, -2, 49));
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
        tzc tzcVar = this.r;
        tzcVar.getClass();
        tzcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new n39(this, (byte) 1));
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
        am.f3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = jwb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            q39 q39Var = this.h;
            if (q39Var.getWidth() > 0 && q39Var.getHeight() > 0) {
                o = am.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) q39Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) q39Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(jwb.r1(0.41f, o ? -1 : -16777216));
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
        float interpolation = r63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float h = ku2.h(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = r63.h.getInterpolation(h);
        if (this.L) {
            double d = 6.614378f * h;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * h)));
        } else {
            f = interpolation2;
        }
        tzc tzcVar = this.r;
        float width = tzcVar.getWidth();
        float height = tzcVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float U1 = am.U1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float U12 = am.U1(centerX, tzcVar.getLeft() + f4, f);
        float U13 = am.U1((f3 * interpolation) + (f2 - (f3 / 2.0f)), tzcVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - U12;
        float f9 = f2 - U13;
        float f10 = (((sin * f9) + (cos * f8)) / U1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / U1) + f5;
        float U14 = am.U1(f10, f4, interpolation2);
        float U15 = am.U1(f11, f5, interpolation2);
        float f12 = U14 - f4;
        float f13 = U15 - f5;
        tzcVar.setPivotX(U14);
        tzcVar.setPivotY(U15);
        tzcVar.setScaleX(U1);
        tzcVar.setScaleY(U1);
        tzcVar.setRotation(f7);
        tzcVar.setRotationX(35.0f * f6);
        tzcVar.setTranslationX((((cos * f12) - (sin * f13)) * U1) + ((U12 - tzcVar.getLeft()) - U14));
        tzcVar.setTranslationY(kq1.i(cos, f13, sin * f12, U1, (U13 - tzcVar.getTop()) - U15));
        tzcVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        tzcVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        dz8 dz8Var = this.w;
        dz8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-am.M(8.0f)) * f14);
        dz8Var.setTranslationY(am.M(16.0f) * f14);
        dz8Var.setScaleX(am.U1(0.8f, 1.0f, interpolation2));
        dz8Var.setScaleY(am.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        q39 q39Var = this.h;
        setContentView(q39Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = ru7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        q39Var.setSystemUiVisibility(1792);
        am.m3(q39Var, !jwb.I.o());
        am.q3(window, !jwb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (am.N1(getContext())) {
            a2a.d(new cq8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = qpc.a;
            gpc.c(this.h);
        }
    }
}
