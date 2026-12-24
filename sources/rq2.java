// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class rq2 extends e implements nb4 {
    public final mn0 a;
    public long b;
    public FrameLayout c;
    public pmc d;
    public j02 e;
    public LinearLayout f;
    public l61 h;
    public l61 n;
    public teb r;
    public TLRPC.ChatFull s;
    public or2 w;
    public int x;

    public rq2(Bundle bundle) {
        super(bundle);
        this.a = new mn0(0, this, a73.h, 320L, false);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, bm.M(60.0f) + i);
        this.f.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(bm.M(72.0f) + i);
    }

    public final void a0(ykc ykcVar) {
        Object obj = ykcVar.H;
        if (obj instanceof mq2) {
            mq2 mq2Var = (mq2) obj;
            long j = mq2Var.a;
            TLRPC.Chat M0 = pk7.u1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(j));
            if (Z1 != null) {
                presentFragment(zv1.fa(Z1.id));
            } else if (bf2.t0(M0) || bf2.j0(M0)) {
                presentFragment(zv1.fa(-M0.id));
            } else {
                new hq2(getParentActivity(), M0, new jc2(this, mq2Var, (byte) 19)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        or2 or2Var = new or2(getParentActivity(), this.resourceProvider, j41.b0(this), this.currentAccount, this.b);
        this.w = or2Var;
        or2Var.h = new vx9(this, (byte) 25);
        or2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 3));
        this.actionBar.setTitle(wi6.M0(2131751851, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = p0c.U6;
        r1c.h(i, null, frameLayout);
        pmc pmcVar = new pmc(this, new ka2(this, (byte) 9), new pq2(this), new i32(this, (byte) 28));
        this.d = pmcVar;
        pmcVar.setClipToPadding(false);
        pmc pmcVar2 = this.d;
        pmcVar2.g3.r = false;
        pmcVar2.z1();
        this.d.l(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, o6f.c(-1.0f, -1));
        j02 j02Var = new j02(context);
        this.e = j02Var;
        j02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(bm.M(72.0f));
        this.e.setFadeHeightBottom(bm.M(24.0f));
        this.c.addView(this.e, o6f.g());
        this.c.addView(this.actionBar, o6f.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.n = l61Var;
        l61Var.e();
        l61 l61Var2 = this.n;
        int f = fp2.f(0.125f, getThemedColor(p0c.X5), getThemedColor(p0c.A6));
        this.x = f;
        l61Var2.setColor(f);
        this.n.setText(wi6.M0(2131751856, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: qq2
            public final /* synthetic */ rq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                rq2 rq2Var = this.b;
                switch (b2) {
                    case 0:
                        rq2Var.w.f(false, true);
                        break;
                    default:
                        rq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, o6f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        l61 l61Var3 = new l61(this.resourceProvider, context, true);
        this.h = l61Var3;
        l61Var3.setText(wi6.M0(2131751858, null));
        this.h.f();
        l61 l61Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        l61Var4.setOnClickListener(new View.OnClickListener(this) { // from class: qq2
            public final /* synthetic */ rq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                rq2 rq2Var = this.b;
                switch (b22) {
                    case 0:
                        rq2Var.w.f(false, true);
                        break;
                    default:
                        rq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, o6f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, o6f.e(-1, -2, 80));
        teb tebVar = new teb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = tebVar;
        tebVar.d.setText(wi6.M0(2131747822, null));
        this.r.e.setText(wi6.M0(2131747821, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, o6f.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        pq2 pq2Var = new pq2(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(frameLayout2, pq2Var);
        setBulletinDelegate(new a00((byte) 5));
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
        or2 or2Var = this.w;
        mr2 mr2Var = or2Var.i;
        if (mr2Var != null) {
            mr2Var.run();
        }
        or2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = fp2.f(0.125f, getThemedColor(p0c.X5), getThemedColor(p0c.A6));
            l61 l61Var = this.n;
            if (l61Var == null || f == this.x) {
                return;
            }
            this.x = f;
            l61Var.setColor(f);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
