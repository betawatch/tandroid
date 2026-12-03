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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h8d implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public yb3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public g8d i;
    public g8d j;
    public aj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public cpc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final f8d u = new f8d(this, 0);
    public final f8d v = new f8d(this, 1);
    public final xc9 w = new xc9((Object) this, (byte) 19);

    public h8d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        apc i;
        apc apcVar;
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
        WeakHashMap weakHashMap = jnc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        yb3 yb3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((i3c) yb3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((i3c) yb3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            i3c i3cVar = (i3c) yb3Var;
            i = jnc.a(i3cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new h3c(i3cVar, 4));
            apcVar = this.f.i(0, 200L);
        } else {
            i3c i3cVar2 = (i3c) yb3Var;
            apc a = jnc.a(i3cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new h3c(i3cVar2, 0));
            i = this.f.i(8, 100L);
            apcVar = a;
        }
        cpc cpcVar = new cpc();
        ArrayList arrayList = (ArrayList) cpcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) apcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(apcVar);
        cpcVar.b();
    }

    public final void b(View view) {
        yb3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof yb3) {
            wrapper = (yb3) findViewById;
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
        yb3 yb3Var = this.e;
        if (yb3Var == null || this.f == null || actionBarContainer == null) {
            jnb.g(h8d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((i3c) yb3Var).a.getContext();
        this.a = context;
        if ((((i3c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((i3c) this.e).getClass();
        } else {
            ((i3c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((i3c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, f79.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                jnb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = jnc.a;
            bnc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        i3c i3cVar = (i3c) this.e;
        int i2 = i3cVar.b;
        this.h = true;
        i3cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        byte b = 0;
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        xc9 xc9Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                cpc cpcVar = this.s;
                if (cpcVar != null) {
                    cpcVar.a();
                }
                int i = this.n;
                f8d f8dVar = this.u;
                if (i != 0 || !z) {
                    f8dVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                cpc cpcVar2 = new cpc();
                ArrayList arrayList = (ArrayList) cpcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                apc a = jnc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(xc9Var != null ? new zoc(xc9Var, view2, b) : null);
                }
                if (!cpcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    apc a2 = jnc.a(view);
                    a2.e(f);
                    if (!cpcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = cpcVar2.b;
                if (!z4) {
                    cpcVar2.d = x;
                }
                if (!z4) {
                    cpcVar2.a = 250L;
                }
                if (!z4) {
                    cpcVar2.e = f8dVar;
                }
                this.s = cpcVar2;
                cpcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        cpc cpcVar3 = this.s;
        if (cpcVar3 != null) {
            cpcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        f8d f8dVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            cpc cpcVar4 = new cpc();
            ArrayList arrayList2 = (ArrayList) cpcVar4.c;
            apc a3 = jnc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(xc9Var != null ? new zoc(xc9Var, view3, b) : null);
            }
            if (!cpcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                apc a4 = jnc.a(view);
                a4.e(0.0f);
                if (!cpcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = cpcVar4.b;
            if (!z5) {
                cpcVar4.d = y;
            }
            if (!z5) {
                cpcVar4.a = 250L;
            }
            if (!z5) {
                cpcVar4.e = f8dVar2;
            }
            this.s = cpcVar4;
            cpcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            f8dVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = jnc.a;
            zmc.c(actionBarOverlayLayout);
        }
    }

    public h8d(pp ppVar) {
        b(ppVar.getWindow().getDecorView());
    }
}
