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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d25 extends sz0 implements ss7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public s35 D2;
    public boolean E2;
    public final int R1;
    public kgf S1;
    public List T1;
    public ivb U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final c6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final h94 b2;
    public final q15 c2;
    public final kk d2;
    public final kk e2;
    public final ArrayList f2;
    public final c0b g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public t1b p2;
    public final aa6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final poa u2;
    public final zn0 v2;
    public final View w2;
    public final View x2;
    public final o2a y2;
    public final trf z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0443  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d25(final Context context, final int i, final long j, List list, final yjf yjfVar) {
        super(context, (e) null, false, false, (wue) null);
        t43 t43Var;
        String str;
        int i2;
        int i3;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        j15 j15Var = new j15(this);
        t43 t43Var2 = t43.h;
        this.v2 = new zn0(0, j15Var, t43Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = zhf.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i4 = ave.V5;
        p0(i4);
        F(i4);
        this.g2 = l0b.v(i, false).D(zhf.h(i).e(), true);
        l0b.v(i, false).U();
        wf0 wf0Var = new wf0(context);
        wf0Var.setImportantForAccessibility(2);
        nd0 nd0Var = new nd0((wue) null);
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            String l = iif.l(b2);
            this.X1 = l;
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
            t8d c2 = gg7.w1(i).c2(j);
            this.U1 = (j == zhf.h(i).e() || c2 == null) ? null : c2.disallowed_stargifts;
            if (c2 == null) {
                gg7.w1(i).i3(b2, 0, true, null);
            }
            t43Var = t43Var2;
            str = l;
        } else {
            t43Var = t43Var2;
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            this.X1 = str;
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
        }
        this.t1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z1 = frameLayout;
        c6 c6Var = new c6(context, (byte) 18);
        this.Y1 = c6Var;
        c6Var.setClipChildren(false);
        c6Var.setClipToPadding(false);
        t1b t1bVar = new t1b(context, 70, 0);
        this.p2 = t1bVar;
        c6Var.addView(t1bVar, g2i.c(-1.0f, -1));
        wf0Var.setRoundRadius(pm.M(42.0f));
        c6Var.addView(wf0Var, g2i.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        u8i.a(wf0Var);
        wf0Var.setOnClickListener(new h00(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, g2i.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        os2.t(textView, 1, 20.0f);
        int i5 = ave.d5;
        bwe.X(textView, i5, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, g2i.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(wj5.a(textView.getText(), textView.getPaint()));
        aa6 aa6Var = new aa6(context, this.K0);
        int i6 = ave.Rc;
        bwe.G(aa6Var, i6, this.K0);
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, i5, this.K0);
        aa6Var.setGravity(17);
        aa6Var.setLineSpacing(pm.M(2.33f), 1.0f);
        linearLayout.addView(aa6Var, g2i.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(rf6.M0(2131749952, null));
        aa6Var.setText(TextUtils.concat(pm.X2(rf6.a0(null, null, 2131749951, str)), " ", pm.I2(pm.m2(rf6.M0(2131749950, null), new hp3((byte) 7)), true)));
        aa6Var.setMaxWidth(wj5.a(aa6Var.getText(), aa6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        os2.t(textView2, 1, 20.0f);
        bwe.X(textView2, i5, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, g2i.t(-1, -2, 1, 4, 0, 4, 0));
        kk kkVar = new kk(context, this.K0, (byte) 5);
        this.d2 = kkVar;
        bwe.G(kkVar, i6, this.K0);
        kkVar.setTextSize(1, 14.0f);
        bwe.X(kkVar, i5, this.K0);
        kkVar.setGravity(17);
        boolean z2 = z;
        kk kkVar2 = new kk(context, this.K0, (byte) 6);
        this.e2 = kkVar2;
        bwe.G(kkVar2, i6, this.K0);
        kkVar2.setTextSize(1, 14.0f);
        bwe.X(kkVar2, i5, this.K0);
        kkVar2.setGravity(17);
        kkVar2.setAlpha(0.0f);
        kkVar2.setScaleX(0.85f);
        kkVar2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(kkVar, g2i.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(kkVar2, g2i.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(rf6.M0(j < 0 ? 2131749831 : z2 ? 2131749822 : 2131749832, null));
        byte b = 9;
        int i7 = ws7.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, g2i.t(-2, -2, 1, 0, 9, 0, 4));
            aa6 aa6Var2 = new aa6(context, this.K0);
            bwe.G(aa6Var2, i6, this.K0);
            aa6Var2.setTextSize(1, 14.0f);
            bwe.X(aa6Var2, i5, this.K0);
            aa6Var2.setGravity(17);
            linearLayout2.addView(aa6Var2, g2i.t(-2, -2, 1, 26, 4, 26, 6));
            kkVar.setText(rf6.M0(2131749821, null));
            i2 = 3;
            aa6Var2.setText(rf6.M0(2131749820, null));
            this.q2 = aa6Var2;
        } else {
            i2 = 3;
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, g2i.t(-1, -2, 1, 0, 9, 0, 6));
                c0b D = l0b.v(i, false).D(j, true);
                i3 = i7;
                fd7 fd7Var = new fd7((Object) this, (Object) D, j, (Object) yjfVar, (Object) context, (byte) 7);
                fd7Var.run();
                kkVar.addOnAttachStateChangeListener(new ie(fd7Var, b));
                if (D.l.size() < 3) {
                    D.a();
                }
                ws7.f(i).h(kkVar, i3, new mw1(D, fd7Var, (byte) 26));
                h94 h94Var = new h94(i2, false);
                this.b2 = h94Var;
                h94Var.O = new rv(this, (byte) 11);
                this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(h94Var);
                this.m1.setSelectorType(9);
                this.m1.setSelectorDrawableColor(0);
                q15 q15Var = new q15();
                this.c2 = q15Var;
                q15Var.C = false;
                q15Var.m = false;
                q15Var.n(350L);
                q15Var.o(t43Var);
                q15Var.D = (byte) 40;
                this.m1.setItemAnimator(q15Var);
                this.m1.setOnItemClickListener(new fb9() { // from class: o15
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // fb9
                    public final void f(int i8, View view) {
                        etc etcVar;
                        d25 d25Var = d25.this;
                        jy0 jy0Var = d25Var.c;
                        byte b3 = 1;
                        aff G = d25Var.S1.G(i8 - 1);
                        if (G == null || !G.J(w15.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof y05;
                        Context context2 = context;
                        int i9 = i;
                        yjf yjfVar2 = yjfVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new p15(d25Var, context2, i9, (y05) obj, d25Var.V1, new k15(d25Var, yjfVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof fwc) {
                            fwc fwcVar = (fwc) obj;
                            c0b c0bVar = d25Var.g2;
                            long j2 = j;
                            if (c0bVar != null && d25Var.k2 == d25Var.i2) {
                                ArrayList arrayList = c0bVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i10 >= size) {
                                        etcVar = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i10);
                                    i10++;
                                    etc etcVar2 = (etc) obj2;
                                    if (etcVar2.gift.id == fwcVar.id) {
                                        etcVar = etcVar2;
                                        break;
                                    }
                                }
                                if (etcVar == null || mz7.p(etcVar.gift)) {
                                    return;
                                }
                                r15 r15Var = new r15(d25Var, d25Var.getContext(), i9, zhf.h(i9).e(), d25Var.K0);
                                r15Var.n2(etcVar, null);
                                r15Var.d2(j2, new sbf((Object) d25Var, (Object) r15Var, j2, (Object) yjfVar2, (byte) 5));
                                return;
                            }
                            if (G.r && fwcVar.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    uh0 uh0Var = new uh0();
                                    uh0Var.a = true;
                                    uh0Var.e = true;
                                    s15 s15Var = new s15(j2, fwcVar.title, fwcVar.id, d25Var.K0, jy0Var.getViewTreeObserver(), new l15());
                                    s15Var.f = new mw1(d25Var, yjfVar2, (byte) 25);
                                    T.showAsSheet(s15Var, uh0Var);
                                    return;
                                }
                                return;
                            }
                            if (fwcVar.auction) {
                                a10.V0(context2, d25Var.K0, i9, j2, fwcVar.id, new k15(d25Var, yjfVar2, b3));
                                return;
                            }
                            if (!fwcVar.sold_out) {
                                if (fwcVar.limited_per_user && fwcVar.per_user_remains <= 0) {
                                    new j41(jy0Var, d25Var.K0).R(roe.b(fwcVar), pm.X2(rf6.H(',', "Gift2PerUserLimit", fwcVar.per_user_total))).j();
                                    return;
                                }
                                ua7 ua7Var = new ua7((Object) d25Var, (Object) context2, i9, (Object) fwcVar, (Object) yjfVar2, (byte) 16);
                                if (fwcVar.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    bf bfVar = new bf(3, null, d25Var.getContext());
                                    bfVar.r(500L);
                                    tge tgeVar = new tge();
                                    tgeVar.gift_id = fwcVar.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(tgeVar, new gv0((Object) d25Var, (Object) bfVar, (Object) ua7Var, (Object) yjfVar2, (byte) 6));
                                    return;
                                }
                                if (!fwcVar.require_premium || zhf.h(i9).p()) {
                                    ua7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    sq8 sq8Var = new sq8(T2, i9, null, null, fwcVar, d25Var.K0);
                                    wf0 wf0Var2 = new wf0(d25Var.getContext());
                                    cn cnVar = new cn(pm.M(160.0f), 4, wf0Var2, false);
                                    wf0Var2.setImageDrawable(cnVar);
                                    wf0Var2.addOnAttachStateChangeListener(new bq1(cnVar, (byte) 1));
                                    cnVar.i(roe.b(fwcVar), false);
                                    sq8Var.v2 = wf0Var2;
                                    sq8Var.show();
                                    cnVar.f();
                                    return;
                                }
                                return;
                            }
                            wue wueVar = d25Var.K0;
                            if (context2 != null) {
                                sy0 g = dd8.g(1, wueVar, context2, false);
                                LinearLayout j3 = dd8.j(context2, 1);
                                j3.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                wf0 wf0Var3 = new wf0(context2);
                                n2b.m1(wf0Var3.getImageReceiver(), fwcVar, ws7.p2);
                                j3.addView(wf0Var3, g2i.t(ws7.p2, ws7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                of4.x(textView3, ave.d5, wueVar, 1, 20.0f);
                                dd8.o(textView3, 17, null, 2131749835);
                                TextView l2 = dd8.l(j3, textView3, g2i.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                l2.setTextSize(1, 14.0f);
                                l2.setTypeface(pm.o());
                                l2.setGravity(17);
                                qp8.y(l2, ave.k7, wueVar, null, 2131749836);
                                j3.addView(l2, g2i.t(-1, -2, 17, 20, 0, 20, 4));
                                mqe mqeVar = new mqe(context2, wueVar);
                                if (fwcVar.first_sale_date != 0) {
                                    mqeVar.h(fwcVar.first_sale_date, rf6.M0(2131749838, null));
                                }
                                if (fwcVar.last_sale_date != 0) {
                                    mqeVar.h(fwcVar.last_sale_date, rf6.M0(2131749837, null));
                                }
                                mqeVar.g(rf6.M0(2131749834, null), n2b.j1(false, "⭐️ ".concat(rf6.E(fwcVar.stars, ',')), 0.8f, null), null, null);
                                if (fwcVar.limited) {
                                    n2b.K0(mqeVar, i9, fwcVar, wueVar);
                                }
                                j3.addView(mqeVar, g2i.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                k61 k61Var = new k61(wueVar, context2, true);
                                k61Var.i(rf6.M0(2131747363, null), false, true);
                                j3.addView(k61Var, g2i.o(-1, 48));
                                g.Q = j3;
                                sy0[] sy0VarArr = {g};
                                sy0VarArr[0].U0 = false;
                                k61Var.setOnClickListener(new i5(sy0VarArr, (byte) 5));
                                sy0VarArr[0].D();
                                e T3 = LaunchActivity.T();
                                if (!pm.S1() && !pm.w1(T3)) {
                                    sy0VarArr[0].U(T3);
                                }
                                sy0VarArr[0].show();
                            }
                        }
                    }
                });
                X0();
                this.S1.O(false);
                S0();
                if (gl0.a(i).c(j)) {
                    W0(true);
                }
                ws7.f(i).b(this, ws7.s5);
                ws7.f(i).b(this, ws7.L3);
                ws7.f(i).b(this, ws7.G0);
                ws7.f(i).b(this, ws7.O3);
                ws7.f(i).b(this, i3);
                this.n1.setTitle(E0());
                ws7.i(this.n1.getTitleTextView());
                pm.F2(this.n1);
                this.u1 = false;
                j35 j35Var = this.Y0;
                xh0 xh0Var = new xh0(j35Var, new j15(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, g2i.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.v0;
                pm.A3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(xh0Var.b(view3));
                this.x2 = new View(context);
                trf trfVar = new trf(-2, this.K0, context, true);
                this.z2 = trfVar;
                trfVar.r = 12;
                int i9 = ave.t6;
                trfVar.i(i9, ave.A6, i9, ave.c6, ave.X5);
                trf trfVar2 = this.z2;
                en0 en0Var = xh0Var.c;
                cn0 c = en0Var.c(trfVar2, null, false);
                c.q(u3h.m(this.K0));
                c.s(pm.M(20.0f));
                c.r(pm.M(6.0f));
                trfVar2.setBlurredBackground(c);
                this.z2.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
                this.z2.setDelegate(new lh3((Object) this, (byte) 8));
                o2a o2aVar = new o2a(this, context, new TextPaint(1), (byte) 19);
                this.y2 = o2aVar;
                o2aVar.addView(this.z2, g2i.e(-2, 52, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, g2i.e(-1, 52, 48));
                o2a o2aVar2 = this.y2;
                int i10 = this.v0;
                pm.A3(o2aVar2, i10, 0, i10, 0);
                poa poaVar = new poa(context, this.K0);
                this.u2 = poaVar;
                poaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(E0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new tg2(this, (byte) 21));
                xh0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                poa poaVar2 = this.u2;
                int i11 = this.v0;
                pm.A3(poaVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                xg9 xg9Var = new xg9(i, this.K0, context);
                cn0 c3 = en0Var.c(xg9Var, null, false);
                c3.q(u3h.m(this.K0));
                c3.s(pm.M(23.0f));
                c3.r(pm.M(6.0f));
                xg9Var.setBackground(c3);
                u8i.a(xg9Var);
                xg9Var.setOnClickListener(new v05(this, frameLayout3, xg9Var, (byte) 1));
                this.u2.addView(xg9Var, g2i.e(-2, 58, 5));
                j35Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, g2i.t(-2, -2, 1, 0, 9, 0, 4));
            ws7.i(kkVar);
            kkVar.setText(wx3.m(pm.X2(rf6.a0(null, null, 2131749830, str)), kkVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i3 = i7;
        h94 h94Var2 = new h94(i2, false);
        this.b2 = h94Var2;
        h94Var2.O = new rv(this, (byte) 11);
        this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(h94Var2);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        q15 q15Var2 = new q15();
        this.c2 = q15Var2;
        q15Var2.C = false;
        q15Var2.m = false;
        q15Var2.n(350L);
        q15Var2.o(t43Var);
        q15Var2.D = (byte) 40;
        this.m1.setItemAnimator(q15Var2);
        this.m1.setOnItemClickListener(new fb9() { // from class: o15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // fb9
            public final void f(int i82, View view4) {
                etc etcVar;
                d25 d25Var = d25.this;
                jy0 jy0Var = d25Var.c;
                byte b3 = 1;
                aff G = d25Var.S1.G(i82 - 1);
                if (G == null || !G.J(w15.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof y05;
                Context context2 = context;
                int i92 = i;
                yjf yjfVar2 = yjfVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new p15(d25Var, context2, i92, (y05) obj, d25Var.V1, new k15(d25Var, yjfVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof fwc) {
                    fwc fwcVar = (fwc) obj;
                    c0b c0bVar = d25Var.g2;
                    long j2 = j;
                    if (c0bVar != null && d25Var.k2 == d25Var.i2) {
                        ArrayList arrayList = c0bVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i102 >= size) {
                                etcVar = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i102);
                            i102++;
                            etc etcVar2 = (etc) obj2;
                            if (etcVar2.gift.id == fwcVar.id) {
                                etcVar = etcVar2;
                                break;
                            }
                        }
                        if (etcVar == null || mz7.p(etcVar.gift)) {
                            return;
                        }
                        r15 r15Var = new r15(d25Var, d25Var.getContext(), i92, zhf.h(i92).e(), d25Var.K0);
                        r15Var.n2(etcVar, null);
                        r15Var.d2(j2, new sbf((Object) d25Var, (Object) r15Var, j2, (Object) yjfVar2, (byte) 5));
                        return;
                    }
                    if (G.r && fwcVar.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            uh0 uh0Var = new uh0();
                            uh0Var.a = true;
                            uh0Var.e = true;
                            s15 s15Var = new s15(j2, fwcVar.title, fwcVar.id, d25Var.K0, jy0Var.getViewTreeObserver(), new l15());
                            s15Var.f = new mw1(d25Var, yjfVar2, (byte) 25);
                            T.showAsSheet(s15Var, uh0Var);
                            return;
                        }
                        return;
                    }
                    if (fwcVar.auction) {
                        a10.V0(context2, d25Var.K0, i92, j2, fwcVar.id, new k15(d25Var, yjfVar2, b3));
                        return;
                    }
                    if (!fwcVar.sold_out) {
                        if (fwcVar.limited_per_user && fwcVar.per_user_remains <= 0) {
                            new j41(jy0Var, d25Var.K0).R(roe.b(fwcVar), pm.X2(rf6.H(',', "Gift2PerUserLimit", fwcVar.per_user_total))).j();
                            return;
                        }
                        ua7 ua7Var = new ua7((Object) d25Var, (Object) context2, i92, (Object) fwcVar, (Object) yjfVar2, (byte) 16);
                        if (fwcVar.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            bf bfVar = new bf(3, null, d25Var.getContext());
                            bfVar.r(500L);
                            tge tgeVar = new tge();
                            tgeVar.gift_id = fwcVar.id;
                            ConnectionsManager.getInstance(i92).sendRequest(tgeVar, new gv0((Object) d25Var, (Object) bfVar, (Object) ua7Var, (Object) yjfVar2, (byte) 6));
                            return;
                        }
                        if (!fwcVar.require_premium || zhf.h(i92).p()) {
                            ua7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            sq8 sq8Var = new sq8(T2, i92, null, null, fwcVar, d25Var.K0);
                            wf0 wf0Var2 = new wf0(d25Var.getContext());
                            cn cnVar = new cn(pm.M(160.0f), 4, wf0Var2, false);
                            wf0Var2.setImageDrawable(cnVar);
                            wf0Var2.addOnAttachStateChangeListener(new bq1(cnVar, (byte) 1));
                            cnVar.i(roe.b(fwcVar), false);
                            sq8Var.v2 = wf0Var2;
                            sq8Var.show();
                            cnVar.f();
                            return;
                        }
                        return;
                    }
                    wue wueVar = d25Var.K0;
                    if (context2 != null) {
                        sy0 g = dd8.g(1, wueVar, context2, false);
                        LinearLayout j3 = dd8.j(context2, 1);
                        j3.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        wf0 wf0Var3 = new wf0(context2);
                        n2b.m1(wf0Var3.getImageReceiver(), fwcVar, ws7.p2);
                        j3.addView(wf0Var3, g2i.t(ws7.p2, ws7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        of4.x(textView3, ave.d5, wueVar, 1, 20.0f);
                        dd8.o(textView3, 17, null, 2131749835);
                        TextView l2 = dd8.l(j3, textView3, g2i.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        l2.setTextSize(1, 14.0f);
                        l2.setTypeface(pm.o());
                        l2.setGravity(17);
                        qp8.y(l2, ave.k7, wueVar, null, 2131749836);
                        j3.addView(l2, g2i.t(-1, -2, 17, 20, 0, 20, 4));
                        mqe mqeVar = new mqe(context2, wueVar);
                        if (fwcVar.first_sale_date != 0) {
                            mqeVar.h(fwcVar.first_sale_date, rf6.M0(2131749838, null));
                        }
                        if (fwcVar.last_sale_date != 0) {
                            mqeVar.h(fwcVar.last_sale_date, rf6.M0(2131749837, null));
                        }
                        mqeVar.g(rf6.M0(2131749834, null), n2b.j1(false, "⭐️ ".concat(rf6.E(fwcVar.stars, ',')), 0.8f, null), null, null);
                        if (fwcVar.limited) {
                            n2b.K0(mqeVar, i92, fwcVar, wueVar);
                        }
                        j3.addView(mqeVar, g2i.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        k61 k61Var = new k61(wueVar, context2, true);
                        k61Var.i(rf6.M0(2131747363, null), false, true);
                        j3.addView(k61Var, g2i.o(-1, 48));
                        g.Q = j3;
                        sy0[] sy0VarArr = {g};
                        sy0VarArr[0].U0 = false;
                        k61Var.setOnClickListener(new i5(sy0VarArr, (byte) 5));
                        sy0VarArr[0].D();
                        e T3 = LaunchActivity.T();
                        if (!pm.S1() && !pm.w1(T3)) {
                            sy0VarArr[0].U(T3);
                        }
                        sy0VarArr[0].show();
                    }
                }
            }
        });
        X0();
        this.S1.O(false);
        S0();
        if (gl0.a(i).c(j)) {
        }
        ws7.f(i).b(this, ws7.s5);
        ws7.f(i).b(this, ws7.L3);
        ws7.f(i).b(this, ws7.G0);
        ws7.f(i).b(this, ws7.O3);
        ws7.f(i).b(this, i3);
        this.n1.setTitle(E0());
        ws7.i(this.n1.getTitleTextView());
        pm.F2(this.n1);
        this.u1 = false;
        j35 j35Var2 = this.Y0;
        xh0 xh0Var2 = new xh0(j35Var2, new j15(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, g2i.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.v0;
        pm.A3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(xh0Var2.b(view32));
        this.x2 = new View(context);
        trf trfVar3 = new trf(-2, this.K0, context, true);
        this.z2 = trfVar3;
        trfVar3.r = 12;
        int i92 = ave.t6;
        trfVar3.i(i92, ave.A6, i92, ave.c6, ave.X5);
        trf trfVar22 = this.z2;
        en0 en0Var2 = xh0Var2.c;
        cn0 c4 = en0Var2.c(trfVar22, null, false);
        c4.q(u3h.m(this.K0));
        c4.s(pm.M(20.0f));
        c4.r(pm.M(6.0f));
        trfVar22.setBlurredBackground(c4);
        this.z2.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        this.z2.setDelegate(new lh3((Object) this, (byte) 8));
        o2a o2aVar3 = new o2a(this, context, new TextPaint(1), (byte) 19);
        this.y2 = o2aVar3;
        o2aVar3.addView(this.z2, g2i.e(-2, 52, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, g2i.e(-1, 52, 48));
        o2a o2aVar22 = this.y2;
        int i102 = this.v0;
        pm.A3(o2aVar22, i102, 0, i102, 0);
        poa poaVar3 = new poa(context, this.K0);
        this.u2 = poaVar3;
        poaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(E0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new tg2(this, (byte) 21));
        xh0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        poa poaVar22 = this.u2;
        int i112 = this.v0;
        pm.A3(poaVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        xg9 xg9Var2 = new xg9(i, this.K0, context);
        cn0 c32 = en0Var2.c(xg9Var2, null, false);
        c32.q(u3h.m(this.K0));
        c32.s(pm.M(23.0f));
        c32.r(pm.M(6.0f));
        xg9Var2.setBackground(c32);
        u8i.a(xg9Var2);
        xg9Var2.setOnClickListener(new v05(this, frameLayout32, xg9Var2, (byte) 1));
        this.u2.addView(xg9Var2, g2i.e(-2, 58, 5));
        j35Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.R1, 0, true, new tw4((Object) this, (byte) 3), this.K0);
        this.S1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return this.W1 ? rf6.M0(2131749805, null) : wx3.m(rf6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // sz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        poa poaVar = this.u2;
        if (poaVar == null) {
            return;
        }
        int i2 = pm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        poaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / pm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        rb9 rb9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != rb9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == rb9Var) {
                f = rb9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = pm.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                o2a o2aVar = this.y2;
                if (z) {
                    o2aVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == rb9Var) {
                        rb9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = rb9Var.getY() + view4.getY() + pm.M(6.0f);
                    }
                    float h = xh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = rb9Var.getChildCount() > 0 ? rb9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    o2aVar.setTranslationY(max2 - pm.M(6.0f));
                    o2aVar.setVisibility(0);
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
        o2a o2aVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // sz0
    public final void S0() {
        super.S0();
        poa poaVar = this.u2;
        if (poaVar != null) {
            poaVar.setTitle(E0());
        }
    }

    public final void U0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        boolean z2;
        long j;
        c0b c0bVar;
        fwc fwcVar;
        ivb ivbVar;
        ivb ivbVar2;
        trf trfVar;
        ivb ivbVar3;
        c0b c0bVar2;
        c0b c0bVar3;
        ivb ivbVar4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((ivbVar4 = this.U1) != null && ivbVar4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(aff.k(this.Y1));
            this.t2 = true;
            arrayList.add(aff.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                aff q = aff.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                aff q2 = aff.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                aff q3 = aff.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = w15.b;
                    aff M = aff.M(w15.class);
                    M.v = 1;
                    M.H = (y05) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        l0b v = l0b.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new rm1(this, b)).collect(Collectors.toCollection(new sm1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new rf(b2)).collect(Collectors.toCollection(new sm1((byte) 0)));
        }
        if (this.V1 != zhf.h(this.R1).e() && (c0bVar3 = this.g2) != null) {
            ArrayList arrayList5 = c0bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                fwc fwcVar2 = ((etc) obj2).gift;
                if ((fwcVar2 instanceof nxc) && !mz7.p(fwcVar2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (gg7.w1(this.R1).r4.P2.f || (arrayList4.isEmpty() && ((ivbVar3 = this.U1) == null || ivbVar3.disallow_unique_stargifts || (c0bVar2 = this.g2) == null || c0bVar2.l.isEmpty()))) {
            ivb ivbVar5 = this.U1;
            if (ivbVar5 == null || ivbVar5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(aff.F(pm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(aff.F(pm.M(16.0f)));
        } else {
            arrayList.add(aff.k(this.Y1));
        }
        arrayList.add(aff.k(this.a2));
        TreeSet treeSet = new TreeSet();
        ivb ivbVar6 = this.U1;
        if (ivbVar6 == null || !ivbVar6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((fwc) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.i2 = -1;
        this.h2 = -1;
        if (!arrayList4.isEmpty()) {
            this.h2 = arrayList6.size();
            arrayList6.add(rf6.M0(2131749816, null));
        }
        ivb ivbVar7 = this.U1;
        if ((ivbVar7 == null || !ivbVar7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(rf6.M0(2131749812, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(rf6.M0(2131749815, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(aff.n(this.x2, 52));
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
                    trfVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    trfVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                trfVar.b();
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
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(t43Var).start();
        }
        if (this.g2 != null && this.k2 == this.i2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.g2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                etc etcVar = (etc) obj3;
                fwc fwcVar3 = etcVar.gift;
                if ((fwcVar3 instanceof nxc) && !mz7.p(fwcVar3)) {
                    arrayList4.add(etcVar.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            fwc fwcVar4 = (fwc) arrayList4.get(i9);
            int i10 = this.k2;
            if (i10 == this.h2 || i10 == this.i2 || (i10 == this.j2 && (fwcVar4.availability_resale > j || fwcVar4.require_premium || fwcVar4.locked_until_date != 0))) {
                if (fwcVar4.sold_out || fwcVar4.availability_resale <= j || i10 == this.j2) {
                    fwcVar = fwcVar4;
                } else {
                    aff i11 = w15.i(i10, fwcVar4, i10 == this.i2, fwcVar4.limited && (ivbVar2 = this.U1) != null && ivbVar2.disallow_limited_stargifts, false, false, false);
                    fwcVar = fwcVar4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(w15.i(i12, fwcVar, i12 == this.i2, fwcVar.limited && (ivbVar = this.U1) != null && ivbVar.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (c0bVar = this.g2) != null && !c0bVar.j) {
            c0bVar.a();
            aff q4 = aff.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            aff q5 = aff.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            aff q6 = aff.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            aff q7 = aff.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            aff q8 = aff.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            aff q9 = aff.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(aff.F(pm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? rb9Var.getHeight() : f;
            }
            View childAt = rb9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return rb9Var.getY() + childAt.getY();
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
        qpc qpcVar;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                qpc qpcVar2 = (qpc) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(qpcVar2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            qpcVar = null;
                            break;
                        }
                        qpcVar = (qpc) it.next();
                        if (qpcVar != qpcVar2 && "XTR".equalsIgnoreCase(qpcVar.currency) && qpcVar.months == qpcVar2.months) {
                            break;
                        }
                    }
                    y05 y05Var = new y05(qpcVar2, qpcVar);
                    arrayList.add(y05Var);
                    if (n21.b()) {
                        if (y05Var.f() > j) {
                            j = y05Var.f();
                        }
                    } else if (y05Var.h() != null && wj0.h().j()) {
                        k5 k5Var = new k5();
                        k5Var.b = "inapp";
                        k5Var.a = y05Var.h();
                        arrayList2.add(k5Var.a());
                    }
                }
            }
            if (n21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y05) obj).f = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                wj0.h().o(arrayList2, new j15(this));
            }
        }
        if (arrayList.isEmpty()) {
            fp0.l(this.R1, null, new ol3(this, (byte) 12));
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if (i == ws7.s5) {
            X0();
            return;
        }
        if (i == ws7.L3) {
            kgf kgfVar2 = this.S1;
            if (kgfVar2 != null) {
                kgfVar2.O(true);
                return;
            }
            return;
        }
        if (i != ws7.G0) {
            if (i != ws7.O3) {
                if (i == ws7.M3 && objArr[1] == this.g2 && (kgfVar = this.S1) != null) {
                    kgfVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            fwc fwcVar = (fwc) objArr[0];
            new j41(this.c, this.K0).s(fwcVar.sticker, rf6.M0(2131749833, null), pm.X2(rf6.H(',', "Gift2SoldOutCount", fwcVar.availability_total))).j();
            kgf kgfVar3 = this.S1;
            if (kgfVar3 != null) {
                kgfVar3.O(true);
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
            t8d c2 = gg7.w1(i3).c2(j);
            ivb ivbVar = (j == zhf.h(i3).e() || c2 == null) ? null : c2.disallowed_stargifts;
            this.U1 = ivbVar;
            if (ivbVar != null && ivbVar.disallow_premium_gifts && ivbVar.disallow_unique_stargifts && ivbVar.disallow_limited_stargifts && ivbVar.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    c50.w(rf6.a0(null, null, 2131743155, nth.s(j)), j41.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            kgf kgfVar4 = this.S1;
            if (kgfVar4 != null) {
                kgfVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            kgf kgfVar5 = this.S1;
            if (kgfVar5 != null) {
                kgfVar5.O(true);
            }
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        ws7.f(i).n(this, ws7.s5);
        ws7.f(i).n(this, ws7.L3);
        ws7.f(i).n(this, ws7.G0);
        ws7.f(i).n(this, ws7.O3);
        ws7.f(i).n(this, ws7.M3);
    }

    @Override // sy0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (gg7.w1(i).B2()) {
            rzg.b(i);
            return;
        }
        ivb ivbVar = this.U1;
        if (ivbVar == null || !ivbVar.disallow_premium_gifts || !ivbVar.disallow_unique_stargifts || !ivbVar.disallow_limited_stargifts || !ivbVar.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            c50.w(rf6.a0(null, null, 2131743155, nth.s(this.V1)), j41.b0(T), R.raw.error, 36);
        }
    }

    public d25(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
