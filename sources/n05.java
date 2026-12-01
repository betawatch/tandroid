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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n05 extends zy0 implements jr7 {
    public boolean A2;
    public final int O1;
    public oec P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final x84 Y1;
    public final zz4 Z1;
    public final n21 a2;
    public final n21 b2;
    public final ArrayList c2;
    public final z1b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public s3b l2;
    public final t96 m2;
    public final TextView n2;
    public final TextView o2;
    public boolean p2;
    public final kqa q2;
    public final qm0 r2;
    public final View s2;
    public final View t2;
    public final rt u2;
    public final wnc v2;
    public final ArrayList w2;
    public boolean x2;
    public int y2;
    public t15 z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n05(final Context context, final int i, final long j, List list, final shc shcVar) {
        super(context, null, false, false, null);
        q53 q53Var;
        String str;
        byte b;
        int i2;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        rz4 rz4Var = new rz4(this);
        q53 q53Var2 = q53.h;
        this.r2 = new qm0(0, rz4Var, q53Var2, 320L, false);
        this.w2 = new ArrayList();
        this.y2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = bgc.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i3 = ctb.b6;
        p0(i3);
        I(i3);
        this.d2 = i2b.v(i, false).D(bgc.h(i).e(), true);
        i2b.v(i, false).U();
        ne0 ne0Var = new ne0(context);
        ne0Var.setImportantForAccessibility(2);
        bc0 bc0Var = new bc0((ysb) null);
        if (j > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            String l = ogc.l(X1);
            this.U1 = l;
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            TLRPC.UserFull Y1 = fg7.s1(i).Y1(j);
            this.R1 = (j == bgc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                fg7.s1(i).f3(X1, 0, true, null);
            }
            q53Var = q53Var2;
            str = l;
        } else {
            q53Var = q53Var2;
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.U1 = str;
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
        }
        this.q1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.V1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        s3b s3bVar = new s3b(context, 70, 0);
        this.l2 = s3bVar;
        b6Var.addView(s3bVar, uxe.c(-1.0f, -1));
        ne0Var.setRoundRadius(gl.M(42.0f));
        b6Var.addView(ne0Var, uxe.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        f4f.a(ne0Var);
        ne0Var.setOnClickListener(new xy(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, uxe.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.n2 = textView;
        et2.s(textView, 1, 20.0f);
        int i4 = ctb.j5;
        aub.X(textView, i4, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, uxe.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(lj5.a(textView.getText(), textView.getPaint()));
        t96 t96Var = new t96(context, this.H0);
        int i5 = ctb.Xc;
        aub.G(t96Var, i5, this.H0);
        t96Var.setTextSize(1, 14.0f);
        aub.X(t96Var, i4, this.H0);
        t96Var.setGravity(17);
        t96Var.setLineSpacing(gl.M(2.33f), 1.0f);
        linearLayout.addView(t96Var, uxe.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(ve6.M0(2131750025, null));
        t96Var.setText(TextUtils.concat(gl.T2(ve6.a0(null, null, 2131750024, str)), " ", gl.E2(gl.j2(ve6.M0(2131750023, null), new pn3((byte) 9)), true)));
        t96Var.setMaxWidth(lj5.a(t96Var.getText(), t96Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.o2 = textView2;
        et2.s(textView2, 1, 20.0f);
        aub.X(textView2, i4, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, uxe.t(-1, -2, 1, 4, 0, 4, 0));
        n21 n21Var = new n21(context, this.H0, (byte) 3);
        this.a2 = n21Var;
        aub.G(n21Var, i5, this.H0);
        n21Var.setTextSize(1, 14.0f);
        aub.X(n21Var, i4, this.H0);
        n21Var.setGravity(17);
        q53 q53Var3 = q53Var;
        n21 n21Var2 = new n21(context, this.H0, (byte) 4);
        this.b2 = n21Var2;
        aub.G(n21Var2, i5, this.H0);
        n21Var2.setTextSize(1, 14.0f);
        aub.X(n21Var2, i4, this.H0);
        n21Var2.setGravity(17);
        n21Var2.setAlpha(0.0f);
        n21Var2.setScaleX(0.85f);
        n21Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(n21Var, uxe.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(n21Var2, uxe.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(ve6.M0(j < 0 ? 2131749903 : z ? 2131749894 : 2131749904, null));
        int i6 = nr7.H3;
        if (z) {
            linearLayout2.addView(frameLayout2, uxe.t(-2, -2, 1, 0, 9, 0, 4));
            t96 t96Var2 = new t96(context, this.H0);
            aub.G(t96Var2, i5, this.H0);
            t96Var2.setTextSize(1, 14.0f);
            aub.X(t96Var2, i4, this.H0);
            t96Var2.setGravity(17);
            linearLayout2.addView(t96Var2, uxe.t(-2, -2, 1, 26, 4, 26, 6));
            n21Var.setText(ve6.M0(2131749893, null));
            t96Var2.setText(ve6.M0(2131749892, null));
            this.m2 = t96Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, uxe.t(-1, -2, 1, 0, 9, 0, 6));
                z1b D = i2b.v(i, false).D(j, true);
                b = 9;
                od7 od7Var = new od7((Object) this, (Object) D, j, (Object) shcVar, (Object) context, (byte) 7);
                od7Var.run();
                n21Var.addOnAttachStateChangeListener(new wc(od7Var, b));
                i2 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                nr7.f(i).h(n21Var, i6, new gy1((Object) D, (Object) od7Var, (byte) 24));
                x84 x84Var = new x84(i2, false);
                this.Y1 = x84Var;
                x84Var.O = new nr1(this, (byte) 7);
                this.j1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(x84Var);
                this.j1.setSelectorType(b);
                this.j1.setSelectorDrawableColor(0);
                zz4 zz4Var = new zz4();
                this.Z1 = zz4Var;
                zz4Var.C = false;
                zz4Var.m = false;
                zz4Var.n(350L);
                zz4Var.o(q53Var3);
                zz4Var.D = (byte) 40;
                this.j1.setItemAnimator(zz4Var);
                this.j1.setOnItemClickListener(new hb9() { // from class: xz4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // hb9
                    public final void c(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        n05 n05Var = n05.this;
                        px0 px0Var = n05Var.c;
                        byte b2 = 1;
                        fdc G = n05Var.P1.G(i7 - 1);
                        if (G == null || !G.I(g05.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z2 = obj instanceof ez4;
                        Context context2 = context;
                        int i8 = i;
                        shc shcVar2 = shcVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z2) {
                            new a05(n05Var, context2, i8, (ez4) obj, n05Var.S1, new tz4(n05Var, shcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            z1b z1bVar = n05Var.d2;
                            long j2 = j;
                            if (z1bVar != null && n05Var.h2 == n05Var.f2) {
                                ArrayList arrayList = z1bVar.l;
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
                                if (savedStarGift == null || px7.n(savedStarGift.gift)) {
                                    return;
                                }
                                b05 b05Var = new b05(n05Var, n05Var.getContext(), i8, bgc.h(i8).e(), n05Var.H0);
                                b05Var.i2(savedStarGift, null);
                                b05Var.X1(j2, new u9c((Object) n05Var, (Object) b05Var, j2, (Object) shcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    lg0 lg0Var = new lg0();
                                    lg0Var.a = true;
                                    lg0Var.e = true;
                                    c05 c05Var = new c05(j2, starGift.title, starGift.id, n05Var.H0, px0Var.getViewTreeObserver(), new uz4());
                                    c05Var.f = new gy1((Object) n05Var, (Object) shcVar2, (byte) 23);
                                    S.showAsSheet(c05Var, lg0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                qz.U0(context2, n05Var.H0, i8, j2, starGift.id, new tz4(n05Var, shcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new p31(px0Var, n05Var.H0).R(starGift.getDocument(), gl.T2(ve6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                va7 va7Var = new va7((Object) n05Var, (Object) context2, i8, (Object) starGift, (Object) shcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    hd hdVar = new hd(3, null, n05Var.getContext());
                                    hdVar.q(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(checkcansendgift, new mu0((Object) n05Var, (Object) hdVar, (Object) va7Var, (Object) shcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || bgc.h(i8).p()) {
                                    va7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    aq8 aq8Var = new aq8(S2, i8, null, null, starGift, n05Var.H0);
                                    ne0 ne0Var2 = new ne0(n05Var.getContext());
                                    tl tlVar = new tl(gl.M(160.0f), 4, ne0Var2, false);
                                    ne0Var2.setImageDrawable(tlVar);
                                    ne0Var2.addOnAttachStateChangeListener(new tp1(tlVar, (byte) 1));
                                    tlVar.i(starGift.getDocument(), false);
                                    aq8Var.s2 = ne0Var2;
                                    aq8Var.show();
                                    tlVar.f();
                                    return;
                                }
                                return;
                            }
                            ysb ysbVar = n05Var.H0;
                            if (context2 != null) {
                                yx0 h = mm9.h(1, ysbVar, context2, false);
                                LinearLayout i10 = mm9.i(context2, 1);
                                i10.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
                                i10.setClipChildren(false);
                                i10.setClipToPadding(false);
                                ne0 ne0Var3 = new ne0(context2);
                                l4b.e1(ne0Var3.getImageReceiver(), starGift, nr7.p2);
                                i10.addView(ne0Var3, uxe.t(nr7.p2, nr7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                of4.x(textView3, ctb.j5, ysbVar, 1, 20.0f);
                                mm9.p(textView3, 17, null, 2131749907);
                                TextView m = yo8.m(i10, textView3, uxe.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(gl.o());
                                m.setGravity(17);
                                yo8.x(m, ctb.q7, ysbVar, null, 2131749908);
                                i10.addView(m, uxe.t(-1, -2, 17, 20, 0, 20, 4));
                                kob kobVar = new kob(context2, ysbVar);
                                if (starGift.first_sale_date != 0) {
                                    kobVar.h(starGift.first_sale_date, ve6.M0(2131749910, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    kobVar.h(starGift.last_sale_date, ve6.M0(2131749909, null));
                                }
                                kobVar.g(ve6.M0(2131749906, null), l4b.a1(false, "⭐️ ".concat(ve6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    l4b.B0(kobVar, i8, starGift, ysbVar);
                                }
                                i10.addView(kobVar, uxe.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                o51 o51Var = new o51(ysbVar, context2, true);
                                o51Var.i(ve6.M0(2131747550, null), false, true);
                                i10.addView(o51Var, uxe.o(-1, 48));
                                h.N = i10;
                                yx0[] yx0VarArr = {h};
                                yx0VarArr[0].R0 = false;
                                o51Var.setOnClickListener(new g5(yx0VarArr, (byte) 6));
                                yx0VarArr[0].G();
                                e S3 = LaunchActivity.S();
                                if (!gl.P1() && !gl.t1(S3)) {
                                    yx0VarArr[0].U(S3);
                                }
                                yx0VarArr[0].show();
                            }
                        }
                    }
                });
                W0();
                this.P1.O(false);
                R0();
                if (ak0.a(i).c(j)) {
                    V0(true);
                }
                nr7.f(i).b(this, nr7.m5);
                nr7.f(i).b(this, nr7.G3);
                nr7.f(i).b(this, nr7.E0);
                nr7.f(i).b(this, nr7.J3);
                nr7.f(i).b(this, i6);
                this.k1.setTitle(E0());
                nr7.i(this.k1.getTitleTextView());
                gl.C2(this.k1);
                this.r1 = false;
                k15 k15Var = this.V0;
                pg0 pg0Var = new pg0(k15Var, new rz4(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.s2 = view;
                frameLayout3.addView(view, uxe.e(-1, 0, 48));
                View view2 = this.s2;
                int i7 = this.s0;
                gl.w3(view2, i7, 0, i7, 0);
                View view3 = this.s2;
                view3.setBackground(pg0Var.b(view3));
                this.t2 = new View(context);
                wnc wncVar = new wnc(-2, this.H0, context, true);
                this.v2 = wncVar;
                wncVar.r = 12;
                int i8 = ctb.z6;
                wncVar.h(i8, ctb.G6, i8, ctb.i6, ctb.d6);
                wnc wncVar2 = this.v2;
                wl0 wl0Var = pg0Var.c;
                ul0 c = wl0Var.c(wncVar2, null, false);
                c.q(hzd.l(this.H0));
                c.s(gl.M(20.0f));
                wncVar2.setBlurredBackground(c);
                this.v2.setDelegate(new mi4((Object) this, (byte) 4));
                rt rtVar = new rt(this, context, new TextPaint(1), (byte) 16);
                this.u2 = rtVar;
                rtVar.addView(this.v2, uxe.e(-2, 40, 51));
                this.u2.setVisibility(8);
                frameLayout3.addView(this.u2, uxe.e(-1, 40, 48));
                rt rtVar2 = this.u2;
                int i9 = this.s0;
                gl.w3(rtVar2, i9, 0, i9, 0);
                kqa kqaVar = new kqa(context, this.H0);
                this.q2 = kqaVar;
                kqaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.q2.setTitle(E0());
                this.q2.setTitlesAlpha(0.0f);
                this.q2.setActionBarMenuOnItemClick(new ro2(this, (byte) 20));
                pg0Var.j(frameLayout3, this.j1, this.q2, this.H0);
                kqa kqaVar2 = this.q2;
                int i10 = this.s0;
                gl.w3(kqaVar2, i10, 0, i10, 0);
                this.q2.setBackground(null);
                lh9 lh9Var = new lh9(i, this.H0, context);
                ul0 c2 = wl0Var.c(lh9Var, null, false);
                c2.q(hzd.l(this.H0));
                c2.s(gl.M(23.0f));
                c2.r(gl.M(6.0f));
                lh9Var.setBackground(c2);
                f4f.a(lh9Var);
                lh9Var.setOnClickListener(new az4(this, frameLayout3, lh9Var, (byte) 1));
                lh9Var.setOnWidthChanged(new sz4(this, (byte) 0));
                this.q2.addView(lh9Var, uxe.e(-2, 58, 5));
                k15Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, uxe.t(-2, -2, 1, 0, 9, 0, 4));
            nr7.i(n21Var);
            n21Var.setText(zw3.m(gl.T2(ve6.a0(null, null, 2131749902, str)), n21Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = 3;
        b = 9;
        x84 x84Var2 = new x84(i2, false);
        this.Y1 = x84Var2;
        x84Var2.O = new nr1(this, (byte) 7);
        this.j1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(x84Var2);
        this.j1.setSelectorType(b);
        this.j1.setSelectorDrawableColor(0);
        zz4 zz4Var2 = new zz4();
        this.Z1 = zz4Var2;
        zz4Var2.C = false;
        zz4Var2.m = false;
        zz4Var2.n(350L);
        zz4Var2.o(q53Var3);
        zz4Var2.D = (byte) 40;
        this.j1.setItemAnimator(zz4Var2);
        this.j1.setOnItemClickListener(new hb9() { // from class: xz4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // hb9
            public final void c(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                n05 n05Var = n05.this;
                px0 px0Var = n05Var.c;
                byte b2 = 1;
                fdc G = n05Var.P1.G(i72 - 1);
                if (G == null || !G.I(g05.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z2 = obj instanceof ez4;
                Context context2 = context;
                int i82 = i;
                shc shcVar2 = shcVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z2) {
                    new a05(n05Var, context2, i82, (ez4) obj, n05Var.S1, new tz4(n05Var, shcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    z1b z1bVar = n05Var.d2;
                    long j2 = j;
                    if (z1bVar != null && n05Var.h2 == n05Var.f2) {
                        ArrayList arrayList = z1bVar.l;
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
                        if (savedStarGift == null || px7.n(savedStarGift.gift)) {
                            return;
                        }
                        b05 b05Var = new b05(n05Var, n05Var.getContext(), i82, bgc.h(i82).e(), n05Var.H0);
                        b05Var.i2(savedStarGift, null);
                        b05Var.X1(j2, new u9c((Object) n05Var, (Object) b05Var, j2, (Object) shcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            lg0 lg0Var = new lg0();
                            lg0Var.a = true;
                            lg0Var.e = true;
                            c05 c05Var = new c05(j2, starGift.title, starGift.id, n05Var.H0, px0Var.getViewTreeObserver(), new uz4());
                            c05Var.f = new gy1((Object) n05Var, (Object) shcVar2, (byte) 23);
                            S.showAsSheet(c05Var, lg0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        qz.U0(context2, n05Var.H0, i82, j2, starGift.id, new tz4(n05Var, shcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new p31(px0Var, n05Var.H0).R(starGift.getDocument(), gl.T2(ve6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        va7 va7Var = new va7((Object) n05Var, (Object) context2, i82, (Object) starGift, (Object) shcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            hd hdVar = new hd(3, null, n05Var.getContext());
                            hdVar.q(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(checkcansendgift, new mu0((Object) n05Var, (Object) hdVar, (Object) va7Var, (Object) shcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || bgc.h(i82).p()) {
                            va7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            aq8 aq8Var = new aq8(S2, i82, null, null, starGift, n05Var.H0);
                            ne0 ne0Var2 = new ne0(n05Var.getContext());
                            tl tlVar = new tl(gl.M(160.0f), 4, ne0Var2, false);
                            ne0Var2.setImageDrawable(tlVar);
                            ne0Var2.addOnAttachStateChangeListener(new tp1(tlVar, (byte) 1));
                            tlVar.i(starGift.getDocument(), false);
                            aq8Var.s2 = ne0Var2;
                            aq8Var.show();
                            tlVar.f();
                            return;
                        }
                        return;
                    }
                    ysb ysbVar = n05Var.H0;
                    if (context2 != null) {
                        yx0 h = mm9.h(1, ysbVar, context2, false);
                        LinearLayout i102 = mm9.i(context2, 1);
                        i102.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
                        i102.setClipChildren(false);
                        i102.setClipToPadding(false);
                        ne0 ne0Var3 = new ne0(context2);
                        l4b.e1(ne0Var3.getImageReceiver(), starGift, nr7.p2);
                        i102.addView(ne0Var3, uxe.t(nr7.p2, nr7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        of4.x(textView3, ctb.j5, ysbVar, 1, 20.0f);
                        mm9.p(textView3, 17, null, 2131749907);
                        TextView m = yo8.m(i102, textView3, uxe.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(gl.o());
                        m.setGravity(17);
                        yo8.x(m, ctb.q7, ysbVar, null, 2131749908);
                        i102.addView(m, uxe.t(-1, -2, 17, 20, 0, 20, 4));
                        kob kobVar = new kob(context2, ysbVar);
                        if (starGift.first_sale_date != 0) {
                            kobVar.h(starGift.first_sale_date, ve6.M0(2131749910, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            kobVar.h(starGift.last_sale_date, ve6.M0(2131749909, null));
                        }
                        kobVar.g(ve6.M0(2131749906, null), l4b.a1(false, "⭐️ ".concat(ve6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            l4b.B0(kobVar, i82, starGift, ysbVar);
                        }
                        i102.addView(kobVar, uxe.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        o51 o51Var = new o51(ysbVar, context2, true);
                        o51Var.i(ve6.M0(2131747550, null), false, true);
                        i102.addView(o51Var, uxe.o(-1, 48));
                        h.N = i102;
                        yx0[] yx0VarArr = {h};
                        yx0VarArr[0].R0 = false;
                        o51Var.setOnClickListener(new g5(yx0VarArr, (byte) 6));
                        yx0VarArr[0].G();
                        e S3 = LaunchActivity.S();
                        if (!gl.P1() && !gl.t1(S3)) {
                            yx0VarArr[0].U(S3);
                        }
                        yx0VarArr[0].show();
                    }
                }
            }
        });
        W0();
        this.P1.O(false);
        R0();
        if (ak0.a(i).c(j)) {
        }
        nr7.f(i).b(this, nr7.m5);
        nr7.f(i).b(this, nr7.G3);
        nr7.f(i).b(this, nr7.E0);
        nr7.f(i).b(this, nr7.J3);
        nr7.f(i).b(this, i6);
        this.k1.setTitle(E0());
        nr7.i(this.k1.getTitleTextView());
        gl.C2(this.k1);
        this.r1 = false;
        k15 k15Var2 = this.V0;
        pg0 pg0Var2 = new pg0(k15Var2, new rz4(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.s2 = view4;
        frameLayout32.addView(view4, uxe.e(-1, 0, 48));
        View view22 = this.s2;
        int i72 = this.s0;
        gl.w3(view22, i72, 0, i72, 0);
        View view32 = this.s2;
        view32.setBackground(pg0Var2.b(view32));
        this.t2 = new View(context);
        wnc wncVar3 = new wnc(-2, this.H0, context, true);
        this.v2 = wncVar3;
        wncVar3.r = 12;
        int i82 = ctb.z6;
        wncVar3.h(i82, ctb.G6, i82, ctb.i6, ctb.d6);
        wnc wncVar22 = this.v2;
        wl0 wl0Var2 = pg0Var2.c;
        ul0 c3 = wl0Var2.c(wncVar22, null, false);
        c3.q(hzd.l(this.H0));
        c3.s(gl.M(20.0f));
        wncVar22.setBlurredBackground(c3);
        this.v2.setDelegate(new mi4((Object) this, (byte) 4));
        rt rtVar3 = new rt(this, context, new TextPaint(1), (byte) 16);
        this.u2 = rtVar3;
        rtVar3.addView(this.v2, uxe.e(-2, 40, 51));
        this.u2.setVisibility(8);
        frameLayout32.addView(this.u2, uxe.e(-1, 40, 48));
        rt rtVar22 = this.u2;
        int i92 = this.s0;
        gl.w3(rtVar22, i92, 0, i92, 0);
        kqa kqaVar3 = new kqa(context, this.H0);
        this.q2 = kqaVar3;
        kqaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.q2.setTitle(E0());
        this.q2.setTitlesAlpha(0.0f);
        this.q2.setActionBarMenuOnItemClick(new ro2(this, (byte) 20));
        pg0Var2.j(frameLayout32, this.j1, this.q2, this.H0);
        kqa kqaVar22 = this.q2;
        int i102 = this.s0;
        gl.w3(kqaVar22, i102, 0, i102, 0);
        this.q2.setBackground(null);
        lh9 lh9Var2 = new lh9(i, this.H0, context);
        ul0 c22 = wl0Var2.c(lh9Var2, null, false);
        c22.q(hzd.l(this.H0));
        c22.s(gl.M(23.0f));
        c22.r(gl.M(6.0f));
        lh9Var2.setBackground(c22);
        f4f.a(lh9Var2);
        lh9Var2.setOnClickListener(new az4(this, frameLayout32, lh9Var2, (byte) 1));
        lh9Var2.setOnWidthChanged(new sz4(this, (byte) 0));
        this.q2.addView(lh9Var2, uxe.e(-2, 58, 5));
        k15Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.O1, 0, true, new fw4((Object) this, (byte) 3), this.H0);
        this.P1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return this.T1 ? ve6.M0(2131749877, null) : zw3.m(ve6.a0(null, null, 2131749786, this.U1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // zy0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        kqa kqaVar = this.q2;
        if (kqaVar == null) {
            return;
        }
        int i2 = gl.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        kqaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / gl.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.p2 ? this.n2 : this.o2;
        float f4 = Float.NaN;
        tb9 tb9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != tb9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == tb9Var) {
                f = tb9Var.getY() + height;
                this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = gl.M(6.0f) + currentActionBarHeight + i2;
                z = this.x2;
                rt rtVar = this.u2;
                if (z) {
                    rtVar.setVisibility(8);
                } else {
                    View view3 = this.t2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == tb9Var) {
                        tb9Var.getClass();
                        this.y2 = RecyclerView.S(view4);
                        f4 = tb9Var.getY() + view4.getY() + gl.M(6.0f);
                    }
                    float h = pg0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = tb9Var.getChildCount() > 0 ? tb9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.y2 < 0 || RecyclerView.S(childAt) <= this.y2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    rtVar.setTranslationY(max2);
                    rtVar.setVisibility(0);
                    M = Math.max(M, Math.round(((gl.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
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
        M = gl.M(6.0f) + currentActionBarHeight + i2;
        z = this.x2;
        rt rtVar2 = this.u2;
        if (z) {
        }
        view = this.s2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // zy0
    public final void R0() {
        super.R0();
        kqa kqaVar = this.q2;
        if (kqaVar != null) {
            kqaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, oec oecVar) {
        boolean z;
        boolean z2;
        long j;
        z1b z1bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        wnc wncVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        z1b z1bVar2;
        z1b z1bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.x2 = false;
        this.p2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(fdc.k(this.V1));
            this.p2 = true;
            arrayList.add(fdc.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                fdc q = fdc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                fdc q2 = fdc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                fdc q3 = fdc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = g05.b;
                    fdc L = fdc.L(g05.class);
                    L.v = 1;
                    L.H = (ez4) obj;
                    arrayList.add(L);
                }
            }
            z = true;
        }
        i2b v = i2b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new mm1(this, b)).collect(Collectors.toCollection(new nm1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new dh(b2)).collect(Collectors.toCollection(new nm1((byte) 0)));
        }
        if (this.S1 != bgc.h(this.O1).e() && (z1bVar3 = this.d2) != null) {
            ArrayList arrayList5 = z1bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !px7.n(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (fg7.s1(this.O1).l4.G2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (z1bVar2 = this.d2) == null || z1bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(fdc.E(gl.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(fdc.E(gl.M(16.0f)));
        } else {
            arrayList.add(fdc.k(this.V1));
        }
        arrayList.add(fdc.k(this.X1));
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
            arrayList6.add(ve6.M0(2131749888, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(ve6.M0(2131749884, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(ve6.M0(2131749887, null));
        if (this.j2 && !this.k2) {
            this.k2 = true;
            this.h2 = this.g2;
        }
        arrayList.add(fdc.n(this.t2, 52));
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
                    wncVar = this.v2;
                    if (i5 >= size3) {
                        break;
                    }
                    wncVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                wncVar.y.f();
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
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(q53Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !px7.n(starGift3)) {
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
                    fdc i11 = g05.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(g05.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (z1bVar = this.d2) != null && !z1bVar.j) {
            z1bVar.a();
            fdc q4 = fdc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            fdc q5 = fdc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            fdc q6 = fdc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            fdc q7 = fdc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            fdc q8 = fdc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            fdc q9 = fdc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(fdc.E(gl.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            tb9 tb9Var = this.j1;
            if (i >= tb9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? tb9Var.getHeight() : f;
            }
            View childAt = tb9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return tb9Var.getY() + childAt.getY();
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
                    ez4 ez4Var = new ez4(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(ez4Var);
                    if (r11.b()) {
                        if (ez4Var.f() > j) {
                            j = ez4Var.f();
                        }
                    } else if (ez4Var.h() != null && ni0.h().j()) {
                        j5 j5Var = new j5();
                        j5Var.b = "inapp";
                        j5Var.a = ez4Var.h();
                        arrayList2.add(j5Var.a());
                    }
                }
            }
            if (r11.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ez4) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                ni0.h().o(arrayList2, new rz4(this));
            }
        }
        if (arrayList.isEmpty()) {
            zn0.l(this.O1, null, new sz4(this, b));
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oec oecVar;
        if (i == nr7.m5) {
            W0();
            return;
        }
        if (i == nr7.G3) {
            oec oecVar2 = this.P1;
            if (oecVar2 != null) {
                oecVar2.O(true);
                return;
            }
            return;
        }
        if (i != nr7.E0) {
            if (i != nr7.J3) {
                if (i == nr7.H3 && objArr[1] == this.d2 && (oecVar = this.P1) != null) {
                    oecVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new p31(this.c, this.H0).s(starGift.sticker, ve6.M0(2131749905, null), gl.T2(ve6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            oec oecVar3 = this.P1;
            if (oecVar3 != null) {
                oecVar3.O(true);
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
            TLRPC.UserFull Y1 = fg7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == bgc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    m00.v(ve6.a0(null, null, 2131743389, bh3.s(j)), p31.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            oec oecVar4 = this.P1;
            if (oecVar4 != null) {
                oecVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            oec oecVar5 = this.P1;
            if (oecVar5 != null) {
                oecVar5.O(true);
            }
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        nr7.f(i).n(this, nr7.m5);
        nr7.f(i).n(this, nr7.G3);
        nr7.f(i).n(this, nr7.E0);
        nr7.f(i).n(this, nr7.J3);
        nr7.f(i).n(this, nr7.H3);
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (fg7.s1(i).x2()) {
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
            m00.v(ve6.a0(null, null, 2131743389, bh3.s(this.S1)), p31.b0(S), R.raw.error, 36);
        }
    }

    public n05(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
