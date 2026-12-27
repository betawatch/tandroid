// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ts2 extends e implements zf4 {
    public final bp0 a;
    public long b;
    public FrameLayout c;
    public qce d;
    public h22 e;
    public LinearLayout f;
    public y71 h;
    public y71 n;
    public ilb r;
    public TLRPC.ChatFull s;
    public pt2 w;
    public int x;

    public ts2(Bundle bundle) {
        super(bundle);
        this.a = new bp0(0, this, c93.h, 320L, false);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        pt2 pt2Var = new pt2(getParentActivity(), this.resourceProvider, w51.b0(this), this.currentAccount, this.b);
        this.w = pt2Var;
        pt2Var.h = new jb5(this);
        pt2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 3));
        this.actionBar.setTitle(oo6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = fqd.U6;
        hrd.h(i, null, frameLayout);
        qce qceVar = new qce(this, new gc2(this, (byte) 9), new qs2(this), new xr2(this, (byte) 1));
        this.d = qceVar;
        qceVar.setClipToPadding(false);
        qce qceVar2 = this.d;
        qceVar2.j3.r = false;
        qceVar2.z1();
        this.d.l(new ss2(this, b));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, hyg.c(-1.0f, -1));
        h22 h22Var = new h22(context);
        this.e = h22Var;
        h22Var.setupColorKey(i);
        this.e.setFadeZoneBottom(an.M(72.0f));
        this.e.setFadeHeightBottom(an.M(24.0f));
        this.c.addView(this.e, hyg.g());
        this.c.addView(this.actionBar, hyg.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(an.M(7.0f), 0, an.M(7.0f), an.M(12.0f));
        y71 y71Var = new y71(this.resourceProvider, context, true);
        this.n = y71Var;
        y71Var.e();
        y71 y71Var2 = this.n;
        int f = fr2.f(0.125f, getThemedColor(fqd.X5), getThemedColor(fqd.A6));
        this.x = f;
        y71Var2.setColor(f);
        this.n.setText(oo6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: rs2
            public final /* synthetic */ ts2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ts2 ts2Var = this.b;
                switch (b2) {
                    case 0:
                        ts2Var.w.f(false, true);
                        break;
                    default:
                        ts2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, hyg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        y71 y71Var3 = new y71(this.resourceProvider, context, true);
        this.h = y71Var3;
        y71Var3.setText(oo6.M0(2131751825, null));
        this.h.f();
        y71 y71Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        y71Var4.setOnClickListener(new View.OnClickListener(this) { // from class: rs2
            public final /* synthetic */ ts2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ts2 ts2Var = this.b;
                switch (b22) {
                    case 0:
                        ts2Var.w.f(false, true);
                        break;
                    default:
                        ts2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, hyg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, hyg.e(-1, -2, 80));
        ilb ilbVar = new ilb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = ilbVar;
        ilbVar.d.setText(oo6.M0(2131747794, null));
        this.r.e.setText(oo6.M0(2131747793, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, hyg.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        h0(0);
        FrameLayout frameLayout2 = this.c;
        qs2 qs2Var = new qs2(this);
        WeakHashMap weakHashMap = dme.a;
        vle.i(frameLayout2, qs2Var);
        setBulletinDelegate(new d10((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void h0(int i) {
        this.d.setPadding(0, 0, 0, an.M(60.0f) + i);
        this.f.setPadding(an.M(7.0f), 0, an.M(7.0f), an.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(an.M(72.0f) + i);
    }

    public final void i0(zae zaeVar) {
        Object obj = zaeVar.H;
        if (obj instanceof ns2) {
            ns2 ns2Var = (ns2) obj;
            long j = ns2Var.a;
            TLRPC.Chat O0 = wp7.w1(this.currentAccount).O0(Long.valueOf(-j));
            TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(j));
            if (b2 != null) {
                presentFragment(qx1.ra(b2.id));
            } else if (xg2.t0(O0) || xg2.j0(O0)) {
                presentFragment(qx1.ra(-O0.id));
            } else {
                new is2(getParentActivity(), O0, new be2(this, ns2Var, (byte) 21)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().O0(Long.valueOf(this.b));
        this.s = getMessagesController().P0(this.b);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pt2 pt2Var = this.w;
        nt2 nt2Var = pt2Var.i;
        if (nt2Var != null) {
            nt2Var.run();
        }
        pt2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = fr2.f(0.125f, getThemedColor(fqd.X5), getThemedColor(fqd.A6));
            y71 y71Var = this.n;
            if (y71Var == null || f == this.x) {
                return;
            }
            this.x = f;
            y71Var.setColor(f);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
