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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kzf implements c8 {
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
    public jzf i;
    public jzf j;
    public v37 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public zff s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final izf u = new izf(this, 0);
    public final izf v = new izf(this, 1);
    public final afe w = new afe(this, 7);

    public kzf(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        xff i;
        xff xffVar;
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
        WeakHashMap weakHashMap = fef.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        dc3 dc3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((mse) dc3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((mse) dc3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            mse mseVar = (mse) dc3Var;
            i = fef.a(mseVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new lse(mseVar, 4));
            xffVar = this.f.i(0, 200L);
        } else {
            mse mseVar2 = (mse) dc3Var;
            xff a = fef.a(mseVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new lse(mseVar2, 0));
            i = this.f.i(8, 100L);
            xffVar = a;
        }
        zff zffVar = new zff();
        ArrayList arrayList = (ArrayList) zffVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) xffVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(xffVar);
        zffVar.b();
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
            vce.b(kzf.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((mse) dc3Var).a.getContext();
        this.a = context;
        if ((((mse) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((mse) this.e).getClass();
        } else {
            ((mse) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((mse) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, ka9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                vce.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = fef.a;
            xdf.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        mse mseVar = (mse) this.e;
        int i2 = mseVar.b;
        this.h = true;
        mseVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        afe afeVar = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                zff zffVar = this.s;
                if (zffVar != null) {
                    zffVar.a();
                }
                int i = this.n;
                izf izfVar = this.u;
                if (i != 0 || !z) {
                    izfVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                zff zffVar2 = new zff();
                ArrayList arrayList = (ArrayList) zffVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                xff a = fef.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(afeVar != null ? new bdb(afeVar, view2, b) : null);
                }
                if (!zffVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    xff a2 = fef.a(view);
                    a2.e(f);
                    if (!zffVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = zffVar2.b;
                if (!z4) {
                    zffVar2.d = x;
                }
                if (!z4) {
                    zffVar2.a = 250L;
                }
                if (!z4) {
                    zffVar2.e = izfVar;
                }
                this.s = zffVar2;
                zffVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        zff zffVar3 = this.s;
        if (zffVar3 != null) {
            zffVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        izf izfVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            zff zffVar4 = new zff();
            ArrayList arrayList2 = (ArrayList) zffVar4.c;
            xff a3 = fef.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(afeVar != null ? new bdb(afeVar, view3, b) : null);
            }
            if (!zffVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                xff a4 = fef.a(view);
                a4.e(0.0f);
                if (!zffVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = zffVar4.b;
            if (!z5) {
                zffVar4.d = y;
            }
            if (!z5) {
                zffVar4.a = 250L;
            }
            if (!z5) {
                zffVar4.e = izfVar2;
            }
            this.s = zffVar4;
            zffVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            izfVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = fef.a;
            vdf.c(actionBarOverlayLayout);
        }
    }

    public kzf(pq pqVar) {
        b(pqVar.getWindow().getDecorView());
    }
}
