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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lx0 extends e {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new pd7(this, this, getLayoutContainer(), j);
    }

    public static void h0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i = textView != null ? textView.getPaint().getFontMetricsInt().descent : 0;
        int i2 = -textView2.getPaint().getFontMetricsInt().ascent;
        LinearLayout.LayoutParams r = eff.r(-2, -2, 1);
        r.topMargin = (Math.round(cn.O(f)) - i) - i2;
        linearLayout.addView(textView2, r);
    }

    public static e j0(e eVar) {
        if (!(eVar instanceof wx1)) {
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
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 15) ? eVar : new lx0((Bundle) null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 9));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                pd7 pd7Var = (pd7) this.b;
                aVar.setTitle(uo6.M0(pd7Var.a ? 2131743885 : 2131748274, null));
                t7 a = this.actionBar.z().a(0, R.drawable.outline_header_search);
                a.N();
                a.L = new j40(this, (byte) 16);
                a.setSearchFieldHint(uo6.M0(2131745398, null));
                a.setVisibility(8);
                e eVar = pd7Var.g;
                if (pd7Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    pd7Var.m = frameLayout;
                    f8c.h(d7c.U6, eVar.getResourceProvider(), frameLayout);
                    nt4 b = pd7Var.b();
                    pd7Var.q = b;
                    pd7Var.m.addView(b, -1, -1);
                    plb c = pd7Var.c();
                    pd7Var.o = c;
                    pd7Var.m.addView(c, -1, -1);
                    plb a2 = pd7Var.a();
                    pd7Var.n = a2;
                    pd7Var.m.addView(a2, eff.c(-1.0f, -1));
                    eVar.getParentActivity();
                    bi6 bi6Var = new bi6();
                    un9 un9Var = new un9(eVar.getParentActivity(), null);
                    pd7Var.p = un9Var;
                    un9Var.setAdapter(pd7Var.f);
                    pd7Var.p.z1();
                    pd7Var.p.setLayoutManager(bi6Var);
                    pd7Var.p.setOnItemClickListener(new cp4(pd7Var, (byte) 13));
                    pd7Var.p.setOnScrollListener(pd7Var.D);
                    f8c.J(pd7Var.p, d7c.c6, eVar.getResourceProvider());
                    pd7Var.m.addView(pd7Var.p, -1, -1);
                    rh3 rh3Var = new rh3();
                    rh3Var.n(350L);
                    rh3Var.o(k93.h);
                    rh3Var.C = false;
                    rh3Var.m = false;
                    pd7Var.p.setItemAnimator(rh3Var);
                }
                FrameLayout frameLayout2 = pd7Var.m;
                a aVar2 = this.actionBar;
                un9 un9Var2 = pd7Var.p;
                aVar2.getClass();
                aVar2.K(un9Var2, d7c.U6, d7c.m8);
                pd7Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new ba4(getParentActivity().getWindow(), new wfa((byte) 0));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                xfa xfaVar = new xfa(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new yfa(context), eff.r(72, 80, 1));
                TextView i0 = i0(20, context, true);
                i0.setText(uo6.M0(2131745240, null));
                h0(linearLayout, null, i0, 41.8f);
                TextView i02 = i0(14, context, false);
                i02.setText(uo6.M0(2131745241, null));
                h0(linearLayout, i0, i02, 36.0f);
                TextView i03 = i0(14, context, false);
                i03.setText(uo6.M0(2131745243, null));
                h0(linearLayout, i02, i03, 35.0f);
                TextView i04 = i0(14, context, false);
                i04.setText(uo6.M0(2131745239, null));
                h0(linearLayout, i03, i04, 35.0f);
                TextView i05 = i0(14, context, true);
                i05.setText(uo6.M0(2131745242, null));
                h0(linearLayout, i04, i05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, eff.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                xfaVar.addView(frameLayout3, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                d81 d81Var = new d81(getResourceProvider(), context, true);
                d81Var.f();
                d81Var.i(uo6.M0(2131745244, null), false, true);
                d81Var.setOnClickListener(new uy8(this, (byte) 26));
                xfaVar.addView(d81Var, eff.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                zj9 zj9Var = new zj9((Object) xfaVar, (byte) 27);
                WeakHashMap weakHashMap = b3d.a;
                t2d.i(xfaVar, zj9Var);
                this.fragmentView = xfaVar;
                return xfaVar;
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
                return ((b14) this.b).a.getContext();
            case 8:
                return ((xc8) this.b).getContext();
            case 12:
                return ((xka) this.b).b.getContext();
            case 14:
                return ((ndb) this.b).getContext();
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
                return ((f84) this.b).K.g1;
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
    public final d04 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return d04.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                m54 m54Var = ((i54) this.b).y;
                Pattern pattern = m54.O1;
                return m54Var.b;
            case 5:
                return ((f84) this.b).K.r;
            case 10:
                return ((n19) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                m54 m54Var = ((i54) this.b).y;
                Pattern pattern = m54.O1;
                return (FrameLayout) m54Var.b;
            case 5:
                return ((f84) this.b).K.r;
            case 10:
                return ((n19) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((ly0) this.b).d0;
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
                return cn.X(((xc8) this.b).getContext());
            case 9:
                Activity X = cn.X(((jm8) this.b).getContext());
                return X == null ? LaunchActivity.N1 : X;
            case 10:
                e eVar = ((n19) this.b).n2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 13:
                nma nmaVar = (nma) this.b;
                Activity ownerActivity = nmaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.N1;
                }
                return ownerActivity == null ? cn.X(nmaVar.getContext()) : ownerActivity;
            case 14:
                for (Context context2 = ((ndb) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final z6c getResourceProvider() {
        switch (this.a) {
            case 0:
                return new kx0(((ly0) this.b).e, (byte) 0);
            case 1:
                return new bx5((z6c) new ab3());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new kx0(((nc8) this.b).K0, (byte) 1);
            case 4:
                m54 m54Var = ((i54) this.b).y;
                Pattern pattern = m54.O1;
                return m54Var.K0;
            case 5:
                return ((f84) this.b).K.d2;
            case 8:
                return ((xc8) this.b).m1;
            case 9:
                return new kx0(((jm8) this.b).f0, (byte) 3);
            case 12:
                return ((xka) this.b).b.s;
            case 13:
                return ((nma) this.b).K0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new a14(this, ((b14) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    public final TextView i0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(d7c.A6));
        if (z) {
            textView.setTypeface(cn.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(cn.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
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
                return !d7c.I.o();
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
                ae7 ae7Var = ((pd7) this.b).s;
                if (ae7Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                ae7Var.e(false);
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
                ba4 ba4Var = (ba4) this.b;
                if (ba4Var != null) {
                    ba4Var.h();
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
                ba4 ba4Var = (ba4) this.b;
                if (ba4Var != null) {
                    ba4Var.h();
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
                ba4 ba4Var = (ba4) this.b;
                if (ba4Var != null) {
                    ba4Var.a();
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
                    ((ea8) this.b).dismiss();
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
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                R.showAsSheet(eVar, wi0Var);
                return true;
            case 9:
                nvb nvbVar = ((jm8) this.b).n0;
                if (nvbVar != null) {
                    nvbVar.L(eVar);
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
                nvb nvbVar = ((jm8) this.b).n0;
                if (nvbVar != null) {
                    nvbVar.t(dialog);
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
    public /* synthetic */ lx0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lx0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx0(nc8 nc8Var) {
        super(null);
        this.a = (byte) 3;
        this.b = nc8Var;
        this.currentAccount = nc8Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx0(ly0 ly0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = ly0Var;
        this.currentAccount = ly0Var.Q;
    }
}
