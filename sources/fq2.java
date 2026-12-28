// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fq2 extends e implements kc4 {
    public final fo0 a;
    public long b;
    public FrameLayout c;
    public t4f d;
    public n02 e;
    public LinearLayout f;
    public v61 h;
    public v61 n;
    public zab r;
    public vub s;
    public br2 w;
    public int x;

    public fq2(Bundle bundle) {
        super(bundle);
        this.a = new fo0(0, this, h63.h, 320L, false);
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
        br2 br2Var = new br2(getParentActivity(), this.resourceProvider, u41.b0(this), this.currentAccount, this.b);
        this.w = br2Var;
        br2Var.h = new yu9(this, (byte) 24);
        br2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 3));
        this.actionBar.setTitle(ki6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = aje.U6;
        cke.h(i, null, frameLayout);
        t4f t4fVar = new t4f(this, new fa2(this, (byte) 9), new cq2(this), new jp2(this, (byte) 1));
        this.d = t4fVar;
        t4fVar.setClipToPadding(false);
        t4f t4fVar2 = this.d;
        t4fVar2.j3.r = false;
        t4fVar2.z1();
        this.d.l(new eq2(this, b));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, nqh.c(-1.0f, -1));
        n02 n02Var = new n02(context);
        this.e = n02Var;
        n02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(nm.M(72.0f));
        this.e.setFadeHeightBottom(nm.M(24.0f));
        this.c.addView(this.e, nqh.g());
        this.c.addView(this.actionBar, nqh.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(nm.M(7.0f), 0, nm.M(7.0f), nm.M(12.0f));
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.n = v61Var;
        v61Var.e();
        v61 v61Var2 = this.n;
        int f = ro2.f(0.125f, getThemedColor(aje.X5), getThemedColor(aje.A6));
        this.x = f;
        v61Var2.setColor(f);
        this.n.setText(ki6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: dq2
            public final /* synthetic */ fq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                fq2 fq2Var = this.b;
                switch (b2) {
                    case 0:
                        fq2Var.w.f(false, true);
                        break;
                    default:
                        fq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, nqh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        v61 v61Var3 = new v61(this.resourceProvider, context, true);
        this.h = v61Var3;
        v61Var3.setText(ki6.M0(2131751825, null));
        this.h.f();
        v61 v61Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        v61Var4.setOnClickListener(new View.OnClickListener(this) { // from class: dq2
            public final /* synthetic */ fq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                fq2 fq2Var = this.b;
                switch (b22) {
                    case 0:
                        fq2Var.w.f(false, true);
                        break;
                    default:
                        fq2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, nqh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, nqh.e(-1, -2, 80));
        zab zabVar = new zab(getParentActivity(), null, 16, this.resourceProvider);
        this.r = zabVar;
        zabVar.d.setText(ki6.M0(2131747794, null));
        this.r.e.setText(ki6.M0(2131747793, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, nqh.e(-2, -2, 17));
        vub vubVar = this.s;
        if (vubVar != null && vubVar.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        h0(0);
        FrameLayout frameLayout2 = this.c;
        cq2 cq2Var = new cq2(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(frameLayout2, cq2Var);
        setBulletinDelegate(new o00((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void h0(int i) {
        this.d.setPadding(0, 0, 0, nm.M(60.0f) + i);
        this.f.setPadding(nm.M(7.0f), 0, nm.M(7.0f), nm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(nm.M(72.0f) + i);
    }

    public final void i0(d3f d3fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof zp2) {
            zp2 zp2Var = (zp2) obj;
            long j = zp2Var.a;
            tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(-j));
            qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(j));
            if (b2 != null) {
                presentFragment(yv1.ra(b2.id));
            } else if (pe2.t0(O0) || pe2.j0(O0)) {
                presentFragment(yv1.ra(-O0.id));
            } else {
                new up2(getParentActivity(), O0, new zb2(this, zp2Var, (byte) 21)).show();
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
        br2 br2Var = this.w;
        zq2 zq2Var = br2Var.i;
        if (zq2Var != null) {
            zq2Var.run();
        }
        br2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = ro2.f(0.125f, getThemedColor(aje.X5), getThemedColor(aje.A6));
            v61 v61Var = this.n;
            if (v61Var == null || f == this.x) {
                return;
            }
            this.x = f;
            v61Var.setColor(f);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
