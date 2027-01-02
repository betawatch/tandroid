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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class du7 extends x51 {
    public dcc g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public e05 k0;
    public final ArrayList l0;
    public pe m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public du7(mc2 mc2Var, int i, ave aveVar) {
        super(mc2Var, i, aveVar);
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
        spannableStringBuilder.setSpan(new dg3(pm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            mu1.p();
            spannableStringBuilder.setSpan(mu1.g(pm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // x51
    public final boolean A() {
        n57 n57Var = this.i;
        return n57Var != null && n57Var.D == 33;
    }

    @Override // x51
    public final boolean B() {
        n57 n57Var;
        dcc dccVar = this.g0;
        return ((dccVar == null || dccVar.buyer) && (n57Var = this.i) != null && n57Var.D == 33) ? false : true;
    }

    @Override // x51
    public final boolean D() {
        dcc dccVar = this.g0;
        return dccVar != null && this.h0 && ew7.l(this.c, dccVar.offer_id);
    }

    @Override // x51
    public final boolean E(float f, float f2) {
        n57 n57Var = this.i;
        if (n57Var != null && n57Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // x51
    public final boolean F(n57 n57Var) {
        return true;
    }

    @Override // x51
    public final void I(n57 n57Var, ml1 ml1Var) {
        if (this.g0 == null) {
            return;
        }
        b82 b82Var = this.a;
        b82Var.playSoundEffect(0);
        e B = ml1Var != null ? ml1Var.B() : LaunchActivity.T();
        if (B != null) {
            final d41 b0 = d41.b0(B);
            if (this.g0.buyer) {
                final Context context = b82Var.getContext();
                int j1 = n57Var.j1();
                final dcc dccVar = this.g0;
                HashMap hashMap = ew7.a;
                final long j = dccVar.offer_id;
                if (ew7.b(j)) {
                    yge ygeVar = new yge();
                    ygeVar.offer_msg_id = j1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    mc mcVar = new mc((byte) 0);
                    final ave aveVar = this.d;
                    connectionsManager.sendRequestTyped(ygeVar, mcVar, new qjf() { // from class: dw7
                        @Override // qjf
                        public final void a(Object obj, Object obj2) {
                            jrd jrdVar = (jrd) obj;
                            bvb bvbVar = (bvb) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            ave aveVar2 = aveVar;
                            d41 d41Var = b0;
                            if (jrdVar == null || jrdVar.message == null) {
                                ew7.g(j2);
                                ww7.v(context2, i2, aveVar2, d41Var, bvbVar, null);
                                return;
                            }
                            x55 p = ew7.p(context2, aveVar2, d41Var, i2, jrdVar);
                            if (p == null) {
                                ew7.g(j2);
                                return;
                            }
                            ot7 ot7Var = new ot7(context2, i2, dccVar, jrdVar, p, aveVar2, d41Var);
                            int i3 = vv7.y2;
                            boolean[] zArr = new boolean[1];
                            uv7 uv7Var = new uv7(zArr, new Runnable[]{c.F(i2).m(p, new p(zArr, uv7Var, ot7Var, (byte) 24))}, ot7Var, (byte) 0);
                            pm.i3(uv7Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = b82Var.getContext();
                final int j12 = n57Var.j1();
                final dcc dccVar2 = this.g0;
                HashMap hashMap2 = ew7.a;
                final long j2 = dccVar2.offer_id;
                final int i2 = this.c;
                if (ew7.k(i2, j2)) {
                    ew7.r(b0);
                } else if (ew7.b(j2)) {
                    tge tgeVar = new tge();
                    tgeVar.offer_msg_id = j12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    mc mcVar2 = new mc((byte) 0);
                    final ave aveVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tgeVar, mcVar2, new qjf() { // from class: cw7
                        @Override // qjf
                        public final void a(Object obj, Object obj2) {
                            jrd jrdVar = (jrd) obj;
                            bvb bvbVar = (bvb) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            ave aveVar3 = aveVar2;
                            int i3 = i2;
                            d41 d41Var = b0;
                            if (jrdVar == null || jrdVar.message == null) {
                                ew7.g(j3);
                                if (bvbVar == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(bvbVar.text)) {
                                    ww7.v(context3, i3, aveVar3, d41Var, bvbVar, null);
                                    return;
                                } else {
                                    ww7.u(context3, aveVar3, md6.M0(2131749414, null), null);
                                    return;
                                }
                            }
                            x55 p = ew7.p(context3, aveVar3, d41Var, i3, jrdVar);
                            if (p == null) {
                                ew7.g(j3);
                                return;
                            }
                            lrd lrdVar = jrdVar.gasless_message;
                            if (lrdVar != null) {
                                try {
                                    x55 a = x55.a(lrdVar);
                                    List list = a.g;
                                    if (list == null) {
                                        list = Collections.singletonList(a);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((x55) it.next()).e != 3) {
                                            a = null;
                                            break;
                                        }
                                    }
                                    p.f = a;
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                            }
                            dcc dccVar3 = dccVar2;
                            cwc cwcVar = dccVar3.gift;
                            String j4 = cwcVar != null ? ww7.j(cwcVar) : "";
                            vv7 vv7Var = new vv7(context3, i3, dccVar3.gift, aveVar3);
                            vv7Var.c1(pm.X2(md6.a0(null, null, 2131749430, j4, ww7.n(dccVar3.amount))), md6.M0(2131749429, null));
                            String M0 = md6.M0(2131749396, null);
                            SpannableStringBuilder o = ww7.o(dccVar3.amount);
                            rqe rqeVar = vv7Var.X1;
                            rqeVar.g(M0, o, null, null);
                            ww7.c(vv7Var, dccVar3.amount, dccVar3.fee_bps, aveVar3);
                            cwc cwcVar2 = dccVar3.gift;
                            if (cwcVar2 != null) {
                                ww7.b(vv7Var, cwcVar2);
                                if (dccVar3.gift.availability_total > 0) {
                                    rqeVar.g(md6.M0(2131750180, null), md6.H(',', "Gift2QuantityIssued1", dccVar3.gift.availability_issued).concat(md6.H(',', "Gift2QuantityIssued2", dccVar3.gift.availability_total)), null, null);
                                }
                            }
                            xbd xbdVar = new xbd();
                            xbdVar.offer_address = dccVar3.offer_address;
                            xbdVar.price = dccVar3.amount;
                            cwc cwcVar3 = dccVar3.gift;
                            p.h = xbdVar;
                            p.i = cwcVar3;
                            long j5 = dccVar3.offer_id;
                            boolean[] zArr = new boolean[1];
                            ew7.j(j5, Long.MAX_VALUE);
                            vv7Var.setOnDismissListener(new zv7(zArr, j5, (byte) 1));
                            vv7Var.u2.setVisibility(0);
                            String M02 = md6.M0(2131749466, null);
                            k01 k01Var = new k01(context3, i3, j12, dccVar3, aveVar3, vv7Var);
                            e61 e61Var = vv7Var.a2;
                            e61Var.i(M02, false, true);
                            e61Var.setOnClickListener(new iv5(vv7Var, k01Var, (byte) 15));
                            int i4 = dccVar3.expires_at - 10;
                            ph6 ph6Var = new ph6((byte) 11);
                            vv7Var.l2 = i4;
                            vv7Var.m2 = ph6Var;
                            vv7Var.X0();
                            vv7Var.Z0(md6.M0(2131749433, null));
                            vv7Var.o2 = 2131749476;
                            vv7Var.a1(p);
                            String str = j4;
                            vv7Var.Y0(new o87(zArr, j5, i3, str, (byte) 15), new tu0(str, j5, i3, dccVar3), new wv7(context3, i3, aveVar3, vv7Var, (byte) 0));
                            vv7Var.show();
                        }
                    });
                }
            }
        }
        b82Var.invalidate();
    }

    @Override // x51
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        tr0 tr0Var;
        a9c a9cVar;
        a9c a9cVar2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject O0;
        ave aveVar;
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
        ave aveVar2 = this.d;
        int i4 = -1;
        b82 b82Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                hq0 hq0Var = (hq0) arrayList.get(i5);
                float M3 = (pm.M(f3) + M2) * i5;
                RectF rectF = pm.P;
                rectF.set(M3, M, M3 + M2, hq0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    b82Var.U();
                    if (hq0Var.s == null) {
                        km9 W = eve.W(eve.u0(eve.Yc, aveVar2), 6, 6);
                        hq0Var.s = W;
                        W.setCallback(b82Var);
                    }
                    hq0Var.s.setHotspot(f, f2);
                    hq0Var.s.setState(this.o0);
                    hq0Var.c(!hq0Var.m);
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
            hq0 hq0Var2 = (hq0) arrayList.get(i);
            km9 km9Var = hq0Var2.s;
            if (km9Var != null) {
                km9Var.setState(StateSet.NOTHING);
            }
            hq0Var2.c(false);
            this.n0 = -1;
            b82Var.U();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        b82Var.playSoundEffect(0);
        hq0 hq0Var3 = (hq0) arrayList.get(this.n0);
        km9 km9Var2 = hq0Var3.s;
        if (km9Var2 != null) {
            km9Var2.setState(StateSet.NOTHING);
        }
        hq0Var3.c(false);
        if (b82Var.getDelegate() != null && !hq0Var3.m && (tr0Var = hq0Var3.j) != null) {
            final n57 n57Var = this.i;
            if (n57Var != null) {
                ml1 delegate = b82Var.getDelegate();
                byte b = tr0Var.a;
                if (b == 5) {
                    e B = delegate != null ? delegate.B() : null;
                    if (B != null) {
                        sk.s0(B, md6.M0(2131749555, null), pm.X2(md6.a0(null, null, 2131749556, pth.s(n57.E0(n57Var.k)))), md6.M0(2131749557, null), true, new ka7(this, n57Var, B, (byte) 28));
                    }
                } else if (b == 6) {
                    a9c a9cVar3 = n57Var.k;
                    if (a9cVar3 != null) {
                        b9c b9cVar = a9cVar3.action;
                        if (b9cVar instanceof ecc) {
                            ecc eccVar = (ecc) b9cVar;
                            e R = LaunchActivity.R();
                            Context context = b82Var.getContext();
                            long E0 = n57.E0(n57Var.k);
                            int j1 = n57Var.j1();
                            int[] iArr = bz4.F1;
                            wk n = wk.n(eccVar.price);
                            xk xkVar = n.a;
                            int i6 = this.c;
                            xk xkVar2 = xk.a;
                            wk j3 = wk.j((n.b * (xkVar == xkVar2 ? rd7.w1(i6).r4.m.f() : rd7.w1(i6).r4.n.f())) / 1000, xkVar);
                            cwc cwcVar = eccVar.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(cwcVar.title);
                            sb.append(" #");
                            String n2 = tm6.n(cwcVar.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                O0 = rd7.w1(i6).b2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                                O0 = rd7.w1(i6).O0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = O0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = xkVar == xk.b;
                            LinearLayout j4 = s98.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new esa(context, cwcVar, tLObject), f2i.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            fwe.X(textView, eve.d5, aveVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(pm.X2(xkVar == xkVar2 ? md6.a0(null, null, 2131749533, d, pth.s(j2), n2, d2) : md6.a0(null, null, 2131749532, d, pth.s(j2), n2, d2)));
                            j4.addView(textView, f2i.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            rqe rqeVar = new rqe(context, aveVar2);
                            frameLayout.addView(rqeVar, f2i.e(-1, -1, jq7.D1));
                            bta.X0(rqeVar, nva.i(cwcVar.attributes, swc.class));
                            bta.X0(rqeVar, nva.i(cwcVar.attributes, qwc.class));
                            bta.X0(rqeVar, nva.i(cwcVar.attributes, wwc.class));
                            j4.addView(frameLayout, f2i.t(-1, -2, 48, 23, 16, 23, 4));
                            wk k = wk.k(cwcVar.value_usd_amount / Math.pow(10.0d, vj0.h().g("USD")), xkVar);
                            if (k.c() <= 0.0d || cwcVar.value_usd_amount <= j) {
                                aveVar = aveVar2;
                            } else {
                                aveVar = aveVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    X2 = pm.X2(md6.a0(null, null, 2131749582, op1.o(round, "%"), cwcVar.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    X2 = pm.X2(md6.a0(null, null, 2131749585, op1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), cwcVar.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(X2);
                                fwe.X(textView2, z ? eve.j7 : eve.s6, aveVar);
                                j4.addView(textView2, f2i.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(oxa.e1(md6.a0(null, null, 2131749550, d2), z3), new ms3(i2, i6, eVar));
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e B2 = delegate != null ? delegate.B() : null;
                        if (B2 != null && (a9cVar2 = n57Var.k) != null) {
                            b9c b9cVar2 = a9cVar2.action;
                            if (b9cVar2 instanceof abc) {
                                final abc abcVar = (abc) b9cVar2;
                                final byte b2 = 0;
                                sk.s0(B2, md6.M0(abcVar.prev_value ? 2131744908 : 2131744897, null), md6.M0(abcVar.prev_value ? 2131744909 : 2131744898, null), md6.M0(2131744914, null), false, new Runnable(this) { // from class: cu7
                                    public final /* synthetic */ du7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        abc abcVar2 = abcVar;
                                        n57 n57Var2 = n57Var;
                                        du7 du7Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                rd7.w1(du7Var.c).w5(n57.E0(n57Var2.k), n57Var2.j1(), abcVar2.prev_value, null);
                                                break;
                                            default:
                                                rd7.w1(du7Var.c).w5(n57.E0(n57Var2.k), n57Var2.j1(), abcVar2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e B3 = delegate != null ? delegate.B() : null;
                        if (B3 != null && (a9cVar = n57Var.k) != null) {
                            b9c b9cVar3 = a9cVar.action;
                            if (b9cVar3 instanceof abc) {
                                final abc abcVar2 = (abc) b9cVar3;
                                final byte b3 = 1;
                                sk.s0(B3, md6.M0(abcVar2.new_value ? 2131744908 : 2131744897, null), md6.M0(abcVar2.new_value ? 2131744907 : 2131744896, null), md6.M0(2131744914, null), false, new Runnable(this) { // from class: cu7
                                    public final /* synthetic */ du7 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        abc abcVar22 = abcVar2;
                                        n57 n57Var2 = n57Var;
                                        du7 du7Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                rd7.w1(du7Var.c).w5(n57.E0(n57Var2.k), n57Var2.j1(), abcVar22.prev_value, null);
                                                break;
                                            default:
                                                rd7.w1(du7Var.c).w5(n57.E0(n57Var2.k), n57Var2.j1(), abcVar22.new_value, null);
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
        b82Var.U();
        return false;
    }

    @Override // x51
    public final void K(n57 n57Var, ml1 ml1Var) {
        a9c a9cVar;
        cwc cwcVar;
        int i = n57Var.D;
        b82 b82Var = this.a;
        if (i != 33) {
            if (ml1Var != null) {
                ml1Var.u(b82Var);
                b82Var.playSoundEffect(0);
                return;
            }
            return;
        }
        n57 n57Var2 = this.i;
        if (n57Var2 == null || (a9cVar = n57Var2.k) == null) {
            return;
        }
        b9c b9cVar = a9cVar.action;
        if (b9cVar instanceof dcc) {
            cwcVar = ((dcc) b9cVar).gift;
        } else if (!(b9cVar instanceof ecc)) {
            return;
        } else {
            cwcVar = ((ecc) b9cVar).gift;
        }
        if (!(cwcVar instanceof kxc) || TextUtils.isEmpty(cwcVar.slug)) {
            return;
        }
        b82Var.playSoundEffect(0);
        bta btaVar = new bta(b82Var.getContext(), this.c, 0L, this.d, null);
        btaVar.p2(cwcVar.slug, (kxc) cwcVar, null);
        btaVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // x51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(n57 n57Var, boolean z) {
        dsb dsbVar;
        boolean z2;
        dsb dsbVar2;
        pe peVar;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        b9c b9cVar = n57Var.k.action;
        int i = n57Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i == 34) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.e0(null);
            return;
        }
        boolean z3 = b9cVar instanceof abc;
        int i2 = -1;
        b82 b82Var = this.a;
        int i3 = this.c;
        int i4 = 0;
        if (!z3) {
            if (b9cVar instanceof ecc) {
                ecc eccVar = (ecc) b9cVar;
                cwc cwcVar = eccVar.gift;
                if (cwcVar != null) {
                    dsbVar2 = dj0.n(cwcVar);
                    N(eccVar.gift);
                } else {
                    dsbVar2 = null;
                }
                boolean z4 = eccVar.expires_at < ConnectionsManager.getInstance(i3).getCurrentTime();
                if (!n57Var.b4() && !eccVar.accepted && !eccVar.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new rr0[]{new tr0(5, 2131749579, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new tr0(6, 2131749589, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new pe((rr0[][]) arrayList2.toArray(new rr0[arrayList2.size()][]), 0, (byte) 2);
                }
                z2 = 8;
            } else if (b9cVar instanceof dcc) {
                dcc dccVar = (dcc) b9cVar;
                cwc cwcVar2 = dccVar.gift;
                if (cwcVar2 != null) {
                    dsbVar = dj0.n(cwcVar2);
                    N(cwcVar2);
                } else {
                    dsbVar = null;
                }
                this.g0 = dccVar;
                this.h0 = ew7.i(i3, dccVar);
                this.i0 = -1;
                if (cwcVar2 instanceof kxc) {
                    e05 e05Var = this.k0;
                    if (e05Var == null) {
                        e05Var = new e05(b82Var, 0.85f);
                        this.k0 = e05Var;
                    }
                    if (dccVar.buyer || !(dccVar.accepted || dccVar.settled)) {
                        e05Var.e((qwc) nva.i(cwcVar2.attributes, qwc.class), false, false);
                        z2 = 8;
                        this.k0.h(9, "#".concat(md6.E(((kxc) cwcVar2).num, ',')), true);
                        dsbVar2 = dsbVar;
                    } else {
                        e05Var.f(-698031);
                        this.k0.h(10, md6.M0(2131749438, null), false);
                    }
                }
                z2 = 8;
                dsbVar2 = dsbVar;
            }
            peVar = this.m0;
            if (peVar != null) {
                int length = ((rr0[][]) peVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((rr0[][]) this.m0.c)[i5].length;
                    int i6 = i4;
                    while (i6 < length2) {
                        rr0 rr0Var = ((rr0[][]) this.m0.c)[i5][i6];
                        boolean z5 = z2;
                        hq0 hq0Var = new hq0(new xp7(b82Var, (byte) 3));
                        hq0Var.j = (tr0) rr0Var;
                        int c = rr0Var.c();
                        if (c != 0) {
                            Drawable drawable = b82Var.getResources().getDrawable(c);
                            hq0Var.t = drawable;
                            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                        }
                        hq0Var.f = pm.M(40.0f);
                        int i7 = hq0Var.g | 8;
                        hq0Var.g = i7;
                        int b = h3h.b(i7, 1, i6 == 0);
                        hq0Var.g = b;
                        hq0Var.g = h3h.b(b, 2, i6 == 1);
                        hq0Var.h = new tre(rr0Var.d(), (TextPaint) b82Var.P("paintChatBotButton"));
                        arrayList.add(hq0Var);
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
            if (dsbVar2 == null) {
                O(n57Var, dsbVar2, null);
                return;
            }
            return;
        }
        boolean z6 = ((abc) b9cVar).expired || ((long) n57Var.k.date) + rd7.w1(i3).r4.V.g(TimeUnit.SECONDS) < ((long) ConnectionsManager.getInstance(i3).getCurrentTime());
        if (!n57Var.b4() && !z6) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new rr0[]{new tr0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new tr0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
            this.m0 = new pe((rr0[][]) arrayList3.toArray(new rr0[arrayList3.size()][]), 0, (byte) 2);
        }
        z2 = 8;
        dsbVar2 = null;
        peVar = this.m0;
        if (peVar != null) {
        }
        imageReceiver.o0(i4);
        imageReceiver.k1 = null;
        if (dsbVar2 == null) {
        }
    }

    @Override // x51
    public final void T(n57 n57Var) {
        if (n57Var.D == 33) {
            this.n = Math.min(this.n, pm.M(220.0f));
            this.o = pm.M(78.0f);
        }
    }

    public final boolean W() {
        dcc dccVar = this.g0;
        if (dccVar == null || !this.h0) {
            return false;
        }
        long j = dccVar.offer_id;
        Long l = (Long) ew7.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && ew7.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return ew7.k(i, j) || ew7.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, dcc dccVar) {
        HashMap hashMap = ew7.a;
        CharSequence charSequence = null;
        if (dccVar.settled && !dccVar.accepted) {
            charSequence = md6.M0(2131749420, null);
        } else if (!dccVar.accepted && !dccVar.declined) {
            if (dccVar.cancelled) {
                charSequence = md6.M0(2131749419, null);
            } else if (dccVar.cancelling) {
                charSequence = md6.M0(2131749424, null);
            } else {
                int max = Math.max(0, dccVar.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = dccVar.expired ? md6.M0(2131749422, null) : max == 0 ? md6.M0(2131749421, null) : pm.X2(md6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // x51, q8
    public final int j() {
        return super.j() + (this.m0 != null ? pm.M(44.0f) : 0);
    }

    @Override // x51, q8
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

    @Override // x51
    public final void l(CharSequence charSequence) {
        String G;
        n57 n57Var = this.i;
        b9c b9cVar = n57Var.k.action;
        boolean z = b9cVar instanceof dcc;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            dcc dccVar = (dcc) b9cVar;
            HashMap hashMap = ew7.a;
            this.i0 = Math.max(0, dccVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = md6.M0(2131748415, null);
                } else {
                    charSequence2 = md6.M0(dccVar.buyer ? 2131749413 : 2131749439, null);
                }
            }
            n(null, null, X(ew7.d(dccVar), dccVar), false, charSequence2, 11, null, this.n, this.h0 && !dccVar.buyer);
            return;
        }
        int i2 = n57Var.D;
        if (i2 == 33) {
            ecc eccVar = (ecc) b9cVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (eccVar.accepted) {
                spannableStringBuilder.append((CharSequence) pm.X2(md6.M0(2131749543, null)));
            } else if (eccVar.declined) {
                spannableStringBuilder.append((CharSequence) pm.X2(md6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, eccVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) pm.X2(md6.M0(2131749542, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = md6.G(i4, "ShortHoursAgo", new Object[0]) + " " + md6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = md6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = sr2.n(1, 0, G);
                    }
                    tm6.w(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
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
            abc abcVar = (abc) b9cVar;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = pth.t(rd7.w1(i).b2(Long.valueOf(n57.E0(n57Var.k))));
            if (abcVar.new_value) {
                spannableStringBuilder2.append(n57Var.b4() ? md6.M0(2131744903, null) : pm.X2(md6.a0(null, null, 2131744906, t)));
            } else {
                spannableStringBuilder2.append(n57Var.b4() ? md6.M0(2131744892, null) : pm.X2(md6.a0(null, null, 2131744895, t)));
            }
            if (abcVar.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744913, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744912, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744911, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744910, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744902, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744901, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744900, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(md6.M0(2131744899, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // x51
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        b82 b82Var = this.a;
        b82Var.c0(f3, f4);
        float f5 = 4.0f;
        float M = pm.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - pm.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            hq0 hq0Var = (hq0) arrayList.get(i);
            float b = hq0Var.b();
            float M3 = (pm.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, hq0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = pm.M(Math.min(6.75f, yda.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((hq0Var.g & 9) == 9) {
                float M5 = pm.M(yda.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((hq0Var.g & 10) == 10) {
                float M6 = pm.M(yda.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, b82Var.N(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            km9 km9Var = hq0Var.s;
            if (km9Var != null) {
                int i2 = (int) M;
                km9Var.setBounds((int) M3, i2, (int) f7, hq0Var.f + i2);
                hq0Var.s.setAlpha(jq7.d4);
                hq0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = hq0Var.t != null ? pm.M(26.0f) : 0;
            float x = op1.x(M2 - (hq0Var.h.j() + (hq0Var.t != null ? pm.M(f) : 0)), M7, f6, M3);
            Drawable drawable = hq0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((hq0Var.f - pm.M(24.0f)) / f6) + M), pm.M(24.0f) + i3, pm.M(24.0f) + ((int) (((hq0Var.f - pm.M(24.0f)) / f2) + M)));
                hq0Var.t.setAlpha(hq0Var.m ? 128 : jq7.d4);
                hq0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            hq0Var.h.p = Math.max(1, (((int) M2) - pm.M(15.0f)) - r4);
            hq0Var.h.f(canvas, x, (pm.M(40.0f) / f2) + M, hq0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // x51
    public final void r(Canvas canvas, n57 n57Var) {
        dcc dccVar = this.g0;
        if (dccVar != null && this.k0 != null && (dccVar.gift instanceof kxc)) {
            float M = this.u + this.w + pm.M(10.0f) + pm.M(1.9805f);
            int M2 = (int) ((M + pm.M(48.0f)) - pm.M(40.800003f));
            int M3 = (int) ((this.v - pm.M(10.0f)) - pm.M(1.7f));
            this.k0.setBounds(M2 - pm.M(39.0f), M3, M2, pm.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        dcc dccVar2 = this.g0;
        b82 b82Var = this.a;
        if (dccVar2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                b82Var.post(new qo7(this, this.i, (byte) 13));
            }
        }
        dcc dccVar3 = this.g0;
        if (dccVar3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = ew7.a;
        int i = dccVar3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = ew7.i(i2, this.g0);
                b82Var.post(new qo7(this, this.i, (byte) 13));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(ew7.d(this.g0), this.g0));
        }
        b82Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // x51
    public final int t(n57 n57Var) {
        if (n57Var.D == 33) {
            return pm.M(78.0f);
        }
        return 0;
    }

    @Override // x51
    public final float w(n57 n57Var) {
        return n57Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // x51
    public final float y() {
        if (this.g0 != null) {
            return this.a.P("paintChatActionText").getTextSize();
        }
        n57 n57Var = this.i;
        return (n57Var == null || n57Var.D != 35) ? super.y() : pm.M(14.3f);
    }
}
