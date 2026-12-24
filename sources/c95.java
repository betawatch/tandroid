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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c95 extends k11 implements f38 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public ta5 D2;
    public boolean E2;
    public final int R1;
    public suc S1;
    public List T1;
    public TLRPC.DisallowedGiftsSettings U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final df4 b2;
    public final o85 c2;
    public final c51 d2;
    public final c51 e2;
    public final ArrayList f2;
    public final pgb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public iib p2;
    public final vj6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final v4b u2;
    public final fp0 v2;
    public final View w2;
    public final View x2;
    public final wga y2;
    public final y5d z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c95(final Context context, final int i, final long j, List list, final kyc kycVar) {
        super(context, (e) null, false, false, (h8c) null);
        m93 m93Var;
        String str;
        int i2;
        byte b;
        int i3;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        h85 h85Var = new h85(this);
        m93 m93Var2 = m93.h;
        this.v2 = new fp0(0, h85Var, m93Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = hwc.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i4 = l8c.V5;
        p0(i4);
        H(i4);
        this.g2 = ygb.v(i, false).D(hwc.h(i).e(), true);
        ygb.v(i, false).U();
        yg0 yg0Var = new yg0(context);
        yg0Var.setImportantForAccessibility(2);
        le0 le0Var = new le0((h8c) null);
        if (j > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            String l = uwc.l(a2);
            this.X1 = l;
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
            TLRPC.UserFull b2 = pq7.v1(i).b2(j);
            this.U1 = (j == hwc.h(i).e() || b2 == null) ? null : b2.disallowed_stargifts;
            if (b2 == null) {
                pq7.v1(i).j3(a2, 0, true, null);
            }
            m93Var = m93Var2;
            str = l;
        } else {
            m93Var = m93Var2;
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            str = N0 == null ? "" : N0.title;
            this.X1 = str;
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
        }
        this.t1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.Y1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        iib iibVar = new iib(context, 70, 0);
        this.p2 = iibVar;
        b6Var.addView(iibVar, mgf.c(-1.0f, -1));
        yg0Var.setRoundRadius(cn.M(42.0f));
        b6Var.addView(yg0Var, mgf.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        anf.a(yg0Var);
        yg0Var.setOnClickListener(new c10(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, mgf.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        ax2.t(textView, 1, 20.0f);
        int i5 = l8c.d5;
        n9c.X(textView, i5, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, mgf.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ws5.a(textView.getText(), textView.getPaint()));
        vj6 vj6Var = new vj6(context, this.K0);
        int i6 = l8c.Rc;
        n9c.G(vj6Var, i6, this.K0);
        vj6Var.setTextSize(1, 14.0f);
        n9c.X(vj6Var, i5, this.K0);
        vj6Var.setGravity(17);
        vj6Var.setLineSpacing(cn.M(2.33f), 1.0f);
        linearLayout.addView(vj6Var, mgf.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(xo6.M0(2131749953, null));
        vj6Var.setText(TextUtils.concat(cn.W2(xo6.a0(null, null, 2131749952, str)), " ", cn.H2(cn.m2(xo6.M0(2131749951, null), new xs3((byte) 8)), true)));
        vj6Var.setMaxWidth(ws5.a(vj6Var.getText(), vj6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        ax2.t(textView2, 1, 20.0f);
        n9c.X(textView2, i5, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, mgf.t(-1, -2, 1, 4, 0, 4, 0));
        c51 c51Var = new c51(context, this.K0, (byte) 3);
        this.d2 = c51Var;
        n9c.G(c51Var, i6, this.K0);
        c51Var.setTextSize(1, 14.0f);
        n9c.X(c51Var, i5, this.K0);
        c51Var.setGravity(17);
        boolean z2 = z;
        c51 c51Var2 = new c51(context, this.K0, (byte) 4);
        this.e2 = c51Var2;
        n9c.G(c51Var2, i6, this.K0);
        c51Var2.setTextSize(1, 14.0f);
        n9c.X(c51Var2, i5, this.K0);
        c51Var2.setGravity(17);
        c51Var2.setAlpha(0.0f);
        c51Var2.setScaleX(0.85f);
        c51Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(c51Var, mgf.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(c51Var2, mgf.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(xo6.M0(j < 0 ? 2131749832 : z2 ? 2131749823 : 2131749833, null));
        byte b3 = 9;
        int i7 = j38.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, mgf.t(-2, -2, 1, 0, 9, 0, 4));
            vj6 vj6Var2 = new vj6(context, this.K0);
            n9c.G(vj6Var2, i6, this.K0);
            vj6Var2.setTextSize(1, 14.0f);
            n9c.X(vj6Var2, i5, this.K0);
            vj6Var2.setGravity(17);
            linearLayout2.addView(vj6Var2, mgf.t(-2, -2, 1, 26, 4, 26, 6));
            c51Var.setText(xo6.M0(2131749822, null));
            vj6Var2.setText(xo6.M0(2131749821, null));
            this.q2 = vj6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, mgf.t(-1, -2, 1, 0, 9, 0, 6));
                pgb D = ygb.v(i, false).D(j, true);
                i2 = i7;
                b = 8;
                sn7 sn7Var = new sn7((Object) this, (Object) D, j, (Object) kycVar, (Object) context, (byte) 7);
                sn7Var.run();
                c51Var.addOnAttachStateChangeListener(new ke(sn7Var, b3));
                i3 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                j38.f(i).h(c51Var, i2, new ww1(D, sn7Var, (byte) 27));
                df4 df4Var = new df4(i3, false);
                this.b2 = df4Var;
                df4Var.O = new wt0(this, b);
                this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(df4Var);
                this.m1.setSelectorType(9);
                this.m1.setSelectorDrawableColor(0);
                o85 o85Var = new o85();
                this.c2 = o85Var;
                o85Var.C = false;
                o85Var.m = false;
                o85Var.n(350L);
                o85Var.o(m93Var);
                o85Var.D = (byte) 40;
                this.m1.setItemAnimator(o85Var);
                this.m1.setOnItemClickListener(new io9() { // from class: m85
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io9
                    public final void d(int i8, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        c95 c95Var = c95.this;
                        zz0 zz0Var = c95Var.c;
                        byte b4 = 1;
                        htc G = c95Var.S1.G(i8 - 1);
                        if (G == null || !G.J(v85.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof v75;
                        Context context2 = context;
                        int i9 = i;
                        kyc kycVar2 = kycVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new p85(c95Var, context2, i9, (v75) obj, c95Var.V1, new i85(c95Var, kycVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            pgb pgbVar = c95Var.g2;
                            long j2 = j;
                            if (pgbVar != null && c95Var.k2 == c95Var.i2) {
                                ArrayList arrayList = pgbVar.l;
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
                                if (savedStarGift == null || z98.p(savedStarGift.gift)) {
                                    return;
                                }
                                q85 q85Var = new q85(c95Var, c95Var.getContext(), i9, hwc.h(i9).e(), c95Var.K0);
                                q85Var.n2(savedStarGift, null);
                                q85Var.c2(j2, new xpc((Object) c95Var, (Object) q85Var, j2, (Object) kycVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    wi0 wi0Var = new wi0();
                                    wi0Var.a = true;
                                    wi0Var.e = true;
                                    r85 r85Var = new r85(j2, starGift.title, starGift.id, c95Var.K0, zz0Var.getViewTreeObserver(), new j85());
                                    r85Var.f = new ww1(c95Var, kycVar2, (byte) 26);
                                    T.showAsSheet(r85Var, wi0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                v10.V0(context2, c95Var.K0, i9, j2, starGift.id, new i85(c95Var, kycVar2, b4));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new d61(zz0Var, c95Var.K0).R(starGift.getDocument(), cn.W2(xo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                fl7 fl7Var = new fl7((Object) c95Var, (Object) context2, i9, (Object) starGift, (Object) kycVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    ef efVar = new ef(3, null, c95Var.getContext());
                                    efVar.r(500L);
                                    TLMethod_payments_checkCanSendGift tLMethod_payments_checkCanSendGift = new TLMethod_payments_checkCanSendGift();
                                    tLMethod_payments_checkCanSendGift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(tLMethod_payments_checkCanSendGift, new ww0((Object) c95Var, (Object) efVar, (Object) fl7Var, (Object) kycVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || hwc.h(i9).p()) {
                                    fl7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    n29 n29Var = new n29(T2, i9, null, null, starGift, c95Var.K0);
                                    yg0 yg0Var2 = new yg0(c95Var.getContext());
                                    pn pnVar = new pn(cn.M(160.0f), 4, yg0Var2, false);
                                    yg0Var2.setImageDrawable(pnVar);
                                    yg0Var2.addOnAttachStateChangeListener(new js1(pnVar, (byte) 1));
                                    pnVar.i(starGift.getDocument(), false);
                                    n29Var.v2 = yg0Var2;
                                    n29Var.show();
                                    pnVar.f();
                                    return;
                                }
                                return;
                            }
                            h8c h8cVar = c95Var.K0;
                            if (context2 != null) {
                                i01 h = dg9.h(1, h8cVar, context2, false);
                                LinearLayout j3 = dg9.j(context2, 1);
                                j3.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                yg0 yg0Var3 = new yg0(context2);
                                djb.n1(yg0Var3.getImageReceiver(), starGift, j38.p2);
                                j3.addView(yg0Var3, mgf.t(j38.p2, j38.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                rl4.w(textView3, l8c.d5, h8cVar, 1, 20.0f);
                                dg9.q(textView3, 17, null, 2131749836);
                                TextView l2 = dg9.l(j3, textView3, mgf.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                l2.setTextSize(1, 14.0f);
                                l2.setTypeface(cn.o());
                                l2.setGravity(17);
                                j19.y(l2, l8c.k7, h8cVar, null, 2131749837);
                                j3.addView(l2, mgf.t(-1, -2, 17, 20, 0, 20, 4));
                                r3c r3cVar = new r3c(context2, h8cVar);
                                if (starGift.first_sale_date != 0) {
                                    r3cVar.h(starGift.first_sale_date, xo6.M0(2131749839, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    r3cVar.h(starGift.last_sale_date, xo6.M0(2131749838, null));
                                }
                                r3cVar.g(xo6.M0(2131749835, null), djb.j1(false, "⭐️ ".concat(xo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    djb.K0(r3cVar, i9, starGift, h8cVar);
                                }
                                j3.addView(r3cVar, mgf.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                f81 f81Var = new f81(h8cVar, context2, true);
                                f81Var.i(xo6.M0(2131747393, null), false, true);
                                j3.addView(f81Var, mgf.o(-1, 48));
                                h.Q = j3;
                                i01[] i01VarArr = {h};
                                i01VarArr[0].U0 = false;
                                f81Var.setOnClickListener(new g5(i01VarArr, (byte) 6));
                                i01VarArr[0].E();
                                e T3 = LaunchActivity.T();
                                if (!cn.S1() && !cn.w1(T3)) {
                                    i01VarArr[0].U(T3);
                                }
                                i01VarArr[0].show();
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
                j38.f(i).b(this, j38.s5);
                j38.f(i).b(this, j38.L3);
                j38.f(i).b(this, j38.G0);
                j38.f(i).b(this, j38.O3);
                j38.f(i).b(this, i2);
                this.n1.setTitle(F0());
                j38.i(this.n1.getTitleTextView());
                cn.F2(this.n1);
                this.u1 = false;
                ka5 ka5Var = this.Y0;
                zi0 zi0Var = new zi0(ka5Var, new h85(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, mgf.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.v0;
                cn.z3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(zi0Var.b(view3));
                this.x2 = new View(context);
                y5d y5dVar = new y5d(-2, this.K0, context, true);
                this.z2 = y5dVar;
                y5dVar.r = 12;
                int i9 = l8c.t6;
                y5dVar.i(i9, l8c.A6, i9, l8c.c6, l8c.X5);
                y5d y5dVar2 = this.z2;
                ko0 ko0Var = zi0Var.c;
                io0 c = ko0Var.c(y5dVar2, null, false);
                c.q(fie.m(this.K0));
                c.s(cn.M(20.0f));
                c.r(cn.M(6.0f));
                y5dVar2.setBlurredBackground(c);
                this.z2.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
                this.z2.setDelegate(new oo4((Object) this, (byte) 6));
                wga wgaVar = new wga(this, context, new TextPaint(1), (byte) 17);
                this.y2 = wgaVar;
                wgaVar.addView(this.z2, mgf.e(-2, 52, 51));
                this.y2.setVisibility(b);
                frameLayout3.addView(this.y2, mgf.e(-1, 52, 48));
                wga wgaVar2 = this.y2;
                int i10 = this.v0;
                cn.z3(wgaVar2, i10, 0, i10, 0);
                v4b v4bVar = new v4b(context, this.K0);
                this.u2 = v4bVar;
                v4bVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(F0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new bl2(this, (byte) 21));
                zi0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                v4b v4bVar2 = this.u2;
                int i11 = this.v0;
                cn.z3(v4bVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                du9 du9Var = new du9(i, this.K0, context);
                io0 c2 = ko0Var.c(du9Var, null, false);
                c2.q(fie.m(this.K0));
                c2.s(cn.M(23.0f));
                c2.r(cn.M(6.0f));
                du9Var.setBackground(c2);
                anf.a(du9Var);
                du9Var.setOnClickListener(new r75(this, frameLayout3, du9Var, (byte) 1));
                this.u2.addView(du9Var, mgf.e(-2, 58, 5));
                ka5Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, mgf.t(-2, -2, 1, 0, 9, 0, 4));
            j38.i(c51Var);
            c51Var.setText(u24.m(cn.W2(xo6.a0(null, null, 2131749831, str)), c51Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i7;
        i3 = 3;
        b = 8;
        df4 df4Var2 = new df4(i3, false);
        this.b2 = df4Var2;
        df4Var2.O = new wt0(this, b);
        this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(df4Var2);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        o85 o85Var2 = new o85();
        this.c2 = o85Var2;
        o85Var2.C = false;
        o85Var2.m = false;
        o85Var2.n(350L);
        o85Var2.o(m93Var);
        o85Var2.D = (byte) 40;
        this.m1.setItemAnimator(o85Var2);
        this.m1.setOnItemClickListener(new io9() { // from class: m85
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io9
            public final void d(int i82, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                c95 c95Var = c95.this;
                zz0 zz0Var = c95Var.c;
                byte b4 = 1;
                htc G = c95Var.S1.G(i82 - 1);
                if (G == null || !G.J(v85.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof v75;
                Context context2 = context;
                int i92 = i;
                kyc kycVar2 = kycVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new p85(c95Var, context2, i92, (v75) obj, c95Var.V1, new i85(c95Var, kycVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    pgb pgbVar = c95Var.g2;
                    long j2 = j;
                    if (pgbVar != null && c95Var.k2 == c95Var.i2) {
                        ArrayList arrayList = pgbVar.l;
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
                        if (savedStarGift == null || z98.p(savedStarGift.gift)) {
                            return;
                        }
                        q85 q85Var = new q85(c95Var, c95Var.getContext(), i92, hwc.h(i92).e(), c95Var.K0);
                        q85Var.n2(savedStarGift, null);
                        q85Var.c2(j2, new xpc((Object) c95Var, (Object) q85Var, j2, (Object) kycVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            wi0 wi0Var = new wi0();
                            wi0Var.a = true;
                            wi0Var.e = true;
                            r85 r85Var = new r85(j2, starGift.title, starGift.id, c95Var.K0, zz0Var.getViewTreeObserver(), new j85());
                            r85Var.f = new ww1(c95Var, kycVar2, (byte) 26);
                            T.showAsSheet(r85Var, wi0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        v10.V0(context2, c95Var.K0, i92, j2, starGift.id, new i85(c95Var, kycVar2, b4));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new d61(zz0Var, c95Var.K0).R(starGift.getDocument(), cn.W2(xo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        fl7 fl7Var = new fl7((Object) c95Var, (Object) context2, i92, (Object) starGift, (Object) kycVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            ef efVar = new ef(3, null, c95Var.getContext());
                            efVar.r(500L);
                            TLMethod_payments_checkCanSendGift tLMethod_payments_checkCanSendGift = new TLMethod_payments_checkCanSendGift();
                            tLMethod_payments_checkCanSendGift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i92).sendRequest(tLMethod_payments_checkCanSendGift, new ww0((Object) c95Var, (Object) efVar, (Object) fl7Var, (Object) kycVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || hwc.h(i92).p()) {
                            fl7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            n29 n29Var = new n29(T2, i92, null, null, starGift, c95Var.K0);
                            yg0 yg0Var2 = new yg0(c95Var.getContext());
                            pn pnVar = new pn(cn.M(160.0f), 4, yg0Var2, false);
                            yg0Var2.setImageDrawable(pnVar);
                            yg0Var2.addOnAttachStateChangeListener(new js1(pnVar, (byte) 1));
                            pnVar.i(starGift.getDocument(), false);
                            n29Var.v2 = yg0Var2;
                            n29Var.show();
                            pnVar.f();
                            return;
                        }
                        return;
                    }
                    h8c h8cVar = c95Var.K0;
                    if (context2 != null) {
                        i01 h = dg9.h(1, h8cVar, context2, false);
                        LinearLayout j3 = dg9.j(context2, 1);
                        j3.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        yg0 yg0Var3 = new yg0(context2);
                        djb.n1(yg0Var3.getImageReceiver(), starGift, j38.p2);
                        j3.addView(yg0Var3, mgf.t(j38.p2, j38.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        rl4.w(textView3, l8c.d5, h8cVar, 1, 20.0f);
                        dg9.q(textView3, 17, null, 2131749836);
                        TextView l2 = dg9.l(j3, textView3, mgf.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        l2.setTextSize(1, 14.0f);
                        l2.setTypeface(cn.o());
                        l2.setGravity(17);
                        j19.y(l2, l8c.k7, h8cVar, null, 2131749837);
                        j3.addView(l2, mgf.t(-1, -2, 17, 20, 0, 20, 4));
                        r3c r3cVar = new r3c(context2, h8cVar);
                        if (starGift.first_sale_date != 0) {
                            r3cVar.h(starGift.first_sale_date, xo6.M0(2131749839, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            r3cVar.h(starGift.last_sale_date, xo6.M0(2131749838, null));
                        }
                        r3cVar.g(xo6.M0(2131749835, null), djb.j1(false, "⭐️ ".concat(xo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            djb.K0(r3cVar, i92, starGift, h8cVar);
                        }
                        j3.addView(r3cVar, mgf.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        f81 f81Var = new f81(h8cVar, context2, true);
                        f81Var.i(xo6.M0(2131747393, null), false, true);
                        j3.addView(f81Var, mgf.o(-1, 48));
                        h.Q = j3;
                        i01[] i01VarArr = {h};
                        i01VarArr[0].U0 = false;
                        f81Var.setOnClickListener(new g5(i01VarArr, (byte) 6));
                        i01VarArr[0].E();
                        e T3 = LaunchActivity.T();
                        if (!cn.S1() && !cn.w1(T3)) {
                            i01VarArr[0].U(T3);
                        }
                        i01VarArr[0].show();
                    }
                }
            }
        });
        X0();
        this.S1.O(false);
        S0();
        if (km0.a(i).c(j)) {
        }
        j38.f(i).b(this, j38.s5);
        j38.f(i).b(this, j38.L3);
        j38.f(i).b(this, j38.G0);
        j38.f(i).b(this, j38.O3);
        j38.f(i).b(this, i2);
        this.n1.setTitle(F0());
        j38.i(this.n1.getTitleTextView());
        cn.F2(this.n1);
        this.u1 = false;
        ka5 ka5Var2 = this.Y0;
        zi0 zi0Var2 = new zi0(ka5Var2, new h85(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, mgf.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.v0;
        cn.z3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(zi0Var2.b(view32));
        this.x2 = new View(context);
        y5d y5dVar3 = new y5d(-2, this.K0, context, true);
        this.z2 = y5dVar3;
        y5dVar3.r = 12;
        int i92 = l8c.t6;
        y5dVar3.i(i92, l8c.A6, i92, l8c.c6, l8c.X5);
        y5d y5dVar22 = this.z2;
        ko0 ko0Var2 = zi0Var2.c;
        io0 c3 = ko0Var2.c(y5dVar22, null, false);
        c3.q(fie.m(this.K0));
        c3.s(cn.M(20.0f));
        c3.r(cn.M(6.0f));
        y5dVar22.setBlurredBackground(c3);
        this.z2.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        this.z2.setDelegate(new oo4((Object) this, (byte) 6));
        wga wgaVar3 = new wga(this, context, new TextPaint(1), (byte) 17);
        this.y2 = wgaVar3;
        wgaVar3.addView(this.z2, mgf.e(-2, 52, 51));
        this.y2.setVisibility(b);
        frameLayout32.addView(this.y2, mgf.e(-1, 52, 48));
        wga wgaVar22 = this.y2;
        int i102 = this.v0;
        cn.z3(wgaVar22, i102, 0, i102, 0);
        v4b v4bVar3 = new v4b(context, this.K0);
        this.u2 = v4bVar3;
        v4bVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(F0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new bl2(this, (byte) 21));
        zi0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        v4b v4bVar22 = this.u2;
        int i112 = this.v0;
        cn.z3(v4bVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        du9 du9Var2 = new du9(i, this.K0, context);
        io0 c22 = ko0Var2.c(du9Var2, null, false);
        c22.q(fie.m(this.K0));
        c22.s(cn.M(23.0f));
        c22.r(cn.M(6.0f));
        du9Var2.setBackground(c22);
        anf.a(du9Var2);
        du9Var2.setOnClickListener(new r75(this, frameLayout32, du9Var2, (byte) 1));
        this.u2.addView(du9Var2, mgf.e(-2, 58, 5));
        ka5Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.R1, 0, true, new o35((Object) this, (byte) 3), this.K0);
        this.S1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return this.W1 ? xo6.M0(2131749806, null) : u24.m(xo6.a0(null, null, 2131749715, this.X1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // k11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        v4b v4bVar = this.u2;
        if (v4bVar == null) {
            return;
        }
        int i2 = cn.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        v4bVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / cn.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        uo9 uo9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != uo9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == uo9Var) {
                f = uo9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = cn.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                wga wgaVar = this.y2;
                if (z) {
                    wgaVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == uo9Var) {
                        uo9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = uo9Var.getY() + view4.getY() + cn.M(6.0f);
                    }
                    float h = zi0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = uo9Var.getChildCount() > 0 ? uo9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    wgaVar.setTranslationY(max2 - cn.M(6.0f));
                    wgaVar.setVisibility(0);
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
        wga wgaVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // k11
    public final void S0() {
        super.S0();
        v4b v4bVar = this.u2;
        if (v4bVar != null) {
            v4bVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, suc sucVar) {
        boolean z;
        boolean z2;
        long j;
        pgb pgbVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        y5d y5dVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        pgb pgbVar2;
        pgb pgbVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((disallowedGiftsSettings4 = this.U1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(htc.k(this.Y1));
            this.t2 = true;
            arrayList.add(htc.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                htc q = htc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                htc q2 = htc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                htc q3 = htc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = v85.b;
                    htc M = htc.M(v85.class);
                    M.v = 1;
                    M.H = (v75) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        ygb v = ygb.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new ap1(this, b)).collect(Collectors.toCollection(new bp1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new zi(b2)).collect(Collectors.toCollection(new bp1((byte) 0)));
        }
        if (this.V1 != hwc.h(this.R1).e() && (pgbVar3 = this.g2) != null) {
            ArrayList arrayList5 = pgbVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !z98.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (pq7.v1(this.R1).r4.M2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.U1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (pgbVar2 = this.g2) == null || pgbVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.U1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(htc.F(cn.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(htc.F(cn.M(16.0f)));
        } else {
            arrayList.add(htc.k(this.Y1));
        }
        arrayList.add(htc.k(this.a2));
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
            arrayList6.add(xo6.M0(2131749817, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.U1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(xo6.M0(2131749813, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(xo6.M0(2131749816, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(htc.n(this.x2, 52));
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
                    y5dVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    y5dVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                y5dVar.b();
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
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(m93Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !z98.p(starGift3)) {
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
                    htc i11 = v85.i(i10, starGift4, i10 == this.i2, starGift4.limited && (disallowedGiftsSettings2 = this.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(v85.i(i12, starGift, i12 == this.i2, starGift.limited && (disallowedGiftsSettings = this.U1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (pgbVar = this.g2) != null && !pgbVar.j) {
            pgbVar.a();
            htc q4 = htc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            htc q5 = htc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            htc q6 = htc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            htc q7 = htc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            htc q8 = htc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            htc q9 = htc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(htc.F(cn.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? uo9Var.getHeight() : f;
            }
            View childAt = uo9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return uo9Var.getY() + childAt.getY();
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
                    v75 v75Var = new v75(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(v75Var);
                    if (g41.b()) {
                        if (v75Var.f() > j) {
                            j = v75Var.f();
                        }
                    } else if (v75Var.h() != null && yk0.h().j()) {
                        z53 z53Var = new z53();
                        z53Var.c = "inapp";
                        z53Var.b = v75Var.h();
                        arrayList2.add(z53Var.a());
                    }
                }
            }
            if (g41.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((v75) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                yk0.h().o(arrayList2, new h85(this));
            }
        }
        if (arrayList.isEmpty()) {
            nq0.l(this.R1, null, new lq3(this, (byte) 12));
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i == j38.s5) {
            X0();
            return;
        }
        if (i == j38.L3) {
            suc sucVar2 = this.S1;
            if (sucVar2 != null) {
                sucVar2.O(true);
                return;
            }
            return;
        }
        if (i != j38.G0) {
            if (i != j38.O3) {
                if (i == j38.M3 && objArr[1] == this.g2 && (sucVar = this.S1) != null) {
                    sucVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new d61(this.c, this.K0).s(starGift.sticker, xo6.M0(2131749834, null), cn.W2(xo6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            suc sucVar3 = this.S1;
            if (sucVar3 != null) {
                sucVar3.O(true);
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
            TLRPC.UserFull b2 = pq7.v1(i3).b2(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == hwc.h(i3).e() || b2 == null) ? null : b2.disallowed_stargifts;
            this.U1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    y50.w(xo6.a0(null, null, 2131743188, km3.s(j)), d61.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            suc sucVar4 = this.S1;
            if (sucVar4 != null) {
                sucVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            suc sucVar5 = this.S1;
            if (sucVar5 != null) {
                sucVar5.O(true);
            }
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        j38.f(i).n(this, j38.s5);
        j38.f(i).n(this, j38.L3);
        j38.f(i).n(this, j38.G0);
        j38.f(i).n(this, j38.O3);
        j38.f(i).n(this, j38.M3);
    }

    @Override // i01
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (pq7.v1(i).A2()) {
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
            y50.w(xo6.a0(null, null, 2131743188, km3.s(this.V1)), d61.b0(T), R.raw.error, 36);
        }
    }

    public c95(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
