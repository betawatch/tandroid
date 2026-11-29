// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class op2 extends e implements v94 {
    public final fn0 a;
    public long b;
    public FrameLayout c;
    public scc d;
    public i02 e;
    public LinearLayout f;
    public c61 h;
    public c61 n;
    public v5b r;
    public TLRPC.ChatFull s;
    public lq2 w;
    public int x;

    public op2(Bundle bundle) {
        super(bundle);
        this.a = new fn0(0, this, r53.h, 320L, false);
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, hm.L(60.0f) + i);
        this.f.setPadding(hm.L(7.0f), 0, hm.L(7.0f), hm.L(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(hm.L(72.0f) + i);
    }

    public final void a0(ebc ebcVar) {
        Object obj = ebcVar.H;
        if (obj instanceof jp2) {
            jp2 jp2Var = (jp2) obj;
            long j = jp2Var.a;
            TLRPC.Chat N0 = ye7.t1(this.currentAccount).N0(Long.valueOf(-j));
            TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(j));
            if (Y1 != null) {
                presentFragment(zv1.ha(Y1.id));
            } else if (de2.t0(N0) || de2.j0(N0)) {
                presentFragment(zv1.ha(-N0.id));
            } else {
                new ep2(getParentActivity(), N0, new hb2(this, jp2Var, (byte) 22)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        lq2 lq2Var = new lq2(getParentActivity(), this.resourceProvider, d41.b0(this), this.currentAccount, this.b);
        this.w = lq2Var;
        lq2Var.h = new tp9(this, (byte) 22);
        lq2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 3));
        this.actionBar.setTitle(nd6.M0(2131751828, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = brb.a7;
        asb.h(i, null, frameLayout);
        scc sccVar = new scc(this, new q92(this, (byte) 9), new mp2(this), new d32(this, (byte) 28));
        this.d = sccVar;
        sccVar.setClipToPadding(false);
        scc sccVar2 = this.d;
        sccVar2.g3.r = false;
        sccVar2.t1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, dve.c(-1.0f, -1));
        i02 i02Var = new i02(context);
        this.e = i02Var;
        i02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(hm.L(72.0f));
        this.e.setFadeHeightBottom(hm.L(24.0f));
        this.c.addView(this.e, dve.g());
        this.c.addView(this.actionBar, dve.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(hm.L(7.0f), 0, hm.L(7.0f), hm.L(12.0f));
        c61 c61Var = new c61(this.resourceProvider, context, true);
        this.n = c61Var;
        c61Var.e();
        c61 c61Var2 = this.n;
        int f = co2.f(0.125f, getThemedColor(brb.d6), getThemedColor(brb.G6));
        this.x = f;
        c61Var2.setColor(f);
        this.n.setText(nd6.M0(2131751833, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: np2
            public final /* synthetic */ op2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                op2 op2Var = this.b;
                switch (b2) {
                    case 0:
                        op2Var.w.f(false, true);
                        break;
                    default:
                        op2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, dve.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        c61 c61Var3 = new c61(this.resourceProvider, context, true);
        this.h = c61Var3;
        c61Var3.setText(nd6.M0(2131751835, null));
        this.h.f();
        c61 c61Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        c61Var4.setOnClickListener(new View.OnClickListener(this) { // from class: np2
            public final /* synthetic */ op2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                op2 op2Var = this.b;
                switch (b22) {
                    case 0:
                        op2Var.w.f(false, true);
                        break;
                    default:
                        op2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, dve.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, dve.e(-1, -2, 80));
        v5b v5bVar = new v5b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = v5bVar;
        v5bVar.d.setText(nd6.M0(2131747924, null));
        this.r.e.setText(nd6.M0(2131747923, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, dve.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        mp2 mp2Var = new mp2(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(frameLayout2, mp2Var);
        setBulletinDelegate(new oz((byte) 5));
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
        getMessagesController().N0(Long.valueOf(this.b));
        this.s = getMessagesController().O0(this.b);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq2 lq2Var = this.w;
        jq2 jq2Var = lq2Var.i;
        if (jq2Var != null) {
            jq2Var.run();
        }
        lq2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = co2.f(0.125f, getThemedColor(brb.d6), getThemedColor(brb.G6));
            c61 c61Var = this.n;
            if (c61Var == null || f == this.x) {
                return;
            }
            this.x = f;
            c61Var.setColor(f);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
