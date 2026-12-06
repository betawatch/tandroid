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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dad implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public dc3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public cad i;
    public cad j;
    public fj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public zqc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final bad u = new bad(this, 0);
    public final bad v = new bad(this, 1);
    public final sg9 w = new sg9((Object) this, (byte) 19);

    public dad(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        xqc i;
        xqc xqcVar;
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
        WeakHashMap weakHashMap = gpc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        dc3 dc3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((e5c) dc3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((e5c) dc3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            e5c e5cVar = (e5c) dc3Var;
            i = gpc.a(e5cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new d5c(e5cVar, 4));
            xqcVar = this.f.i(0, 200L);
        } else {
            e5c e5cVar2 = (e5c) dc3Var;
            xqc a = gpc.a(e5cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new d5c(e5cVar2, 0));
            i = this.f.i(8, 100L);
            xqcVar = a;
        }
        zqc zqcVar = new zqc();
        ArrayList arrayList = (ArrayList) zqcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) xqcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(xqcVar);
        zqcVar.b();
    }

    public final void b(View view) {
        dc3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof dc3) {
            wrapper = (dc3) findViewById;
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
        dc3 dc3Var = this.e;
        if (dc3Var == null || this.f == null || actionBarContainer == null) {
            fpb.c(dad.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((e5c) dc3Var).a.getContext();
        this.a = context;
        if ((((e5c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((e5c) this.e).getClass();
        } else {
            ((e5c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((e5c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, y89.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                fpb.c("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = gpc.a;
            yoc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        e5c e5cVar = (e5c) this.e;
        int i2 = e5cVar.b;
        this.h = true;
        e5cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        sg9 sg9Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                zqc zqcVar = this.s;
                if (zqcVar != null) {
                    zqcVar.a();
                }
                int i = this.n;
                bad badVar = this.u;
                if (i != 0 || !z) {
                    badVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                zqc zqcVar2 = new zqc();
                ArrayList arrayList = (ArrayList) zqcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                xqc a = gpc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(sg9Var != null ? new scb(sg9Var, view2, b) : null);
                }
                if (!zqcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    xqc a2 = gpc.a(view);
                    a2.e(f);
                    if (!zqcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = zqcVar2.b;
                if (!z4) {
                    zqcVar2.d = x;
                }
                if (!z4) {
                    zqcVar2.a = 250L;
                }
                if (!z4) {
                    zqcVar2.e = badVar;
                }
                this.s = zqcVar2;
                zqcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        zqc zqcVar3 = this.s;
        if (zqcVar3 != null) {
            zqcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        bad badVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            zqc zqcVar4 = new zqc();
            ArrayList arrayList2 = (ArrayList) zqcVar4.c;
            xqc a3 = gpc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(sg9Var != null ? new scb(sg9Var, view3, b) : null);
            }
            if (!zqcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                xqc a4 = gpc.a(view);
                a4.e(0.0f);
                if (!zqcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = zqcVar4.b;
            if (!z5) {
                zqcVar4.d = y;
            }
            if (!z5) {
                zqcVar4.a = 250L;
            }
            if (!z5) {
                zqcVar4.e = badVar2;
            }
            this.s = zqcVar4;
            zqcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            badVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = gpc.a;
            woc.c(actionBarOverlayLayout);
        }
    }

    public dad(vp vpVar) {
        b(vpVar.getWindow().getDecorView());
    }
}
