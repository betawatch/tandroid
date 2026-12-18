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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u75 extends k01 implements r18 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public k95 D2;
    public boolean E2;
    public final int R1;
    public ksc S1;
    public List T1;
    public TLRPC.DisallowedGiftsSettings U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final zd4 b2;
    public final g75 c2;
    public final c41 d2;
    public final c41 e2;
    public final ArrayList f2;
    public final reb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public lgb p2;
    public final mi6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final z2b u2;
    public final fo0 v2;
    public final View w2;
    public final View x2;
    public final gfa y2;
    public final o3d z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u75(final Context context, final int i, final long j, List list, final yvc yvcVar) {
        super(context, null, false, false, null);
        i83 i83Var;
        String str;
        int i2;
        byte b;
        int i3;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        z65 z65Var = new z65(this);
        i83 i83Var2 = i83.h;
        this.v2 = new fo0(0, z65Var, i83Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = ztc.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i4 = j6c.V5;
        o0(i4);
        G(i4);
        this.g2 = afb.v(i, false).D(ztc.h(i).e(), true);
        afb.v(i, false).U();
        xf0 xf0Var = new xf0(context);
        xf0Var.setImportantForAccessibility(2);
        ld0 ld0Var = new ld0((f6c) null);
        if (j > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            String l = muc.l(X1);
            this.X1 = l;
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
            TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
            this.U1 = (j == ztc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                ep7.s1(i).f3(X1, 0, true, null);
            }
            i83Var = i83Var2;
            str = l;
        } else {
            i83Var = i83Var2;
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.X1 = str;
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
        }
        this.t1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.Y1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        lgb lgbVar = new lgb(context, 70, 0);
        this.p2 = lgbVar;
        b6Var.addView(lgbVar, zdf.c(-1.0f, -1));
        xf0Var.setRoundRadius(cm.M(42.0f));
        b6Var.addView(xf0Var, zdf.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        nkf.a(xf0Var);
        xf0Var.setOnClickListener(new c00(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, zdf.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        xv2.t(textView, 1, 20.0f);
        int i5 = j6c.d5;
        m7c.X(textView, i5, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, zdf.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(pr5.a(textView.getText(), textView.getPaint()));
        mi6 mi6Var = new mi6(context, this.K0);
        int i6 = j6c.Rc;
        m7c.G(mi6Var, i6, this.K0);
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, i5, this.K0);
        mi6Var.setGravity(17);
        mi6Var.setLineSpacing(cm.M(2.33f), 1.0f);
        linearLayout.addView(mi6Var, zdf.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(on6.M0(2131749999, null));
        mi6Var.setText(TextUtils.concat(cm.V2(on6.a0(null, null, 2131749998, str)), " ", cm.G2(cm.l2(on6.M0(2131749997, null), new ur3((byte) 8)), true)));
        mi6Var.setMaxWidth(pr5.a(mi6Var.getText(), mi6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        xv2.t(textView2, 1, 20.0f);
        m7c.X(textView2, i5, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, zdf.t(-1, -2, 1, 4, 0, 4, 0));
        c41 c41Var = new c41(context, this.K0, (byte) 3);
        this.d2 = c41Var;
        m7c.G(c41Var, i6, this.K0);
        c41Var.setTextSize(1, 14.0f);
        m7c.X(c41Var, i5, this.K0);
        c41Var.setGravity(17);
        boolean z2 = z;
        c41 c41Var2 = new c41(context, this.K0, (byte) 4);
        this.e2 = c41Var2;
        m7c.G(c41Var2, i6, this.K0);
        c41Var2.setTextSize(1, 14.0f);
        m7c.X(c41Var2, i5, this.K0);
        c41Var2.setGravity(17);
        c41Var2.setAlpha(0.0f);
        c41Var2.setScaleX(0.85f);
        c41Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(c41Var, zdf.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(c41Var2, zdf.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(on6.M0(j < 0 ? 2131749878 : z2 ? 2131749869 : 2131749879, null));
        byte b2 = 9;
        int i7 = v18.J3;
        if (z2) {
            linearLayout2.addView(frameLayout2, zdf.t(-2, -2, 1, 0, 9, 0, 4));
            mi6 mi6Var2 = new mi6(context, this.K0);
            m7c.G(mi6Var2, i6, this.K0);
            mi6Var2.setTextSize(1, 14.0f);
            m7c.X(mi6Var2, i5, this.K0);
            mi6Var2.setGravity(17);
            linearLayout2.addView(mi6Var2, zdf.t(-2, -2, 1, 26, 4, 26, 6));
            c41Var.setText(on6.M0(2131749868, null));
            mi6Var2.setText(on6.M0(2131749867, null));
            this.q2 = mi6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, zdf.t(-1, -2, 1, 0, 9, 0, 6));
                reb D = afb.v(i, false).D(j, true);
                i2 = i7;
                b = 8;
                lm7 lm7Var = new lm7((Object) this, (Object) D, j, (Object) yvcVar, (Object) context, (byte) 7);
                lm7Var.run();
                c41Var.addOnAttachStateChangeListener(new jd(lm7Var, b2));
                i3 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                v18.f(i).h(c41Var, i2, new py1((Object) D, (Object) lm7Var, (byte) 25));
                zd4 zd4Var = new zd4(i3, false);
                this.b2 = zd4Var;
                zd4Var.O = new ws0(this, b);
                this.m1.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(zd4Var);
                this.m1.setSelectorType(9);
                this.m1.setSelectorDrawableColor(0);
                g75 g75Var = new g75();
                this.c2 = g75Var;
                g75Var.C = false;
                g75Var.m = false;
                g75Var.n(350L);
                g75Var.o(i83Var);
                g75Var.D = (byte) 40;
                this.m1.setItemAnimator(g75Var);
                this.m1.setOnItemClickListener(new pm9() { // from class: e75
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // pm9
                    public final void d(int i8, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        u75 u75Var = u75.this;
                        az0 az0Var = u75Var.c;
                        byte b3 = 1;
                        zqc G = u75Var.S1.G(i8 - 1);
                        if (G == null || !G.J(n75.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof m65;
                        Context context2 = context;
                        int i9 = i;
                        yvc yvcVar2 = yvcVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new h75(u75Var, context2, i9, (m65) obj, u75Var.V1, new a75(u75Var, yvcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            reb rebVar = u75Var.g2;
                            long j2 = j;
                            if (rebVar != null && u75Var.k2 == u75Var.i2) {
                                ArrayList arrayList = rebVar.l;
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
                                if (savedStarGift == null || j88.p(savedStarGift.gift)) {
                                    return;
                                }
                                i75 i75Var = new i75(u75Var, u75Var.getContext(), i9, ztc.h(i9).e(), u75Var.K0);
                                i75Var.k2(savedStarGift, null);
                                i75Var.a2(j2, new rnc((Object) u75Var, (Object) i75Var, j2, (Object) yvcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    vh0 vh0Var = new vh0();
                                    vh0Var.a = true;
                                    vh0Var.e = true;
                                    j75 j75Var = new j75(j2, starGift.title, starGift.id, u75Var.K0, az0Var.getViewTreeObserver(), new b75());
                                    j75Var.f = new py1((Object) u75Var, (Object) yvcVar2, (byte) 24);
                                    S.showAsSheet(j75Var, vh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                v00.U0(context2, u75Var.K0, i9, j2, starGift.id, new a75(u75Var, yvcVar2, b3));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new d51(az0Var, u75Var.K0).R(starGift.getDocument(), cm.V2(on6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                tj7 tj7Var = new tj7((Object) u75Var, (Object) context2, i9, (Object) starGift, (Object) yvcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    ee eeVar = new ee(3, null, u75Var.getContext());
                                    eeVar.r(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(checkcansendgift, new xv0((Object) u75Var, (Object) eeVar, (Object) tj7Var, (Object) yvcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || ztc.h(i9).p()) {
                                    tj7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    z09 z09Var = new z09(S2, i9, null, null, starGift, u75Var.K0);
                                    xf0 xf0Var2 = new xf0(u75Var.getContext());
                                    pm pmVar = new pm(cm.M(160.0f), 4, xf0Var2, false);
                                    xf0Var2.setImageDrawable(pmVar);
                                    xf0Var2.addOnAttachStateChangeListener(new kr1(pmVar, (byte) 1));
                                    pmVar.i(starGift.getDocument(), false);
                                    z09Var.v2 = xf0Var2;
                                    z09Var.show();
                                    pmVar.f();
                                    return;
                                }
                                return;
                            }
                            f6c f6cVar = u75Var.K0;
                            if (context2 != null) {
                                jz0 i11 = le9.i(1, f6cVar, context2, false);
                                LinearLayout k = le9.k(context2, 1);
                                k.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
                                k.setClipChildren(false);
                                k.setClipToPadding(false);
                                xf0 xf0Var3 = new xf0(context2);
                                fhb.n1(xf0Var3.getImageReceiver(), starGift, v18.p2);
                                k.addView(xf0Var3, zdf.t(v18.p2, v18.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                nk4.w(textView3, j6c.d5, f6cVar, 1, 20.0f);
                                le9.q(textView3, 17, null, 2131749882);
                                TextView m = wz8.m(k, textView3, zdf.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(cm.o());
                                m.setGravity(17);
                                wz8.y(m, j6c.k7, f6cVar, null, 2131749883);
                                k.addView(m, zdf.t(-1, -2, 17, 20, 0, 20, 4));
                                q1c q1cVar = new q1c(context2, f6cVar);
                                if (starGift.first_sale_date != 0) {
                                    q1cVar.h(starGift.first_sale_date, on6.M0(2131749885, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    q1cVar.h(starGift.last_sale_date, on6.M0(2131749884, null));
                                }
                                q1cVar.g(on6.M0(2131749881, null), fhb.j1(false, "⭐️ ".concat(on6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    fhb.K0(q1cVar, i9, starGift, f6cVar);
                                }
                                k.addView(q1cVar, zdf.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                f71 f71Var = new f71(f6cVar, context2, true);
                                f71Var.i(on6.M0(2131747437, null), false, true);
                                k.addView(f71Var, zdf.o(-1, 48));
                                i11.Q = k;
                                jz0[] jz0VarArr = {i11};
                                jz0VarArr[0].U0 = false;
                                f71Var.setOnClickListener(new g5(jz0VarArr, (byte) 6));
                                jz0VarArr[0].D();
                                e S3 = LaunchActivity.S();
                                if (!cm.R1() && !cm.v1(S3)) {
                                    jz0VarArr[0].T(S3);
                                }
                                jz0VarArr[0].show();
                            }
                        }
                    }
                });
                W0();
                this.S1.O(false);
                R0();
                if (kl0.a(i).c(j)) {
                    V0(true);
                }
                v18.f(i).b(this, v18.o5);
                v18.f(i).b(this, v18.I3);
                v18.f(i).b(this, v18.G0);
                v18.f(i).b(this, v18.L3);
                v18.f(i).b(this, i2);
                this.n1.setTitle(E0());
                v18.i(this.n1.getTitleTextView());
                cm.E2(this.n1);
                this.u1 = false;
                b95 b95Var = this.Y0;
                zh0 zh0Var = new zh0(b95Var, new z65(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, zdf.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.v0;
                cm.y3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(zh0Var.b(view3));
                this.x2 = new View(context);
                o3d o3dVar = new o3d(-2, this.K0, context, true);
                this.z2 = o3dVar;
                o3dVar.r = 12;
                int i9 = j6c.t6;
                o3dVar.i(i9, j6c.A6, i9, j6c.c6, j6c.X5);
                o3d o3dVar2 = this.z2;
                jn0 jn0Var = zh0Var.c;
                hn0 c = jn0Var.c(o3dVar2, null, false);
                c.q(pfe.l(this.K0));
                c.s(cm.M(20.0f));
                c.r(cm.M(6.0f));
                o3dVar2.setBlurredBackground(c);
                this.z2.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
                this.z2.setDelegate(new kn4(this));
                gfa gfaVar = new gfa(this, context, new TextPaint(1), (byte) 17);
                this.y2 = gfaVar;
                gfaVar.addView(this.z2, zdf.e(-2, 52, 51));
                this.y2.setVisibility(b);
                frameLayout3.addView(this.y2, zdf.e(-1, 52, 48));
                gfa gfaVar2 = this.y2;
                int i10 = this.v0;
                cm.y3(gfaVar2, i10, 0, i10, 0);
                z2b z2bVar = new z2b(context, this.K0);
                this.u2 = z2bVar;
                z2bVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(E0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new xj2(this, (byte) 21));
                zh0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                z2b z2bVar2 = this.u2;
                int i11 = this.v0;
                cm.y3(z2bVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                ms9 ms9Var = new ms9(i, this.K0, context);
                hn0 c2 = jn0Var.c(ms9Var, null, false);
                c2.q(pfe.l(this.K0));
                c2.s(cm.M(23.0f));
                c2.r(cm.M(6.0f));
                ms9Var.setBackground(c2);
                nkf.a(ms9Var);
                ms9Var.setOnClickListener(new i65(this, frameLayout3, ms9Var, (byte) 1));
                this.u2.addView(ms9Var, zdf.e(-2, 58, 5));
                b95Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, zdf.t(-2, -2, 1, 0, 9, 0, 4));
            v18.i(c41Var);
            c41Var.setText(m14.m(cm.V2(on6.a0(null, null, 2131749877, str)), c41Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i7;
        i3 = 3;
        b = 8;
        zd4 zd4Var2 = new zd4(i3, false);
        this.b2 = zd4Var2;
        zd4Var2.O = new ws0(this, b);
        this.m1.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(zd4Var2);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        g75 g75Var2 = new g75();
        this.c2 = g75Var2;
        g75Var2.C = false;
        g75Var2.m = false;
        g75Var2.n(350L);
        g75Var2.o(i83Var);
        g75Var2.D = (byte) 40;
        this.m1.setItemAnimator(g75Var2);
        this.m1.setOnItemClickListener(new pm9() { // from class: e75
            /* JADX WARN: Multi-variable type inference failed */
            @Override // pm9
            public final void d(int i82, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                u75 u75Var = u75.this;
                az0 az0Var = u75Var.c;
                byte b3 = 1;
                zqc G = u75Var.S1.G(i82 - 1);
                if (G == null || !G.J(n75.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof m65;
                Context context2 = context;
                int i92 = i;
                yvc yvcVar2 = yvcVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new h75(u75Var, context2, i92, (m65) obj, u75Var.V1, new a75(u75Var, yvcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    reb rebVar = u75Var.g2;
                    long j2 = j;
                    if (rebVar != null && u75Var.k2 == u75Var.i2) {
                        ArrayList arrayList = rebVar.l;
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
                        if (savedStarGift == null || j88.p(savedStarGift.gift)) {
                            return;
                        }
                        i75 i75Var = new i75(u75Var, u75Var.getContext(), i92, ztc.h(i92).e(), u75Var.K0);
                        i75Var.k2(savedStarGift, null);
                        i75Var.a2(j2, new rnc((Object) u75Var, (Object) i75Var, j2, (Object) yvcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            vh0 vh0Var = new vh0();
                            vh0Var.a = true;
                            vh0Var.e = true;
                            j75 j75Var = new j75(j2, starGift.title, starGift.id, u75Var.K0, az0Var.getViewTreeObserver(), new b75());
                            j75Var.f = new py1((Object) u75Var, (Object) yvcVar2, (byte) 24);
                            S.showAsSheet(j75Var, vh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        v00.U0(context2, u75Var.K0, i92, j2, starGift.id, new a75(u75Var, yvcVar2, b3));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new d51(az0Var, u75Var.K0).R(starGift.getDocument(), cm.V2(on6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        tj7 tj7Var = new tj7((Object) u75Var, (Object) context2, i92, (Object) starGift, (Object) yvcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            ee eeVar = new ee(3, null, u75Var.getContext());
                            eeVar.r(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i92).sendRequest(checkcansendgift, new xv0((Object) u75Var, (Object) eeVar, (Object) tj7Var, (Object) yvcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || ztc.h(i92).p()) {
                            tj7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            z09 z09Var = new z09(S2, i92, null, null, starGift, u75Var.K0);
                            xf0 xf0Var2 = new xf0(u75Var.getContext());
                            pm pmVar = new pm(cm.M(160.0f), 4, xf0Var2, false);
                            xf0Var2.setImageDrawable(pmVar);
                            xf0Var2.addOnAttachStateChangeListener(new kr1(pmVar, (byte) 1));
                            pmVar.i(starGift.getDocument(), false);
                            z09Var.v2 = xf0Var2;
                            z09Var.show();
                            pmVar.f();
                            return;
                        }
                        return;
                    }
                    f6c f6cVar = u75Var.K0;
                    if (context2 != null) {
                        jz0 i112 = le9.i(1, f6cVar, context2, false);
                        LinearLayout k = le9.k(context2, 1);
                        k.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
                        k.setClipChildren(false);
                        k.setClipToPadding(false);
                        xf0 xf0Var3 = new xf0(context2);
                        fhb.n1(xf0Var3.getImageReceiver(), starGift, v18.p2);
                        k.addView(xf0Var3, zdf.t(v18.p2, v18.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        nk4.w(textView3, j6c.d5, f6cVar, 1, 20.0f);
                        le9.q(textView3, 17, null, 2131749882);
                        TextView m = wz8.m(k, textView3, zdf.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(cm.o());
                        m.setGravity(17);
                        wz8.y(m, j6c.k7, f6cVar, null, 2131749883);
                        k.addView(m, zdf.t(-1, -2, 17, 20, 0, 20, 4));
                        q1c q1cVar = new q1c(context2, f6cVar);
                        if (starGift.first_sale_date != 0) {
                            q1cVar.h(starGift.first_sale_date, on6.M0(2131749885, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            q1cVar.h(starGift.last_sale_date, on6.M0(2131749884, null));
                        }
                        q1cVar.g(on6.M0(2131749881, null), fhb.j1(false, "⭐️ ".concat(on6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            fhb.K0(q1cVar, i92, starGift, f6cVar);
                        }
                        k.addView(q1cVar, zdf.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        f71 f71Var = new f71(f6cVar, context2, true);
                        f71Var.i(on6.M0(2131747437, null), false, true);
                        k.addView(f71Var, zdf.o(-1, 48));
                        i112.Q = k;
                        jz0[] jz0VarArr = {i112};
                        jz0VarArr[0].U0 = false;
                        f71Var.setOnClickListener(new g5(jz0VarArr, (byte) 6));
                        jz0VarArr[0].D();
                        e S3 = LaunchActivity.S();
                        if (!cm.R1() && !cm.v1(S3)) {
                            jz0VarArr[0].T(S3);
                        }
                        jz0VarArr[0].show();
                    }
                }
            }
        });
        W0();
        this.S1.O(false);
        R0();
        if (kl0.a(i).c(j)) {
        }
        v18.f(i).b(this, v18.o5);
        v18.f(i).b(this, v18.I3);
        v18.f(i).b(this, v18.G0);
        v18.f(i).b(this, v18.L3);
        v18.f(i).b(this, i2);
        this.n1.setTitle(E0());
        v18.i(this.n1.getTitleTextView());
        cm.E2(this.n1);
        this.u1 = false;
        b95 b95Var2 = this.Y0;
        zh0 zh0Var2 = new zh0(b95Var2, new z65(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, zdf.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.v0;
        cm.y3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(zh0Var2.b(view32));
        this.x2 = new View(context);
        o3d o3dVar3 = new o3d(-2, this.K0, context, true);
        this.z2 = o3dVar3;
        o3dVar3.r = 12;
        int i92 = j6c.t6;
        o3dVar3.i(i92, j6c.A6, i92, j6c.c6, j6c.X5);
        o3d o3dVar22 = this.z2;
        jn0 jn0Var2 = zh0Var2.c;
        hn0 c3 = jn0Var2.c(o3dVar22, null, false);
        c3.q(pfe.l(this.K0));
        c3.s(cm.M(20.0f));
        c3.r(cm.M(6.0f));
        o3dVar22.setBlurredBackground(c3);
        this.z2.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
        this.z2.setDelegate(new kn4(this));
        gfa gfaVar3 = new gfa(this, context, new TextPaint(1), (byte) 17);
        this.y2 = gfaVar3;
        gfaVar3.addView(this.z2, zdf.e(-2, 52, 51));
        this.y2.setVisibility(b);
        frameLayout32.addView(this.y2, zdf.e(-1, 52, 48));
        gfa gfaVar22 = this.y2;
        int i102 = this.v0;
        cm.y3(gfaVar22, i102, 0, i102, 0);
        z2b z2bVar3 = new z2b(context, this.K0);
        this.u2 = z2bVar3;
        z2bVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(E0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new xj2(this, (byte) 21));
        zh0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        z2b z2bVar22 = this.u2;
        int i112 = this.v0;
        cm.y3(z2bVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        ms9 ms9Var2 = new ms9(i, this.K0, context);
        hn0 c22 = jn0Var2.c(ms9Var2, null, false);
        c22.q(pfe.l(this.K0));
        c22.s(cm.M(23.0f));
        c22.r(cm.M(6.0f));
        ms9Var2.setBackground(c22);
        nkf.a(ms9Var2);
        ms9Var2.setOnClickListener(new i65(this, frameLayout32, ms9Var2, (byte) 1));
        this.u2.addView(ms9Var2, zdf.e(-2, 58, 5));
        b95Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.R1, 0, true, new k25((Object) this, (byte) 3), this.K0);
        this.S1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return this.W1 ? on6.M0(2131749852, null) : m14.m(on6.a0(null, null, 2131749761, this.X1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // k01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        z2b z2bVar = this.u2;
        if (z2bVar == null) {
            return;
        }
        int i2 = cm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        z2bVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / cm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        bn9 bn9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != bn9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == bn9Var) {
                f = bn9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.L);
                M = cm.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                gfa gfaVar = this.y2;
                if (z) {
                    gfaVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == bn9Var) {
                        bn9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = bn9Var.getY() + view4.getY() + cm.M(6.0f);
                    }
                    float h = zh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = bn9Var.getChildCount() > 0 ? bn9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    gfaVar.setTranslationY(max2 - cm.M(6.0f));
                    gfaVar.setVisibility(0);
                    M = Math.max(M, Math.round(((cm.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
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
        this.v2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.L);
        M = cm.M(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        gfa gfaVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // k01
    public final void R0() {
        super.R0();
        z2b z2bVar = this.u2;
        if (z2bVar != null) {
            z2bVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, ksc kscVar) {
        boolean z;
        boolean z2;
        long j;
        reb rebVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        o3d o3dVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        reb rebVar2;
        reb rebVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((disallowedGiftsSettings4 = this.U1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(zqc.k(this.Y1));
            this.t2 = true;
            arrayList.add(zqc.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                zqc q = zqc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                zqc q2 = zqc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                zqc q3 = zqc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = n75.b;
                    zqc M = zqc.M(n75.class);
                    M.v = 1;
                    M.H = (m65) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        afb v = afb.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new bo1(this, b)).collect(Collectors.toCollection(new co1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new zh(b2)).collect(Collectors.toCollection(new co1((byte) 0)));
        }
        if (this.V1 != ztc.h(this.R1).e() && (rebVar3 = this.g2) != null) {
            ArrayList arrayList5 = rebVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !j88.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (ep7.s1(this.R1).q4.H2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.U1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (rebVar2 = this.g2) == null || rebVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.U1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(zqc.F(cm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(zqc.F(cm.M(16.0f)));
        } else {
            arrayList.add(zqc.k(this.Y1));
        }
        arrayList.add(zqc.k(this.a2));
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
            arrayList6.add(on6.M0(2131749863, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.U1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(on6.M0(2131749859, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(on6.M0(2131749862, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(zqc.n(this.x2, 52));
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
                    o3dVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    o3dVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                o3dVar.b();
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
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(i83Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !j88.p(starGift3)) {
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
                    zqc i11 = n75.i(i10, starGift4, i10 == this.i2, starGift4.limited && (disallowedGiftsSettings2 = this.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(n75.i(i12, starGift, i12 == this.i2, starGift.limited && (disallowedGiftsSettings = this.U1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (rebVar = this.g2) != null && !rebVar.j) {
            rebVar.a();
            zqc q4 = zqc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zqc q5 = zqc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zqc q6 = zqc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            zqc q7 = zqc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            zqc q8 = zqc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            zqc q9 = zqc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(zqc.F(cm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i >= bn9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? bn9Var.getHeight() : f;
            }
            View childAt = bn9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return bn9Var.getY() + childAt.getY();
            }
            if (U > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void V0(boolean z) {
        this.l2 = z;
        this.S1.O(false);
    }

    public final void W0() {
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
                    m65 m65Var = new m65(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(m65Var);
                    if (g31.b()) {
                        if (m65Var.f() > j) {
                            j = m65Var.f();
                        }
                    } else if (m65Var.h() != null && yj0.h().j()) {
                        pa5 pa5Var = new pa5();
                        pa5Var.c = "inapp";
                        pa5Var.b = m65Var.h();
                        arrayList2.add(pa5Var.a());
                    }
                }
            }
            if (g31.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((m65) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                yj0.h().o(arrayList2, new z65(this));
            }
        }
        if (arrayList.isEmpty()) {
            np0.l(this.R1, null, new gp3(this, (byte) 12));
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if (i == v18.o5) {
            W0();
            return;
        }
        if (i == v18.I3) {
            ksc kscVar2 = this.S1;
            if (kscVar2 != null) {
                kscVar2.O(true);
                return;
            }
            return;
        }
        if (i != v18.G0) {
            if (i != v18.L3) {
                if (i == v18.J3 && objArr[1] == this.g2 && (kscVar = this.S1) != null) {
                    kscVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new d51(this.c, this.K0).s(starGift.sticker, on6.M0(2131749880, null), cm.V2(on6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            ksc kscVar3 = this.S1;
            if (kscVar3 != null) {
                kscVar3.O(true);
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
            TLRPC.UserFull Y1 = ep7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == ztc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.U1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    y40.w(on6.a0(null, null, 2131743264, gl3.s(j)), d51.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            ksc kscVar4 = this.S1;
            if (kscVar4 != null) {
                kscVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            ksc kscVar5 = this.S1;
            if (kscVar5 != null) {
                kscVar5.O(true);
            }
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        v18.f(i).n(this, v18.o5);
        v18.f(i).n(this, v18.I3);
        v18.f(i).n(this, v18.G0);
        v18.f(i).n(this, v18.L3);
        v18.f(i).n(this, v18.J3);
    }

    @Override // jz0
    public final void k0() {
        try {
            super.k0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (ep7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.U1;
        if (disallowedGiftsSettings == null || !disallowedGiftsSettings.disallow_premium_gifts || !disallowedGiftsSettings.disallow_unique_stargifts || !disallowedGiftsSettings.disallow_limited_stargifts || !disallowedGiftsSettings.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            y40.w(on6.a0(null, null, 2131743264, gl3.s(this.V1)), d51.b0(S), R.raw.error, 36);
        }
    }

    public u75(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
