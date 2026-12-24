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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fgd implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public pc3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public egd i;
    public egd j;
    public vj2 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public uwc s;
    public boolean t;
    public final cgd u;
    public final cgd v;
    public final dgd w;

    public fgd(Activity activity, boolean z) {
        this.m = new ArrayList();
        byte b = 0;
        this.n = 0;
        this.o = true;
        this.r = true;
        this.u = new cgd(this, b);
        this.v = new cgd(this, (byte) 1);
        this.w = new dgd(this, b);
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        swc i;
        swc swcVar;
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
        WeakHashMap weakHashMap = cvc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        pc3 pc3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((lac) pc3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((lac) pc3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            lac lacVar = (lac) pc3Var;
            i = cvc.a(lacVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new kac(lacVar, 4));
            swcVar = this.f.i(0, 200L);
        } else {
            lac lacVar2 = (lac) pc3Var;
            swc a = cvc.a(lacVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new kac(lacVar2, 0));
            i = this.f.i(8, 100L);
            swcVar = a;
        }
        uwc uwcVar = new uwc();
        ArrayList arrayList = (ArrayList) uwcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) swcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(swcVar);
        uwcVar.b();
    }

    public final void b(View view) {
        pc3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof pc3) {
            wrapper = (pc3) findViewById;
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
        pc3 pc3Var = this.e;
        if (pc3Var == null || this.f == null || actionBarContainer == null) {
            cub.b(fgd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((lac) pc3Var).a.getContext();
        this.a = context;
        if ((((lac) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((lac) this.e).getClass();
        } else {
            ((lac) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((lac) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, wc9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                cub.b("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = cvc.a;
            uuc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        lac lacVar = (lac) this.e;
        int i2 = lacVar.b;
        this.h = true;
        lacVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        dgd dgdVar = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                uwc uwcVar = this.s;
                if (uwcVar != null) {
                    uwcVar.a();
                }
                int i = this.n;
                cgd cgdVar = this.u;
                if (i != 0 || !z) {
                    cgdVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                uwc uwcVar2 = new uwc();
                ArrayList arrayList = (ArrayList) uwcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                swc a = cvc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(dgdVar != null ? new wgb(dgdVar, view2, b) : null);
                }
                if (!uwcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    swc a2 = cvc.a(view);
                    a2.e(f);
                    if (!uwcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = uwcVar2.b;
                if (!z4) {
                    uwcVar2.d = x;
                }
                if (!z4) {
                    uwcVar2.a = 250L;
                }
                if (!z4) {
                    uwcVar2.e = cgdVar;
                }
                this.s = uwcVar2;
                uwcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        uwc uwcVar3 = this.s;
        if (uwcVar3 != null) {
            uwcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        cgd cgdVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            uwc uwcVar4 = new uwc();
            ArrayList arrayList2 = (ArrayList) uwcVar4.c;
            swc a3 = cvc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(dgdVar != null ? new wgb(dgdVar, view3, b) : null);
            }
            if (!uwcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                swc a4 = cvc.a(view);
                a4.e(0.0f);
                if (!uwcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = uwcVar4.b;
            if (!z5) {
                uwcVar4.d = y;
            }
            if (!z5) {
                uwcVar4.a = 250L;
            }
            if (!z5) {
                uwcVar4.e = cgdVar2;
            }
            this.s = uwcVar4;
            uwcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            cgdVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = cvc.a;
            suc.c(actionBarOverlayLayout);
        }
    }

    public fgd(dq dqVar) {
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.u = new cgd(this, (byte) 0);
        this.v = new cgd(this, (byte) 1);
        this.w = new dgd(this, (byte) 0);
        b(dqVar.getWindow().getDecorView());
    }
}
