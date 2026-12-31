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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uag implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public pa3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public tag i;
    public tag j;
    public e17 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public asf s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final sag u = new sag(this, 0);
    public final sag v = new sag(this, 1);
    public final m59 w = new m59(this, 26);

    public uag(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        yrf i;
        yrf yrfVar;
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
        WeakHashMap weakHashMap = fqf.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        pa3 pa3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((j4f) pa3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((j4f) pa3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            j4f j4fVar = (j4f) pa3Var;
            i = fqf.a(j4fVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new i4f(j4fVar, 4));
            yrfVar = this.f.i(0, 200L);
        } else {
            j4f j4fVar2 = (j4f) pa3Var;
            yrf a = fqf.a(j4fVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new i4f(j4fVar2, 0));
            i = this.f.i(8, 100L);
            yrfVar = a;
        }
        asf asfVar = new asf();
        ArrayList arrayList = (ArrayList) asfVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) yrfVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(yrfVar);
        asfVar.b();
    }

    public final void b(View view) {
        pa3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof pa3) {
            wrapper = (pa3) findViewById;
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
        pa3 pa3Var = this.e;
        if (pa3Var == null || this.f == null || actionBarContainer == null) {
            une.b(uag.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((j4f) pa3Var).a.getContext();
        this.a = context;
        if ((((j4f) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((j4f) this.e).getClass();
        } else {
            ((j4f) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((j4f) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, v69.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                une.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = fqf.a;
            xpf.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        j4f j4fVar = (j4f) this.e;
        int i2 = j4fVar.b;
        this.h = true;
        j4fVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        m59 m59Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                asf asfVar = this.s;
                if (asfVar != null) {
                    asfVar.a();
                }
                int i = this.n;
                sag sagVar = this.u;
                if (i != 0 || !z) {
                    sagVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                asf asfVar2 = new asf();
                ArrayList arrayList = (ArrayList) asfVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                yrf a = fqf.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(m59Var != null ? new r7b(m59Var, view2, b) : null);
                }
                if (!asfVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    yrf a2 = fqf.a(view);
                    a2.e(f);
                    if (!asfVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = asfVar2.b;
                if (!z4) {
                    asfVar2.d = x;
                }
                if (!z4) {
                    asfVar2.a = 250L;
                }
                if (!z4) {
                    asfVar2.e = sagVar;
                }
                this.s = asfVar2;
                asfVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        asf asfVar3 = this.s;
        if (asfVar3 != null) {
            asfVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        sag sagVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            asf asfVar4 = new asf();
            ArrayList arrayList2 = (ArrayList) asfVar4.c;
            yrf a3 = fqf.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(m59Var != null ? new r7b(m59Var, view3, b) : null);
            }
            if (!asfVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                yrf a4 = fqf.a(view);
                a4.e(0.0f);
                if (!asfVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = asfVar4.b;
            if (!z5) {
                asfVar4.d = y;
            }
            if (!z5) {
                asfVar4.a = 250L;
            }
            if (!z5) {
                asfVar4.e = sagVar2;
            }
            this.s = asfVar4;
            asfVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            sagVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = fqf.a;
            vpf.c(actionBarOverlayLayout);
        }
    }

    public uag(rq rqVar) {
        b(rqVar.getWindow().getDecorView());
    }
}
