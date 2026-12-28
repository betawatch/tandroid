// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hw0 extends e {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new z67(this, this, getLayoutContainer(), j);
    }

    public static void i0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i = textView != null ? textView.getPaint().getFontMetricsInt().descent : 0;
        int i2 = -textView2.getPaint().getFontMetricsInt().ascent;
        LinearLayout.LayoutParams r = nqh.r(-2, -2, 1);
        r.topMargin = (Math.round(nm.O(f)) - i) - i2;
        linearLayout.addView(textView2, r);
    }

    public static e k0(e eVar) {
        if (!(eVar instanceof yv1)) {
            return eVar;
        }
        Bundle arguments = eVar.getArguments();
        if (arguments == null) {
            return eVar;
        }
        long j = arguments.getLong("user_id", 0L);
        if (j != 777000 && j != 489000) {
            return eVar;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 15) ? eVar : new hw0((Bundle) null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                z67 z67Var = (z67) this.b;
                aVar.setTitle(ki6.M0(z67Var.a ? 2131743885 : 2131748274, null));
                r7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
                a.N();
                a.L = new s30(this, (byte) 16);
                a.setSearchFieldHint(ki6.M0(2131745398, null));
                a.setVisibility(8);
                e eVar = z67Var.g;
                if (z67Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    z67Var.m = frameLayout;
                    cke.h(aje.U6, eVar.getResourceProvider(), frameLayout);
                    kp4 b = z67Var.b();
                    z67Var.q = b;
                    z67Var.m.addView(b, -1, -1);
                    zab c = z67Var.c();
                    z67Var.o = c;
                    z67Var.m.addView(c, -1, -1);
                    zab a2 = z67Var.a();
                    z67Var.n = a2;
                    z67Var.m.addView(a2, nqh.c(-1.0f, -1));
                    eVar.getParentActivity();
                    tb6 tb6Var = new tb6();
                    kf9 kf9Var = new kf9(eVar.getParentActivity(), null);
                    z67Var.p = kf9Var;
                    kf9Var.setAdapter(z67Var.f);
                    z67Var.p.z1();
                    z67Var.p.setLayoutManager(tb6Var);
                    z67Var.p.setOnItemClickListener(new dl4(z67Var, (byte) 13));
                    z67Var.p.setOnScrollListener(z67Var.D);
                    cke.J(z67Var.p, aje.c6, eVar.getResourceProvider());
                    z67Var.m.addView(z67Var.p, -1, -1);
                    qe3 qe3Var = new qe3();
                    qe3Var.n(350L);
                    qe3Var.o(h63.h);
                    qe3Var.C = false;
                    qe3Var.m = false;
                    z67Var.p.setItemAnimator(qe3Var);
                }
                FrameLayout frameLayout2 = z67Var.m;
                a aVar2 = this.actionBar;
                kf9 kf9Var2 = z67Var.p;
                aVar2.getClass();
                aVar2.K(kf9Var2, aje.U6, aje.m8);
                z67Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new h64(getParentActivity().getWindow(), new t6a((byte) 0));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                u6a u6aVar = new u6a(context, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new v6a(context), nqh.r(72, 80, 1));
                TextView j0 = j0(20, context, true);
                j0.setText(ki6.M0(2131745240, null));
                i0(linearLayout, null, j0, 41.8f);
                TextView j02 = j0(14, context, false);
                j02.setText(ki6.M0(2131745241, null));
                i0(linearLayout, j0, j02, 36.0f);
                TextView j03 = j0(14, context, false);
                j03.setText(ki6.M0(2131745243, null));
                i0(linearLayout, j02, j03, 35.0f);
                TextView j04 = j0(14, context, false);
                j04.setText(ki6.M0(2131745239, null));
                i0(linearLayout, j03, j04, 35.0f);
                TextView j05 = j0(14, context, true);
                j05.setText(ki6.M0(2131745242, null));
                i0(linearLayout, j04, j05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, nqh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                u6aVar.addView(frameLayout3, nqh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                v61 v61Var = new v61(getResourceProvider(), context, true);
                v61Var.f();
                v61Var.i(ki6.M0(2131745244, null), false, true);
                v61Var.setOnClickListener(new fr8(this, (byte) 26));
                u6aVar.addView(v61Var, nqh.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                tb9 tb9Var = new tb9((Object) u6aVar, (byte) 27);
                WeakHashMap weakHashMap = fef.a;
                xdf.i(u6aVar, tb9Var);
                this.fragmentView = u6aVar;
                return u6aVar;
            default:
                return super.createView(context);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        switch (this.a) {
            case 11:
                return false;
            default:
                return super.drawEdgeNavigationBar();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        switch (this.a) {
            case 2:
                return ((wx3) this.b).a.getContext();
            case 8:
                return ((y58) this.b).getContext();
            case 12:
                return ((oba) this.b).b.getContext();
            case 14:
                return ((c3b) this.b).getContext();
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
            case 11:
            case 13:
            default:
                return super.getCurrentAccount();
            case 4:
                return this.currentAccount;
            case 5:
                return ((m44) this.b).K.g1;
            case 8:
                return this.currentAccount;
            case 10:
                return this.currentAccount;
            case 12:
                return this.currentAccount;
            case 14:
                return this.currentAccount;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yw3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return yw3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                e24 e24Var = ((a24) this.b).y;
                Pattern pattern = e24.O1;
                return e24Var.b;
            case 5:
                return ((m44) this.b).K.r;
            case 10:
                return ((xt8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                e24 e24Var = ((a24) this.b).y;
                Pattern pattern = e24.O1;
                return (FrameLayout) e24Var.b;
            case 5:
                return ((m44) this.b).K.r;
            case 10:
                return ((xt8) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((hx0) this.b).d0;
            case 1:
                return ((e) this.b).getParentActivity();
            case 2:
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
                return null;
            case 3:
                return LaunchActivity.N1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            default:
                return super.getParentActivity();
            case 8:
                return nm.X(((y58) this.b).getContext());
            case 9:
                Activity X = nm.X(((bf8) this.b).getContext());
                return X == null ? LaunchActivity.N1 : X;
            case 10:
                e eVar = ((xt8) this.b).n2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 13:
                dda ddaVar = (dda) this.b;
                Activity ownerActivity = ddaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.N1;
                }
                return ownerActivity == null ? nm.X(ddaVar.getContext()) : ownerActivity;
            case 14:
                for (Context context2 = ((c3b) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        switch (this.a) {
            case 0:
                return new gw0(((hx0) this.b).e, (byte) 0);
            case 1:
                return new hr5((wie) new x73());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new gw0(((o58) this.b).K0, (byte) 1);
            case 4:
                e24 e24Var = ((a24) this.b).y;
                Pattern pattern = e24.O1;
                return e24Var.K0;
            case 5:
                return ((m44) this.b).K.d2;
            case 8:
                return ((y58) this.b).m1;
            case 9:
                return new gw0(((bf8) this.b).f0, (byte) 3);
            case 12:
                return ((oba) this.b).b.s;
            case 13:
                return ((dda) this.b).K0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new vx3(this, ((wx3) this.b).a.getContext());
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
            case 11:
                return !aje.I.o();
            default:
                return super.isLightStatusBar();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        switch (this.a) {
            case 11:
                return true;
            default:
                return super.isSupportEdgeToEdge();
        }
    }

    public final TextView j0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(aje.A6));
        if (z) {
            textView.setTypeface(nm.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(nm.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                j77 j77Var = ((z67) this.b).s;
                if (j77Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                j77Var.e(false);
                return false;
            default:
                return super.onBackPressed(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.a) {
            case 11:
                super.onFragmentDestroy();
                h64 h64Var = (h64) this.b;
                if (h64Var != null) {
                    h64Var.g();
                    break;
                }
                break;
            default:
                super.onFragmentDestroy();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        switch (this.a) {
            case 11:
                super.onPause();
                h64 h64Var = (h64) this.b;
                if (h64Var != null) {
                    h64Var.g();
                    break;
                }
                break;
            default:
                super.onPause();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        switch (this.a) {
            case 11:
                super.onResume();
                h64 h64Var = (h64) this.b;
                if (h64Var != null) {
                    h64Var.a();
                    break;
                }
                break;
            default:
                super.onResume();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        switch (this.a) {
            case 7:
                if (z && z2) {
                    ((g38) this.b).dismiss();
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
                e R = LaunchActivity.R();
                if (R == null) {
                    return false;
                }
                ai0 ai0Var = new ai0();
                ai0Var.a = true;
                R.showAsSheet(eVar, ai0Var);
                return true;
            case 9:
                qkb qkbVar = ((bf8) this.b).n0;
                if (qkbVar != null) {
                    qkbVar.L(eVar);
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
                qkb qkbVar = ((bf8) this.b).n0;
                if (qkbVar != null) {
                    qkbVar.t(dialog);
                } else if (dialog != null) {
                    dialog.show();
                }
                return dialog;
            case 10:
                dialog.show();
                return dialog;
            case 14:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw0(o58 o58Var) {
        super(null);
        this.a = (byte) 3;
        this.b = o58Var;
        this.currentAccount = o58Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw0(hx0 hx0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = hx0Var;
        this.currentAccount = hx0Var.Q;
    }
}
