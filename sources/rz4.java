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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rz4 extends nz0 implements kp7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public x05 D2;
    public boolean E2;
    public final int S1;
    public ncc T1;
    public List U1;
    public TLRPC.DisallowedGiftsSettings V1;
    public final long W1;
    public final boolean X1;
    public final String Y1;
    public final b6 Z1;
    public final FrameLayout a2;
    public final LinearLayout b2;
    public final t84 c2;
    public final dz4 d2;
    public final b31 e2;
    public final b31 f2;
    public final ArrayList g2;
    public final vza h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public o1b p2;
    public final n86 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final eoa u2;
    public final fn0 v2;
    public final View w2;
    public final View x2;
    public final su y2;
    public final wlc z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0444  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rz4(final Context context, final int i, final long j, List list, final rfc rfcVar) {
        super(context, null, false, false, null);
        r53 r53Var;
        String str;
        int i2;
        int i3;
        this.g2 = new ArrayList();
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        vy4 vy4Var = new vy4(this);
        r53 r53Var2 = r53.h;
        this.v2 = new fn0(0, vy4Var, r53Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.S1 = i;
        this.W1 = j;
        boolean z = aec.h(i).e() == j;
        this.X1 = z;
        this.U1 = list;
        int i4 = brb.b6;
        u0(i4);
        L(i4);
        this.h2 = e0b.v(i, false).D(aec.h(i).e(), true);
        e0b.v(i, false).U();
        df0 df0Var = new df0(context);
        df0Var.setImportantForAccessibility(2);
        rc0 rc0Var = new rc0((wqb) null);
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            String l = nec.l(Y1);
            this.Y1 = l;
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
            TLRPC.UserFull Z1 = ye7.t1(i).Z1(j);
            this.V1 = (j == aec.h(i).e() || Z1 == null) ? null : Z1.disallowed_stargifts;
            if (Z1 == null) {
                ye7.t1(i).g3(Y1, 0, true, null);
            }
            r53Var = r53Var2;
            str = l;
        } else {
            r53Var = r53Var2;
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            str = N0 == null ? "" : N0.title;
            this.Y1 = str;
            rc0Var.p(N0);
            df0Var.g(N0, rc0Var);
        }
        this.u1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.Z1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        o1b o1bVar = new o1b(context, 70, 0);
        this.p2 = o1bVar;
        b6Var.addView(o1bVar, dve.c(-1.0f, -1));
        df0Var.setRoundRadius(hm.L(42.0f));
        b6Var.addView(df0Var, dve.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        s1f.a(df0Var);
        df0Var.setOnClickListener(new lz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, dve.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        ht2.t(textView, 1, 20.0f);
        int i5 = brb.j5;
        asb.X(textView, i5, this.J0);
        textView.setGravity(17);
        linearLayout.addView(textView, dve.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ei5.a(textView.getText(), textView.getPaint()));
        n86 n86Var = new n86(context, this.J0);
        int i6 = brb.Xc;
        asb.G(n86Var, i6, this.J0);
        n86Var.setTextSize(1, 14.0f);
        asb.X(n86Var, i5, this.J0);
        n86Var.setGravity(17);
        n86Var.setLineSpacing(hm.L(2.33f), 1.0f);
        linearLayout.addView(n86Var, dve.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(nd6.M0(2131750001, null));
        n86Var.setText(TextUtils.concat(hm.S2(nd6.a0(null, null, 2131750000, str)), " ", hm.D2(hm.i2(nd6.M0(2131749999, null), new qn3((byte) 9)), true)));
        n86Var.setMaxWidth(ei5.a(n86Var.getText(), n86Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        ht2.t(textView2, 1, 20.0f);
        asb.X(textView2, i5, this.J0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, dve.t(-1, -2, 1, 4, 0, 4, 0));
        b31 b31Var = new b31(context, this.J0, (byte) 4);
        this.e2 = b31Var;
        asb.G(b31Var, i6, this.J0);
        b31Var.setTextSize(1, 14.0f);
        asb.X(b31Var, i5, this.J0);
        b31Var.setGravity(17);
        r53 r53Var3 = r53Var;
        b31 b31Var2 = new b31(context, this.J0, (byte) 5);
        this.f2 = b31Var2;
        asb.G(b31Var2, i6, this.J0);
        b31Var2.setTextSize(1, 14.0f);
        asb.X(b31Var2, i5, this.J0);
        b31Var2.setGravity(17);
        b31Var2.setAlpha(0.0f);
        b31Var2.setScaleX(0.85f);
        b31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(b31Var, dve.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(b31Var2, dve.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(nd6.M0(j < 0 ? 2131749879 : z ? 2131749870 : 2131749880, null));
        byte b = 8;
        int i7 = op7.H3;
        if (z) {
            linearLayout2.addView(frameLayout2, dve.t(-2, -2, 1, 0, 9, 0, 4));
            n86 n86Var2 = new n86(context, this.J0);
            asb.G(n86Var2, i6, this.J0);
            n86Var2.setTextSize(1, 14.0f);
            asb.X(n86Var2, i5, this.J0);
            n86Var2.setGravity(17);
            linearLayout2.addView(n86Var2, dve.t(-2, -2, 1, 26, 4, 26, 6));
            b31Var.setText(nd6.M0(2131749869, null));
            n86Var2.setText(nd6.M0(2131749868, null));
            this.q2 = n86Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, dve.t(-1, -2, 1, 0, 9, 0, 6));
                vza D = e0b.v(i, false).D(j, true);
                i2 = 9;
                ic7 ic7Var = new ic7((Object) this, (Object) D, j, (Object) rfcVar, (Object) context, (byte) 7);
                ic7Var.run();
                b31Var.addOnAttachStateChangeListener(new xd(ic7Var, b));
                i3 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                op7.f(i).h(b31Var, i7, new ox1((Object) D, (Object) ic7Var, (byte) 25));
                t84 t84Var = new t84(i3, false);
                this.c2 = t84Var;
                t84Var.O = new as1(this, (byte) 7);
                this.n1.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                this.n1.setClipToPadding(false);
                this.n1.setClipChildren(false);
                this.n1.setLayoutManager(t84Var);
                this.n1.setSelectorType(i2);
                this.n1.setSelectorDrawableColor(0);
                dz4 dz4Var = new dz4();
                this.d2 = dz4Var;
                dz4Var.C = false;
                dz4Var.m = false;
                dz4Var.n(350L);
                dz4Var.o(r53Var3);
                dz4Var.D = (byte) 40;
                this.n1.setItemAnimator(dz4Var);
                this.n1.setOnItemClickListener(new i99() { // from class: bz4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // i99
                    public final void d(int i8, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        rz4 rz4Var = rz4.this;
                        dy0 dy0Var = rz4Var.c;
                        byte b2 = 1;
                        ebc G = rz4Var.T1.G(i8 - 1);
                        if (G == null || !G.H(kz4.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z2 = obj instanceof iy4;
                        Context context2 = context;
                        int i9 = i;
                        rfc rfcVar2 = rfcVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z2) {
                            new ez4(rz4Var, context2, i9, (iy4) obj, rz4Var.W1, new xy4(rz4Var, rfcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            vza vzaVar = rz4Var.h2;
                            long j2 = j;
                            if (vzaVar != null && rz4Var.l2 == rz4Var.j2) {
                                ArrayList arrayList = vzaVar.l;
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
                                if (savedStarGift == null || nv7.n(savedStarGift.gift)) {
                                    return;
                                }
                                fz4 fz4Var = new fz4(rz4Var, rz4Var.getContext(), i9, aec.h(i9).e(), rz4Var.J0);
                                fz4Var.o2(savedStarGift, null);
                                fz4Var.d2(j2, new s7c((Object) rz4Var, (Object) fz4Var, j2, (Object) rfcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    ch0 ch0Var = new ch0();
                                    ch0Var.a = true;
                                    ch0Var.e = true;
                                    gz4 gz4Var = new gz4(j2, starGift.title, starGift.id, rz4Var.J0, dy0Var.getViewTreeObserver(), new yy4());
                                    gz4Var.f = new ox1((Object) rz4Var, (Object) rfcVar2, (byte) 24);
                                    S.showAsSheet(gz4Var, ch0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                e00.a1(context2, rz4Var.J0, i9, j2, starGift.id, new xy4(rz4Var, rfcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new d41(dy0Var, rz4Var.J0).R(starGift.getDocument(), hm.S2(nd6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                o97 o97Var = new o97((Object) rz4Var, (Object) context2, i9, (Object) starGift, (Object) rfcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    ie ieVar = new ie(3, null, rz4Var.getContext());
                                    ieVar.q(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(checkcansendgift, new av0((Object) rz4Var, (Object) ieVar, (Object) o97Var, (Object) rfcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || aec.h(i9).p()) {
                                    o97Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    wn8 wn8Var = new wn8(S2, i9, null, null, starGift, rz4Var.J0);
                                    df0 df0Var2 = new df0(rz4Var.getContext());
                                    um umVar = new um(hm.L(160.0f), 4, df0Var2, false);
                                    df0Var2.setImageDrawable(umVar);
                                    df0Var2.addOnAttachStateChangeListener(new fq1(umVar, (byte) 1));
                                    umVar.i(starGift.getDocument(), false);
                                    wn8Var.w2 = df0Var2;
                                    wn8Var.show();
                                    umVar.f();
                                    return;
                                }
                                return;
                            }
                            wqb wqbVar = rz4Var.J0;
                            if (context2 != null) {
                                my0 h = mk9.h(1, wqbVar, context2, false);
                                LinearLayout j3 = mk9.j(context2, 1);
                                j3.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                df0 df0Var3 = new df0(context2);
                                h2b.f1(df0Var3.getImageReceiver(), starGift, op7.p2);
                                j3.addView(df0Var3, dve.t(op7.p2, op7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                te4.w(textView3, brb.j5, wqbVar, 1, 20.0f);
                                mk9.q(textView3, 17, null, 2131749883);
                                TextView m = um8.m(j3, textView3, dve.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(hm.o());
                                m.setGravity(17);
                                um8.x(m, brb.q7, wqbVar, null, 2131749884);
                                j3.addView(m, dve.t(-1, -2, 17, 20, 0, 20, 4));
                                hmb hmbVar = new hmb(context2, wqbVar);
                                if (starGift.first_sale_date != 0) {
                                    hmbVar.h(starGift.first_sale_date, nd6.M0(2131749886, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    hmbVar.h(starGift.last_sale_date, nd6.M0(2131749885, null));
                                }
                                hmbVar.g(nd6.M0(2131749882, null), h2b.b1(false, "⭐️ ".concat(nd6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    h2b.C0(hmbVar, i9, starGift, wqbVar);
                                }
                                j3.addView(hmbVar, dve.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                c61 c61Var = new c61(wqbVar, context2, true);
                                c61Var.i(nd6.M0(2131747526, null), false, true);
                                j3.addView(c61Var, dve.o(-1, 48));
                                h.O = j3;
                                my0[] my0VarArr = {h};
                                my0VarArr[0].T0 = false;
                                c61Var.setOnClickListener(new g5(my0VarArr, (byte) 6));
                                my0VarArr[0].J();
                                e S3 = LaunchActivity.S();
                                if (!hm.O1() && !hm.s1(S3)) {
                                    my0VarArr[0].Y(S3);
                                }
                                my0VarArr[0].show();
                            }
                        }
                    }
                });
                c1();
                this.T1.O(false);
                X0();
                if (pk0.a(i).c(j)) {
                    b1(true);
                }
                op7.f(i).b(this, op7.m5);
                op7.f(i).b(this, op7.G3);
                op7.f(i).b(this, op7.E0);
                op7.f(i).b(this, op7.J3);
                op7.f(i).b(this, i7);
                this.o1.setTitle(K0());
                op7.i(this.o1.getTitleTextView());
                hm.B2(this.o1);
                this.v1 = false;
                o05 o05Var = this.X0;
                fh0 fh0Var = new fh0(o05Var, new vy4(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, dve.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.u0;
                hm.v3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(fh0Var.a(view3));
                this.x2 = new View(context);
                wlc wlcVar = new wlc(-2, this.J0, context, true);
                this.z2 = wlcVar;
                wlcVar.r = 12;
                int i9 = brb.z6;
                wlcVar.h(i9, brb.G6, i9, brb.i6, brb.d6);
                wlc wlcVar2 = this.z2;
                lm0 lm0Var = fh0Var.c;
                jm0 c = lm0Var.c(wlcVar2, null, false);
                c.q(swd.l(this.J0));
                c.s(hm.L(20.0f));
                wlcVar2.setBlurredBackground(c);
                this.z2.setDelegate(new a54((Object) this, (byte) 6));
                su suVar = new su(this, context, new TextPaint(1), (byte) 16);
                this.y2 = suVar;
                suVar.addView(this.z2, dve.e(-2, 40, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, dve.e(-1, 40, 48));
                su suVar2 = this.y2;
                int i10 = this.u0;
                hm.v3(suVar2, i10, 0, i10, 0);
                eoa eoaVar = new eoa(context, this.J0);
                this.u2 = eoaVar;
                eoaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(K0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new qh2(this, (byte) 21));
                fh0Var.h(frameLayout3, this.n1, this.u2, this.J0);
                eoa eoaVar2 = this.u2;
                int i11 = this.u0;
                hm.v3(eoaVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                kf9 kf9Var = new kf9(i, this.J0, context);
                jm0 c2 = lm0Var.c(kf9Var, null, false);
                c2.q(swd.l(this.J0));
                c2.s(hm.L(23.0f));
                c2.r(hm.L(6.0f));
                kf9Var.setBackground(c2);
                s1f.a(kf9Var);
                kf9Var.setOnClickListener(new ey4(this, frameLayout3, kf9Var, (byte) 1));
                kf9Var.setOnWidthChanged(new wy4(this, (byte) 0));
                this.u2.addView(kf9Var, dve.e(-2, 58, 5));
                o05Var.i(this.b);
                this.T1.O(false);
            }
            linearLayout2.addView(frameLayout2, dve.t(-2, -2, 1, 0, 9, 0, 4));
            op7.i(b31Var);
            b31Var.setText(uw3.m(hm.S2(nd6.a0(null, null, 2131749878, str)), b31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i3 = 3;
        i2 = 9;
        t84 t84Var2 = new t84(i3, false);
        this.c2 = t84Var2;
        t84Var2.O = new as1(this, (byte) 7);
        this.n1.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        this.n1.setClipToPadding(false);
        this.n1.setClipChildren(false);
        this.n1.setLayoutManager(t84Var2);
        this.n1.setSelectorType(i2);
        this.n1.setSelectorDrawableColor(0);
        dz4 dz4Var2 = new dz4();
        this.d2 = dz4Var2;
        dz4Var2.C = false;
        dz4Var2.m = false;
        dz4Var2.n(350L);
        dz4Var2.o(r53Var3);
        dz4Var2.D = (byte) 40;
        this.n1.setItemAnimator(dz4Var2);
        this.n1.setOnItemClickListener(new i99() { // from class: bz4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // i99
            public final void d(int i82, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                rz4 rz4Var = rz4.this;
                dy0 dy0Var = rz4Var.c;
                byte b2 = 1;
                ebc G = rz4Var.T1.G(i82 - 1);
                if (G == null || !G.H(kz4.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z2 = obj instanceof iy4;
                Context context2 = context;
                int i92 = i;
                rfc rfcVar2 = rfcVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z2) {
                    new ez4(rz4Var, context2, i92, (iy4) obj, rz4Var.W1, new xy4(rz4Var, rfcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    vza vzaVar = rz4Var.h2;
                    long j2 = j;
                    if (vzaVar != null && rz4Var.l2 == rz4Var.j2) {
                        ArrayList arrayList = vzaVar.l;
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
                        if (savedStarGift == null || nv7.n(savedStarGift.gift)) {
                            return;
                        }
                        fz4 fz4Var = new fz4(rz4Var, rz4Var.getContext(), i92, aec.h(i92).e(), rz4Var.J0);
                        fz4Var.o2(savedStarGift, null);
                        fz4Var.d2(j2, new s7c((Object) rz4Var, (Object) fz4Var, j2, (Object) rfcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            ch0 ch0Var = new ch0();
                            ch0Var.a = true;
                            ch0Var.e = true;
                            gz4 gz4Var = new gz4(j2, starGift.title, starGift.id, rz4Var.J0, dy0Var.getViewTreeObserver(), new yy4());
                            gz4Var.f = new ox1((Object) rz4Var, (Object) rfcVar2, (byte) 24);
                            S.showAsSheet(gz4Var, ch0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        e00.a1(context2, rz4Var.J0, i92, j2, starGift.id, new xy4(rz4Var, rfcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new d41(dy0Var, rz4Var.J0).R(starGift.getDocument(), hm.S2(nd6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        o97 o97Var = new o97((Object) rz4Var, (Object) context2, i92, (Object) starGift, (Object) rfcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            ie ieVar = new ie(3, null, rz4Var.getContext());
                            ieVar.q(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i92).sendRequest(checkcansendgift, new av0((Object) rz4Var, (Object) ieVar, (Object) o97Var, (Object) rfcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || aec.h(i92).p()) {
                            o97Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            wn8 wn8Var = new wn8(S2, i92, null, null, starGift, rz4Var.J0);
                            df0 df0Var2 = new df0(rz4Var.getContext());
                            um umVar = new um(hm.L(160.0f), 4, df0Var2, false);
                            df0Var2.setImageDrawable(umVar);
                            df0Var2.addOnAttachStateChangeListener(new fq1(umVar, (byte) 1));
                            umVar.i(starGift.getDocument(), false);
                            wn8Var.w2 = df0Var2;
                            wn8Var.show();
                            umVar.f();
                            return;
                        }
                        return;
                    }
                    wqb wqbVar = rz4Var.J0;
                    if (context2 != null) {
                        my0 h = mk9.h(1, wqbVar, context2, false);
                        LinearLayout j3 = mk9.j(context2, 1);
                        j3.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        df0 df0Var3 = new df0(context2);
                        h2b.f1(df0Var3.getImageReceiver(), starGift, op7.p2);
                        j3.addView(df0Var3, dve.t(op7.p2, op7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        te4.w(textView3, brb.j5, wqbVar, 1, 20.0f);
                        mk9.q(textView3, 17, null, 2131749883);
                        TextView m = um8.m(j3, textView3, dve.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(hm.o());
                        m.setGravity(17);
                        um8.x(m, brb.q7, wqbVar, null, 2131749884);
                        j3.addView(m, dve.t(-1, -2, 17, 20, 0, 20, 4));
                        hmb hmbVar = new hmb(context2, wqbVar);
                        if (starGift.first_sale_date != 0) {
                            hmbVar.h(starGift.first_sale_date, nd6.M0(2131749886, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            hmbVar.h(starGift.last_sale_date, nd6.M0(2131749885, null));
                        }
                        hmbVar.g(nd6.M0(2131749882, null), h2b.b1(false, "⭐️ ".concat(nd6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            h2b.C0(hmbVar, i92, starGift, wqbVar);
                        }
                        j3.addView(hmbVar, dve.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        c61 c61Var = new c61(wqbVar, context2, true);
                        c61Var.i(nd6.M0(2131747526, null), false, true);
                        j3.addView(c61Var, dve.o(-1, 48));
                        h.O = j3;
                        my0[] my0VarArr = {h};
                        my0VarArr[0].T0 = false;
                        c61Var.setOnClickListener(new g5(my0VarArr, (byte) 6));
                        my0VarArr[0].J();
                        e S3 = LaunchActivity.S();
                        if (!hm.O1() && !hm.s1(S3)) {
                            my0VarArr[0].Y(S3);
                        }
                        my0VarArr[0].show();
                    }
                }
            }
        });
        c1();
        this.T1.O(false);
        X0();
        if (pk0.a(i).c(j)) {
        }
        op7.f(i).b(this, op7.m5);
        op7.f(i).b(this, op7.G3);
        op7.f(i).b(this, op7.E0);
        op7.f(i).b(this, op7.J3);
        op7.f(i).b(this, i7);
        this.o1.setTitle(K0());
        op7.i(this.o1.getTitleTextView());
        hm.B2(this.o1);
        this.v1 = false;
        o05 o05Var2 = this.X0;
        fh0 fh0Var2 = new fh0(o05Var2, new vy4(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, dve.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.u0;
        hm.v3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(fh0Var2.a(view32));
        this.x2 = new View(context);
        wlc wlcVar3 = new wlc(-2, this.J0, context, true);
        this.z2 = wlcVar3;
        wlcVar3.r = 12;
        int i92 = brb.z6;
        wlcVar3.h(i92, brb.G6, i92, brb.i6, brb.d6);
        wlc wlcVar22 = this.z2;
        lm0 lm0Var2 = fh0Var2.c;
        jm0 c3 = lm0Var2.c(wlcVar22, null, false);
        c3.q(swd.l(this.J0));
        c3.s(hm.L(20.0f));
        wlcVar22.setBlurredBackground(c3);
        this.z2.setDelegate(new a54((Object) this, (byte) 6));
        su suVar3 = new su(this, context, new TextPaint(1), (byte) 16);
        this.y2 = suVar3;
        suVar3.addView(this.z2, dve.e(-2, 40, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, dve.e(-1, 40, 48));
        su suVar22 = this.y2;
        int i102 = this.u0;
        hm.v3(suVar22, i102, 0, i102, 0);
        eoa eoaVar3 = new eoa(context, this.J0);
        this.u2 = eoaVar3;
        eoaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(K0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new qh2(this, (byte) 21));
        fh0Var2.h(frameLayout32, this.n1, this.u2, this.J0);
        eoa eoaVar22 = this.u2;
        int i112 = this.u0;
        hm.v3(eoaVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        kf9 kf9Var2 = new kf9(i, this.J0, context);
        jm0 c22 = lm0Var2.c(kf9Var2, null, false);
        c22.q(swd.l(this.J0));
        c22.s(hm.L(23.0f));
        c22.r(hm.L(6.0f));
        kf9Var2.setBackground(c22);
        s1f.a(kf9Var2);
        kf9Var2.setOnClickListener(new ey4(this, frameLayout32, kf9Var2, (byte) 1));
        kf9Var2.setOnWidthChanged(new wy4(this, (byte) 0));
        this.u2.addView(kf9Var2, dve.e(-2, 58, 5));
        o05Var2.i(this.b);
        this.T1.O(false);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.S1, 0, true, new iv4((Object) this, (byte) 3), this.J0);
        this.T1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return this.X1 ? nd6.M0(2131749853, null) : uw3.m(nd6.a0(null, null, 2131749762, this.Y1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // nz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(Canvas canvas, int i) {
        float f;
        int L;
        boolean z;
        View view;
        eoa eoaVar = this.u2;
        if (eoaVar == null) {
            return;
        }
        int i2 = hm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, a1() - f2);
        eoaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / hm.L(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        u99 u99Var = this.n1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != u99Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == u99Var) {
                f = u99Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : a1() == -3.4028235E38f, !this.J);
                L = hm.L(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                su suVar = this.y2;
                if (z) {
                    suVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == u99Var) {
                        u99Var.getClass();
                        this.C2 = RecyclerView.S(view4);
                        f4 = u99Var.getY() + view4.getY() + hm.L(6.0f);
                    }
                    float f5 = fh0.f(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = u99Var.getChildCount() > 0 ? u99Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.S(childAt) <= this.C2) ? this.b.getHeight() : f5;
                    }
                    float max2 = Math.max(f5, f4);
                    suVar.setTranslationY(max2);
                    suVar.setVisibility(0);
                    L = Math.max(L, Math.round(((hm.L(46.0f) + f5) - max) - Math.max(0.0f, max2 - f5)));
                }
                view = this.w2;
                view.setTranslationY(max);
                view.setAlpha(l);
                if (view.getLayoutParams().height == L) {
                    view.getLayoutParams().height = L;
                    view.requestLayout();
                    return;
                }
                return;
            }
        }
        f = Float.NaN;
        this.v2.a(Float.isNaN(f) ? f < f3 : a1() == -3.4028235E38f, !this.J);
        L = hm.L(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        su suVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == L) {
        }
    }

    @Override // nz0
    public final void X0() {
        super.X0();
        eoa eoaVar = this.u2;
        if (eoaVar != null) {
            eoaVar.setTitle(K0());
        }
    }

    public final void Z0(ArrayList arrayList, ncc nccVar) {
        boolean z;
        boolean z2;
        long j;
        vza vzaVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        wlc wlcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        vza vzaVar2;
        vza vzaVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.X1 || this.W1 < 0 || ((disallowedGiftsSettings4 = this.V1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(ebc.k(this.Z1));
            this.t2 = true;
            arrayList.add(ebc.k(this.a2));
            ArrayList arrayList2 = this.g2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                ebc q = ebc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                ebc q2 = ebc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                ebc q3 = ebc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.g2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = kz4.b;
                    ebc K = ebc.K(kz4.class);
                    K.v = 1;
                    K.H = (iy4) obj;
                    arrayList.add(K);
                }
            }
            z = true;
        }
        e0b v = e0b.v(this.S1, false);
        ArrayList arrayList4 = this.m2 ? v.J : v.I;
        if (this.V1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new ym1(this, b)).collect(Collectors.toCollection(new zm1((byte) 0)));
        }
        byte b2 = 5;
        if (this.W1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new ei(b2)).collect(Collectors.toCollection(new zm1((byte) 0)));
        }
        if (this.W1 != aec.h(this.S1).e() && (vzaVar3 = this.h2) != null) {
            ArrayList arrayList5 = vzaVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !nv7.n(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (ye7.t1(this.S1).m4.F2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.V1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (vzaVar2 = this.h2) == null || vzaVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.V1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(ebc.D(hm.L(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(ebc.D(hm.L(16.0f)));
        } else {
            arrayList.add(ebc.k(this.Z1));
        }
        arrayList.add(ebc.k(this.b2));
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
            arrayList6.add(nd6.M0(2131749864, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.V1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.j2 = arrayList6.size();
            arrayList6.add(nd6.M0(2131749860, null));
        }
        this.k2 = arrayList6.size();
        arrayList6.add(nd6.M0(2131749863, null));
        if (this.n2 && !this.o2) {
            this.o2 = true;
            this.l2 = this.k2;
        }
        arrayList.add(ebc.n(this.x2, 52));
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
                    wlcVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    wlcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                wlcVar.y.f();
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
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).start();
            this.f2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(r53Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !nv7.n(starGift3)) {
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
                    ebc i11 = kz4.i(i10, starGift4, i10 == this.j2, starGift4.limited && (disallowedGiftsSettings2 = this.V1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.l2;
                arrayList.add(kz4.i(i12, starGift, i12 == this.j2, starGift.limited && (disallowedGiftsSettings = this.V1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.l2;
        int i14 = this.j2;
        if (i13 == i14 && (vzaVar = this.h2) != null && !vzaVar.j) {
            vzaVar.a();
            ebc q4 = ebc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ebc q5 = ebc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ebc q6 = ebc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            ebc q7 = ebc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            ebc q8 = ebc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            ebc q9 = ebc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(ebc.D(hm.L(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float a1() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            u99 u99Var = this.n1;
            if (i >= u99Var.getChildCount()) {
                return f == Float.MAX_VALUE ? u99Var.getHeight() : f;
            }
            View childAt = u99Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return u99Var.getY() + childAt.getY();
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
                    iy4 iy4Var = new iy4(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(iy4Var);
                    if (f21.b()) {
                        if (iy4Var.f() > j) {
                            j = iy4Var.f();
                        }
                    } else if (iy4Var.h() != null && dj0.h().j()) {
                        j5 j5Var = new j5();
                        j5Var.b = "inapp";
                        j5Var.a = iy4Var.h();
                        arrayList2.add(j5Var.a());
                    }
                }
            }
            if (f21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((iy4) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                dj0.h().o(arrayList2, new vy4(this));
            }
        }
        if (arrayList.isEmpty()) {
            oo0.l(this.S1, null, new wy4(this, b));
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if (i == op7.m5) {
            c1();
            return;
        }
        if (i == op7.G3) {
            ncc nccVar2 = this.T1;
            if (nccVar2 != null) {
                nccVar2.O(true);
                return;
            }
            return;
        }
        if (i != op7.E0) {
            if (i != op7.J3) {
                if (i == op7.H3 && objArr[1] == this.h2 && (nccVar = this.T1) != null) {
                    nccVar.O(true);
                    return;
                }
                return;
            }
            if (this.J) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new d41(this.c, this.J0).s(starGift.sticker, nd6.M0(2131749881, null), hm.S2(nd6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            ncc nccVar3 = this.T1;
            if (nccVar3 != null) {
                nccVar3.O(true);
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
            TLRPC.UserFull Z1 = ye7.t1(i3).Z1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == aec.h(i3).e() || Z1 == null) ? null : Z1.disallowed_stargifts;
            this.V1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    b10.v(nd6.a0(null, null, 2131743365, fh3.s(j)), d41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            ncc nccVar4 = this.T1;
            if (nccVar4 != null) {
                nccVar4.O(true);
            }
        }
        ArrayList arrayList = this.g2;
        if (arrayList == null || arrayList.isEmpty()) {
            c1();
            ncc nccVar5 = this.T1;
            if (nccVar5 != null) {
                nccVar5.O(true);
            }
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        int i = this.S1;
        op7.f(i).n(this, op7.m5);
        op7.f(i).n(this, op7.G3);
        op7.f(i).n(this, op7.E0);
        op7.f(i).n(this, op7.J3);
        op7.f(i).n(this, op7.H3);
    }

    @Override // my0
    public final void q0() {
        try {
            super.q0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        int i = this.S1;
        if (ye7.t1(i).y2()) {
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
            b10.v(nd6.a0(null, null, 2131743365, fh3.s(this.W1)), d41.b0(S), R.raw.error, 36);
        }
    }

    public rz4(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
