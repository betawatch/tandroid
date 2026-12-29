// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e3g implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public ec3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public d3g i;
    public d3g j;
    public c57 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public wjf s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final c3g u = new c3g(this, 0);
    public final c3g v = new c3g(this, 1);
    public final whe w = new whe(this, 7);

    public e3g(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        ujf i;
        ujf ujfVar;
        boolean z2 = this.q;
        if (z) {
            if (!z2) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                d(false);
            }
        } else if (z2) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            d(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = cif.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        ec3 ec3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((nve) ec3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((nve) ec3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            nve nveVar = (nve) ec3Var;
            i = cif.a(nveVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new mve(nveVar, 4));
            ujfVar = this.f.i(0, 200L);
        } else {
            nve nveVar2 = (nve) ec3Var;
            ujf a = cif.a(nveVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new mve(nveVar2, 0));
            i = this.f.i(8, 100L);
            ujfVar = a;
        }
        wjf wjfVar = new wjf();
        ArrayList arrayList = (ArrayList) wjfVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) ujfVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(ujfVar);
        wjfVar.b();
    }

    public final void b(View view) {
        ec3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof ec3) {
            wrapper = (ec3) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(org.telegram.messenger.beta.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(org.telegram.messenger.beta.R.id.action_bar_container);
        this.d = actionBarContainer;
        ec3 ec3Var = this.e;
        if (ec3Var == null || this.f == null || actionBarContainer == null) {
            rfe.b(e3g.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((nve) ec3Var).a.getContext();
        this.a = context;
        if ((((nve) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((nve) this.e).getClass();
        } else {
            ((nve) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((nve) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, dc9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                rfe.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = cif.a;
            uhf.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        nve nveVar = (nve) this.e;
        int i2 = nveVar.b;
        this.h = true;
        nveVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        whe wheVar = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                wjf wjfVar = this.s;
                if (wjfVar != null) {
                    wjfVar.a();
                }
                int i = this.n;
                c3g c3gVar = this.u;
                if (i != 0 || !z) {
                    c3gVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                wjf wjfVar2 = new wjf();
                ArrayList arrayList = (ArrayList) wjfVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                ujf a = cif.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(wheVar != null ? new ueb(wheVar, view2, b) : null);
                }
                if (!wjfVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    ujf a2 = cif.a(view);
                    a2.e(f);
                    if (!wjfVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = wjfVar2.b;
                if (!z4) {
                    wjfVar2.d = x;
                }
                if (!z4) {
                    wjfVar2.a = 250L;
                }
                if (!z4) {
                    wjfVar2.e = c3gVar;
                }
                this.s = wjfVar2;
                wjfVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        wjf wjfVar3 = this.s;
        if (wjfVar3 != null) {
            wjfVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        c3g c3gVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            wjf wjfVar4 = new wjf();
            ArrayList arrayList2 = (ArrayList) wjfVar4.c;
            ujf a3 = cif.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(wheVar != null ? new ueb(wheVar, view3, b) : null);
            }
            if (!wjfVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                ujf a4 = cif.a(view);
                a4.e(0.0f);
                if (!wjfVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = wjfVar4.b;
            if (!z5) {
                wjfVar4.d = y;
            }
            if (!z5) {
                wjfVar4.a = 250L;
            }
            if (!z5) {
                wjfVar4.e = c3gVar2;
            }
            this.s = wjfVar4;
            wjfVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            c3gVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = cif.a;
            shf.c(actionBarOverlayLayout);
        }
    }

    public e3g(pq pqVar) {
        b(pqVar.getWindow().getDecorView());
    }
}
