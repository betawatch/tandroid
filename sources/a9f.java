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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a9f implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public af3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public z8f i;
    public z8f j;
    public sa7 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public lpe s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final y8f u = new y8f(this, 0);
    public final y8f v = new y8f(this, 1);
    public final qs8 w = new qs8((Object) this, (byte) 26);

    public a9f(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        jpe i;
        jpe jpeVar;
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
        WeakHashMap weakHashMap = sne.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        af3 af3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((m1e) af3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((m1e) af3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            m1e m1eVar = (m1e) af3Var;
            i = sne.a(m1eVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new l1e(m1eVar, 4));
            jpeVar = this.f.i(0, 200L);
        } else {
            m1e m1eVar2 = (m1e) af3Var;
            jpe a = sne.a(m1eVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new l1e(m1eVar2, 0));
            i = this.f.i(8, 100L);
            jpeVar = a;
        }
        lpe lpeVar = new lpe();
        ArrayList arrayList = (ArrayList) lpeVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) jpeVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(jpeVar);
        lpeVar.b();
    }

    public final void b(View view) {
        af3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof af3) {
            wrapper = (af3) findViewById;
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
        af3 af3Var = this.e;
        if (af3Var == null || this.f == null || actionBarContainer == null) {
            dld.b(a9f.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((m1e) af3Var).a.getContext();
        this.a = context;
        if ((((m1e) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((m1e) this.e).getClass();
        } else {
            ((m1e) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((m1e) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, lj9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                dld.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = sne.a;
            kne.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        m1e m1eVar = (m1e) this.e;
        int i2 = m1eVar.b;
        this.h = true;
        m1eVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        qs8 qs8Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                lpe lpeVar = this.s;
                if (lpeVar != null) {
                    lpeVar.a();
                }
                int i = this.n;
                y8f y8fVar = this.u;
                if (i != 0 || !z) {
                    y8fVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                lpe lpeVar2 = new lpe();
                ArrayList arrayList = (ArrayList) lpeVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                jpe a = sne.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(qs8Var != null ? new kob(qs8Var, view2, b) : null);
                }
                if (!lpeVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    jpe a2 = sne.a(view);
                    a2.e(f);
                    if (!lpeVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = lpeVar2.b;
                if (!z4) {
                    lpeVar2.d = x;
                }
                if (!z4) {
                    lpeVar2.a = 250L;
                }
                if (!z4) {
                    lpeVar2.e = y8fVar;
                }
                this.s = lpeVar2;
                lpeVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        lpe lpeVar3 = this.s;
        if (lpeVar3 != null) {
            lpeVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        y8f y8fVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            lpe lpeVar4 = new lpe();
            ArrayList arrayList2 = (ArrayList) lpeVar4.c;
            jpe a3 = sne.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(qs8Var != null ? new kob(qs8Var, view3, b) : null);
            }
            if (!lpeVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                jpe a4 = sne.a(view);
                a4.e(0.0f);
                if (!lpeVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = lpeVar4.b;
            if (!z5) {
                lpeVar4.d = y;
            }
            if (!z5) {
                lpeVar4.a = 250L;
            }
            if (!z5) {
                lpeVar4.e = y8fVar2;
            }
            this.s = lpeVar4;
            lpeVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            y8fVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = sne.a;
            ine.c(actionBarOverlayLayout);
        }
    }

    public a9f(cr crVar) {
        b(crVar.getWindow().getDecorView());
    }
}
