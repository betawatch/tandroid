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
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lx8 extends Dialog {
    public final RectF H;
    public final j25 I;
    public final bn0 J;
    public Bitmap K;
    public wr5 L;
    public float M;
    public float N;
    public boolean O;
    public final qg2 P;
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
    public final eu8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final ks5 h;
    public final zf8 n;
    public final e0g r;
    public final u1g s;
    public final eg8 w;
    public final TextView x;
    public final Paint y;

    public lx8(final e eVar, eu8 eu8Var, w8d w8dVar, final tud tudVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        boolean z;
        long j;
        int i;
        final byte b;
        int i2;
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        j25 j25Var = new j25();
        this.I = j25Var;
        this.L = wr5.e;
        this.P = new qg2((byte) 21);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = eu8Var;
        byte b2 = 0;
        boolean z2 = w8dVar != null && w8dVar.id == yhf.h(eVar.getCurrentAccount()).e();
        this.e = z2;
        boolean z3 = (w8dVar == null || z2 || !rd7.w1(eVar.getCurrentAccount()).r4.D0.f) ? false : true;
        this.c = z3;
        this.d = (w8dVar == null || z2 || z3) ? false : true;
        eu8Var.getLocationOnScreen(new int[2]);
        rectF.set(eu8Var.w);
        rectF.offset(r13[0], r13[1]);
        pm.T(getWindow());
        ks5 ks5Var = new ks5((byte) 20, getContext(), this);
        this.h = ks5Var;
        zf8 zf8Var = new zf8((byte) 5, getContext(), this);
        this.n = zf8Var;
        zf8Var.setAlpha(0.0f);
        ks5Var.addView(zf8Var, f2i.c(-1.0f, -1));
        ks5Var.setClipChildren(false);
        ks5Var.setClipToPadding(false);
        ks5Var.setOnClickListener(new cl8(this, (byte) 10));
        jx8 jx8Var = new jx8(this, b2);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ks5Var, jx8Var);
        e0g e0gVar = new e0g(getContext());
        this.r = e0gVar;
        e0gVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = hif.r(w8dVar);
        Locale locale = Locale.ROOT;
        e0gVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(tudVar.address)) {
            e0gVar.setCardNumber(e0g.d(tudVar.address.toUpperCase(locale)));
        }
        long a = odi.a(tudVar);
        e0gVar.j(currentAccount, a);
        CharSequence s = c.F(currentAccount).s(a, false);
        if (!TextUtils.isEmpty(s)) {
            e0gVar.S.c(s, false, true);
        }
        long j2 = TLObject.hasFlag(tudVar.flags, 4) ? tudVar.staked_balance : 0L;
        if (TLObject.hasFlag(tudVar.flags, 4) && TLObject.hasFlag(tudVar.flags, 8)) {
            z = z2;
            j = Math.max(0L, tudVar.monthly_profit);
        } else {
            z = z2;
            j = 0;
        }
        e0gVar.k(j2, j);
        final byte b3 = 0;
        e0gVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: kx8
            public final /* synthetic */ lx8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                tud tudVar2 = tudVar;
                e eVar2 = eVar;
                lx8 lx8Var = this.b;
                switch (b4) {
                    case 0:
                        if (!lx8Var.V) {
                            if (!lx8Var.e) {
                                if (!TextUtils.isEmpty(tudVar2.address)) {
                                    szf.Z0(lx8Var.getContext(), eVar2.getCurrentAccount(), tudVar2.address, false, !lx8Var.c ? null : new qv8(lx8Var, eVar2, tudVar2, (byte) 2), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                szf.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), lx8Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!lx8Var.V) {
                            if (lx8Var.e) {
                                lx8Var.Y = new yt8(eVar2, (byte) 3);
                            } else if (lx8Var.d) {
                                lx8Var.Y = new yt8(eVar2, (byte) 4);
                            } else if (lx8Var.c && !TextUtils.isEmpty(tudVar2.address)) {
                                lx8Var.Y = new ix8(eVar2, tudVar2, (byte) 1);
                            }
                            lx8Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        e0gVar.setOnClickListener(new t20((byte) 1));
        e0gVar.setAlpha(0.0f);
        ks5Var.addView(e0gVar, f2i.c(-2.0f, -2));
        u1g u1gVar = new u1g(eVar, e0gVar, null, tudVar);
        this.s = u1gVar;
        ks5Var.addView(u1gVar, f2i.c(-1.0f, -1));
        bn0 bn0Var = new bn0(j25Var, j25Var, j25Var);
        this.J = bn0Var;
        bn0Var.h = new vrf(ks5Var);
        bn0Var.i = ks5Var;
        eg8 eg8Var = new eg8(getContext());
        this.w = eg8Var;
        zm0 c = bn0Var.c(eg8Var, new sm0(eve.X5, eVar.getResourceProvider()), false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        eg8Var.setBackground(c);
        bai.b(eg8Var, 0.02f, 1.2f);
        e61 e61Var = new e61(eVar.getResourceProvider(), getContext(), true);
        e61Var.setUseWrapContent(true);
        e61Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        e61Var.setRoundRadius(19);
        CharSequence M0 = md6.M0(z ? 2131742385 : z3 ? 2131742340 : 2131748918, null);
        if (z3) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            jm2 jm2Var = new jm2(R.drawable.mini_gram_24, 0);
            jm2Var.c(pm.M(20.0f));
            i = -1;
            jm2Var.y = -1;
            b = 1;
            append.setSpan(jm2Var, 0, 1, 33);
            e61Var.i(append, false, true);
        } else {
            e61Var.i(M0, false, true);
            b = 1;
            i = -1;
        }
        e61Var.setStateListAnimator(null);
        eg8Var.addView(e61Var, f2i.e(-2, i, 17));
        eg8Var.setContentDescription(M0);
        eg8Var.setOnClickListener(new View.OnClickListener(this) { // from class: kx8
            public final /* synthetic */ lx8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                tud tudVar2 = tudVar;
                e eVar2 = eVar;
                lx8 lx8Var = this.b;
                switch (b4) {
                    case 0:
                        if (!lx8Var.V) {
                            if (!lx8Var.e) {
                                if (!TextUtils.isEmpty(tudVar2.address)) {
                                    szf.Z0(lx8Var.getContext(), eVar2.getCurrentAccount(), tudVar2.address, false, !lx8Var.c ? null : new qv8(lx8Var, eVar2, tudVar2, (byte) 2), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                szf.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), lx8Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!lx8Var.V) {
                            if (lx8Var.e) {
                                lx8Var.Y = new yt8(eVar2, (byte) 3);
                            } else if (lx8Var.d) {
                                lx8Var.Y = new yt8(eVar2, (byte) 4);
                            } else if (lx8Var.c && !TextUtils.isEmpty(tudVar2.address)) {
                                lx8Var.Y = new ix8(eVar2, tudVar2, (byte) 1);
                            }
                            lx8Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        eg8Var.setAlpha(0.0f);
        eg8Var.setVisibility(c() ? 0 : 8);
        ks5Var.addView(eg8Var, f2i.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(md6.M0(2131742366, null));
        } else if (w8dVar != null) {
            String k = hif.k(w8dVar, true);
            long a2 = odi.a(tudVar);
            boolean z4 = new BigDecimal(c.v(a2, false)).signum() == 0;
            String replace = c.z(e0g.e(a2).toString()).toString().replace(' ', (char) 160);
            int i3 = tudVar.flags;
            if (z4) {
                a0 = TLObject.hasFlag(i3, 4) ? md6.a0(null, null, 2131742368, k) : null;
                i2 = 0;
            } else {
                if (TLObject.hasFlag(i3, 4)) {
                    long j3 = tudVar.staked_balance;
                    if (j3 > 0) {
                        i2 = 0;
                        a0 = md6.a0(null, null, 2131742369, k, replace, c.z(mfi.d(j3)).toString().replace(' ', (char) 160));
                    }
                }
                i2 = 0;
                a0 = md6.a0(null, null, 2131742370, k, replace);
            }
            if (a0 != null) {
                textView.setText(yh5.b(a0, textView.getPaint()));
            }
            textView.setVisibility((w8dVar != null || TextUtils.isEmpty(textView.getText())) ? 8 : i2);
            ks5Var.addView(textView, f2i.e(-2, -2, 49));
        }
        i2 = 0;
        textView.setVisibility((w8dVar != null || TextUtils.isEmpty(textView.getText())) ? 8 : i2);
        ks5Var.addView(textView, f2i.e(-2, -2, 49));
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
        e0g e0gVar = this.r;
        e0gVar.getClass();
        e0gVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new gx8(this, (byte) 0));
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
        pm.h3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = eve.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            ks5 ks5Var = this.h;
            if (ks5Var.getWidth() > 0 && ks5Var.getHeight() > 0) {
                o = pm.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) ks5Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) ks5Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(eve.q1(0.41f, o ? -1 : -16777216));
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
        float interpolation = q33.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = sr2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = q33.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        e0g e0gVar = this.r;
        float width = e0gVar.getWidth();
        float height = e0gVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = pm.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float V12 = pm.V1(centerX, e0gVar.getLeft() + f4, f);
        float V13 = pm.V1((f3 * interpolation) + (f2 - (f3 / 2.0f)), e0gVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - V12;
        float f9 = f2 - V13;
        float f10 = (((sin * f9) + (cos * f8)) / V1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / V1) + f5;
        float V14 = pm.V1(f10, f4, interpolation2);
        float V15 = pm.V1(f11, f5, interpolation2);
        float f12 = V14 - f4;
        float f13 = V15 - f5;
        e0gVar.setPivotX(V14);
        e0gVar.setPivotY(V15);
        e0gVar.setScaleX(V1);
        e0gVar.setScaleY(V1);
        e0gVar.setRotation(f7);
        e0gVar.setRotationX(35.0f * f6);
        e0gVar.setTranslationX((((cos * f12) - (sin * f13)) * V1) + ((V12 - e0gVar.getLeft()) - V14));
        e0gVar.setTranslationY(op1.g(cos, f13, sin * f12, V1, (V13 - e0gVar.getTop()) - V15));
        e0gVar.setAlpha(this.M > 0.0f ? 1.0f : 0.0f);
        e0gVar.setUseGyroscope(this.U * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        eg8 eg8Var = this.w;
        eg8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-pm.M(8.0f)) * f14);
        eg8Var.setTranslationY(pm.M(16.0f) * f14);
        eg8Var.setScaleX(pm.V1(0.8f, 1.0f, interpolation2));
        eg8Var.setScaleY(pm.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ks5 ks5Var = this.h;
        setContentView(ks5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = jq7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ks5Var.setSystemUiVisibility(1792);
        pm.o3(ks5Var, !eve.I.o());
        pm.s3(window, !eve.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            fu9.d(new uk8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = eqf.a;
            upf.c(this.h);
        }
    }
}
