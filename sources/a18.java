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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a18 extends p61 {
    public vgc g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public u45 k0;
    public final ArrayList l0;
    public ne m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public a18(re2 re2Var, int i, ule uleVar) {
        super(re2Var, i, uleVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.K2(str, false, nm.M(6.0f), -nm.M(1.3f), 0.8f, org.telegram.messenger.beta.R.drawable.floating_check));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new wi3(nm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            aw1.p();
            spannableStringBuilder.setSpan(aw1.g(nm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // p61
    public final boolean A() {
        dc7 dc7Var = this.i;
        return dc7Var != null && dc7Var.D == 33;
    }

    @Override // p61
    public final boolean B() {
        dc7 dc7Var;
        vgc vgcVar = this.g0;
        return ((vgcVar == null || vgcVar.buyer) && (dc7Var = this.i) != null && dc7Var.D == 33) ? false : true;
    }

    @Override // p61
    public final boolean D() {
        vgc vgcVar = this.g0;
        return vgcVar != null && this.h0 && d38.l(this.c, vgcVar.offer_id);
    }

    @Override // p61
    public final boolean E(float f, float f2) {
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == 33 && this.s.contains(f, f2)) {
            return this.M == null || !this.t.contains(f, f2);
        }
        return false;
    }

    @Override // p61
    public final boolean F(dc7 dc7Var) {
        return true;
    }

    @Override // p61
    public final void I(dc7 dc7Var, mm1 mm1Var) {
        if (this.g0 == null) {
            return;
        }
        z92 z92Var = this.a;
        z92Var.playSoundEffect(0);
        e B = mm1Var != null ? mm1Var.B() : LaunchActivity.T();
        if (B != null) {
            final v41 b0 = v41.b0(B);
            if (this.g0.buyer) {
                final Context context = z92Var.getContext();
                int j1 = dc7Var.j1();
                final vgc vgcVar = this.g0;
                HashMap hashMap = d38.a;
                final long j = vgcVar.offer_id;
                if (d38.b(j)) {
                    p7e p7eVar = new p7e();
                    p7eVar.offer_msg_id = j1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    lc lcVar = new lc((byte) 0);
                    final ule uleVar = this.d;
                    connectionsManager.sendRequestTyped(p7eVar, lcVar, new nbf() { // from class: c38
                        @Override // nbf
                        public final void a(Object obj, Object obj2) {
                            mid midVar = (mid) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            ule uleVar2 = uleVar;
                            v41 v41Var = b0;
                            if (midVar == null || midVar.message == null) {
                                d38.g(j2);
                                v38.w(context2, i2, uleVar2, v41Var, tL_error, null);
                                return;
                            }
                            na5 p = d38.p(context2, uleVar2, v41Var, i2, midVar);
                            if (p == null) {
                                d38.g(j2);
                                return;
                            }
                            k08 k08Var = new k08(context2, i2, vgcVar, midVar, p, uleVar2, v41Var);
                            int i3 = u28.y2;
                            boolean[] zArr = new boolean[1];
                            s28 s28Var = new s28(zArr, new Runnable[]{c.F(i2).m(p, new p(zArr, s28Var, k08Var, (byte) 24))}, k08Var, (byte) 0);
                            nm.i3(s28Var, 5000L);
                        }
                    });
                }
            } else {
                final Context context2 = z92Var.getContext();
                final int j12 = dc7Var.j1();
                final vgc vgcVar2 = this.g0;
                HashMap hashMap2 = d38.a;
                final long j2 = vgcVar2.offer_id;
                final int i2 = this.c;
                if (d38.k(i2, j2)) {
                    d38.r(b0);
                } else if (d38.b(j2)) {
                    k7e k7eVar = new k7e();
                    k7eVar.offer_msg_id = j12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    lc lcVar2 = new lc((byte) 0);
                    final ule uleVar2 = this.d;
                    connectionsManager2.sendRequestTyped(k7eVar, lcVar2, new nbf() { // from class: b38
                        @Override // nbf
                        public final void a(Object obj, Object obj2) {
                            mid midVar = (mid) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            ule uleVar3 = uleVar2;
                            int i3 = i2;
                            v41 v41Var = b0;
                            if (midVar == null || midVar.message == null) {
                                d38.g(j3);
                                if (tL_error == null || !"STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                    v38.w(context3, i3, uleVar3, v41Var, tL_error, null);
                                    return;
                                } else {
                                    v38.u(context3, uleVar3, fj6.M0(2131749414, null), null);
                                    return;
                                }
                            }
                            na5 p = d38.p(context3, uleVar3, v41Var, i3, midVar);
                            if (p == null) {
                                d38.g(j3);
                                return;
                            }
                            oid oidVar = midVar.gasless_message;
                            if (oidVar != null) {
                                try {
                                    na5 a = na5.a(oidVar);
                                    List list = a.g;
                                    if (list == null) {
                                        list = Collections.singletonList(a);
                                    }
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        } else if (((na5) it.next()).e != 3) {
                                            a = null;
                                            break;
                                        }
                                    }
                                    p.f = a;
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                            }
                            vgc vgcVar3 = vgcVar2;
                            TL_stars.StarGift starGift = vgcVar3.gift;
                            String j4 = starGift != null ? v38.j(starGift) : "";
                            u28 u28Var = new u28(context3, i3, vgcVar3.gift, uleVar3);
                            u28Var.c1(nm.X2(fj6.a0(null, null, 2131749430, j4, v38.n(vgcVar3.amount))), fj6.M0(2131749429, null));
                            String M0 = fj6.M0(2131749396, null);
                            SpannableStringBuilder o = v38.o(vgcVar3.amount);
                            jhe jheVar = u28Var.X1;
                            jheVar.g(M0, o, null, null);
                            v38.c(u28Var, vgcVar3.amount, vgcVar3.fee_bps, uleVar3);
                            TL_stars.StarGift starGift2 = vgcVar3.gift;
                            if (starGift2 != null) {
                                v38.b(u28Var, starGift2);
                                if (vgcVar3.gift.availability_total > 0) {
                                    jheVar.g(fj6.M0(2131750180, null), fj6.H(',', "Gift2QuantityIssued1", vgcVar3.gift.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", vgcVar3.gift.availability_total)), null, null);
                                }
                            }
                            TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                            walletonchaingiftactionofferaccept.offer_address = vgcVar3.offer_address;
                            walletonchaingiftactionofferaccept.price = vgcVar3.amount;
                            TL_stars.StarGift starGift3 = vgcVar3.gift;
                            p.h = walletonchaingiftactionofferaccept;
                            p.i = starGift3;
                            long j5 = vgcVar3.offer_id;
                            boolean[] zArr = new boolean[1];
                            d38.j(j5, Long.MAX_VALUE);
                            u28Var.setOnDismissListener(new y28(zArr, j5, (byte) 1));
                            u28Var.u2.setVisibility(0);
                            String M02 = fj6.M0(2131749466, null);
                            a11 a11Var = new a11(context3, i3, j12, vgcVar3, uleVar3, u28Var);
                            w61 w61Var = u28Var.a2;
                            w61Var.i(M02, false, true);
                            w61Var.setOnClickListener(new wy5(u28Var, a11Var, (byte) 16));
                            int i4 = vgcVar3.expires_at - 10;
                            ln6 ln6Var = new ln6((byte) 11);
                            u28Var.l2 = i4;
                            u28Var.m2 = ln6Var;
                            u28Var.X0();
                            u28Var.Z0(fj6.M0(2131749433, null));
                            u28Var.o2 = 2131749476;
                            u28Var.a1(p);
                            String str = j4;
                            u28Var.Y0(new ef7(zArr, j5, i3, str, (byte) 15), new hv0(str, j5, i3, vgcVar3), new v28(context3, i3, uleVar3, u28Var, (byte) 0));
                            u28Var.show();
                        }
                    });
                }
            }
        }
        z92Var.invalidate();
    }

    @Override // p61
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        es0 es0Var;
        TLRPC.Message message;
        TLRPC.Message message2;
        long j;
        long j2;
        int i2;
        e eVar;
        TLObject O0;
        ule uleVar;
        int i3;
        SpannableStringBuilder X2;
        boolean z;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return false;
        }
        float f3 = 4.0f;
        float M = nm.M(4.0f) + this.p;
        float M2 = (this.n - nm.M(4.0f)) / 2.0f;
        int action = motionEvent.getAction();
        ule uleVar2 = this.d;
        int i4 = -1;
        z92 z92Var = this.a;
        if (action == 0) {
            this.n0 = -1;
            int i5 = 0;
            while (i5 < arrayList.size()) {
                sq0 sq0Var = (sq0) arrayList.get(i5);
                float M3 = (nm.M(f3) + M2) * i5;
                RectF rectF = nm.P;
                rectF.set(M3, M, M3 + M2, sq0Var.f + M);
                if (rectF.contains(f, f2)) {
                    this.n0 = i5;
                    z92Var.Y();
                    if (sq0Var.s == null) {
                        qw9 W = yle.W(yle.u0(yle.Yc, uleVar2), 6, 6);
                        sq0Var.s = W;
                        W.setCallback(z92Var);
                    }
                    sq0Var.s.setHotspot(f, f2);
                    sq0Var.s.setState(this.o0);
                    sq0Var.c(!sq0Var.m);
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
            sq0 sq0Var2 = (sq0) arrayList.get(i);
            qw9 qw9Var = sq0Var2.s;
            if (qw9Var != null) {
                qw9Var.setState(StateSet.NOTHING);
            }
            sq0Var2.c(false);
            this.n0 = -1;
            z92Var.Y();
            return false;
        }
        if (this.n0 == -1) {
            return false;
        }
        z92Var.playSoundEffect(0);
        sq0 sq0Var3 = (sq0) arrayList.get(this.n0);
        qw9 qw9Var2 = sq0Var3.s;
        if (qw9Var2 != null) {
            qw9Var2.setState(StateSet.NOTHING);
        }
        sq0Var3.c(false);
        if (z92Var.getDelegate() != null && !sq0Var3.m && (es0Var = sq0Var3.j) != null) {
            final dc7 dc7Var = this.i;
            if (dc7Var != null) {
                mm1 delegate = z92Var.getDelegate();
                byte b = es0Var.a;
                if (b == 5) {
                    e B = delegate != null ? delegate.B() : null;
                    if (B != null) {
                        qk.s0(B, fj6.M0(2131749555, null), nm.X2(fj6.a0(null, null, 2131749556, gj3.s(dc7.E0(dc7Var.k)))), fj6.M0(2131749557, null), true, new kh7(this, dc7Var, B, (byte) 28));
                    }
                } else if (b == 6) {
                    TLRPC.Message message3 = dc7Var.k;
                    if (message3 != null) {
                        aec aecVar = message3.action;
                        if (aecVar instanceof wgc) {
                            wgc wgcVar = (wgc) aecVar;
                            e R = LaunchActivity.R();
                            Context context = z92Var.getContext();
                            long E0 = dc7.E0(dc7Var.k);
                            int j1 = dc7Var.j1();
                            int[] iArr = o35.F1;
                            uk n = uk.n(wgcVar.price);
                            vk vkVar = n.a;
                            int i6 = this.c;
                            vk vkVar2 = vk.a;
                            uk j3 = uk.j((n.b * (vkVar == vkVar2 ? mk7.w1(i6).r4.m.f() : mk7.w1(i6).r4.n.f())) / 1000, vkVar);
                            TL_stars.StarGift starGift = wgcVar.gift;
                            StringBuilder sb = new StringBuilder();
                            sb.append(starGift.title);
                            sb.append(" #");
                            String m = zt6.m(starGift.num, ',', sb);
                            if (E0 >= 0) {
                                j = 0;
                                O0 = mk7.w1(i6).b2(Long.valueOf(E0));
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                            } else {
                                j = 0;
                                j2 = E0;
                                i2 = j1;
                                eVar = R;
                                O0 = mk7.w1(i6).O0(Long.valueOf(-j2));
                            }
                            TLObject tLObject = O0;
                            String d = n.d();
                            String d2 = j3.d();
                            boolean z2 = vkVar == vk.b;
                            LinearLayout j4 = y69.j(context, 1);
                            boolean z3 = z2;
                            j4.addView(new w3b(context, starGift, tLObject), euh.t(-1, -2, 48, 0, -4, 0, 0));
                            TextView textView = new TextView(context);
                            ane.X(textView, yle.d5, uleVar2);
                            textView.setTextSize(1, 16.0f);
                            textView.setText(nm.X2(vkVar == vkVar2 ? fj6.a0(null, null, 2131749533, d, gj3.s(j2), m, d2) : fj6.a0(null, null, 2131749532, d, gj3.s(j2), m, d2)));
                            j4.addView(textView, euh.t(-1, -2, 48, 24, 4, 24, 4));
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            frameLayout.setClipToPadding(false);
                            jhe jheVar = new jhe(context, uleVar2);
                            frameLayout.addView(jheVar, euh.e(-1, -1, ex7.D1));
                            v4b.X0(jheVar, h7b.i(starGift.attributes, lsc.class));
                            v4b.X0(jheVar, h7b.i(starGift.attributes, jsc.class));
                            v4b.X0(jheVar, h7b.i(starGift.attributes, psc.class));
                            j4.addView(frameLayout, euh.t(-1, -2, 48, 23, 16, 23, 4));
                            uk k = uk.k(starGift.value_usd_amount / Math.pow(10.0d, ck0.h().g("USD")), vkVar);
                            if (k.c() <= 0.0d || starGift.value_usd_amount <= j) {
                                uleVar = uleVar2;
                            } else {
                                uleVar = uleVar2;
                                if (k.b >= j3.b) {
                                    int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                    X2 = nm.X2(fj6.a0(null, null, 2131749582, oq1.o(round, "%"), starGift.title));
                                    z = round > 10;
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                    X2 = nm.X2(fj6.a0(null, null, 2131749585, oq1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                    z = false;
                                }
                                TextView textView2 = new TextView(context);
                                textView2.setTextSize(i3, 13.0f);
                                textView2.setGravity(17);
                                textView2.setText(X2);
                                ane.X(textView2, z ? yle.j7 : yle.s6, uleVar);
                                j4.addView(textView2, euh.t(-1, -2, 49, 40, 12, 40, 9));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                            alertDialog$Builder.n(j4);
                            alertDialog$Builder.j(l9b.d1(fj6.a0(null, null, 2131749550, d2), z3), new mv3(i2, i6, eVar));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.a.show();
                        }
                    }
                } else {
                    if (b == 7) {
                        e B2 = delegate != null ? delegate.B() : null;
                        if (B2 != null && (message2 = dc7Var.k) != null) {
                            aec aecVar2 = message2.action;
                            if (aecVar2 instanceof vfc) {
                                final vfc vfcVar = (vfc) aecVar2;
                                final byte b2 = 0;
                                qk.s0(B2, fj6.M0(vfcVar.prev_value ? 2131744908 : 2131744897, null), fj6.M0(vfcVar.prev_value ? 2131744909 : 2131744898, null), fj6.M0(2131744914, null), false, new Runnable(this) { // from class: z08
                                    public final /* synthetic */ a18 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        vfc vfcVar2 = vfcVar;
                                        dc7 dc7Var2 = dc7Var;
                                        a18 a18Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar2.prev_value, null);
                                                break;
                                            default:
                                                mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar2.new_value, null);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    } else if (b == 8) {
                        e B3 = delegate != null ? delegate.B() : null;
                        if (B3 != null && (message = dc7Var.k) != null) {
                            aec aecVar3 = message.action;
                            if (aecVar3 instanceof vfc) {
                                final vfc vfcVar2 = (vfc) aecVar3;
                                final byte b3 = 1;
                                qk.s0(B3, fj6.M0(vfcVar2.new_value ? 2131744908 : 2131744897, null), fj6.M0(vfcVar2.new_value ? 2131744907 : 2131744896, null), fj6.M0(2131744914, null), false, new Runnable(this) { // from class: z08
                                    public final /* synthetic */ a18 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        vfc vfcVar22 = vfcVar2;
                                        dc7 dc7Var2 = dc7Var;
                                        a18 a18Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar22.prev_value, null);
                                                break;
                                            default:
                                                mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar22.new_value, null);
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
        z92Var.Y();
        return false;
    }

    @Override // p61
    public final void K(dc7 dc7Var, mm1 mm1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = dc7Var.D;
        z92 z92Var = this.a;
        if (i != 33) {
            if (mm1Var != null) {
                mm1Var.q(z92Var);
                z92Var.playSoundEffect(0);
                return;
            }
            return;
        }
        dc7 dc7Var2 = this.i;
        if (dc7Var2 == null || (message = dc7Var2.k) == null) {
            return;
        }
        aec aecVar = message.action;
        if (aecVar instanceof vgc) {
            starGift = ((vgc) aecVar).gift;
        } else if (!(aecVar instanceof wgc)) {
            return;
        } else {
            starGift = ((wgc) aecVar).gift;
        }
        if (!(starGift instanceof TL_stars.TL_starGiftUnique) || TextUtils.isEmpty(starGift.slug)) {
            return;
        }
        z92Var.playSoundEffect(0);
        v4b v4bVar = new v4b(z92Var.getContext(), this.c, 0L, this.d, null);
        v4bVar.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
        v4bVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // p61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(dc7 dc7Var, boolean z) {
        TLRPC.Document document;
        TLRPC.Document document2;
        ne neVar;
        char c;
        int i;
        boolean z2;
        ArrayList arrayList = this.l0;
        arrayList.clear();
        this.m0 = null;
        this.g0 = null;
        aec aecVar = dc7Var.k.action;
        int i2 = dc7Var.D;
        ImageReceiver imageReceiver = this.e;
        if (i2 == 34) {
            imageReceiver.y0 = true;
            imageReceiver.k1 = null;
            imageReceiver.e0(null);
            return;
        }
        boolean z3 = aecVar instanceof vfc;
        byte b = 7;
        int i3 = -1;
        char c2 = '\b';
        z92 z92Var = this.a;
        int i4 = this.c;
        if (!z3) {
            if (aecVar instanceof wgc) {
                wgc wgcVar = (wgc) aecVar;
                TL_stars.StarGift starGift = wgcVar.gift;
                if (starGift != null) {
                    document2 = hre.e(starGift);
                    N(wgcVar.gift);
                } else {
                    document2 = null;
                }
                boolean z4 = wgcVar.expires_at < ConnectionsManager.getInstance(i4).getCurrentTime();
                if (!dc7Var.b4() && !wgcVar.accepted && !wgcVar.declined && !z4) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new cs0[]{new es0(5, 2131749579, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24), new es0(6, 2131749589, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24)});
                    this.m0 = new ne((cs0[][]) arrayList2.toArray(new cs0[arrayList2.size()][]), 0, (byte) 2);
                }
            } else if (aecVar instanceof vgc) {
                vgc vgcVar = (vgc) aecVar;
                TL_stars.StarGift starGift2 = vgcVar.gift;
                if (starGift2 != null) {
                    document = hre.e(starGift2);
                    N(starGift2);
                } else {
                    document = null;
                }
                this.g0 = vgcVar;
                this.h0 = d38.i(i4, vgcVar);
                this.i0 = -1;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    u45 u45Var = this.k0;
                    if (u45Var == null) {
                        u45Var = new u45(z92Var, 0.85f);
                        this.k0 = u45Var;
                    }
                    if (vgcVar.buyer || !(vgcVar.accepted || vgcVar.settled)) {
                        u45Var.e((jsc) h7b.i(starGift2.attributes, jsc.class), false, false);
                        this.k0.h(9, "#".concat(fj6.E(((TL_stars.TL_starGiftUnique) starGift2).num, ',')), true);
                    } else {
                        u45Var.f(-698031);
                        this.k0.h(10, fj6.M0(2131749438, null), false);
                    }
                }
                document2 = document;
            }
            neVar = this.m0;
            if (neVar != null) {
                int length = ((cs0[][]) neVar.c).length;
                int i5 = 0;
                while (i5 < length) {
                    int length2 = ((cs0[][]) this.m0.c)[i5].length;
                    int i6 = 0;
                    while (i6 < length2) {
                        cs0 cs0Var = ((cs0[][]) this.m0.c)[i5][i6];
                        sq0 sq0Var = new sq0(new kv7(z92Var, b));
                        sq0Var.j = (es0) cs0Var;
                        int c3 = cs0Var.c();
                        if (c3 != 0) {
                            Drawable drawable = z92Var.getResources().getDrawable(c3);
                            sq0Var.t = drawable;
                            c = c2;
                            drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                        } else {
                            c = c2;
                        }
                        sq0Var.f = nm.M(40.0f);
                        int i7 = sq0Var.g | 8;
                        sq0Var.g = i7;
                        int b2 = uvg.b(i7, 1, i6 == 0);
                        sq0Var.g = b2;
                        sq0Var.g = uvg.b(b2, 2, i6 == 1);
                        sq0Var.h = new mie(cs0Var.d(), (TextPaint) z92Var.S("paintChatBotButton"));
                        arrayList.add(sq0Var);
                        i6++;
                        c2 = c;
                        b = 7;
                        i3 = -1;
                    }
                    i5++;
                    b = 7;
                    i3 = -1;
                }
            }
            imageReceiver.o0(0);
            imageReceiver.k1 = null;
            if (document2 == null) {
                O(dc7Var, document2, null);
                return;
            }
            return;
        }
        long g = mk7.w1(i4).r4.V.g(TimeUnit.SECONDS);
        if (((vfc) aecVar).expired) {
            i = 0;
        } else {
            i = 0;
            if (dc7Var.k.date + g >= ConnectionsManager.getInstance(i4).getCurrentTime()) {
                z2 = false;
                if (!dc7Var.b4() && !z2) {
                    ArrayList arrayList3 = new ArrayList();
                    es0 es0Var = new es0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24);
                    es0 es0Var2 = new es0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24);
                    cs0[] cs0VarArr = new cs0[2];
                    cs0VarArr[i] = es0Var;
                    cs0VarArr[1] = es0Var2;
                    arrayList3.add(cs0VarArr);
                    this.m0 = new ne((cs0[][]) arrayList3.toArray(new cs0[arrayList3.size()][]), i, (byte) 2);
                }
            }
        }
        z2 = true;
        if (!dc7Var.b4()) {
            ArrayList arrayList32 = new ArrayList();
            es0 es0Var3 = new es0(7, 2131751337, org.telegram.messenger.beta.R.drawable.filled_bot_decline_24);
            es0 es0Var22 = new es0(8, 2131751338, org.telegram.messenger.beta.R.drawable.filled_bot_approve_24);
            cs0[] cs0VarArr2 = new cs0[2];
            cs0VarArr2[i] = es0Var3;
            cs0VarArr2[1] = es0Var22;
            arrayList32.add(cs0VarArr2);
            this.m0 = new ne((cs0[][]) arrayList32.toArray(new cs0[arrayList32.size()][]), i, (byte) 2);
        }
        document2 = null;
        neVar = this.m0;
        if (neVar != null) {
        }
        imageReceiver.o0(0);
        imageReceiver.k1 = null;
        if (document2 == null) {
        }
    }

    @Override // p61
    public final void T(dc7 dc7Var) {
        if (dc7Var.D == 33) {
            this.n = Math.min(this.n, nm.M(220.0f));
            this.o = nm.M(78.0f);
        }
    }

    public final boolean W() {
        vgc vgcVar = this.g0;
        if (vgcVar == null || !this.h0) {
            return false;
        }
        long j = vgcVar.offer_id;
        Long l = (Long) d38.a.get(Long.valueOf(j));
        if (l != null && l.longValue() > SystemClock.elapsedRealtime() && d38.b.contains(Long.valueOf(j))) {
            return true;
        }
        int i = this.c;
        return d38.k(i, j) || d38.m(i, j);
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, vgc vgcVar) {
        HashMap hashMap = d38.a;
        CharSequence charSequence = null;
        if (vgcVar.settled && !vgcVar.accepted) {
            charSequence = fj6.M0(2131749420, null);
        } else if (!vgcVar.accepted && !vgcVar.declined) {
            if (vgcVar.cancelled) {
                charSequence = fj6.M0(2131749419, null);
            } else if (vgcVar.cancelling) {
                charSequence = fj6.M0(2131749424, null);
            } else {
                int max = Math.max(0, vgcVar.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = vgcVar.expired ? fj6.M0(2131749422, null) : max == 0 ? fj6.M0(2131749421, null) : nm.X2(fj6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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

    @Override // p61, o8
    public final int j() {
        return super.j() + (this.m0 != null ? nm.M(44.0f) : 0);
    }

    @Override // p61, o8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float M = nm.M(16.0f);
        float[] fArr = this.s0;
        Arrays.fill(fArr, M);
        float M2 = nm.M(6.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override // p61
    public final void l(CharSequence charSequence) {
        String G;
        dc7 dc7Var = this.i;
        aec aecVar = dc7Var.k.action;
        boolean z = aecVar instanceof vgc;
        int i = this.c;
        CharSequence charSequence2 = null;
        if (z) {
            vgc vgcVar = (vgc) aecVar;
            HashMap hashMap = d38.a;
            this.i0 = Math.max(0, vgcVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    charSequence2 = fj6.M0(2131748415, null);
                } else {
                    charSequence2 = fj6.M0(vgcVar.buyer ? 2131749413 : 2131749439, null);
                }
            }
            n(null, null, X(d38.d(vgcVar), vgcVar), false, charSequence2, 11, null, this.n, this.h0 && !vgcVar.buyer);
            return;
        }
        int i2 = dc7Var.D;
        if (i2 == 33) {
            wgc wgcVar = (wgc) aecVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (wgcVar.accepted) {
                spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131749543, null)));
            } else if (wgcVar.declined) {
                spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, wgcVar.expires_at - ConnectionsManager.getInstance(i).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131749542, null)));
                } else {
                    int i3 = max / 60;
                    int i4 = max / 3600;
                    if (i4 > 0) {
                        G = fj6.G(i4, "ShortHoursAgo", new Object[0]) + " " + fj6.G(i3 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = fj6.G(i3, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = eu2.n(1, 0, G);
                    }
                    zt6.v(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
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
            vfc vfcVar = (vfc) aecVar;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = gj3.t(mk7.w1(i).b2(Long.valueOf(dc7.E0(dc7Var.k))));
            if (vfcVar.new_value) {
                spannableStringBuilder2.append(dc7Var.b4() ? fj6.M0(2131744903, null) : nm.X2(fj6.a0(null, null, 2131744906, t)));
            } else {
                spannableStringBuilder2.append(dc7Var.b4() ? fj6.M0(2131744892, null) : nm.X2(fj6.a0(null, null, 2131744895, t)));
            }
            if (vfcVar.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744913, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744912, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744911, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744910, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744902, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744901, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744900, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744899, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override // p61
    public final void o(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList = this.l0;
        if (arrayList.isEmpty()) {
            return;
        }
        float f3 = this.k;
        float f4 = this.l;
        z92 z92Var = this.a;
        z92Var.f0(f3, f4);
        float f5 = 4.0f;
        float M = nm.M(4.0f) + this.p;
        float f6 = 2.0f;
        float M2 = (this.n - nm.M(4.0f)) / 2.0f;
        int i = 0;
        while (i < arrayList.size()) {
            sq0 sq0Var = (sq0) arrayList.get(i);
            float b = sq0Var.b();
            float M3 = (nm.M(f5) + M2) * i;
            float f7 = M3 + M2;
            RectF rectF = this.t0;
            rectF.set(M3, M, f7, sq0Var.f + M);
            canvas.save();
            if (b != 1.0f) {
                f = f5;
                canvas.scale(b, b, rectF.centerX(), rectF.centerY());
            } else {
                f = f5;
            }
            float M4 = nm.M(Math.min(6.75f, apa.U0));
            float[] fArr = this.p0;
            Arrays.fill(fArr, M4);
            if ((sq0Var.g & 9) == 9) {
                float M5 = nm.M(apa.U0);
                fArr[7] = M5;
                fArr[6] = M5;
            }
            if ((sq0Var.g & 10) == 10) {
                float M6 = nm.M(apa.U0);
                fArr[5] = M6;
                fArr[4] = M6;
            }
            this.q0.rewind();
            this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.q0, z92Var.Q(1.0f, 1));
            canvas.save();
            canvas.clipPath(this.q0);
            qw9 qw9Var = sq0Var.s;
            if (qw9Var != null) {
                int i2 = (int) M;
                qw9Var.setBounds((int) M3, i2, (int) f7, sq0Var.f + i2);
                sq0Var.s.setAlpha(ex7.d4);
                sq0Var.s.draw(canvas);
            }
            canvas.restore();
            canvas.save();
            float M7 = sq0Var.t != null ? nm.M(26.0f) : 0;
            float x = oq1.x(M2 - (sq0Var.h.j() + (sq0Var.t != null ? nm.M(f) : 0)), M7, f6, M3);
            Drawable drawable = sq0Var.t;
            if (drawable != null) {
                int i3 = (int) x;
                f2 = f6;
                drawable.setBounds(i3, (int) (((sq0Var.f - nm.M(24.0f)) / f6) + M), nm.M(24.0f) + i3, nm.M(24.0f) + ((int) (((sq0Var.f - nm.M(24.0f)) / f2) + M)));
                sq0Var.t.setAlpha(sq0Var.m ? 128 : ex7.d4);
                sq0Var.t.draw(canvas);
                x += M7;
            } else {
                f2 = f6;
            }
            sq0Var.h.p = Math.max(1, (((int) M2) - nm.M(15.0f)) - r4);
            sq0Var.h.f(canvas, x, (nm.M(40.0f) / f2) + M, sq0Var.m ? 0.5f : 1.0f);
            canvas.restore();
            canvas.restore();
            i++;
            f5 = f;
            f6 = f2;
        }
    }

    @Override // p61
    public final void r(Canvas canvas, dc7 dc7Var) {
        vgc vgcVar = this.g0;
        if (vgcVar != null && this.k0 != null && (vgcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + nm.M(10.0f) + nm.M(1.9805f);
            int M2 = (int) ((M + nm.M(48.0f)) - nm.M(40.800003f));
            int M3 = (int) ((this.v - nm.M(10.0f)) - nm.M(1.7f));
            this.k0.setBounds(M2 - nm.M(39.0f), M3, M2, nm.M(42.6f) + M3);
            this.k0.draw(canvas);
        }
        vgc vgcVar2 = this.g0;
        z92 z92Var = this.a;
        if (vgcVar2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                z92Var.post(new lv7(this, this.i, (byte) 13));
            }
        }
        vgc vgcVar3 = this.g0;
        if (vgcVar3 == null || !this.h0 || this.i == null || this.H == null) {
            return;
        }
        HashMap hashMap = d38.a;
        int i = vgcVar3.expires_at;
        int i2 = this.c;
        int max = Math.max(0, i - ConnectionsManager.getInstance(i2).getCurrentTime());
        int i3 = this.i0;
        if (max <= 0) {
            if (i3 != 0) {
                this.i0 = 0;
                this.h0 = d38.i(i2, this.g0);
                z92Var.post(new lv7(this, this.i, (byte) 13));
                return;
            }
            return;
        }
        if (max != i3) {
            this.i0 = max;
            this.H.a(this.H.c, this.g, X(d38.d(this.g0), this.g0));
        }
        z92Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
    }

    @Override // p61
    public final int t(dc7 dc7Var) {
        if (dc7Var.D == 33) {
            return nm.M(78.0f);
        }
        return 0;
    }

    @Override // p61
    public final float w(dc7 dc7Var) {
        return dc7Var.D == 35 ? 1.2f : 1.0f;
    }

    @Override // p61
    public final float y() {
        if (this.g0 != null) {
            return this.a.S("paintChatActionText").getTextSize();
        }
        dc7 dc7Var = this.i;
        return (dc7Var == null || dc7Var.D != 35) ? super.y() : nm.M(14.3f);
    }
}
