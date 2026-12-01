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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cv0 extends e {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new y37(this, this, getLayoutContainer(), j);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                y37 y37Var = (y37) this.b;
                aVar.setTitle(ve6.M0(y37Var.a ? 2131744081 : 2131748381, null));
                r7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
                a.N();
                a.I = new b20(this, (byte) 16);
                a.setSearchFieldHint(ve6.M0(2131745556, null));
                a.setVisibility(8);
                e eVar = y37Var.g;
                if (y37Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    y37Var.m = frameLayout;
                    aub.h(ctb.a7, eVar.getResourceProvider(), frameLayout);
                    sm4 b = y37Var.b();
                    y37Var.q = b;
                    y37Var.m.addView(b, -1, -1);
                    z7b c = y37Var.c();
                    y37Var.o = c;
                    y37Var.m.addView(c, -1, -1);
                    z7b a2 = y37Var.a();
                    y37Var.n = a2;
                    y37Var.m.addView(a2, uxe.c(-1.0f, -1));
                    eVar.getParentActivity();
                    b86 b86Var = new b86();
                    tb9 tb9Var = new tb9(eVar.getParentActivity(), null);
                    y37Var.p = tb9Var;
                    tb9Var.setAdapter(y37Var.f);
                    y37Var.p.x1();
                    y37Var.p.setLayoutManager(b86Var);
                    y37Var.p.setOnItemClickListener(new bj4(y37Var, (byte) 11));
                    y37Var.p.setOnScrollListener(y37Var.D);
                    aub.J(y37Var.p, ctb.i6, eVar.getResourceProvider());
                    y37Var.m.addView(y37Var.p, -1, -1);
                    fd3 fd3Var = new fd3();
                    fd3Var.n(350L);
                    fd3Var.o(q53.h);
                    fd3Var.C = false;
                    fd3Var.m = false;
                    y37Var.p.setItemAnimator(fd3Var);
                }
                FrameLayout frameLayout2 = y37Var.m;
                a aVar2 = this.actionBar;
                tb9 tb9Var2 = y37Var.p;
                aVar2.getClass();
                aVar2.J(tb9Var2, ctb.a7, ctb.s8);
                y37Var.e();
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
                return ((rv3) obj).a.getContext();
            case 8:
                return ((l18) obj).getContext();
            case 11:
                return ((g8a) obj).b.getContext();
            case 13:
                return ((wza) obj).getContext();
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
                return ((p24) this.b).H.d1;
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
                uz3 uz3Var = ((qz3) obj).y;
                Pattern pattern = uz3.L1;
                return uz3Var.b;
            case 5:
                return ((p24) obj).H.r;
            case 10:
                return ((aq8) obj).b;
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
                uz3 uz3Var = ((qz3) obj).y;
                Pattern pattern = uz3.L1;
                return (FrameLayout) uz3Var.b;
            case 5:
                return ((p24) obj).H.r;
            case 10:
                return ((aq8) obj).D2;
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
                return gl.X(((l18) obj).getContext());
            case 9:
                Activity X = gl.X(((xa8) obj).getContext());
                return X == null ? LaunchActivity.H1 : X;
            case 10:
                e eVar = ((aq8) obj).k2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 12:
                v9a v9aVar = (v9a) obj;
                Activity ownerActivity = v9aVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                return ownerActivity == null ? gl.X(v9aVar.getContext()) : ownerActivity;
            case 13:
                for (Context context2 = ((wza) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ysb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new bv0(((cw0) obj).e, (byte) 0);
            case 1:
                return new vn5((ysb) new d73());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new bv0(((a18) obj).H0, (byte) 1);
            case 4:
                uz3 uz3Var = ((qz3) obj).y;
                Pattern pattern = uz3.L1;
                return uz3Var.H0;
            case 5:
                return ((p24) obj).H.a2;
            case 8:
                return ((l18) obj).w1;
            case 9:
                return new bv0(((xa8) obj).r0, (byte) 3);
            case 11:
                return ((g8a) obj).b.s;
            case 12:
                return ((v9a) obj).H0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new qv3(this, ((rv3) this.b).a.getContext());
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
                i47 i47Var = ((y37) this.b).s;
                if (i47Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                i47Var.e(false);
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
                    ((sy7) this.b).dismiss();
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
                nhb nhbVar = ((xa8) this.b).z0;
                if (nhbVar != null) {
                    nhbVar.L(eVar);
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
                nhb nhbVar = ((xa8) this.b).z0;
                if (nhbVar != null) {
                    nhbVar.t(dialog);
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
    public cv0(a18 a18Var) {
        super(null);
        this.a = (byte) 3;
        this.b = a18Var;
        this.currentAccount = a18Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(cw0 cw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = cw0Var;
        this.currentAccount = cw0Var.N;
    }
}
