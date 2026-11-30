// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ro2 extends e implements b94 {
    public final fm0 a;
    public long b;
    public FrameLayout c;
    public hcc d;
    public mz1 e;
    public LinearLayout f;
    public d51 h;
    public d51 n;
    public o5b r;
    public TLRPC.ChatFull s;
    public op2 w;
    public int x;

    public ro2(Bundle bundle) {
        super(bundle);
        this.a = new fm0(0, this, t43.h, 320L, false);
    }

    public final void X(int i) {
        this.d.setPadding(0, 0, 0, gl.M(60.0f) + i);
        this.f.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(gl.M(72.0f) + i);
    }

    public final void Y(tac tacVar) {
        Object obj = tacVar.H;
        if (obj instanceof mo2) {
            mo2 mo2Var = (mo2) obj;
            long j = mo2Var.a;
            TLRPC.Chat M0 = ce7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(cv1.ga(X1.id));
            } else if (fd2.t0(M0) || fd2.j0(M0)) {
                presentFragment(cv1.ga(-M0.id));
            } else {
                new ho2(getParentActivity(), M0, new la2(this, mo2Var, (byte) 21)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        op2 op2Var = new op2(getParentActivity(), this.resourceProvider, e31.b0(this), this.currentAccount, this.b);
        this.w = op2Var;
        op2Var.h = new kp9(this, (byte) 21);
        op2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 3));
        this.actionBar.setTitle(sc6.M0(2131751852, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = pqb.a7;
        nrb.h(i, null, frameLayout);
        hcc hccVar = new hcc(this, new t82(this, (byte) 9), new po2(this), new h22(this, (byte) 26));
        this.d = hccVar;
        hccVar.setClipToPadding(false);
        hcc hccVar2 = this.d;
        hccVar2.g3.r = false;
        hccVar2.u1();
        this.d.j(new y(this, (byte) 28));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, que.c(-1.0f, -1));
        mz1 mz1Var = new mz1(context);
        this.e = mz1Var;
        mz1Var.setupColorKey(i);
        this.e.setFadeZoneBottom(gl.M(72.0f));
        this.e.setFadeHeightBottom(gl.M(24.0f));
        this.c.addView(this.e, que.g());
        this.c.addView(this.actionBar, que.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.n = d51Var;
        d51Var.e();
        d51 d51Var2 = this.n;
        int f = en2.f(0.125f, getThemedColor(pqb.d6), getThemedColor(pqb.G6));
        this.x = f;
        d51Var2.setColor(f);
        this.n.setText(sc6.M0(2131751857, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: qo2
            public final /* synthetic */ ro2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ro2 ro2Var = this.b;
                switch (b2) {
                    case 0:
                        ro2Var.w.f(false, true);
                        break;
                    default:
                        ro2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, que.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        d51 d51Var3 = new d51(this.resourceProvider, context, true);
        this.h = d51Var3;
        d51Var3.setText(sc6.M0(2131751859, null));
        this.h.f();
        d51 d51Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        d51Var4.setOnClickListener(new View.OnClickListener(this) { // from class: qo2
            public final /* synthetic */ ro2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ro2 ro2Var = this.b;
                switch (b22) {
                    case 0:
                        ro2Var.w.f(false, true);
                        break;
                    default:
                        ro2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, que.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, que.e(-1, -2, 80));
        o5b o5bVar = new o5b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = o5bVar;
        o5bVar.d.setText(sc6.M0(2131747948, null));
        this.r.e.setText(sc6.M0(2131747947, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, que.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        X(0);
        FrameLayout frameLayout2 = this.c;
        po2 po2Var = new po2(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(frameLayout2, po2Var);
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
        op2 op2Var = this.w;
        mp2 mp2Var = op2Var.i;
        if (mp2Var != null) {
            mp2Var.run();
        }
        op2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = en2.f(0.125f, getThemedColor(pqb.d6), getThemedColor(pqb.G6));
            d51 d51Var = this.n;
            if (d51Var == null || f == this.x) {
                return;
            }
            this.x = f;
            d51Var.setColor(f);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
