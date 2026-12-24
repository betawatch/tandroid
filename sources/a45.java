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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a45 extends sz0 implements tw7 {
    public g55 A2;
    public boolean B2;
    public final int O1;
    public jmc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ma4 Y1;
    public final m35 Z1;
    public final h31 a2;
    public final h31 b2;
    public final ArrayList c2;
    public final r8b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public lab m2;
    public final ud6 n2;
    public final TextView o2;
    public final TextView p2;
    public boolean q2;
    public final dxa r2;
    public final mn0 s2;
    public final View t2;
    public final View u2;
    public final k9a v2;
    public final nwc w2;
    public final ArrayList x2;
    public boolean y2;
    public int z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a45(final Context context, final int i, final long j, List list, final cqc cqcVar) {
        super(context, (e) null, false, false, (k0c) null);
        a73 a73Var;
        String str;
        int i2;
        byte b;
        int i3;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        f35 f35Var = new f35(this);
        a73 a73Var2 = a73.h;
        this.s2 = new mn0(0, f35Var, a73Var2, 320L, false);
        this.x2 = new ArrayList();
        this.z2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = znc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i4 = p0c.V5;
        q0(i4);
        H(i4);
        this.d2 = a9b.v(i, false).D(znc.h(i).e(), true);
        a9b.v(i, false).U();
        mf0 mf0Var = new mf0(context);
        mf0Var.setImportantForAccessibility(2);
        ad0 ad0Var = new ad0((k0c) null);
        if (j > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            String l = moc.l(Z1);
            this.U1 = l;
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
            TLRPC.UserFull a2 = pk7.u1(i).a2(j);
            this.R1 = (j == znc.h(i).e() || a2 == null) ? null : a2.disallowed_stargifts;
            if (a2 == null) {
                pk7.u1(i).h3(Z1, 0, true, null);
            }
            a73Var = a73Var2;
            str = l;
        } else {
            a73Var = a73Var2;
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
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
        lab labVar = new lab(context, 70, 0);
        this.m2 = labVar;
        b6Var.addView(labVar, n6f.c(-1.0f, -1));
        mf0Var.setRoundRadius(bm.M(42.0f));
        b6Var.addView(mf0Var, n6f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        bdf.a(mf0Var);
        mf0Var.setOnClickListener(new xz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, n6f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.o2 = textView;
        xu2.r(textView, 1, 20.0f);
        int i5 = p0c.d5;
        r1c.X(textView, i5, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, n6f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(in5.a(textView.getText(), textView.getPaint()));
        ud6 ud6Var = new ud6(context, this.H0);
        int i6 = p0c.Rc;
        r1c.G(ud6Var, i6, this.H0);
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, i5, this.H0);
        ud6Var.setGravity(17);
        ud6Var.setLineSpacing(bm.M(2.33f), 1.0f);
        linearLayout.addView(ud6Var, n6f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(wi6.M0(2131749986, null));
        ud6Var.setText(TextUtils.concat(bm.W2(wi6.a0(null, null, 2131749985, str)), " ", bm.H2(bm.m2(wi6.M0(2131749984, null), new fp3((byte) 8)), true)));
        ud6Var.setMaxWidth(in5.a(ud6Var.getText(), ud6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.p2 = textView2;
        xu2.r(textView2, 1, 20.0f);
        r1c.X(textView2, i5, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, n6f.t(-1, -2, 1, 4, 0, 4, 0));
        h31 h31Var = new h31(context, this.H0, (byte) 3);
        this.a2 = h31Var;
        r1c.G(h31Var, i6, this.H0);
        h31Var.setTextSize(1, 14.0f);
        r1c.X(h31Var, i5, this.H0);
        h31Var.setGravity(17);
        boolean z2 = z;
        h31 h31Var2 = new h31(context, this.H0, (byte) 4);
        this.b2 = h31Var2;
        r1c.G(h31Var2, i6, this.H0);
        h31Var2.setTextSize(1, 14.0f);
        r1c.X(h31Var2, i5, this.H0);
        h31Var2.setGravity(17);
        h31Var2.setAlpha(0.0f);
        h31Var2.setScaleX(0.85f);
        h31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(h31Var, n6f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(h31Var2, n6f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(wi6.M0(j < 0 ? 2131749865 : z2 ? 2131749856 : 2131749866, null));
        byte b2 = 9;
        int i7 = xw7.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, n6f.t(-2, -2, 1, 0, 9, 0, 4));
            ud6 ud6Var2 = new ud6(context, this.H0);
            r1c.G(ud6Var2, i6, this.H0);
            ud6Var2.setTextSize(1, 14.0f);
            r1c.X(ud6Var2, i5, this.H0);
            ud6Var2.setGravity(17);
            linearLayout2.addView(ud6Var2, n6f.t(-2, -2, 1, 26, 4, 26, 6));
            h31Var.setText(wi6.M0(2131749855, null));
            ud6Var2.setText(wi6.M0(2131749854, null));
            this.n2 = ud6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, n6f.t(-1, -2, 1, 0, 9, 0, 6));
                r8b D = a9b.v(i, false).D(j, true);
                i2 = i7;
                b = 8;
                rh7 rh7Var = new rh7((Object) this, (Object) D, j, (Object) cqcVar, (Object) context, (byte) 7);
                rh7Var.run();
                h31Var.addOnAttachStateChangeListener(new id(rh7Var, b2));
                i3 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                xw7.f(i).h(h31Var, i2, new nx1(D, rh7Var, (byte) 26));
                ma4 ma4Var = new ma4(i3, false);
                this.Y1 = ma4Var;
                ma4Var.O = new es0(this, b);
                this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(ma4Var);
                this.j1.setSelectorType(9);
                this.j1.setSelectorDrawableColor(0);
                m35 m35Var = new m35();
                this.Z1 = m35Var;
                m35Var.C = false;
                m35Var.m = false;
                m35Var.n(350L);
                m35Var.o(a73Var);
                m35Var.D = (byte) 40;
                this.j1.setItemAnimator(m35Var);
                this.j1.setOnItemClickListener(new ph9() { // from class: k35
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // ph9
                    public final void e(int i8, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        a45 a45Var = a45.this;
                        iy0 iy0Var = a45Var.c;
                        byte b3 = 1;
                        ykc G = a45Var.P1.G(i8 - 1);
                        if (G == null || !G.J(t35.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof t25;
                        Context context2 = context;
                        int i9 = i;
                        cqc cqcVar2 = cqcVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new n35(a45Var, context2, i9, (t25) obj, a45Var.S1, new g35(a45Var, cqcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            r8b r8bVar = a45Var.d2;
                            long j2 = j;
                            if (r8bVar != null && a45Var.h2 == a45Var.f2) {
                                ArrayList arrayList = r8bVar.l;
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
                                if (savedStarGift == null || l38.p(savedStarGift.gift)) {
                                    return;
                                }
                                o35 o35Var = new o35(a45Var, a45Var.getContext(), i9, znc.h(i9).e(), a45Var.H0);
                                o35Var.n2(savedStarGift, null);
                                o35Var.c2(j2, new qhc((Object) a45Var, (Object) o35Var, j2, (Object) cqcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    kh0 kh0Var = new kh0();
                                    kh0Var.a = true;
                                    kh0Var.e = true;
                                    p35 p35Var = new p35(j2, starGift.title, starGift.id, a45Var.H0, iy0Var.getViewTreeObserver(), new h35());
                                    p35Var.f = new nx1(a45Var, cqcVar2, (byte) 25);
                                    T.showAsSheet(p35Var, kh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                q00.V0(context2, a45Var.H0, i9, j2, starGift.id, new g35(a45Var, cqcVar2, b3));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new j41(iy0Var, a45Var.H0).R(starGift.getDocument(), bm.W2(wi6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                ef7 ef7Var = new ef7((Object) a45Var, (Object) context2, i9, (Object) starGift, (Object) cqcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    de deVar = new de(3, null, a45Var.getContext());
                                    deVar.r(500L);
                                    TLMethod_payments_checkCanSendGift tLMethod_payments_checkCanSendGift = new TLMethod_payments_checkCanSendGift();
                                    tLMethod_payments_checkCanSendGift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(tLMethod_payments_checkCanSendGift, new fv0((Object) a45Var, (Object) deVar, (Object) ef7Var, (Object) cqcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || znc.h(i9).p()) {
                                    ef7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    yv8 yv8Var = new yv8(T2, i9, null, null, starGift, a45Var.H0);
                                    mf0 mf0Var2 = new mf0(a45Var.getContext());
                                    om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                                    mf0Var2.setImageDrawable(omVar);
                                    mf0Var2.addOnAttachStateChangeListener(new lq1(omVar, (byte) 1));
                                    omVar.i(starGift.getDocument(), false);
                                    yv8Var.s2 = mf0Var2;
                                    yv8Var.show();
                                    omVar.f();
                                    return;
                                }
                                return;
                            }
                            k0c k0cVar = a45Var.H0;
                            if (context2 != null) {
                                ry0 g = nu9.g(1, k0cVar, context2, false);
                                LinearLayout i11 = nu9.i(context2, 1);
                                i11.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                                i11.setClipChildren(false);
                                i11.setClipToPadding(false);
                                mf0 mf0Var3 = new mf0(context2);
                                fbb.g1(mf0Var3.getImageReceiver(), starGift, xw7.p2);
                                i11.addView(mf0Var3, n6f.t(xw7.p2, xw7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                xu2.s(textView3, p0c.d5, k0cVar, 1, 20.0f);
                                nu9.q(textView3, 17, null, 2131749869);
                                TextView j3 = nu9.j(i11, textView3, n6f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                j3.setTextSize(1, 14.0f);
                                j3.setTypeface(bm.o());
                                j3.setGravity(17);
                                vu8.y(j3, p0c.k7, k0cVar, null, 2131749870);
                                i11.addView(j3, n6f.t(-1, -2, 17, 20, 0, 20, 4));
                                vvb vvbVar = new vvb(context2, k0cVar);
                                if (starGift.first_sale_date != 0) {
                                    vvbVar.h(starGift.first_sale_date, wi6.M0(2131749872, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    vvbVar.h(starGift.last_sale_date, wi6.M0(2131749871, null));
                                }
                                vvbVar.g(wi6.M0(2131749868, null), fbb.c1(false, "⭐️ ".concat(wi6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    fbb.D0(vvbVar, i9, starGift, k0cVar);
                                }
                                i11.addView(vvbVar, n6f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                l61 l61Var = new l61(k0cVar, context2, true);
                                l61Var.i(wi6.M0(2131747424, null), false, true);
                                i11.addView(l61Var, n6f.o(-1, 48));
                                g.N = i11;
                                ry0[] ry0VarArr = {g};
                                ry0VarArr[0].R0 = false;
                                l61Var.setOnClickListener(new g5(ry0VarArr, (byte) 6));
                                ry0VarArr[0].F();
                                e T3 = LaunchActivity.T();
                                if (!bm.S1() && !bm.w1(T3)) {
                                    ry0VarArr[0].U(T3);
                                }
                                ry0VarArr[0].show();
                            }
                        }
                    }
                });
                X0();
                this.P1.O(false);
                S0();
                if (yk0.a(i).c(j)) {
                    W0(true);
                }
                xw7.f(i).b(this, xw7.r5);
                xw7.f(i).b(this, xw7.L3);
                xw7.f(i).b(this, xw7.G0);
                xw7.f(i).b(this, xw7.O3);
                xw7.f(i).b(this, i2);
                this.k1.setTitle(F0());
                xw7.i(this.k1.getTitleTextView());
                bm.F2(this.k1);
                this.r1 = false;
                x45 x45Var = this.V0;
                oh0 oh0Var = new oh0(x45Var, new f35(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.t2 = view;
                frameLayout3.addView(view, n6f.e(-1, 0, 48));
                View view2 = this.t2;
                int i8 = this.s0;
                bm.z3(view2, i8, 0, i8, 0);
                View view3 = this.t2;
                view3.setBackground(oh0Var.b(view3));
                this.u2 = new View(context);
                nwc nwcVar = new nwc(-2, this.H0, context, true);
                this.w2 = nwcVar;
                nwcVar.r = 12;
                int i9 = p0c.t6;
                nwcVar.i(i9, p0c.A6, i9, p0c.c6, p0c.X5);
                nwc nwcVar2 = this.w2;
                sm0 sm0Var = oh0Var.c;
                qm0 c = sm0Var.c(nwcVar2, null, false);
                c.q(v7e.m(this.H0));
                c.s(bm.M(20.0f));
                c.r(bm.M(6.0f));
                nwcVar2.setBlurredBackground(c);
                this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
                this.w2.setDelegate(new gm3(this, b));
                k9a k9aVar = new k9a(this, context, new TextPaint(1), (byte) 17);
                this.v2 = k9aVar;
                k9aVar.addView(this.w2, n6f.e(-2, 52, 51));
                this.v2.setVisibility(b);
                frameLayout3.addView(this.v2, n6f.e(-1, 52, 48));
                k9a k9aVar2 = this.v2;
                int i10 = this.s0;
                bm.z3(k9aVar2, i10, 0, i10, 0);
                dxa dxaVar = new dxa(context, this.H0);
                this.r2 = dxaVar;
                dxaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.r2.setTitle(F0());
                this.r2.setTitlesAlpha(0.0f);
                this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
                oh0Var.j(frameLayout3, this.j1, this.r2, this.H0);
                dxa dxaVar2 = this.r2;
                int i11 = this.s0;
                bm.z3(dxaVar2, i11, 0, i11, 0);
                this.r2.setBackground(null);
                jn9 jn9Var = new jn9(i, this.H0, context);
                qm0 c2 = sm0Var.c(jn9Var, null, false);
                c2.q(v7e.m(this.H0));
                c2.s(bm.M(23.0f));
                c2.r(bm.M(6.0f));
                jn9Var.setBackground(c2);
                bdf.a(jn9Var);
                jn9Var.setOnClickListener(new p25(this, frameLayout3, jn9Var, (byte) 1));
                this.r2.addView(jn9Var, n6f.e(-2, 58, 5));
                x45Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, n6f.t(-2, -2, 1, 0, 9, 0, 4));
            xw7.i(h31Var);
            h31Var.setText(sy3.m(bm.W2(wi6.a0(null, null, 2131749864, str)), h31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i7;
        i3 = 3;
        b = 8;
        ma4 ma4Var2 = new ma4(i3, false);
        this.Y1 = ma4Var2;
        ma4Var2.O = new es0(this, b);
        this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(ma4Var2);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        m35 m35Var2 = new m35();
        this.Z1 = m35Var2;
        m35Var2.C = false;
        m35Var2.m = false;
        m35Var2.n(350L);
        m35Var2.o(a73Var);
        m35Var2.D = (byte) 40;
        this.j1.setItemAnimator(m35Var2);
        this.j1.setOnItemClickListener(new ph9() { // from class: k35
            /* JADX WARN: Multi-variable type inference failed */
            @Override // ph9
            public final void e(int i82, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                a45 a45Var = a45.this;
                iy0 iy0Var = a45Var.c;
                byte b3 = 1;
                ykc G = a45Var.P1.G(i82 - 1);
                if (G == null || !G.J(t35.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof t25;
                Context context2 = context;
                int i92 = i;
                cqc cqcVar2 = cqcVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new n35(a45Var, context2, i92, (t25) obj, a45Var.S1, new g35(a45Var, cqcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    r8b r8bVar = a45Var.d2;
                    long j2 = j;
                    if (r8bVar != null && a45Var.h2 == a45Var.f2) {
                        ArrayList arrayList = r8bVar.l;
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
                        if (savedStarGift == null || l38.p(savedStarGift.gift)) {
                            return;
                        }
                        o35 o35Var = new o35(a45Var, a45Var.getContext(), i92, znc.h(i92).e(), a45Var.H0);
                        o35Var.n2(savedStarGift, null);
                        o35Var.c2(j2, new qhc((Object) a45Var, (Object) o35Var, j2, (Object) cqcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            kh0 kh0Var = new kh0();
                            kh0Var.a = true;
                            kh0Var.e = true;
                            p35 p35Var = new p35(j2, starGift.title, starGift.id, a45Var.H0, iy0Var.getViewTreeObserver(), new h35());
                            p35Var.f = new nx1(a45Var, cqcVar2, (byte) 25);
                            T.showAsSheet(p35Var, kh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        q00.V0(context2, a45Var.H0, i92, j2, starGift.id, new g35(a45Var, cqcVar2, b3));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new j41(iy0Var, a45Var.H0).R(starGift.getDocument(), bm.W2(wi6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        ef7 ef7Var = new ef7((Object) a45Var, (Object) context2, i92, (Object) starGift, (Object) cqcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            de deVar = new de(3, null, a45Var.getContext());
                            deVar.r(500L);
                            TLMethod_payments_checkCanSendGift tLMethod_payments_checkCanSendGift = new TLMethod_payments_checkCanSendGift();
                            tLMethod_payments_checkCanSendGift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i92).sendRequest(tLMethod_payments_checkCanSendGift, new fv0((Object) a45Var, (Object) deVar, (Object) ef7Var, (Object) cqcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || znc.h(i92).p()) {
                            ef7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            yv8 yv8Var = new yv8(T2, i92, null, null, starGift, a45Var.H0);
                            mf0 mf0Var2 = new mf0(a45Var.getContext());
                            om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                            mf0Var2.setImageDrawable(omVar);
                            mf0Var2.addOnAttachStateChangeListener(new lq1(omVar, (byte) 1));
                            omVar.i(starGift.getDocument(), false);
                            yv8Var.s2 = mf0Var2;
                            yv8Var.show();
                            omVar.f();
                            return;
                        }
                        return;
                    }
                    k0c k0cVar = a45Var.H0;
                    if (context2 != null) {
                        ry0 g = nu9.g(1, k0cVar, context2, false);
                        LinearLayout i112 = nu9.i(context2, 1);
                        i112.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        i112.setClipChildren(false);
                        i112.setClipToPadding(false);
                        mf0 mf0Var3 = new mf0(context2);
                        fbb.g1(mf0Var3.getImageReceiver(), starGift, xw7.p2);
                        i112.addView(mf0Var3, n6f.t(xw7.p2, xw7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        xu2.s(textView3, p0c.d5, k0cVar, 1, 20.0f);
                        nu9.q(textView3, 17, null, 2131749869);
                        TextView j3 = nu9.j(i112, textView3, n6f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        j3.setTextSize(1, 14.0f);
                        j3.setTypeface(bm.o());
                        j3.setGravity(17);
                        vu8.y(j3, p0c.k7, k0cVar, null, 2131749870);
                        i112.addView(j3, n6f.t(-1, -2, 17, 20, 0, 20, 4));
                        vvb vvbVar = new vvb(context2, k0cVar);
                        if (starGift.first_sale_date != 0) {
                            vvbVar.h(starGift.first_sale_date, wi6.M0(2131749872, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            vvbVar.h(starGift.last_sale_date, wi6.M0(2131749871, null));
                        }
                        vvbVar.g(wi6.M0(2131749868, null), fbb.c1(false, "⭐️ ".concat(wi6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            fbb.D0(vvbVar, i92, starGift, k0cVar);
                        }
                        i112.addView(vvbVar, n6f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        l61 l61Var = new l61(k0cVar, context2, true);
                        l61Var.i(wi6.M0(2131747424, null), false, true);
                        i112.addView(l61Var, n6f.o(-1, 48));
                        g.N = i112;
                        ry0[] ry0VarArr = {g};
                        ry0VarArr[0].R0 = false;
                        l61Var.setOnClickListener(new g5(ry0VarArr, (byte) 6));
                        ry0VarArr[0].F();
                        e T3 = LaunchActivity.T();
                        if (!bm.S1() && !bm.w1(T3)) {
                            ry0VarArr[0].U(T3);
                        }
                        ry0VarArr[0].show();
                    }
                }
            }
        });
        X0();
        this.P1.O(false);
        S0();
        if (yk0.a(i).c(j)) {
        }
        xw7.f(i).b(this, xw7.r5);
        xw7.f(i).b(this, xw7.L3);
        xw7.f(i).b(this, xw7.G0);
        xw7.f(i).b(this, xw7.O3);
        xw7.f(i).b(this, i2);
        this.k1.setTitle(F0());
        xw7.i(this.k1.getTitleTextView());
        bm.F2(this.k1);
        this.r1 = false;
        x45 x45Var2 = this.V0;
        oh0 oh0Var2 = new oh0(x45Var2, new f35(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.t2 = view4;
        frameLayout32.addView(view4, n6f.e(-1, 0, 48));
        View view22 = this.t2;
        int i82 = this.s0;
        bm.z3(view22, i82, 0, i82, 0);
        View view32 = this.t2;
        view32.setBackground(oh0Var2.b(view32));
        this.u2 = new View(context);
        nwc nwcVar3 = new nwc(-2, this.H0, context, true);
        this.w2 = nwcVar3;
        nwcVar3.r = 12;
        int i92 = p0c.t6;
        nwcVar3.i(i92, p0c.A6, i92, p0c.c6, p0c.X5);
        nwc nwcVar22 = this.w2;
        sm0 sm0Var2 = oh0Var2.c;
        qm0 c3 = sm0Var2.c(nwcVar22, null, false);
        c3.q(v7e.m(this.H0));
        c3.s(bm.M(20.0f));
        c3.r(bm.M(6.0f));
        nwcVar22.setBlurredBackground(c3);
        this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        this.w2.setDelegate(new gm3(this, b));
        k9a k9aVar3 = new k9a(this, context, new TextPaint(1), (byte) 17);
        this.v2 = k9aVar3;
        k9aVar3.addView(this.w2, n6f.e(-2, 52, 51));
        this.v2.setVisibility(b);
        frameLayout32.addView(this.v2, n6f.e(-1, 52, 48));
        k9a k9aVar22 = this.v2;
        int i102 = this.s0;
        bm.z3(k9aVar22, i102, 0, i102, 0);
        dxa dxaVar3 = new dxa(context, this.H0);
        this.r2 = dxaVar3;
        dxaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.r2.setTitle(F0());
        this.r2.setTitlesAlpha(0.0f);
        this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
        oh0Var2.j(frameLayout32, this.j1, this.r2, this.H0);
        dxa dxaVar22 = this.r2;
        int i112 = this.s0;
        bm.z3(dxaVar22, i112, 0, i112, 0);
        this.r2.setBackground(null);
        jn9 jn9Var2 = new jn9(i, this.H0, context);
        qm0 c22 = sm0Var2.c(jn9Var2, null, false);
        c22.q(v7e.m(this.H0));
        c22.s(bm.M(23.0f));
        c22.r(bm.M(6.0f));
        jn9Var2.setBackground(c22);
        bdf.a(jn9Var2);
        jn9Var2.setOnClickListener(new p25(this, frameLayout32, jn9Var2, (byte) 1));
        this.r2.addView(jn9Var2, n6f.e(-2, 58, 5));
        x45Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.O1, 0, true, new ny4((Object) this, (byte) 3), this.H0);
        this.P1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        return this.T1 ? wi6.M0(2131749839, null) : sy3.m(wi6.a0(null, null, 2131749748, this.U1), null, false, null, 0);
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
        dxa dxaVar = this.r2;
        if (dxaVar == null) {
            return;
        }
        int i2 = bm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        dxaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / bm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.q2 ? this.o2 : this.p2;
        float f4 = Float.NaN;
        bi9 bi9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != bi9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == bi9Var) {
                f = bi9Var.getY() + height;
                this.s2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.I);
                M = bm.M(6.0f) + currentActionBarHeight + i2;
                z = this.y2;
                k9a k9aVar = this.v2;
                if (z) {
                    k9aVar.setVisibility(8);
                } else {
                    View view3 = this.u2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == bi9Var) {
                        bi9Var.getClass();
                        this.z2 = RecyclerView.U(view4);
                        f4 = bi9Var.getY() + view4.getY() + bm.M(6.0f);
                    }
                    float h = oh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = bi9Var.getChildCount() > 0 ? bi9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.z2 < 0 || RecyclerView.U(childAt) <= this.z2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    k9aVar.setTranslationY(max2 - bm.M(6.0f));
                    k9aVar.setVisibility(0);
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
        this.s2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.I);
        M = bm.M(6.0f) + currentActionBarHeight + i2;
        z = this.y2;
        k9a k9aVar2 = this.v2;
        if (z) {
        }
        view = this.t2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // sz0
    public final void S0() {
        super.S0();
        dxa dxaVar = this.r2;
        if (dxaVar != null) {
            dxaVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        boolean z2;
        long j;
        r8b r8bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        nwc nwcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        r8b r8bVar2;
        r8b r8bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.y2 = false;
        this.q2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(ykc.k(this.V1));
            this.q2 = true;
            arrayList.add(ykc.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                ykc q = ykc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                ykc q2 = ykc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                ykc q3 = ykc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = t35.b;
                    ykc M = ykc.M(t35.class);
                    M.v = 1;
                    M.H = (t25) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        a9b v = a9b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new dn1(this, b)).collect(Collectors.toCollection(new en1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yh(b2)).collect(Collectors.toCollection(new en1((byte) 0)));
        }
        if (this.S1 != znc.h(this.O1).e() && (r8bVar3 = this.d2) != null) {
            ArrayList arrayList5 = r8bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !l38.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (pk7.u1(this.O1).n4.M2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (r8bVar2 = this.d2) == null || r8bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(ykc.F(bm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(ykc.F(bm.M(16.0f)));
        } else {
            arrayList.add(ykc.k(this.V1));
        }
        arrayList.add(ykc.k(this.X1));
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
            arrayList6.add(wi6.M0(2131749850, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(wi6.M0(2131749846, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(wi6.M0(2131749849, null));
        if ((this.j2 || this.l2) && !this.k2) {
            this.h2 = this.g2;
        }
        arrayList.add(ykc.n(this.u2, 52));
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
                    nwcVar = this.w2;
                    if (i5 >= size3) {
                        break;
                    }
                    nwcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                nwcVar.b();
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
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(a73Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !l38.p(starGift3)) {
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
                    ykc i11 = t35.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(t35.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (r8bVar = this.d2) != null && !r8bVar.j) {
            r8bVar.a();
            ykc q4 = ykc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ykc q5 = ykc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ykc q6 = ykc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            ykc q7 = ykc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            ykc q8 = ykc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            ykc q9 = ykc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(ykc.F(bm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i >= bi9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? bi9Var.getHeight() : f;
            }
            View childAt = bi9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return bi9Var.getY() + childAt.getY();
            }
            if (U > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void W0(boolean z) {
        this.i2 = z;
        this.P1.O(false);
    }

    public final void X0() {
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
                    t25 t25Var = new t25(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(t25Var);
                    if (l21.b()) {
                        if (t25Var.f() > j) {
                            j = t25Var.f();
                        }
                    } else if (t25Var.h() != null && mj0.h().j()) {
                        j5 j5Var = new j5();
                        j5Var.b = "inapp";
                        j5Var.a = t25Var.h();
                        arrayList2.add(j5Var.a());
                    }
                }
            }
            if (l21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((t25) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                mj0.h().o(arrayList2, new f35(this));
            }
        }
        if (arrayList.isEmpty()) {
            vo0.l(this.O1, null, new zh3(this, (byte) 13));
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if (i == xw7.r5) {
            X0();
            return;
        }
        if (i == xw7.L3) {
            jmc jmcVar2 = this.P1;
            if (jmcVar2 != null) {
                jmcVar2.O(true);
                return;
            }
            return;
        }
        if (i != xw7.G0) {
            if (i != xw7.O3) {
                if (i == xw7.M3 && objArr[1] == this.d2 && (jmcVar = this.P1) != null) {
                    jmcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new j41(this.c, this.H0).s(starGift.sticker, wi6.M0(2131749867, null), bm.W2(wi6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            jmc jmcVar3 = this.P1;
            if (jmcVar3 != null) {
                jmcVar3.O(true);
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
            TLRPC.UserFull a2 = pk7.u1(i3).a2(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == znc.h(i3).e() || a2 == null) ? null : a2.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    o40.w(wi6.a0(null, null, 2131743219, qi3.s(j)), j41.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            jmc jmcVar4 = this.P1;
            if (jmcVar4 != null) {
                jmcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            jmc jmcVar5 = this.P1;
            if (jmcVar5 != null) {
                jmcVar5.O(true);
            }
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        xw7.f(i).n(this, xw7.r5);
        xw7.f(i).n(this, xw7.L3);
        xw7.f(i).n(this, xw7.G0);
        xw7.f(i).n(this, xw7.O3);
        xw7.f(i).n(this, xw7.M3);
    }

    @Override // ry0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (pk7.u1(i).y2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.R1;
        if (disallowedGiftsSettings == null || !disallowedGiftsSettings.disallow_premium_gifts || !disallowedGiftsSettings.disallow_unique_stargifts || !disallowedGiftsSettings.disallow_limited_stargifts || !disallowedGiftsSettings.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            o40.w(wi6.a0(null, null, 2131743219, qi3.s(this.S1)), j41.b0(T), R.raw.error, 36);
        }
    }

    public a45(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
