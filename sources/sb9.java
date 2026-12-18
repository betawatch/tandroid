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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class sb9 extends Dialog {
    public final RectF H;
    public final x95 I;
    public final jn0 J;
    public Bitmap K;
    public u16 L;
    public float M;
    public float N;
    public boolean O;
    public final re3 P;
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
    public final j89 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final qb9 h;
    public final rb9 n;
    public final hcd r;
    public final zdd s;
    public final d79 w;
    public final TextView x;
    public final Paint y;

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0190, code lost:
    
        if (r10 > 0) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb9(final e eVar, j89 j89Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        byte b;
        boolean z;
        long j;
        String str;
        final byte b2;
        int i;
        final byte b3;
        int i2;
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        x95 x95Var = new x95();
        this.I = x95Var;
        this.L = u16.e;
        this.P = new re3((byte) 12);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = j89Var;
        boolean z2 = user != null && user.id == ztc.h(eVar.getCurrentAccount()).e();
        this.e = z2;
        boolean z3 = (user == null || z2 || !ep7.s1(eVar.getCurrentAccount()).q4.x0.f) ? false : true;
        this.c = z3;
        this.d = (user == null || z2 || z3) ? false : true;
        j89Var.getLocationOnScreen(new int[2]);
        rectF.set(j89Var.w);
        rectF.offset(r13[0], r13[1]);
        cm.T(getWindow());
        qb9 qb9Var = new qb9(this, getContext());
        this.h = qb9Var;
        rb9 rb9Var = new rb9(this, getContext());
        this.n = rb9Var;
        rb9Var.setAlpha(0.0f);
        qb9Var.addView(rb9Var, zdf.c(-1.0f, -1));
        qb9Var.setClipChildren(false);
        qb9Var.setClipToPadding(false);
        qb9Var.setOnClickListener(new b19(this, (byte) 8));
        td8 td8Var = new td8(this, (byte) 22);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(qb9Var, td8Var);
        hcd hcdVar = new hcd(getContext());
        this.r = hcdVar;
        hcdVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = muc.r(user);
        Locale locale = Locale.ROOT;
        hcdVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            hcdVar.setCardNumber(hcd.d(cardVar.address.toUpperCase(locale)));
        }
        long j2 = cardVar.totalBalance();
        hcdVar.j(currentAccount, j2);
        CharSequence q = c.D(currentAccount).q(j2, false);
        if (!TextUtils.isEmpty(q)) {
            hcdVar.S.c(q, false, true);
        }
        boolean z4 = user != null && user.id == ztc.h(currentAccount).e();
        long j3 = cardVar.hasStakedBalance() ? cardVar.staked_balance : 0L;
        if (cardVar.hasStakedBalance()) {
            long j4 = cardVar.staked_balance;
            ce5 c = ce5.c(currentAccount);
            c.g(false);
            b = 0;
            TL_wallet.walletStakingInfo walletstakinginfo = ep7.s1(c.a).q4.B0.f ? c.b : null;
            if (walletstakinginfo != null) {
                if (z4 && walletstakinginfo.hasMonthlyProfit()) {
                    z = z2;
                    j = walletstakinginfo.monthly_profit;
                } else {
                    z = z2;
                }
                j = yfd.l(walletstakinginfo.apr, j4) / 12;
                v2b v2bVar = hcdVar.T;
                if (j3 > 0) {
                    v2bVar.setVisibility(8);
                    b2 = b;
                } else {
                    Object[] objArr = new Object[1];
                    objArr[b] = yfd.d(j3);
                    String a02 = on6.a0(null, null, 2131742453, objArr);
                    if (j > 0) {
                        Object[] objArr2 = new Object[1];
                        objArr2[b] = yfd.e(j, true);
                        str = on6.a0(null, null, 2131742693, objArr2);
                    } else {
                        str = null;
                    }
                    v2bVar.getClass();
                    v2bVar.e = new y2c(a02, 11.5f, cm.o());
                    v2bVar.f = str == null ? null : new y2c(str, 11.5f, null);
                    if (str != null) {
                        a02 = ((Object) a02) + " " + ((Object) str);
                    }
                    v2bVar.setContentDescription(a02);
                    v2bVar.requestLayout();
                    v2bVar.invalidate();
                    b2 = b;
                    v2bVar.setVisibility(b2);
                }
                hcdVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: pb9
                    public final /* synthetic */ sb9 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b2;
                        TL_wallet.card cardVar2 = cardVar;
                        e eVar2 = eVar;
                        sb9 sb9Var = this.b;
                        switch (b4) {
                            case 0:
                                if (!sb9Var.V) {
                                    if (!sb9Var.e) {
                                        if (!TextUtils.isEmpty(cardVar2.address)) {
                                            vbd.X0(sb9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !sb9Var.c ? null : new yf8((Object) sb9Var, (Object) eVar2, (Object) cardVar2, (byte) 25), eVar2.getResourceProvider());
                                            break;
                                        }
                                    } else {
                                        vbd.W0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), sb9Var.getContext());
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!sb9Var.V) {
                                    if (sb9Var.e) {
                                        sb9Var.Y = new c89(eVar2, (byte) 3);
                                    } else if (sb9Var.d) {
                                        sb9Var.Y = new c89(eVar2, (byte) 4);
                                    } else if (sb9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                        sb9Var.Y = new mb9(eVar2, cardVar2, (byte) 1);
                                    }
                                    sb9Var.dismiss();
                                    break;
                                }
                                break;
                        }
                    }
                });
                hcdVar.setOnClickListener(new p20((byte) 1));
                hcdVar.setAlpha(0.0f);
                qb9Var.addView(hcdVar, zdf.c(-2.0f, -2));
                zdd zddVar = new zdd(eVar, hcdVar, null, cardVar);
                this.s = zddVar;
                qb9Var.addView(zddVar, zdf.c(-1.0f, -1));
                jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
                this.J = jn0Var;
                jn0Var.h = new s3d(qb9Var);
                jn0Var.i = qb9Var;
                d79 d79Var = new d79(getContext());
                this.w = d79Var;
                hn0 c2 = jn0Var.c(d79Var, new an0(j6c.X5, eVar.getResourceProvider()), false);
                c2.r(cm.M(8.0f));
                c2.s(cm.M(22.0f));
                d79Var.setBackground(c2);
                nkf.b(d79Var, 0.02f, 1.2f);
                f71 f71Var = new f71(eVar.getResourceProvider(), getContext(), true);
                f71Var.setUseWrapContent(true);
                f71Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                f71Var.setRoundRadius(19);
                CharSequence M0 = on6.M0(!z ? 2131742557 : z3 ? 2131742512 : 2131748961, null);
                if (z3) {
                    f71Var.i(M0, false, true);
                    b3 = 1;
                    i = -1;
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
                    mq2 mq2Var = new mq2(R.drawable.mini_gram_24, 0);
                    mq2Var.c(cm.M(20.0f));
                    i = -1;
                    mq2Var.y = -1;
                    b3 = 1;
                    append.setSpan(mq2Var, 0, 1, 33);
                    f71Var.i(append, false, true);
                }
                f71Var.setStateListAnimator(null);
                d79Var.addView(f71Var, zdf.e(-2, i, 17));
                d79Var.setContentDescription(M0);
                d79Var.setOnClickListener(new View.OnClickListener(this) { // from class: pb9
                    public final /* synthetic */ sb9 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        TL_wallet.card cardVar2 = cardVar;
                        e eVar2 = eVar;
                        sb9 sb9Var = this.b;
                        switch (b4) {
                            case 0:
                                if (!sb9Var.V) {
                                    if (!sb9Var.e) {
                                        if (!TextUtils.isEmpty(cardVar2.address)) {
                                            vbd.X0(sb9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !sb9Var.c ? null : new yf8((Object) sb9Var, (Object) eVar2, (Object) cardVar2, (byte) 25), eVar2.getResourceProvider());
                                            break;
                                        }
                                    } else {
                                        vbd.W0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), sb9Var.getContext());
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!sb9Var.V) {
                                    if (sb9Var.e) {
                                        sb9Var.Y = new c89(eVar2, (byte) 3);
                                    } else if (sb9Var.d) {
                                        sb9Var.Y = new c89(eVar2, (byte) 4);
                                    } else if (sb9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                        sb9Var.Y = new mb9(eVar2, cardVar2, (byte) 1);
                                    }
                                    sb9Var.dismiss();
                                    break;
                                }
                                break;
                        }
                    }
                });
                d79Var.setAlpha(0.0f);
                d79Var.setVisibility(!c() ? 0 : 8);
                qb9Var.addView(d79Var, zdf.e(-2, 60, 81));
                TextView textView = new TextView(getContext());
                this.x = textView;
                textView.setTextSize(14.0f);
                textView.setTypeface(cm.o());
                textView.setGravity(17);
                textView.setLineSpacing(cm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                d();
                textView.setAlpha(0.0f);
                if (!z) {
                    textView.setText(on6.M0(2131742538, null));
                } else if (user != null) {
                    String k = muc.k(user, true);
                    long j5 = cardVar.totalBalance();
                    boolean z5 = new BigDecimal(c.t(j5, false)).signum() == 0;
                    String replace = c.x(hcd.e(j5).toString()).toString().replace(' ', (char) 160);
                    if (z5) {
                        a0 = on6.a0(null, null, 2131742540, k);
                        i2 = 0;
                    } else {
                        if (cardVar.hasStakedBalance()) {
                            long j6 = cardVar.staked_balance;
                            if (j6 > 0) {
                                i2 = 0;
                                a0 = on6.a0(null, null, 2131742541, k, replace, c.x(yfd.d(j6)).toString().replace(' ', (char) 160));
                            }
                        }
                        i2 = 0;
                        a0 = on6.a0(null, null, 2131742542, k, replace);
                    }
                    textView.setText(pr5.b(a0, textView.getPaint()));
                    textView.setVisibility(user != null ? i2 : 8);
                    qb9Var.addView(textView, zdf.e(-2, -2, 49));
                }
                i2 = 0;
                textView.setVisibility(user != null ? i2 : 8);
                qb9Var.addView(textView, zdf.e(-2, -2, 49));
            }
        } else {
            b = 0;
        }
        z = z2;
        j = 0;
        v2b v2bVar2 = hcdVar.T;
        if (j3 > 0) {
        }
        hcdVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: pb9
            public final /* synthetic */ sb9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                sb9 sb9Var = this.b;
                switch (b4) {
                    case 0:
                        if (!sb9Var.V) {
                            if (!sb9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    vbd.X0(sb9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !sb9Var.c ? null : new yf8((Object) sb9Var, (Object) eVar2, (Object) cardVar2, (byte) 25), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                vbd.W0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), sb9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!sb9Var.V) {
                            if (sb9Var.e) {
                                sb9Var.Y = new c89(eVar2, (byte) 3);
                            } else if (sb9Var.d) {
                                sb9Var.Y = new c89(eVar2, (byte) 4);
                            } else if (sb9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                sb9Var.Y = new mb9(eVar2, cardVar2, (byte) 1);
                            }
                            sb9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        hcdVar.setOnClickListener(new p20((byte) 1));
        hcdVar.setAlpha(0.0f);
        qb9Var.addView(hcdVar, zdf.c(-2.0f, -2));
        zdd zddVar2 = new zdd(eVar, hcdVar, null, cardVar);
        this.s = zddVar2;
        qb9Var.addView(zddVar2, zdf.c(-1.0f, -1));
        jn0 jn0Var2 = new jn0(x95Var, x95Var, x95Var);
        this.J = jn0Var2;
        jn0Var2.h = new s3d(qb9Var);
        jn0Var2.i = qb9Var;
        d79 d79Var2 = new d79(getContext());
        this.w = d79Var2;
        hn0 c22 = jn0Var2.c(d79Var2, new an0(j6c.X5, eVar.getResourceProvider()), false);
        c22.r(cm.M(8.0f));
        c22.s(cm.M(22.0f));
        d79Var2.setBackground(c22);
        nkf.b(d79Var2, 0.02f, 1.2f);
        f71 f71Var2 = new f71(eVar.getResourceProvider(), getContext(), true);
        f71Var2.setUseWrapContent(true);
        f71Var2.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        f71Var2.setRoundRadius(19);
        CharSequence M02 = on6.M0(!z ? 2131742557 : z3 ? 2131742512 : 2131748961, null);
        if (z3) {
        }
        f71Var2.setStateListAnimator(null);
        d79Var2.addView(f71Var2, zdf.e(-2, i, 17));
        d79Var2.setContentDescription(M02);
        d79Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pb9
            public final /* synthetic */ sb9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                sb9 sb9Var = this.b;
                switch (b4) {
                    case 0:
                        if (!sb9Var.V) {
                            if (!sb9Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    vbd.X0(sb9Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !sb9Var.c ? null : new yf8((Object) sb9Var, (Object) eVar2, (Object) cardVar2, (byte) 25), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                vbd.W0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), sb9Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!sb9Var.V) {
                            if (sb9Var.e) {
                                sb9Var.Y = new c89(eVar2, (byte) 3);
                            } else if (sb9Var.d) {
                                sb9Var.Y = new c89(eVar2, (byte) 4);
                            } else if (sb9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                sb9Var.Y = new mb9(eVar2, cardVar2, (byte) 1);
                            }
                            sb9Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        d79Var2.setAlpha(0.0f);
        d79Var2.setVisibility(!c() ? 0 : 8);
        qb9Var.addView(d79Var2, zdf.e(-2, 60, 81));
        TextView textView2 = new TextView(getContext());
        this.x = textView2;
        textView2.setTextSize(14.0f);
        textView2.setTypeface(cm.o());
        textView2.setGravity(17);
        textView2.setLineSpacing(cm.M(18.0f) - textView2.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView2.setAlpha(0.0f);
        if (!z) {
        }
        i2 = 0;
        textView2.setVisibility(user != null ? i2 : 8);
        qb9Var.addView(textView2, zdf.e(-2, -2, 49));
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
        hcd hcdVar = this.r;
        hcdVar.getClass();
        hcdVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new nb9(this, (byte) 1));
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
        this.I.c(null);
        this.K = null;
        if (this.Y == null || this.a.getParentActivity() == null) {
            return;
        }
        Runnable runnable = this.Y;
        this.Y = null;
        cm.f3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = j6c.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            qb9 qb9Var = this.h;
            if (qb9Var.getWidth() > 0 && qb9Var.getHeight() > 0) {
                o = cm.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) qb9Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) qb9Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(j6c.p1(0.41f, o ? -1 : -16777216));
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
        float interpolation = i83.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = xv2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = i83.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        hcd hcdVar = this.r;
        float width = hcdVar.getWidth();
        float height = hcdVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float U1 = cm.U1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float U12 = cm.U1(centerX, hcdVar.getLeft() + f4, f);
        float U13 = cm.U1((f3 * interpolation) + (f2 - (f3 / 2.0f)), hcdVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - U12;
        float f9 = f2 - U13;
        float f10 = (((sin * f9) + (cos * f8)) / U1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / U1) + f5;
        float U14 = cm.U1(f10, f4, interpolation2);
        float U15 = cm.U1(f11, f5, interpolation2);
        float f12 = U14 - f4;
        float f13 = U15 - f5;
        hcdVar.setPivotX(U14);
        hcdVar.setPivotY(U15);
        hcdVar.setScaleX(U1);
        hcdVar.setScaleY(U1);
        hcdVar.setRotation(f7);
        hcdVar.setRotationX(35.0f * f6);
        hcdVar.setTranslationX((((cos * f12) - (sin * f13)) * U1) + ((U12 - hcdVar.getLeft()) - U14));
        hcdVar.setTranslationY(fr1.g(cos, f13, sin * f12, U1, (U13 - hcdVar.getTop()) - U15));
        hcdVar.setAlpha(this.M > 0.0f ? 1.0f : 0.0f);
        hcdVar.setUseGyroscope(this.U * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        d79 d79Var = this.w;
        d79Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-cm.M(8.0f)) * f14);
        d79Var.setTranslationY(cm.M(16.0f) * f14);
        d79Var.setScaleX(cm.U1(0.8f, 1.0f, interpolation2));
        d79Var.setScaleY(cm.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        qb9 qb9Var = this.h;
        setContentView(qb9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = v18.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        qb9Var.setSystemUiVisibility(1792);
        cm.m3(qb9Var, !j6c.I.o());
        cm.q3(window, !j6c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cm.N1(getContext())) {
            cba.d(new zx8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = c2d.a;
            s1d.c(this.h);
        }
    }
}
