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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class u49 extends Dialog {
    public final RectF E;
    public final f55 F;
    public final tm0 G;
    public Bitmap H;
    public sw5 I;
    public float J;
    public float K;
    public boolean L;
    public final jp3 M;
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
    public final l19 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final s49 h;
    public final t49 n;
    public final l1d r;
    public final e3d s;
    public final e09 w;
    public final TextView x;
    public final Paint y;

    public u49(final e eVar, l19 l19Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        f55 f55Var = new f55();
        this.F = f55Var;
        this.I = sw5.e;
        this.M = new jp3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = l19Var;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = user != null && user.id == wkc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !ij7.s1(eVar.getCurrentAccount()).n4.w0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        l19Var.getLocationOnScreen(new int[2]);
        rectF.set(l19Var.w);
        rectF.offset(r13[0], r13[1]);
        bm.T(getWindow());
        s49 s49Var = new s49(this, getContext());
        this.h = s49Var;
        t49 t49Var = new t49(this, getContext());
        this.n = t49Var;
        t49Var.setAlpha(0.0f);
        s49Var.addView(t49Var, x2f.c(-1.0f, -1));
        s49Var.setClipChildren(false);
        s49Var.setClipToPadding(false);
        s49Var.setOnClickListener(new mu8(this, (byte) 7));
        u78 u78Var = new u78((Object) this, (byte) 20);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(s49Var, u78Var);
        l1d l1dVar = new l1d(getContext());
        this.r = l1dVar;
        l1dVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = klc.r(user);
        Locale locale = Locale.ROOT;
        l1dVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            l1dVar.setCardNumber(l1d.d(cardVar.address.toUpperCase(locale)));
        }
        l1dVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            l1dVar.P.c(q, false, true);
        }
        l1dVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: r49
            public final /* synthetic */ u49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                u49 u49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!u49Var.S) {
                            if (!u49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    z0d.Q0(u49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !u49Var.c ? null : new ra8((Object) u49Var, (Object) eVar2, (Object) cardVar2, (byte) 22), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                z0d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), u49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!u49Var.S) {
                            if (u49Var.e) {
                                u49Var.V = new e19(eVar2, (byte) 3);
                            } else if (u49Var.d) {
                                u49Var.V = new e19(eVar2, (byte) 4);
                            } else if (u49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                u49Var.V = new o49(eVar2, cardVar2, (byte) 1);
                            }
                            u49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        l1dVar.setOnClickListener(new f20(b));
        l1dVar.setAlpha(0.0f);
        s49Var.addView(l1dVar, x2f.c(-2.0f, -2));
        e3d e3dVar = new e3d(eVar, l1dVar, null, cardVar);
        this.s = e3dVar;
        s49Var.addView(e3dVar, x2f.c(-1.0f, -1));
        tm0 tm0Var = new tm0(f55Var, f55Var, f55Var);
        this.G = tm0Var;
        tm0Var.h = new ysc(s49Var);
        tm0Var.i = s49Var;
        e09 e09Var = new e09(getContext());
        this.w = e09Var;
        rm0 c = tm0Var.c(e09Var, new km0(vxb.X5, eVar.getResourceProvider()), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        e09Var.setBackground(c);
        h9f.b(e09Var, 0.02f, 1.2f);
        o61 o61Var = new o61(eVar.getResourceProvider(), getContext(), true);
        o61Var.setUseWrapContent(true);
        o61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        o61Var.setRoundRadius(19);
        CharSequence M0 = fi6.M0(z ? 2131742594 : z2 ? 2131742550 : 2131748997, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            ip2 ip2Var = new ip2(R.drawable.mini_gram_24, 0);
            ip2Var.c(bm.M(20.0f));
            ip2Var.y = -1;
            append.setSpan(ip2Var, 0, 1, 33);
            o61Var.i(append, false, true);
        } else {
            o61Var.i(M0, false, true);
        }
        o61Var.setStateListAnimator(null);
        e09Var.addView(o61Var, x2f.e(-2, -1, 17));
        e09Var.setContentDescription(M0);
        e09Var.setOnClickListener(new View.OnClickListener(this) { // from class: r49
            public final /* synthetic */ u49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                u49 u49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!u49Var.S) {
                            if (!u49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    z0d.Q0(u49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !u49Var.c ? null : new ra8((Object) u49Var, (Object) eVar2, (Object) cardVar2, (byte) 22), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                z0d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), u49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!u49Var.S) {
                            if (u49Var.e) {
                                u49Var.V = new e19(eVar2, (byte) 3);
                            } else if (u49Var.d) {
                                u49Var.V = new e19(eVar2, (byte) 4);
                            } else if (u49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                u49Var.V = new o49(eVar2, cardVar2, (byte) 1);
                            }
                            u49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        e09Var.setAlpha(0.0f);
        e09Var.setVisibility(c() ? 0 : 8);
        s49Var.addView(e09Var, x2f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(fi6.M0(2131742576, null));
        } else if (user != null) {
            String k = klc.k(user, true);
            textView.setText(sm5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? fi6.a0(null, null, 2131742578, k) : fi6.a0(null, null, 2131742579, k, c.x(l1d.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        s49Var.addView(textView, x2f.e(-2, -2, 49));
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
        l1d l1dVar = this.r;
        l1dVar.getClass();
        l1dVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new p49(this, (byte) 1));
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
        this.F.c(null);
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
        boolean o = vxb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            s49 s49Var = this.h;
            if (s49Var.getWidth() > 0 && s49Var.getHeight() > 0) {
                o = bm.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) s49Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) s49Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(vxb.p1(0.41f, o ? -1 : -16777216));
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
        float interpolation = f73.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float g = zu2.g(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = f73.h.getInterpolation(g);
        if (this.L) {
            double d = 6.614378f * g;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * g)));
        } else {
            f = interpolation2;
        }
        l1d l1dVar = this.r;
        float width = l1dVar.getWidth();
        float height = l1dVar.getHeight();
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
        float U12 = bm.U1(centerX, l1dVar.getLeft() + f4, f);
        float U13 = bm.U1((f3 * interpolation) + (f2 - (f3 / 2.0f)), l1dVar.getTop() + f5, f);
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
        l1dVar.setPivotX(U14);
        l1dVar.setPivotY(U15);
        l1dVar.setScaleX(U1);
        l1dVar.setScaleY(U1);
        l1dVar.setRotation(f7);
        l1dVar.setRotationX(35.0f * f6);
        l1dVar.setTranslationX((((cos * f12) - (sin * f13)) * U1) + ((U12 - l1dVar.getLeft()) - U14));
        l1dVar.setTranslationY(ds1.j(cos, f13, sin * f12, U1, (U13 - l1dVar.getTop()) - U15));
        l1dVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        l1dVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        e09 e09Var = this.w;
        e09Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-bm.M(8.0f)) * f14);
        e09Var.setTranslationY(bm.M(16.0f) * f14);
        e09Var.setScaleX(bm.U1(0.8f, 1.0f, interpolation2));
        e09Var.setScaleY(bm.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        s49 s49Var = this.h;
        setContentView(s49Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = ov7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        s49Var.setSystemUiVisibility(1792);
        bm.m3(s49Var, !vxb.I.o());
        bm.q3(window, !vxb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            g3a.d(new cr8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = jrc.a;
            zqc.c(this.h);
        }
    }
}
