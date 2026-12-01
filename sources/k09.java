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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class k09 extends Dialog {
    public final RectF E;
    public final d25 F;
    public final wl0 G;
    public Bitmap H;
    public lt5 I;
    public float J;
    public float K;
    public boolean L;
    public final vn3 M;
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
    public final bx8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final i09 h;
    public final j09 n;
    public final owc r;
    public final hyc s;
    public final aw8 w;
    public final TextView x;
    public final Paint y;

    public k09(final e eVar, bx8 bx8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        int i;
        RectF rectF = new RectF();
        this.f = rectF;
        byte b = 3;
        this.y = new Paint(3);
        this.E = new RectF();
        d25 d25Var = new d25();
        this.F = d25Var;
        this.I = lt5.e;
        this.M = new vn3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = bx8Var;
        final byte b2 = 1;
        final byte b3 = 0;
        boolean z = user != null && user.id == bgc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !fg7.s1(eVar.getCurrentAccount()).l4.v0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        bx8Var.getLocationOnScreen(new int[2]);
        rectF.set(bx8Var.w);
        rectF.offset(r14[0], r14[1]);
        gl.T(getWindow());
        i09 i09Var = new i09(this, getContext());
        this.h = i09Var;
        j09 j09Var = new j09(this, getContext());
        this.n = j09Var;
        j09Var.setAlpha(0.0f);
        i09Var.addView(j09Var, uxe.c(-1.0f, -1));
        i09Var.setClipChildren(false);
        i09Var.setClipToPadding(false);
        i09Var.setOnClickListener(new gs8(this, b));
        d38 d38Var = new d38((Object) this, (byte) 21);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(i09Var, d38Var);
        owc owcVar = new owc(getContext());
        this.r = owcVar;
        owcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = ogc.r(user);
        Locale locale = Locale.ROOT;
        owcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            owcVar.setCardNumber(owc.d(cardVar.address.toUpperCase(locale)));
        }
        owcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            owcVar.P.c(q, false, true);
        }
        owcVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: h09
            public final /* synthetic */ k09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                k09 k09Var = this.b;
                switch (b4) {
                    case 0:
                        if (!k09Var.S) {
                            if (!k09Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    cwc.O0(k09Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !k09Var.c ? null : new pa8((Object) k09Var, (Object) eVar2, (Object) cardVar2, (byte) 17), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                cwc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), k09Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!k09Var.S) {
                            if (k09Var.e) {
                                k09Var.V = new vw8(eVar2, (byte) 22);
                            } else if (k09Var.d) {
                                k09Var.V = new vw8(eVar2, (byte) 23);
                            } else if (k09Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                k09Var.V = new e09(eVar2, cardVar2, (byte) 1);
                            }
                            k09Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        owcVar.setOnClickListener(new i10(b2));
        owcVar.setAlpha(0.0f);
        i09Var.addView(owcVar, uxe.c(-2.0f, -2));
        hyc hycVar = new hyc(eVar, owcVar, null, cardVar);
        this.s = hycVar;
        i09Var.addView(hycVar, uxe.c(-1.0f, -1));
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.G = wl0Var;
        wl0Var.h = new aoc(i09Var);
        wl0Var.i = i09Var;
        aw8 aw8Var = new aw8(getContext());
        this.w = aw8Var;
        ul0 c = wl0Var.c(aw8Var, new nl0(ctb.d6, eVar.getResourceProvider()), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        aw8Var.setBackground(c);
        f4f.b(aw8Var, 0.02f, 1.2f);
        o51 o51Var = new o51(eVar.getResourceProvider(), getContext(), true);
        o51Var.setUseWrapContent(true);
        o51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        o51Var.setRoundRadius(19);
        CharSequence M0 = ve6.M0(z ? 2131742684 : z2 ? 2131742640 : 2131749022, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            zn2 zn2Var = new zn2(R.drawable.mini_gram_24, 0);
            zn2Var.c(gl.M(20.0f));
            i = -1;
            zn2Var.y = -1;
            append.setSpan(zn2Var, 0, 1, 33);
            o51Var.i(append, false, true);
        } else {
            o51Var.i(M0, false, true);
            i = -1;
        }
        o51Var.setStateListAnimator(null);
        aw8Var.addView(o51Var, uxe.e(-2, i, 17));
        aw8Var.setContentDescription(M0);
        aw8Var.setOnClickListener(new View.OnClickListener(this) { // from class: h09
            public final /* synthetic */ k09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                k09 k09Var = this.b;
                switch (b4) {
                    case 0:
                        if (!k09Var.S) {
                            if (!k09Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    cwc.O0(k09Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !k09Var.c ? null : new pa8((Object) k09Var, (Object) eVar2, (Object) cardVar2, (byte) 17), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                cwc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), k09Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!k09Var.S) {
                            if (k09Var.e) {
                                k09Var.V = new vw8(eVar2, (byte) 22);
                            } else if (k09Var.d) {
                                k09Var.V = new vw8(eVar2, (byte) 23);
                            } else if (k09Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                k09Var.V = new e09(eVar2, cardVar2, (byte) 1);
                            }
                            k09Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        aw8Var.setAlpha(0.0f);
        aw8Var.setVisibility(c() ? 0 : 8);
        i09Var.addView(aw8Var, uxe.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ve6.M0(2131742666, null));
        } else if (user != null) {
            String k = ogc.k(user, true);
            textView.setText(lj5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? ve6.a0(null, null, 2131742668, k) : ve6.a0(null, null, 2131742669, k, c.x(owc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        i09Var.addView(textView, uxe.e(-2, -2, 49));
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
        owc owcVar = this.r;
        owcVar.getClass();
        owcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new f09(this, (byte) 1));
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
        gl.d3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = ctb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            i09 i09Var = this.h;
            if (i09Var.getWidth() > 0 && i09Var.getHeight() > 0) {
                o = gl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) i09Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) i09Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(ctb.p1(0.41f, o ? -1 : -16777216));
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
        float interpolation = q53.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = q53.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        owc owcVar = this.r;
        float width = owcVar.getWidth();
        float height = owcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = gl.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float S12 = gl.S1(centerX, owcVar.getLeft() + f4, f);
        float S13 = gl.S1((f3 * interpolation) + (f2 - (f3 / 2.0f)), owcVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - S12;
        float f9 = f2 - S13;
        float f10 = (((sin * f9) + (cos * f8)) / S1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / S1) + f5;
        float S14 = gl.S1(f10, f4, interpolation2);
        float S15 = gl.S1(f11, f5, interpolation2);
        float f12 = S14 - f4;
        float f13 = S15 - f5;
        owcVar.setPivotX(S14);
        owcVar.setPivotY(S15);
        owcVar.setScaleX(S1);
        owcVar.setScaleY(S1);
        owcVar.setRotation(f7);
        owcVar.setRotationX(35.0f * f6);
        owcVar.setTranslationX((((cos * f12) - (sin * f13)) * S1) + ((S12 - owcVar.getLeft()) - S14));
        owcVar.setTranslationY(pp1.g(cos, f13, sin * f12, S1, (S13 - owcVar.getTop()) - S15));
        owcVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        owcVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        aw8 aw8Var = this.w;
        aw8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-gl.M(8.0f)) * f14);
        aw8Var.setTranslationY(gl.M(16.0f) * f14);
        aw8Var.setScaleX(gl.S1(0.8f, 1.0f, interpolation2));
        aw8Var.setScaleY(gl.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        i09 i09Var = this.h;
        setContentView(i09Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = nr7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        i09Var.setSystemUiVisibility(1792);
        gl.k3(i09Var, !ctb.I.o());
        gl.o3(window, !ctb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            fz9.d(new bn8(this, (byte) 6));
            super.show();
            WeakHashMap weakHashMap = lmc.a;
            bmc.c(this.h);
        }
    }
}
