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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oad implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public gc3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public nad i;
    public nad j;
    public jj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public irc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final mad u = new mad(this, 0);
    public final mad v = new mad(this, 1);
    public final uj9 w = new uj9((Object) this, (byte) 19);

    public oad(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        grc i;
        grc grcVar;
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
        WeakHashMap weakHashMap = qpc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        gc3 gc3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((s5c) gc3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((s5c) gc3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            s5c s5cVar = (s5c) gc3Var;
            i = qpc.a(s5cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new r5c(s5cVar, 4));
            grcVar = this.f.i(0, 200L);
        } else {
            s5c s5cVar2 = (s5c) gc3Var;
            grc a = qpc.a(s5cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new r5c(s5cVar2, 0));
            i = this.f.i(8, 100L);
            grcVar = a;
        }
        irc ircVar = new irc();
        ArrayList arrayList = (ArrayList) ircVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) grcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(grcVar);
        ircVar.b();
    }

    public final void b(View view) {
        gc3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof gc3) {
            wrapper = (gc3) findViewById;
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
        gc3 gc3Var = this.e;
        if (gc3Var == null || this.f == null || actionBarContainer == null) {
            xpb.d(oad.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((s5c) gc3Var).a.getContext();
        this.a = context;
        if ((((s5c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((s5c) this.e).getClass();
        } else {
            ((s5c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((s5c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, u99.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                xpb.d("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = qpc.a;
            ipc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        s5c s5cVar = (s5c) this.e;
        int i2 = s5cVar.b;
        this.h = true;
        s5cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        uj9 uj9Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                irc ircVar = this.s;
                if (ircVar != null) {
                    ircVar.a();
                }
                int i = this.n;
                mad madVar = this.u;
                if (i != 0 || !z) {
                    madVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                irc ircVar2 = new irc();
                ArrayList arrayList = (ArrayList) ircVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                grc a = qpc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(uj9Var != null ? new jdb(uj9Var, view2, b) : null);
                }
                if (!ircVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    grc a2 = qpc.a(view);
                    a2.e(f);
                    if (!ircVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = ircVar2.b;
                if (!z4) {
                    ircVar2.d = x;
                }
                if (!z4) {
                    ircVar2.a = 250L;
                }
                if (!z4) {
                    ircVar2.e = madVar;
                }
                this.s = ircVar2;
                ircVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        irc ircVar3 = this.s;
        if (ircVar3 != null) {
            ircVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        mad madVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            irc ircVar4 = new irc();
            ArrayList arrayList2 = (ArrayList) ircVar4.c;
            grc a3 = qpc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(uj9Var != null ? new jdb(uj9Var, view3, b) : null);
            }
            if (!ircVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                grc a4 = qpc.a(view);
                a4.e(0.0f);
                if (!ircVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = ircVar4.b;
            if (!z5) {
                ircVar4.d = y;
            }
            if (!z5) {
                ircVar4.a = 250L;
            }
            if (!z5) {
                ircVar4.e = madVar2;
            }
            this.s = ircVar4;
            ircVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            madVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = qpc.a;
            gpc.c(actionBarOverlayLayout);
        }
    }

    public oad(cq cqVar) {
        b(cqVar.getWindow().getDecorView());
    }
}
