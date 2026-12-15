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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class icd implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public uc3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public hcd i;
    public hcd j;
    public vj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public btc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final gcd u = new gcd(this, 0);
    public final gcd v = new gcd(this, 1);
    public final hx8 w = new hx8((Object) this, (byte) 28);

    public icd(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        zsc i;
        zsc zscVar;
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
        WeakHashMap weakHashMap = jrc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        uc3 uc3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((l7c) uc3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((l7c) uc3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            l7c l7cVar = (l7c) uc3Var;
            i = jrc.a(l7cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new k7c(l7cVar, 4));
            zscVar = this.f.i(0, 200L);
        } else {
            l7c l7cVar2 = (l7c) uc3Var;
            zsc a = jrc.a(l7cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new k7c(l7cVar2, 0));
            i = this.f.i(8, 100L);
            zscVar = a;
        }
        btc btcVar = new btc();
        ArrayList arrayList = (ArrayList) btcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) zscVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(zscVar);
        btcVar.b();
    }

    public final void b(View view) {
        uc3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof uc3) {
            wrapper = (uc3) findViewById;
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
        uc3 uc3Var = this.e;
        if (uc3Var == null || this.f == null || actionBarContainer == null) {
            irb.b(icd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((l7c) uc3Var).a.getContext();
        this.a = context;
        if ((((l7c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((l7c) this.e).getClass();
        } else {
            ((l7c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((l7c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, va9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                irb.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = jrc.a;
            brc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        l7c l7cVar = (l7c) this.e;
        int i2 = l7cVar.b;
        this.h = true;
        l7cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        hx8 hx8Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                btc btcVar = this.s;
                if (btcVar != null) {
                    btcVar.a();
                }
                int i = this.n;
                gcd gcdVar = this.u;
                if (i != 0 || !z) {
                    gcdVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                btc btcVar2 = new btc();
                ArrayList arrayList = (ArrayList) btcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                zsc a = jrc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(hx8Var != null ? new veb(hx8Var, view2, b) : null);
                }
                if (!btcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    zsc a2 = jrc.a(view);
                    a2.e(f);
                    if (!btcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = btcVar2.b;
                if (!z4) {
                    btcVar2.d = x;
                }
                if (!z4) {
                    btcVar2.a = 250L;
                }
                if (!z4) {
                    btcVar2.e = gcdVar;
                }
                this.s = btcVar2;
                btcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        btc btcVar3 = this.s;
        if (btcVar3 != null) {
            btcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        gcd gcdVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            btc btcVar4 = new btc();
            ArrayList arrayList2 = (ArrayList) btcVar4.c;
            zsc a3 = jrc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(hx8Var != null ? new veb(hx8Var, view3, b) : null);
            }
            if (!btcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                zsc a4 = jrc.a(view);
                a4.e(0.0f);
                if (!btcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = btcVar4.b;
            if (!z5) {
                btcVar4.d = y;
            }
            if (!z5) {
                btcVar4.a = 250L;
            }
            if (!z5) {
                btcVar4.e = gcdVar2;
            }
            this.s = btcVar4;
            btcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            gcdVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = jrc.a;
            zqc.c(actionBarOverlayLayout);
        }
    }

    public icd(dq dqVar) {
        b(dqVar.getWindow().getDecorView());
    }
}
