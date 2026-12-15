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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n35 extends wz0 implements kv7 {
    public s45 A2;
    public boolean B2;
    public final int O1;
    public kjc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ma4 Y1;
    public final z25 Z1;
    public final k31 a2;
    public final k31 b2;
    public final ArrayList c2;
    public final r6b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public l8b m2;
    public final dd6 n2;
    public final TextView o2;
    public final TextView p2;
    public boolean q2;
    public final yua r2;
    public final on0 s2;
    public final View t2;
    public final View u2;
    public final j7a v2;
    public final usc w2;
    public final ArrayList x2;
    public boolean y2;
    public int z2;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n35(final Context context, final int i, final long j, List list, final qmc qmcVar) {
        super(context, null, false, false, null);
        String str;
        int i2;
        int i3;
        int i4;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        s25 s25Var = new s25(this);
        f73 f73Var = f73.h;
        this.s2 = new on0(0, s25Var, f73Var, 320L, false);
        this.x2 = new ArrayList();
        this.z2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = wkc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i5 = vxb.V5;
        p0(i5);
        I(i5);
        this.d2 = a7b.v(i, false).D(wkc.h(i).e(), true);
        a7b.v(i, false).U();
        mf0 mf0Var = new mf0(context);
        mf0Var.setImportantForAccessibility(2);
        ad0 ad0Var = new ad0((rxb) null);
        if (j > 0) {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
            str = klc.l(X1);
            this.U1 = str;
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            TLRPC.UserFull Y1 = ij7.s1(i).Y1(j);
            this.R1 = (j == wkc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                ij7.s1(i).f3(X1, 0, true, null);
            }
        } else {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.U1 = str;
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        this.q1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.V1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        l8b l8bVar = new l8b(context, 70, 0);
        this.m2 = l8bVar;
        b6Var.addView(l8bVar, x2f.c(-1.0f, -1));
        mf0Var.setRoundRadius(bm.M(42.0f));
        b6Var.addView(mf0Var, x2f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        h9f.a(mf0Var);
        mf0Var.setOnClickListener(new wz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, x2f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.o2 = textView;
        zu2.r(textView, 1, 20.0f);
        int i6 = vxb.d5;
        xyb.X(textView, i6, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, x2f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(sm5.a(textView.getText(), textView.getPaint()));
        dd6 dd6Var = new dd6(context, this.H0);
        int i7 = vxb.Rc;
        xyb.G(dd6Var, i7, this.H0);
        dd6Var.setTextSize(1, 14.0f);
        xyb.X(dd6Var, i6, this.H0);
        dd6Var.setGravity(17);
        dd6Var.setLineSpacing(bm.M(2.33f), 1.0f);
        linearLayout.addView(dd6Var, x2f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(fi6.M0(2131750023, null));
        dd6Var.setText(TextUtils.concat(bm.V2(fi6.a0(null, null, 2131750022, str)), " ", bm.G2(bm.l2(fi6.M0(2131750021, null), new cp3((byte) 8)), true)));
        dd6Var.setMaxWidth(sm5.a(dd6Var.getText(), dd6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.p2 = textView2;
        zu2.r(textView2, 1, 20.0f);
        xyb.X(textView2, i6, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, x2f.t(-1, -2, 1, 4, 0, 4, 0));
        k31 k31Var = new k31(context, this.H0, (byte) 3);
        this.a2 = k31Var;
        xyb.G(k31Var, i7, this.H0);
        k31Var.setTextSize(1, 14.0f);
        xyb.X(k31Var, i6, this.H0);
        k31Var.setGravity(17);
        boolean z2 = z;
        k31 k31Var2 = new k31(context, this.H0, (byte) 4);
        this.b2 = k31Var2;
        xyb.G(k31Var2, i7, this.H0);
        k31Var2.setTextSize(1, 14.0f);
        xyb.X(k31Var2, i6, this.H0);
        k31Var2.setGravity(17);
        k31Var2.setAlpha(0.0f);
        k31Var2.setScaleX(0.85f);
        k31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(k31Var, x2f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(k31Var2, x2f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(fi6.M0(j < 0 ? 2131749902 : z2 ? 2131749893 : 2131749903, null));
        byte b = 9;
        int i8 = ov7.J3;
        if (z2) {
            linearLayout2.addView(frameLayout2, x2f.t(-2, -2, 1, 0, 9, 0, 4));
            dd6 dd6Var2 = new dd6(context, this.H0);
            xyb.G(dd6Var2, i7, this.H0);
            dd6Var2.setTextSize(1, 14.0f);
            xyb.X(dd6Var2, i6, this.H0);
            dd6Var2.setGravity(17);
            linearLayout2.addView(dd6Var2, x2f.t(-2, -2, 1, 26, 4, 26, 6));
            k31Var.setText(fi6.M0(2131749892, null));
            dd6Var2.setText(fi6.M0(2131749891, null));
            this.n2 = dd6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, x2f.t(-1, -2, 1, 0, 9, 0, 6));
                r6b D = a7b.v(i, false).D(j, true);
                i2 = i8;
                i3 = 8;
                qg7 qg7Var = new qg7((Object) this, (Object) D, j, (Object) qmcVar, (Object) context, (byte) 7);
                qg7Var.run();
                k31Var.addOnAttachStateChangeListener(new id(qg7Var, b));
                i4 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                ov7.f(i).h(k31Var, i2, new tx1((Object) D, (Object) qg7Var, (byte) 25));
                ma4 ma4Var = new ma4(i4, false);
                this.Y1 = ma4Var;
                ma4Var.O = new is1(this, (byte) 7);
                this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(ma4Var);
                this.j1.setSelectorType(9);
                this.j1.setSelectorDrawableColor(0);
                z25 z25Var = new z25();
                this.Z1 = z25Var;
                z25Var.C = false;
                z25Var.m = false;
                z25Var.n(350L);
                z25Var.o(f73Var);
                z25Var.D = (byte) 40;
                this.j1.setItemAnimator(z25Var);
                this.j1.setOnItemClickListener(new of9() { // from class: x25
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // of9
                    public final void c(int i9, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        n35 n35Var = n35.this;
                        my0 my0Var = n35Var.c;
                        byte b2 = 1;
                        zhc G = n35Var.P1.G(i9 - 1);
                        if (G == null || !G.J(g35.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof f25;
                        Context context2 = context;
                        int i10 = i;
                        qmc qmcVar2 = qmcVar;
                        int i11 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new a35(n35Var, context2, i10, (f25) obj, n35Var.S1, new t25(n35Var, qmcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            r6b r6bVar = n35Var.d2;
                            long j2 = j;
                            if (r6bVar != null && n35Var.h2 == n35Var.f2) {
                                ArrayList arrayList = r6bVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i11 >= size) {
                                        savedStarGift = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i11);
                                    i11++;
                                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                                    if (savedStarGift2.gift.id == starGift.id) {
                                        savedStarGift = savedStarGift2;
                                        break;
                                    }
                                }
                                if (savedStarGift == null || s18.p(savedStarGift.gift)) {
                                    return;
                                }
                                b35 b35Var = new b35(n35Var, n35Var.getContext(), i10, wkc.h(i10).e(), n35Var.H0);
                                b35Var.j2(savedStarGift, null);
                                b35Var.Z1(j2, new qec((Object) n35Var, (Object) b35Var, j2, (Object) qmcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    kh0 kh0Var = new kh0();
                                    kh0Var.a = true;
                                    kh0Var.e = true;
                                    c35 c35Var = new c35(j2, starGift.title, starGift.id, n35Var.H0, my0Var.getViewTreeObserver(), new u25());
                                    c35Var.f = new tx1((Object) n35Var, (Object) qmcVar2, (byte) 24);
                                    S.showAsSheet(c35Var, kh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                p00.U0(context2, n35Var.H0, i10, j2, starGift.id, new t25(n35Var, qmcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new m41(my0Var, n35Var.H0).R(starGift.getDocument(), bm.V2(fi6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                xd7 xd7Var = new xd7((Object) n35Var, (Object) context2, i10, (Object) starGift, (Object) qmcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i10).getCurrentTime()) {
                                    de deVar = new de(3, null, n35Var.getContext());
                                    deVar.r(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i10).sendRequest(checkcansendgift, new jv0((Object) n35Var, (Object) deVar, (Object) xd7Var, (Object) qmcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || wkc.h(i10).p()) {
                                    xd7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    bu8 bu8Var = new bu8(S2, i10, null, null, starGift, n35Var.H0);
                                    mf0 mf0Var2 = new mf0(n35Var.getContext());
                                    om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                                    mf0Var2.setImageDrawable(omVar);
                                    mf0Var2.addOnAttachStateChangeListener(new nq1(omVar, (byte) 1));
                                    omVar.i(starGift.getDocument(), false);
                                    bu8Var.s2 = mf0Var2;
                                    bu8Var.show();
                                    omVar.f();
                                    return;
                                }
                                return;
                            }
                            rxb rxbVar = n35Var.H0;
                            if (context2 != null) {
                                vy0 g = ms9.g(1, rxbVar, context2, false);
                                LinearLayout i12 = ms9.i(context2, 1);
                                i12.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                                i12.setClipChildren(false);
                                i12.setClipToPadding(false);
                                mf0 mf0Var3 = new mf0(context2);
                                g9b.g1(mf0Var3.getImageReceiver(), starGift, ov7.p2);
                                i12.addView(mf0Var3, x2f.t(ov7.p2, ov7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                zu2.s(textView3, vxb.d5, rxbVar, 1, 20.0f);
                                ms9.p(textView3, 17, null, 2131749906);
                                TextView m = zs8.m(i12, textView3, x2f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(bm.o());
                                m.setGravity(17);
                                zs8.y(m, vxb.k7, rxbVar, null, 2131749907);
                                i12.addView(m, x2f.t(-1, -2, 17, 20, 0, 20, 4));
                                ctb ctbVar = new ctb(context2, rxbVar);
                                if (starGift.first_sale_date != 0) {
                                    ctbVar.h(starGift.first_sale_date, fi6.M0(2131749909, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    ctbVar.h(starGift.last_sale_date, fi6.M0(2131749908, null));
                                }
                                ctbVar.g(fi6.M0(2131749905, null), g9b.c1(false, "⭐️ ".concat(fi6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    g9b.D0(ctbVar, i10, starGift, rxbVar);
                                }
                                i12.addView(ctbVar, x2f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                o61 o61Var = new o61(rxbVar, context2, true);
                                o61Var.i(fi6.M0(2131747473, null), false, true);
                                i12.addView(o61Var, x2f.o(-1, 48));
                                g.N = i12;
                                vy0[] vy0VarArr = {g};
                                vy0VarArr[0].R0 = false;
                                o61Var.setOnClickListener(new g5(vy0VarArr, (byte) 6));
                                vy0VarArr[0].G();
                                e S3 = LaunchActivity.S();
                                if (!bm.R1() && !bm.v1(S3)) {
                                    vy0VarArr[0].U(S3);
                                }
                                vy0VarArr[0].show();
                            }
                        }
                    }
                });
                W0();
                this.P1.O(false);
                R0();
                if (zk0.a(i).c(j)) {
                    V0(true);
                }
                ov7.f(i).b(this, ov7.o5);
                ov7.f(i).b(this, ov7.I3);
                ov7.f(i).b(this, ov7.G0);
                ov7.f(i).b(this, ov7.L3);
                ov7.f(i).b(this, i2);
                this.k1.setTitle(E0());
                ov7.i(this.k1.getTitleTextView());
                bm.E2(this.k1);
                this.r1 = false;
                j45 j45Var = this.V0;
                oh0 oh0Var = new oh0(j45Var, new s25(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.t2 = view;
                frameLayout3.addView(view, x2f.e(-1, 0, 48));
                View view2 = this.t2;
                int i9 = this.s0;
                bm.y3(view2, i9, 0, i9, 0);
                View view3 = this.t2;
                view3.setBackground(oh0Var.b(view3));
                this.u2 = new View(context);
                usc uscVar = new usc(-2, this.H0, context, true);
                this.w2 = uscVar;
                uscVar.r = 12;
                int i10 = vxb.t6;
                uscVar.i(i10, vxb.A6, i10, vxb.c6, vxb.X5);
                usc uscVar2 = this.w2;
                tm0 tm0Var = oh0Var.c;
                rm0 c = tm0Var.c(uscVar2, null, false);
                c.q(g4e.l(this.H0));
                c.s(bm.M(20.0f));
                c.r(bm.M(6.0f));
                uscVar2.setBlurredBackground(c);
                this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
                this.w2.setDelegate(new vl4((Object) this, (byte) 5));
                j7a j7aVar = new j7a(this, context, new TextPaint(1), (byte) 17);
                this.v2 = j7aVar;
                j7aVar.addView(this.w2, x2f.e(-2, 52, 51));
                this.v2.setVisibility(i3);
                frameLayout3.addView(this.v2, x2f.e(-1, 52, 48));
                j7a j7aVar2 = this.v2;
                int i11 = this.s0;
                bm.y3(j7aVar2, i11, 0, i11, 0);
                yua yuaVar = new yua(context, this.H0);
                this.r2 = yuaVar;
                yuaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.r2.setTitle(E0());
                this.r2.setTitlesAlpha(0.0f);
                this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
                oh0Var.j(frameLayout3, this.j1, this.r2, this.H0);
                yua yuaVar2 = this.r2;
                int i12 = this.s0;
                bm.y3(yuaVar2, i12, 0, i12, 0);
                this.r2.setBackground(null);
                jl9 jl9Var = new jl9(i, this.H0, context);
                rm0 c2 = tm0Var.c(jl9Var, null, false);
                c2.q(g4e.l(this.H0));
                c2.s(bm.M(23.0f));
                c2.r(bm.M(6.0f));
                jl9Var.setBackground(c2);
                h9f.a(jl9Var);
                jl9Var.setOnClickListener(new rx4(this, frameLayout3, jl9Var, (byte) 2));
                this.r2.addView(jl9Var, x2f.e(-2, 58, 5));
                j45Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, x2f.t(-2, -2, 1, 0, 9, 0, 4));
            ov7.i(k31Var);
            k31Var.setText(oy3.m(bm.V2(fi6.a0(null, null, 2131749901, str)), k31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i8;
        i4 = 3;
        i3 = 8;
        ma4 ma4Var2 = new ma4(i4, false);
        this.Y1 = ma4Var2;
        ma4Var2.O = new is1(this, (byte) 7);
        this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(ma4Var2);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        z25 z25Var2 = new z25();
        this.Z1 = z25Var2;
        z25Var2.C = false;
        z25Var2.m = false;
        z25Var2.n(350L);
        z25Var2.o(f73Var);
        z25Var2.D = (byte) 40;
        this.j1.setItemAnimator(z25Var2);
        this.j1.setOnItemClickListener(new of9() { // from class: x25
            /* JADX WARN: Multi-variable type inference failed */
            @Override // of9
            public final void c(int i92, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                n35 n35Var = n35.this;
                my0 my0Var = n35Var.c;
                byte b2 = 1;
                zhc G = n35Var.P1.G(i92 - 1);
                if (G == null || !G.J(g35.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof f25;
                Context context2 = context;
                int i102 = i;
                qmc qmcVar2 = qmcVar;
                int i112 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new a35(n35Var, context2, i102, (f25) obj, n35Var.S1, new t25(n35Var, qmcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    r6b r6bVar = n35Var.d2;
                    long j2 = j;
                    if (r6bVar != null && n35Var.h2 == n35Var.f2) {
                        ArrayList arrayList = r6bVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i112 >= size) {
                                savedStarGift = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i112);
                            i112++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift2.gift.id == starGift.id) {
                                savedStarGift = savedStarGift2;
                                break;
                            }
                        }
                        if (savedStarGift == null || s18.p(savedStarGift.gift)) {
                            return;
                        }
                        b35 b35Var = new b35(n35Var, n35Var.getContext(), i102, wkc.h(i102).e(), n35Var.H0);
                        b35Var.j2(savedStarGift, null);
                        b35Var.Z1(j2, new qec((Object) n35Var, (Object) b35Var, j2, (Object) qmcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            kh0 kh0Var = new kh0();
                            kh0Var.a = true;
                            kh0Var.e = true;
                            c35 c35Var = new c35(j2, starGift.title, starGift.id, n35Var.H0, my0Var.getViewTreeObserver(), new u25());
                            c35Var.f = new tx1((Object) n35Var, (Object) qmcVar2, (byte) 24);
                            S.showAsSheet(c35Var, kh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        p00.U0(context2, n35Var.H0, i102, j2, starGift.id, new t25(n35Var, qmcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new m41(my0Var, n35Var.H0).R(starGift.getDocument(), bm.V2(fi6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        xd7 xd7Var = new xd7((Object) n35Var, (Object) context2, i102, (Object) starGift, (Object) qmcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i102).getCurrentTime()) {
                            de deVar = new de(3, null, n35Var.getContext());
                            deVar.r(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i102).sendRequest(checkcansendgift, new jv0((Object) n35Var, (Object) deVar, (Object) xd7Var, (Object) qmcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || wkc.h(i102).p()) {
                            xd7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            bu8 bu8Var = new bu8(S2, i102, null, null, starGift, n35Var.H0);
                            mf0 mf0Var2 = new mf0(n35Var.getContext());
                            om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                            mf0Var2.setImageDrawable(omVar);
                            mf0Var2.addOnAttachStateChangeListener(new nq1(omVar, (byte) 1));
                            omVar.i(starGift.getDocument(), false);
                            bu8Var.s2 = mf0Var2;
                            bu8Var.show();
                            omVar.f();
                            return;
                        }
                        return;
                    }
                    rxb rxbVar = n35Var.H0;
                    if (context2 != null) {
                        vy0 g = ms9.g(1, rxbVar, context2, false);
                        LinearLayout i122 = ms9.i(context2, 1);
                        i122.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        i122.setClipChildren(false);
                        i122.setClipToPadding(false);
                        mf0 mf0Var3 = new mf0(context2);
                        g9b.g1(mf0Var3.getImageReceiver(), starGift, ov7.p2);
                        i122.addView(mf0Var3, x2f.t(ov7.p2, ov7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        zu2.s(textView3, vxb.d5, rxbVar, 1, 20.0f);
                        ms9.p(textView3, 17, null, 2131749906);
                        TextView m = zs8.m(i122, textView3, x2f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(bm.o());
                        m.setGravity(17);
                        zs8.y(m, vxb.k7, rxbVar, null, 2131749907);
                        i122.addView(m, x2f.t(-1, -2, 17, 20, 0, 20, 4));
                        ctb ctbVar = new ctb(context2, rxbVar);
                        if (starGift.first_sale_date != 0) {
                            ctbVar.h(starGift.first_sale_date, fi6.M0(2131749909, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            ctbVar.h(starGift.last_sale_date, fi6.M0(2131749908, null));
                        }
                        ctbVar.g(fi6.M0(2131749905, null), g9b.c1(false, "⭐️ ".concat(fi6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            g9b.D0(ctbVar, i102, starGift, rxbVar);
                        }
                        i122.addView(ctbVar, x2f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        o61 o61Var = new o61(rxbVar, context2, true);
                        o61Var.i(fi6.M0(2131747473, null), false, true);
                        i122.addView(o61Var, x2f.o(-1, 48));
                        g.N = i122;
                        vy0[] vy0VarArr = {g};
                        vy0VarArr[0].R0 = false;
                        o61Var.setOnClickListener(new g5(vy0VarArr, (byte) 6));
                        vy0VarArr[0].G();
                        e S3 = LaunchActivity.S();
                        if (!bm.R1() && !bm.v1(S3)) {
                            vy0VarArr[0].U(S3);
                        }
                        vy0VarArr[0].show();
                    }
                }
            }
        });
        W0();
        this.P1.O(false);
        R0();
        if (zk0.a(i).c(j)) {
        }
        ov7.f(i).b(this, ov7.o5);
        ov7.f(i).b(this, ov7.I3);
        ov7.f(i).b(this, ov7.G0);
        ov7.f(i).b(this, ov7.L3);
        ov7.f(i).b(this, i2);
        this.k1.setTitle(E0());
        ov7.i(this.k1.getTitleTextView());
        bm.E2(this.k1);
        this.r1 = false;
        j45 j45Var2 = this.V0;
        oh0 oh0Var2 = new oh0(j45Var2, new s25(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.t2 = view4;
        frameLayout32.addView(view4, x2f.e(-1, 0, 48));
        View view22 = this.t2;
        int i92 = this.s0;
        bm.y3(view22, i92, 0, i92, 0);
        View view32 = this.t2;
        view32.setBackground(oh0Var2.b(view32));
        this.u2 = new View(context);
        usc uscVar3 = new usc(-2, this.H0, context, true);
        this.w2 = uscVar3;
        uscVar3.r = 12;
        int i102 = vxb.t6;
        uscVar3.i(i102, vxb.A6, i102, vxb.c6, vxb.X5);
        usc uscVar22 = this.w2;
        tm0 tm0Var2 = oh0Var2.c;
        rm0 c3 = tm0Var2.c(uscVar22, null, false);
        c3.q(g4e.l(this.H0));
        c3.s(bm.M(20.0f));
        c3.r(bm.M(6.0f));
        uscVar22.setBlurredBackground(c3);
        this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        this.w2.setDelegate(new vl4((Object) this, (byte) 5));
        j7a j7aVar3 = new j7a(this, context, new TextPaint(1), (byte) 17);
        this.v2 = j7aVar3;
        j7aVar3.addView(this.w2, x2f.e(-2, 52, 51));
        this.v2.setVisibility(i3);
        frameLayout32.addView(this.v2, x2f.e(-1, 52, 48));
        j7a j7aVar22 = this.v2;
        int i112 = this.s0;
        bm.y3(j7aVar22, i112, 0, i112, 0);
        yua yuaVar3 = new yua(context, this.H0);
        this.r2 = yuaVar3;
        yuaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.r2.setTitle(E0());
        this.r2.setTitlesAlpha(0.0f);
        this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
        oh0Var2.j(frameLayout32, this.j1, this.r2, this.H0);
        yua yuaVar22 = this.r2;
        int i122 = this.s0;
        bm.y3(yuaVar22, i122, 0, i122, 0);
        this.r2.setBackground(null);
        jl9 jl9Var2 = new jl9(i, this.H0, context);
        rm0 c22 = tm0Var2.c(jl9Var2, null, false);
        c22.q(g4e.l(this.H0));
        c22.s(bm.M(23.0f));
        c22.r(bm.M(6.0f));
        jl9Var2.setBackground(c22);
        h9f.a(jl9Var2);
        jl9Var2.setOnClickListener(new rx4(this, frameLayout32, jl9Var2, (byte) 2));
        this.r2.addView(jl9Var2, x2f.e(-2, 58, 5));
        j45Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.O1, 0, true, new ey4((Object) this, (byte) 3), this.H0);
        this.P1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.T1 ? fi6.M0(2131749876, null) : oy3.m(fi6.a0(null, null, 2131749785, this.U1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // wz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        yua yuaVar = this.r2;
        if (yuaVar == null) {
            return;
        }
        int i2 = bm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        yuaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / bm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.q2 ? this.o2 : this.p2;
        float f4 = Float.NaN;
        ag9 ag9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != ag9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == ag9Var) {
                f = ag9Var.getY() + height;
                this.s2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = bm.M(6.0f) + currentActionBarHeight + i2;
                z = this.y2;
                j7a j7aVar = this.v2;
                if (z) {
                    j7aVar.setVisibility(8);
                } else {
                    View view3 = this.u2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == ag9Var) {
                        ag9Var.getClass();
                        this.z2 = RecyclerView.T(view4);
                        f4 = ag9Var.getY() + view4.getY() + bm.M(6.0f);
                    }
                    float h = oh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = ag9Var.getChildCount() > 0 ? ag9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.z2 < 0 || RecyclerView.T(childAt) <= this.z2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    j7aVar.setTranslationY(max2 - bm.M(6.0f));
                    j7aVar.setVisibility(0);
                    M = Math.max(M, Math.round(((bm.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
                }
                view = this.t2;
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
        this.s2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
        M = bm.M(6.0f) + currentActionBarHeight + i2;
        z = this.y2;
        j7a j7aVar2 = this.v2;
        if (z) {
        }
        view = this.t2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // wz0
    public final void R0() {
        super.R0();
        yua yuaVar = this.r2;
        if (yuaVar != null) {
            yuaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, kjc kjcVar) {
        boolean z;
        boolean z2;
        long j;
        r6b r6bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        usc uscVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        r6b r6bVar2;
        r6b r6bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.y2 = false;
        this.q2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(zhc.k(this.V1));
            this.q2 = true;
            arrayList.add(zhc.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                zhc q = zhc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                zhc q2 = zhc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                zhc q3 = zhc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = g35.b;
                    zhc M = zhc.M(g35.class);
                    M.v = 1;
                    M.H = (f25) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        a7b v = a7b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new gn1(this, b)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yh(b2)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        if (this.S1 != wkc.h(this.O1).e() && (r6bVar3 = this.d2) != null) {
            ArrayList arrayList5 = r6bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !s18.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (ij7.s1(this.O1).n4.G2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (r6bVar2 = this.d2) == null || r6bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(zhc.F(bm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(zhc.F(bm.M(16.0f)));
        } else {
            arrayList.add(zhc.k(this.V1));
        }
        arrayList.add(zhc.k(this.X1));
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
            arrayList6.add(fi6.M0(2131749887, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(fi6.M0(2131749883, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(fi6.M0(2131749886, null));
        if ((this.j2 || this.l2) && !this.k2) {
            this.h2 = this.g2;
        }
        arrayList.add(zhc.n(this.u2, 52));
        this.y2 = true;
        ArrayList arrayList7 = this.x2;
        if (this.w2 != null) {
            if (!arrayList7.equals(arrayList6)) {
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                this.w2.d();
                int i5 = 0;
                while (true) {
                    int size3 = arrayList6.size();
                    uscVar = this.w2;
                    if (i5 >= size3) {
                        break;
                    }
                    uscVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                uscVar.b();
                this.v2.requestLayout();
            }
            int currentTabId = this.w2.getCurrentTabId();
            int i6 = this.h2;
            if (currentTabId != i6) {
                this.w2.h(1.0f, i6);
            }
        }
        boolean z3 = this.h2 == this.g2 && !this.T1 && this.S1 >= 0;
        if (z3 == this.B2) {
            j = 0;
        } else {
            this.B2 = z3;
            j = 0;
            ViewPropertyAnimator duration = this.a2.animate().alpha(!z3 ? 1.0f : 0.0f).scaleX(!z3 ? 1.0f : 0.85f).scaleY(!z3 ? 1.0f : 0.85f).setDuration(380L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(f73Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !s18.p(starGift3)) {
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
                    zhc i11 = g35.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(g35.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (r6bVar = this.d2) != null && !r6bVar.j) {
            r6bVar.a();
            zhc q4 = zhc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zhc q5 = zhc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zhc q6 = zhc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            zhc q7 = zhc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            zhc q8 = zhc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            zhc q9 = zhc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(zhc.F(bm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            ag9 ag9Var = this.j1;
            if (i >= ag9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? ag9Var.getHeight() : f;
            }
            View childAt = ag9Var.getChildAt(i);
            int T = RecyclerView.T(childAt);
            if (T == 1) {
                return ag9Var.getY() + childAt.getY();
            }
            if (T > 1) {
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
                    f25 f25Var = new f25(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(f25Var);
                    if (o21.b()) {
                        if (f25Var.f() > j) {
                            j = f25Var.f();
                        }
                    } else if (f25Var.h() != null && mj0.h().j()) {
                        s33 s33Var = new s33();
                        s33Var.b = "inapp";
                        s33Var.a = f25Var.h();
                        arrayList2.add(s33Var.a());
                    }
                }
            }
            if (o21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((f25) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                mj0.h().o(arrayList2, new s25(this));
            }
        }
        if (arrayList.isEmpty()) {
            xo0.l(this.O1, null, new sm3(this, (byte) 12));
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kjc kjcVar;
        if (i == ov7.o5) {
            W0();
            return;
        }
        if (i == ov7.I3) {
            kjc kjcVar2 = this.P1;
            if (kjcVar2 != null) {
                kjcVar2.O(true);
                return;
            }
            return;
        }
        if (i != ov7.G0) {
            if (i != ov7.L3) {
                if (i == ov7.J3 && objArr[1] == this.d2 && (kjcVar = this.P1) != null) {
                    kjcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new m41(this.c, this.H0).s(starGift.sticker, fi6.M0(2131749904, null), bm.V2(fi6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            kjc kjcVar3 = this.P1;
            if (kjcVar3 != null) {
                kjcVar3.O(true);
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
            TLRPC.UserFull Y1 = ij7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == wkc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    o40.w(fi6.a0(null, null, 2131743300, ri3.s(j)), m41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            kjc kjcVar4 = this.P1;
            if (kjcVar4 != null) {
                kjcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            kjc kjcVar5 = this.P1;
            if (kjcVar5 != null) {
                kjcVar5.O(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        ov7.f(i).n(this, ov7.o5);
        ov7.f(i).n(this, ov7.I3);
        ov7.f(i).n(this, ov7.G0);
        ov7.f(i).n(this, ov7.L3);
        ov7.f(i).n(this, ov7.J3);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (ij7.s1(i).x2()) {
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
            o40.w(fi6.a0(null, null, 2131743300, ri3.s(this.S1)), m41.b0(S), R.raw.error, 36);
        }
    }

    public n35(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
