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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s35 extends wz0 implements qv7 {
    public x45 A2;
    public boolean B2;
    public final int O1;
    public vjc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final pa4 Y1;
    public final e35 Z1;
    public final k31 a2;
    public final k31 b2;
    public final ArrayList c2;
    public final x6b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public s8b m2;
    public final id6 n2;
    public final TextView o2;
    public final TextView p2;
    public boolean q2;
    public final eva r2;
    public final on0 s2;
    public final View t2;
    public final View u2;
    public final p7a v2;
    public final gtc w2;
    public final ArrayList x2;
    public boolean y2;
    public int z2;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s35(final Context context, final int i, final long j, List list, final cnc cncVar) {
        super(context, null, false, false, null);
        String str;
        int i2;
        int i3;
        int i4;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        x25 x25Var = new x25(this);
        f73 f73Var = f73.h;
        this.s2 = new on0(0, x25Var, f73Var, 320L, false);
        this.x2 = new ArrayList();
        this.z2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = ilc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i5 = gyb.V5;
        p0(i5);
        I(i5);
        this.d2 = g7b.v(i, false).D(ilc.h(i).e(), true);
        g7b.v(i, false).U();
        mf0 mf0Var = new mf0(context);
        mf0Var.setImportantForAccessibility(2);
        ad0 ad0Var = new ad0((cyb) null);
        if (j > 0) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j));
            str = wlc.l(X1);
            this.U1 = str;
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            TLRPC.UserFull Y1 = oj7.s1(i).Y1(j);
            this.R1 = (j == ilc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                oj7.s1(i).f3(X1, 0, true, null);
            }
        } else {
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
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
        s8b s8bVar = new s8b(context, 70, 0);
        this.m2 = s8bVar;
        b6Var.addView(s8bVar, l3f.c(-1.0f, -1));
        mf0Var.setRoundRadius(bm.M(42.0f));
        b6Var.addView(mf0Var, l3f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        v9f.a(mf0Var);
        mf0Var.setOnClickListener(new wz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, l3f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.o2 = textView;
        zu2.r(textView, 1, 20.0f);
        int i6 = gyb.d5;
        izb.X(textView, i6, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, l3f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(xm5.a(textView.getText(), textView.getPaint()));
        id6 id6Var = new id6(context, this.H0);
        int i7 = gyb.Rc;
        izb.G(id6Var, i7, this.H0);
        id6Var.setTextSize(1, 14.0f);
        izb.X(id6Var, i6, this.H0);
        id6Var.setGravity(17);
        id6Var.setLineSpacing(bm.M(2.33f), 1.0f);
        linearLayout.addView(id6Var, l3f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(ki6.M0(2131750023, null));
        id6Var.setText(TextUtils.concat(bm.V2(ki6.a0(null, null, 2131750022, str)), " ", bm.G2(bm.l2(ki6.M0(2131750021, null), new fp3((byte) 8)), true)));
        id6Var.setMaxWidth(xm5.a(id6Var.getText(), id6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.p2 = textView2;
        zu2.r(textView2, 1, 20.0f);
        izb.X(textView2, i6, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, l3f.t(-1, -2, 1, 4, 0, 4, 0));
        k31 k31Var = new k31(context, this.H0, (byte) 3);
        this.a2 = k31Var;
        izb.G(k31Var, i7, this.H0);
        k31Var.setTextSize(1, 14.0f);
        izb.X(k31Var, i6, this.H0);
        k31Var.setGravity(17);
        boolean z2 = z;
        k31 k31Var2 = new k31(context, this.H0, (byte) 4);
        this.b2 = k31Var2;
        izb.G(k31Var2, i7, this.H0);
        k31Var2.setTextSize(1, 14.0f);
        izb.X(k31Var2, i6, this.H0);
        k31Var2.setGravity(17);
        k31Var2.setAlpha(0.0f);
        k31Var2.setScaleX(0.85f);
        k31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(k31Var, l3f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(k31Var2, l3f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(ki6.M0(j < 0 ? 2131749902 : z2 ? 2131749893 : 2131749903, null));
        byte b = 9;
        int i8 = uv7.J3;
        if (z2) {
            linearLayout2.addView(frameLayout2, l3f.t(-2, -2, 1, 0, 9, 0, 4));
            id6 id6Var2 = new id6(context, this.H0);
            izb.G(id6Var2, i7, this.H0);
            id6Var2.setTextSize(1, 14.0f);
            izb.X(id6Var2, i6, this.H0);
            id6Var2.setGravity(17);
            linearLayout2.addView(id6Var2, l3f.t(-2, -2, 1, 26, 4, 26, 6));
            k31Var.setText(ki6.M0(2131749892, null));
            id6Var2.setText(ki6.M0(2131749891, null));
            this.n2 = id6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, l3f.t(-1, -2, 1, 0, 9, 0, 6));
                x6b D = g7b.v(i, false).D(j, true);
                i2 = i8;
                i3 = 8;
                wg7 wg7Var = new wg7((Object) this, (Object) D, j, (Object) cncVar, (Object) context, (byte) 7);
                wg7Var.run();
                k31Var.addOnAttachStateChangeListener(new id(wg7Var, b));
                i4 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                uv7.f(i).h(k31Var, i2, new ux1((Object) D, (Object) wg7Var, (byte) 25));
                pa4 pa4Var = new pa4(i4, false);
                this.Y1 = pa4Var;
                pa4Var.O = new is1(this, (byte) 7);
                this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(pa4Var);
                this.j1.setSelectorType(9);
                this.j1.setSelectorDrawableColor(0);
                e35 e35Var = new e35();
                this.Z1 = e35Var;
                e35Var.C = false;
                e35Var.m = false;
                e35Var.n(350L);
                e35Var.o(f73Var);
                e35Var.D = (byte) 40;
                this.j1.setItemAnimator(e35Var);
                this.j1.setOnItemClickListener(new uf9() { // from class: c35
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // uf9
                    public final void c(int i9, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        s35 s35Var = s35.this;
                        my0 my0Var = s35Var.c;
                        byte b2 = 1;
                        kic G = s35Var.P1.G(i9 - 1);
                        if (G == null || !G.J(l35.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof k25;
                        Context context2 = context;
                        int i10 = i;
                        cnc cncVar2 = cncVar;
                        int i11 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new f35(s35Var, context2, i10, (k25) obj, s35Var.S1, new y25(s35Var, cncVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            x6b x6bVar = s35Var.d2;
                            long j2 = j;
                            if (x6bVar != null && s35Var.h2 == s35Var.f2) {
                                ArrayList arrayList = x6bVar.l;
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
                                if (savedStarGift == null || y18.p(savedStarGift.gift)) {
                                    return;
                                }
                                g35 g35Var = new g35(s35Var, s35Var.getContext(), i10, ilc.h(i10).e(), s35Var.H0);
                                g35Var.j2(savedStarGift, null);
                                g35Var.Z1(j2, new bfc((Object) s35Var, (Object) g35Var, j2, (Object) cncVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    kh0 kh0Var = new kh0();
                                    kh0Var.a = true;
                                    kh0Var.e = true;
                                    h35 h35Var = new h35(j2, starGift.title, starGift.id, s35Var.H0, my0Var.getViewTreeObserver(), new z25());
                                    h35Var.f = new ux1((Object) s35Var, (Object) cncVar2, (byte) 24);
                                    S.showAsSheet(h35Var, kh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                p00.U0(context2, s35Var.H0, i10, j2, starGift.id, new y25(s35Var, cncVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new m41(my0Var, s35Var.H0).R(starGift.getDocument(), bm.V2(ki6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                de7 de7Var = new de7((Object) s35Var, (Object) context2, i10, (Object) starGift, (Object) cncVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i10).getCurrentTime()) {
                                    de deVar = new de(3, null, s35Var.getContext());
                                    deVar.r(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i10).sendRequest(checkcansendgift, new jv0((Object) s35Var, (Object) deVar, (Object) de7Var, (Object) cncVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || ilc.h(i10).p()) {
                                    de7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    hu8 hu8Var = new hu8(S2, i10, null, null, starGift, s35Var.H0);
                                    mf0 mf0Var2 = new mf0(s35Var.getContext());
                                    om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                                    mf0Var2.setImageDrawable(omVar);
                                    mf0Var2.addOnAttachStateChangeListener(new nq1(omVar, (byte) 1));
                                    omVar.i(starGift.getDocument(), false);
                                    hu8Var.s2 = mf0Var2;
                                    hu8Var.show();
                                    omVar.f();
                                    return;
                                }
                                return;
                            }
                            cyb cybVar = s35Var.H0;
                            if (context2 != null) {
                                vy0 g = ss9.g(1, cybVar, context2, false);
                                LinearLayout i12 = ss9.i(context2, 1);
                                i12.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                                i12.setClipChildren(false);
                                i12.setClipToPadding(false);
                                mf0 mf0Var3 = new mf0(context2);
                                m9b.g1(mf0Var3.getImageReceiver(), starGift, uv7.p2);
                                i12.addView(mf0Var3, l3f.t(uv7.p2, uv7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                zu2.s(textView3, gyb.d5, cybVar, 1, 20.0f);
                                ss9.p(textView3, 17, null, 2131749906);
                                TextView m = ft8.m(i12, textView3, l3f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(bm.o());
                                m.setGravity(17);
                                ft8.y(m, gyb.k7, cybVar, null, 2131749907);
                                i12.addView(m, l3f.t(-1, -2, 17, 20, 0, 20, 4));
                                ptb ptbVar = new ptb(context2, cybVar);
                                if (starGift.first_sale_date != 0) {
                                    ptbVar.h(starGift.first_sale_date, ki6.M0(2131749909, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    ptbVar.h(starGift.last_sale_date, ki6.M0(2131749908, null));
                                }
                                ptbVar.g(ki6.M0(2131749905, null), m9b.c1(false, "⭐️ ".concat(ki6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    m9b.D0(ptbVar, i10, starGift, cybVar);
                                }
                                i12.addView(ptbVar, l3f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                o61 o61Var = new o61(cybVar, context2, true);
                                o61Var.i(ki6.M0(2131747473, null), false, true);
                                i12.addView(o61Var, l3f.o(-1, 48));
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
                uv7.f(i).b(this, uv7.o5);
                uv7.f(i).b(this, uv7.I3);
                uv7.f(i).b(this, uv7.G0);
                uv7.f(i).b(this, uv7.L3);
                uv7.f(i).b(this, i2);
                this.k1.setTitle(E0());
                uv7.i(this.k1.getTitleTextView());
                bm.E2(this.k1);
                this.r1 = false;
                o45 o45Var = this.V0;
                oh0 oh0Var = new oh0(o45Var, new x25(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.t2 = view;
                frameLayout3.addView(view, l3f.e(-1, 0, 48));
                View view2 = this.t2;
                int i9 = this.s0;
                bm.y3(view2, i9, 0, i9, 0);
                View view3 = this.t2;
                view3.setBackground(oh0Var.b(view3));
                this.u2 = new View(context);
                gtc gtcVar = new gtc(-2, this.H0, context, true);
                this.w2 = gtcVar;
                gtcVar.r = 12;
                int i10 = gyb.t6;
                gtcVar.i(i10, gyb.A6, i10, gyb.c6, gyb.X5);
                gtc gtcVar2 = this.w2;
                tm0 tm0Var = oh0Var.c;
                rm0 c = tm0Var.c(gtcVar2, null, false);
                c.q(u4e.l(this.H0));
                c.s(bm.M(20.0f));
                c.r(bm.M(6.0f));
                gtcVar2.setBlurredBackground(c);
                this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
                this.w2.setDelegate(new yl4((Object) this, (byte) 5));
                p7a p7aVar = new p7a(this, context, new TextPaint(1), (byte) 17);
                this.v2 = p7aVar;
                p7aVar.addView(this.w2, l3f.e(-2, 52, 51));
                this.v2.setVisibility(i3);
                frameLayout3.addView(this.v2, l3f.e(-1, 52, 48));
                p7a p7aVar2 = this.v2;
                int i11 = this.s0;
                bm.y3(p7aVar2, i11, 0, i11, 0);
                eva evaVar = new eva(context, this.H0);
                this.r2 = evaVar;
                evaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.r2.setTitle(E0());
                this.r2.setTitlesAlpha(0.0f);
                this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
                oh0Var.j(frameLayout3, this.j1, this.r2, this.H0);
                eva evaVar2 = this.r2;
                int i12 = this.s0;
                bm.y3(evaVar2, i12, 0, i12, 0);
                this.r2.setBackground(null);
                pl9 pl9Var = new pl9(i, this.H0, context);
                rm0 c2 = tm0Var.c(pl9Var, null, false);
                c2.q(u4e.l(this.H0));
                c2.s(bm.M(23.0f));
                c2.r(bm.M(6.0f));
                pl9Var.setBackground(c2);
                v9f.a(pl9Var);
                pl9Var.setOnClickListener(new wx4(this, frameLayout3, pl9Var, (byte) 2));
                this.r2.addView(pl9Var, l3f.e(-2, 58, 5));
                o45Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, l3f.t(-2, -2, 1, 0, 9, 0, 4));
            uv7.i(k31Var);
            k31Var.setText(ry3.m(bm.V2(ki6.a0(null, null, 2131749901, str)), k31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i8;
        i4 = 3;
        i3 = 8;
        pa4 pa4Var2 = new pa4(i4, false);
        this.Y1 = pa4Var2;
        pa4Var2.O = new is1(this, (byte) 7);
        this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(pa4Var2);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        e35 e35Var2 = new e35();
        this.Z1 = e35Var2;
        e35Var2.C = false;
        e35Var2.m = false;
        e35Var2.n(350L);
        e35Var2.o(f73Var);
        e35Var2.D = (byte) 40;
        this.j1.setItemAnimator(e35Var2);
        this.j1.setOnItemClickListener(new uf9() { // from class: c35
            /* JADX WARN: Multi-variable type inference failed */
            @Override // uf9
            public final void c(int i92, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                s35 s35Var = s35.this;
                my0 my0Var = s35Var.c;
                byte b2 = 1;
                kic G = s35Var.P1.G(i92 - 1);
                if (G == null || !G.J(l35.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof k25;
                Context context2 = context;
                int i102 = i;
                cnc cncVar2 = cncVar;
                int i112 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new f35(s35Var, context2, i102, (k25) obj, s35Var.S1, new y25(s35Var, cncVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    x6b x6bVar = s35Var.d2;
                    long j2 = j;
                    if (x6bVar != null && s35Var.h2 == s35Var.f2) {
                        ArrayList arrayList = x6bVar.l;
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
                        if (savedStarGift == null || y18.p(savedStarGift.gift)) {
                            return;
                        }
                        g35 g35Var = new g35(s35Var, s35Var.getContext(), i102, ilc.h(i102).e(), s35Var.H0);
                        g35Var.j2(savedStarGift, null);
                        g35Var.Z1(j2, new bfc((Object) s35Var, (Object) g35Var, j2, (Object) cncVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            kh0 kh0Var = new kh0();
                            kh0Var.a = true;
                            kh0Var.e = true;
                            h35 h35Var = new h35(j2, starGift.title, starGift.id, s35Var.H0, my0Var.getViewTreeObserver(), new z25());
                            h35Var.f = new ux1((Object) s35Var, (Object) cncVar2, (byte) 24);
                            S.showAsSheet(h35Var, kh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        p00.U0(context2, s35Var.H0, i102, j2, starGift.id, new y25(s35Var, cncVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new m41(my0Var, s35Var.H0).R(starGift.getDocument(), bm.V2(ki6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        de7 de7Var = new de7((Object) s35Var, (Object) context2, i102, (Object) starGift, (Object) cncVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i102).getCurrentTime()) {
                            de deVar = new de(3, null, s35Var.getContext());
                            deVar.r(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i102).sendRequest(checkcansendgift, new jv0((Object) s35Var, (Object) deVar, (Object) de7Var, (Object) cncVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || ilc.h(i102).p()) {
                            de7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            hu8 hu8Var = new hu8(S2, i102, null, null, starGift, s35Var.H0);
                            mf0 mf0Var2 = new mf0(s35Var.getContext());
                            om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                            mf0Var2.setImageDrawable(omVar);
                            mf0Var2.addOnAttachStateChangeListener(new nq1(omVar, (byte) 1));
                            omVar.i(starGift.getDocument(), false);
                            hu8Var.s2 = mf0Var2;
                            hu8Var.show();
                            omVar.f();
                            return;
                        }
                        return;
                    }
                    cyb cybVar = s35Var.H0;
                    if (context2 != null) {
                        vy0 g = ss9.g(1, cybVar, context2, false);
                        LinearLayout i122 = ss9.i(context2, 1);
                        i122.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        i122.setClipChildren(false);
                        i122.setClipToPadding(false);
                        mf0 mf0Var3 = new mf0(context2);
                        m9b.g1(mf0Var3.getImageReceiver(), starGift, uv7.p2);
                        i122.addView(mf0Var3, l3f.t(uv7.p2, uv7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        zu2.s(textView3, gyb.d5, cybVar, 1, 20.0f);
                        ss9.p(textView3, 17, null, 2131749906);
                        TextView m = ft8.m(i122, textView3, l3f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(bm.o());
                        m.setGravity(17);
                        ft8.y(m, gyb.k7, cybVar, null, 2131749907);
                        i122.addView(m, l3f.t(-1, -2, 17, 20, 0, 20, 4));
                        ptb ptbVar = new ptb(context2, cybVar);
                        if (starGift.first_sale_date != 0) {
                            ptbVar.h(starGift.first_sale_date, ki6.M0(2131749909, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            ptbVar.h(starGift.last_sale_date, ki6.M0(2131749908, null));
                        }
                        ptbVar.g(ki6.M0(2131749905, null), m9b.c1(false, "⭐️ ".concat(ki6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            m9b.D0(ptbVar, i102, starGift, cybVar);
                        }
                        i122.addView(ptbVar, l3f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        o61 o61Var = new o61(cybVar, context2, true);
                        o61Var.i(ki6.M0(2131747473, null), false, true);
                        i122.addView(o61Var, l3f.o(-1, 48));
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
        uv7.f(i).b(this, uv7.o5);
        uv7.f(i).b(this, uv7.I3);
        uv7.f(i).b(this, uv7.G0);
        uv7.f(i).b(this, uv7.L3);
        uv7.f(i).b(this, i2);
        this.k1.setTitle(E0());
        uv7.i(this.k1.getTitleTextView());
        bm.E2(this.k1);
        this.r1 = false;
        o45 o45Var2 = this.V0;
        oh0 oh0Var2 = new oh0(o45Var2, new x25(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.t2 = view4;
        frameLayout32.addView(view4, l3f.e(-1, 0, 48));
        View view22 = this.t2;
        int i92 = this.s0;
        bm.y3(view22, i92, 0, i92, 0);
        View view32 = this.t2;
        view32.setBackground(oh0Var2.b(view32));
        this.u2 = new View(context);
        gtc gtcVar3 = new gtc(-2, this.H0, context, true);
        this.w2 = gtcVar3;
        gtcVar3.r = 12;
        int i102 = gyb.t6;
        gtcVar3.i(i102, gyb.A6, i102, gyb.c6, gyb.X5);
        gtc gtcVar22 = this.w2;
        tm0 tm0Var2 = oh0Var2.c;
        rm0 c3 = tm0Var2.c(gtcVar22, null, false);
        c3.q(u4e.l(this.H0));
        c3.s(bm.M(20.0f));
        c3.r(bm.M(6.0f));
        gtcVar22.setBlurredBackground(c3);
        this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        this.w2.setDelegate(new yl4((Object) this, (byte) 5));
        p7a p7aVar3 = new p7a(this, context, new TextPaint(1), (byte) 17);
        this.v2 = p7aVar3;
        p7aVar3.addView(this.w2, l3f.e(-2, 52, 51));
        this.v2.setVisibility(i3);
        frameLayout32.addView(this.v2, l3f.e(-1, 52, 48));
        p7a p7aVar22 = this.v2;
        int i112 = this.s0;
        bm.y3(p7aVar22, i112, 0, i112, 0);
        eva evaVar3 = new eva(context, this.H0);
        this.r2 = evaVar3;
        evaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.r2.setTitle(E0());
        this.r2.setTitlesAlpha(0.0f);
        this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
        oh0Var2.j(frameLayout32, this.j1, this.r2, this.H0);
        eva evaVar22 = this.r2;
        int i122 = this.s0;
        bm.y3(evaVar22, i122, 0, i122, 0);
        this.r2.setBackground(null);
        pl9 pl9Var2 = new pl9(i, this.H0, context);
        rm0 c22 = tm0Var2.c(pl9Var2, null, false);
        c22.q(u4e.l(this.H0));
        c22.s(bm.M(23.0f));
        c22.r(bm.M(6.0f));
        pl9Var2.setBackground(c22);
        v9f.a(pl9Var2);
        pl9Var2.setOnClickListener(new wx4(this, frameLayout32, pl9Var2, (byte) 2));
        this.r2.addView(pl9Var2, l3f.e(-2, 58, 5));
        o45Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.O1, 0, true, new jy4((Object) this, (byte) 3), this.H0);
        this.P1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.T1 ? ki6.M0(2131749876, null) : ry3.m(ki6.a0(null, null, 2131749785, this.U1), null, false, null, 0);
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
        eva evaVar = this.r2;
        if (evaVar == null) {
            return;
        }
        int i2 = bm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        evaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / bm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.q2 ? this.o2 : this.p2;
        float f4 = Float.NaN;
        gg9 gg9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != gg9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == gg9Var) {
                f = gg9Var.getY() + height;
                this.s2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = bm.M(6.0f) + currentActionBarHeight + i2;
                z = this.y2;
                p7a p7aVar = this.v2;
                if (z) {
                    p7aVar.setVisibility(8);
                } else {
                    View view3 = this.u2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == gg9Var) {
                        gg9Var.getClass();
                        this.z2 = RecyclerView.T(view4);
                        f4 = gg9Var.getY() + view4.getY() + bm.M(6.0f);
                    }
                    float h = oh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = gg9Var.getChildCount() > 0 ? gg9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.z2 < 0 || RecyclerView.T(childAt) <= this.z2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    p7aVar.setTranslationY(max2 - bm.M(6.0f));
                    p7aVar.setVisibility(0);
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
        p7a p7aVar2 = this.v2;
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
        eva evaVar = this.r2;
        if (evaVar != null) {
            evaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, vjc vjcVar) {
        boolean z;
        boolean z2;
        long j;
        x6b x6bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        gtc gtcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        x6b x6bVar2;
        x6b x6bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.y2 = false;
        this.q2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(kic.k(this.V1));
            this.q2 = true;
            arrayList.add(kic.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                kic q = kic.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                kic q2 = kic.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                kic q3 = kic.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = l35.b;
                    kic M = kic.M(l35.class);
                    M.v = 1;
                    M.H = (k25) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        g7b v = g7b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new gn1(this, b)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yh(b2)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        if (this.S1 != ilc.h(this.O1).e() && (x6bVar3 = this.d2) != null) {
            ArrayList arrayList5 = x6bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !y18.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (oj7.s1(this.O1).n4.G2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (x6bVar2 = this.d2) == null || x6bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(kic.F(bm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(kic.F(bm.M(16.0f)));
        } else {
            arrayList.add(kic.k(this.V1));
        }
        arrayList.add(kic.k(this.X1));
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
            arrayList6.add(ki6.M0(2131749887, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(ki6.M0(2131749883, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(ki6.M0(2131749886, null));
        if ((this.j2 || this.l2) && !this.k2) {
            this.h2 = this.g2;
        }
        arrayList.add(kic.n(this.u2, 52));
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
                    gtcVar = this.w2;
                    if (i5 >= size3) {
                        break;
                    }
                    gtcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                gtcVar.b();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !y18.p(starGift3)) {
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
                    kic i11 = l35.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(l35.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (x6bVar = this.d2) != null && !x6bVar.j) {
            x6bVar.a();
            kic q4 = kic.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            kic q5 = kic.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            kic q6 = kic.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            kic q7 = kic.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            kic q8 = kic.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            kic q9 = kic.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(kic.F(bm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            gg9 gg9Var = this.j1;
            if (i >= gg9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? gg9Var.getHeight() : f;
            }
            View childAt = gg9Var.getChildAt(i);
            int T = RecyclerView.T(childAt);
            if (T == 1) {
                return gg9Var.getY() + childAt.getY();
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
                    k25 k25Var = new k25(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(k25Var);
                    if (o21.b()) {
                        if (k25Var.f() > j) {
                            j = k25Var.f();
                        }
                    } else if (k25Var.h() != null && mj0.h().j()) {
                        s33 s33Var = new s33();
                        s33Var.b = "inapp";
                        s33Var.a = k25Var.h();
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
                    ((k25) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                mj0.h().o(arrayList2, new x25(this));
            }
        }
        if (arrayList.isEmpty()) {
            xo0.l(this.O1, null, new bi3(this, (byte) 13));
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vjc vjcVar;
        if (i == uv7.o5) {
            W0();
            return;
        }
        if (i == uv7.I3) {
            vjc vjcVar2 = this.P1;
            if (vjcVar2 != null) {
                vjcVar2.O(true);
                return;
            }
            return;
        }
        if (i != uv7.G0) {
            if (i != uv7.L3) {
                if (i == uv7.J3 && objArr[1] == this.d2 && (vjcVar = this.P1) != null) {
                    vjcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new m41(this.c, this.H0).s(starGift.sticker, ki6.M0(2131749904, null), bm.V2(ki6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            vjc vjcVar3 = this.P1;
            if (vjcVar3 != null) {
                vjcVar3.O(true);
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
            TLRPC.UserFull Y1 = oj7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == ilc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    o40.w(ki6.a0(null, null, 2131743300, si3.s(j)), m41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            vjc vjcVar4 = this.P1;
            if (vjcVar4 != null) {
                vjcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            vjc vjcVar5 = this.P1;
            if (vjcVar5 != null) {
                vjcVar5.O(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        uv7.f(i).n(this, uv7.o5);
        uv7.f(i).n(this, uv7.I3);
        uv7.f(i).n(this, uv7.G0);
        uv7.f(i).n(this, uv7.L3);
        uv7.f(i).n(this, uv7.J3);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (oj7.s1(i).x2()) {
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
            o40.w(ki6.a0(null, null, 2131743300, si3.s(this.S1)), m41.b0(S), R.raw.error, 36);
        }
    }

    public s35(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
