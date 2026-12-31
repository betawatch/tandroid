// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tw7 extends d61 {
    public idc g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public a25 k0;
    public final ArrayList l0;
    public pe m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public tw7(hd2 hd2Var, int i, wue wueVar) {
        super(hd2Var, i, wueVar);
        this.i0 = -1;
        this.l0 = new ArrayList();
        this.o0 = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        this.p0 = new float[8];
        this.q0 = new Path();
        this.r0 = new Path();
        this.s0 = new float[8];
        this.t0 = new RectF();
    }

    public static SpannableStringBuilder V(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.K2(str, false, pm.M(6.0f), -pm.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new fh3(pm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            yu1.p();
            spannableStringBuilder.setSpan(yu1.g(pm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // d61
    public final boolean A() {
        z77 z77Var = this.i;
        return z77Var != null && z77Var.D == 33;
    }

    @Override // d61
    public final boolean B() {
        z77 z77Var;
        idc idcVar = this.g0;
        return ((idcVar == null || idcVar.buyer) && (z77Var = this.i) != null && z77Var.D == 33) ? false : true;
    }

    @Override // d61
    public final boolean D() {
        idc idcVar = this.g0;
        return idcVar != null && this.h0 && uy7.l(this.c, idcVar.offer_id);
    }

    @Override // d61
    public final boolean E(float f, float f2) {
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // d61
    public final boolean F(z77 z77Var) {
        return true;
    }

    @Override // d61
    public final void I(z77 z77Var, tl1 tl1Var) {
        if (this.g0 == null) {
            return;
        }
        s82 s82Var = this.a;
        s82Var.playSoundEffect(0);
        e I = tl1Var != null ? tl1Var.I() : LaunchActivity.T();
        if (I != null) {
            final j41 b0 = j41.b0(I);
            if (this.g0.buyer) {
                final Context context = s82Var.getContext();
                int j1 = z77Var.j1();
                final idc idcVar = this.g0;
                HashMap hashMap = uy7.a;
                final long j = idcVar.offer_id;
                if (uy7.b(j)) {
                    qge qgeVar = new qge();
                    qgeVar.offer_msg_id = j1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    mc mcVar = new mc((byte) 0);
                    final wue wueVar = this.d;
                    connectionsManager.sendRequestTyped(qgeVar, mcVar, new rjf() { // from class: ty7
                        @Override // rjf
                        public final void a(Object obj, Object obj2) {
                            erd erdVar = (erd) obj;
                            jxb jxbVar = (jxb) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            wue wueVar2 = wueVar;
                            j41 j41Var = b0;
                            if (erdVar == null || erdVar.message == null) {
                                uy7.g(j2);
                                mz7.v(context2, i2, wueVar2, j41Var, jxbVar, null);
                                return;
                            }
                            t75 p = uy7.p(context2, wueVar2, j41Var, i2, erdVar);
                            if (p == null) {
                                uy7.g(j2);
                                return;
                            }
                            dw7 dw7Var = new dw7(context2, i2, idcVar, erdVar, p, wueVar2, j41Var);
                            int i3 = ly7.y2;
                            boolean[] zArr = new boolean[1];
                            ky7 ky7Var = new ky7(zArr, new Runnable[]{c.F(i2).m(p, new p(zArr, ky7Var, dw7Var, (byte) 24))}, dw7Var, (byte) 0);
                            pm.i3(ky7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = s82Var.getContext();
                final int j12 = z77Var.j1();
                final idc idcVar2 = this.g0;
                HashMap hashMap2 = uy7.a;
                final long j2 = idcVar2.offer_id;
                final int i2 = this.c;
                if (uy7.k(i2, j2)) {
                    uy7.r(b0);
                } else if (uy7.b(j2)) {
                    lge lgeVar = new lge();
                    lgeVar.offer_msg_id = j12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    mc mcVar2 = new mc((byte) 0);
                    final wue wueVar2 = this.d;
                    connectionsManager2.sendRequestTyped(lgeVar, mcVar2, new rjf() { // from class: sy7
                        @Override // rjf
                        public final void a(Object obj, Object obj2) {
                            erd erdVar = (erd) obj;
                            jxb jxbVar = (jxb) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            wue wueVar3 = wueVar2;
                            int i3 = i2;
                            j41 j41Var = b0;
                            if (erdVar == null || erdVar.message == null) {
                                uy7.g(j3);
                                if (jxbVar == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(jxbVar.text)) {
                                    mz7.v(context3, i3, wueVar3, j41Var, jxbVar, null);
                                    return;
                                } else {
                                    mz7.u(context3, wueVar3, rf6.M0(2131749414, null), null);
                                    return;
                                }
                            }
                            t75 p = uy7.p(context3, wueVar3, j41Var, i3, erdVar);
                            if (p == null) {
                                uy7.g(j3);
                                return;
                            }
                            grd grdVar = erdVar.gasless_message;
                            if (grdVar != null) {
                                try {
                                    t75 a = t75.a(grdVar);
                                    List list = a.g;
                                    if (list == null) {
                                        list = Collections.singletonList(a);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((t75) it.next()).e != 3) {
                                            a = null;
                                            break;
                                        }
                                    }
                                    p.f = a;
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                            }
                            idc idcVar3 = idcVar2;
                            fwc fwcVar = idcVar3.gift;
                            String j4 = fwcVar != null ? mz7.j(fwcVar) : "";
                            ly7 ly7Var = new ly7(context3, i3, idcVar3.gift, wueVar3);
                            ly7Var.c1(pm.X2(rf6.a0(null, null, 2131749430, j4, mz7.n(idcVar3.amount))), rf6.M0(2131749429, null));
                            String M0 = rf6.M0(2131749396, null);
                            SpannableStringBuilder o = mz7.o(idcVar3.amount);
                            mqe mqeVar = ly7Var.X1;
                            mqeVar.g(M0, o, null, null);
                            mz7.c(ly7Var, idcVar3.amount, idcVar3.fee_bps, wueVar3);
                            fwc fwcVar2 = idcVar3.gift;
                            if (fwcVar2 != null) {
                                mz7.b(ly7Var, fwcVar2);
                                if (idcVar3.gift.availability_total > 0) {
                                    mqeVar.g(rf6.M0(2131750180, null), rf6.H(',', "Gift2QuantityIssued1", idcVar3.gift.availability_issued).concat(rf6.H(',', "Gift2QuantityIssued2", idcVar3.gift.availability_total)), null, null);
                                }
                            }
                            tbd tbdVar = new tbd();
                            tbdVar.offer_address = idcVar3.offer_address;
                            tbdVar.price = idcVar3.amount;
                            fwc fwcVar3 = idcVar3.gift;
                            p.h = tbdVar;
                            p.i = fwcVar3;
                            long j5 = idcVar3.offer_id;
                            boolean[] zArr = new boolean[1];
                            uy7.j(j5, Long.MAX_VALUE);
                            ly7Var.setOnDismissListener(new py7(zArr, j5, (byte) 1));
                            ly7Var.u2.setVisibility(0);
                            String M02 = rf6.M0(2131749466, null);
                            p01 p01Var = new p01(context3, i3, j12, idcVar3, wueVar3, ly7Var);
                            k61 k61Var = ly7Var.a2;
                            k61Var.i(M02, false, true);
                            k61Var.setOnClickListener(new kx5(ly7Var, p01Var, (byte) 15));
                            int i4 = idcVar3.expires_at - 10;
                            uj6 uj6Var = new uj6((byte) 11);
                            ly7Var.l2 = i4;
                            ly7Var.m2 = uj6Var;
                            ly7Var.X0();
                            ly7Var.Z0(rf6.M0(2131749433, null));
                            ly7Var.o2 = 2131749476;
                            ly7Var.a1(p);
                            String str = j4;
                            ly7Var.Y0(new bb7(zArr, j5, i3, str, (byte) 15), new wu0(str, j5, i3, idcVar3), new my7(context3, i3, wueVar3, ly7Var, (byte) 0));
                            ly7Var.show();
                        }
                    });
                }
            }
        }
        s82Var.invalidate();
    }

    @Override // d61
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        wr0 wr0Var;
        fac facVar;
        fac facVar2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject O0;
        wue wueVar;
        int i3;
        SpannableStringBuilder X2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = pm.M(4.0f) + this.p;
        float M2 = (this.n - pm.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        wue wueVar2 = this.d;
        int i4 = -1;
        s82 s82Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                kq0 kq0Var = (kq0) arrayList.get(i5);
                float M3 = (pm.M(f3) + M2) * i5;
                RectF rectF = pm.P;
                rectF.set(M3, M, M3 + M2, kq0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    s82Var.W();
                    if (kq0Var.s == null) {
                        rq9 W = ave.W(ave.u0(ave.Yc, wueVar2), 6, 6);
                        kq0Var.s = W;
                        W.setCallback(s82Var);
                    }
                    kq0Var.s.setHotspot(f, f2);
                    kq0Var.s.setState(this.o0);
                    kq0Var.c(!kq0Var.m);
                    return true;
                }
                i5++;
                f3 = 4.0f;
            }
            return false;
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3 || (i = this.n0) == -1) {
                return false;
            }
            kq0 kq0Var2 = (kq0) arrayList.get(i);
            rq9 rq9Var = kq0Var2.s;
            if (rq9Var != null) {
                rq9Var.setState(StateSet.NOTHING);
            }
            kq0Var2.c(false);
            this.n0 = -1;
            s82Var.W();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        s82Var.playSoundEffect(0);
        kq0 kq0Var3 = (kq0) arrayList.get(this.n0);
        rq9 rq9Var2 = kq0Var3.s;
        if (rq9Var2 != null) {
            rq9Var2.setState(StateSet.NOTHING);
        }
        kq0Var3.c(false);
        if (s82Var.getDelegate() != null && !kq0Var3.m && (wr0Var = kq0Var3.j) != null) {
            final z77 z77Var = this.i;
            if (z77Var != null) {
                tl1 delegate = s82Var.getDelegate();
                byte b = wr0Var.a;
                if (b == 5) {
                    e I = delegate != null ? delegate.I() : null;
                    if (I != null) {
                        sk.s0(I, rf6.M0(2131749555, null), pm.X2(rf6.a0(null, null, 2131749556, nth.s(z77.E0(z77Var.k)))), rf6.M0(2131749557, null), true, new xc7(this, z77Var, I, (byte) 28));
                    }
                } else if (b == 6) {
                    fac facVar3 = z77Var.k;
                    if (facVar3 != null) {
                        gac gacVar = facVar3.action;
                        if (gacVar instanceof jdc) {
                            jdc jdcVar = (jdc) gacVar;
                            e R = LaunchActivity.R();
                            Context context = s82Var.getContext();
                            long E0 = z77.E0(z77Var.k);
                            int j1 = z77Var.j1();
                            int[] iArr = x05.F1;
                            wk n = wk.n(jdcVar.price);
                            xk xkVar = n.a;
                            int i6 = this.c;
                            xk xkVar2 = xk.a;
                            wk j3 = wk.j((n.b * (xkVar == xkVar2 ? gg7.w1(i6).r4.m.f() : gg7.w1(i6).r4.n.f())) / 1000, xkVar);
                            fwc fwcVar = jdcVar.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(fwcVar.title);
                            sb.append(" #");
                            String m = zo6.m(fwcVar.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                O0 = gg7.w1(i6).b2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                                O0 = gg7.w1(i6).O0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = O0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = xkVar == xk.b;
                            LinearLayout j4 = dd8.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new bxa(context, fwcVar, tLObject), g2i.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            bwe.X(textView, ave.d5, wueVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(pm.X2(xkVar == xkVar2 ? rf6.a0(null, null, 2131749533, d, nth.s(j2), m, d2) : rf6.a0(null, null, 2131749532, d, nth.s(j2), m, d2)));
                            j4.addView(textView, g2i.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            mqe mqeVar = new mqe(context, wueVar2);
                            frameLayout.addView(mqeVar, g2i.e(-1, -1, ws7.D1));
                            zxa.X0(mqeVar, l0b.i(fwcVar.attributes, vwc.class));
                            zxa.X0(mqeVar, l0b.i(fwcVar.attributes, twc.class));
                            zxa.X0(mqeVar, l0b.i(fwcVar.attributes, zwc.class));
                            j4.addView(frameLayout, g2i.t(-1, -2, 48, 23, 16, 23, 4));
                            wk k = wk.k(fwcVar.value_usd_amount / Math.pow(10.0d, wj0.h().g("USD")), xkVar);
                            if (k.c() <= 0.0d || fwcVar.value_usd_amount <= j) {
                                wueVar = wueVar2;
                            } else {
                                wueVar = wueVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    X2 = pm.X2(rf6.a0(null, null, 2131749582, vp1.o(round, "%"), fwcVar.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    X2 = pm.X2(rf6.a0(null, null, 2131749585, vp1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), fwcVar.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(X2);
                                bwe.X(textView2, z ? ave.j7 : ave.s6, wueVar);
                                j4.addView(textView2, g2i.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(n2b.e1(rf6.a0(null, null, 2131749550, d2), z3), new wt3(i2, i6, eVar));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e I2 = delegate != null ? delegate.I() : null;
                        if (I2 != null && (facVar2 = z77Var.k) != null) {
                            gac gacVar2 = facVar2.action;
                            if (gacVar2 instanceof gcc) {
                                final gcc gccVar = (gcc) gacVar2;
                                final byte b2 = 0;
                                sk.s0(I2, rf6.M0(gccVar.prev_value ? 2131744908 : 2131744897, null), rf6.M0(gccVar.prev_value ? 2131744909 : 2131744898, null), rf6.M0(2131744914, null), false, new Runnable(this) { // from class: sw7
                                    public final /* synthetic */ tw7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        gcc gccVar2 = gccVar;
                                        z77 z77Var2 = z77Var;
                                        tw7 tw7Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar2.prev_value, null);
                                                break;
                                            default:
                                                gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e I3 = delegate != null ? delegate.I() : null;
                        if (I3 != null && (facVar = z77Var.k) != null) {
                            gac gacVar3 = facVar.action;
                            if (gacVar3 instanceof gcc) {
                                final gcc gccVar2 = (gcc) gacVar3;
                                final byte b3 = 1;
                                sk.s0(I3, rf6.M0(gccVar2.new_value ? 2131744908 : 2131744897, null), rf6.M0(gccVar2.new_value ? 2131744907 : 2131744896, null), rf6.M0(2131744914, null), false, new Runnable(this) { // from class: sw7
                                    public final /* synthetic */ tw7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        gcc gccVar22 = gccVar2;
                                        z77 z77Var2 = z77Var;
                                        tw7 tw7Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar22.prev_value, null);
                                                break;
                                            default:
                                                gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar22.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
            i4 = -1;
        }
        this.n0 = i4;
        s82Var.W();
        return false;
    }

    @Override // d61
    public final void K(z77 z77Var, tl1 tl1Var) {
        fac facVar;
        fwc fwcVar;
        int i = z77Var.D;
        s82 s82Var = this.a;
        if (i != 33) {
            if (tl1Var != null) {
                tl1Var.p(s82Var);
                s82Var.playSoundEffect(0);
                return;
            }
            return;
        }
        z77 z77Var2 = this.i;
        if (z77Var2 == null || (facVar = z77Var2.k) == null) {
            return;
        }
        gac gacVar = facVar.action;
        if (gacVar instanceof idc) {
            fwcVar = ((idc) gacVar).gift;
        } else if (!(gacVar instanceof jdc)) {
            return;
        } else {
            fwcVar = ((jdc) gacVar).gift;
        }
        if (!(fwcVar instanceof nxc) || TextUtils.isEmpty(fwcVar.slug)) {
            return;
        }
        s82Var.playSoundEffect(0);
        zxa zxaVar = new zxa(s82Var.getContext(), this.c, 0L, this.d, null);
        zxaVar.p2(fwcVar.slug, (nxc) fwcVar, null);
        zxaVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // d61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(z77 z77Var, boolean z) {
        TLRPC.Document document;
        boolean z2;
        TLRPC.Document document2;
        pe peVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        gac gacVar = z77Var.k.action;
        int i = z77Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.e0(null);
            return;
        }
        boolean z3 = gacVar instanceof gcc;
        int i2 = -1;
        s82 s82Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (gacVar instanceof jdc) {
                jdc jdcVar = (jdc) gacVar;
                fwc fwcVar = jdcVar.gift;
                if (fwcVar != null) {
                    document2 = d0f.e(fwcVar);
                    N(jdcVar.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = jdcVar.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!z77Var.b4() && !jdcVar.accepted && !jdcVar.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new ur0[]{new wr0(5, 2131749579, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new wr0(6, 2131749589, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new pe((ur0[][]) arrayList2.toArray(new ur0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (gacVar instanceof idc) {
                idc idcVar = (idc) gacVar;
                fwc fwcVar2 = idcVar.gift;
                if (fwcVar2 != null) {
                    document = d0f.e(fwcVar2);
                    N(fwcVar2);
                } else {
                    document = null;
                }
                this.g0 = idcVar;
                this.h0 = uy7.i(i3, idcVar);
                this.i0 = -1;
                if (fwcVar2 instanceof nxc) {
                    a25 a25Var = this.k0;
                    if (a25Var == null) {
                        a25Var = new a25(s82Var, 0.85f);
                        this.k0 = a25Var;
                    }
                    if (idcVar.buyer || !(idcVar.accepted || idcVar.settled)) {
                        a25Var.e((twc) l0b.i(fwcVar2.attributes, twc.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(rf6.E(((nxc) fwcVar2).num, ',')), true);
                        document2 = document;
                    } else {
                        a25Var.f(-698031);
                        this.k0.h(10, rf6.M0(2131749438, null), false);
                    }
                }
                z2 = 8;
                document2 = document;
            }
            peVar = this.m0;
            if (peVar != null) {
                int length = ((ur0[][]) peVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((ur0[][]) this.m0.c)[i5].length;
                    int i6 = i4;
                    while (i6 < length2) {
                        ur0 ur0Var = ((ur0[][]) this.m0.c)[i5][i6];
                        boolean z5 = z2;
                        kq0 kq0Var = new kq0(new sr7(s82Var, (byte) 4));
                        kq0Var.j = (wr0) ur0Var;
                        int c = ur0Var.c();
                        if (c != 0) {
                            Drawable drawable = s82Var.getResources().getDrawable(c);
                            kq0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        kq0Var.f = pm.M(40.0f);
                        int i7 = kq0Var.g | 8;
                        kq0Var.g = i7;
                        int b = o3h.b(i7, 1, i6 == 0);
                        kq0Var.g = b;
                        kq0Var.g = o3h.b(b, 2, i6 == 1);
                        kq0Var.h = new ore(ur0Var.d(), (TextPaint) s82Var.P("paintChatBotButton"));
                        arrayList.add(kq0Var);
                        i6++;
                        z2 = z5;
                        i2 = -1;
                    }
                    i5++;
                    i2 = -1;
                    i4 = 0;
                }
            }
            imageReceiver.o0(i4);
            imageReceiver.k1 = null;
            if (document2 == null) {
                O(z77Var, document2, null);
                return;
            }
            return;
        }
        boolean z6 = ((gcc) gacVar).expired || ((long) z77Var.k.date) + gg7.w1(i3).r4.V.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!z77Var.b4() && !z6) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new ur0[]{new wr0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new wr0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new pe((ur0[][]) arrayList3.toArray(new ur0[arrayList3.size()][]), 0, (byte) 2);
        }
        z2 = 8;
        document2 = null;
        peVar = this.m0;
        if (peVar != null) {
        }
        imageReceiver.o0(i4);
        imageReceiver.k1 = null;
        if (document2 == null) {
        }
    }

    @Override // d61
    public final void T(z77 z77Var) {
        if (z77Var.D == 33) {
            this.n = Math.min(this.n, pm.M(220.0f));
            this.o = pm.M(78.0f);
        }
    }

    public final boolean W() {
        idc idcVar = this.g0;
        if (idcVar == null || !this.h0) {
            return false;
        }
        long j = idcVar.offer_id;
        Long l = (Long) uy7.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && uy7.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return uy7.k(i, j) || uy7.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, idc idcVar) {
        HashMap hashMap = uy7.a;
        CharSequence charSequence = null;
        if (idcVar.settled && !idcVar.accepted) {
            charSequence = rf6.M0(2131749420, null);
        } else if (!idcVar.accepted && !idcVar.declined) {
            if (idcVar.cancelled) {
                charSequence = rf6.M0(2131749419, null);
            } else if (idcVar.cancelling) {
                charSequence = rf6.M0(2131749424, null);
            } else {
                int max = Math.max(0, idcVar.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = idcVar.expired ? rf6.M0(2131749422, null) : max == 0 ? rf6.M0(2131749421, null) : pm.X2(rf6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
            }
        }
        if (charSequence == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        spannableStringBuilder2.append((CharSequence) "\n\n");
        spannableStringBuilder2.append(charSequence);
        return spannableStringBuilder2;
    }

    @Override // d61, q8
    public final int j() {
        return super.j() + (this.m0 != null ? pm.M(44.0f) : 0);
    }

    @Override // d61, q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float M = pm.M(16.0f);
        float[] fArr = this.s0;
        Arrays.fill(fArr, M);
        float M2 = pm.M(6.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override // d61
    public final void l(CharSequence charSequence) {
        String G;
        z77 z77Var = this.i;
        gac gacVar = z77Var.k.action;
        boolean z = gacVar instanceof idc;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            idc idcVar = (idc) gacVar;
            HashMap hashMap = uy7.a;
            this.i0 = Math.max(0, idcVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = rf6.M0(2131748415, null);
                } else {
                    charSequence2 = rf6.M0(idcVar.buyer ? 2131749413 : 2131749439, null);
                }
            }
            n(null, null, X(uy7.d(idcVar), idcVar), false, charSequence2, 11, null, this.n, this.h0 && !idcVar.buyer);
            return;
        }
        int i2 = z77Var.D;
        if (i2 == 33) {
            jdc jdcVar = (jdc) gacVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (jdcVar.accepted) {
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131749543, null)));
            } else if (jdcVar.declined) {
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, jdcVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131749542, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = rf6.G(i4, "ShortHoursAgo", new Object[0]) + " " + rf6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = rf6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = os2.n(1, 0, G);
                    }
                    zo6.v(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
            return;
        }
        if (i2 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
            return;
        }
        if (i2 == 35) {
            gcc gccVar = (gcc) gacVar;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = nth.t(gg7.w1(i).b2(Long.valueOf(z77.E0(z77Var.k))));
            if (gccVar.new_value) {
                spannableStringBuilder2.append(z77Var.b4() ? rf6.M0(2131744903, null) : pm.X2(rf6.a0(null, null, 2131744906, t)));
            } else {
                spannableStringBuilder2.append(z77Var.b4() ? rf6.M0(2131744892, null) : pm.X2(rf6.a0(null, null, 2131744895, t)));
            }
            if (gccVar.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744913, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744912, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744911, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744910, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744902, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744901, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744900, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744899, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // d61
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        s82 s82Var = this.a;
        s82Var.d0(f3, f4);
        float f5 = 4.0f;
        float M = pm.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - pm.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            kq0 kq0Var = (kq0) arrayList.get(i);
            float b = kq0Var.b();
            float M3 = (pm.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, kq0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = pm.M(Math.min(6.75f, oia.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((kq0Var.g & 9) == 9) {
                float M5 = pm.M(oia.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((kq0Var.g & 10) == 10) {
                float M6 = pm.M(oia.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, s82Var.N(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            rq9 rq9Var = kq0Var.s;
            if (rq9Var != null) {
                int i2 = (int) M;
                rq9Var.setBounds((int) M3, i2, (int) f7, kq0Var.f + i2);
                kq0Var.s.setAlpha(ws7.d4);
                kq0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = kq0Var.t != null ? pm.M(26.0f) : 0;
            float x = vp1.x(M2 - (kq0Var.h.j() + (kq0Var.t != null ? pm.M(f) : 0)), M7, f6, M3);
            Drawable drawable = kq0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((kq0Var.f - pm.M(24.0f)) / f6) + M), pm.M(24.0f) + i3, pm.M(24.0f) + ((int) (((kq0Var.f - pm.M(24.0f)) / f2) + M)));
                kq0Var.t.setAlpha(kq0Var.m ? 128 : ws7.d4);
                kq0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            kq0Var.h.p = Math.max(1, (((int) M2) - pm.M(15.0f)) - r4);
            kq0Var.h.f(canvas, x, (pm.M(40.0f) / f2) + M, kq0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // d61
    public final void r(Canvas canvas, z77 z77Var) {
        idc idcVar = this.g0;
        if (idcVar != null && this.k0 != null && (idcVar.gift instanceof nxc)) {
            float M = this.u + this.w + pm.M(10.0f) + pm.M(1.9805f);
            int M2 = (int) ((M + pm.M(48.0f)) - pm.M(40.800003f));
            int M3 = (int) ((this.v - pm.M(10.0f)) - pm.M(1.7f));
            this.k0.setBounds(M2 - pm.M(39.0f), M3, M2, pm.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        idc idcVar2 = this.g0;
        s82 s82Var = this.a;
        if (idcVar2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                s82Var.post(new dr7(this, this.i, (byte) 13));
            }
        }
        idc idcVar3 = this.g0;
        if (idcVar3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = uy7.a;
        int i = idcVar3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = uy7.i(i2, this.g0);
                s82Var.post(new dr7(this, this.i, (byte) 13));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(uy7.d(this.g0), this.g0));
        }
        s82Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // d61
    public final int t(z77 z77Var) {
        if (z77Var.D == 33) {
            return pm.M(78.0f);
        }
        return 0;
    }

    @Override // d61
    public final float w(z77 z77Var) {
        return z77Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // d61
    public final float y() {
        if (this.g0 != null) {
            return this.a.P("paintChatActionText").getTextSize();
        }
        z77 z77Var = this.i;
        return (z77Var == null || z77Var.D != 35) ? super.y() : pm.M(14.3f);
    }
}
