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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a35 extends wz0 implements zu7 {
    public boolean A2;
    public final int O1;
    public bic P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final z94 Y1;
    public final m25 Z1;
    public final k31 a2;
    public final k31 b2;
    public final ArrayList c2;
    public final j5b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public d7b l2;
    public final ic6 m2;
    public final TextView n2;
    public final TextView o2;
    public boolean p2;
    public final xta q2;
    public final nn0 r2;
    public final View s2;
    public final View t2;
    public final pu u2;
    public final lrc v2;
    public final ArrayList w2;
    public boolean x2;
    public int y2;
    public h45 z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a35(final Context context, final int i, final long j, List list, final glc glcVar) {
        super(context, null, false, false, null);
        t63 t63Var;
        String str;
        byte b;
        int i2;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        e25 e25Var = new e25(this);
        t63 t63Var2 = t63.h;
        this.r2 = new nn0(0, e25Var, t63Var2, 320L, false);
        this.w2 = new ArrayList();
        this.y2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = njc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i3 = nwb.b6;
        p0(i3);
        I(i3);
        this.d2 = s5b.v(i, false).D(njc.h(i).e(), true);
        s5b.v(i, false).U();
        lf0 lf0Var = new lf0(context);
        lf0Var.setImportantForAccessibility(2);
        zc0 zc0Var = new zc0((iwb) null);
        if (j > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            String l = bkc.l(X1);
            this.U1 = l;
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            TLRPC.UserFull Y1 = xi7.s1(i).Y1(j);
            this.R1 = (j == njc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                xi7.s1(i).f3(X1, 0, true, null);
            }
            t63Var = t63Var2;
            str = l;
        } else {
            t63Var = t63Var2;
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.U1 = str;
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
        this.q1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.V1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        d7b d7bVar = new d7b(context, 70, 0);
        this.l2 = d7bVar;
        b6Var.addView(d7bVar, k1f.c(-1.0f, -1));
        lf0Var.setRoundRadius(bm.M(42.0f));
        b6Var.addView(lf0Var, k1f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        w7f.a(lf0Var);
        lf0Var.setOnClickListener(new wz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, k1f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.n2 = textView;
        lu2.s(textView, 1, 20.0f);
        int i4 = nwb.j5;
        lxb.X(textView, i4, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, k1f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(yl5.a(textView.getText(), textView.getPaint()));
        ic6 ic6Var = new ic6(context, this.H0);
        int i5 = nwb.Xc;
        lxb.G(ic6Var, i5, this.H0);
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, i4, this.H0);
        ic6Var.setGravity(17);
        ic6Var.setLineSpacing(bm.M(2.33f), 1.0f);
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(kh6.M0(2131750026, null));
        ic6Var.setText(TextUtils.concat(bm.V2(kh6.a0(null, null, 2131750025, str)), " ", bm.G2(bm.l2(kh6.M0(2131750024, null), new qo3((byte) 9)), true)));
        ic6Var.setMaxWidth(yl5.a(ic6Var.getText(), ic6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.o2 = textView2;
        lu2.s(textView2, 1, 20.0f);
        lxb.X(textView2, i4, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, k1f.t(-1, -2, 1, 4, 0, 4, 0));
        k31 k31Var = new k31(context, this.H0, (byte) 3);
        this.a2 = k31Var;
        lxb.G(k31Var, i5, this.H0);
        k31Var.setTextSize(1, 14.0f);
        lxb.X(k31Var, i4, this.H0);
        k31Var.setGravity(17);
        t63 t63Var3 = t63Var;
        k31 k31Var2 = new k31(context, this.H0, (byte) 4);
        this.b2 = k31Var2;
        lxb.G(k31Var2, i5, this.H0);
        k31Var2.setTextSize(1, 14.0f);
        lxb.X(k31Var2, i4, this.H0);
        k31Var2.setGravity(17);
        k31Var2.setAlpha(0.0f);
        k31Var2.setScaleX(0.85f);
        k31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(k31Var, k1f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(k31Var2, k1f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(kh6.M0(j < 0 ? 2131749905 : z ? 2131749896 : 2131749906, null));
        int i6 = dv7.J3;
        if (z) {
            linearLayout2.addView(frameLayout2, k1f.t(-2, -2, 1, 0, 9, 0, 4));
            ic6 ic6Var2 = new ic6(context, this.H0);
            lxb.G(ic6Var2, i5, this.H0);
            ic6Var2.setTextSize(1, 14.0f);
            lxb.X(ic6Var2, i4, this.H0);
            ic6Var2.setGravity(17);
            linearLayout2.addView(ic6Var2, k1f.t(-2, -2, 1, 26, 4, 26, 6));
            k31Var.setText(kh6.M0(2131749895, null));
            ic6Var2.setText(kh6.M0(2131749894, null));
            this.m2 = ic6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, k1f.t(-1, -2, 1, 0, 9, 0, 6));
                j5b D = s5b.v(i, false).D(j, true);
                b = 9;
                gg7 gg7Var = new gg7((Object) this, (Object) D, j, (Object) glcVar, (Object) context, (byte) 7);
                gg7Var.run();
                k31Var.addOnAttachStateChangeListener(new id(gg7Var, b));
                i2 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                dv7.f(i).h(k31Var, i6, new xx1((Object) D, (Object) gg7Var, (byte) 25));
                z94 z94Var = new z94(i2, false);
                this.Y1 = z94Var;
                z94Var.O = new ls1(this, (byte) 7);
                this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(z94Var);
                this.j1.setSelectorType(b);
                this.j1.setSelectorDrawableColor(0);
                m25 m25Var = new m25();
                this.Z1 = m25Var;
                m25Var.C = false;
                m25Var.m = false;
                m25Var.n(350L);
                m25Var.o(t63Var3);
                m25Var.D = (byte) 40;
                this.j1.setItemAnimator(m25Var);
                this.j1.setOnItemClickListener(new ve9() { // from class: k25
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // ve9
                    public final void d(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        a35 a35Var = a35.this;
                        my0 my0Var = a35Var.c;
                        byte b2 = 1;
                        sgc G = a35Var.P1.G(i7 - 1);
                        if (G == null || !G.I(t25.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z2 = obj instanceof r15;
                        Context context2 = context;
                        int i8 = i;
                        glc glcVar2 = glcVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z2) {
                            new n25(a35Var, context2, i8, (r15) obj, a35Var.S1, new g25(a35Var, glcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            j5b j5bVar = a35Var.d2;
                            long j2 = j;
                            if (j5bVar != null && a35Var.h2 == a35Var.f2) {
                                ArrayList arrayList = j5bVar.l;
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
                                if (savedStarGift == null || b18.o(savedStarGift.gift)) {
                                    return;
                                }
                                o25 o25Var = new o25(a35Var, a35Var.getContext(), i8, njc.h(i8).e(), a35Var.H0);
                                o25Var.i2(savedStarGift, null);
                                o25Var.X1(j2, new ddc((Object) a35Var, (Object) o25Var, j2, (Object) glcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    jh0 jh0Var = new jh0();
                                    jh0Var.a = true;
                                    jh0Var.e = true;
                                    p25 p25Var = new p25(j2, starGift.title, starGift.id, a35Var.H0, my0Var.getViewTreeObserver(), new h25());
                                    p25Var.e = new xx1((Object) a35Var, (Object) glcVar2, (byte) 24);
                                    S.showAsSheet(p25Var, jh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                p00.U0(context2, a35Var.H0, i8, j2, starGift.id, new g25(a35Var, glcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new m41(my0Var, a35Var.H0).R(starGift.getDocument(), bm.V2(kh6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                md7 md7Var = new md7((Object) a35Var, (Object) context2, i8, (Object) starGift, (Object) glcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    de deVar = new de(3, null, a35Var.getContext());
                                    deVar.r(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(checkcansendgift, new jv0((Object) a35Var, (Object) deVar, (Object) md7Var, (Object) glcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || njc.h(i8).p()) {
                                    md7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    lt8 lt8Var = new lt8(S2, i8, null, null, starGift, a35Var.H0);
                                    lf0 lf0Var2 = new lf0(a35Var.getContext());
                                    om omVar = new om(bm.M(160.0f), 4, lf0Var2, false);
                                    lf0Var2.setImageDrawable(omVar);
                                    lf0Var2.addOnAttachStateChangeListener(new rq1(omVar, (byte) 1));
                                    omVar.i(starGift.getDocument(), false);
                                    lt8Var.s2 = lf0Var2;
                                    lt8Var.show();
                                    omVar.f();
                                    return;
                                }
                                return;
                            }
                            iwb iwbVar = a35Var.H0;
                            if (context2 != null) {
                                vy0 h = op9.h(1, iwbVar, context2, false);
                                LinearLayout j3 = op9.j(context2, 1);
                                j3.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                lf0 lf0Var3 = new lf0(context2);
                                y7b.f1(lf0Var3.getImageReceiver(), starGift, dv7.p2);
                                j3.addView(lf0Var3, k1f.t(dv7.p2, dv7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                bh4.w(textView3, nwb.j5, iwbVar, 1, 20.0f);
                                op9.q(textView3, 17, null, 2131749909);
                                TextView m = js8.m(j3, textView3, k1f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(bm.o());
                                m.setGravity(17);
                                js8.x(m, nwb.q7, iwbVar, null, 2131749910);
                                j3.addView(m, k1f.t(-1, -2, 17, 20, 0, 20, 4));
                                urb urbVar = new urb(context2, iwbVar);
                                if (starGift.first_sale_date != 0) {
                                    urbVar.h(starGift.first_sale_date, kh6.M0(2131749912, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    urbVar.h(starGift.last_sale_date, kh6.M0(2131749911, null));
                                }
                                urbVar.g(kh6.M0(2131749908, null), y7b.b1(false, "⭐️ ".concat(kh6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    y7b.C0(urbVar, i8, starGift, iwbVar);
                                }
                                j3.addView(urbVar, k1f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                l61 l61Var = new l61(iwbVar, context2, true);
                                l61Var.i(kh6.M0(2131747497, null), false, true);
                                j3.addView(l61Var, k1f.o(-1, 48));
                                h.N = j3;
                                vy0[] vy0VarArr = {h};
                                vy0VarArr[0].R0 = false;
                                l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 6));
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
                if (yk0.a(i).c(j)) {
                    V0(true);
                }
                dv7.f(i).b(this, dv7.o5);
                dv7.f(i).b(this, dv7.I3);
                dv7.f(i).b(this, dv7.G0);
                dv7.f(i).b(this, dv7.L3);
                dv7.f(i).b(this, i6);
                this.k1.setTitle(E0());
                dv7.i(this.k1.getTitleTextView());
                bm.E2(this.k1);
                this.r1 = false;
                y35 y35Var = this.V0;
                nh0 nh0Var = new nh0(y35Var, new e25(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.s2 = view;
                frameLayout3.addView(view, k1f.e(-1, 0, 48));
                View view2 = this.s2;
                int i7 = this.s0;
                bm.y3(view2, i7, 0, i7, 0);
                View view3 = this.s2;
                view3.setBackground(nh0Var.b(view3));
                this.t2 = new View(context);
                lrc lrcVar = new lrc(-2, this.H0, context, true);
                this.v2 = lrcVar;
                lrcVar.r = 12;
                int i8 = nwb.z6;
                lrcVar.h(i8, nwb.G6, i8, nwb.i6, nwb.d6);
                lrc lrcVar2 = this.v2;
                sm0 sm0Var = nh0Var.c;
                qm0 c = sm0Var.c(lrcVar2, null, false);
                c.q(v2e.l(this.H0));
                c.s(bm.M(20.0f));
                lrcVar2.setBlurredBackground(c);
                this.v2.setDelegate(new so4((Object) this, (byte) 4));
                pu puVar = new pu(this, context, new TextPaint(1), (byte) 16);
                this.u2 = puVar;
                puVar.addView(this.v2, k1f.e(-2, 40, 51));
                this.u2.setVisibility(8);
                frameLayout3.addView(this.u2, k1f.e(-1, 40, 48));
                pu puVar2 = this.u2;
                int i9 = this.s0;
                bm.y3(puVar2, i9, 0, i9, 0);
                xta xtaVar = new xta(context, this.H0);
                this.q2 = xtaVar;
                xtaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.q2.setTitle(E0());
                this.q2.setTitlesAlpha(0.0f);
                this.q2.setActionBarMenuOnItemClick(new op2(this, (byte) 20));
                nh0Var.j(frameLayout3, this.j1, this.q2, this.H0);
                xta xtaVar2 = this.q2;
                int i10 = this.s0;
                bm.y3(xtaVar2, i10, 0, i10, 0);
                this.q2.setBackground(null);
                pk9 pk9Var = new pk9(i, this.H0, context);
                qm0 c2 = sm0Var.c(pk9Var, null, false);
                c2.q(v2e.l(this.H0));
                c2.s(bm.M(23.0f));
                c2.r(bm.M(6.0f));
                pk9Var.setBackground(c2);
                w7f.a(pk9Var);
                pk9Var.setOnClickListener(new n15(this, frameLayout3, pk9Var, (byte) 1));
                pk9Var.setOnWidthChanged(new f25(this, (byte) 0));
                this.q2.addView(pk9Var, k1f.e(-2, 58, 5));
                y35Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, k1f.t(-2, -2, 1, 0, 9, 0, 4));
            dv7.i(k31Var);
            k31Var.setText(dy3.m(bm.V2(kh6.a0(null, null, 2131749904, str)), k31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = 3;
        b = 9;
        z94 z94Var2 = new z94(i2, false);
        this.Y1 = z94Var2;
        z94Var2.O = new ls1(this, (byte) 7);
        this.j1.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(z94Var2);
        this.j1.setSelectorType(b);
        this.j1.setSelectorDrawableColor(0);
        m25 m25Var2 = new m25();
        this.Z1 = m25Var2;
        m25Var2.C = false;
        m25Var2.m = false;
        m25Var2.n(350L);
        m25Var2.o(t63Var3);
        m25Var2.D = (byte) 40;
        this.j1.setItemAnimator(m25Var2);
        this.j1.setOnItemClickListener(new ve9() { // from class: k25
            /* JADX WARN: Multi-variable type inference failed */
            @Override // ve9
            public final void d(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                a35 a35Var = a35.this;
                my0 my0Var = a35Var.c;
                byte b2 = 1;
                sgc G = a35Var.P1.G(i72 - 1);
                if (G == null || !G.I(t25.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z2 = obj instanceof r15;
                Context context2 = context;
                int i82 = i;
                glc glcVar2 = glcVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z2) {
                    new n25(a35Var, context2, i82, (r15) obj, a35Var.S1, new g25(a35Var, glcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    j5b j5bVar = a35Var.d2;
                    long j2 = j;
                    if (j5bVar != null && a35Var.h2 == a35Var.f2) {
                        ArrayList arrayList = j5bVar.l;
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
                        if (savedStarGift == null || b18.o(savedStarGift.gift)) {
                            return;
                        }
                        o25 o25Var = new o25(a35Var, a35Var.getContext(), i82, njc.h(i82).e(), a35Var.H0);
                        o25Var.i2(savedStarGift, null);
                        o25Var.X1(j2, new ddc((Object) a35Var, (Object) o25Var, j2, (Object) glcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            jh0 jh0Var = new jh0();
                            jh0Var.a = true;
                            jh0Var.e = true;
                            p25 p25Var = new p25(j2, starGift.title, starGift.id, a35Var.H0, my0Var.getViewTreeObserver(), new h25());
                            p25Var.e = new xx1((Object) a35Var, (Object) glcVar2, (byte) 24);
                            S.showAsSheet(p25Var, jh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        p00.U0(context2, a35Var.H0, i82, j2, starGift.id, new g25(a35Var, glcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new m41(my0Var, a35Var.H0).R(starGift.getDocument(), bm.V2(kh6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        md7 md7Var = new md7((Object) a35Var, (Object) context2, i82, (Object) starGift, (Object) glcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            de deVar = new de(3, null, a35Var.getContext());
                            deVar.r(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(checkcansendgift, new jv0((Object) a35Var, (Object) deVar, (Object) md7Var, (Object) glcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || njc.h(i82).p()) {
                            md7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            lt8 lt8Var = new lt8(S2, i82, null, null, starGift, a35Var.H0);
                            lf0 lf0Var2 = new lf0(a35Var.getContext());
                            om omVar = new om(bm.M(160.0f), 4, lf0Var2, false);
                            lf0Var2.setImageDrawable(omVar);
                            lf0Var2.addOnAttachStateChangeListener(new rq1(omVar, (byte) 1));
                            omVar.i(starGift.getDocument(), false);
                            lt8Var.s2 = lf0Var2;
                            lt8Var.show();
                            omVar.f();
                            return;
                        }
                        return;
                    }
                    iwb iwbVar = a35Var.H0;
                    if (context2 != null) {
                        vy0 h = op9.h(1, iwbVar, context2, false);
                        LinearLayout j3 = op9.j(context2, 1);
                        j3.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        lf0 lf0Var3 = new lf0(context2);
                        y7b.f1(lf0Var3.getImageReceiver(), starGift, dv7.p2);
                        j3.addView(lf0Var3, k1f.t(dv7.p2, dv7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        bh4.w(textView3, nwb.j5, iwbVar, 1, 20.0f);
                        op9.q(textView3, 17, null, 2131749909);
                        TextView m = js8.m(j3, textView3, k1f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(bm.o());
                        m.setGravity(17);
                        js8.x(m, nwb.q7, iwbVar, null, 2131749910);
                        j3.addView(m, k1f.t(-1, -2, 17, 20, 0, 20, 4));
                        urb urbVar = new urb(context2, iwbVar);
                        if (starGift.first_sale_date != 0) {
                            urbVar.h(starGift.first_sale_date, kh6.M0(2131749912, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            urbVar.h(starGift.last_sale_date, kh6.M0(2131749911, null));
                        }
                        urbVar.g(kh6.M0(2131749908, null), y7b.b1(false, "⭐️ ".concat(kh6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            y7b.C0(urbVar, i82, starGift, iwbVar);
                        }
                        j3.addView(urbVar, k1f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        l61 l61Var = new l61(iwbVar, context2, true);
                        l61Var.i(kh6.M0(2131747497, null), false, true);
                        j3.addView(l61Var, k1f.o(-1, 48));
                        h.N = j3;
                        vy0[] vy0VarArr = {h};
                        vy0VarArr[0].R0 = false;
                        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 6));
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
        if (yk0.a(i).c(j)) {
        }
        dv7.f(i).b(this, dv7.o5);
        dv7.f(i).b(this, dv7.I3);
        dv7.f(i).b(this, dv7.G0);
        dv7.f(i).b(this, dv7.L3);
        dv7.f(i).b(this, i6);
        this.k1.setTitle(E0());
        dv7.i(this.k1.getTitleTextView());
        bm.E2(this.k1);
        this.r1 = false;
        y35 y35Var2 = this.V0;
        nh0 nh0Var2 = new nh0(y35Var2, new e25(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.s2 = view4;
        frameLayout32.addView(view4, k1f.e(-1, 0, 48));
        View view22 = this.s2;
        int i72 = this.s0;
        bm.y3(view22, i72, 0, i72, 0);
        View view32 = this.s2;
        view32.setBackground(nh0Var2.b(view32));
        this.t2 = new View(context);
        lrc lrcVar3 = new lrc(-2, this.H0, context, true);
        this.v2 = lrcVar3;
        lrcVar3.r = 12;
        int i82 = nwb.z6;
        lrcVar3.h(i82, nwb.G6, i82, nwb.i6, nwb.d6);
        lrc lrcVar22 = this.v2;
        sm0 sm0Var2 = nh0Var2.c;
        qm0 c3 = sm0Var2.c(lrcVar22, null, false);
        c3.q(v2e.l(this.H0));
        c3.s(bm.M(20.0f));
        lrcVar22.setBlurredBackground(c3);
        this.v2.setDelegate(new so4((Object) this, (byte) 4));
        pu puVar3 = new pu(this, context, new TextPaint(1), (byte) 16);
        this.u2 = puVar3;
        puVar3.addView(this.v2, k1f.e(-2, 40, 51));
        this.u2.setVisibility(8);
        frameLayout32.addView(this.u2, k1f.e(-1, 40, 48));
        pu puVar22 = this.u2;
        int i92 = this.s0;
        bm.y3(puVar22, i92, 0, i92, 0);
        xta xtaVar3 = new xta(context, this.H0);
        this.q2 = xtaVar3;
        xtaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.q2.setTitle(E0());
        this.q2.setTitlesAlpha(0.0f);
        this.q2.setActionBarMenuOnItemClick(new op2(this, (byte) 20));
        nh0Var2.j(frameLayout32, this.j1, this.q2, this.H0);
        xta xtaVar22 = this.q2;
        int i102 = this.s0;
        bm.y3(xtaVar22, i102, 0, i102, 0);
        this.q2.setBackground(null);
        pk9 pk9Var2 = new pk9(i, this.H0, context);
        qm0 c22 = sm0Var2.c(pk9Var2, null, false);
        c22.q(v2e.l(this.H0));
        c22.s(bm.M(23.0f));
        c22.r(bm.M(6.0f));
        pk9Var2.setBackground(c22);
        w7f.a(pk9Var2);
        pk9Var2.setOnClickListener(new n15(this, frameLayout32, pk9Var2, (byte) 1));
        pk9Var2.setOnWidthChanged(new f25(this, (byte) 0));
        this.q2.addView(pk9Var2, k1f.e(-2, 58, 5));
        y35Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.O1, 0, true, new sx4((Object) this, (byte) 3), this.H0);
        this.P1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.T1 ? kh6.M0(2131749879, null) : dy3.m(kh6.a0(null, null, 2131749788, this.U1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // wz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        xta xtaVar = this.q2;
        if (xtaVar == null) {
            return;
        }
        int i2 = bm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        xtaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / bm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.p2 ? this.n2 : this.o2;
        float f4 = Float.NaN;
        hf9 hf9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != hf9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == hf9Var) {
                f = hf9Var.getY() + height;
                this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = bm.M(6.0f) + currentActionBarHeight + i2;
                z = this.x2;
                pu puVar = this.u2;
                if (z) {
                    puVar.setVisibility(8);
                } else {
                    View view3 = this.t2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == hf9Var) {
                        hf9Var.getClass();
                        this.y2 = RecyclerView.S(view4);
                        f4 = hf9Var.getY() + view4.getY() + bm.M(6.0f);
                    }
                    float h = nh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = hf9Var.getChildCount() > 0 ? hf9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.y2 < 0 || RecyclerView.S(childAt) <= this.y2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    puVar.setTranslationY(max2);
                    puVar.setVisibility(0);
                    M = Math.max(M, Math.round(((bm.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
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
        M = bm.M(6.0f) + currentActionBarHeight + i2;
        z = this.x2;
        pu puVar2 = this.u2;
        if (z) {
        }
        view = this.s2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // wz0
    public final void R0() {
        super.R0();
        xta xtaVar = this.q2;
        if (xtaVar != null) {
            xtaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, bic bicVar) {
        boolean z;
        boolean z2;
        long j;
        j5b j5bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        lrc lrcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        j5b j5bVar2;
        j5b j5bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.x2 = false;
        this.p2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(sgc.k(this.V1));
            this.p2 = true;
            arrayList.add(sgc.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                sgc q = sgc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                sgc q2 = sgc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                sgc q3 = sgc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = t25.b;
                    sgc L = sgc.L(t25.class);
                    L.v = 1;
                    L.H = (r15) obj;
                    arrayList.add(L);
                }
            }
            z = true;
        }
        s5b v = s5b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new kn1(this, b)).collect(Collectors.toCollection(new ln1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yh(b2)).collect(Collectors.toCollection(new ln1((byte) 0)));
        }
        if (this.S1 != njc.h(this.O1).e() && (j5bVar3 = this.d2) != null) {
            ArrayList arrayList5 = j5bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !b18.o(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (xi7.s1(this.O1).n4.I2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (j5bVar2 = this.d2) == null || j5bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(sgc.E(bm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(sgc.E(bm.M(16.0f)));
        } else {
            arrayList.add(sgc.k(this.V1));
        }
        arrayList.add(sgc.k(this.X1));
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
            arrayList6.add(kh6.M0(2131749890, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(kh6.M0(2131749886, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(kh6.M0(2131749889, null));
        if (this.j2 && !this.k2) {
            this.k2 = true;
            this.h2 = this.g2;
        }
        arrayList.add(sgc.n(this.t2, 52));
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
                    lrcVar = this.v2;
                    if (i5 >= size3) {
                        break;
                    }
                    lrcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                lrcVar.y.f();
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
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(t63Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !b18.o(starGift3)) {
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
                    sgc i11 = t25.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(t25.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (j5bVar = this.d2) != null && !j5bVar.j) {
            j5bVar.a();
            sgc q4 = sgc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            sgc q5 = sgc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            sgc q6 = sgc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            sgc q7 = sgc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            sgc q8 = sgc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            sgc q9 = sgc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(sgc.E(bm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            hf9 hf9Var = this.j1;
            if (i >= hf9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? hf9Var.getHeight() : f;
            }
            View childAt = hf9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return hf9Var.getY() + childAt.getY();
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
                    r15 r15Var = new r15(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(r15Var);
                    if (o21.b()) {
                        if (r15Var.f() > j) {
                            j = r15Var.f();
                        }
                    } else if (r15Var.h() != null && lj0.h().j()) {
                        h33 h33Var = new h33();
                        h33Var.b = "inapp";
                        h33Var.a = r15Var.h();
                        arrayList2.add(h33Var.a());
                    }
                }
            }
            if (o21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((r15) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                lj0.h().o(arrayList2, new e25(this));
            }
        }
        if (arrayList.isEmpty()) {
            wo0.l(this.O1, null, new f25(this, b));
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if (i == dv7.o5) {
            W0();
            return;
        }
        if (i == dv7.I3) {
            bic bicVar2 = this.P1;
            if (bicVar2 != null) {
                bicVar2.O(true);
                return;
            }
            return;
        }
        if (i != dv7.G0) {
            if (i != dv7.L3) {
                if (i == dv7.J3 && objArr[1] == this.d2 && (bicVar = this.P1) != null) {
                    bicVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new m41(this.c, this.H0).s(starGift.sticker, kh6.M0(2131749907, null), bm.V2(kh6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            bic bicVar3 = this.P1;
            if (bicVar3 != null) {
                bicVar3.O(true);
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
            TLRPC.UserFull Y1 = xi7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == njc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    k10.v(kh6.a0(null, null, 2131743330, gi3.s(j)), m41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            bic bicVar4 = this.P1;
            if (bicVar4 != null) {
                bicVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            bic bicVar5 = this.P1;
            if (bicVar5 != null) {
                bicVar5.O(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        dv7.f(i).n(this, dv7.o5);
        dv7.f(i).n(this, dv7.I3);
        dv7.f(i).n(this, dv7.G0);
        dv7.f(i).n(this, dv7.L3);
        dv7.f(i).n(this, dv7.J3);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (xi7.s1(i).x2()) {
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
            k10.v(kh6.a0(null, null, 2131743330, gi3.s(this.S1)), m41.b0(S), R.raw.error, 36);
        }
    }

    public a35(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
