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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i15 extends mz0 implements as7 {
    public boolean A2;
    public final int O1;
    public lfc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final s94 Y1;
    public final u05 Z1;
    public final a31 a2;
    public final a31 b2;
    public final ArrayList c2;
    public final t2b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public m4b l2;
    public final oa6 m2;
    public final TextView n2;
    public final TextView o2;
    public boolean p2;
    public final bra q2;
    public final dn0 r2;
    public final View s2;
    public final View t2;
    public final fu u2;
    public final voc v2;
    public final ArrayList w2;
    public boolean x2;
    public int y2;
    public o25 z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i15(final Context context, final int i, final long j, List list, final qic qicVar) {
        super(context, null, false, false, null);
        k63 k63Var;
        String str;
        byte b;
        int i2;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        m05 m05Var = new m05(this);
        k63 k63Var2 = k63.h;
        this.r2 = new dn0(0, m05Var, k63Var2, 320L, false);
        this.w2 = new ArrayList();
        this.y2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = ygc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i3 = wtb.b6;
        p0(i3);
        I(i3);
        this.d2 = c3b.v(i, false).D(ygc.h(i).e(), true);
        c3b.v(i, false).U();
        bf0 bf0Var = new bf0(context);
        bf0Var.setImportantForAccessibility(2);
        pc0 pc0Var = new pc0((stb) null);
        if (j > 0) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
            String l = mhc.l(X1);
            this.U1 = l;
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            TLRPC.UserFull Y1 = ah7.s1(i).Y1(j);
            this.R1 = (j == ygc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                ah7.s1(i).f3(X1, 0, true, null);
            }
            k63Var = k63Var2;
            str = l;
        } else {
            k63Var = k63Var2;
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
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
        m4b m4bVar = new m4b(context, 70, 0);
        this.l2 = m4bVar;
        b6Var.addView(m4bVar, sye.c(-1.0f, -1));
        bf0Var.setRoundRadius(pl.M(42.0f));
        b6Var.addView(bf0Var, sye.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        d5f.a(bf0Var);
        bf0Var.setOnClickListener(new lz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, sye.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.n2 = textView;
        zt2.s(textView, 1, 20.0f);
        int i4 = wtb.j5;
        uub.X(textView, i4, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, sye.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(gk5.a(textView.getText(), textView.getPaint()));
        oa6 oa6Var = new oa6(context, this.H0);
        int i5 = wtb.Xc;
        uub.G(oa6Var, i5, this.H0);
        oa6Var.setTextSize(1, 14.0f);
        uub.X(oa6Var, i4, this.H0);
        oa6Var.setGravity(17);
        oa6Var.setLineSpacing(pl.M(2.33f), 1.0f);
        linearLayout.addView(oa6Var, sye.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(qf6.M0(2131750025, null));
        oa6Var.setText(TextUtils.concat(pl.U2(qf6.a0(null, null, 2131750024, str)), " ", pl.F2(pl.k2(qf6.M0(2131750023, null), new ho3((byte) 9)), true)));
        oa6Var.setMaxWidth(gk5.a(oa6Var.getText(), oa6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.o2 = textView2;
        zt2.s(textView2, 1, 20.0f);
        uub.X(textView2, i4, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, sye.t(-1, -2, 1, 4, 0, 4, 0));
        a31 a31Var = new a31(context, this.H0, (byte) 3);
        this.a2 = a31Var;
        uub.G(a31Var, i5, this.H0);
        a31Var.setTextSize(1, 14.0f);
        uub.X(a31Var, i4, this.H0);
        a31Var.setGravity(17);
        k63 k63Var3 = k63Var;
        a31 a31Var2 = new a31(context, this.H0, (byte) 4);
        this.b2 = a31Var2;
        uub.G(a31Var2, i5, this.H0);
        a31Var2.setTextSize(1, 14.0f);
        uub.X(a31Var2, i4, this.H0);
        a31Var2.setGravity(17);
        a31Var2.setAlpha(0.0f);
        a31Var2.setScaleX(0.85f);
        a31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(a31Var, sye.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(a31Var2, sye.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(qf6.M0(j < 0 ? 2131749903 : z ? 2131749894 : 2131749904, null));
        int i6 = es7.H3;
        if (z) {
            linearLayout2.addView(frameLayout2, sye.t(-2, -2, 1, 0, 9, 0, 4));
            oa6 oa6Var2 = new oa6(context, this.H0);
            uub.G(oa6Var2, i5, this.H0);
            oa6Var2.setTextSize(1, 14.0f);
            uub.X(oa6Var2, i4, this.H0);
            oa6Var2.setGravity(17);
            linearLayout2.addView(oa6Var2, sye.t(-2, -2, 1, 26, 4, 26, 6));
            a31Var.setText(qf6.M0(2131749893, null));
            oa6Var2.setText(qf6.M0(2131749892, null));
            this.m2 = oa6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, sye.t(-1, -2, 1, 0, 9, 0, 6));
                t2b D = c3b.v(i, false).D(j, true);
                b = 9;
                ce7 ce7Var = new ce7((Object) this, (Object) D, j, (Object) qicVar, (Object) context, (byte) 7);
                ce7Var.run();
                a31Var.addOnAttachStateChangeListener(new fd(ce7Var, b));
                i2 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                es7.f(i).h(a31Var, i6, new uy1((Object) D, (Object) ce7Var, (byte) 24));
                s94 s94Var = new s94(i2, false);
                this.Y1 = s94Var;
                s94Var.O = new bs1(this, (byte) 7);
                this.j1.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(s94Var);
                this.j1.setSelectorType(b);
                this.j1.setSelectorDrawableColor(0);
                u05 u05Var = new u05();
                this.Z1 = u05Var;
                u05Var.C = false;
                u05Var.m = false;
                u05Var.n(350L);
                u05Var.o(k63Var3);
                u05Var.D = (byte) 40;
                this.j1.setItemAnimator(u05Var);
                this.j1.setOnItemClickListener(new ac9() { // from class: s05
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // ac9
                    public final void c(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        i15 i15Var = i15.this;
                        cy0 cy0Var = i15Var.c;
                        byte b2 = 1;
                        cec G = i15Var.P1.G(i7 - 1);
                        if (G == null || !G.I(b15.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z2 = obj instanceof zz4;
                        Context context2 = context;
                        int i8 = i;
                        qic qicVar2 = qicVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z2) {
                            new v05(i15Var, context2, i8, (zz4) obj, i15Var.S1, new o05(i15Var, qicVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            t2b t2bVar = i15Var.d2;
                            long j2 = j;
                            if (t2bVar != null && i15Var.h2 == i15Var.f2) {
                                ArrayList arrayList = t2bVar.l;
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
                                if (savedStarGift == null || gy7.n(savedStarGift.gift)) {
                                    return;
                                }
                                w05 w05Var = new w05(i15Var, i15Var.getContext(), i8, ygc.h(i8).e(), i15Var.H0);
                                w05Var.i2(savedStarGift, null);
                                w05Var.X1(j2, new qac((Object) i15Var, (Object) w05Var, j2, (Object) qicVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    zg0 zg0Var = new zg0();
                                    zg0Var.a = true;
                                    zg0Var.e = true;
                                    x05 x05Var = new x05(j2, starGift.title, starGift.id, i15Var.H0, cy0Var.getViewTreeObserver(), new p05());
                                    x05Var.f = new uy1((Object) i15Var, (Object) qicVar2, (byte) 23);
                                    S.showAsSheet(x05Var, zg0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                e00.U0(context2, i15Var.H0, i8, j2, starGift.id, new o05(i15Var, qicVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new c41(cy0Var, i15Var.H0).R(starGift.getDocument(), pl.U2(qf6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                ob7 ob7Var = new ob7((Object) i15Var, (Object) context2, i8, (Object) starGift, (Object) qicVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    qd qdVar = new qd(3, null, i15Var.getContext());
                                    qdVar.q(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(checkcansendgift, new zu0((Object) i15Var, (Object) qdVar, (Object) ob7Var, (Object) qicVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || ygc.h(i8).p()) {
                                    ob7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    qq8 qq8Var = new qq8(S2, i8, null, null, starGift, i15Var.H0);
                                    bf0 bf0Var2 = new bf0(i15Var.getContext());
                                    cm cmVar = new cm(pl.M(160.0f), 4, bf0Var2, false);
                                    bf0Var2.setImageDrawable(cmVar);
                                    bf0Var2.addOnAttachStateChangeListener(new hq1(cmVar, (byte) 1));
                                    cmVar.i(starGift.getDocument(), false);
                                    qq8Var.s2 = bf0Var2;
                                    qq8Var.show();
                                    cmVar.f();
                                    return;
                                }
                                return;
                            }
                            stb stbVar = i15Var.H0;
                            if (context2 != null) {
                                ly0 g = ep9.g(1, stbVar, context2, false);
                                LinearLayout i10 = ep9.i(context2, 1);
                                i10.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
                                i10.setClipChildren(false);
                                i10.setClipToPadding(false);
                                bf0 bf0Var3 = new bf0(context2);
                                f5b.f1(bf0Var3.getImageReceiver(), starGift, es7.p2);
                                i10.addView(bf0Var3, sye.t(es7.p2, es7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                zt2.t(textView3, wtb.j5, stbVar, 1, 20.0f);
                                ep9.p(textView3, 17, null, 2131749907);
                                TextView m = op8.m(i10, textView3, sye.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(pl.o());
                                m.setGravity(17);
                                op8.x(m, wtb.q7, stbVar, null, 2131749908);
                                i10.addView(m, sye.t(-1, -2, 17, 20, 0, 20, 4));
                                epb epbVar = new epb(context2, stbVar);
                                if (starGift.first_sale_date != 0) {
                                    epbVar.h(starGift.first_sale_date, qf6.M0(2131749910, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    epbVar.h(starGift.last_sale_date, qf6.M0(2131749909, null));
                                }
                                epbVar.g(qf6.M0(2131749906, null), f5b.b1(false, "⭐️ ".concat(qf6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    f5b.C0(epbVar, i8, starGift, stbVar);
                                }
                                i10.addView(epbVar, sye.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                b61 b61Var = new b61(stbVar, context2, true);
                                b61Var.i(qf6.M0(2131747545, null), false, true);
                                i10.addView(b61Var, sye.o(-1, 48));
                                g.N = i10;
                                ly0[] ly0VarArr = {g};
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
                es7.f(i).b(this, es7.m5);
                es7.f(i).b(this, es7.G3);
                es7.f(i).b(this, es7.E0);
                es7.f(i).b(this, es7.J3);
                es7.f(i).b(this, i6);
                this.k1.setTitle(E0());
                es7.i(this.k1.getTitleTextView());
                pl.D2(this.k1);
                this.r1 = false;
                f25 f25Var = this.V0;
                dh0 dh0Var = new dh0(f25Var, new m05(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.s2 = view;
                frameLayout3.addView(view, sye.e(-1, 0, 48));
                View view2 = this.s2;
                int i7 = this.s0;
                pl.x3(view2, i7, 0, i7, 0);
                View view3 = this.s2;
                view3.setBackground(dh0Var.b(view3));
                this.t2 = new View(context);
                voc vocVar = new voc(-2, this.H0, context, true);
                this.v2 = vocVar;
                vocVar.r = 12;
                int i8 = wtb.z6;
                vocVar.h(i8, wtb.G6, i8, wtb.i6, wtb.d6);
                voc vocVar2 = this.v2;
                jm0 jm0Var = dh0Var.c;
                hm0 c = jm0Var.c(vocVar2, null, false);
                c.q(h0e.l(this.H0));
                c.s(pl.M(20.0f));
                vocVar2.setBlurredBackground(c);
                this.v2.setDelegate(new gj4((Object) this, (byte) 4));
                fu fuVar = new fu(this, context, new TextPaint(1), (byte) 16);
                this.u2 = fuVar;
                fuVar.addView(this.v2, sye.e(-2, 40, 51));
                this.u2.setVisibility(8);
                frameLayout3.addView(this.u2, sye.e(-1, 40, 48));
                fu fuVar2 = this.u2;
                int i9 = this.s0;
                pl.x3(fuVar2, i9, 0, i9, 0);
                bra braVar = new bra(context, this.H0);
                this.q2 = braVar;
                braVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.q2.setTitle(E0());
                this.q2.setTitlesAlpha(0.0f);
                this.q2.setActionBarMenuOnItemClick(new fp2(this, (byte) 20));
                dh0Var.j(frameLayout3, this.j1, this.q2, this.H0);
                bra braVar2 = this.q2;
                int i10 = this.s0;
                pl.x3(braVar2, i10, 0, i10, 0);
                this.q2.setBackground(null);
                bi9 bi9Var = new bi9(i, this.H0, context);
                hm0 c2 = jm0Var.c(bi9Var, null, false);
                c2.q(h0e.l(this.H0));
                c2.s(pl.M(23.0f));
                c2.r(pl.M(6.0f));
                bi9Var.setBackground(c2);
                d5f.a(bi9Var);
                bi9Var.setOnClickListener(new vz4(this, frameLayout3, bi9Var, (byte) 1));
                bi9Var.setOnWidthChanged(new n05(this, (byte) 0));
                this.q2.addView(bi9Var, sye.e(-2, 58, 5));
                f25Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, sye.t(-2, -2, 1, 0, 9, 0, 4));
            es7.i(a31Var);
            a31Var.setText(tx3.m(pl.U2(qf6.a0(null, null, 2131749902, str)), a31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = 3;
        b = 9;
        s94 s94Var2 = new s94(i2, false);
        this.Y1 = s94Var2;
        s94Var2.O = new bs1(this, (byte) 7);
        this.j1.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(s94Var2);
        this.j1.setSelectorType(b);
        this.j1.setSelectorDrawableColor(0);
        u05 u05Var2 = new u05();
        this.Z1 = u05Var2;
        u05Var2.C = false;
        u05Var2.m = false;
        u05Var2.n(350L);
        u05Var2.o(k63Var3);
        u05Var2.D = (byte) 40;
        this.j1.setItemAnimator(u05Var2);
        this.j1.setOnItemClickListener(new ac9() { // from class: s05
            /* JADX WARN: Multi-variable type inference failed */
            @Override // ac9
            public final void c(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                i15 i15Var = i15.this;
                cy0 cy0Var = i15Var.c;
                byte b2 = 1;
                cec G = i15Var.P1.G(i72 - 1);
                if (G == null || !G.I(b15.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z2 = obj instanceof zz4;
                Context context2 = context;
                int i82 = i;
                qic qicVar2 = qicVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z2) {
                    new v05(i15Var, context2, i82, (zz4) obj, i15Var.S1, new o05(i15Var, qicVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    t2b t2bVar = i15Var.d2;
                    long j2 = j;
                    if (t2bVar != null && i15Var.h2 == i15Var.f2) {
                        ArrayList arrayList = t2bVar.l;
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
                        if (savedStarGift == null || gy7.n(savedStarGift.gift)) {
                            return;
                        }
                        w05 w05Var = new w05(i15Var, i15Var.getContext(), i82, ygc.h(i82).e(), i15Var.H0);
                        w05Var.i2(savedStarGift, null);
                        w05Var.X1(j2, new qac((Object) i15Var, (Object) w05Var, j2, (Object) qicVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            zg0 zg0Var = new zg0();
                            zg0Var.a = true;
                            zg0Var.e = true;
                            x05 x05Var = new x05(j2, starGift.title, starGift.id, i15Var.H0, cy0Var.getViewTreeObserver(), new p05());
                            x05Var.f = new uy1((Object) i15Var, (Object) qicVar2, (byte) 23);
                            S.showAsSheet(x05Var, zg0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        e00.U0(context2, i15Var.H0, i82, j2, starGift.id, new o05(i15Var, qicVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new c41(cy0Var, i15Var.H0).R(starGift.getDocument(), pl.U2(qf6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        ob7 ob7Var = new ob7((Object) i15Var, (Object) context2, i82, (Object) starGift, (Object) qicVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            qd qdVar = new qd(3, null, i15Var.getContext());
                            qdVar.q(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(checkcansendgift, new zu0((Object) i15Var, (Object) qdVar, (Object) ob7Var, (Object) qicVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || ygc.h(i82).p()) {
                            ob7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            qq8 qq8Var = new qq8(S2, i82, null, null, starGift, i15Var.H0);
                            bf0 bf0Var2 = new bf0(i15Var.getContext());
                            cm cmVar = new cm(pl.M(160.0f), 4, bf0Var2, false);
                            bf0Var2.setImageDrawable(cmVar);
                            bf0Var2.addOnAttachStateChangeListener(new hq1(cmVar, (byte) 1));
                            cmVar.i(starGift.getDocument(), false);
                            qq8Var.s2 = bf0Var2;
                            qq8Var.show();
                            cmVar.f();
                            return;
                        }
                        return;
                    }
                    stb stbVar = i15Var.H0;
                    if (context2 != null) {
                        ly0 g = ep9.g(1, stbVar, context2, false);
                        LinearLayout i102 = ep9.i(context2, 1);
                        i102.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
                        i102.setClipChildren(false);
                        i102.setClipToPadding(false);
                        bf0 bf0Var3 = new bf0(context2);
                        f5b.f1(bf0Var3.getImageReceiver(), starGift, es7.p2);
                        i102.addView(bf0Var3, sye.t(es7.p2, es7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        zt2.t(textView3, wtb.j5, stbVar, 1, 20.0f);
                        ep9.p(textView3, 17, null, 2131749907);
                        TextView m = op8.m(i102, textView3, sye.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(pl.o());
                        m.setGravity(17);
                        op8.x(m, wtb.q7, stbVar, null, 2131749908);
                        i102.addView(m, sye.t(-1, -2, 17, 20, 0, 20, 4));
                        epb epbVar = new epb(context2, stbVar);
                        if (starGift.first_sale_date != 0) {
                            epbVar.h(starGift.first_sale_date, qf6.M0(2131749910, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            epbVar.h(starGift.last_sale_date, qf6.M0(2131749909, null));
                        }
                        epbVar.g(qf6.M0(2131749906, null), f5b.b1(false, "⭐️ ".concat(qf6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            f5b.C0(epbVar, i82, starGift, stbVar);
                        }
                        i102.addView(epbVar, sye.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        b61 b61Var = new b61(stbVar, context2, true);
                        b61Var.i(qf6.M0(2131747545, null), false, true);
                        i102.addView(b61Var, sye.o(-1, 48));
                        g.N = i102;
                        ly0[] ly0VarArr = {g};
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
        es7.f(i).b(this, es7.m5);
        es7.f(i).b(this, es7.G3);
        es7.f(i).b(this, es7.E0);
        es7.f(i).b(this, es7.J3);
        es7.f(i).b(this, i6);
        this.k1.setTitle(E0());
        es7.i(this.k1.getTitleTextView());
        pl.D2(this.k1);
        this.r1 = false;
        f25 f25Var2 = this.V0;
        dh0 dh0Var2 = new dh0(f25Var2, new m05(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.s2 = view4;
        frameLayout32.addView(view4, sye.e(-1, 0, 48));
        View view22 = this.s2;
        int i72 = this.s0;
        pl.x3(view22, i72, 0, i72, 0);
        View view32 = this.s2;
        view32.setBackground(dh0Var2.b(view32));
        this.t2 = new View(context);
        voc vocVar3 = new voc(-2, this.H0, context, true);
        this.v2 = vocVar3;
        vocVar3.r = 12;
        int i82 = wtb.z6;
        vocVar3.h(i82, wtb.G6, i82, wtb.i6, wtb.d6);
        voc vocVar22 = this.v2;
        jm0 jm0Var2 = dh0Var2.c;
        hm0 c3 = jm0Var2.c(vocVar22, null, false);
        c3.q(h0e.l(this.H0));
        c3.s(pl.M(20.0f));
        vocVar22.setBlurredBackground(c3);
        this.v2.setDelegate(new gj4((Object) this, (byte) 4));
        fu fuVar3 = new fu(this, context, new TextPaint(1), (byte) 16);
        this.u2 = fuVar3;
        fuVar3.addView(this.v2, sye.e(-2, 40, 51));
        this.u2.setVisibility(8);
        frameLayout32.addView(this.u2, sye.e(-1, 40, 48));
        fu fuVar22 = this.u2;
        int i92 = this.s0;
        pl.x3(fuVar22, i92, 0, i92, 0);
        bra braVar3 = new bra(context, this.H0);
        this.q2 = braVar3;
        braVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.q2.setTitle(E0());
        this.q2.setTitlesAlpha(0.0f);
        this.q2.setActionBarMenuOnItemClick(new fp2(this, (byte) 20));
        dh0Var2.j(frameLayout32, this.j1, this.q2, this.H0);
        bra braVar22 = this.q2;
        int i102 = this.s0;
        pl.x3(braVar22, i102, 0, i102, 0);
        this.q2.setBackground(null);
        bi9 bi9Var2 = new bi9(i, this.H0, context);
        hm0 c22 = jm0Var2.c(bi9Var2, null, false);
        c22.q(h0e.l(this.H0));
        c22.s(pl.M(23.0f));
        c22.r(pl.M(6.0f));
        bi9Var2.setBackground(c22);
        d5f.a(bi9Var2);
        bi9Var2.setOnClickListener(new vz4(this, frameLayout32, bi9Var2, (byte) 1));
        bi9Var2.setOnWidthChanged(new n05(this, (byte) 0));
        this.q2.addView(bi9Var2, sye.e(-2, 58, 5));
        f25Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.O1, 0, true, new ax4((Object) this, (byte) 3), this.H0);
        this.P1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return this.T1 ? qf6.M0(2131749877, null) : tx3.m(qf6.a0(null, null, 2131749786, this.U1), null, false, null, 0);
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
        bra braVar = this.q2;
        if (braVar == null) {
            return;
        }
        int i2 = pl.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        braVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / pl.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.p2 ? this.n2 : this.o2;
        float f4 = Float.NaN;
        mc9 mc9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != mc9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == mc9Var) {
                f = mc9Var.getY() + height;
                this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = pl.M(6.0f) + currentActionBarHeight + i2;
                z = this.x2;
                fu fuVar = this.u2;
                if (z) {
                    fuVar.setVisibility(8);
                } else {
                    View view3 = this.t2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == mc9Var) {
                        mc9Var.getClass();
                        this.y2 = RecyclerView.S(view4);
                        f4 = mc9Var.getY() + view4.getY() + pl.M(6.0f);
                    }
                    float h = dh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = mc9Var.getChildCount() > 0 ? mc9Var.getChildAt(0) : null;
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
        bra braVar = this.q2;
        if (braVar != null) {
            braVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, lfc lfcVar) {
        boolean z;
        boolean z2;
        long j;
        t2b t2bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        voc vocVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        t2b t2bVar2;
        t2b t2bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.x2 = false;
        this.p2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(cec.k(this.V1));
            this.p2 = true;
            arrayList.add(cec.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                cec q = cec.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                cec q2 = cec.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                cec q3 = cec.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = b15.b;
                    cec L = cec.L(b15.class);
                    L.v = 1;
                    L.H = (zz4) obj;
                    arrayList.add(L);
                }
            }
            z = true;
        }
        c3b v = c3b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new an1(this, b)).collect(Collectors.toCollection(new bn1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new mh(b2)).collect(Collectors.toCollection(new bn1((byte) 0)));
        }
        if (this.S1 != ygc.h(this.O1).e() && (t2bVar3 = this.d2) != null) {
            ArrayList arrayList5 = t2bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !gy7.n(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (ah7.s1(this.O1).n4.H2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (t2bVar2 = this.d2) == null || t2bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(cec.E(pl.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(cec.E(pl.M(16.0f)));
        } else {
            arrayList.add(cec.k(this.V1));
        }
        arrayList.add(cec.k(this.X1));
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
            arrayList6.add(qf6.M0(2131749888, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(qf6.M0(2131749884, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(qf6.M0(2131749887, null));
        if (this.j2 && !this.k2) {
            this.k2 = true;
            this.h2 = this.g2;
        }
        arrayList.add(cec.n(this.t2, 52));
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
                    vocVar = this.v2;
                    if (i5 >= size3) {
                        break;
                    }
                    vocVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                vocVar.y.f();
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
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(k63Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !gy7.n(starGift3)) {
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
                    cec i11 = b15.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(b15.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (t2bVar = this.d2) != null && !t2bVar.j) {
            t2bVar.a();
            cec q4 = cec.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            cec q5 = cec.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            cec q6 = cec.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            cec q7 = cec.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            cec q8 = cec.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            cec q9 = cec.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(cec.E(pl.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            mc9 mc9Var = this.j1;
            if (i >= mc9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? mc9Var.getHeight() : f;
            }
            View childAt = mc9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return mc9Var.getY() + childAt.getY();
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
                    zz4 zz4Var = new zz4(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(zz4Var);
                    if (e21.b()) {
                        if (zz4Var.f() > j) {
                            j = zz4Var.f();
                        }
                    } else if (zz4Var.h() != null && bj0.h().j()) {
                        j5 j5Var = new j5();
                        j5Var.b = "inapp";
                        j5Var.a = zz4Var.h();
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
                    ((zz4) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                bj0.h().o(arrayList2, new m05(this));
            }
        }
        if (arrayList.isEmpty()) {
            mo0.l(this.O1, null, new n05(this, b));
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lfc lfcVar;
        if (i == es7.m5) {
            W0();
            return;
        }
        if (i == es7.G3) {
            lfc lfcVar2 = this.P1;
            if (lfcVar2 != null) {
                lfcVar2.O(true);
                return;
            }
            return;
        }
        if (i != es7.E0) {
            if (i != es7.J3) {
                if (i == es7.H3 && objArr[1] == this.d2 && (lfcVar = this.P1) != null) {
                    lfcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new c41(this.c, this.H0).s(starGift.sticker, qf6.M0(2131749905, null), pl.U2(qf6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            lfc lfcVar3 = this.P1;
            if (lfcVar3 != null) {
                lfcVar3.O(true);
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
            TLRPC.UserFull Y1 = ah7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == ygc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    a10.v(qf6.a0(null, null, 2131743381, vh3.s(j)), c41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            lfc lfcVar4 = this.P1;
            if (lfcVar4 != null) {
                lfcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            lfc lfcVar5 = this.P1;
            if (lfcVar5 != null) {
                lfcVar5.O(true);
            }
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        es7.f(i).n(this, es7.m5);
        es7.f(i).n(this, es7.G3);
        es7.f(i).n(this, es7.E0);
        es7.f(i).n(this, es7.J3);
        es7.f(i).n(this, es7.H3);
    }

    @Override // ly0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (ah7.s1(i).x2()) {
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
            a10.v(qf6.a0(null, null, 2131743381, vh3.s(this.S1)), c41.b0(S), R.raw.error, 36);
        }
    }

    public i15(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
