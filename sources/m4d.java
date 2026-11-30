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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m4d implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public ia3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public l4d i;
    public l4d j;
    public th2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public slc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final k4d u = new k4d(this, 0);
    public final k4d v = new k4d(this, 1);
    public final us8 w = new us8((Object) this, (byte) 26);

    public m4d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        qlc i;
        qlc qlcVar;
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
        WeakHashMap weakHashMap = zjc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        ia3 ia3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((a0c) ia3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((a0c) ia3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            a0c a0cVar = (a0c) ia3Var;
            i = zjc.a(a0cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new zzb(a0cVar, 4));
            qlcVar = this.f.i(0, 200L);
        } else {
            a0c a0cVar2 = (a0c) ia3Var;
            qlc a = zjc.a(a0cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new zzb(a0cVar2, 0));
            i = this.f.i(8, 100L);
            qlcVar = a;
        }
        slc slcVar = new slc();
        ArrayList arrayList = (ArrayList) slcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) qlcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(qlcVar);
        slcVar.b();
    }

    public final void b(View view) {
        ia3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof ia3) {
            wrapper = (ia3) findViewById;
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
        ia3 ia3Var = this.e;
        if (ia3Var == null || this.f == null || actionBarContainer == null) {
            wtb.i(m4d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((a0c) ia3Var).a.getContext();
        this.a = context;
        if ((((a0c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((a0c) this.e).getClass();
        } else {
            ((a0c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((a0c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, e49.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                wtb.i("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = zjc.a;
            rjc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        a0c a0cVar = (a0c) this.e;
        int i2 = a0cVar.b;
        this.h = true;
        a0cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 29;
        us8 us8Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                slc slcVar = this.s;
                if (slcVar != null) {
                    slcVar.a();
                }
                int i = this.n;
                k4d k4dVar = this.u;
                if (i != 0 || !z) {
                    k4dVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                slc slcVar2 = new slc();
                ArrayList arrayList = (ArrayList) slcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                qlc a = zjc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(us8Var != null ? new kk(us8Var, view2, b) : null);
                }
                if (!slcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    qlc a2 = zjc.a(view);
                    a2.e(f);
                    if (!slcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = slcVar2.b;
                if (!z4) {
                    slcVar2.d = x;
                }
                if (!z4) {
                    slcVar2.a = 250L;
                }
                if (!z4) {
                    slcVar2.e = k4dVar;
                }
                this.s = slcVar2;
                slcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        slc slcVar3 = this.s;
        if (slcVar3 != null) {
            slcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        k4d k4dVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            slc slcVar4 = new slc();
            ArrayList arrayList2 = (ArrayList) slcVar4.c;
            qlc a3 = zjc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(us8Var != null ? new kk(us8Var, view3, b) : null);
            }
            if (!slcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                qlc a4 = zjc.a(view);
                a4.e(0.0f);
                if (!slcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = slcVar4.b;
            if (!z5) {
                slcVar4.d = y;
            }
            if (!z5) {
                slcVar4.a = 250L;
            }
            if (!z5) {
                slcVar4.e = k4dVar2;
            }
            this.s = slcVar4;
            slcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            k4dVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = zjc.a;
            pjc.c(actionBarOverlayLayout);
        }
    }

    public m4d(dp dpVar) {
        b(dpVar.getWindow().getDecorView());
    }
}
