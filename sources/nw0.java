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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nw0 extends e {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new rc7(this, this, getLayoutContainer(), j);
    }

    public static void h0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i = textView != null ? textView.getPaint().getFontMetricsInt().descent : 0;
        int i2 = -textView2.getPaint().getFontMetricsInt().ascent;
        LinearLayout.LayoutParams r = zdf.r(-2, -2, 1);
        r.topMargin = (Math.round(cm.O(f)) - i) - i2;
        linearLayout.addView(textView2, r);
    }

    public static e j0(e eVar) {
        if (!(eVar instanceof zw1)) {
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
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 15) ? eVar : new nw0((Bundle) null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                rc7 rc7Var = (rc7) this.b;
                aVar.setTitle(on6.M0(rc7Var.a ? 2131743956 : 2131748317, null));
                t7 a = this.actionBar.w().a(0, R.drawable.outline_header_search);
                a.N();
                a.L = new i30(this, (byte) 16);
                a.setSearchFieldHint(on6.M0(2131745440, null));
                a.setVisibility(8);
                e eVar = rc7Var.g;
                if (rc7Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    rc7Var.m = frameLayout;
                    m7c.h(j6c.U6, eVar.getResourceProvider(), frameLayout);
                    js4 b = rc7Var.b();
                    rc7Var.q = b;
                    rc7Var.m.addView(b, -1, -1);
                    rkb c = rc7Var.c();
                    rc7Var.o = c;
                    rc7Var.m.addView(c, -1, -1);
                    rkb a2 = rc7Var.a();
                    rc7Var.n = a2;
                    rc7Var.m.addView(a2, zdf.c(-1.0f, -1));
                    eVar.getParentActivity();
                    ug6 ug6Var = new ug6();
                    bn9 bn9Var = new bn9(eVar.getParentActivity(), null);
                    rc7Var.p = bn9Var;
                    bn9Var.setAdapter(rc7Var.f);
                    rc7Var.p.y1();
                    rc7Var.p.setLayoutManager(ug6Var);
                    rc7Var.p.setOnItemClickListener(new qo4(rc7Var, (byte) 12));
                    rc7Var.p.setOnScrollListener(rc7Var.D);
                    m7c.J(rc7Var.p, j6c.c6, eVar.getResourceProvider());
                    rc7Var.m.addView(rc7Var.p, -1, -1);
                    pg3 pg3Var = new pg3();
                    pg3Var.n(350L);
                    pg3Var.o(i83.h);
                    pg3Var.C = false;
                    pg3Var.m = false;
                    rc7Var.p.setItemAnimator(pg3Var);
                }
                FrameLayout frameLayout2 = rc7Var.m;
                a aVar2 = this.actionBar;
                bn9 bn9Var2 = rc7Var.p;
                aVar2.getClass();
                aVar2.H(bn9Var2, j6c.U6, j6c.m8);
                rc7Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new w84(getParentActivity().getWindow(), new ffa((byte) 0));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                gfa gfaVar = new gfa(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new hfa(context), zdf.r(72, 80, 1));
                TextView i0 = i0(20, context, true);
                i0.setText(on6.M0(2131745282, null));
                h0(linearLayout, null, i0, 41.8f);
                TextView i02 = i0(14, context, false);
                i02.setText(on6.M0(2131745283, null));
                h0(linearLayout, i0, i02, 36.0f);
                TextView i03 = i0(14, context, false);
                i03.setText(on6.M0(2131745285, null));
                h0(linearLayout, i02, i03, 35.0f);
                TextView i04 = i0(14, context, false);
                i04.setText(on6.M0(2131745281, null));
                h0(linearLayout, i03, i04, 35.0f);
                TextView i05 = i0(14, context, true);
                i05.setText(on6.M0(2131745284, null));
                h0(linearLayout, i04, i05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, zdf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                gfaVar.addView(frameLayout3, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                f71 f71Var = new f71(getResourceProvider(), context, true);
                f71Var.f();
                f71Var.i(on6.M0(2131745286, null), false, true);
                f71Var.setOnClickListener(new b19(this, (byte) 24));
                gfaVar.addView(f71Var, zdf.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                dp9 dp9Var = new dp9((Object) gfaVar, (byte) 25);
                WeakHashMap weakHashMap = c2d.a;
                u1d.i(gfaVar, dp9Var);
                this.fragmentView = gfaVar;
                return gfaVar;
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
                return ((vz3) this.b).a.getContext();
            case 8:
                return ((ic8) this.b).getContext();
            case 12:
                return ((fka) this.b).b.getContext();
            case 14:
                return ((pcb) this.b).getContext();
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
                return ((a74) this.b).K.g1;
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
    public final xy3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return xy3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                h44 h44Var = ((d44) this.b).y;
                Pattern pattern = h44.O1;
                return h44Var.b;
            case 5:
                return ((a74) this.b).K.r;
            case 10:
                return ((z09) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                h44 h44Var = ((d44) this.b).y;
                Pattern pattern = h44.O1;
                return (FrameLayout) h44Var.b;
            case 5:
                return ((a74) this.b).K.r;
            case 10:
                return ((z09) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, n26
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((nx0) this.b).d0;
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
                return LaunchActivity.L1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            default:
                return super.getParentActivity();
            case 8:
                return cm.X(((ic8) this.b).getContext());
            case 9:
                Activity X = cm.X(((xl8) this.b).getContext());
                return X == null ? LaunchActivity.L1 : X;
            case 10:
                e eVar = ((z09) this.b).n2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 13:
                wla wlaVar = (wla) this.b;
                Activity ownerActivity = wlaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.L1;
                }
                return ownerActivity == null ? cm.X(wlaVar.getContext()) : ownerActivity;
            case 14:
                for (Context context2 = ((pcb) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f6c getResourceProvider() {
        switch (this.a) {
            case 0:
                return new mw0(((nx0) this.b).e, (byte) 0);
            case 1:
                return new yv5((f6c) new y93());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new mw0(((xb8) this.b).K0, (byte) 1);
            case 4:
                h44 h44Var = ((d44) this.b).y;
                Pattern pattern = h44.O1;
                return h44Var.K0;
            case 5:
                return ((a74) this.b).K.d2;
            case 8:
                return ((ic8) this.b).k1;
            case 9:
                return new mw0(((xl8) this.b).f0, (byte) 3);
            case 12:
                return ((fka) this.b).b.s;
            case 13:
                return ((wla) this.b).K0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new uz3(this, ((vz3) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    public final TextView i0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(j6c.A6));
        if (z) {
            textView.setTypeface(cm.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(cm.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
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
                return !j6c.I.o();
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                bd7 bd7Var = ((rc7) this.b).s;
                if (bd7Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                bd7Var.e(false);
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
                w84 w84Var = (w84) this.b;
                if (w84Var != null) {
                    w84Var.h();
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
                w84 w84Var = (w84) this.b;
                if (w84Var != null) {
                    w84Var.h();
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
                w84 w84Var = (w84) this.b;
                if (w84Var != null) {
                    w84Var.a();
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
                    ((m98) this.b).dismiss();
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
                vh0 vh0Var = new vh0();
                vh0Var.a = true;
                Q.showAsSheet(eVar, vh0Var);
                return true;
            case 9:
                kub kubVar = ((xl8) this.b).n0;
                if (kubVar != null) {
                    kubVar.L(eVar);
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
                kub kubVar = ((xl8) this.b).n0;
                if (kubVar != null) {
                    kubVar.t(dialog);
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
    public /* synthetic */ nw0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nw0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw0(xb8 xb8Var) {
        super(null);
        this.a = (byte) 3;
        this.b = xb8Var;
        this.currentAccount = xb8Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw0(nx0 nx0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = nx0Var;
        this.currentAccount = nx0Var.Q;
    }
}
