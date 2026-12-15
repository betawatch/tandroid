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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class q35 extends wz0 implements ov7 {
    public v45 A2;
    public boolean B2;
    public final int O1;
    public tjc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final pa4 Y1;
    public final c35 Z1;
    public final k31 a2;
    public final k31 b2;
    public final ArrayList c2;
    public final v6b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public p8b m2;
    public final gd6 n2;
    public final TextView o2;
    public final TextView p2;
    public boolean q2;
    public final cva r2;
    public final on0 s2;
    public final View t2;
    public final View u2;
    public final n7a v2;
    public final etc w2;
    public final ArrayList x2;
    public boolean y2;
    public int z2;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q35(final Context context, final int i, final long j, List list, final zmc zmcVar) {
        super(context, null, false, false, null);
        String str;
        int i2;
        int i3;
        int i4;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        v25 v25Var = new v25(this);
        f73 f73Var = f73.h;
        this.s2 = new on0(0, v25Var, f73Var, 320L, false);
        this.x2 = new ArrayList();
        this.z2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = glc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i5 = eyb.V5;
        p0(i5);
        I(i5);
        this.d2 = e7b.v(i, false).D(glc.h(i).e(), true);
        e7b.v(i, false).U();
        mf0 mf0Var = new mf0(context);
        mf0Var.setImportantForAccessibility(2);
        ad0 ad0Var = new ad0((ayb) null);
        if (j > 0) {
            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j));
            str = tlc.l(X1);
            this.U1 = str;
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            TLRPC.UserFull Y1 = mj7.s1(i).Y1(j);
            this.R1 = (j == glc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                mj7.s1(i).f3(X1, 0, true, null);
            }
        } else {
            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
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
        p8b p8bVar = new p8b(context, 70, 0);
        this.m2 = p8bVar;
        b6Var.addView(p8bVar, j3f.c(-1.0f, -1));
        mf0Var.setRoundRadius(bm.M(42.0f));
        b6Var.addView(mf0Var, j3f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        t9f.a(mf0Var);
        mf0Var.setOnClickListener(new wz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, j3f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.o2 = textView;
        zu2.r(textView, 1, 20.0f);
        int i6 = eyb.d5;
        gzb.X(textView, i6, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, j3f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(vm5.a(textView.getText(), textView.getPaint()));
        gd6 gd6Var = new gd6(context, this.H0);
        int i7 = eyb.Rc;
        gzb.G(gd6Var, i7, this.H0);
        gd6Var.setTextSize(1, 14.0f);
        gzb.X(gd6Var, i6, this.H0);
        gd6Var.setGravity(17);
        gd6Var.setLineSpacing(bm.M(2.33f), 1.0f);
        linearLayout.addView(gd6Var, j3f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(ii6.M0(2131750023, null));
        gd6Var.setText(TextUtils.concat(bm.V2(ii6.a0(null, null, 2131750022, str)), " ", bm.G2(bm.l2(ii6.M0(2131750021, null), new fp3((byte) 8)), true)));
        gd6Var.setMaxWidth(vm5.a(gd6Var.getText(), gd6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.p2 = textView2;
        zu2.r(textView2, 1, 20.0f);
        gzb.X(textView2, i6, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, j3f.t(-1, -2, 1, 4, 0, 4, 0));
        k31 k31Var = new k31(context, this.H0, (byte) 3);
        this.a2 = k31Var;
        gzb.G(k31Var, i7, this.H0);
        k31Var.setTextSize(1, 14.0f);
        gzb.X(k31Var, i6, this.H0);
        k31Var.setGravity(17);
        boolean z2 = z;
        k31 k31Var2 = new k31(context, this.H0, (byte) 4);
        this.b2 = k31Var2;
        gzb.G(k31Var2, i7, this.H0);
        k31Var2.setTextSize(1, 14.0f);
        gzb.X(k31Var2, i6, this.H0);
        k31Var2.setGravity(17);
        k31Var2.setAlpha(0.0f);
        k31Var2.setScaleX(0.85f);
        k31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(k31Var, j3f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(k31Var2, j3f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(ii6.M0(j < 0 ? 2131749902 : z2 ? 2131749893 : 2131749903, null));
        byte b = 9;
        int i8 = sv7.J3;
        if (z2) {
            linearLayout2.addView(frameLayout2, j3f.t(-2, -2, 1, 0, 9, 0, 4));
            gd6 gd6Var2 = new gd6(context, this.H0);
            gzb.G(gd6Var2, i7, this.H0);
            gd6Var2.setTextSize(1, 14.0f);
            gzb.X(gd6Var2, i6, this.H0);
            gd6Var2.setGravity(17);
            linearLayout2.addView(gd6Var2, j3f.t(-2, -2, 1, 26, 4, 26, 6));
            k31Var.setText(ii6.M0(2131749892, null));
            gd6Var2.setText(ii6.M0(2131749891, null));
            this.n2 = gd6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, j3f.t(-1, -2, 1, 0, 9, 0, 6));
                v6b D = e7b.v(i, false).D(j, true);
                i2 = i8;
                i3 = 8;
                ug7 ug7Var = new ug7((Object) this, (Object) D, j, (Object) zmcVar, (Object) context, (byte) 7);
                ug7Var.run();
                k31Var.addOnAttachStateChangeListener(new id(ug7Var, b));
                i4 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                sv7.f(i).h(k31Var, i2, new ux1((Object) D, (Object) ug7Var, (byte) 25));
                pa4 pa4Var = new pa4(i4, false);
                this.Y1 = pa4Var;
                pa4Var.O = new is1(this, (byte) 7);
                this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(pa4Var);
                this.j1.setSelectorType(9);
                this.j1.setSelectorDrawableColor(0);
                c35 c35Var = new c35();
                this.Z1 = c35Var;
                c35Var.C = false;
                c35Var.m = false;
                c35Var.n(350L);
                c35Var.o(f73Var);
                c35Var.D = (byte) 40;
                this.j1.setItemAnimator(c35Var);
                this.j1.setOnItemClickListener(new sf9() { // from class: a35
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // sf9
                    public final void c(int i9, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        q35 q35Var = q35.this;
                        my0 my0Var = q35Var.c;
                        byte b2 = 1;
                        iic G = q35Var.P1.G(i9 - 1);
                        if (G == null || !G.J(j35.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof i25;
                        Context context2 = context;
                        int i10 = i;
                        zmc zmcVar2 = zmcVar;
                        int i11 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new d35(q35Var, context2, i10, (i25) obj, q35Var.S1, new w25(q35Var, zmcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            v6b v6bVar = q35Var.d2;
                            long j2 = j;
                            if (v6bVar != null && q35Var.h2 == q35Var.f2) {
                                ArrayList arrayList = v6bVar.l;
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
                                if (savedStarGift == null || w18.p(savedStarGift.gift)) {
                                    return;
                                }
                                e35 e35Var = new e35(q35Var, q35Var.getContext(), i10, glc.h(i10).e(), q35Var.H0);
                                e35Var.j2(savedStarGift, null);
                                e35Var.Z1(j2, new zec((Object) q35Var, (Object) e35Var, j2, (Object) zmcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    kh0 kh0Var = new kh0();
                                    kh0Var.a = true;
                                    kh0Var.e = true;
                                    f35 f35Var = new f35(j2, starGift.title, starGift.id, q35Var.H0, my0Var.getViewTreeObserver(), new x25());
                                    f35Var.f = new ux1((Object) q35Var, (Object) zmcVar2, (byte) 24);
                                    S.showAsSheet(f35Var, kh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                p00.U0(context2, q35Var.H0, i10, j2, starGift.id, new w25(q35Var, zmcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new m41(my0Var, q35Var.H0).R(starGift.getDocument(), bm.V2(ii6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                be7 be7Var = new be7((Object) q35Var, (Object) context2, i10, (Object) starGift, (Object) zmcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i10).getCurrentTime()) {
                                    de deVar = new de(3, null, q35Var.getContext());
                                    deVar.r(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i10).sendRequest(checkcansendgift, new jv0((Object) q35Var, (Object) deVar, (Object) be7Var, (Object) zmcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || glc.h(i10).p()) {
                                    be7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    fu8 fu8Var = new fu8(S2, i10, null, null, starGift, q35Var.H0);
                                    mf0 mf0Var2 = new mf0(q35Var.getContext());
                                    om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                                    mf0Var2.setImageDrawable(omVar);
                                    mf0Var2.addOnAttachStateChangeListener(new nq1(omVar, (byte) 1));
                                    omVar.i(starGift.getDocument(), false);
                                    fu8Var.s2 = mf0Var2;
                                    fu8Var.show();
                                    omVar.f();
                                    return;
                                }
                                return;
                            }
                            ayb aybVar = q35Var.H0;
                            if (context2 != null) {
                                vy0 g = qs9.g(1, aybVar, context2, false);
                                LinearLayout i12 = qs9.i(context2, 1);
                                i12.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                                i12.setClipChildren(false);
                                i12.setClipToPadding(false);
                                mf0 mf0Var3 = new mf0(context2);
                                k9b.g1(mf0Var3.getImageReceiver(), starGift, sv7.p2);
                                i12.addView(mf0Var3, j3f.t(sv7.p2, sv7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                zu2.s(textView3, eyb.d5, aybVar, 1, 20.0f);
                                qs9.p(textView3, 17, null, 2131749906);
                                TextView m = dt8.m(i12, textView3, j3f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(bm.o());
                                m.setGravity(17);
                                dt8.y(m, eyb.k7, aybVar, null, 2131749907);
                                i12.addView(m, j3f.t(-1, -2, 17, 20, 0, 20, 4));
                                mtb mtbVar = new mtb(context2, aybVar);
                                if (starGift.first_sale_date != 0) {
                                    mtbVar.h(starGift.first_sale_date, ii6.M0(2131749909, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    mtbVar.h(starGift.last_sale_date, ii6.M0(2131749908, null));
                                }
                                mtbVar.g(ii6.M0(2131749905, null), k9b.c1(false, "⭐️ ".concat(ii6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    k9b.D0(mtbVar, i10, starGift, aybVar);
                                }
                                i12.addView(mtbVar, j3f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                o61 o61Var = new o61(aybVar, context2, true);
                                o61Var.i(ii6.M0(2131747473, null), false, true);
                                i12.addView(o61Var, j3f.o(-1, 48));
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
                sv7.f(i).b(this, sv7.o5);
                sv7.f(i).b(this, sv7.I3);
                sv7.f(i).b(this, sv7.G0);
                sv7.f(i).b(this, sv7.L3);
                sv7.f(i).b(this, i2);
                this.k1.setTitle(E0());
                sv7.i(this.k1.getTitleTextView());
                bm.E2(this.k1);
                this.r1 = false;
                m45 m45Var = this.V0;
                oh0 oh0Var = new oh0(m45Var, new v25(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.t2 = view;
                frameLayout3.addView(view, j3f.e(-1, 0, 48));
                View view2 = this.t2;
                int i9 = this.s0;
                bm.y3(view2, i9, 0, i9, 0);
                View view3 = this.t2;
                view3.setBackground(oh0Var.b(view3));
                this.u2 = new View(context);
                etc etcVar = new etc(-2, this.H0, context, true);
                this.w2 = etcVar;
                etcVar.r = 12;
                int i10 = eyb.t6;
                etcVar.i(i10, eyb.A6, i10, eyb.c6, eyb.X5);
                etc etcVar2 = this.w2;
                tm0 tm0Var = oh0Var.c;
                rm0 c = tm0Var.c(etcVar2, null, false);
                c.q(s4e.l(this.H0));
                c.s(bm.M(20.0f));
                c.r(bm.M(6.0f));
                etcVar2.setBlurredBackground(c);
                this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
                this.w2.setDelegate(new yl4((Object) this, (byte) 5));
                n7a n7aVar = new n7a(this, context, new TextPaint(1), (byte) 17);
                this.v2 = n7aVar;
                n7aVar.addView(this.w2, j3f.e(-2, 52, 51));
                this.v2.setVisibility(i3);
                frameLayout3.addView(this.v2, j3f.e(-1, 52, 48));
                n7a n7aVar2 = this.v2;
                int i11 = this.s0;
                bm.y3(n7aVar2, i11, 0, i11, 0);
                cva cvaVar = new cva(context, this.H0);
                this.r2 = cvaVar;
                cvaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.r2.setTitle(E0());
                this.r2.setTitlesAlpha(0.0f);
                this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
                oh0Var.j(frameLayout3, this.j1, this.r2, this.H0);
                cva cvaVar2 = this.r2;
                int i12 = this.s0;
                bm.y3(cvaVar2, i12, 0, i12, 0);
                this.r2.setBackground(null);
                nl9 nl9Var = new nl9(i, this.H0, context);
                rm0 c2 = tm0Var.c(nl9Var, null, false);
                c2.q(s4e.l(this.H0));
                c2.s(bm.M(23.0f));
                c2.r(bm.M(6.0f));
                nl9Var.setBackground(c2);
                t9f.a(nl9Var);
                nl9Var.setOnClickListener(new ux4(this, frameLayout3, nl9Var, (byte) 2));
                this.r2.addView(nl9Var, j3f.e(-2, 58, 5));
                m45Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, j3f.t(-2, -2, 1, 0, 9, 0, 4));
            sv7.i(k31Var);
            k31Var.setText(ry3.m(bm.V2(ii6.a0(null, null, 2131749901, str)), k31Var.getPaint().getFontMetricsInt(), false, null, 0));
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
        c35 c35Var2 = new c35();
        this.Z1 = c35Var2;
        c35Var2.C = false;
        c35Var2.m = false;
        c35Var2.n(350L);
        c35Var2.o(f73Var);
        c35Var2.D = (byte) 40;
        this.j1.setItemAnimator(c35Var2);
        this.j1.setOnItemClickListener(new sf9() { // from class: a35
            /* JADX WARN: Multi-variable type inference failed */
            @Override // sf9
            public final void c(int i92, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                q35 q35Var = q35.this;
                my0 my0Var = q35Var.c;
                byte b2 = 1;
                iic G = q35Var.P1.G(i92 - 1);
                if (G == null || !G.J(j35.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof i25;
                Context context2 = context;
                int i102 = i;
                zmc zmcVar2 = zmcVar;
                int i112 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new d35(q35Var, context2, i102, (i25) obj, q35Var.S1, new w25(q35Var, zmcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    v6b v6bVar = q35Var.d2;
                    long j2 = j;
                    if (v6bVar != null && q35Var.h2 == q35Var.f2) {
                        ArrayList arrayList = v6bVar.l;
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
                        if (savedStarGift == null || w18.p(savedStarGift.gift)) {
                            return;
                        }
                        e35 e35Var = new e35(q35Var, q35Var.getContext(), i102, glc.h(i102).e(), q35Var.H0);
                        e35Var.j2(savedStarGift, null);
                        e35Var.Z1(j2, new zec((Object) q35Var, (Object) e35Var, j2, (Object) zmcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            kh0 kh0Var = new kh0();
                            kh0Var.a = true;
                            kh0Var.e = true;
                            f35 f35Var = new f35(j2, starGift.title, starGift.id, q35Var.H0, my0Var.getViewTreeObserver(), new x25());
                            f35Var.f = new ux1((Object) q35Var, (Object) zmcVar2, (byte) 24);
                            S.showAsSheet(f35Var, kh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        p00.U0(context2, q35Var.H0, i102, j2, starGift.id, new w25(q35Var, zmcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new m41(my0Var, q35Var.H0).R(starGift.getDocument(), bm.V2(ii6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        be7 be7Var = new be7((Object) q35Var, (Object) context2, i102, (Object) starGift, (Object) zmcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i102).getCurrentTime()) {
                            de deVar = new de(3, null, q35Var.getContext());
                            deVar.r(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i102).sendRequest(checkcansendgift, new jv0((Object) q35Var, (Object) deVar, (Object) be7Var, (Object) zmcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || glc.h(i102).p()) {
                            be7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            fu8 fu8Var = new fu8(S2, i102, null, null, starGift, q35Var.H0);
                            mf0 mf0Var2 = new mf0(q35Var.getContext());
                            om omVar = new om(bm.M(160.0f), 4, mf0Var2, false);
                            mf0Var2.setImageDrawable(omVar);
                            mf0Var2.addOnAttachStateChangeListener(new nq1(omVar, (byte) 1));
                            omVar.i(starGift.getDocument(), false);
                            fu8Var.s2 = mf0Var2;
                            fu8Var.show();
                            omVar.f();
                            return;
                        }
                        return;
                    }
                    ayb aybVar = q35Var.H0;
                    if (context2 != null) {
                        vy0 g = qs9.g(1, aybVar, context2, false);
                        LinearLayout i122 = qs9.i(context2, 1);
                        i122.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        i122.setClipChildren(false);
                        i122.setClipToPadding(false);
                        mf0 mf0Var3 = new mf0(context2);
                        k9b.g1(mf0Var3.getImageReceiver(), starGift, sv7.p2);
                        i122.addView(mf0Var3, j3f.t(sv7.p2, sv7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        zu2.s(textView3, eyb.d5, aybVar, 1, 20.0f);
                        qs9.p(textView3, 17, null, 2131749906);
                        TextView m = dt8.m(i122, textView3, j3f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(bm.o());
                        m.setGravity(17);
                        dt8.y(m, eyb.k7, aybVar, null, 2131749907);
                        i122.addView(m, j3f.t(-1, -2, 17, 20, 0, 20, 4));
                        mtb mtbVar = new mtb(context2, aybVar);
                        if (starGift.first_sale_date != 0) {
                            mtbVar.h(starGift.first_sale_date, ii6.M0(2131749909, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            mtbVar.h(starGift.last_sale_date, ii6.M0(2131749908, null));
                        }
                        mtbVar.g(ii6.M0(2131749905, null), k9b.c1(false, "⭐️ ".concat(ii6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            k9b.D0(mtbVar, i102, starGift, aybVar);
                        }
                        i122.addView(mtbVar, j3f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        o61 o61Var = new o61(aybVar, context2, true);
                        o61Var.i(ii6.M0(2131747473, null), false, true);
                        i122.addView(o61Var, j3f.o(-1, 48));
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
        sv7.f(i).b(this, sv7.o5);
        sv7.f(i).b(this, sv7.I3);
        sv7.f(i).b(this, sv7.G0);
        sv7.f(i).b(this, sv7.L3);
        sv7.f(i).b(this, i2);
        this.k1.setTitle(E0());
        sv7.i(this.k1.getTitleTextView());
        bm.E2(this.k1);
        this.r1 = false;
        m45 m45Var2 = this.V0;
        oh0 oh0Var2 = new oh0(m45Var2, new v25(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.t2 = view4;
        frameLayout32.addView(view4, j3f.e(-1, 0, 48));
        View view22 = this.t2;
        int i92 = this.s0;
        bm.y3(view22, i92, 0, i92, 0);
        View view32 = this.t2;
        view32.setBackground(oh0Var2.b(view32));
        this.u2 = new View(context);
        etc etcVar3 = new etc(-2, this.H0, context, true);
        this.w2 = etcVar3;
        etcVar3.r = 12;
        int i102 = eyb.t6;
        etcVar3.i(i102, eyb.A6, i102, eyb.c6, eyb.X5);
        etc etcVar22 = this.w2;
        tm0 tm0Var2 = oh0Var2.c;
        rm0 c3 = tm0Var2.c(etcVar22, null, false);
        c3.q(s4e.l(this.H0));
        c3.s(bm.M(20.0f));
        c3.r(bm.M(6.0f));
        etcVar22.setBlurredBackground(c3);
        this.w2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        this.w2.setDelegate(new yl4((Object) this, (byte) 5));
        n7a n7aVar3 = new n7a(this, context, new TextPaint(1), (byte) 17);
        this.v2 = n7aVar3;
        n7aVar3.addView(this.w2, j3f.e(-2, 52, 51));
        this.v2.setVisibility(i3);
        frameLayout32.addView(this.v2, j3f.e(-1, 52, 48));
        n7a n7aVar22 = this.v2;
        int i112 = this.s0;
        bm.y3(n7aVar22, i112, 0, i112, 0);
        cva cvaVar3 = new cva(context, this.H0);
        this.r2 = cvaVar3;
        cvaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.r2.setTitle(E0());
        this.r2.setTitlesAlpha(0.0f);
        this.r2.setActionBarMenuOnItemClick(new ui2(this, (byte) 21));
        oh0Var2.j(frameLayout32, this.j1, this.r2, this.H0);
        cva cvaVar22 = this.r2;
        int i122 = this.s0;
        bm.y3(cvaVar22, i122, 0, i122, 0);
        this.r2.setBackground(null);
        nl9 nl9Var2 = new nl9(i, this.H0, context);
        rm0 c22 = tm0Var2.c(nl9Var2, null, false);
        c22.q(s4e.l(this.H0));
        c22.s(bm.M(23.0f));
        c22.r(bm.M(6.0f));
        nl9Var2.setBackground(c22);
        t9f.a(nl9Var2);
        nl9Var2.setOnClickListener(new ux4(this, frameLayout32, nl9Var2, (byte) 2));
        this.r2.addView(nl9Var2, j3f.e(-2, 58, 5));
        m45Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(this.j1, getContext(), this.O1, 0, true, new hy4((Object) this, (byte) 3), this.H0);
        this.P1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.T1 ? ii6.M0(2131749876, null) : ry3.m(ii6.a0(null, null, 2131749785, this.U1), null, false, null, 0);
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
        cva cvaVar = this.r2;
        if (cvaVar == null) {
            return;
        }
        int i2 = bm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        cvaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / bm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.q2 ? this.o2 : this.p2;
        float f4 = Float.NaN;
        eg9 eg9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != eg9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == eg9Var) {
                f = eg9Var.getY() + height;
                this.s2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = bm.M(6.0f) + currentActionBarHeight + i2;
                z = this.y2;
                n7a n7aVar = this.v2;
                if (z) {
                    n7aVar.setVisibility(8);
                } else {
                    View view3 = this.u2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == eg9Var) {
                        eg9Var.getClass();
                        this.z2 = RecyclerView.T(view4);
                        f4 = eg9Var.getY() + view4.getY() + bm.M(6.0f);
                    }
                    float h = oh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = eg9Var.getChildCount() > 0 ? eg9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.z2 < 0 || RecyclerView.T(childAt) <= this.z2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    n7aVar.setTranslationY(max2 - bm.M(6.0f));
                    n7aVar.setVisibility(0);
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
        n7a n7aVar2 = this.v2;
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
        cva cvaVar = this.r2;
        if (cvaVar != null) {
            cvaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, tjc tjcVar) {
        boolean z;
        boolean z2;
        long j;
        v6b v6bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        etc etcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        v6b v6bVar2;
        v6b v6bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.y2 = false;
        this.q2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(iic.k(this.V1));
            this.q2 = true;
            arrayList.add(iic.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                iic q = iic.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                iic q2 = iic.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                iic q3 = iic.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = j35.b;
                    iic M = iic.M(j35.class);
                    M.v = 1;
                    M.H = (i25) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        e7b v = e7b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new gn1(this, b)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yh(b2)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        if (this.S1 != glc.h(this.O1).e() && (v6bVar3 = this.d2) != null) {
            ArrayList arrayList5 = v6bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !w18.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (mj7.s1(this.O1).n4.G2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (v6bVar2 = this.d2) == null || v6bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(iic.F(bm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(iic.F(bm.M(16.0f)));
        } else {
            arrayList.add(iic.k(this.V1));
        }
        arrayList.add(iic.k(this.X1));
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
            arrayList6.add(ii6.M0(2131749887, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(ii6.M0(2131749883, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(ii6.M0(2131749886, null));
        if ((this.j2 || this.l2) && !this.k2) {
            this.h2 = this.g2;
        }
        arrayList.add(iic.n(this.u2, 52));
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
                    etcVar = this.w2;
                    if (i5 >= size3) {
                        break;
                    }
                    etcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                etcVar.b();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !w18.p(starGift3)) {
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
                    iic i11 = j35.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(j35.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (v6bVar = this.d2) != null && !v6bVar.j) {
            v6bVar.a();
            iic q4 = iic.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            iic q5 = iic.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            iic q6 = iic.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            iic q7 = iic.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            iic q8 = iic.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            iic q9 = iic.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(iic.F(bm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            eg9 eg9Var = this.j1;
            if (i >= eg9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? eg9Var.getHeight() : f;
            }
            View childAt = eg9Var.getChildAt(i);
            int T = RecyclerView.T(childAt);
            if (T == 1) {
                return eg9Var.getY() + childAt.getY();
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
                    i25 i25Var = new i25(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(i25Var);
                    if (o21.b()) {
                        if (i25Var.f() > j) {
                            j = i25Var.f();
                        }
                    } else if (i25Var.h() != null && mj0.h().j()) {
                        s33 s33Var = new s33();
                        s33Var.b = "inapp";
                        s33Var.a = i25Var.h();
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
                    ((i25) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                mj0.h().o(arrayList2, new v25(this));
            }
        }
        if (arrayList.isEmpty()) {
            xo0.l(this.O1, null, new bi3(this, (byte) 13));
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if (i == sv7.o5) {
            W0();
            return;
        }
        if (i == sv7.I3) {
            tjc tjcVar2 = this.P1;
            if (tjcVar2 != null) {
                tjcVar2.O(true);
                return;
            }
            return;
        }
        if (i != sv7.G0) {
            if (i != sv7.L3) {
                if (i == sv7.J3 && objArr[1] == this.d2 && (tjcVar = this.P1) != null) {
                    tjcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new m41(this.c, this.H0).s(starGift.sticker, ii6.M0(2131749904, null), bm.V2(ii6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            tjc tjcVar3 = this.P1;
            if (tjcVar3 != null) {
                tjcVar3.O(true);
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
            TLRPC.UserFull Y1 = mj7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == glc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    o40.w(ii6.a0(null, null, 2131743300, si3.s(j)), m41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            tjc tjcVar4 = this.P1;
            if (tjcVar4 != null) {
                tjcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            tjc tjcVar5 = this.P1;
            if (tjcVar5 != null) {
                tjcVar5.O(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        sv7.f(i).n(this, sv7.o5);
        sv7.f(i).n(this, sv7.I3);
        sv7.f(i).n(this, sv7.G0);
        sv7.f(i).n(this, sv7.L3);
        sv7.f(i).n(this, sv7.J3);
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
        if (mj7.s1(i).x2()) {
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
            o40.w(ii6.a0(null, null, 2131743300, si3.s(this.S1)), m41.b0(S), R.raw.error, 36);
        }
    }

    public q35(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
