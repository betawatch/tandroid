// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hq2 extends e implements za4 {
    public final on0 a;
    public long b;
    public FrameLayout c;
    public whc d;
    public q02 e;
    public LinearLayout f;
    public l61 h;
    public l61 n;
    public gbb r;
    public TLRPC.ChatFull s;
    public er2 w;
    public int x;

    public hq2(Bundle bundle) {
        super(bundle);
        this.a = new on0(0, this, r63.h, 320L, false);
    }

    public final void a0(int i) {
        this.d.setPadding(0, 0, 0, am.M(60.0f) + i);
        this.f.setPadding(am.M(7.0f), 0, am.M(7.0f), am.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(am.M(72.0f) + i);
    }

    public final void b0(ggc ggcVar) {
        Object obj = ggcVar.H;
        if (obj instanceof cq2) {
            cq2 cq2Var = (cq2) obj;
            long j = cq2Var.a;
            TLRPC.Chat M0 = li7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(hw1.ha(X1.id));
            } else if (ve2.t0(M0) || ve2.j0(M0)) {
                presentFragment(hw1.ha(-M0.id));
            } else {
                new xp2(getParentActivity(), M0, new bc2(this, cq2Var, (byte) 21)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        er2 er2Var = new er2(getParentActivity(), this.resourceProvider, m41.b0(this), this.currentAccount, this.b);
        this.w = er2Var;
        er2Var.h = new no6(this);
        er2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 3));
        this.actionBar.setTitle(jh6.M0(2131751854, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = jwb.a7;
        hxb.h(i, null, frameLayout);
        whc whcVar = new whc(this, new ia2(this, (byte) 9), new fq2(this), new p32(this, (byte) 28));
        this.d = whcVar;
        whcVar.setClipToPadding(false);
        whc whcVar2 = this.d;
        whcVar2.h3.r = false;
        whcVar2.y1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, b1f.c(-1.0f, -1));
        q02 q02Var = new q02(context);
        this.e = q02Var;
        q02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(am.M(72.0f));
        this.e.setFadeHeightBottom(am.M(24.0f));
        this.c.addView(this.e, b1f.g());
        this.c.addView(this.actionBar, b1f.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(am.M(7.0f), 0, am.M(7.0f), am.M(12.0f));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.n = l61Var;
        l61Var.e();
        l61 l61Var2 = this.n;
        int f = vo2.f(0.125f, getThemedColor(jwb.d6), getThemedColor(jwb.G6));
        this.x = f;
        l61Var2.setColor(f);
        this.n.setText(jh6.M0(2131751859, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: gq2
            public final /* synthetic */ hq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                hq2 hq2Var = this.b;
                switch (b2) {
                    case 0:
                        hq2Var.w.f(false, true);
                        break;
                    default:
                        hq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, b1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        l61 l61Var3 = new l61(this.resourceProvider, context, true);
        this.h = l61Var3;
        l61Var3.setText(jh6.M0(2131751861, null));
        this.h.f();
        l61 l61Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        l61Var4.setOnClickListener(new View.OnClickListener(this) { // from class: gq2
            public final /* synthetic */ hq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                hq2 hq2Var = this.b;
                switch (b22) {
                    case 0:
                        hq2Var.w.f(false, true);
                        break;
                    default:
                        hq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, b1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, b1f.e(-1, -2, 80));
        gbb gbbVar = new gbb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = gbbVar;
        gbbVar.d.setText(jh6.M0(2131747887, null));
        this.r.e.setText(jh6.M0(2131747886, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, b1f.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        a0(0);
        FrameLayout frameLayout2 = this.c;
        fq2 fq2Var = new fq2(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(frameLayout2, fq2Var);
        setBulletinDelegate(new yz((byte) 6));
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
        er2 er2Var = this.w;
        cr2 cr2Var = er2Var.i;
        if (cr2Var != null) {
            cr2Var.run();
        }
        er2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = vo2.f(0.125f, getThemedColor(jwb.d6), getThemedColor(jwb.G6));
            l61 l61Var = this.n;
            if (l61Var == null || f == this.x) {
                return;
            }
            this.x = f;
            l61Var.setColor(f);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
