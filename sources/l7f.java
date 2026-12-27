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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l7f implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public ze3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public k7f i;
    public k7f j;
    public ea7 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public wne s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final j7f u = new j7f(this, 0);
    public final j7f v = new j7f(this, 1);
    public final qr8 w = new qr8((Object) this, (byte) 26);

    public l7f(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        une i;
        une uneVar;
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
        WeakHashMap weakHashMap = dme.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        ze3 ze3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((a0e) ze3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((a0e) ze3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            a0e a0eVar = (a0e) ze3Var;
            i = dme.a(a0eVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new zzd(a0eVar, 4));
            uneVar = this.f.i(0, 200L);
        } else {
            a0e a0eVar2 = (a0e) ze3Var;
            une a = dme.a(a0eVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new zzd(a0eVar2, 0));
            i = this.f.i(8, 100L);
            uneVar = a;
        }
        wne wneVar = new wne();
        ArrayList arrayList = (ArrayList) wneVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) uneVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(uneVar);
        wneVar.b();
    }

    public final void b(View view) {
        ze3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof ze3) {
            wrapper = (ze3) findViewById;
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
        ze3 ze3Var = this.e;
        if (ze3Var == null || this.f == null || actionBarContainer == null) {
            ujd.b(l7f.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((a0e) ze3Var).a.getContext();
        this.a = context;
        if ((((a0e) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((a0e) this.e).getClass();
        } else {
            ((a0e) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((a0e) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, li9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                ujd.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = dme.a;
            vle.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        a0e a0eVar = (a0e) this.e;
        int i2 = a0eVar.b;
        this.h = true;
        a0eVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        qr8 qr8Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                wne wneVar = this.s;
                if (wneVar != null) {
                    wneVar.a();
                }
                int i = this.n;
                j7f j7fVar = this.u;
                if (i != 0 || !z) {
                    j7fVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                wne wneVar2 = new wne();
                ArrayList arrayList = (ArrayList) wneVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                une a = dme.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(qr8Var != null ? new lnb(qr8Var, view2, b) : null);
                }
                if (!wneVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    une a2 = dme.a(view);
                    a2.e(f);
                    if (!wneVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = wneVar2.b;
                if (!z4) {
                    wneVar2.d = x;
                }
                if (!z4) {
                    wneVar2.a = 250L;
                }
                if (!z4) {
                    wneVar2.e = j7fVar;
                }
                this.s = wneVar2;
                wneVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        wne wneVar3 = this.s;
        if (wneVar3 != null) {
            wneVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        j7f j7fVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            wne wneVar4 = new wne();
            ArrayList arrayList2 = (ArrayList) wneVar4.c;
            une a3 = dme.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(qr8Var != null ? new lnb(qr8Var, view3, b) : null);
            }
            if (!wneVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                une a4 = dme.a(view);
                a4.e(0.0f);
                if (!wneVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = wneVar4.b;
            if (!z5) {
                wneVar4.d = y;
            }
            if (!z5) {
                wneVar4.a = 250L;
            }
            if (!z5) {
                wneVar4.e = j7fVar2;
            }
            this.s = wneVar4;
            wneVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            j7fVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = dme.a;
            tle.c(actionBarOverlayLayout);
        }
    }

    public l7f(cr crVar) {
        b(crVar.getWindow().getDecorView());
    }
}
