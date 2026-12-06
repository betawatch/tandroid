// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class dq2 extends e implements wa4 {
    public final in0 a;
    public long b;
    public FrameLayout c;
    public mhc d;
    public p02 e;
    public LinearLayout f;
    public g61 h;
    public g61 n;
    public pab r;
    public TLRPC.ChatFull s;
    public ar2 w;
    public int x;

    public dq2(Bundle bundle) {
        super(bundle);
        this.a = new in0(0, this, n63.h, 320L, false);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, ul.M(60.0f) + i);
        this.f.setPadding(ul.M(7.0f), 0, ul.M(7.0f), ul.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(ul.M(72.0f) + i);
    }

    public final void a0(yfc yfcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof yp2) {
            yp2 yp2Var = (yp2) obj;
            long j = yp2Var.a;
            TLRPC.Chat M0 = qh7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(gw1.ga(X1.id));
            } else if (se2.t0(M0) || se2.j0(M0)) {
                presentFragment(gw1.ga(-M0.id));
            } else {
                new tp2(getParentActivity(), M0, new cc2(this, yp2Var, (byte) 20)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        ar2 ar2Var = new ar2(getParentActivity(), this.resourceProvider, h41.b0(this), this.currentAccount, this.b);
        this.w = ar2Var;
        ar2Var.h = new v35(this, (byte) 18);
        ar2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 2));
        this.actionBar.setTitle(fg6.M0(2131751853, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = svb.a7;
        qwb.h(i, null, frameLayout);
        mhc mhcVar = new mhc(this, new ga2(this, (byte) 9), new bq2(this), new p32(this, (byte) 28));
        this.d = mhcVar;
        mhcVar.setClipToPadding(false);
        mhc mhcVar2 = this.d;
        mhcVar2.h3.r = false;
        mhcVar2.y1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, n0f.c(-1.0f, -1));
        p02 p02Var = new p02(context);
        this.e = p02Var;
        p02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(ul.M(72.0f));
        this.e.setFadeHeightBottom(ul.M(24.0f));
        this.c.addView(this.e, n0f.g());
        this.c.addView(this.actionBar, n0f.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(ul.M(7.0f), 0, ul.M(7.0f), ul.M(12.0f));
        g61 g61Var = new g61(this.resourceProvider, context, true);
        this.n = g61Var;
        g61Var.e();
        g61 g61Var2 = this.n;
        int f = qo2.f(0.125f, getThemedColor(svb.d6), getThemedColor(svb.G6));
        this.x = f;
        g61Var2.setColor(f);
        this.n.setText(fg6.M0(2131751858, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: cq2
            public final /* synthetic */ dq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                dq2 dq2Var = this.b;
                switch (b2) {
                    case 0:
                        dq2Var.w.f(false, true);
                        break;
                    default:
                        dq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, n0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        g61 g61Var3 = new g61(this.resourceProvider, context, true);
        this.h = g61Var3;
        g61Var3.setText(fg6.M0(2131751860, null));
        this.h.f();
        g61 g61Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        g61Var4.setOnClickListener(new View.OnClickListener(this) { // from class: cq2
            public final /* synthetic */ dq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                dq2 dq2Var = this.b;
                switch (b22) {
                    case 0:
                        dq2Var.w.f(false, true);
                        break;
                    default:
                        dq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, n0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, n0f.e(-1, -2, 80));
        pab pabVar = new pab(getParentActivity(), null, 16, this.resourceProvider);
        this.r = pabVar;
        pabVar.d.setText(fg6.M0(2131747904, null));
        this.r.e.setText(fg6.M0(2131747903, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, n0f.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        bq2 bq2Var = new bq2(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(frameLayout2, bq2Var);
        setBulletinDelegate(new tz((byte) 6));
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
        ar2 ar2Var = this.w;
        yq2 yq2Var = ar2Var.i;
        if (yq2Var != null) {
            yq2Var.run();
        }
        ar2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = qo2.f(0.125f, getThemedColor(svb.d6), getThemedColor(svb.G6));
            g61 g61Var = this.n;
            if (g61Var == null || f == this.x) {
                return;
            }
            this.x = f;
            g61Var.setColor(f);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
