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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class j7d implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public fb3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public i7d i;
    public i7d j;
    public ni2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public ioc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final h7d u = new h7d(this, 0);
    public final h7d v = new h7d(this, 1);
    public final xm8 w = new xm8((Object) this, (byte) 26);

    public j7d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        goc i;
        goc gocVar;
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
        WeakHashMap weakHashMap = pmc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        fb3 fb3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((q2c) fb3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((q2c) fb3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            q2c q2cVar = (q2c) fb3Var;
            i = pmc.a(q2cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new p2c(q2cVar, 4));
            gocVar = this.f.i(0, 200L);
        } else {
            q2c q2cVar2 = (q2c) fb3Var;
            goc a = pmc.a(q2cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new p2c(q2cVar2, 0));
            i = this.f.i(8, 100L);
            gocVar = a;
        }
        ioc iocVar = new ioc();
        ArrayList arrayList = (ArrayList) iocVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) gocVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(gocVar);
        iocVar.b();
    }

    public final void b(View view) {
        fb3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof fb3) {
            wrapper = (fb3) findViewById;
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
        fb3 fb3Var = this.e;
        if (fb3Var == null || this.f == null || actionBarContainer == null) {
            rmb.g(j7d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((q2c) fb3Var).a.getContext();
        this.a = context;
        if ((((q2c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((q2c) this.e).getClass();
        } else {
            ((q2c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((q2c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, o69.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                rmb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = pmc.a;
            hmc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        q2c q2cVar = (q2c) this.e;
        int i2 = q2cVar.b;
        this.h = true;
        q2cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        byte b = 0;
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        xm8 xm8Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                ioc iocVar = this.s;
                if (iocVar != null) {
                    iocVar.a();
                }
                int i = this.n;
                h7d h7dVar = this.u;
                if (i != 0 || !z) {
                    h7dVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                ioc iocVar2 = new ioc();
                ArrayList arrayList = (ArrayList) iocVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                goc a = pmc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(xm8Var != null ? new foc(xm8Var, view2, b) : null);
                }
                if (!iocVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    goc a2 = pmc.a(view);
                    a2.e(f);
                    if (!iocVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = iocVar2.b;
                if (!z4) {
                    iocVar2.d = x;
                }
                if (!z4) {
                    iocVar2.a = 250L;
                }
                if (!z4) {
                    iocVar2.e = h7dVar;
                }
                this.s = iocVar2;
                iocVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        ioc iocVar3 = this.s;
        if (iocVar3 != null) {
            iocVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        h7d h7dVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            ioc iocVar4 = new ioc();
            ArrayList arrayList2 = (ArrayList) iocVar4.c;
            goc a3 = pmc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(xm8Var != null ? new foc(xm8Var, view3, b) : null);
            }
            if (!iocVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                goc a4 = pmc.a(view);
                a4.e(0.0f);
                if (!iocVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = iocVar4.b;
            if (!z5) {
                iocVar4.d = y;
            }
            if (!z5) {
                iocVar4.a = 250L;
            }
            if (!z5) {
                iocVar4.e = h7dVar2;
            }
            this.s = iocVar4;
            iocVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            h7dVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = pmc.a;
            fmc.c(actionBarOverlayLayout);
        }
    }

    public j7d(cp cpVar) {
        b(cpVar.getWindow().getDecorView());
    }
}
