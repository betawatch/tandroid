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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q15 extends mz0 implements nt7 {
    public boolean A2;
    public final int O1;
    public ahc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final r94 Y1;
    public final c15 Z1;
    public final a31 a2;
    public final a31 b2;
    public final ArrayList c2;
    public final f4b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public y5b l2;
    public final ya6 m2;
    public final TextView n2;
    public final TextView o2;
    public boolean p2;
    public final nsa q2;
    public final dn0 r2;
    public final View s2;
    public final View t2;
    public final fu u2;
    public final lqc v2;
    public final ArrayList w2;
    public boolean x2;
    public int y2;
    public w25 z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q15(final Context context, final int i, final long j, List list, final fkc fkcVar) {
        super(context, null, false, false, null);
        j63 j63Var;
        String str;
        byte b;
        int i2;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        u05 u05Var = new u05(this);
        j63 j63Var2 = j63.h;
        this.r2 = new dn0(0, u05Var, j63Var2, 320L, false);
        this.w2 = new ArrayList();
        this.y2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = nic.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i3 = lvb.b6;
        p0(i3);
        H(i3);
        this.d2 = o4b.v(i, false).D(nic.h(i).e(), true);
        o4b.v(i, false).U();
        bf0 bf0Var = new bf0(context);
        bf0Var.setImportantForAccessibility(2);
        pc0 pc0Var = new pc0((hvb) null);
        if (j > 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
            String l = bjc.l(X1);
            this.U1 = l;
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            TLRPC.UserFull Y1 = kh7.s1(i).Y1(j);
            this.R1 = (j == nic.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                kh7.s1(i).f3(X1, 0, true, null);
            }
            j63Var = j63Var2;
            str = l;
        } else {
            j63Var = j63Var2;
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.U1 = str;
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
        }
        this.q1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.V1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        y5b y5bVar = new y5b(context, 70, 0);
        this.l2 = y5bVar;
        b6Var.addView(y5bVar, j0f.c(-1.0f, -1));
        bf0Var.setRoundRadius(pl.M(42.0f));
        b6Var.addView(bf0Var, j0f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        x6f.a(bf0Var);
        bf0Var.setOnClickListener(new lz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, j0f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.n2 = textView;
        zt2.s(textView, 1, 20.0f);
        int i4 = lvb.j5;
        jwb.X(textView, i4, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, j0f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ok5.a(textView.getText(), textView.getPaint()));
        ya6 ya6Var = new ya6(context, this.H0);
        int i5 = lvb.Xc;
        jwb.G(ya6Var, i5, this.H0);
        ya6Var.setTextSize(1, 14.0f);
        jwb.X(ya6Var, i4, this.H0);
        ya6Var.setGravity(17);
        ya6Var.setLineSpacing(pl.M(2.33f), 1.0f);
        linearLayout.addView(ya6Var, j0f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(ag6.M0(2131750025, null));
        ya6Var.setText(TextUtils.concat(pl.U2(ag6.a0(null, null, 2131750024, str)), " ", pl.F2(pl.k2(ag6.M0(2131750023, null), new ho3((byte) 9)), true)));
        ya6Var.setMaxWidth(ok5.a(ya6Var.getText(), ya6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.o2 = textView2;
        zt2.s(textView2, 1, 20.0f);
        jwb.X(textView2, i4, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, j0f.t(-1, -2, 1, 4, 0, 4, 0));
        a31 a31Var = new a31(context, this.H0, (byte) 3);
        this.a2 = a31Var;
        jwb.G(a31Var, i5, this.H0);
        a31Var.setTextSize(1, 14.0f);
        jwb.X(a31Var, i4, this.H0);
        a31Var.setGravity(17);
        j63 j63Var3 = j63Var;
        a31 a31Var2 = new a31(context, this.H0, (byte) 4);
        this.b2 = a31Var2;
        jwb.G(a31Var2, i5, this.H0);
        a31Var2.setTextSize(1, 14.0f);
        jwb.X(a31Var2, i4, this.H0);
        a31Var2.setGravity(17);
        a31Var2.setAlpha(0.0f);
        a31Var2.setScaleX(0.85f);
        a31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(a31Var, j0f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(a31Var2, j0f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(ag6.M0(j < 0 ? 2131749903 : z ? 2131749894 : 2131749904, null));
        int i6 = rt7.J3;
        if (z) {
            linearLayout2.addView(frameLayout2, j0f.t(-2, -2, 1, 0, 9, 0, 4));
            ya6 ya6Var2 = new ya6(context, this.H0);
            jwb.G(ya6Var2, i5, this.H0);
            ya6Var2.setTextSize(1, 14.0f);
            jwb.X(ya6Var2, i4, this.H0);
            ya6Var2.setGravity(17);
            linearLayout2.addView(ya6Var2, j0f.t(-2, -2, 1, 26, 4, 26, 6));
            a31Var.setText(ag6.M0(2131749893, null));
            ya6Var2.setText(ag6.M0(2131749892, null));
            this.m2 = ya6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, j0f.t(-1, -2, 1, 0, 9, 0, 6));
                f4b D = o4b.v(i, false).D(j, true);
                b = 9;
                me7 me7Var = new me7((Object) this, (Object) D, j, (Object) fkcVar, (Object) context, (byte) 7);
                me7Var.run();
                a31Var.addOnAttachStateChangeListener(new fd(me7Var, b));
                i2 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                rt7.f(i).h(a31Var, i6, new ty1((Object) D, (Object) me7Var, (byte) 24));
                r94 r94Var = new r94(i2, false);
                this.Y1 = r94Var;
                r94Var.O = new as1(this, (byte) 7);
                this.j1.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(r94Var);
                this.j1.setSelectorType(b);
                this.j1.setSelectorDrawableColor(0);
                c15 c15Var = new c15();
                this.Z1 = c15Var;
                c15Var.C = false;
                c15Var.m = false;
                c15Var.n(350L);
                c15Var.o(j63Var3);
                c15Var.D = (byte) 40;
                this.j1.setItemAnimator(c15Var);
                this.j1.setOnItemClickListener(new hd9() { // from class: a15
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // hd9
                    public final void c(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        q15 q15Var = q15.this;
                        cy0 cy0Var = q15Var.c;
                        byte b2 = 1;
                        rfc G = q15Var.P1.G(i7 - 1);
                        if (G == null || !G.I(j15.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z2 = obj instanceof h05;
                        Context context2 = context;
                        int i8 = i;
                        fkc fkcVar2 = fkcVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z2) {
                            new d15(q15Var, context2, i8, (h05) obj, q15Var.S1, new w05(q15Var, fkcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            f4b f4bVar = q15Var.d2;
                            long j2 = j;
                            if (f4bVar != null && q15Var.h2 == q15Var.f2) {
                                ArrayList arrayList = f4bVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i9 >= size) {
                                        savedStarGift = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i9);
                                    i9++;
                                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                                    if (savedStarGift2.gift.id == starGift.id) {
                                        savedStarGift = savedStarGift2;
                                        break;
                                    }
                                }
                                if (savedStarGift == null || pz7.o(savedStarGift.gift)) {
                                    return;
                                }
                                e15 e15Var = new e15(q15Var, q15Var.getContext(), i8, nic.h(i8).e(), q15Var.H0);
                                e15Var.i2(savedStarGift, null);
                                e15Var.X1(j2, new dcc((Object) q15Var, (Object) e15Var, j2, (Object) fkcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    zg0 zg0Var = new zg0();
                                    zg0Var.a = true;
                                    zg0Var.e = true;
                                    f15 f15Var = new f15(j2, starGift.title, starGift.id, q15Var.H0, cy0Var.getViewTreeObserver(), new x05());
                                    f15Var.f = new ty1((Object) q15Var, (Object) fkcVar2, (byte) 23);
                                    S.showAsSheet(f15Var, zg0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                e00.U0(context2, q15Var.H0, i8, j2, starGift.id, new w05(q15Var, fkcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new c41(cy0Var, q15Var.H0).R(starGift.getDocument(), pl.U2(ag6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                zb7 zb7Var = new zb7((Object) q15Var, (Object) context2, i8, (Object) starGift, (Object) fkcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    qd qdVar = new qd(3, null, q15Var.getContext());
                                    qdVar.q(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(checkcansendgift, new zu0((Object) q15Var, (Object) qdVar, (Object) zb7Var, (Object) fkcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || nic.h(i8).p()) {
                                    zb7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    zr8 zr8Var = new zr8(S2, i8, null, null, starGift, q15Var.H0);
                                    bf0 bf0Var2 = new bf0(q15Var.getContext());
                                    cm cmVar = new cm(pl.M(160.0f), 4, bf0Var2, false);
                                    bf0Var2.setImageDrawable(cmVar);
                                    bf0Var2.addOnAttachStateChangeListener(new gq1(cmVar, (byte) 1));
                                    cmVar.i(starGift.getDocument(), false);
                                    zr8Var.s2 = bf0Var2;
                                    zr8Var.show();
                                    cmVar.f();
                                    return;
                                }
                                return;
                            }
                            hvb hvbVar = q15Var.H0;
                            if (context2 != null) {
                                ly0 h = io9.h(1, hvbVar, context2, false);
                                LinearLayout i10 = io9.i(context2, 1);
                                i10.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
                                i10.setClipChildren(false);
                                i10.setClipToPadding(false);
                                bf0 bf0Var3 = new bf0(context2);
                                t6b.f1(bf0Var3.getImageReceiver(), starGift, rt7.p2);
                                i10.addView(bf0Var3, j0f.t(rt7.p2, rt7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                tg4.x(textView3, lvb.j5, hvbVar, 1, 20.0f);
                                io9.p(textView3, 17, null, 2131749907);
                                TextView m = xq8.m(i10, textView3, j0f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(pl.o());
                                m.setGravity(17);
                                xq8.x(m, lvb.q7, hvbVar, null, 2131749908);
                                i10.addView(m, j0f.t(-1, -2, 17, 20, 0, 20, 4));
                                rqb rqbVar = new rqb(context2, hvbVar);
                                if (starGift.first_sale_date != 0) {
                                    rqbVar.h(starGift.first_sale_date, ag6.M0(2131749910, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    rqbVar.h(starGift.last_sale_date, ag6.M0(2131749909, null));
                                }
                                rqbVar.g(ag6.M0(2131749906, null), t6b.b1(false, "⭐️ ".concat(ag6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    t6b.C0(rqbVar, i8, starGift, hvbVar);
                                }
                                i10.addView(rqbVar, j0f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                b61 b61Var = new b61(hvbVar, context2, true);
                                b61Var.i(ag6.M0(2131747505, null), false, true);
                                i10.addView(b61Var, j0f.o(-1, 48));
                                h.N = i10;
                                ly0[] ly0VarArr = {h};
                                ly0VarArr[0].R0 = false;
                                b61Var.setOnClickListener(new g5(ly0VarArr, (byte) 6));
                                ly0VarArr[0].F();
                                e S3 = LaunchActivity.S();
                                if (!pl.Q1() && !pl.u1(S3)) {
                                    ly0VarArr[0].U(S3);
                                }
                                ly0VarArr[0].show();
                            }
                        }
                    }
                });
                W0();
                this.P1.O(false);
                R0();
                if (ok0.a(i).c(j)) {
                    V0(true);
                }
                rt7.f(i).b(this, rt7.o5);
                rt7.f(i).b(this, rt7.I3);
                rt7.f(i).b(this, rt7.G0);
                rt7.f(i).b(this, rt7.L3);
                rt7.f(i).b(this, i6);
                this.k1.setTitle(E0());
                rt7.i(this.k1.getTitleTextView());
                pl.D2(this.k1);
                this.r1 = false;
                n25 n25Var = this.V0;
                dh0 dh0Var = new dh0(n25Var, new u05(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.s2 = view;
                frameLayout3.addView(view, j0f.e(-1, 0, 48));
                View view2 = this.s2;
                int i7 = this.s0;
                pl.x3(view2, i7, 0, i7, 0);
                View view3 = this.s2;
                view3.setBackground(dh0Var.b(view3));
                this.t2 = new View(context);
                lqc lqcVar = new lqc(-2, this.H0, context, true);
                this.v2 = lqcVar;
                lqcVar.r = 12;
                int i8 = lvb.z6;
                lqcVar.h(i8, lvb.G6, i8, lvb.i6, lvb.d6);
                lqc lqcVar2 = this.v2;
                jm0 jm0Var = dh0Var.c;
                hm0 c = jm0Var.c(lqcVar2, null, false);
                c.q(x1e.l(this.H0));
                c.s(pl.M(20.0f));
                lqcVar2.setBlurredBackground(c);
                this.v2.setDelegate(new qj4((Object) this, (byte) 4));
                fu fuVar = new fu(this, context, new TextPaint(1), (byte) 16);
                this.u2 = fuVar;
                fuVar.addView(this.v2, j0f.e(-2, 40, 51));
                this.u2.setVisibility(8);
                frameLayout3.addView(this.u2, j0f.e(-1, 40, 48));
                fu fuVar2 = this.u2;
                int i9 = this.s0;
                pl.x3(fuVar2, i9, 0, i9, 0);
                nsa nsaVar = new nsa(context, this.H0);
                this.q2 = nsaVar;
                nsaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.q2.setTitle(E0());
                this.q2.setTitlesAlpha(0.0f);
                this.q2.setActionBarMenuOnItemClick(new fp2(this, (byte) 20));
                dh0Var.j(frameLayout3, this.j1, this.q2, this.H0);
                nsa nsaVar2 = this.q2;
                int i10 = this.s0;
                pl.x3(nsaVar2, i10, 0, i10, 0);
                this.q2.setBackground(null);
                hj9 hj9Var = new hj9(i, this.H0, context);
                hm0 c2 = jm0Var.c(hj9Var, null, false);
                c2.q(x1e.l(this.H0));
                c2.s(pl.M(23.0f));
                c2.r(pl.M(6.0f));
                hj9Var.setBackground(c2);
                x6f.a(hj9Var);
                hj9Var.setOnClickListener(new d05(this, frameLayout3, hj9Var, (byte) 1));
                hj9Var.setOnWidthChanged(new v05(this, (byte) 0));
                this.q2.addView(hj9Var, j0f.e(-2, 58, 5));
                n25Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, j0f.t(-2, -2, 1, 0, 9, 0, 4));
            rt7.i(a31Var);
            a31Var.setText(ux3.m(pl.U2(ag6.a0(null, null, 2131749902, str)), a31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = 3;
        b = 9;
        r94 r94Var2 = new r94(i2, false);
        this.Y1 = r94Var2;
        r94Var2.O = new as1(this, (byte) 7);
        this.j1.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(r94Var2);
        this.j1.setSelectorType(b);
        this.j1.setSelectorDrawableColor(0);
        c15 c15Var2 = new c15();
        this.Z1 = c15Var2;
        c15Var2.C = false;
        c15Var2.m = false;
        c15Var2.n(350L);
        c15Var2.o(j63Var3);
        c15Var2.D = (byte) 40;
        this.j1.setItemAnimator(c15Var2);
        this.j1.setOnItemClickListener(new hd9() { // from class: a15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // hd9
            public final void c(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                q15 q15Var = q15.this;
                cy0 cy0Var = q15Var.c;
                byte b2 = 1;
                rfc G = q15Var.P1.G(i72 - 1);
                if (G == null || !G.I(j15.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z2 = obj instanceof h05;
                Context context2 = context;
                int i82 = i;
                fkc fkcVar2 = fkcVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z2) {
                    new d15(q15Var, context2, i82, (h05) obj, q15Var.S1, new w05(q15Var, fkcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    f4b f4bVar = q15Var.d2;
                    long j2 = j;
                    if (f4bVar != null && q15Var.h2 == q15Var.f2) {
                        ArrayList arrayList = f4bVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i92 >= size) {
                                savedStarGift = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i92);
                            i92++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift2.gift.id == starGift.id) {
                                savedStarGift = savedStarGift2;
                                break;
                            }
                        }
                        if (savedStarGift == null || pz7.o(savedStarGift.gift)) {
                            return;
                        }
                        e15 e15Var = new e15(q15Var, q15Var.getContext(), i82, nic.h(i82).e(), q15Var.H0);
                        e15Var.i2(savedStarGift, null);
                        e15Var.X1(j2, new dcc((Object) q15Var, (Object) e15Var, j2, (Object) fkcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            zg0 zg0Var = new zg0();
                            zg0Var.a = true;
                            zg0Var.e = true;
                            f15 f15Var = new f15(j2, starGift.title, starGift.id, q15Var.H0, cy0Var.getViewTreeObserver(), new x05());
                            f15Var.f = new ty1((Object) q15Var, (Object) fkcVar2, (byte) 23);
                            S.showAsSheet(f15Var, zg0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        e00.U0(context2, q15Var.H0, i82, j2, starGift.id, new w05(q15Var, fkcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new c41(cy0Var, q15Var.H0).R(starGift.getDocument(), pl.U2(ag6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        zb7 zb7Var = new zb7((Object) q15Var, (Object) context2, i82, (Object) starGift, (Object) fkcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            qd qdVar = new qd(3, null, q15Var.getContext());
                            qdVar.q(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(checkcansendgift, new zu0((Object) q15Var, (Object) qdVar, (Object) zb7Var, (Object) fkcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || nic.h(i82).p()) {
                            zb7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            zr8 zr8Var = new zr8(S2, i82, null, null, starGift, q15Var.H0);
                            bf0 bf0Var2 = new bf0(q15Var.getContext());
                            cm cmVar = new cm(pl.M(160.0f), 4, bf0Var2, false);
                            bf0Var2.setImageDrawable(cmVar);
                            bf0Var2.addOnAttachStateChangeListener(new gq1(cmVar, (byte) 1));
                            cmVar.i(starGift.getDocument(), false);
                            zr8Var.s2 = bf0Var2;
                            zr8Var.show();
                            cmVar.f();
                            return;
                        }
                        return;
                    }
                    hvb hvbVar = q15Var.H0;
                    if (context2 != null) {
                        ly0 h = io9.h(1, hvbVar, context2, false);
                        LinearLayout i102 = io9.i(context2, 1);
                        i102.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
                        i102.setClipChildren(false);
                        i102.setClipToPadding(false);
                        bf0 bf0Var3 = new bf0(context2);
                        t6b.f1(bf0Var3.getImageReceiver(), starGift, rt7.p2);
                        i102.addView(bf0Var3, j0f.t(rt7.p2, rt7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        tg4.x(textView3, lvb.j5, hvbVar, 1, 20.0f);
                        io9.p(textView3, 17, null, 2131749907);
                        TextView m = xq8.m(i102, textView3, j0f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(pl.o());
                        m.setGravity(17);
                        xq8.x(m, lvb.q7, hvbVar, null, 2131749908);
                        i102.addView(m, j0f.t(-1, -2, 17, 20, 0, 20, 4));
                        rqb rqbVar = new rqb(context2, hvbVar);
                        if (starGift.first_sale_date != 0) {
                            rqbVar.h(starGift.first_sale_date, ag6.M0(2131749910, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            rqbVar.h(starGift.last_sale_date, ag6.M0(2131749909, null));
                        }
                        rqbVar.g(ag6.M0(2131749906, null), t6b.b1(false, "⭐️ ".concat(ag6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            t6b.C0(rqbVar, i82, starGift, hvbVar);
                        }
                        i102.addView(rqbVar, j0f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        b61 b61Var = new b61(hvbVar, context2, true);
                        b61Var.i(ag6.M0(2131747505, null), false, true);
                        i102.addView(b61Var, j0f.o(-1, 48));
                        h.N = i102;
                        ly0[] ly0VarArr = {h};
                        ly0VarArr[0].R0 = false;
                        b61Var.setOnClickListener(new g5(ly0VarArr, (byte) 6));
                        ly0VarArr[0].F();
                        e S3 = LaunchActivity.S();
                        if (!pl.Q1() && !pl.u1(S3)) {
                            ly0VarArr[0].U(S3);
                        }
                        ly0VarArr[0].show();
                    }
                }
            }
        });
        W0();
        this.P1.O(false);
        R0();
        if (ok0.a(i).c(j)) {
        }
        rt7.f(i).b(this, rt7.o5);
        rt7.f(i).b(this, rt7.I3);
        rt7.f(i).b(this, rt7.G0);
        rt7.f(i).b(this, rt7.L3);
        rt7.f(i).b(this, i6);
        this.k1.setTitle(E0());
        rt7.i(this.k1.getTitleTextView());
        pl.D2(this.k1);
        this.r1 = false;
        n25 n25Var2 = this.V0;
        dh0 dh0Var2 = new dh0(n25Var2, new u05(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.s2 = view4;
        frameLayout32.addView(view4, j0f.e(-1, 0, 48));
        View view22 = this.s2;
        int i72 = this.s0;
        pl.x3(view22, i72, 0, i72, 0);
        View view32 = this.s2;
        view32.setBackground(dh0Var2.b(view32));
        this.t2 = new View(context);
        lqc lqcVar3 = new lqc(-2, this.H0, context, true);
        this.v2 = lqcVar3;
        lqcVar3.r = 12;
        int i82 = lvb.z6;
        lqcVar3.h(i82, lvb.G6, i82, lvb.i6, lvb.d6);
        lqc lqcVar22 = this.v2;
        jm0 jm0Var2 = dh0Var2.c;
        hm0 c3 = jm0Var2.c(lqcVar22, null, false);
        c3.q(x1e.l(this.H0));
        c3.s(pl.M(20.0f));
        lqcVar22.setBlurredBackground(c3);
        this.v2.setDelegate(new qj4((Object) this, (byte) 4));
        fu fuVar3 = new fu(this, context, new TextPaint(1), (byte) 16);
        this.u2 = fuVar3;
        fuVar3.addView(this.v2, j0f.e(-2, 40, 51));
        this.u2.setVisibility(8);
        frameLayout32.addView(this.u2, j0f.e(-1, 40, 48));
        fu fuVar22 = this.u2;
        int i92 = this.s0;
        pl.x3(fuVar22, i92, 0, i92, 0);
        nsa nsaVar3 = new nsa(context, this.H0);
        this.q2 = nsaVar3;
        nsaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.q2.setTitle(E0());
        this.q2.setTitlesAlpha(0.0f);
        this.q2.setActionBarMenuOnItemClick(new fp2(this, (byte) 20));
        dh0Var2.j(frameLayout32, this.j1, this.q2, this.H0);
        nsa nsaVar22 = this.q2;
        int i102 = this.s0;
        pl.x3(nsaVar22, i102, 0, i102, 0);
        this.q2.setBackground(null);
        hj9 hj9Var2 = new hj9(i, this.H0, context);
        hm0 c22 = jm0Var2.c(hj9Var2, null, false);
        c22.q(x1e.l(this.H0));
        c22.s(pl.M(23.0f));
        c22.r(pl.M(6.0f));
        hj9Var2.setBackground(c22);
        x6f.a(hj9Var2);
        hj9Var2.setOnClickListener(new d05(this, frameLayout32, hj9Var2, (byte) 1));
        hj9Var2.setOnWidthChanged(new v05(this, (byte) 0));
        this.q2.addView(hj9Var2, j0f.e(-2, 58, 5));
        n25Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.O1, 0, true, new ix4((Object) this, (byte) 3), this.H0);
        this.P1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return this.T1 ? ag6.M0(2131749877, null) : ux3.m(ag6.a0(null, null, 2131749786, this.U1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // mz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        nsa nsaVar = this.q2;
        if (nsaVar == null) {
            return;
        }
        int i2 = pl.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        nsaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / pl.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.p2 ? this.n2 : this.o2;
        float f4 = Float.NaN;
        td9 td9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != td9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == td9Var) {
                f = td9Var.getY() + height;
                this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = pl.M(6.0f) + currentActionBarHeight + i2;
                z = this.x2;
                fu fuVar = this.u2;
                if (z) {
                    fuVar.setVisibility(8);
                } else {
                    View view3 = this.t2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == td9Var) {
                        td9Var.getClass();
                        this.y2 = RecyclerView.S(view4);
                        f4 = td9Var.getY() + view4.getY() + pl.M(6.0f);
                    }
                    float h = dh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = td9Var.getChildCount() > 0 ? td9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.y2 < 0 || RecyclerView.S(childAt) <= this.y2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    fuVar.setTranslationY(max2);
                    fuVar.setVisibility(0);
                    M = Math.max(M, Math.round(((pl.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
                }
                view = this.s2;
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
        this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
        M = pl.M(6.0f) + currentActionBarHeight + i2;
        z = this.x2;
        fu fuVar2 = this.u2;
        if (z) {
        }
        view = this.s2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // mz0
    public final void R0() {
        super.R0();
        nsa nsaVar = this.q2;
        if (nsaVar != null) {
            nsaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, ahc ahcVar) {
        boolean z;
        boolean z2;
        long j;
        f4b f4bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        lqc lqcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        f4b f4bVar2;
        f4b f4bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.x2 = false;
        this.p2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(rfc.k(this.V1));
            this.p2 = true;
            arrayList.add(rfc.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                rfc q = rfc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                rfc q2 = rfc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                rfc q3 = rfc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = j15.b;
                    rfc L = rfc.L(j15.class);
                    L.v = 1;
                    L.H = (h05) obj;
                    arrayList.add(L);
                }
            }
            z = true;
        }
        o4b v = o4b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new zm1(this, b)).collect(Collectors.toCollection(new an1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new mh(b2)).collect(Collectors.toCollection(new an1((byte) 0)));
        }
        if (this.S1 != nic.h(this.O1).e() && (f4bVar3 = this.d2) != null) {
            ArrayList arrayList5 = f4bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !pz7.o(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (kh7.s1(this.O1).n4.I2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (f4bVar2 = this.d2) == null || f4bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(rfc.E(pl.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(rfc.E(pl.M(16.0f)));
        } else {
            arrayList.add(rfc.k(this.V1));
        }
        arrayList.add(rfc.k(this.X1));
        TreeSet treeSet = new TreeSet();
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.R1;
        if (disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.f2 = -1;
        this.e2 = -1;
        if (!arrayList4.isEmpty()) {
            this.e2 = arrayList6.size();
            arrayList6.add(ag6.M0(2131749888, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(ag6.M0(2131749884, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(ag6.M0(2131749887, null));
        if (this.j2 && !this.k2) {
            this.k2 = true;
            this.h2 = this.g2;
        }
        arrayList.add(rfc.n(this.t2, 52));
        this.x2 = true;
        ArrayList arrayList7 = this.w2;
        if (this.v2 != null) {
            if (!arrayList7.equals(arrayList6)) {
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                this.v2.c();
                int i5 = 0;
                while (true) {
                    int size3 = arrayList6.size();
                    lqcVar = this.v2;
                    if (i5 >= size3) {
                        break;
                    }
                    lqcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                lqcVar.y.f();
                this.u2.requestLayout();
            }
            int currentTabId = this.v2.getCurrentTabId();
            int i6 = this.h2;
            if (currentTabId != i6) {
                this.v2.g(1.0f, i6);
            }
        }
        boolean z3 = this.h2 == this.g2 && !this.T1 && this.S1 >= 0;
        if (z3 == this.A2) {
            j = 0;
        } else {
            this.A2 = z3;
            j = 0;
            ViewPropertyAnimator duration = this.a2.animate().alpha(!z3 ? 1.0f : 0.0f).scaleX(!z3 ? 1.0f : 0.85f).scaleY(!z3 ? 1.0f : 0.85f).setDuration(380L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(j63Var).start();
        }
        if (this.d2 != null && this.h2 == this.f2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.d2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !pz7.o(starGift3)) {
                    arrayList4.add(savedStarGift.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList4.get(i9);
            int i10 = this.h2;
            if (i10 == this.e2 || i10 == this.f2 || (i10 == this.g2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                if (starGift4.sold_out || starGift4.availability_resale <= j || i10 == this.g2) {
                    starGift = starGift4;
                } else {
                    rfc i11 = j15.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(j15.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (f4bVar = this.d2) != null && !f4bVar.j) {
            f4bVar.a();
            rfc q4 = rfc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            rfc q5 = rfc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            rfc q6 = rfc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            rfc q7 = rfc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            rfc q8 = rfc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            rfc q9 = rfc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(rfc.E(pl.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            td9 td9Var = this.j1;
            if (i >= td9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? td9Var.getHeight() : f;
            }
            View childAt = td9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return td9Var.getY() + childAt.getY();
            }
            if (S > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void V0(boolean z) {
        this.i2 = z;
        this.P1.O(false);
    }

    public final void W0() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.c2;
        arrayList.clear();
        byte b = 1;
        if (arrayList.isEmpty() && (list = this.Q1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.Q1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.Q1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.Q1.iterator();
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
                    h05 h05Var = new h05(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(h05Var);
                    if (e21.b()) {
                        if (h05Var.f() > j) {
                            j = h05Var.f();
                        }
                    } else if (h05Var.h() != null && bj0.h().j()) {
                        j5 j5Var = new j5();
                        j5Var.b = "inapp";
                        j5Var.a = h05Var.h();
                        arrayList2.add(j5Var.a());
                    }
                }
            }
            if (e21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((h05) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                bj0.h().o(arrayList2, new u05(this));
            }
        }
        if (arrayList.isEmpty()) {
            mo0.l(this.O1, null, new v05(this, b));
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ahc ahcVar;
        if (i == rt7.o5) {
            W0();
            return;
        }
        if (i == rt7.I3) {
            ahc ahcVar2 = this.P1;
            if (ahcVar2 != null) {
                ahcVar2.O(true);
                return;
            }
            return;
        }
        if (i != rt7.G0) {
            if (i != rt7.L3) {
                if (i == rt7.J3 && objArr[1] == this.d2 && (ahcVar = this.P1) != null) {
                    ahcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new c41(this.c, this.H0).s(starGift.sticker, ag6.M0(2131749905, null), pl.U2(ag6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            ahc ahcVar3 = this.P1;
            if (ahcVar3 != null) {
                ahcVar3.O(true);
                return;
            }
            return;
        }
        if (this.I) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        long j = this.S1;
        if (longValue == j && j > 0) {
            int i3 = this.O1;
            TLRPC.UserFull Y1 = kh7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == nic.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    a10.v(ag6.a0(null, null, 2131743338, uh3.s(j)), c41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            ahc ahcVar4 = this.P1;
            if (ahcVar4 != null) {
                ahcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            ahc ahcVar5 = this.P1;
            if (ahcVar5 != null) {
                ahcVar5.O(true);
            }
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        rt7.f(i).n(this, rt7.o5);
        rt7.f(i).n(this, rt7.I3);
        rt7.f(i).n(this, rt7.G0);
        rt7.f(i).n(this, rt7.L3);
        rt7.f(i).n(this, rt7.J3);
    }

    @Override // ly0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (kh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.R1;
        if (disallowedGiftsSettings == null || !disallowedGiftsSettings.disallow_premium_gifts || !disallowedGiftsSettings.disallow_unique_stargifts || !disallowedGiftsSettings.disallow_limited_stargifts || !disallowedGiftsSettings.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            a10.v(ag6.a0(null, null, 2131743338, uh3.s(this.S1)), c41.b0(S), R.raw.error, 36);
        }
    }

    public q15(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
