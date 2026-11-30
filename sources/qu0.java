// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.FrameLayout;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qu0 extends e {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new x17(this, this, getLayoutContainer(), j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 10));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                x17 x17Var = (x17) this.b;
                aVar.setTitle(sc6.M0(x17Var.a ? 2131744081 : 2131748381, null));
                r7 a = this.actionBar.u().a(0, R.drawable.outline_header_search);
                a.N();
                a.I = new q10(this, (byte) 16);
                a.setSearchFieldHint(sc6.M0(2131745556, null));
                a.setVisibility(8);
                e eVar = x17Var.g;
                if (x17Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    x17Var.m = frameLayout;
                    nrb.h(pqb.a7, eVar.getResourceProvider(), frameLayout);
                    pl4 b = x17Var.b();
                    x17Var.q = b;
                    x17Var.m.addView(b, -1, -1);
                    o5b c = x17Var.c();
                    x17Var.o = c;
                    x17Var.m.addView(c, -1, -1);
                    o5b a2 = x17Var.a();
                    x17Var.n = a2;
                    x17Var.m.addView(a2, que.c(-1.0f, -1));
                    eVar.getParentActivity();
                    a66 a66Var = new a66();
                    l99 l99Var = new l99(eVar.getParentActivity(), null);
                    x17Var.p = l99Var;
                    l99Var.setAdapter(x17Var.f);
                    x17Var.p.u1();
                    x17Var.p.setLayoutManager(a66Var);
                    x17Var.p.setOnItemClickListener(new wh4(x17Var, (byte) 11));
                    x17Var.p.setOnScrollListener(x17Var.D);
                    nrb.J(x17Var.p, pqb.i6, eVar.getResourceProvider());
                    x17Var.m.addView(x17Var.p, -1, -1);
                    ic3 ic3Var = new ic3();
                    ic3Var.n(350L);
                    ic3Var.o(t43.h);
                    ic3Var.C = false;
                    ic3Var.m = false;
                    x17Var.p.setItemAnimator(ic3Var);
                }
                FrameLayout frameLayout2 = x17Var.m;
                a aVar2 = this.actionBar;
                l99 l99Var2 = x17Var.p;
                aVar2.getClass();
                aVar2.F(l99Var2, pqb.a7, pqb.s8);
                x17Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            default:
                return super.createView(context);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                return ((qu3) obj).a.getContext();
            case 8:
                return ((az7) obj).getContext();
            case 11:
                return ((w5a) obj).b.getContext();
            case 13:
                return ((kxa) obj).getContext();
            default:
                return super.getContext();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        switch (this.a) {
            case 2:
                return this.currentAccount;
            case 3:
            case 6:
            case 7:
            case 9:
            case 12:
            default:
                return super.getCurrentAccount();
            case 4:
                return this.currentAccount;
            case 5:
                return ((p14) this.b).H.d1;
            case 8:
                return this.currentAccount;
            case 10:
                return this.currentAccount;
            case 11:
                return this.currentAccount;
            case 13:
                return this.currentAccount;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                uy3 uy3Var = ((qy3) obj).y;
                Pattern pattern = uy3.P1;
                return uy3Var.b;
            case 5:
                return ((p14) obj).H.r;
            case 10:
                return ((on8) obj).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                uy3 uy3Var = ((qy3) obj).y;
                Pattern pattern = uy3.P1;
                return (FrameLayout) uy3Var.b;
            case 5:
                return ((p14) obj).H.r;
            case 10:
                return ((on8) obj).H2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, yr5
    public final Activity getParentActivity() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((rv0) obj).a0;
            case 1:
                return ((e) obj).getParentActivity();
            case 2:
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
                return null;
            case 3:
                return LaunchActivity.H1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            default:
                return super.getParentActivity();
            case 8:
                return gl.X(((az7) obj).getContext());
            case 9:
                Activity X = gl.X(((m88) obj).getContext());
                return X == null ? LaunchActivity.H1 : X;
            case 10:
                e eVar = ((on8) obj).o2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 12:
                l7a l7aVar = (l7a) obj;
                Activity ownerActivity = l7aVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                return ownerActivity == null ? gl.X(l7aVar.getContext()) : ownerActivity;
            case 13:
                for (Context context2 = ((kxa) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new pu0(((rv0) obj).e, (byte) 0);
            case 1:
                return new tl5((kqb) new g63());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new pu0(((py7) obj).J0, (byte) 1);
            case 4:
                uy3 uy3Var = ((qy3) obj).y;
                Pattern pattern = uy3.P1;
                return uy3Var.J0;
            case 5:
                return ((p14) obj).H.a2;
            case 8:
                return ((az7) obj).q1;
            case 9:
                return new pu0(((m88) obj).l0, (byte) 3);
            case 11:
                return ((w5a) obj).b.s;
            case 12:
                return ((l7a) obj).J0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new pu3(this, ((qu3) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        switch (this.a) {
            case 0:
            case 1:
            case 3:
            case 9:
                return false;
            default:
                return super.isLightStatusBar();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                h27 h27Var = ((x17) this.b).s;
                if (h27Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                h27Var.e(false);
                return false;
            default:
                return super.onBackPressed(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        switch (this.a) {
            case 7:
                if (z && z2) {
                    ((iw7) this.b).dismiss();
                    break;
                }
                break;
            default:
                super.onTransitionAnimationEnd(z, z2);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 1:
                return false;
            case 8:
                e Q = LaunchActivity.Q();
                if (Q == null) {
                    return false;
                }
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                Q.showAsSheet(eVar, bg0Var);
                return true;
            case 9:
                cfb cfbVar = ((m88) this.b).t0;
                if (cfbVar != null) {
                    cfbVar.L(eVar);
                }
                return true;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 0:
                dialog.show();
                return dialog;
            case 3:
                dialog.show();
                return dialog;
            case 9:
                cfb cfbVar = ((m88) this.b).t0;
                if (cfbVar != null) {
                    cfbVar.u(dialog);
                } else if (dialog != null) {
                    dialog.show();
                }
                return dialog;
            case 10:
                dialog.show();
                return dialog;
            case 13:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0(py7 py7Var) {
        super(null);
        this.a = (byte) 3;
        this.b = py7Var;
        this.currentAccount = py7Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0(rv0 rv0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = rv0Var;
        this.currentAccount = rv0Var.N;
    }
}
