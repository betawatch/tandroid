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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cv0 extends e {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new x37(this, this, getLayoutContainer(), j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                x37 x37Var = (x37) this.b;
                aVar.setTitle(ue6.M0(x37Var.a ? 2131744076 : 2131748378, null));
                r7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
                a.N();
                a.I = new b20(this, (byte) 16);
                a.setSearchFieldHint(ue6.M0(2131745551, null));
                a.setVisibility(8);
                e eVar = x37Var.g;
                if (x37Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    x37Var.m = frameLayout;
                    cub.h(etb.a7, eVar.getResourceProvider(), frameLayout);
                    rm4 b = x37Var.b();
                    x37Var.q = b;
                    x37Var.m.addView(b, -1, -1);
                    a8b c = x37Var.c();
                    x37Var.o = c;
                    x37Var.m.addView(c, -1, -1);
                    a8b a2 = x37Var.a();
                    x37Var.n = a2;
                    x37Var.m.addView(a2, vxe.c(-1.0f, -1));
                    eVar.getParentActivity();
                    a86 a86Var = new a86();
                    ub9 ub9Var = new ub9(eVar.getParentActivity(), null);
                    x37Var.p = ub9Var;
                    ub9Var.setAdapter(x37Var.f);
                    x37Var.p.x1();
                    x37Var.p.setLayoutManager(a86Var);
                    x37Var.p.setOnItemClickListener(new aj4(x37Var, (byte) 11));
                    x37Var.p.setOnScrollListener(x37Var.D);
                    cub.J(x37Var.p, etb.i6, eVar.getResourceProvider());
                    x37Var.m.addView(x37Var.p, -1, -1);
                    fd3 fd3Var = new fd3();
                    fd3Var.n(350L);
                    fd3Var.o(q53.h);
                    fd3Var.C = false;
                    fd3Var.m = false;
                    x37Var.p.setItemAnimator(fd3Var);
                }
                FrameLayout frameLayout2 = x37Var.m;
                a aVar2 = this.actionBar;
                ub9 ub9Var2 = x37Var.p;
                aVar2.getClass();
                aVar2.J(ub9Var2, etb.a7, etb.s8);
                x37Var.e();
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
                return ((qv3) obj).a.getContext();
            case 8:
                return ((m18) obj).getContext();
            case 11:
                return ((h8a) obj).b.getContext();
            case 13:
                return ((xza) obj).getContext();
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
                return ((o24) this.b).H.d1;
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
                tz3 tz3Var = ((pz3) obj).y;
                Pattern pattern = tz3.L1;
                return tz3Var.b;
            case 5:
                return ((o24) obj).H.r;
            case 10:
                return ((bq8) obj).b;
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
                tz3 tz3Var = ((pz3) obj).y;
                Pattern pattern = tz3.L1;
                return (FrameLayout) tz3Var.b;
            case 5:
                return ((o24) obj).H.r;
            case 10:
                return ((bq8) obj).D2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((cw0) obj).a0;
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
                return gl.X(((m18) obj).getContext());
            case 9:
                Activity X = gl.X(((ya8) obj).getContext());
                return X == null ? LaunchActivity.H1 : X;
            case 10:
                e eVar = ((bq8) obj).k2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 12:
                w9a w9aVar = (w9a) obj;
                Activity ownerActivity = w9aVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                return ownerActivity == null ? gl.X(w9aVar.getContext()) : ownerActivity;
            case 13:
                for (Context context2 = ((xza) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final atb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new bv0(((cw0) obj).e, (byte) 0);
            case 1:
                return new un5((atb) new d73());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new bv0(((b18) obj).H0, (byte) 1);
            case 4:
                tz3 tz3Var = ((pz3) obj).y;
                Pattern pattern = tz3.L1;
                return tz3Var.H0;
            case 5:
                return ((o24) obj).H.a2;
            case 8:
                return ((m18) obj).w1;
            case 9:
                return new bv0(((ya8) obj).r0, (byte) 3);
            case 11:
                return ((h8a) obj).b.s;
            case 12:
                return ((w9a) obj).H0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new pv3(this, ((qv3) this.b).a.getContext());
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
                h47 h47Var = ((x37) this.b).s;
                if (h47Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                h47Var.e(false);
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
                    ((ty7) this.b).dismiss();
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
                lg0 lg0Var = new lg0();
                lg0Var.a = true;
                Q.showAsSheet(eVar, lg0Var);
                return true;
            case 9:
                ohb ohbVar = ((ya8) this.b).z0;
                if (ohbVar != null) {
                    ohbVar.L(eVar);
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
                ohb ohbVar = ((ya8) this.b).z0;
                if (ohbVar != null) {
                    ohbVar.t(dialog);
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
    public /* synthetic */ cv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(b18 b18Var) {
        super(null);
        this.a = (byte) 3;
        this.b = b18Var;
        this.currentAccount = b18Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(cw0 cw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = cw0Var;
        this.currentAccount = cw0Var.N;
    }
}
