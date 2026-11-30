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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qz4 extends oy0 implements hq7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public w05 D2;
    public boolean E2;
    public final int S1;
    public jdc T1;
    public List U1;
    public TLRPC.DisallowedGiftsSettings V1;
    public final long W1;
    public final boolean X1;
    public final String Y1;
    public final b6 Z1;
    public final FrameLayout a2;
    public final LinearLayout b2;
    public final b84 c2;
    public final cz4 d2;
    public final c21 e2;
    public final c21 f2;
    public final ArrayList g2;
    public final v0b h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public o2b p2;
    public final v86 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final cpa u2;
    public final fm0 v2;
    public final View w2;
    public final View x2;
    public final st y2;
    public final tmc z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0443  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qz4(final Context context, final int i, final long j, List list, final ngc ngcVar) {
        super(context, null, false, false, null);
        v43 v43Var;
        String str;
        int i2;
        int i3;
        int i4;
        this.g2 = new ArrayList();
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        uy4 uy4Var = new uy4(this);
        v43 v43Var2 = v43.h;
        this.v2 = new fm0(0, uy4Var, v43Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.S1 = i;
        this.W1 = j;
        boolean z = wec.h(i).e() == j;
        this.X1 = z;
        this.U1 = list;
        int i5 = xrb.b6;
        u0(i5);
        L(i5);
        this.h2 = e1b.v(i, false).D(wec.h(i).e(), true);
        e1b.v(i, false).U();
        de0 de0Var = new de0(context);
        de0Var.setImportantForAccessibility(2);
        rb0 rb0Var = new rb0((trb) null);
        if (j > 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
            String l = jfc.l(X1);
            this.Y1 = l;
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
            TLRPC.UserFull Y1 = ef7.s1(i).Y1(j);
            this.V1 = (j == wec.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                ef7.s1(i).f3(X1, 0, true, null);
            }
            v43Var = v43Var2;
            str = l;
        } else {
            v43Var = v43Var2;
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.Y1 = str;
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
        this.u1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.Z1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        o2b o2bVar = new o2b(context, 70, 0);
        this.p2 = o2bVar;
        b6Var.addView(o2bVar, rwe.c(-1.0f, -1));
        de0Var.setRoundRadius(hl.M(42.0f));
        b6Var.addView(de0Var, rwe.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        c3f.a(de0Var);
        de0Var.setOnClickListener(new ly(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, rwe.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        ls2.s(textView, 1, 20.0f);
        int i6 = xrb.j5;
        vsb.X(textView, i6, this.J0);
        textView.setGravity(17);
        linearLayout.addView(textView, rwe.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ni5.a(textView.getText(), textView.getPaint()));
        v86 v86Var = new v86(context, this.J0);
        int i7 = xrb.Xc;
        vsb.G(v86Var, i7, this.J0);
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, i6, this.J0);
        v86Var.setGravity(17);
        v86Var.setLineSpacing(hl.M(2.33f), 1.0f);
        linearLayout.addView(v86Var, rwe.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(xd6.M0(2131750025, null));
        v86Var.setText(TextUtils.concat(hl.T2(xd6.a0(null, null, 2131750024, str)), " ", hl.E2(hl.j2(xd6.M0(2131750023, null), new wm3((byte) 9)), true)));
        v86Var.setMaxWidth(ni5.a(v86Var.getText(), v86Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        ls2.s(textView2, 1, 20.0f);
        vsb.X(textView2, i6, this.J0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, rwe.t(-1, -2, 1, 4, 0, 4, 0));
        c21 c21Var = new c21(context, this.J0, (byte) 3);
        this.e2 = c21Var;
        vsb.G(c21Var, i7, this.J0);
        c21Var.setTextSize(1, 14.0f);
        vsb.X(c21Var, i6, this.J0);
        c21Var.setGravity(17);
        boolean z2 = z;
        c21 c21Var2 = new c21(context, this.J0, (byte) 4);
        this.f2 = c21Var2;
        vsb.G(c21Var2, i7, this.J0);
        c21Var2.setTextSize(1, 14.0f);
        vsb.X(c21Var2, i6, this.J0);
        c21Var2.setGravity(17);
        c21Var2.setAlpha(0.0f);
        c21Var2.setScaleX(0.85f);
        c21Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(c21Var, rwe.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(c21Var2, rwe.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(xd6.M0(j < 0 ? 2131749903 : z2 ? 2131749894 : 2131749904, null));
        byte b = 8;
        int i8 = lq7.H3;
        if (z2) {
            linearLayout2.addView(frameLayout2, rwe.t(-2, -2, 1, 0, 9, 0, 4));
            v86 v86Var2 = new v86(context, this.J0);
            vsb.G(v86Var2, i7, this.J0);
            v86Var2.setTextSize(1, 14.0f);
            vsb.X(v86Var2, i6, this.J0);
            v86Var2.setGravity(17);
            linearLayout2.addView(v86Var2, rwe.t(-2, -2, 1, 26, 4, 26, 6));
            c21Var.setText(xd6.M0(2131749893, null));
            v86Var2.setText(xd6.M0(2131749892, null));
            this.q2 = v86Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, rwe.t(-1, -2, 1, 0, 9, 0, 6));
                v0b D = e1b.v(i, false).D(j, true);
                i2 = i8;
                i3 = 9;
                nc7 nc7Var = new nc7((Object) this, (Object) D, j, (Object) ngcVar, (Object) context, (byte) 7);
                nc7Var.run();
                c21Var.addOnAttachStateChangeListener(new xc(nc7Var, b));
                i4 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                lq7.f(i).h(c21Var, i2, new ux1((Object) D, (Object) nc7Var, (byte) 24));
                b84 b84Var = new b84(i4, false);
                this.c2 = b84Var;
                b84Var.O = new cr1(this, (byte) 7);
                this.n1.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                this.n1.setClipToPadding(false);
                this.n1.setClipChildren(false);
                this.n1.setLayoutManager(b84Var);
                this.n1.setSelectorType(i3);
                this.n1.setSelectorDrawableColor(0);
                cz4 cz4Var = new cz4();
                this.d2 = cz4Var;
                cz4Var.C = false;
                cz4Var.m = false;
                cz4Var.n(350L);
                cz4Var.o(v43Var);
                cz4Var.D = (byte) 40;
                this.n1.setItemAnimator(cz4Var);
                this.n1.setOnItemClickListener(new fa9() { // from class: az4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // fa9
                    public final void d(int i9, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        qz4 qz4Var = qz4.this;
                        ex0 ex0Var = qz4Var.c;
                        byte b2 = 1;
                        acc G = qz4Var.T1.G(i9 - 1);
                        if (G == null || !G.H(jz4.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof hy4;
                        Context context2 = context;
                        int i10 = i;
                        ngc ngcVar2 = ngcVar;
                        int i11 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new dz4(qz4Var, context2, i10, (hy4) obj, qz4Var.W1, new wy4(qz4Var, ngcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            v0b v0bVar = qz4Var.h2;
                            long j2 = j;
                            if (v0bVar != null && qz4Var.l2 == qz4Var.j2) {
                                ArrayList arrayList = v0bVar.l;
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
                                if (savedStarGift == null || lw7.n(savedStarGift.gift)) {
                                    return;
                                }
                                ez4 ez4Var = new ez4(qz4Var, qz4Var.getContext(), i10, wec.h(i10).e(), qz4Var.J0);
                                ez4Var.o2(savedStarGift, null);
                                ez4Var.d2(j2, new p8c((Object) qz4Var, (Object) ez4Var, j2, (Object) ngcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    bg0 bg0Var = new bg0();
                                    bg0Var.a = true;
                                    bg0Var.e = true;
                                    fz4 fz4Var = new fz4(j2, starGift.title, starGift.id, qz4Var.J0, ex0Var.getViewTreeObserver(), new xy4());
                                    fz4Var.f = new ux1((Object) qz4Var, (Object) ngcVar2, (byte) 23);
                                    S.showAsSheet(fz4Var, bg0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                ez.a1(context2, qz4Var.J0, i10, j2, starGift.id, new wy4(qz4Var, ngcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new e31(ex0Var, qz4Var.J0).R(starGift.getDocument(), hl.T2(xd6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                u97 u97Var = new u97((Object) qz4Var, (Object) context2, i10, (Object) starGift, (Object) ngcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i10).getCurrentTime()) {
                                    id idVar = new id(3, null, qz4Var.getContext());
                                    idVar.q(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i10).sendRequest(checkcansendgift, new au0((Object) qz4Var, (Object) idVar, (Object) u97Var, (Object) ngcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || wec.h(i10).p()) {
                                    u97Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    wo8 wo8Var = new wo8(S2, i10, null, null, starGift, qz4Var.J0);
                                    de0 de0Var2 = new de0(qz4Var.getContext());
                                    ul ulVar = new ul(hl.M(160.0f), 4, de0Var2, false);
                                    de0Var2.setImageDrawable(ulVar);
                                    de0Var2.addOnAttachStateChangeListener(new hp1(ulVar, (byte) 1));
                                    ulVar.i(starGift.getDocument(), false);
                                    wo8Var.w2 = de0Var2;
                                    wo8Var.show();
                                    ulVar.f();
                                    return;
                                }
                                return;
                            }
                            trb trbVar = qz4Var.J0;
                            if (context2 != null) {
                                nx0 h = jl9.h(1, trbVar, context2, false);
                                LinearLayout i12 = jl9.i(context2, 1);
                                i12.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
                                i12.setClipChildren(false);
                                i12.setClipToPadding(false);
                                de0 de0Var3 = new de0(context2);
                                h3b.e1(de0Var3.getImageReceiver(), starGift, lq7.p2);
                                i12.addView(de0Var3, rwe.t(lq7.p2, lq7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                se4.x(textView3, xrb.j5, trbVar, 1, 20.0f);
                                jl9.p(textView3, 17, null, 2131749907);
                                TextView m = tn8.m(i12, textView3, rwe.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(hl.o());
                                m.setGravity(17);
                                tn8.x(m, xrb.q7, trbVar, null, 2131749908);
                                i12.addView(m, rwe.t(-1, -2, 17, 20, 0, 20, 4));
                                fnb fnbVar = new fnb(context2, trbVar);
                                if (starGift.first_sale_date != 0) {
                                    fnbVar.h(starGift.first_sale_date, xd6.M0(2131749910, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    fnbVar.h(starGift.last_sale_date, xd6.M0(2131749909, null));
                                }
                                fnbVar.g(xd6.M0(2131749906, null), h3b.a1(false, "⭐️ ".concat(xd6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    h3b.B0(fnbVar, i10, starGift, trbVar);
                                }
                                i12.addView(fnbVar, rwe.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                d51 d51Var = new d51(trbVar, context2, true);
                                d51Var.i(xd6.M0(2131747550, null), false, true);
                                i12.addView(d51Var, rwe.o(-1, 48));
                                h.O = i12;
                                nx0[] nx0VarArr = {h};
                                nx0VarArr[0].T0 = false;
                                d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 6));
                                nx0VarArr[0].J();
                                e S3 = LaunchActivity.S();
                                if (!hl.P1() && !hl.t1(S3)) {
                                    nx0VarArr[0].Y(S3);
                                }
                                nx0VarArr[0].show();
                            }
                        }
                    }
                });
                c1();
                this.T1.O(false);
                X0();
                if (pj0.a(i).c(j)) {
                    b1(true);
                }
                lq7.f(i).b(this, lq7.m5);
                lq7.f(i).b(this, lq7.G3);
                lq7.f(i).b(this, lq7.E0);
                lq7.f(i).b(this, lq7.J3);
                lq7.f(i).b(this, i2);
                this.o1.setTitle(K0());
                lq7.i(this.o1.getTitleTextView());
                hl.C2(this.o1);
                this.v1 = false;
                n05 n05Var = this.X0;
                eg0 eg0Var = new eg0(n05Var, new uy4(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, rwe.e(-1, 0, 48));
                View view2 = this.w2;
                int i9 = this.u0;
                hl.w3(view2, i9, 0, i9, 0);
                View view3 = this.w2;
                view3.setBackground(eg0Var.a(view3));
                this.x2 = new View(context);
                tmc tmcVar = new tmc(-2, this.J0, context, true);
                this.z2 = tmcVar;
                tmcVar.r = 12;
                int i10 = xrb.z6;
                tmcVar.h(i10, xrb.G6, i10, xrb.i6, xrb.d6);
                tmc tmcVar2 = this.z2;
                ll0 ll0Var = eg0Var.c;
                jl0 c = ll0Var.c(tmcVar2, null, false);
                c.q(cyd.l(this.J0));
                c.s(hl.M(20.0f));
                tmcVar2.setBlurredBackground(c);
                this.z2.setDelegate(new h44((Object) this, (byte) 6));
                st stVar = new st(this, context, new TextPaint(1), (byte) 16);
                this.y2 = stVar;
                stVar.addView(this.z2, rwe.e(-2, 40, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, rwe.e(-1, 40, 48));
                st stVar2 = this.y2;
                int i11 = this.u0;
                hl.w3(stVar2, i11, 0, i11, 0);
                cpa cpaVar = new cpa(context, this.J0);
                this.u2 = cpaVar;
                cpaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(K0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new ug2(this, (byte) 21));
                eg0Var.h(frameLayout3, this.n1, this.u2, this.J0);
                cpa cpaVar2 = this.u2;
                int i12 = this.u0;
                hl.w3(cpaVar2, i12, 0, i12, 0);
                this.u2.setBackground(null);
                hg9 hg9Var = new hg9(i, this.J0, context);
                jl0 c2 = ll0Var.c(hg9Var, null, false);
                c2.q(cyd.l(this.J0));
                c2.s(hl.M(23.0f));
                c2.r(hl.M(6.0f));
                hg9Var.setBackground(c2);
                c3f.a(hg9Var);
                hg9Var.setOnClickListener(new dy4(this, frameLayout3, hg9Var, (byte) 1));
                hg9Var.setOnWidthChanged(new vy4(this, (byte) 0));
                this.u2.addView(hg9Var, rwe.e(-2, 58, 5));
                n05Var.i(this.b);
                this.T1.O(false);
            }
            linearLayout2.addView(frameLayout2, rwe.t(-2, -2, 1, 0, 9, 0, 4));
            lq7.i(c21Var);
            c21Var.setText(bw3.m(hl.T2(xd6.a0(null, null, 2131749902, str)), c21Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i8;
        i4 = 3;
        i3 = 9;
        b84 b84Var2 = new b84(i4, false);
        this.c2 = b84Var2;
        b84Var2.O = new cr1(this, (byte) 7);
        this.n1.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        this.n1.setClipToPadding(false);
        this.n1.setClipChildren(false);
        this.n1.setLayoutManager(b84Var2);
        this.n1.setSelectorType(i3);
        this.n1.setSelectorDrawableColor(0);
        cz4 cz4Var2 = new cz4();
        this.d2 = cz4Var2;
        cz4Var2.C = false;
        cz4Var2.m = false;
        cz4Var2.n(350L);
        cz4Var2.o(v43Var);
        cz4Var2.D = (byte) 40;
        this.n1.setItemAnimator(cz4Var2);
        this.n1.setOnItemClickListener(new fa9() { // from class: az4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // fa9
            public final void d(int i92, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                qz4 qz4Var = qz4.this;
                ex0 ex0Var = qz4Var.c;
                byte b2 = 1;
                acc G = qz4Var.T1.G(i92 - 1);
                if (G == null || !G.H(jz4.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof hy4;
                Context context2 = context;
                int i102 = i;
                ngc ngcVar2 = ngcVar;
                int i112 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new dz4(qz4Var, context2, i102, (hy4) obj, qz4Var.W1, new wy4(qz4Var, ngcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    v0b v0bVar = qz4Var.h2;
                    long j2 = j;
                    if (v0bVar != null && qz4Var.l2 == qz4Var.j2) {
                        ArrayList arrayList = v0bVar.l;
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
                        if (savedStarGift == null || lw7.n(savedStarGift.gift)) {
                            return;
                        }
                        ez4 ez4Var = new ez4(qz4Var, qz4Var.getContext(), i102, wec.h(i102).e(), qz4Var.J0);
                        ez4Var.o2(savedStarGift, null);
                        ez4Var.d2(j2, new p8c((Object) qz4Var, (Object) ez4Var, j2, (Object) ngcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            bg0 bg0Var = new bg0();
                            bg0Var.a = true;
                            bg0Var.e = true;
                            fz4 fz4Var = new fz4(j2, starGift.title, starGift.id, qz4Var.J0, ex0Var.getViewTreeObserver(), new xy4());
                            fz4Var.f = new ux1((Object) qz4Var, (Object) ngcVar2, (byte) 23);
                            S.showAsSheet(fz4Var, bg0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        ez.a1(context2, qz4Var.J0, i102, j2, starGift.id, new wy4(qz4Var, ngcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new e31(ex0Var, qz4Var.J0).R(starGift.getDocument(), hl.T2(xd6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        u97 u97Var = new u97((Object) qz4Var, (Object) context2, i102, (Object) starGift, (Object) ngcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i102).getCurrentTime()) {
                            id idVar = new id(3, null, qz4Var.getContext());
                            idVar.q(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i102).sendRequest(checkcansendgift, new au0((Object) qz4Var, (Object) idVar, (Object) u97Var, (Object) ngcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || wec.h(i102).p()) {
                            u97Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            wo8 wo8Var = new wo8(S2, i102, null, null, starGift, qz4Var.J0);
                            de0 de0Var2 = new de0(qz4Var.getContext());
                            ul ulVar = new ul(hl.M(160.0f), 4, de0Var2, false);
                            de0Var2.setImageDrawable(ulVar);
                            de0Var2.addOnAttachStateChangeListener(new hp1(ulVar, (byte) 1));
                            ulVar.i(starGift.getDocument(), false);
                            wo8Var.w2 = de0Var2;
                            wo8Var.show();
                            ulVar.f();
                            return;
                        }
                        return;
                    }
                    trb trbVar = qz4Var.J0;
                    if (context2 != null) {
                        nx0 h = jl9.h(1, trbVar, context2, false);
                        LinearLayout i122 = jl9.i(context2, 1);
                        i122.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
                        i122.setClipChildren(false);
                        i122.setClipToPadding(false);
                        de0 de0Var3 = new de0(context2);
                        h3b.e1(de0Var3.getImageReceiver(), starGift, lq7.p2);
                        i122.addView(de0Var3, rwe.t(lq7.p2, lq7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        se4.x(textView3, xrb.j5, trbVar, 1, 20.0f);
                        jl9.p(textView3, 17, null, 2131749907);
                        TextView m = tn8.m(i122, textView3, rwe.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(hl.o());
                        m.setGravity(17);
                        tn8.x(m, xrb.q7, trbVar, null, 2131749908);
                        i122.addView(m, rwe.t(-1, -2, 17, 20, 0, 20, 4));
                        fnb fnbVar = new fnb(context2, trbVar);
                        if (starGift.first_sale_date != 0) {
                            fnbVar.h(starGift.first_sale_date, xd6.M0(2131749910, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            fnbVar.h(starGift.last_sale_date, xd6.M0(2131749909, null));
                        }
                        fnbVar.g(xd6.M0(2131749906, null), h3b.a1(false, "⭐️ ".concat(xd6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            h3b.B0(fnbVar, i102, starGift, trbVar);
                        }
                        i122.addView(fnbVar, rwe.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        d51 d51Var = new d51(trbVar, context2, true);
                        d51Var.i(xd6.M0(2131747550, null), false, true);
                        i122.addView(d51Var, rwe.o(-1, 48));
                        h.O = i122;
                        nx0[] nx0VarArr = {h};
                        nx0VarArr[0].T0 = false;
                        d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 6));
                        nx0VarArr[0].J();
                        e S3 = LaunchActivity.S();
                        if (!hl.P1() && !hl.t1(S3)) {
                            nx0VarArr[0].Y(S3);
                        }
                        nx0VarArr[0].show();
                    }
                }
            }
        });
        c1();
        this.T1.O(false);
        X0();
        if (pj0.a(i).c(j)) {
        }
        lq7.f(i).b(this, lq7.m5);
        lq7.f(i).b(this, lq7.G3);
        lq7.f(i).b(this, lq7.E0);
        lq7.f(i).b(this, lq7.J3);
        lq7.f(i).b(this, i2);
        this.o1.setTitle(K0());
        lq7.i(this.o1.getTitleTextView());
        hl.C2(this.o1);
        this.v1 = false;
        n05 n05Var2 = this.X0;
        eg0 eg0Var2 = new eg0(n05Var2, new uy4(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, rwe.e(-1, 0, 48));
        View view22 = this.w2;
        int i92 = this.u0;
        hl.w3(view22, i92, 0, i92, 0);
        View view32 = this.w2;
        view32.setBackground(eg0Var2.a(view32));
        this.x2 = new View(context);
        tmc tmcVar3 = new tmc(-2, this.J0, context, true);
        this.z2 = tmcVar3;
        tmcVar3.r = 12;
        int i102 = xrb.z6;
        tmcVar3.h(i102, xrb.G6, i102, xrb.i6, xrb.d6);
        tmc tmcVar22 = this.z2;
        ll0 ll0Var2 = eg0Var2.c;
        jl0 c3 = ll0Var2.c(tmcVar22, null, false);
        c3.q(cyd.l(this.J0));
        c3.s(hl.M(20.0f));
        tmcVar22.setBlurredBackground(c3);
        this.z2.setDelegate(new h44((Object) this, (byte) 6));
        st stVar3 = new st(this, context, new TextPaint(1), (byte) 16);
        this.y2 = stVar3;
        stVar3.addView(this.z2, rwe.e(-2, 40, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, rwe.e(-1, 40, 48));
        st stVar22 = this.y2;
        int i112 = this.u0;
        hl.w3(stVar22, i112, 0, i112, 0);
        cpa cpaVar3 = new cpa(context, this.J0);
        this.u2 = cpaVar3;
        cpaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(K0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new ug2(this, (byte) 21));
        eg0Var2.h(frameLayout32, this.n1, this.u2, this.J0);
        cpa cpaVar22 = this.u2;
        int i122 = this.u0;
        hl.w3(cpaVar22, i122, 0, i122, 0);
        this.u2.setBackground(null);
        hg9 hg9Var2 = new hg9(i, this.J0, context);
        jl0 c22 = ll0Var2.c(hg9Var2, null, false);
        c22.q(cyd.l(this.J0));
        c22.s(hl.M(23.0f));
        c22.r(hl.M(6.0f));
        hg9Var2.setBackground(c22);
        c3f.a(hg9Var2);
        hg9Var2.setOnClickListener(new dy4(this, frameLayout32, hg9Var2, (byte) 1));
        hg9Var2.setOnWidthChanged(new vy4(this, (byte) 0));
        this.u2.addView(hg9Var2, rwe.e(-2, 58, 5));
        n05Var2.i(this.b);
        this.T1.O(false);
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.S1, 0, true, new iv4((Object) this, (byte) 3), this.J0);
        this.T1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return this.X1 ? xd6.M0(2131749877, null) : bw3.m(xd6.a0(null, null, 2131749786, this.Y1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // oy0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        cpa cpaVar = this.u2;
        if (cpaVar == null) {
            return;
        }
        int i2 = hl.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, a1() - f2);
        cpaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / hl.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        ra9 ra9Var = this.n1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != ra9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == ra9Var) {
                f = ra9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : a1() == -3.4028235E38f, !this.J);
                M = hl.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                st stVar = this.y2;
                if (z) {
                    stVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == ra9Var) {
                        ra9Var.getClass();
                        this.C2 = RecyclerView.S(view4);
                        f4 = ra9Var.getY() + view4.getY() + hl.M(6.0f);
                    }
                    float f5 = eg0.f(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = ra9Var.getChildCount() > 0 ? ra9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.S(childAt) <= this.C2) ? this.b.getHeight() : f5;
                    }
                    float max2 = Math.max(f5, f4);
                    stVar.setTranslationY(max2);
                    stVar.setVisibility(0);
                    M = Math.max(M, Math.round(((hl.M(46.0f) + f5) - max) - Math.max(0.0f, max2 - f5)));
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
        this.v2.a(Float.isNaN(f) ? f < f3 : a1() == -3.4028235E38f, !this.J);
        M = hl.M(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        st stVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // oy0
    public final void X0() {
        super.X0();
        cpa cpaVar = this.u2;
        if (cpaVar != null) {
            cpaVar.setTitle(K0());
        }
    }

    public final void Z0(ArrayList arrayList, jdc jdcVar) {
        boolean z;
        boolean z2;
        long j;
        v0b v0bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        tmc tmcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        v0b v0bVar2;
        v0b v0bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.X1 || this.W1 < 0 || ((disallowedGiftsSettings4 = this.V1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(acc.k(this.Z1));
            this.t2 = true;
            arrayList.add(acc.k(this.a2));
            ArrayList arrayList2 = this.g2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                acc q = acc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                acc q2 = acc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                acc q3 = acc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.g2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = jz4.b;
                    acc K = acc.K(jz4.class);
                    K.v = 1;
                    K.H = (hy4) obj;
                    arrayList.add(K);
                }
            }
            z = true;
        }
        e1b v = e1b.v(this.S1, false);
        ArrayList arrayList4 = this.m2 ? v.J : v.I;
        if (this.V1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new am1(this, b)).collect(Collectors.toCollection(new bm1((byte) 0)));
        }
        byte b2 = 5;
        if (this.W1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new eh(b2)).collect(Collectors.toCollection(new bm1((byte) 0)));
        }
        if (this.W1 != wec.h(this.S1).e() && (v0bVar3 = this.h2) != null) {
            ArrayList arrayList5 = v0bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !lw7.n(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (ef7.s1(this.S1).l4.G2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.V1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (v0bVar2 = this.h2) == null || v0bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.V1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(acc.D(hl.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(acc.D(hl.M(16.0f)));
        } else {
            arrayList.add(acc.k(this.Z1));
        }
        arrayList.add(acc.k(this.b2));
        TreeSet treeSet = new TreeSet();
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.V1;
        if (disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.j2 = -1;
        this.i2 = -1;
        if (!arrayList4.isEmpty()) {
            this.i2 = arrayList6.size();
            arrayList6.add(xd6.M0(2131749888, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.V1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.j2 = arrayList6.size();
            arrayList6.add(xd6.M0(2131749884, null));
        }
        this.k2 = arrayList6.size();
        arrayList6.add(xd6.M0(2131749887, null));
        if (this.n2 && !this.o2) {
            this.o2 = true;
            this.l2 = this.k2;
        }
        arrayList.add(acc.n(this.x2, 52));
        this.B2 = true;
        ArrayList arrayList7 = this.A2;
        if (this.z2 != null) {
            if (!arrayList7.equals(arrayList6)) {
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                this.z2.c();
                int i5 = 0;
                while (true) {
                    int size3 = arrayList6.size();
                    tmcVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    tmcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                tmcVar.y.f();
                this.y2.requestLayout();
            }
            int currentTabId = this.z2.getCurrentTabId();
            int i6 = this.l2;
            if (currentTabId != i6) {
                this.z2.g(1.0f, i6);
            }
        }
        boolean z3 = this.l2 == this.k2 && !this.X1 && this.W1 >= 0;
        if (z3 == this.E2) {
            j = 0;
        } else {
            this.E2 = z3;
            j = 0;
            ViewPropertyAnimator duration = this.e2.animate().alpha(!z3 ? 1.0f : 0.0f).scaleX(!z3 ? 1.0f : 0.85f).scaleY(!z3 ? 1.0f : 0.85f).setDuration(380L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).start();
            this.f2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(v43Var).start();
        }
        if (this.h2 != null && this.l2 == this.j2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.h2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !lw7.n(starGift3)) {
                    arrayList4.add(savedStarGift.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList4.get(i9);
            int i10 = this.l2;
            if (i10 == this.i2 || i10 == this.j2 || (i10 == this.k2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                if (starGift4.sold_out || starGift4.availability_resale <= j || i10 == this.k2) {
                    starGift = starGift4;
                } else {
                    acc i11 = jz4.i(i10, starGift4, i10 == this.j2, starGift4.limited && (disallowedGiftsSettings2 = this.V1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.l2;
                arrayList.add(jz4.i(i12, starGift, i12 == this.j2, starGift.limited && (disallowedGiftsSettings = this.V1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.l2;
        int i14 = this.j2;
        if (i13 == i14 && (v0bVar = this.h2) != null && !v0bVar.j) {
            v0bVar.a();
            acc q4 = acc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            acc q5 = acc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            acc q6 = acc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            acc q7 = acc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            acc q8 = acc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            acc q9 = acc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(acc.D(hl.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float a1() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            ra9 ra9Var = this.n1;
            if (i >= ra9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? ra9Var.getHeight() : f;
            }
            View childAt = ra9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return ra9Var.getY() + childAt.getY();
            }
            if (S > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void b1(boolean z) {
        this.m2 = z;
        this.T1.O(false);
    }

    public final void c1() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.g2;
        arrayList.clear();
        byte b = 1;
        if (arrayList.isEmpty() && (list = this.U1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.U1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.U1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.U1.iterator();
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
                    hy4 hy4Var = new hy4(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(hy4Var);
                    if (g11.b()) {
                        if (hy4Var.f() > j) {
                            j = hy4Var.f();
                        }
                    } else if (hy4Var.h() != null && di0.h().j()) {
                        if3 if3Var = new if3();
                        if3Var.b = "inapp";
                        if3Var.a = hy4Var.h();
                        arrayList2.add(if3Var.a());
                    }
                }
            }
            if (g11.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((hy4) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                di0.h().o(arrayList2, new uy4(this));
            }
        }
        if (arrayList.isEmpty()) {
            on0.l(this.S1, null, new vy4(this, b));
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if (i == lq7.m5) {
            c1();
            return;
        }
        if (i == lq7.G3) {
            jdc jdcVar2 = this.T1;
            if (jdcVar2 != null) {
                jdcVar2.O(true);
                return;
            }
            return;
        }
        if (i != lq7.E0) {
            if (i != lq7.J3) {
                if (i == lq7.H3 && objArr[1] == this.h2 && (jdcVar = this.T1) != null) {
                    jdcVar.O(true);
                    return;
                }
                return;
            }
            if (this.J) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new e31(this.c, this.J0).s(starGift.sticker, xd6.M0(2131749905, null), hl.T2(xd6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            jdc jdcVar3 = this.T1;
            if (jdcVar3 != null) {
                jdcVar3.O(true);
                return;
            }
            return;
        }
        if (this.J) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        long j = this.W1;
        if (longValue == j && j > 0) {
            int i3 = this.S1;
            TLRPC.UserFull Y1 = ef7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == wec.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.V1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    b00.v(xd6.a0(null, null, 2131743389, ig3.s(j)), e31.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            jdc jdcVar4 = this.T1;
            if (jdcVar4 != null) {
                jdcVar4.O(true);
            }
        }
        ArrayList arrayList = this.g2;
        if (arrayList == null || arrayList.isEmpty()) {
            c1();
            jdc jdcVar5 = this.T1;
            if (jdcVar5 != null) {
                jdcVar5.O(true);
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        int i = this.S1;
        lq7.f(i).n(this, lq7.m5);
        lq7.f(i).n(this, lq7.G3);
        lq7.f(i).n(this, lq7.E0);
        lq7.f(i).n(this, lq7.J3);
        lq7.f(i).n(this, lq7.H3);
    }

    @Override // nx0
    public final void q0() {
        try {
            super.q0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        int i = this.S1;
        if (ef7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.V1;
        if (disallowedGiftsSettings == null || !disallowedGiftsSettings.disallow_premium_gifts || !disallowedGiftsSettings.disallow_unique_stargifts || !disallowedGiftsSettings.disallow_limited_stargifts || !disallowedGiftsSettings.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            b00.v(xd6.a0(null, null, 2131743389, ig3.s(this.W1)), e31.b0(S), R.raw.error, 36);
        }
    }

    public qz4(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
