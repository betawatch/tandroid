// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class so2 extends e implements d94 {
    public final fm0 a;
    public long b;
    public FrameLayout c;
    public odc d;
    public mz1 e;
    public LinearLayout f;
    public d51 h;
    public d51 n;
    public u6b r;
    public TLRPC.ChatFull s;
    public pp2 w;
    public int x;

    public so2(Bundle bundle) {
        super(bundle);
        this.a = new fm0(0, this, v43.h, 320L, false);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    public final void Y(int i) {
        this.d.setPadding(0, 0, 0, hl.M(60.0f) + i);
        this.f.setPadding(hl.M(7.0f), 0, hl.M(7.0f), hl.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(hl.M(72.0f) + i);
    }

    public final void Z(acc accVar) {
        Object obj = accVar.H;
        if (obj instanceof no2) {
            no2 no2Var = (no2) obj;
            long j = no2Var.a;
            TLRPC.Chat M0 = ef7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(cv1.fa(X1.id));
            } else if (gd2.t0(M0) || gd2.j0(M0)) {
                presentFragment(cv1.fa(-M0.id));
            } else {
                new io2(getParentActivity(), M0, new ma2(this, no2Var, (byte) 21)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        pp2 pp2Var = new pp2(getParentActivity(), this.resourceProvider, e31.b0(this), this.currentAccount, this.b);
        this.w = pp2Var;
        pp2Var.h = new rq9(this, (byte) 22);
        pp2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 3));
        this.actionBar.setTitle(xd6.M0(2131751852, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = xrb.a7;
        vsb.h(i, null, frameLayout);
        odc odcVar = new odc(this, new u82(this, (byte) 9), new qo2(this), new h22(this, (byte) 28));
        this.d = odcVar;
        odcVar.setClipToPadding(false);
        odc odcVar2 = this.d;
        odcVar2.g3.r = false;
        odcVar2.u1();
        this.d.j(new y(this, (byte) 28));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, rwe.c(-1.0f, -1));
        mz1 mz1Var = new mz1(context);
        this.e = mz1Var;
        mz1Var.setupColorKey(i);
        this.e.setFadeZoneBottom(hl.M(72.0f));
        this.e.setFadeHeightBottom(hl.M(24.0f));
        this.c.addView(this.e, rwe.g());
        this.c.addView(this.actionBar, rwe.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(hl.M(7.0f), 0, hl.M(7.0f), hl.M(12.0f));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.n = d51Var;
        d51Var.e();
        d51 d51Var2 = this.n;
        int f = fn2.f(0.125f, getThemedColor(xrb.d6), getThemedColor(xrb.G6));
        this.x = f;
        d51Var2.setColor(f);
        this.n.setText(xd6.M0(2131751857, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: ro2
            public final /* synthetic */ so2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                so2 so2Var = this.b;
                switch (b2) {
                    case 0:
                        so2Var.w.f(false, true);
                        break;
                    default:
                        so2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, rwe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        d51 d51Var3 = new d51(this.resourceProvider, context, true);
        this.h = d51Var3;
        d51Var3.setText(xd6.M0(2131751859, null));
        this.h.f();
        d51 d51Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        d51Var4.setOnClickListener(new View.OnClickListener(this) { // from class: ro2
            public final /* synthetic */ so2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                so2 so2Var = this.b;
                switch (b22) {
                    case 0:
                        so2Var.w.f(false, true);
                        break;
                    default:
                        so2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, rwe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, rwe.e(-1, -2, 80));
        u6b u6bVar = new u6b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = u6bVar;
        u6bVar.d.setText(xd6.M0(2131747948, null));
        this.r.e.setText(xd6.M0(2131747947, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, rwe.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Y(0);
        FrameLayout frameLayout2 = this.c;
        qo2 qo2Var = new qo2(this);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(frameLayout2, qo2Var);
        setBulletinDelegate(new oy((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().M0(Long.valueOf(this.b));
        this.s = getMessagesController().N0(this.b);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pp2 pp2Var = this.w;
        np2 np2Var = pp2Var.i;
        if (np2Var != null) {
            np2Var.run();
        }
        pp2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = fn2.f(0.125f, getThemedColor(xrb.d6), getThemedColor(xrb.G6));
            d51 d51Var = this.n;
            if (d51Var == null || f == this.x) {
                return;
            }
            this.x = f;
            d51Var.setColor(f);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
