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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g15 extends lz0 implements zr7 {
    public boolean A2;
    public final int O1;
    public kfc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final r94 Y1;
    public final s05 Z1;
    public final z21 a2;
    public final z21 b2;
    public final ArrayList c2;
    public final s2b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public l4b l2;
    public final ma6 m2;
    public final TextView n2;
    public final TextView o2;
    public boolean p2;
    public final ara q2;
    public final cn0 r2;
    public final View s2;
    public final View t2;
    public final eu u2;
    public final uoc v2;
    public final ArrayList w2;
    public boolean x2;
    public int y2;
    public m25 z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g15(final Context context, final int i, final long j, List list, final pic picVar) {
        super(context, null, false, false, null);
        j63 j63Var;
        String str;
        byte b;
        int i2;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        k05 k05Var = new k05(this);
        j63 j63Var2 = j63.h;
        this.r2 = new cn0(0, k05Var, j63Var2, 320L, false);
        this.w2 = new ArrayList();
        this.y2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = xgc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i3 = wtb.b6;
        p0(i3);
        I(i3);
        this.d2 = b3b.v(i, false).D(xgc.h(i).e(), true);
        b3b.v(i, false).U();
        af0 af0Var = new af0(context);
        af0Var.setImportantForAccessibility(2);
        oc0 oc0Var = new oc0((rtb) null);
        if (j > 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
            String l = lhc.l(X1);
            this.U1 = l;
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
            TLRPC.UserFull Y1 = yg7.s1(i).Y1(j);
            this.R1 = (j == xgc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                yg7.s1(i).e3(X1, 0, true, null);
            }
            j63Var = j63Var2;
            str = l;
        } else {
            j63Var = j63Var2;
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.U1 = str;
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
        this.q1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.V1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        l4b l4bVar = new l4b(context, 70, 0);
        this.l2 = l4bVar;
        b6Var.addView(l4bVar, sye.c(-1.0f, -1));
        af0Var.setRoundRadius(ol.M(42.0f));
        b6Var.addView(af0Var, sye.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        d5f.a(af0Var);
        af0Var.setOnClickListener(new kz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, sye.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.n2 = textView;
        wt2.t(textView, 1, 20.0f);
        int i4 = wtb.j5;
        uub.X(textView, i4, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, sye.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ek5.a(textView.getText(), textView.getPaint()));
        ma6 ma6Var = new ma6(context, this.H0);
        int i5 = wtb.Xc;
        uub.G(ma6Var, i5, this.H0);
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, i4, this.H0);
        ma6Var.setGravity(17);
        ma6Var.setLineSpacing(ol.M(2.33f), 1.0f);
        linearLayout.addView(ma6Var, sye.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(of6.M0(2131750025, null));
        ma6Var.setText(TextUtils.concat(ol.T2(of6.a0(null, null, 2131750024, str)), " ", ol.E2(ol.j2(of6.M0(2131750023, null), new go3((byte) 9)), true)));
        ma6Var.setMaxWidth(ek5.a(ma6Var.getText(), ma6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.o2 = textView2;
        wt2.t(textView2, 1, 20.0f);
        uub.X(textView2, i4, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, sye.t(-1, -2, 1, 4, 0, 4, 0));
        z21 z21Var = new z21(context, this.H0, (byte) 3);
        this.a2 = z21Var;
        uub.G(z21Var, i5, this.H0);
        z21Var.setTextSize(1, 14.0f);
        uub.X(z21Var, i4, this.H0);
        z21Var.setGravity(17);
        j63 j63Var3 = j63Var;
        z21 z21Var2 = new z21(context, this.H0, (byte) 4);
        this.b2 = z21Var2;
        uub.G(z21Var2, i5, this.H0);
        z21Var2.setTextSize(1, 14.0f);
        uub.X(z21Var2, i4, this.H0);
        z21Var2.setGravity(17);
        z21Var2.setAlpha(0.0f);
        z21Var2.setScaleX(0.85f);
        z21Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(z21Var, sye.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(z21Var2, sye.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(of6.M0(j < 0 ? 2131749903 : z ? 2131749894 : 2131749904, null));
        int i6 = ds7.H3;
        if (z) {
            linearLayout2.addView(frameLayout2, sye.t(-2, -2, 1, 0, 9, 0, 4));
            ma6 ma6Var2 = new ma6(context, this.H0);
            uub.G(ma6Var2, i5, this.H0);
            ma6Var2.setTextSize(1, 14.0f);
            uub.X(ma6Var2, i4, this.H0);
            ma6Var2.setGravity(17);
            linearLayout2.addView(ma6Var2, sye.t(-2, -2, 1, 26, 4, 26, 6));
            z21Var.setText(of6.M0(2131749893, null));
            ma6Var2.setText(of6.M0(2131749892, null));
            this.m2 = ma6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, sye.t(-1, -2, 1, 0, 9, 0, 6));
                s2b D = b3b.v(i, false).D(j, true);
                b = 9;
                ge7 ge7Var = new ge7((Object) this, (Object) D, j, (Object) picVar, (Object) context, (byte) 7);
                ge7Var.run();
                z21Var.addOnAttachStateChangeListener(new ed(ge7Var, b));
                i2 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                ds7.f(i).h(z21Var, i6, new ty1((Object) D, (Object) ge7Var, (byte) 24));
                r94 r94Var = new r94(i2, false);
                this.Y1 = r94Var;
                r94Var.O = new as1(this, (byte) 7);
                this.j1.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(r94Var);
                this.j1.setSelectorType(b);
                this.j1.setSelectorDrawableColor(0);
                s05 s05Var = new s05();
                this.Z1 = s05Var;
                s05Var.C = false;
                s05Var.m = false;
                s05Var.n(350L);
                s05Var.o(j63Var3);
                s05Var.D = (byte) 40;
                this.j1.setItemAnimator(s05Var);
                this.j1.setOnItemClickListener(new zb9() { // from class: q05
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // zb9
                    public final void c(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        g15 g15Var = g15.this;
                        by0 by0Var = g15Var.c;
                        byte b2 = 1;
                        bec G = g15Var.P1.G(i7 - 1);
                        if (G == null || !G.I(z05.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z2 = obj instanceof xz4;
                        Context context2 = context;
                        int i8 = i;
                        pic picVar2 = picVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z2) {
                            new t05(g15Var, context2, i8, (xz4) obj, g15Var.S1, new m05(g15Var, picVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            s2b s2bVar = g15Var.d2;
                            long j2 = j;
                            if (s2bVar != null && g15Var.h2 == g15Var.f2) {
                                ArrayList arrayList = s2bVar.l;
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
                                if (savedStarGift == null || fy7.n(savedStarGift.gift)) {
                                    return;
                                }
                                u05 u05Var = new u05(g15Var, g15Var.getContext(), i8, xgc.h(i8).e(), g15Var.H0);
                                u05Var.i2(savedStarGift, null);
                                u05Var.X1(j2, new pac((Object) g15Var, (Object) u05Var, j2, (Object) picVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    yg0 yg0Var = new yg0();
                                    yg0Var.a = true;
                                    yg0Var.e = true;
                                    v05 v05Var = new v05(j2, starGift.title, starGift.id, g15Var.H0, by0Var.getViewTreeObserver(), new n05());
                                    v05Var.f = new ty1((Object) g15Var, (Object) picVar2, (byte) 23);
                                    S.showAsSheet(v05Var, yg0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                d00.U0(context2, g15Var.H0, i8, j2, starGift.id, new m05(g15Var, picVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new b41(by0Var, g15Var.H0).R(starGift.getDocument(), ol.T2(of6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                nb7 nb7Var = new nb7((Object) g15Var, (Object) context2, i8, (Object) starGift, (Object) picVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    pd pdVar = new pd(3, null, g15Var.getContext());
                                    pdVar.q(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(checkcansendgift, new yu0((Object) g15Var, (Object) pdVar, (Object) nb7Var, (Object) picVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || xgc.h(i8).p()) {
                                    nb7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    pq8 pq8Var = new pq8(S2, i8, null, null, starGift, g15Var.H0);
                                    af0 af0Var2 = new af0(g15Var.getContext());
                                    bm bmVar = new bm(ol.M(160.0f), 4, af0Var2, false);
                                    af0Var2.setImageDrawable(bmVar);
                                    af0Var2.addOnAttachStateChangeListener(new gq1(bmVar, (byte) 1));
                                    bmVar.i(starGift.getDocument(), false);
                                    pq8Var.s2 = af0Var2;
                                    pq8Var.show();
                                    bmVar.f();
                                    return;
                                }
                                return;
                            }
                            rtb rtbVar = g15Var.H0;
                            if (context2 != null) {
                                ky0 h = cn9.h(1, rtbVar, context2, false);
                                LinearLayout j3 = cn9.j(context2, 1);
                                j3.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                af0 af0Var3 = new af0(context2);
                                e5b.f1(af0Var3.getImageReceiver(), starGift, ds7.p2);
                                j3.addView(af0Var3, sye.t(ds7.p2, ds7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                ig4.w(textView3, wtb.j5, rtbVar, 1, 20.0f);
                                cn9.q(textView3, 17, null, 2131749907);
                                TextView m = np8.m(j3, textView3, sye.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(ol.o());
                                m.setGravity(17);
                                np8.x(m, wtb.q7, rtbVar, null, 2131749908);
                                j3.addView(m, sye.t(-1, -2, 17, 20, 0, 20, 4));
                                dpb dpbVar = new dpb(context2, rtbVar);
                                if (starGift.first_sale_date != 0) {
                                    dpbVar.h(starGift.first_sale_date, of6.M0(2131749910, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    dpbVar.h(starGift.last_sale_date, of6.M0(2131749909, null));
                                }
                                dpbVar.g(of6.M0(2131749906, null), e5b.b1(false, "⭐️ ".concat(of6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    e5b.C0(dpbVar, i8, starGift, rtbVar);
                                }
                                j3.addView(dpbVar, sye.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                a61 a61Var = new a61(rtbVar, context2, true);
                                a61Var.i(of6.M0(2131747545, null), false, true);
                                j3.addView(a61Var, sye.o(-1, 48));
                                h.N = j3;
                                ky0[] ky0VarArr = {h};
                                ky0VarArr[0].R0 = false;
                                a61Var.setOnClickListener(new g5(ky0VarArr, (byte) 6));
                                ky0VarArr[0].F();
                                e S3 = LaunchActivity.S();
                                if (!ol.P1() && !ol.t1(S3)) {
                                    ky0VarArr[0].U(S3);
                                }
                                ky0VarArr[0].show();
                            }
                        }
                    }
                });
                W0();
                this.P1.O(false);
                R0();
                if (nk0.a(i).c(j)) {
                    V0(true);
                }
                ds7.f(i).b(this, ds7.m5);
                ds7.f(i).b(this, ds7.G3);
                ds7.f(i).b(this, ds7.E0);
                ds7.f(i).b(this, ds7.J3);
                ds7.f(i).b(this, i6);
                this.k1.setTitle(E0());
                ds7.i(this.k1.getTitleTextView());
                ol.C2(this.k1);
                this.r1 = false;
                d25 d25Var = this.V0;
                ch0 ch0Var = new ch0(d25Var, new k05(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.s2 = view;
                frameLayout3.addView(view, sye.e(-1, 0, 48));
                View view2 = this.s2;
                int i7 = this.s0;
                ol.w3(view2, i7, 0, i7, 0);
                View view3 = this.s2;
                view3.setBackground(ch0Var.b(view3));
                this.t2 = new View(context);
                uoc uocVar = new uoc(-2, this.H0, context, true);
                this.v2 = uocVar;
                uocVar.r = 12;
                int i8 = wtb.z6;
                uocVar.h(i8, wtb.G6, i8, wtb.i6, wtb.d6);
                uoc uocVar2 = this.v2;
                im0 im0Var = ch0Var.c;
                gm0 c = im0Var.c(uocVar2, null, false);
                c.q(h0e.l(this.H0));
                c.s(ol.M(20.0f));
                uocVar2.setBlurredBackground(c);
                this.v2.setDelegate(new fj4((Object) this, (byte) 4));
                eu euVar = new eu(this, context, new TextPaint(1), (byte) 16);
                this.u2 = euVar;
                euVar.addView(this.v2, sye.e(-2, 40, 51));
                this.u2.setVisibility(8);
                frameLayout3.addView(this.u2, sye.e(-1, 40, 48));
                eu euVar2 = this.u2;
                int i9 = this.s0;
                ol.w3(euVar2, i9, 0, i9, 0);
                ara araVar = new ara(context, this.H0);
                this.q2 = araVar;
                araVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.q2.setTitle(E0());
                this.q2.setTitlesAlpha(0.0f);
                this.q2.setActionBarMenuOnItemClick(new ep2(this, (byte) 20));
                ch0Var.j(frameLayout3, this.j1, this.q2, this.H0);
                ara araVar2 = this.q2;
                int i10 = this.s0;
                ol.w3(araVar2, i10, 0, i10, 0);
                this.q2.setBackground(null);
                ai9 ai9Var = new ai9(i, this.H0, context);
                gm0 c2 = im0Var.c(ai9Var, null, false);
                c2.q(h0e.l(this.H0));
                c2.s(ol.M(23.0f));
                c2.r(ol.M(6.0f));
                ai9Var.setBackground(c2);
                d5f.a(ai9Var);
                ai9Var.setOnClickListener(new tz4(this, frameLayout3, ai9Var, (byte) 1));
                ai9Var.setOnWidthChanged(new l05(this, (byte) 0));
                this.q2.addView(ai9Var, sye.e(-2, 58, 5));
                d25Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, sye.t(-2, -2, 1, 0, 9, 0, 4));
            ds7.i(z21Var);
            z21Var.setText(sx3.m(ol.T2(of6.a0(null, null, 2131749902, str)), z21Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = 3;
        b = 9;
        r94 r94Var2 = new r94(i2, false);
        this.Y1 = r94Var2;
        r94Var2.O = new as1(this, (byte) 7);
        this.j1.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(r94Var2);
        this.j1.setSelectorType(b);
        this.j1.setSelectorDrawableColor(0);
        s05 s05Var2 = new s05();
        this.Z1 = s05Var2;
        s05Var2.C = false;
        s05Var2.m = false;
        s05Var2.n(350L);
        s05Var2.o(j63Var3);
        s05Var2.D = (byte) 40;
        this.j1.setItemAnimator(s05Var2);
        this.j1.setOnItemClickListener(new zb9() { // from class: q05
            /* JADX WARN: Multi-variable type inference failed */
            @Override // zb9
            public final void c(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                g15 g15Var = g15.this;
                by0 by0Var = g15Var.c;
                byte b2 = 1;
                bec G = g15Var.P1.G(i72 - 1);
                if (G == null || !G.I(z05.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z2 = obj instanceof xz4;
                Context context2 = context;
                int i82 = i;
                pic picVar2 = picVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z2) {
                    new t05(g15Var, context2, i82, (xz4) obj, g15Var.S1, new m05(g15Var, picVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    s2b s2bVar = g15Var.d2;
                    long j2 = j;
                    if (s2bVar != null && g15Var.h2 == g15Var.f2) {
                        ArrayList arrayList = s2bVar.l;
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
                        if (savedStarGift == null || fy7.n(savedStarGift.gift)) {
                            return;
                        }
                        u05 u05Var = new u05(g15Var, g15Var.getContext(), i82, xgc.h(i82).e(), g15Var.H0);
                        u05Var.i2(savedStarGift, null);
                        u05Var.X1(j2, new pac((Object) g15Var, (Object) u05Var, j2, (Object) picVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            yg0 yg0Var = new yg0();
                            yg0Var.a = true;
                            yg0Var.e = true;
                            v05 v05Var = new v05(j2, starGift.title, starGift.id, g15Var.H0, by0Var.getViewTreeObserver(), new n05());
                            v05Var.f = new ty1((Object) g15Var, (Object) picVar2, (byte) 23);
                            S.showAsSheet(v05Var, yg0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        d00.U0(context2, g15Var.H0, i82, j2, starGift.id, new m05(g15Var, picVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new b41(by0Var, g15Var.H0).R(starGift.getDocument(), ol.T2(of6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        nb7 nb7Var = new nb7((Object) g15Var, (Object) context2, i82, (Object) starGift, (Object) picVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            pd pdVar = new pd(3, null, g15Var.getContext());
                            pdVar.q(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(checkcansendgift, new yu0((Object) g15Var, (Object) pdVar, (Object) nb7Var, (Object) picVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || xgc.h(i82).p()) {
                            nb7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            pq8 pq8Var = new pq8(S2, i82, null, null, starGift, g15Var.H0);
                            af0 af0Var2 = new af0(g15Var.getContext());
                            bm bmVar = new bm(ol.M(160.0f), 4, af0Var2, false);
                            af0Var2.setImageDrawable(bmVar);
                            af0Var2.addOnAttachStateChangeListener(new gq1(bmVar, (byte) 1));
                            bmVar.i(starGift.getDocument(), false);
                            pq8Var.s2 = af0Var2;
                            pq8Var.show();
                            bmVar.f();
                            return;
                        }
                        return;
                    }
                    rtb rtbVar = g15Var.H0;
                    if (context2 != null) {
                        ky0 h = cn9.h(1, rtbVar, context2, false);
                        LinearLayout j3 = cn9.j(context2, 1);
                        j3.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        af0 af0Var3 = new af0(context2);
                        e5b.f1(af0Var3.getImageReceiver(), starGift, ds7.p2);
                        j3.addView(af0Var3, sye.t(ds7.p2, ds7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        ig4.w(textView3, wtb.j5, rtbVar, 1, 20.0f);
                        cn9.q(textView3, 17, null, 2131749907);
                        TextView m = np8.m(j3, textView3, sye.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(ol.o());
                        m.setGravity(17);
                        np8.x(m, wtb.q7, rtbVar, null, 2131749908);
                        j3.addView(m, sye.t(-1, -2, 17, 20, 0, 20, 4));
                        dpb dpbVar = new dpb(context2, rtbVar);
                        if (starGift.first_sale_date != 0) {
                            dpbVar.h(starGift.first_sale_date, of6.M0(2131749910, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            dpbVar.h(starGift.last_sale_date, of6.M0(2131749909, null));
                        }
                        dpbVar.g(of6.M0(2131749906, null), e5b.b1(false, "⭐️ ".concat(of6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            e5b.C0(dpbVar, i82, starGift, rtbVar);
                        }
                        j3.addView(dpbVar, sye.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        a61 a61Var = new a61(rtbVar, context2, true);
                        a61Var.i(of6.M0(2131747545, null), false, true);
                        j3.addView(a61Var, sye.o(-1, 48));
                        h.N = j3;
                        ky0[] ky0VarArr = {h};
                        ky0VarArr[0].R0 = false;
                        a61Var.setOnClickListener(new g5(ky0VarArr, (byte) 6));
                        ky0VarArr[0].F();
                        e S3 = LaunchActivity.S();
                        if (!ol.P1() && !ol.t1(S3)) {
                            ky0VarArr[0].U(S3);
                        }
                        ky0VarArr[0].show();
                    }
                }
            }
        });
        W0();
        this.P1.O(false);
        R0();
        if (nk0.a(i).c(j)) {
        }
        ds7.f(i).b(this, ds7.m5);
        ds7.f(i).b(this, ds7.G3);
        ds7.f(i).b(this, ds7.E0);
        ds7.f(i).b(this, ds7.J3);
        ds7.f(i).b(this, i6);
        this.k1.setTitle(E0());
        ds7.i(this.k1.getTitleTextView());
        ol.C2(this.k1);
        this.r1 = false;
        d25 d25Var2 = this.V0;
        ch0 ch0Var2 = new ch0(d25Var2, new k05(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.s2 = view4;
        frameLayout32.addView(view4, sye.e(-1, 0, 48));
        View view22 = this.s2;
        int i72 = this.s0;
        ol.w3(view22, i72, 0, i72, 0);
        View view32 = this.s2;
        view32.setBackground(ch0Var2.b(view32));
        this.t2 = new View(context);
        uoc uocVar3 = new uoc(-2, this.H0, context, true);
        this.v2 = uocVar3;
        uocVar3.r = 12;
        int i82 = wtb.z6;
        uocVar3.h(i82, wtb.G6, i82, wtb.i6, wtb.d6);
        uoc uocVar22 = this.v2;
        im0 im0Var2 = ch0Var2.c;
        gm0 c3 = im0Var2.c(uocVar22, null, false);
        c3.q(h0e.l(this.H0));
        c3.s(ol.M(20.0f));
        uocVar22.setBlurredBackground(c3);
        this.v2.setDelegate(new fj4((Object) this, (byte) 4));
        eu euVar3 = new eu(this, context, new TextPaint(1), (byte) 16);
        this.u2 = euVar3;
        euVar3.addView(this.v2, sye.e(-2, 40, 51));
        this.u2.setVisibility(8);
        frameLayout32.addView(this.u2, sye.e(-1, 40, 48));
        eu euVar22 = this.u2;
        int i92 = this.s0;
        ol.w3(euVar22, i92, 0, i92, 0);
        ara araVar3 = new ara(context, this.H0);
        this.q2 = araVar3;
        araVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.q2.setTitle(E0());
        this.q2.setTitlesAlpha(0.0f);
        this.q2.setActionBarMenuOnItemClick(new ep2(this, (byte) 20));
        ch0Var2.j(frameLayout32, this.j1, this.q2, this.H0);
        ara araVar22 = this.q2;
        int i102 = this.s0;
        ol.w3(araVar22, i102, 0, i102, 0);
        this.q2.setBackground(null);
        ai9 ai9Var2 = new ai9(i, this.H0, context);
        gm0 c22 = im0Var2.c(ai9Var2, null, false);
        c22.q(h0e.l(this.H0));
        c22.s(ol.M(23.0f));
        c22.r(ol.M(6.0f));
        ai9Var2.setBackground(c22);
        d5f.a(ai9Var2);
        ai9Var2.setOnClickListener(new tz4(this, frameLayout32, ai9Var2, (byte) 1));
        ai9Var2.setOnWidthChanged(new l05(this, (byte) 0));
        this.q2.addView(ai9Var2, sye.e(-2, 58, 5));
        d25Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.O1, 0, true, new yw4((Object) this, (byte) 3), this.H0);
        this.P1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        return this.T1 ? of6.M0(2131749877, null) : sx3.m(of6.a0(null, null, 2131749786, this.U1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // lz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        ara araVar = this.q2;
        if (araVar == null) {
            return;
        }
        int i2 = ol.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        araVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / ol.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.p2 ? this.n2 : this.o2;
        float f4 = Float.NaN;
        lc9 lc9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != lc9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == lc9Var) {
                f = lc9Var.getY() + height;
                this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = ol.M(6.0f) + currentActionBarHeight + i2;
                z = this.x2;
                eu euVar = this.u2;
                if (z) {
                    euVar.setVisibility(8);
                } else {
                    View view3 = this.t2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == lc9Var) {
                        lc9Var.getClass();
                        this.y2 = RecyclerView.S(view4);
                        f4 = lc9Var.getY() + view4.getY() + ol.M(6.0f);
                    }
                    float h = ch0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = lc9Var.getChildCount() > 0 ? lc9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.y2 < 0 || RecyclerView.S(childAt) <= this.y2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    euVar.setTranslationY(max2);
                    euVar.setVisibility(0);
                    M = Math.max(M, Math.round(((ol.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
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
        M = ol.M(6.0f) + currentActionBarHeight + i2;
        z = this.x2;
        eu euVar2 = this.u2;
        if (z) {
        }
        view = this.s2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // lz0
    public final void R0() {
        super.R0();
        ara araVar = this.q2;
        if (araVar != null) {
            araVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, kfc kfcVar) {
        boolean z;
        boolean z2;
        long j;
        s2b s2bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        uoc uocVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        s2b s2bVar2;
        s2b s2bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.x2 = false;
        this.p2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(bec.k(this.V1));
            this.p2 = true;
            arrayList.add(bec.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                bec q = bec.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                bec q2 = bec.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                bec q3 = bec.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = z05.b;
                    bec L = bec.L(z05.class);
                    L.v = 1;
                    L.H = (xz4) obj;
                    arrayList.add(L);
                }
            }
            z = true;
        }
        b3b v = b3b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new zm1(this, b)).collect(Collectors.toCollection(new an1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new lh(b2)).collect(Collectors.toCollection(new an1((byte) 0)));
        }
        if (this.S1 != xgc.h(this.O1).e() && (s2bVar3 = this.d2) != null) {
            ArrayList arrayList5 = s2bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !fy7.n(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (yg7.s1(this.O1).l4.H2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (s2bVar2 = this.d2) == null || s2bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(bec.E(ol.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(bec.E(ol.M(16.0f)));
        } else {
            arrayList.add(bec.k(this.V1));
        }
        arrayList.add(bec.k(this.X1));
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
            arrayList6.add(of6.M0(2131749888, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(of6.M0(2131749884, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(of6.M0(2131749887, null));
        if (this.j2 && !this.k2) {
            this.k2 = true;
            this.h2 = this.g2;
        }
        arrayList.add(bec.n(this.t2, 52));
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
                    uocVar = this.v2;
                    if (i5 >= size3) {
                        break;
                    }
                    uocVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                uocVar.y.f();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !fy7.n(starGift3)) {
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
                    bec i11 = z05.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(z05.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (s2bVar = this.d2) != null && !s2bVar.j) {
            s2bVar.a();
            bec q4 = bec.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            bec q5 = bec.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            bec q6 = bec.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            bec q7 = bec.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            bec q8 = bec.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            bec q9 = bec.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(bec.E(ol.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            lc9 lc9Var = this.j1;
            if (i >= lc9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? lc9Var.getHeight() : f;
            }
            View childAt = lc9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return lc9Var.getY() + childAt.getY();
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
                    xz4 xz4Var = new xz4(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(xz4Var);
                    if (d21.b()) {
                        if (xz4Var.f() > j) {
                            j = xz4Var.f();
                        }
                    } else if (xz4Var.h() != null && aj0.h().j()) {
                        j5 j5Var = new j5();
                        j5Var.b = "inapp";
                        j5Var.a = xz4Var.h();
                        arrayList2.add(j5Var.a());
                    }
                }
            }
            if (d21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xz4) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                aj0.h().o(arrayList2, new k05(this));
            }
        }
        if (arrayList.isEmpty()) {
            lo0.l(this.O1, null, new l05(this, b));
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if (i == ds7.m5) {
            W0();
            return;
        }
        if (i == ds7.G3) {
            kfc kfcVar2 = this.P1;
            if (kfcVar2 != null) {
                kfcVar2.O(true);
                return;
            }
            return;
        }
        if (i != ds7.E0) {
            if (i != ds7.J3) {
                if (i == ds7.H3 && objArr[1] == this.d2 && (kfcVar = this.P1) != null) {
                    kfcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new b41(this.c, this.H0).s(starGift.sticker, of6.M0(2131749905, null), ol.T2(of6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            kfc kfcVar3 = this.P1;
            if (kfcVar3 != null) {
                kfcVar3.O(true);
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
            TLRPC.UserFull Y1 = yg7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == xgc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    z00.v(of6.a0(null, null, 2131743383, uh3.s(j)), b41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            kfc kfcVar4 = this.P1;
            if (kfcVar4 != null) {
                kfcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            kfc kfcVar5 = this.P1;
            if (kfcVar5 != null) {
                kfcVar5.O(true);
            }
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        ds7.f(i).n(this, ds7.m5);
        ds7.f(i).n(this, ds7.G3);
        ds7.f(i).n(this, ds7.E0);
        ds7.f(i).n(this, ds7.J3);
        ds7.f(i).n(this, ds7.H3);
    }

    @Override // ky0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (yg7.s1(i).w2()) {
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
            z00.v(of6.a0(null, null, 2131743383, uh3.s(this.S1)), b41.b0(S), R.raw.error, 36);
        }
    }

    public g15(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
