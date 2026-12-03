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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class i8d implements c8 {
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
    public h8d i;
    public h8d j;
    public aj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public dpc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final g8d u = new g8d(this, 0);
    public final g8d v = new g8d(this, 1);
    public final yc9 w = new yc9((Object) this, (byte) 19);

    public i8d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        bpc i;
        bpc bpcVar;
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
        WeakHashMap weakHashMap = knc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        yb3 yb3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((j3c) yb3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((j3c) yb3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            j3c j3cVar = (j3c) yb3Var;
            i = knc.a(j3cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new i3c(j3cVar, 4));
            bpcVar = this.f.i(0, 200L);
        } else {
            j3c j3cVar2 = (j3c) yb3Var;
            bpc a = knc.a(j3cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new i3c(j3cVar2, 0));
            i = this.f.i(8, 100L);
            bpcVar = a;
        }
        dpc dpcVar = new dpc();
        ArrayList arrayList = (ArrayList) dpcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) bpcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(bpcVar);
        dpcVar.b();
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
            knb.g(i8d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((j3c) yb3Var).a.getContext();
        this.a = context;
        if ((((j3c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((j3c) this.e).getClass();
        } else {
            ((j3c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((j3c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, g79.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                knb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = knc.a;
            cnc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        j3c j3cVar = (j3c) this.e;
        int i2 = j3cVar.b;
        this.h = true;
        j3cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        byte b = 0;
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        yc9 yc9Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                dpc dpcVar = this.s;
                if (dpcVar != null) {
                    dpcVar.a();
                }
                int i = this.n;
                g8d g8dVar = this.u;
                if (i != 0 || !z) {
                    g8dVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                dpc dpcVar2 = new dpc();
                ArrayList arrayList = (ArrayList) dpcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                bpc a = knc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(yc9Var != null ? new apc(yc9Var, view2, b) : null);
                }
                if (!dpcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    bpc a2 = knc.a(view);
                    a2.e(f);
                    if (!dpcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = dpcVar2.b;
                if (!z4) {
                    dpcVar2.d = x;
                }
                if (!z4) {
                    dpcVar2.a = 250L;
                }
                if (!z4) {
                    dpcVar2.e = g8dVar;
                }
                this.s = dpcVar2;
                dpcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        dpc dpcVar3 = this.s;
        if (dpcVar3 != null) {
            dpcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        g8d g8dVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            dpc dpcVar4 = new dpc();
            ArrayList arrayList2 = (ArrayList) dpcVar4.c;
            bpc a3 = knc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(yc9Var != null ? new apc(yc9Var, view3, b) : null);
            }
            if (!dpcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                bpc a4 = knc.a(view);
                a4.e(0.0f);
                if (!dpcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = dpcVar4.b;
            if (!z5) {
                dpcVar4.d = y;
            }
            if (!z5) {
                dpcVar4.a = 250L;
            }
            if (!z5) {
                dpcVar4.e = g8dVar2;
            }
            this.s = dpcVar4;
            dpcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            g8dVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = knc.a;
            anc.c(actionBarOverlayLayout);
        }
    }

    public i8d(pp ppVar) {
        b(ppVar.getWindow().getDecorView());
    }
}
