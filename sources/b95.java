// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_checkCanSendGift;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b95 extends j11 implements r28 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public ra5 D2;
    public boolean E2;
    public final int R1;
    public jtc S1;
    public List T1;
    public TLRPC.DisallowedGiftsSettings U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final bf4 b2;
    public final m85 c2;
    public final a51 d2;
    public final a51 e2;
    public final ArrayList f2;
    public final qfb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public jhb p2;
    public final tj6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final v3b u2;
    public final ep0 v2;
    public final View w2;
    public final View x2;
    public final xfa y2;
    public final n4d z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b95(final Context context, final int i, final long j, List list, final cxc cxcVar) {
        super(context, (e) null, false, false, (z6c) null);
        k93 k93Var;
        String str;
        int i2;
        byte b;
        int i3;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        f85 f85Var = new f85(this);
        k93 k93Var2 = k93.h;
        this.v2 = new ep0(0, f85Var, k93Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = yuc.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i4 = d7c.V5;
        p0(i4);
        H(i4);
        this.g2 = zfb.v(i, false).D(yuc.h(i).e(), true);
        zfb.v(i, false).U();
        yg0 yg0Var = new yg0(context);
        yg0Var.setImportantForAccessibility(2);
        le0 le0Var = new le0((z6c) null);
        if (j > 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
            String l = lvc.l(b2);
            this.X1 = l;
            le0Var.q(b2);
            yg0Var.g(b2, le0Var);
            TLRPC.UserFull c2 = cq7.w1(i).c2(j);
            this.U1 = (j == yuc.h(i).e() || c2 == null) ? null : c2.disallowed_stargifts;
            if (c2 == null) {
                cq7.w1(i).k3(b2, 0, true, null);
            }
            k93Var = k93Var2;
            str = l;
        } else {
            k93Var = k93Var2;
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            this.X1 = str;
            le0Var.p(O0);
            yg0Var.g(O0, le0Var);
        }
        this.t1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.Y1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        jhb jhbVar = new jhb(context, 70, 0);
        this.p2 = jhbVar;
        b6Var.addView(jhbVar, eff.c(-1.0f, -1));
        yg0Var.setRoundRadius(cn.M(42.0f));
        b6Var.addView(yg0Var, eff.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        slf.a(yg0Var);
        yg0Var.setOnClickListener(new c10(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, eff.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        yw2.t(textView, 1, 20.0f);
        int i5 = d7c.d5;
        f8c.X(textView, i5, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, eff.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ss5.a(textView.getText(), textView.getPaint()));
        tj6 tj6Var = new tj6(context, this.K0);
        int i6 = d7c.Rc;
        f8c.G(tj6Var, i6, this.K0);
        tj6Var.setTextSize(1, 14.0f);
        f8c.X(tj6Var, i5, this.K0);
        tj6Var.setGravity(17);
        tj6Var.setLineSpacing(cn.M(2.33f), 1.0f);
        linearLayout.addView(tj6Var, eff.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(uo6.M0(2131749952, null));
        tj6Var.setText(TextUtils.concat(cn.W2(uo6.a0(null, null, 2131749951, str)), " ", cn.H2(cn.m2(uo6.M0(2131749950, null), new vs3((byte) 8)), true)));
        tj6Var.setMaxWidth(ss5.a(tj6Var.getText(), tj6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        yw2.t(textView2, 1, 20.0f);
        f8c.X(textView2, i5, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, eff.t(-1, -2, 1, 4, 0, 4, 0));
        a51 a51Var = new a51(context, this.K0, (byte) 3);
        this.d2 = a51Var;
        f8c.G(a51Var, i6, this.K0);
        a51Var.setTextSize(1, 14.0f);
        f8c.X(a51Var, i5, this.K0);
        a51Var.setGravity(17);
        boolean z2 = z;
        a51 a51Var2 = new a51(context, this.K0, (byte) 4);
        this.e2 = a51Var2;
        f8c.G(a51Var2, i6, this.K0);
        a51Var2.setTextSize(1, 14.0f);
        f8c.X(a51Var2, i5, this.K0);
        a51Var2.setGravity(17);
        a51Var2.setAlpha(0.0f);
        a51Var2.setScaleX(0.85f);
        a51Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(a51Var, eff.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(a51Var2, eff.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(uo6.M0(j < 0 ? 2131749831 : z2 ? 2131749822 : 2131749832, null));
        byte b3 = 9;
        int i7 = v28.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, eff.t(-2, -2, 1, 0, 9, 0, 4));
            tj6 tj6Var2 = new tj6(context, this.K0);
            f8c.G(tj6Var2, i6, this.K0);
            tj6Var2.setTextSize(1, 14.0f);
            f8c.X(tj6Var2, i5, this.K0);
            tj6Var2.setGravity(17);
            linearLayout2.addView(tj6Var2, eff.t(-2, -2, 1, 26, 4, 26, 6));
            a51Var.setText(uo6.M0(2131749821, null));
            tj6Var2.setText(uo6.M0(2131749820, null));
            this.q2 = tj6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, eff.t(-1, -2, 1, 0, 9, 0, 6));
                qfb D = zfb.v(i, false).D(j, true);
                i2 = i7;
                b = 8;
                dn7 dn7Var = new dn7((Object) this, (Object) D, j, (Object) cxcVar, (Object) context, (byte) 7);
                dn7Var.run();
                a51Var.addOnAttachStateChangeListener(new ke(dn7Var, b3));
                i3 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                v28.f(i).h(a51Var, i2, new uw1(D, dn7Var, (byte) 27));
                bf4 bf4Var = new bf4(i3, false);
                this.b2 = bf4Var;
                bf4Var.O = new vt0(this, b);
                this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(bf4Var);
                this.m1.setSelectorType(9);
                this.m1.setSelectorDrawableColor(0);
                m85 m85Var = new m85();
                this.c2 = m85Var;
                m85Var.C = false;
                m85Var.m = false;
                m85Var.n(350L);
                m85Var.o(k93Var);
                m85Var.D = (byte) 40;
                this.m1.setItemAnimator(m85Var);
                this.m1.setOnItemClickListener(new in9() { // from class: k85
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // in9
                    public final void d(int i8, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        b95 b95Var = b95.this;
                        yz0 yz0Var = b95Var.c;
                        byte b4 = 1;
                        yrc G = b95Var.S1.G(i8 - 1);
                        if (G == null || !G.J(t85.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof s75;
                        Context context2 = context;
                        int i9 = i;
                        cxc cxcVar2 = cxcVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new n85(b95Var, context2, i9, (s75) obj, b95Var.V1, new g85(b95Var, cxcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            qfb qfbVar = b95Var.g2;
                            long j2 = j;
                            if (qfbVar != null && b95Var.k2 == b95Var.i2) {
                                ArrayList arrayList = qfbVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i10 >= size) {
                                        savedStarGift = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i10);
                                    i10++;
                                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                                    if (savedStarGift2.gift.id == starGift.id) {
                                        savedStarGift = savedStarGift2;
                                        break;
                                    }
                                }
                                if (savedStarGift == null || b98.p(savedStarGift.gift)) {
                                    return;
                                }
                                o85 o85Var = new o85(b95Var, b95Var.getContext(), i9, yuc.h(i9).e(), b95Var.K0);
                                o85Var.n2(savedStarGift, null);
                                o85Var.c2(j2, new ooc((Object) b95Var, (Object) o85Var, j2, (Object) cxcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    wi0 wi0Var = new wi0();
                                    wi0Var.a = true;
                                    wi0Var.e = true;
                                    p85 p85Var = new p85(j2, starGift.title, starGift.id, b95Var.K0, yz0Var.getViewTreeObserver(), new h85());
                                    p85Var.f = new uw1(b95Var, cxcVar2, (byte) 26);
                                    T.showAsSheet(p85Var, wi0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                v10.V0(context2, b95Var.K0, i9, j2, starGift.id, new g85(b95Var, cxcVar2, b4));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new b61(yz0Var, b95Var.K0).R(starGift.getDocument(), cn.W2(uo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                pk7 pk7Var = new pk7((Object) b95Var, (Object) context2, i9, (Object) starGift, (Object) cxcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    ef efVar = new ef(3, null, b95Var.getContext());
                                    efVar.r(500L);
                                    TLMethod_payments_checkCanSendGift tLMethod_payments_checkCanSendGift = new TLMethod_payments_checkCanSendGift();
                                    tLMethod_payments_checkCanSendGift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(tLMethod_payments_checkCanSendGift, new vw0((Object) b95Var, (Object) efVar, (Object) pk7Var, (Object) cxcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || yuc.h(i9).p()) {
                                    pk7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    n19 n19Var = new n19(T2, i9, null, null, starGift, b95Var.K0);
                                    yg0 yg0Var2 = new yg0(b95Var.getContext());
                                    pn pnVar = new pn(cn.M(160.0f), 4, yg0Var2, false);
                                    yg0Var2.setImageDrawable(pnVar);
                                    yg0Var2.addOnAttachStateChangeListener(new hs1(pnVar, (byte) 1));
                                    pnVar.i(starGift.getDocument(), false);
                                    n19Var.v2 = yg0Var2;
                                    n19Var.show();
                                    pnVar.f();
                                    return;
                                }
                                return;
                            }
                            z6c z6cVar = b95Var.K0;
                            if (context2 != null) {
                                h01 h = hd9.h(1, z6cVar, context2, false);
                                LinearLayout j3 = hd9.j(context2, 1);
                                j3.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                yg0 yg0Var3 = new yg0(context2);
                                eib.n1(yg0Var3.getImageReceiver(), starGift, v28.p2);
                                j3.addView(yg0Var3, eff.t(v28.p2, v28.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                pl4.w(textView3, d7c.d5, z6cVar, 1, 20.0f);
                                hd9.p(textView3, 17, null, 2131749835);
                                TextView l2 = hd9.l(j3, textView3, eff.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                l2.setTextSize(1, 14.0f);
                                l2.setTypeface(cn.o());
                                l2.setGravity(17);
                                k09.y(l2, d7c.k7, z6cVar, null, 2131749836);
                                j3.addView(l2, eff.t(-1, -2, 17, 20, 0, 20, 4));
                                l2c l2cVar = new l2c(context2, z6cVar);
                                if (starGift.first_sale_date != 0) {
                                    l2cVar.h(starGift.first_sale_date, uo6.M0(2131749838, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    l2cVar.h(starGift.last_sale_date, uo6.M0(2131749837, null));
                                }
                                l2cVar.g(uo6.M0(2131749834, null), eib.j1(false, "⭐️ ".concat(uo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    eib.K0(l2cVar, i9, starGift, z6cVar);
                                }
                                j3.addView(l2cVar, eff.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                d81 d81Var = new d81(z6cVar, context2, true);
                                d81Var.i(uo6.M0(2131747396, null), false, true);
                                j3.addView(d81Var, eff.o(-1, 48));
                                h.Q = j3;
                                h01[] h01VarArr = {h};
                                h01VarArr[0].U0 = false;
                                d81Var.setOnClickListener(new g5(h01VarArr, (byte) 6));
                                h01VarArr[0].E();
                                e T3 = LaunchActivity.T();
                                if (!cn.S1() && !cn.w1(T3)) {
                                    h01VarArr[0].U(T3);
                                }
                                h01VarArr[0].show();
                            }
                        }
                    }
                });
                X0();
                this.S1.O(false);
                S0();
                if (km0.a(i).c(j)) {
                    W0(true);
                }
                v28.f(i).b(this, v28.s5);
                v28.f(i).b(this, v28.L3);
                v28.f(i).b(this, v28.G0);
                v28.f(i).b(this, v28.O3);
                v28.f(i).b(this, i2);
                this.n1.setTitle(F0());
                v28.i(this.n1.getTitleTextView());
                cn.F2(this.n1);
                this.u1 = false;
                ia5 ia5Var = this.Y0;
                zi0 zi0Var = new zi0(ia5Var, new f85(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, eff.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.v0;
                cn.z3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(zi0Var.b(view3));
                this.x2 = new View(context);
                n4d n4dVar = new n4d(-2, this.K0, context, true);
                this.z2 = n4dVar;
                n4dVar.r = 12;
                int i9 = d7c.t6;
                n4dVar.i(i9, d7c.A6, i9, d7c.c6, d7c.X5);
                n4d n4dVar2 = this.z2;
                jo0 jo0Var = zi0Var.c;
                ho0 c = jo0Var.c(n4dVar2, null, false);
                c.q(che.m(this.K0));
                c.s(cn.M(20.0f));
                c.r(cn.M(6.0f));
                n4dVar2.setBlurredBackground(c);
                this.z2.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
                this.z2.setDelegate(new mo4((Object) this, (byte) 6));
                xfa xfaVar = new xfa(this, context, new TextPaint(1), (byte) 17);
                this.y2 = xfaVar;
                xfaVar.addView(this.z2, eff.e(-2, 52, 51));
                this.y2.setVisibility(b);
                frameLayout3.addView(this.y2, eff.e(-1, 52, 48));
                xfa xfaVar2 = this.y2;
                int i10 = this.v0;
                cn.z3(xfaVar2, i10, 0, i10, 0);
                v3b v3bVar = new v3b(context, this.K0);
                this.u2 = v3bVar;
                v3bVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(F0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new zk2(this, (byte) 21));
                zi0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                v3b v3bVar2 = this.u2;
                int i11 = this.v0;
                cn.z3(v3bVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                ct9 ct9Var = new ct9(i, this.K0, context);
                ho0 c3 = jo0Var.c(ct9Var, null, false);
                c3.q(che.m(this.K0));
                c3.s(cn.M(23.0f));
                c3.r(cn.M(6.0f));
                ct9Var.setBackground(c3);
                slf.a(ct9Var);
                ct9Var.setOnClickListener(new o75(this, frameLayout3, ct9Var, (byte) 1));
                this.u2.addView(ct9Var, eff.e(-2, 58, 5));
                ia5Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, eff.t(-2, -2, 1, 0, 9, 0, 4));
            v28.i(a51Var);
            a51Var.setText(s24.m(cn.W2(uo6.a0(null, null, 2131749830, str)), a51Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i7;
        i3 = 3;
        b = 8;
        bf4 bf4Var2 = new bf4(i3, false);
        this.b2 = bf4Var2;
        bf4Var2.O = new vt0(this, b);
        this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(bf4Var2);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        m85 m85Var2 = new m85();
        this.c2 = m85Var2;
        m85Var2.C = false;
        m85Var2.m = false;
        m85Var2.n(350L);
        m85Var2.o(k93Var);
        m85Var2.D = (byte) 40;
        this.m1.setItemAnimator(m85Var2);
        this.m1.setOnItemClickListener(new in9() { // from class: k85
            /* JADX WARN: Multi-variable type inference failed */
            @Override // in9
            public final void d(int i82, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                b95 b95Var = b95.this;
                yz0 yz0Var = b95Var.c;
                byte b4 = 1;
                yrc G = b95Var.S1.G(i82 - 1);
                if (G == null || !G.J(t85.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof s75;
                Context context2 = context;
                int i92 = i;
                cxc cxcVar2 = cxcVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new n85(b95Var, context2, i92, (s75) obj, b95Var.V1, new g85(b95Var, cxcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    qfb qfbVar = b95Var.g2;
                    long j2 = j;
                    if (qfbVar != null && b95Var.k2 == b95Var.i2) {
                        ArrayList arrayList = qfbVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i102 >= size) {
                                savedStarGift = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i102);
                            i102++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift2.gift.id == starGift.id) {
                                savedStarGift = savedStarGift2;
                                break;
                            }
                        }
                        if (savedStarGift == null || b98.p(savedStarGift.gift)) {
                            return;
                        }
                        o85 o85Var = new o85(b95Var, b95Var.getContext(), i92, yuc.h(i92).e(), b95Var.K0);
                        o85Var.n2(savedStarGift, null);
                        o85Var.c2(j2, new ooc((Object) b95Var, (Object) o85Var, j2, (Object) cxcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            wi0 wi0Var = new wi0();
                            wi0Var.a = true;
                            wi0Var.e = true;
                            p85 p85Var = new p85(j2, starGift.title, starGift.id, b95Var.K0, yz0Var.getViewTreeObserver(), new h85());
                            p85Var.f = new uw1(b95Var, cxcVar2, (byte) 26);
                            T.showAsSheet(p85Var, wi0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        v10.V0(context2, b95Var.K0, i92, j2, starGift.id, new g85(b95Var, cxcVar2, b4));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new b61(yz0Var, b95Var.K0).R(starGift.getDocument(), cn.W2(uo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        pk7 pk7Var = new pk7((Object) b95Var, (Object) context2, i92, (Object) starGift, (Object) cxcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            ef efVar = new ef(3, null, b95Var.getContext());
                            efVar.r(500L);
                            TLMethod_payments_checkCanSendGift tLMethod_payments_checkCanSendGift = new TLMethod_payments_checkCanSendGift();
                            tLMethod_payments_checkCanSendGift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i92).sendRequest(tLMethod_payments_checkCanSendGift, new vw0((Object) b95Var, (Object) efVar, (Object) pk7Var, (Object) cxcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || yuc.h(i92).p()) {
                            pk7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            n19 n19Var = new n19(T2, i92, null, null, starGift, b95Var.K0);
                            yg0 yg0Var2 = new yg0(b95Var.getContext());
                            pn pnVar = new pn(cn.M(160.0f), 4, yg0Var2, false);
                            yg0Var2.setImageDrawable(pnVar);
                            yg0Var2.addOnAttachStateChangeListener(new hs1(pnVar, (byte) 1));
                            pnVar.i(starGift.getDocument(), false);
                            n19Var.v2 = yg0Var2;
                            n19Var.show();
                            pnVar.f();
                            return;
                        }
                        return;
                    }
                    z6c z6cVar = b95Var.K0;
                    if (context2 != null) {
                        h01 h = hd9.h(1, z6cVar, context2, false);
                        LinearLayout j3 = hd9.j(context2, 1);
                        j3.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        yg0 yg0Var3 = new yg0(context2);
                        eib.n1(yg0Var3.getImageReceiver(), starGift, v28.p2);
                        j3.addView(yg0Var3, eff.t(v28.p2, v28.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        pl4.w(textView3, d7c.d5, z6cVar, 1, 20.0f);
                        hd9.p(textView3, 17, null, 2131749835);
                        TextView l2 = hd9.l(j3, textView3, eff.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        l2.setTextSize(1, 14.0f);
                        l2.setTypeface(cn.o());
                        l2.setGravity(17);
                        k09.y(l2, d7c.k7, z6cVar, null, 2131749836);
                        j3.addView(l2, eff.t(-1, -2, 17, 20, 0, 20, 4));
                        l2c l2cVar = new l2c(context2, z6cVar);
                        if (starGift.first_sale_date != 0) {
                            l2cVar.h(starGift.first_sale_date, uo6.M0(2131749838, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            l2cVar.h(starGift.last_sale_date, uo6.M0(2131749837, null));
                        }
                        l2cVar.g(uo6.M0(2131749834, null), eib.j1(false, "⭐️ ".concat(uo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            eib.K0(l2cVar, i92, starGift, z6cVar);
                        }
                        j3.addView(l2cVar, eff.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        d81 d81Var = new d81(z6cVar, context2, true);
                        d81Var.i(uo6.M0(2131747396, null), false, true);
                        j3.addView(d81Var, eff.o(-1, 48));
                        h.Q = j3;
                        h01[] h01VarArr = {h};
                        h01VarArr[0].U0 = false;
                        d81Var.setOnClickListener(new g5(h01VarArr, (byte) 6));
                        h01VarArr[0].E();
                        e T3 = LaunchActivity.T();
                        if (!cn.S1() && !cn.w1(T3)) {
                            h01VarArr[0].U(T3);
                        }
                        h01VarArr[0].show();
                    }
                }
            }
        });
        X0();
        this.S1.O(false);
        S0();
        if (km0.a(i).c(j)) {
        }
        v28.f(i).b(this, v28.s5);
        v28.f(i).b(this, v28.L3);
        v28.f(i).b(this, v28.G0);
        v28.f(i).b(this, v28.O3);
        v28.f(i).b(this, i2);
        this.n1.setTitle(F0());
        v28.i(this.n1.getTitleTextView());
        cn.F2(this.n1);
        this.u1 = false;
        ia5 ia5Var2 = this.Y0;
        zi0 zi0Var2 = new zi0(ia5Var2, new f85(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, eff.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.v0;
        cn.z3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(zi0Var2.b(view32));
        this.x2 = new View(context);
        n4d n4dVar3 = new n4d(-2, this.K0, context, true);
        this.z2 = n4dVar3;
        n4dVar3.r = 12;
        int i92 = d7c.t6;
        n4dVar3.i(i92, d7c.A6, i92, d7c.c6, d7c.X5);
        n4d n4dVar22 = this.z2;
        jo0 jo0Var2 = zi0Var2.c;
        ho0 c4 = jo0Var2.c(n4dVar22, null, false);
        c4.q(che.m(this.K0));
        c4.s(cn.M(20.0f));
        c4.r(cn.M(6.0f));
        n4dVar22.setBlurredBackground(c4);
        this.z2.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        this.z2.setDelegate(new mo4((Object) this, (byte) 6));
        xfa xfaVar3 = new xfa(this, context, new TextPaint(1), (byte) 17);
        this.y2 = xfaVar3;
        xfaVar3.addView(this.z2, eff.e(-2, 52, 51));
        this.y2.setVisibility(b);
        frameLayout32.addView(this.y2, eff.e(-1, 52, 48));
        xfa xfaVar22 = this.y2;
        int i102 = this.v0;
        cn.z3(xfaVar22, i102, 0, i102, 0);
        v3b v3bVar3 = new v3b(context, this.K0);
        this.u2 = v3bVar3;
        v3bVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(F0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new zk2(this, (byte) 21));
        zi0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        v3b v3bVar22 = this.u2;
        int i112 = this.v0;
        cn.z3(v3bVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        ct9 ct9Var2 = new ct9(i, this.K0, context);
        ho0 c32 = jo0Var2.c(ct9Var2, null, false);
        c32.q(che.m(this.K0));
        c32.s(cn.M(23.0f));
        c32.r(cn.M(6.0f));
        ct9Var2.setBackground(c32);
        slf.a(ct9Var2);
        ct9Var2.setOnClickListener(new o75(this, frameLayout32, ct9Var2, (byte) 1));
        this.u2.addView(ct9Var2, eff.e(-2, 58, 5));
        ia5Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.R1, 0, true, new m35((Object) this, (byte) 3), this.K0);
        this.S1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        return this.W1 ? uo6.M0(2131749805, null) : s24.m(uo6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // j11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        v3b v3bVar = this.u2;
        if (v3bVar == null) {
            return;
        }
        int i2 = cn.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        v3bVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / cn.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        un9 un9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != un9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == un9Var) {
                f = un9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = cn.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                xfa xfaVar = this.y2;
                if (z) {
                    xfaVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == un9Var) {
                        un9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = un9Var.getY() + view4.getY() + cn.M(6.0f);
                    }
                    float h = zi0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = un9Var.getChildCount() > 0 ? un9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    xfaVar.setTranslationY(max2 - cn.M(6.0f));
                    xfaVar.setVisibility(0);
                    M = Math.max(M, Math.round(((cn.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
                }
                view = this.w2;
                view.setTranslationY(max);
                view.setAlpha(l);
                if (view.getLayoutParams().height == M) {
                    view.getLayoutParams().height = M;
                    view.requestLayout();
                    return;
                }
                return;
            }
        }
        f = Float.NaN;
        this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
        M = cn.M(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        xfa xfaVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // j11
    public final void S0() {
        super.S0();
        v3b v3bVar = this.u2;
        if (v3bVar != null) {
            v3bVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        boolean z2;
        long j;
        qfb qfbVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        n4d n4dVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        qfb qfbVar2;
        qfb qfbVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((disallowedGiftsSettings4 = this.U1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(yrc.k(this.Y1));
            this.t2 = true;
            arrayList.add(yrc.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                yrc q = yrc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                yrc q2 = yrc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                yrc q3 = yrc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = t85.b;
                    yrc M = yrc.M(t85.class);
                    M.v = 1;
                    M.H = (s75) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        zfb v = zfb.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yo1(this, b)).collect(Collectors.toCollection(new zo1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new zi(b2)).collect(Collectors.toCollection(new zo1((byte) 0)));
        }
        if (this.V1 != yuc.h(this.R1).e() && (qfbVar3 = this.g2) != null) {
            ArrayList arrayList5 = qfbVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !b98.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (cq7.w1(this.R1).r4.M2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.U1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (qfbVar2 = this.g2) == null || qfbVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.U1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(yrc.F(cn.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(yrc.F(cn.M(16.0f)));
        } else {
            arrayList.add(yrc.k(this.Y1));
        }
        arrayList.add(yrc.k(this.a2));
        TreeSet treeSet = new TreeSet();
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.U1;
        if (disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.i2 = -1;
        this.h2 = -1;
        if (!arrayList4.isEmpty()) {
            this.h2 = arrayList6.size();
            arrayList6.add(uo6.M0(2131749816, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.U1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(uo6.M0(2131749812, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(uo6.M0(2131749815, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(yrc.n(this.x2, 52));
        this.B2 = true;
        ArrayList arrayList7 = this.A2;
        if (this.z2 != null) {
            if (!arrayList7.equals(arrayList6)) {
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                this.z2.d();
                int i5 = 0;
                while (true) {
                    int size3 = arrayList6.size();
                    n4dVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    n4dVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                n4dVar.b();
                this.y2.requestLayout();
            }
            int currentTabId = this.z2.getCurrentTabId();
            int i6 = this.k2;
            if (currentTabId != i6) {
                this.z2.h(1.0f, i6);
            }
        }
        boolean z3 = this.k2 == this.j2 && !this.W1 && this.V1 >= 0;
        if (z3 == this.E2) {
            j = 0;
        } else {
            this.E2 = z3;
            j = 0;
            ViewPropertyAnimator duration = this.d2.animate().alpha(!z3 ? 1.0f : 0.0f).scaleX(!z3 ? 1.0f : 0.85f).scaleY(!z3 ? 1.0f : 0.85f).setDuration(380L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(k93Var).start();
        }
        if (this.g2 != null && this.k2 == this.i2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.g2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !b98.p(starGift3)) {
                    arrayList4.add(savedStarGift.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList4.get(i9);
            int i10 = this.k2;
            if (i10 == this.h2 || i10 == this.i2 || (i10 == this.j2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                if (starGift4.sold_out || starGift4.availability_resale <= j || i10 == this.j2) {
                    starGift = starGift4;
                } else {
                    yrc i11 = t85.i(i10, starGift4, i10 == this.i2, starGift4.limited && (disallowedGiftsSettings2 = this.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(t85.i(i12, starGift, i12 == this.i2, starGift.limited && (disallowedGiftsSettings = this.U1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (qfbVar = this.g2) != null && !qfbVar.j) {
            qfbVar.a();
            yrc q4 = yrc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            yrc q5 = yrc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            yrc q6 = yrc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            yrc q7 = yrc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            yrc q8 = yrc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            yrc q9 = yrc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(yrc.F(cn.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            un9 un9Var = this.m1;
            if (i >= un9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? un9Var.getHeight() : f;
            }
            View childAt = un9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return un9Var.getY() + childAt.getY();
            }
            if (U > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void W0(boolean z) {
        this.l2 = z;
        this.S1.O(false);
    }

    public final void X0() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            tL_premiumGiftCodeOption = null;
                            break;
                        }
                        tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) it.next();
                        if (tL_premiumGiftCodeOption != tL_premiumGiftCodeOption2 && "XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency) && tL_premiumGiftCodeOption.months == tL_premiumGiftCodeOption2.months) {
                            break;
                        }
                    }
                    s75 s75Var = new s75(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(s75Var);
                    if (e41.b()) {
                        if (s75Var.f() > j) {
                            j = s75Var.f();
                        }
                    } else if (s75Var.h() != null && yk0.h().j()) {
                        x53 x53Var = new x53();
                        x53Var.c = "inapp";
                        x53Var.b = s75Var.h();
                        arrayList2.add(x53Var.a());
                    }
                }
            }
            if (e41.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((s75) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                yk0.h().o(arrayList2, new f85(this));
            }
        }
        if (arrayList.isEmpty()) {
            mq0.l(this.R1, null, new jq3(this, (byte) 12));
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i == v28.s5) {
            X0();
            return;
        }
        if (i == v28.L3) {
            jtc jtcVar2 = this.S1;
            if (jtcVar2 != null) {
                jtcVar2.O(true);
                return;
            }
            return;
        }
        if (i != v28.G0) {
            if (i != v28.O3) {
                if (i == v28.M3 && objArr[1] == this.g2 && (jtcVar = this.S1) != null) {
                    jtcVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new b61(this.c, this.K0).s(starGift.sticker, uo6.M0(2131749833, null), cn.W2(uo6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            jtc jtcVar3 = this.S1;
            if (jtcVar3 != null) {
                jtcVar3.O(true);
                return;
            }
            return;
        }
        if (this.L) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        long j = this.V1;
        if (longValue == j && j > 0) {
            int i3 = this.R1;
            TLRPC.UserFull c2 = cq7.w1(i3).c2(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == yuc.h(i3).e() || c2 == null) ? null : c2.disallowed_stargifts;
            this.U1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    y50.w(uo6.a0(null, null, 2131743191, im3.s(j)), b61.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            jtc jtcVar4 = this.S1;
            if (jtcVar4 != null) {
                jtcVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            jtc jtcVar5 = this.S1;
            if (jtcVar5 != null) {
                jtcVar5.O(true);
            }
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        v28.f(i).n(this, v28.s5);
        v28.f(i).n(this, v28.L3);
        v28.f(i).n(this, v28.G0);
        v28.f(i).n(this, v28.O3);
        v28.f(i).n(this, v28.M3);
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (cq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.U1;
        if (disallowedGiftsSettings == null || !disallowedGiftsSettings.disallow_premium_gifts || !disallowedGiftsSettings.disallow_unique_stargifts || !disallowedGiftsSettings.disallow_limited_stargifts || !disallowedGiftsSettings.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            y50.w(uo6.a0(null, null, 2131743191, im3.s(this.V1)), b61.b0(T), R.raw.error, 36);
        }
    }

    public b95(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
