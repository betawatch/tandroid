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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h05 extends nz0 implements fq7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public w15 D2;
    public boolean E2;
    public final int R1;
    public jgf S1;
    public List T1;
    public csb U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final c6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final p74 b2;
    public final uz4 c2;
    public final kk d2;
    public final kk e2;
    public final ArrayList f2;
    public final eva g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public uwa p2;
    public final x76 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final sja u2;
    public final wn0 v2;
    public final View w2;
    public final View x2;
    public final ey9 y2;
    public final rrf z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0443  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h05(final Context context, final int i, final long j, List list, final xjf xjfVar) {
        super(context, (e) null, false, false, (ave) null);
        q33 q33Var;
        String str;
        int i2;
        int i3;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        nz4 nz4Var = new nz4(this);
        q33 q33Var2 = q33.h;
        this.v2 = new wn0(0, nz4Var, q33Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = yhf.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i4 = eve.V5;
        q0(i4);
        G(i4);
        this.g2 = nva.v(i, false).D(yhf.h(i).e(), true);
        nva.v(i, false).U();
        vf0 vf0Var = new vf0(context);
        vf0Var.setImportantForAccessibility(2);
        md0 md0Var = new md0((ave) null);
        if (j > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            String l = hif.l(b2);
            this.X1 = l;
            md0Var.p(b2);
            vf0Var.h(b2, md0Var);
            x8d c2 = rd7.w1(i).c2(j);
            this.U1 = (j == yhf.h(i).e() || c2 == null) ? null : c2.disallowed_stargifts;
            if (c2 == null) {
                rd7.w1(i).i3(b2, 0, true, null);
            }
            q33Var = q33Var2;
            str = l;
        } else {
            q33Var = q33Var2;
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            this.X1 = str;
            md0Var.o(O0);
            vf0Var.h(O0, md0Var);
        }
        this.t1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z1 = frameLayout;
        c6 c6Var = new c6(context, (byte) 18);
        this.Y1 = c6Var;
        c6Var.setClipChildren(false);
        c6Var.setClipToPadding(false);
        uwa uwaVar = new uwa(context, 70, 0);
        this.p2 = uwaVar;
        c6Var.addView(uwaVar, f2i.c(-1.0f, -1));
        vf0Var.setRoundRadius(pm.M(42.0f));
        c6Var.addView(vf0Var, f2i.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        bai.a(vf0Var);
        vf0Var.setOnClickListener(new g00(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, f2i.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        sr2.s(textView, 1, 20.0f);
        int i5 = eve.d5;
        fwe.X(textView, i5, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, f2i.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(yh5.a(textView.getText(), textView.getPaint()));
        x76 x76Var = new x76(context, this.K0);
        int i6 = eve.Rc;
        fwe.G(x76Var, i6, this.K0);
        x76Var.setTextSize(1, 14.0f);
        fwe.X(x76Var, i5, this.K0);
        x76Var.setGravity(17);
        x76Var.setLineSpacing(pm.M(2.33f), 1.0f);
        linearLayout.addView(x76Var, f2i.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(md6.M0(2131749952, null));
        x76Var.setText(TextUtils.concat(pm.X2(md6.a0(null, null, 2131749951, str)), " ", pm.I2(pm.m2(md6.M0(2131749950, null), new yn3((byte) 7)), true)));
        x76Var.setMaxWidth(yh5.a(x76Var.getText(), x76Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        sr2.s(textView2, 1, 20.0f);
        fwe.X(textView2, i5, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, f2i.t(-1, -2, 1, 4, 0, 4, 0));
        kk kkVar = new kk(context, this.K0, (byte) 5);
        this.d2 = kkVar;
        fwe.G(kkVar, i6, this.K0);
        kkVar.setTextSize(1, 14.0f);
        fwe.X(kkVar, i5, this.K0);
        kkVar.setGravity(17);
        boolean z2 = z;
        kk kkVar2 = new kk(context, this.K0, (byte) 6);
        this.e2 = kkVar2;
        fwe.G(kkVar2, i6, this.K0);
        kkVar2.setTextSize(1, 14.0f);
        fwe.X(kkVar2, i5, this.K0);
        kkVar2.setGravity(17);
        kkVar2.setAlpha(0.0f);
        kkVar2.setScaleX(0.85f);
        kkVar2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(kkVar, f2i.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(kkVar2, f2i.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(md6.M0(j < 0 ? 2131749831 : z2 ? 2131749822 : 2131749832, null));
        byte b = 9;
        int i7 = jq7.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, f2i.t(-2, -2, 1, 0, 9, 0, 4));
            x76 x76Var2 = new x76(context, this.K0);
            fwe.G(x76Var2, i6, this.K0);
            x76Var2.setTextSize(1, 14.0f);
            fwe.X(x76Var2, i5, this.K0);
            x76Var2.setGravity(17);
            linearLayout2.addView(x76Var2, f2i.t(-2, -2, 1, 26, 4, 26, 6));
            kkVar.setText(md6.M0(2131749821, null));
            i2 = 3;
            x76Var2.setText(md6.M0(2131749820, null));
            this.q2 = x76Var2;
        } else {
            i2 = 3;
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, f2i.t(-1, -2, 1, 0, 9, 0, 6));
                eva D = nva.v(i, false).D(j, true);
                i3 = i7;
                sa7 sa7Var = new sa7((Object) this, (Object) D, j, (Object) xjfVar, (Object) context, (byte) 7);
                sa7Var.run();
                kkVar.addOnAttachStateChangeListener(new ie(sa7Var, b));
                if (D.l.size() < 3) {
                    D.a();
                }
                jq7.f(i).h(kkVar, i3, new aw1(D, sa7Var, (byte) 26));
                p74 p74Var = new p74(i2, false);
                this.b2 = p74Var;
                p74Var.O = new rv(this, (byte) 10);
                this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(p74Var);
                this.m1.setSelectorType(9);
                this.m1.setSelectorDrawableColor(0);
                uz4 uz4Var = new uz4();
                this.c2 = uz4Var;
                uz4Var.C = false;
                uz4Var.m = false;
                uz4Var.n(350L);
                uz4Var.o(q33Var);
                uz4Var.D = (byte) 40;
                this.m1.setItemAnimator(uz4Var);
                this.m1.setOnItemClickListener(new o79() { // from class: sz4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // o79
                    public final void f(int i8, View view) {
                        btc btcVar;
                        h05 h05Var = h05.this;
                        ey0 ey0Var = h05Var.c;
                        byte b3 = 1;
                        zef G = h05Var.S1.G(i8 - 1);
                        if (G == null || !G.J(a05.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof cz4;
                        Context context2 = context;
                        int i9 = i;
                        xjf xjfVar2 = xjfVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new tz4(h05Var, context2, i9, (cz4) obj, h05Var.V1, new oz4(h05Var, xjfVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof cwc) {
                            cwc cwcVar = (cwc) obj;
                            eva evaVar = h05Var.g2;
                            long j2 = j;
                            if (evaVar != null && h05Var.k2 == h05Var.i2) {
                                ArrayList arrayList = evaVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i10 >= size) {
                                        btcVar = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i10);
                                    i10++;
                                    btc btcVar2 = (btc) obj2;
                                    if (btcVar2.gift.id == cwcVar.id) {
                                        btcVar = btcVar2;
                                        break;
                                    }
                                }
                                if (btcVar == null || ww7.p(btcVar.gift)) {
                                    return;
                                }
                                vz4 vz4Var = new vz4(h05Var, h05Var.getContext(), i9, yhf.h(i9).e(), h05Var.K0);
                                vz4Var.n2(btcVar, null);
                                vz4Var.d2(j2, new tbf((Object) h05Var, (Object) vz4Var, j2, (Object) xjfVar2, (byte) 5));
                                return;
                            }
                            if (G.r && cwcVar.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    th0 th0Var = new th0();
                                    th0Var.a = true;
                                    th0Var.e = true;
                                    wz4 wz4Var = new wz4(j2, cwcVar.title, cwcVar.id, h05Var.K0, ey0Var.getViewTreeObserver(), new pz4());
                                    wz4Var.f = new aw1(h05Var, xjfVar2, (byte) 25);
                                    T.showAsSheet(wz4Var, th0Var);
                                    return;
                                }
                                return;
                            }
                            if (cwcVar.auction) {
                                z00.V0(context2, h05Var.K0, i9, j2, cwcVar.id, new oz4(h05Var, xjfVar2, b3));
                                return;
                            }
                            if (!cwcVar.sold_out) {
                                if (cwcVar.limited_per_user && cwcVar.per_user_remains <= 0) {
                                    new d41(ey0Var, h05Var.K0).R(vci.b(cwcVar), pm.X2(md6.H(',', "Gift2PerUserLimit", cwcVar.per_user_total))).j();
                                    return;
                                }
                                h87 h87Var = new h87((Object) h05Var, (Object) context2, i9, (Object) cwcVar, (Object) xjfVar2, (byte) 16);
                                if (cwcVar.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    bf bfVar = new bf(3, null, h05Var.getContext());
                                    bfVar.r(500L);
                                    bhe bheVar = new bhe();
                                    bheVar.gift_id = cwcVar.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(bheVar, new cv0((Object) h05Var, (Object) bfVar, (Object) h87Var, (Object) xjfVar2, (byte) 6));
                                    return;
                                }
                                if (!cwcVar.require_premium || yhf.h(i9).p()) {
                                    h87Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    sn8 sn8Var = new sn8(T2, i9, null, null, cwcVar, h05Var.K0);
                                    vf0 vf0Var2 = new vf0(h05Var.getContext());
                                    cn cnVar = new cn(pm.M(160.0f), 4, vf0Var2, false);
                                    vf0Var2.setImageDrawable(cnVar);
                                    vf0Var2.addOnAttachStateChangeListener(new up1(cnVar, (byte) 1));
                                    cnVar.h(vci.b(cwcVar), false);
                                    sn8Var.v2 = vf0Var2;
                                    sn8Var.show();
                                    cnVar.f();
                                    return;
                                }
                                return;
                            }
                            ave aveVar = h05Var.K0;
                            if (context2 != null) {
                                ny0 g = s98.g(1, aveVar, context2, false);
                                LinearLayout j3 = s98.j(context2, 1);
                                j3.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                vf0 vf0Var3 = new vf0(context2);
                                oxa.n1(vf0Var3.getImageReceiver(), cwcVar, jq7.p2);
                                j3.addView(vf0Var3, f2i.t(jq7.p2, jq7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                vd4.x(textView3, eve.d5, aveVar, 1, 20.0f);
                                s98.o(textView3, 17, null, 2131749835);
                                TextView i11 = dja.i(j3, textView3, f2i.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                i11.setTextSize(1, 14.0f);
                                i11.setTypeface(pm.o());
                                i11.setGravity(17);
                                qm8.y(i11, eve.k7, aveVar, null, 2131749836);
                                j3.addView(i11, f2i.t(-1, -2, 17, 20, 0, 20, 4));
                                rqe rqeVar = new rqe(context2, aveVar);
                                if (cwcVar.first_sale_date != 0) {
                                    rqeVar.h(cwcVar.first_sale_date, md6.M0(2131749838, null));
                                }
                                if (cwcVar.last_sale_date != 0) {
                                    rqeVar.h(cwcVar.last_sale_date, md6.M0(2131749837, null));
                                }
                                rqeVar.g(md6.M0(2131749834, null), oxa.j1(false, "⭐️ ".concat(md6.E(cwcVar.stars, ',')), 0.8f, null), null, null);
                                if (cwcVar.limited) {
                                    oxa.K0(rqeVar, i9, cwcVar, aveVar);
                                }
                                j3.addView(rqeVar, f2i.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                e61 e61Var = new e61(aveVar, context2, true);
                                e61Var.i(md6.M0(2131747363, null), false, true);
                                j3.addView(e61Var, f2i.o(-1, 48));
                                g.Q = j3;
                                ny0[] ny0VarArr = {g};
                                ny0VarArr[0].U0 = false;
                                e61Var.setOnClickListener(new i5(ny0VarArr, (byte) 5));
                                ny0VarArr[0].D();
                                e T3 = LaunchActivity.T();
                                if (!pm.S1() && !pm.w1(T3)) {
                                    ny0VarArr[0].U(T3);
                                }
                                ny0VarArr[0].show();
                            }
                        }
                    }
                });
                X0();
                this.S1.O(false);
                S0();
                if (el0.a(i).c(j)) {
                    W0(true);
                }
                jq7.f(i).b(this, jq7.s5);
                jq7.f(i).b(this, jq7.L3);
                jq7.f(i).b(this, jq7.G0);
                jq7.f(i).b(this, jq7.O3);
                jq7.f(i).b(this, i3);
                this.n1.setTitle(F0());
                jq7.i(this.n1.getTitleTextView());
                pm.F2(this.n1);
                this.u1 = false;
                n15 n15Var = this.Y0;
                wh0 wh0Var = new wh0(n15Var, new nz4(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, f2i.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.v0;
                pm.A3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(wh0Var.b(view3));
                this.x2 = new View(context);
                rrf rrfVar = new rrf(-2, this.K0, context, true);
                this.z2 = rrfVar;
                rrfVar.r = 12;
                int i9 = eve.t6;
                rrfVar.i(i9, eve.A6, i9, eve.c6, eve.X5);
                rrf rrfVar2 = this.z2;
                bn0 bn0Var = wh0Var.c;
                zm0 c = bn0Var.c(rrfVar2, null, false);
                c.q(n3h.m(this.K0));
                c.s(pm.M(20.0f));
                c.r(pm.M(6.0f));
                rrfVar2.setBlurredBackground(c);
                this.z2.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
                this.z2.setDelegate(new ya3((Object) this, (byte) 11));
                ey9 ey9Var = new ey9(this, context, new TextPaint(1), (byte) 19);
                this.y2 = ey9Var;
                ey9Var.addView(this.z2, f2i.e(-2, 52, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, f2i.e(-1, 52, 48));
                ey9 ey9Var2 = this.y2;
                int i10 = this.v0;
                pm.A3(ey9Var2, i10, 0, i10, 0);
                sja sjaVar = new sja(context, this.K0);
                this.u2 = sjaVar;
                sjaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(F0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new yf2(this, (byte) 22));
                wh0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                sja sjaVar2 = this.u2;
                int i11 = this.v0;
                pm.A3(sjaVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                ed9 ed9Var = new ed9(i, this.K0, context);
                zm0 c3 = bn0Var.c(ed9Var, null, false);
                c3.q(n3h.m(this.K0));
                c3.s(pm.M(23.0f));
                c3.r(pm.M(6.0f));
                ed9Var.setBackground(c3);
                bai.a(ed9Var);
                ed9Var.setOnClickListener(new zy4(this, frameLayout3, ed9Var, (byte) 1));
                this.u2.addView(ed9Var, f2i.e(-2, 58, 5));
                n15Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, f2i.t(-2, -2, 1, 0, 9, 0, 4));
            jq7.i(kkVar);
            kkVar.setText(lw3.m(pm.X2(md6.a0(null, null, 2131749830, str)), kkVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i3 = i7;
        p74 p74Var2 = new p74(i2, false);
        this.b2 = p74Var2;
        p74Var2.O = new rv(this, (byte) 10);
        this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(p74Var2);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        uz4 uz4Var2 = new uz4();
        this.c2 = uz4Var2;
        uz4Var2.C = false;
        uz4Var2.m = false;
        uz4Var2.n(350L);
        uz4Var2.o(q33Var);
        uz4Var2.D = (byte) 40;
        this.m1.setItemAnimator(uz4Var2);
        this.m1.setOnItemClickListener(new o79() { // from class: sz4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // o79
            public final void f(int i82, View view4) {
                btc btcVar;
                h05 h05Var = h05.this;
                ey0 ey0Var = h05Var.c;
                byte b3 = 1;
                zef G = h05Var.S1.G(i82 - 1);
                if (G == null || !G.J(a05.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof cz4;
                Context context2 = context;
                int i92 = i;
                xjf xjfVar2 = xjfVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new tz4(h05Var, context2, i92, (cz4) obj, h05Var.V1, new oz4(h05Var, xjfVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof cwc) {
                    cwc cwcVar = (cwc) obj;
                    eva evaVar = h05Var.g2;
                    long j2 = j;
                    if (evaVar != null && h05Var.k2 == h05Var.i2) {
                        ArrayList arrayList = evaVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i102 >= size) {
                                btcVar = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i102);
                            i102++;
                            btc btcVar2 = (btc) obj2;
                            if (btcVar2.gift.id == cwcVar.id) {
                                btcVar = btcVar2;
                                break;
                            }
                        }
                        if (btcVar == null || ww7.p(btcVar.gift)) {
                            return;
                        }
                        vz4 vz4Var = new vz4(h05Var, h05Var.getContext(), i92, yhf.h(i92).e(), h05Var.K0);
                        vz4Var.n2(btcVar, null);
                        vz4Var.d2(j2, new tbf((Object) h05Var, (Object) vz4Var, j2, (Object) xjfVar2, (byte) 5));
                        return;
                    }
                    if (G.r && cwcVar.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            th0 th0Var = new th0();
                            th0Var.a = true;
                            th0Var.e = true;
                            wz4 wz4Var = new wz4(j2, cwcVar.title, cwcVar.id, h05Var.K0, ey0Var.getViewTreeObserver(), new pz4());
                            wz4Var.f = new aw1(h05Var, xjfVar2, (byte) 25);
                            T.showAsSheet(wz4Var, th0Var);
                            return;
                        }
                        return;
                    }
                    if (cwcVar.auction) {
                        z00.V0(context2, h05Var.K0, i92, j2, cwcVar.id, new oz4(h05Var, xjfVar2, b3));
                        return;
                    }
                    if (!cwcVar.sold_out) {
                        if (cwcVar.limited_per_user && cwcVar.per_user_remains <= 0) {
                            new d41(ey0Var, h05Var.K0).R(vci.b(cwcVar), pm.X2(md6.H(',', "Gift2PerUserLimit", cwcVar.per_user_total))).j();
                            return;
                        }
                        h87 h87Var = new h87((Object) h05Var, (Object) context2, i92, (Object) cwcVar, (Object) xjfVar2, (byte) 16);
                        if (cwcVar.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            bf bfVar = new bf(3, null, h05Var.getContext());
                            bfVar.r(500L);
                            bhe bheVar = new bhe();
                            bheVar.gift_id = cwcVar.id;
                            ConnectionsManager.getInstance(i92).sendRequest(bheVar, new cv0((Object) h05Var, (Object) bfVar, (Object) h87Var, (Object) xjfVar2, (byte) 6));
                            return;
                        }
                        if (!cwcVar.require_premium || yhf.h(i92).p()) {
                            h87Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            sn8 sn8Var = new sn8(T2, i92, null, null, cwcVar, h05Var.K0);
                            vf0 vf0Var2 = new vf0(h05Var.getContext());
                            cn cnVar = new cn(pm.M(160.0f), 4, vf0Var2, false);
                            vf0Var2.setImageDrawable(cnVar);
                            vf0Var2.addOnAttachStateChangeListener(new up1(cnVar, (byte) 1));
                            cnVar.h(vci.b(cwcVar), false);
                            sn8Var.v2 = vf0Var2;
                            sn8Var.show();
                            cnVar.f();
                            return;
                        }
                        return;
                    }
                    ave aveVar = h05Var.K0;
                    if (context2 != null) {
                        ny0 g = s98.g(1, aveVar, context2, false);
                        LinearLayout j3 = s98.j(context2, 1);
                        j3.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        vf0 vf0Var3 = new vf0(context2);
                        oxa.n1(vf0Var3.getImageReceiver(), cwcVar, jq7.p2);
                        j3.addView(vf0Var3, f2i.t(jq7.p2, jq7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        vd4.x(textView3, eve.d5, aveVar, 1, 20.0f);
                        s98.o(textView3, 17, null, 2131749835);
                        TextView i112 = dja.i(j3, textView3, f2i.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        i112.setTextSize(1, 14.0f);
                        i112.setTypeface(pm.o());
                        i112.setGravity(17);
                        qm8.y(i112, eve.k7, aveVar, null, 2131749836);
                        j3.addView(i112, f2i.t(-1, -2, 17, 20, 0, 20, 4));
                        rqe rqeVar = new rqe(context2, aveVar);
                        if (cwcVar.first_sale_date != 0) {
                            rqeVar.h(cwcVar.first_sale_date, md6.M0(2131749838, null));
                        }
                        if (cwcVar.last_sale_date != 0) {
                            rqeVar.h(cwcVar.last_sale_date, md6.M0(2131749837, null));
                        }
                        rqeVar.g(md6.M0(2131749834, null), oxa.j1(false, "⭐️ ".concat(md6.E(cwcVar.stars, ',')), 0.8f, null), null, null);
                        if (cwcVar.limited) {
                            oxa.K0(rqeVar, i92, cwcVar, aveVar);
                        }
                        j3.addView(rqeVar, f2i.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        e61 e61Var = new e61(aveVar, context2, true);
                        e61Var.i(md6.M0(2131747363, null), false, true);
                        j3.addView(e61Var, f2i.o(-1, 48));
                        g.Q = j3;
                        ny0[] ny0VarArr = {g};
                        ny0VarArr[0].U0 = false;
                        e61Var.setOnClickListener(new i5(ny0VarArr, (byte) 5));
                        ny0VarArr[0].D();
                        e T3 = LaunchActivity.T();
                        if (!pm.S1() && !pm.w1(T3)) {
                            ny0VarArr[0].U(T3);
                        }
                        ny0VarArr[0].show();
                    }
                }
            }
        });
        X0();
        this.S1.O(false);
        S0();
        if (el0.a(i).c(j)) {
        }
        jq7.f(i).b(this, jq7.s5);
        jq7.f(i).b(this, jq7.L3);
        jq7.f(i).b(this, jq7.G0);
        jq7.f(i).b(this, jq7.O3);
        jq7.f(i).b(this, i3);
        this.n1.setTitle(F0());
        jq7.i(this.n1.getTitleTextView());
        pm.F2(this.n1);
        this.u1 = false;
        n15 n15Var2 = this.Y0;
        wh0 wh0Var2 = new wh0(n15Var2, new nz4(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, f2i.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.v0;
        pm.A3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(wh0Var2.b(view32));
        this.x2 = new View(context);
        rrf rrfVar3 = new rrf(-2, this.K0, context, true);
        this.z2 = rrfVar3;
        rrfVar3.r = 12;
        int i92 = eve.t6;
        rrfVar3.i(i92, eve.A6, i92, eve.c6, eve.X5);
        rrf rrfVar22 = this.z2;
        bn0 bn0Var2 = wh0Var2.c;
        zm0 c4 = bn0Var2.c(rrfVar22, null, false);
        c4.q(n3h.m(this.K0));
        c4.s(pm.M(20.0f));
        c4.r(pm.M(6.0f));
        rrfVar22.setBlurredBackground(c4);
        this.z2.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        this.z2.setDelegate(new ya3((Object) this, (byte) 11));
        ey9 ey9Var3 = new ey9(this, context, new TextPaint(1), (byte) 19);
        this.y2 = ey9Var3;
        ey9Var3.addView(this.z2, f2i.e(-2, 52, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, f2i.e(-1, 52, 48));
        ey9 ey9Var22 = this.y2;
        int i102 = this.v0;
        pm.A3(ey9Var22, i102, 0, i102, 0);
        sja sjaVar3 = new sja(context, this.K0);
        this.u2 = sjaVar3;
        sjaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(F0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new yf2(this, (byte) 22));
        wh0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        sja sjaVar22 = this.u2;
        int i112 = this.v0;
        pm.A3(sjaVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        ed9 ed9Var2 = new ed9(i, this.K0, context);
        zm0 c32 = bn0Var2.c(ed9Var2, null, false);
        c32.q(n3h.m(this.K0));
        c32.s(pm.M(23.0f));
        c32.r(pm.M(6.0f));
        ed9Var2.setBackground(c32);
        bai.a(ed9Var2);
        ed9Var2.setOnClickListener(new zy4(this, frameLayout32, ed9Var2, (byte) 1));
        this.u2.addView(ed9Var2, f2i.e(-2, 58, 5));
        n15Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.R1, 0, true, new zu4((Object) this, (byte) 3), this.K0);
        this.S1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return this.W1 ? md6.M0(2131749805, null) : lw3.m(md6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // nz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        sja sjaVar = this.u2;
        if (sjaVar == null) {
            return;
        }
        int i2 = pm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        sjaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / pm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        a89 a89Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != a89Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == a89Var) {
                f = a89Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = pm.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                ey9 ey9Var = this.y2;
                if (z) {
                    ey9Var.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == a89Var) {
                        a89Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = a89Var.getY() + view4.getY() + pm.M(6.0f);
                    }
                    float h = wh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = a89Var.getChildCount() > 0 ? a89Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    ey9Var.setTranslationY(max2 - pm.M(6.0f));
                    ey9Var.setVisibility(0);
                    M = Math.max(M, Math.round(((pm.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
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
        M = pm.M(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        ey9 ey9Var2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // nz0
    public final void S0() {
        super.S0();
        sja sjaVar = this.u2;
        if (sjaVar != null) {
            sjaVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, jgf jgfVar) {
        boolean z;
        boolean z2;
        long j;
        eva evaVar;
        cwc cwcVar;
        csb csbVar;
        csb csbVar2;
        rrf rrfVar;
        csb csbVar3;
        eva evaVar2;
        eva evaVar3;
        csb csbVar4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((csbVar4 = this.U1) != null && csbVar4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(zef.k(this.Y1));
            this.t2 = true;
            arrayList.add(zef.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                zef q = zef.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                zef q2 = zef.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                zef q3 = zef.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = a05.b;
                    zef M = zef.M(a05.class);
                    M.v = 1;
                    M.H = (cz4) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        nva v = nva.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new km1(this, b)).collect(Collectors.toCollection(new lm1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new of(b2)).collect(Collectors.toCollection(new lm1((byte) 0)));
        }
        if (this.V1 != yhf.h(this.R1).e() && (evaVar3 = this.g2) != null) {
            ArrayList arrayList5 = evaVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                cwc cwcVar2 = ((btc) obj2).gift;
                if ((cwcVar2 instanceof kxc) && !ww7.p(cwcVar2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (rd7.w1(this.R1).r4.P2.f || (arrayList4.isEmpty() && ((csbVar3 = this.U1) == null || csbVar3.disallow_unique_stargifts || (evaVar2 = this.g2) == null || evaVar2.l.isEmpty()))) {
            csb csbVar5 = this.U1;
            if (csbVar5 == null || csbVar5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(zef.F(pm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(zef.F(pm.M(16.0f)));
        } else {
            arrayList.add(zef.k(this.Y1));
        }
        arrayList.add(zef.k(this.a2));
        TreeSet treeSet = new TreeSet();
        csb csbVar6 = this.U1;
        if (csbVar6 == null || !csbVar6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((cwc) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.i2 = -1;
        this.h2 = -1;
        if (!arrayList4.isEmpty()) {
            this.h2 = arrayList6.size();
            arrayList6.add(md6.M0(2131749816, null));
        }
        csb csbVar7 = this.U1;
        if ((csbVar7 == null || !csbVar7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(md6.M0(2131749812, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(md6.M0(2131749815, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(zef.n(this.x2, 52));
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
                    rrfVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    rrfVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                rrfVar.b();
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
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(q33Var).start();
        }
        if (this.g2 != null && this.k2 == this.i2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.g2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                btc btcVar = (btc) obj3;
                cwc cwcVar3 = btcVar.gift;
                if ((cwcVar3 instanceof kxc) && !ww7.p(cwcVar3)) {
                    arrayList4.add(btcVar.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            cwc cwcVar4 = (cwc) arrayList4.get(i9);
            int i10 = this.k2;
            if (i10 == this.h2 || i10 == this.i2 || (i10 == this.j2 && (cwcVar4.availability_resale > j || cwcVar4.require_premium || cwcVar4.locked_until_date != 0))) {
                if (cwcVar4.sold_out || cwcVar4.availability_resale <= j || i10 == this.j2) {
                    cwcVar = cwcVar4;
                } else {
                    zef i11 = a05.i(i10, cwcVar4, i10 == this.i2, cwcVar4.limited && (csbVar2 = this.U1) != null && csbVar2.disallow_limited_stargifts, false, false, false);
                    cwcVar = cwcVar4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(a05.i(i12, cwcVar, i12 == this.i2, cwcVar.limited && (csbVar = this.U1) != null && csbVar.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (evaVar = this.g2) != null && !evaVar.j) {
            evaVar.a();
            zef q4 = zef.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zef q5 = zef.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zef q6 = zef.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            zef q7 = zef.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            zef q8 = zef.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            zef q9 = zef.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(zef.F(pm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            a89 a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                return f == Float.MAX_VALUE ? a89Var.getHeight() : f;
            }
            View childAt = a89Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return a89Var.getY() + childAt.getY();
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
        zoc zocVar;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                zoc zocVar2 = (zoc) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(zocVar2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zocVar = null;
                            break;
                        }
                        zocVar = (zoc) it.next();
                        if (zocVar != zocVar2 && "XTR".equalsIgnoreCase(zocVar.currency) && zocVar.months == zocVar2.months) {
                            break;
                        }
                    }
                    cz4 cz4Var = new cz4(zocVar2, zocVar);
                    arrayList.add(cz4Var);
                    if (i21.b()) {
                        if (cz4Var.f() > j) {
                            j = cz4Var.f();
                        }
                    } else if (cz4Var.h() != null && vj0.h().j()) {
                        k5 k5Var = new k5();
                        k5Var.b = "inapp";
                        k5Var.a = cz4Var.h();
                        arrayList2.add(k5Var.a());
                    }
                }
            }
            if (i21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cz4) obj).f = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                vj0.h().o(arrayList2, new nz4(this));
            }
        }
        if (arrayList.isEmpty()) {
            cp0.l(this.R1, null, new ik3(this, (byte) 12));
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        if (i == jq7.s5) {
            X0();
            return;
        }
        if (i == jq7.L3) {
            jgf jgfVar2 = this.S1;
            if (jgfVar2 != null) {
                jgfVar2.O(true);
                return;
            }
            return;
        }
        if (i != jq7.G0) {
            if (i != jq7.O3) {
                if (i == jq7.M3 && objArr[1] == this.g2 && (jgfVar = this.S1) != null) {
                    jgfVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            cwc cwcVar = (cwc) objArr[0];
            new d41(this.c, this.K0).s(cwcVar.sticker, md6.M0(2131749833, null), pm.X2(md6.H(',', "Gift2SoldOutCount", cwcVar.availability_total))).j();
            jgf jgfVar3 = this.S1;
            if (jgfVar3 != null) {
                jgfVar3.O(true);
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
            x8d c2 = rd7.w1(i3).c2(j);
            csb csbVar = (j == yhf.h(i3).e() || c2 == null) ? null : c2.disallowed_stargifts;
            this.U1 = csbVar;
            if (csbVar != null && csbVar.disallow_premium_gifts && csbVar.disallow_unique_stargifts && csbVar.disallow_limited_stargifts && csbVar.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    b50.w(md6.a0(null, null, 2131743093, pth.s(j)), d41.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            jgf jgfVar4 = this.S1;
            if (jgfVar4 != null) {
                jgfVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            jgf jgfVar5 = this.S1;
            if (jgfVar5 != null) {
                jgfVar5.O(true);
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        jq7.f(i).n(this, jq7.s5);
        jq7.f(i).n(this, jq7.L3);
        jq7.f(i).n(this, jq7.G0);
        jq7.f(i).n(this, jq7.O3);
        jq7.f(i).n(this, jq7.M3);
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (rd7.w1(i).B2()) {
            kzg.b(i);
            return;
        }
        csb csbVar = this.U1;
        if (csbVar == null || !csbVar.disallow_premium_gifts || !csbVar.disallow_unique_stargifts || !csbVar.disallow_limited_stargifts || !csbVar.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            b50.w(md6.a0(null, null, 2131743093, pth.s(this.V1)), d41.b0(T), R.raw.error, 36);
        }
    }

    public h05(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
