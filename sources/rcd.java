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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rcd implements e8 {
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
    public qcd i;
    public qcd j;
    public vj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public jtc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final pcd u = new pcd(this, 0);
    public final pcd v = new pcd(this, 1);
    public final kx8 w = new kx8((Object) this, (byte) 28);

    public rcd(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        htc i;
        htc htcVar;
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
        WeakHashMap weakHashMap = rrc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        uc3 uc3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((s7c) uc3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((s7c) uc3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            s7c s7cVar = (s7c) uc3Var;
            i = rrc.a(s7cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new r7c(s7cVar, 4));
            htcVar = this.f.i(0, 200L);
        } else {
            s7c s7cVar2 = (s7c) uc3Var;
            htc a = rrc.a(s7cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new r7c(s7cVar2, 0));
            i = this.f.i(8, 100L);
            htcVar = a;
        }
        jtc jtcVar = new jtc();
        ArrayList arrayList = (ArrayList) jtcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) htcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(htcVar);
        jtcVar.b();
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
            prb.b(rcd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((s7c) uc3Var).a.getContext();
        this.a = context;
        if ((((s7c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((s7c) this.e).getClass();
        } else {
            ((s7c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((s7c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, ya9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                prb.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = rrc.a;
            jrc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        s7c s7cVar = (s7c) this.e;
        int i2 = s7cVar.b;
        this.h = true;
        s7cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        kx8 kx8Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                jtc jtcVar = this.s;
                if (jtcVar != null) {
                    jtcVar.a();
                }
                int i = this.n;
                pcd pcdVar = this.u;
                if (i != 0 || !z) {
                    pcdVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                jtc jtcVar2 = new jtc();
                ArrayList arrayList = (ArrayList) jtcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                htc a = rrc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(kx8Var != null ? new zeb(kx8Var, view2, b) : null);
                }
                if (!jtcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    htc a2 = rrc.a(view);
                    a2.e(f);
                    if (!jtcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = jtcVar2.b;
                if (!z4) {
                    jtcVar2.d = x;
                }
                if (!z4) {
                    jtcVar2.a = 250L;
                }
                if (!z4) {
                    jtcVar2.e = pcdVar;
                }
                this.s = jtcVar2;
                jtcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        jtc jtcVar3 = this.s;
        if (jtcVar3 != null) {
            jtcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        pcd pcdVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            jtc jtcVar4 = new jtc();
            ArrayList arrayList2 = (ArrayList) jtcVar4.c;
            htc a3 = rrc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(kx8Var != null ? new zeb(kx8Var, view3, b) : null);
            }
            if (!jtcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                htc a4 = rrc.a(view);
                a4.e(0.0f);
                if (!jtcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = jtcVar4.b;
            if (!z5) {
                jtcVar4.d = y;
            }
            if (!z5) {
                jtcVar4.a = 250L;
            }
            if (!z5) {
                jtcVar4.e = pcdVar2;
            }
            this.s = jtcVar4;
            jtcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            pcdVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = rrc.a;
            hrc.c(actionBarOverlayLayout);
        }
    }

    public rcd(dq dqVar) {
        b(dqVar.getWindow().getDecorView());
    }
}
