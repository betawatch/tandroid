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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a35 extends wz0 implements nu7 {
    public h45 A2;
    public boolean B2;
    public final int O1;
    public rhc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final y94 Y1;
    public final m25 Z1;
    public final k31 a2;
    public final k31 b2;
    public final ArrayList c2;
    public final f5b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public z6b m2;
    public final hc6 n2;
    public final TextView o2;
    public final TextView p2;
    public boolean q2;
    public final qta r2;
    public final on0 s2;
    public final View t2;
    public final View u2;
    public final f6a v2;
    public final brc w2;
    public final ArrayList x2;
    public boolean y2;
    public int z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0440  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a35(final Context context, final int i, final long j, List list, final xkc xkcVar) {
        super(context, null, false, false, null);
        r63 r63Var;
        String str;
        byte b;
        int i2;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        e25 e25Var = new e25(this);
        r63 r63Var2 = r63.h;
        this.s2 = new on0(0, e25Var, r63Var2, 320L, false);
        this.x2 = new ArrayList();
        this.z2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = djc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i3 = jwb.b6;
        p0(i3);
        H(i3);
        this.d2 = o5b.v(i, false).D(djc.h(i).e(), true);
        o5b.v(i, false).U();
        lf0 lf0Var = new lf0(context);
        lf0Var.setImportantForAccessibility(2);
        zc0 zc0Var = new zc0((ewb) null);
        if (j > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            String l = rjc.l(X1);
            this.U1 = l;
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
            TLRPC.UserFull Y1 = li7.s1(i).Y1(j);
            this.R1 = (j == djc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                li7.s1(i).f3(X1, 0, true, null);
            }
            r63Var = r63Var2;
            str = l;
        } else {
            r63Var = r63Var2;
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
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
        z6b z6bVar = new z6b(context, 70, 0);
        this.m2 = z6bVar;
        b6Var.addView(z6bVar, b1f.c(-1.0f, -1));
        lf0Var.setRoundRadius(am.M(42.0f));
        b6Var.addView(lf0Var, b1f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        n7f.a(lf0Var);
        lf0Var.setOnClickListener(new vz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, b1f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.o2 = textView;
        ku2.s(textView, 1, 20.0f);
        int i4 = jwb.j5;
        hxb.X(textView, i4, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, b1f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(xl5.a(textView.getText(), textView.getPaint()));
        hc6 hc6Var = new hc6(context, this.H0);
        int i5 = jwb.Xc;
        hxb.G(hc6Var, i5, this.H0);
        hc6Var.setTextSize(1, 14.0f);
        hxb.X(hc6Var, i4, this.H0);
        hc6Var.setGravity(17);
        hc6Var.setLineSpacing(am.M(2.33f), 1.0f);
        linearLayout.addView(hc6Var, b1f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(jh6.M0(2131750027, null));
        hc6Var.setText(TextUtils.concat(am.V2(jh6.a0(null, null, 2131750026, str)), " ", am.G2(am.l2(jh6.M0(2131750025, null), new po3((byte) 9)), true)));
        hc6Var.setMaxWidth(xl5.a(hc6Var.getText(), hc6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.p2 = textView2;
        ku2.s(textView2, 1, 20.0f);
        hxb.X(textView2, i4, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, b1f.t(-1, -2, 1, 4, 0, 4, 0));
        k31 k31Var = new k31(context, this.H0, (byte) 3);
        this.a2 = k31Var;
        hxb.G(k31Var, i5, this.H0);
        k31Var.setTextSize(1, 14.0f);
        hxb.X(k31Var, i4, this.H0);
        k31Var.setGravity(17);
        boolean z2 = z;
        k31 k31Var2 = new k31(context, this.H0, (byte) 4);
        this.b2 = k31Var2;
        hxb.G(k31Var2, i5, this.H0);
        k31Var2.setTextSize(1, 14.0f);
        hxb.X(k31Var2, i4, this.H0);
        k31Var2.setGravity(17);
        k31Var2.setAlpha(0.0f);
        k31Var2.setScaleX(0.85f);
        k31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(k31Var, b1f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(k31Var2, b1f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(jh6.M0(j < 0 ? 2131749906 : z2 ? 2131749897 : 2131749907, null));
        int i6 = ru7.J3;
        if (z2) {
            linearLayout2.addView(frameLayout2, b1f.t(-2, -2, 1, 0, 9, 0, 4));
            hc6 hc6Var2 = new hc6(context, this.H0);
            hxb.G(hc6Var2, i5, this.H0);
            hc6Var2.setTextSize(1, 14.0f);
            hxb.X(hc6Var2, i4, this.H0);
            hc6Var2.setGravity(17);
            linearLayout2.addView(hc6Var2, b1f.t(-2, -2, 1, 26, 4, 26, 6));
            k31Var.setText(jh6.M0(2131749896, null));
            hc6Var2.setText(jh6.M0(2131749895, null));
            this.n2 = hc6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, b1f.t(-1, -2, 1, 0, 9, 0, 6));
                f5b D = o5b.v(i, false).D(j, true);
                b = 9;
                tf7 tf7Var = new tf7((Object) this, (Object) D, j, (Object) xkcVar, (Object) context, (byte) 7);
                tf7Var.run();
                k31Var.addOnAttachStateChangeListener(new hd(tf7Var, b));
                i2 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                ru7.f(i).h(k31Var, i6, new tx1((Object) D, (Object) tf7Var, (byte) 25));
                y94 y94Var = new y94(i2, false);
                this.Y1 = y94Var;
                y94Var.O = new js1(this, (byte) 7);
                this.j1.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(y94Var);
                this.j1.setSelectorType(b);
                this.j1.setSelectorDrawableColor(0);
                m25 m25Var = new m25();
                this.Z1 = m25Var;
                m25Var.C = false;
                m25Var.m = false;
                m25Var.n(350L);
                m25Var.o(r63Var);
                m25Var.D = (byte) 40;
                this.j1.setItemAnimator(m25Var);
                this.j1.setOnItemClickListener(new me9() { // from class: k25
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // me9
                    public final void d(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        a35 a35Var = a35.this;
                        my0 my0Var = a35Var.c;
                        byte b2 = 1;
                        ggc G = a35Var.P1.G(i7 - 1);
                        if (G == null || !G.I(t25.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof r15;
                        Context context2 = context;
                        int i8 = i;
                        xkc xkcVar2 = xkcVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new n25(a35Var, context2, i8, (r15) obj, a35Var.S1, new g25(a35Var, xkcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            f5b f5bVar = a35Var.d2;
                            long j2 = j;
                            if (f5bVar != null && a35Var.h2 == a35Var.f2) {
                                ArrayList arrayList = f5bVar.l;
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
                                if (savedStarGift == null || q08.p(savedStarGift.gift)) {
                                    return;
                                }
                                o25 o25Var = new o25(a35Var, a35Var.getContext(), i8, djc.h(i8).e(), a35Var.H0);
                                o25Var.k2(savedStarGift, null);
                                o25Var.Z1(j2, new xcc((Object) a35Var, (Object) o25Var, j2, (Object) xkcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    kh0 kh0Var = new kh0();
                                    kh0Var.a = true;
                                    kh0Var.e = true;
                                    p25 p25Var = new p25(j2, starGift.title, starGift.id, a35Var.H0, my0Var.getViewTreeObserver(), new h25());
                                    p25Var.f = new tx1((Object) a35Var, (Object) xkcVar2, (byte) 24);
                                    S.showAsSheet(p25Var, kh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                o00.U0(context2, a35Var.H0, i8, j2, starGift.id, new g25(a35Var, xkcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new m41(my0Var, a35Var.H0).R(starGift.getDocument(), am.V2(jh6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                ad7 ad7Var = new ad7((Object) a35Var, (Object) context2, i8, (Object) starGift, (Object) xkcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    ce ceVar = new ce(3, null, a35Var.getContext());
                                    ceVar.r(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(checkcansendgift, new jv0((Object) a35Var, (Object) ceVar, (Object) ad7Var, (Object) xkcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || djc.h(i8).p()) {
                                    ad7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    bt8 bt8Var = new bt8(S2, i8, null, null, starGift, a35Var.H0);
                                    lf0 lf0Var2 = new lf0(a35Var.getContext());
                                    nm nmVar = new nm(am.M(160.0f), 4, lf0Var2, false);
                                    lf0Var2.setImageDrawable(nmVar);
                                    lf0Var2.addOnAttachStateChangeListener(new pq1(nmVar, (byte) 1));
                                    nmVar.i(starGift.getDocument(), false);
                                    bt8Var.s2 = lf0Var2;
                                    bt8Var.show();
                                    nmVar.f();
                                    return;
                                }
                                return;
                            }
                            ewb ewbVar = a35Var.H0;
                            if (context2 != null) {
                                vy0 h = gp9.h(1, ewbVar, context2, false);
                                LinearLayout j3 = gp9.j(context2, 1);
                                j3.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                lf0 lf0Var3 = new lf0(context2);
                                t7b.g1(lf0Var3.getImageReceiver(), starGift, ru7.p2);
                                j3.addView(lf0Var3, b1f.t(ru7.p2, ru7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                ah4.w(textView3, jwb.j5, ewbVar, 1, 20.0f);
                                gp9.q(textView3, 17, null, 2131749910);
                                TextView m = zr8.m(j3, textView3, b1f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(am.o());
                                m.setGravity(17);
                                zr8.x(m, jwb.q7, ewbVar, null, 2131749911);
                                j3.addView(m, b1f.t(-1, -2, 17, 20, 0, 20, 4));
                                qrb qrbVar = new qrb(context2, ewbVar);
                                if (starGift.first_sale_date != 0) {
                                    qrbVar.h(starGift.first_sale_date, jh6.M0(2131749913, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    qrbVar.h(starGift.last_sale_date, jh6.M0(2131749912, null));
                                }
                                qrbVar.g(jh6.M0(2131749909, null), t7b.c1(false, "⭐️ ".concat(jh6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    t7b.D0(qrbVar, i8, starGift, ewbVar);
                                }
                                j3.addView(qrbVar, b1f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                l61 l61Var = new l61(ewbVar, context2, true);
                                l61Var.i(jh6.M0(2131747489, null), false, true);
                                j3.addView(l61Var, b1f.o(-1, 48));
                                h.N = j3;
                                vy0[] vy0VarArr = {h};
                                vy0VarArr[0].R0 = false;
                                l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 6));
                                vy0VarArr[0].F();
                                e S3 = LaunchActivity.S();
                                if (!am.R1() && !am.v1(S3)) {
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
                ru7.f(i).b(this, ru7.o5);
                ru7.f(i).b(this, ru7.I3);
                ru7.f(i).b(this, ru7.G0);
                ru7.f(i).b(this, ru7.L3);
                ru7.f(i).b(this, i6);
                this.k1.setTitle(E0());
                ru7.i(this.k1.getTitleTextView());
                am.E2(this.k1);
                this.r1 = false;
                y35 y35Var = this.V0;
                oh0 oh0Var = new oh0(y35Var, new e25(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.t2 = view;
                frameLayout3.addView(view, b1f.e(-1, 0, 48));
                View view2 = this.t2;
                int i7 = this.s0;
                am.y3(view2, i7, 0, i7, 0);
                View view3 = this.t2;
                view3.setBackground(oh0Var.b(view3));
                this.u2 = new View(context);
                brc brcVar = new brc(-2, this.H0, context, true);
                this.w2 = brcVar;
                brcVar.r = 12;
                int i8 = jwb.z6;
                brcVar.i(i8, jwb.G6, i8, jwb.i6, jwb.d6);
                brc brcVar2 = this.w2;
                tm0 tm0Var = oh0Var.c;
                rm0 c = tm0Var.c(brcVar2, null, false);
                c.q(o2e.l(this.H0));
                c.s(am.M(20.0f));
                c.r(am.M(6.0f));
                brcVar2.setBlurredBackground(c);
                this.w2.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
                this.w2.setDelegate(new fj4((Object) this, (byte) 6));
                f6a f6aVar = new f6a(this, context, new TextPaint(1), (byte) 17);
                this.v2 = f6aVar;
                f6aVar.addView(this.w2, b1f.e(-2, 52, 51));
                this.v2.setVisibility(8);
                frameLayout3.addView(this.v2, b1f.e(-1, 52, 48));
                f6a f6aVar2 = this.v2;
                int i9 = this.s0;
                am.y3(f6aVar2, i9, 0, i9, 0);
                qta qtaVar = new qta(context, this.H0);
                this.r2 = qtaVar;
                qtaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.r2.setTitle(E0());
                this.r2.setTitlesAlpha(0.0f);
                this.r2.setActionBarMenuOnItemClick(new ii2(this, (byte) 21));
                oh0Var.j(frameLayout3, this.j1, this.r2, this.H0);
                qta qtaVar2 = this.r2;
                int i10 = this.s0;
                am.y3(qtaVar2, i10, 0, i10, 0);
                this.r2.setBackground(null);
                hk9 hk9Var = new hk9(i, this.H0, context);
                rm0 c2 = tm0Var.c(hk9Var, null, false);
                c2.q(o2e.l(this.H0));
                c2.s(am.M(23.0f));
                c2.r(am.M(6.0f));
                hk9Var.setBackground(c2);
                n7f.a(hk9Var);
                hk9Var.setOnClickListener(new n15(this, frameLayout3, hk9Var, (byte) 1));
                hk9Var.setOnWidthChanged(new f25(this, (byte) 0));
                this.r2.addView(hk9Var, b1f.e(-2, 58, 5));
                y35Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, b1f.t(-2, -2, 1, 0, 9, 0, 4));
            ru7.i(k31Var);
            k31Var.setText(ay3.m(am.V2(jh6.a0(null, null, 2131749905, str)), k31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = 3;
        b = 9;
        y94 y94Var2 = new y94(i2, false);
        this.Y1 = y94Var2;
        y94Var2.O = new js1(this, (byte) 7);
        this.j1.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(y94Var2);
        this.j1.setSelectorType(b);
        this.j1.setSelectorDrawableColor(0);
        m25 m25Var2 = new m25();
        this.Z1 = m25Var2;
        m25Var2.C = false;
        m25Var2.m = false;
        m25Var2.n(350L);
        m25Var2.o(r63Var);
        m25Var2.D = (byte) 40;
        this.j1.setItemAnimator(m25Var2);
        this.j1.setOnItemClickListener(new me9() { // from class: k25
            /* JADX WARN: Multi-variable type inference failed */
            @Override // me9
            public final void d(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                a35 a35Var = a35.this;
                my0 my0Var = a35Var.c;
                byte b2 = 1;
                ggc G = a35Var.P1.G(i72 - 1);
                if (G == null || !G.I(t25.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof r15;
                Context context2 = context;
                int i82 = i;
                xkc xkcVar2 = xkcVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new n25(a35Var, context2, i82, (r15) obj, a35Var.S1, new g25(a35Var, xkcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    f5b f5bVar = a35Var.d2;
                    long j2 = j;
                    if (f5bVar != null && a35Var.h2 == a35Var.f2) {
                        ArrayList arrayList = f5bVar.l;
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
                        if (savedStarGift == null || q08.p(savedStarGift.gift)) {
                            return;
                        }
                        o25 o25Var = new o25(a35Var, a35Var.getContext(), i82, djc.h(i82).e(), a35Var.H0);
                        o25Var.k2(savedStarGift, null);
                        o25Var.Z1(j2, new xcc((Object) a35Var, (Object) o25Var, j2, (Object) xkcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            kh0 kh0Var = new kh0();
                            kh0Var.a = true;
                            kh0Var.e = true;
                            p25 p25Var = new p25(j2, starGift.title, starGift.id, a35Var.H0, my0Var.getViewTreeObserver(), new h25());
                            p25Var.f = new tx1((Object) a35Var, (Object) xkcVar2, (byte) 24);
                            S.showAsSheet(p25Var, kh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        o00.U0(context2, a35Var.H0, i82, j2, starGift.id, new g25(a35Var, xkcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new m41(my0Var, a35Var.H0).R(starGift.getDocument(), am.V2(jh6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        ad7 ad7Var = new ad7((Object) a35Var, (Object) context2, i82, (Object) starGift, (Object) xkcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            ce ceVar = new ce(3, null, a35Var.getContext());
                            ceVar.r(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(checkcansendgift, new jv0((Object) a35Var, (Object) ceVar, (Object) ad7Var, (Object) xkcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || djc.h(i82).p()) {
                            ad7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            bt8 bt8Var = new bt8(S2, i82, null, null, starGift, a35Var.H0);
                            lf0 lf0Var2 = new lf0(a35Var.getContext());
                            nm nmVar = new nm(am.M(160.0f), 4, lf0Var2, false);
                            lf0Var2.setImageDrawable(nmVar);
                            lf0Var2.addOnAttachStateChangeListener(new pq1(nmVar, (byte) 1));
                            nmVar.i(starGift.getDocument(), false);
                            bt8Var.s2 = lf0Var2;
                            bt8Var.show();
                            nmVar.f();
                            return;
                        }
                        return;
                    }
                    ewb ewbVar = a35Var.H0;
                    if (context2 != null) {
                        vy0 h = gp9.h(1, ewbVar, context2, false);
                        LinearLayout j3 = gp9.j(context2, 1);
                        j3.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        lf0 lf0Var3 = new lf0(context2);
                        t7b.g1(lf0Var3.getImageReceiver(), starGift, ru7.p2);
                        j3.addView(lf0Var3, b1f.t(ru7.p2, ru7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        ah4.w(textView3, jwb.j5, ewbVar, 1, 20.0f);
                        gp9.q(textView3, 17, null, 2131749910);
                        TextView m = zr8.m(j3, textView3, b1f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(am.o());
                        m.setGravity(17);
                        zr8.x(m, jwb.q7, ewbVar, null, 2131749911);
                        j3.addView(m, b1f.t(-1, -2, 17, 20, 0, 20, 4));
                        qrb qrbVar = new qrb(context2, ewbVar);
                        if (starGift.first_sale_date != 0) {
                            qrbVar.h(starGift.first_sale_date, jh6.M0(2131749913, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            qrbVar.h(starGift.last_sale_date, jh6.M0(2131749912, null));
                        }
                        qrbVar.g(jh6.M0(2131749909, null), t7b.c1(false, "⭐️ ".concat(jh6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            t7b.D0(qrbVar, i82, starGift, ewbVar);
                        }
                        j3.addView(qrbVar, b1f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        l61 l61Var = new l61(ewbVar, context2, true);
                        l61Var.i(jh6.M0(2131747489, null), false, true);
                        j3.addView(l61Var, b1f.o(-1, 48));
                        h.N = j3;
                        vy0[] vy0VarArr = {h};
                        vy0VarArr[0].R0 = false;
                        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 6));
                        vy0VarArr[0].F();
                        e S3 = LaunchActivity.S();
                        if (!am.R1() && !am.v1(S3)) {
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
        ru7.f(i).b(this, ru7.o5);
        ru7.f(i).b(this, ru7.I3);
        ru7.f(i).b(this, ru7.G0);
        ru7.f(i).b(this, ru7.L3);
        ru7.f(i).b(this, i6);
        this.k1.setTitle(E0());
        ru7.i(this.k1.getTitleTextView());
        am.E2(this.k1);
        this.r1 = false;
        y35 y35Var2 = this.V0;
        oh0 oh0Var2 = new oh0(y35Var2, new e25(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.t2 = view4;
        frameLayout32.addView(view4, b1f.e(-1, 0, 48));
        View view22 = this.t2;
        int i72 = this.s0;
        am.y3(view22, i72, 0, i72, 0);
        View view32 = this.t2;
        view32.setBackground(oh0Var2.b(view32));
        this.u2 = new View(context);
        brc brcVar3 = new brc(-2, this.H0, context, true);
        this.w2 = brcVar3;
        brcVar3.r = 12;
        int i82 = jwb.z6;
        brcVar3.i(i82, jwb.G6, i82, jwb.i6, jwb.d6);
        brc brcVar22 = this.w2;
        tm0 tm0Var2 = oh0Var2.c;
        rm0 c3 = tm0Var2.c(brcVar22, null, false);
        c3.q(o2e.l(this.H0));
        c3.s(am.M(20.0f));
        c3.r(am.M(6.0f));
        brcVar22.setBlurredBackground(c3);
        this.w2.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        this.w2.setDelegate(new fj4((Object) this, (byte) 6));
        f6a f6aVar3 = new f6a(this, context, new TextPaint(1), (byte) 17);
        this.v2 = f6aVar3;
        f6aVar3.addView(this.w2, b1f.e(-2, 52, 51));
        this.v2.setVisibility(8);
        frameLayout32.addView(this.v2, b1f.e(-1, 52, 48));
        f6a f6aVar22 = this.v2;
        int i92 = this.s0;
        am.y3(f6aVar22, i92, 0, i92, 0);
        qta qtaVar3 = new qta(context, this.H0);
        this.r2 = qtaVar3;
        qtaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.r2.setTitle(E0());
        this.r2.setTitlesAlpha(0.0f);
        this.r2.setActionBarMenuOnItemClick(new ii2(this, (byte) 21));
        oh0Var2.j(frameLayout32, this.j1, this.r2, this.H0);
        qta qtaVar22 = this.r2;
        int i102 = this.s0;
        am.y3(qtaVar22, i102, 0, i102, 0);
        this.r2.setBackground(null);
        hk9 hk9Var2 = new hk9(i, this.H0, context);
        rm0 c22 = tm0Var2.c(hk9Var2, null, false);
        c22.q(o2e.l(this.H0));
        c22.s(am.M(23.0f));
        c22.r(am.M(6.0f));
        hk9Var2.setBackground(c22);
        n7f.a(hk9Var2);
        hk9Var2.setOnClickListener(new n15(this, frameLayout32, hk9Var2, (byte) 1));
        hk9Var2.setOnWidthChanged(new f25(this, (byte) 0));
        this.r2.addView(hk9Var2, b1f.e(-2, 58, 5));
        y35Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.O1, 0, true, new qx4((Object) this, (byte) 3), this.H0);
        this.P1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.T1 ? jh6.M0(2131749880, null) : ay3.m(jh6.a0(null, null, 2131749789, this.U1), null, false, null, 0);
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
        qta qtaVar = this.r2;
        if (qtaVar == null) {
            return;
        }
        int i2 = am.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        qtaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / am.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.q2 ? this.o2 : this.p2;
        float f4 = Float.NaN;
        ye9 ye9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != ye9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == ye9Var) {
                f = ye9Var.getY() + height;
                this.s2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = am.M(6.0f) + currentActionBarHeight + i2;
                z = this.y2;
                f6a f6aVar = this.v2;
                if (z) {
                    f6aVar.setVisibility(8);
                } else {
                    View view3 = this.u2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == ye9Var) {
                        ye9Var.getClass();
                        this.z2 = RecyclerView.S(view4);
                        f4 = ye9Var.getY() + view4.getY() + am.M(6.0f);
                    }
                    float h = oh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = ye9Var.getChildCount() > 0 ? ye9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.z2 < 0 || RecyclerView.S(childAt) <= this.z2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    f6aVar.setTranslationY(max2 - am.M(6.0f));
                    f6aVar.setVisibility(0);
                    M = Math.max(M, Math.round(((am.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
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
        M = am.M(6.0f) + currentActionBarHeight + i2;
        z = this.y2;
        f6a f6aVar2 = this.v2;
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
        qta qtaVar = this.r2;
        if (qtaVar != null) {
            qtaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, rhc rhcVar) {
        boolean z;
        boolean z2;
        long j;
        f5b f5bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        brc brcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        f5b f5bVar2;
        f5b f5bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.y2 = false;
        this.q2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(ggc.k(this.V1));
            this.q2 = true;
            arrayList.add(ggc.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                ggc q = ggc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                ggc q2 = ggc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                ggc q3 = ggc.q(3, 34);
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
                    ggc L = ggc.L(t25.class);
                    L.v = 1;
                    L.H = (r15) obj;
                    arrayList.add(L);
                }
            }
            z = true;
        }
        o5b v = o5b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new hn1(this, b)).collect(Collectors.toCollection(new in1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new xh(b2)).collect(Collectors.toCollection(new in1((byte) 0)));
        }
        if (this.S1 != djc.h(this.O1).e() && (f5bVar3 = this.d2) != null) {
            ArrayList arrayList5 = f5bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !q08.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (li7.s1(this.O1).n4.H2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (f5bVar2 = this.d2) == null || f5bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(ggc.E(am.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(ggc.E(am.M(16.0f)));
        } else {
            arrayList.add(ggc.k(this.V1));
        }
        arrayList.add(ggc.k(this.X1));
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
            arrayList6.add(jh6.M0(2131749891, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(jh6.M0(2131749887, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(jh6.M0(2131749890, null));
        if ((this.j2 || this.l2) && !this.k2) {
            this.h2 = this.g2;
        }
        arrayList.add(ggc.n(this.u2, 52));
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
                    brcVar = this.w2;
                    if (i5 >= size3) {
                        break;
                    }
                    brcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                brcVar.b();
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
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(r63Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !q08.p(starGift3)) {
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
                    ggc i11 = t25.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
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
        if (i13 == i14 && (f5bVar = this.d2) != null && !f5bVar.j) {
            f5bVar.a();
            ggc q4 = ggc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ggc q5 = ggc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ggc q6 = ggc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            ggc q7 = ggc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            ggc q8 = ggc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            ggc q9 = ggc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(ggc.E(am.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            ye9 ye9Var = this.j1;
            if (i >= ye9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? ye9Var.getHeight() : f;
            }
            View childAt = ye9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return ye9Var.getY() + childAt.getY();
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
                    } else if (r15Var.h() != null && mj0.h().j()) {
                        f33 f33Var = new f33();
                        f33Var.b = "inapp";
                        f33Var.a = r15Var.h();
                        arrayList2.add(f33Var.a());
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
                mj0.h().o(arrayList2, new e25(this));
            }
        }
        if (arrayList.isEmpty()) {
            xo0.l(this.O1, null, new f25(this, b));
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if (i == ru7.o5) {
            W0();
            return;
        }
        if (i == ru7.I3) {
            rhc rhcVar2 = this.P1;
            if (rhcVar2 != null) {
                rhcVar2.O(true);
                return;
            }
            return;
        }
        if (i != ru7.G0) {
            if (i != ru7.L3) {
                if (i == ru7.J3 && objArr[1] == this.d2 && (rhcVar = this.P1) != null) {
                    rhcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new m41(this.c, this.H0).s(starGift.sticker, jh6.M0(2131749908, null), am.V2(jh6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            rhc rhcVar3 = this.P1;
            if (rhcVar3 != null) {
                rhcVar3.O(true);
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
            TLRPC.UserFull Y1 = li7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == djc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    j10.v(jh6.a0(null, null, 2131743316, fi3.s(j)), m41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            rhc rhcVar4 = this.P1;
            if (rhcVar4 != null) {
                rhcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            rhc rhcVar5 = this.P1;
            if (rhcVar5 != null) {
                rhcVar5.O(true);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        ru7.f(i).n(this, ru7.o5);
        ru7.f(i).n(this, ru7.I3);
        ru7.f(i).n(this, ru7.G0);
        ru7.f(i).n(this, ru7.L3);
        ru7.f(i).n(this, ru7.J3);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (li7.s1(i).x2()) {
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
            j10.v(jh6.a0(null, null, 2131743316, fi3.s(this.S1)), m41.b0(S), R.raw.error, 36);
        }
    }

    public a35(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
