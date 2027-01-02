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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sv0 extends e {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new a27(this, this, getLayoutContainer(), j);
    }

    public static void g0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i = textView != null ? textView.getPaint().getFontMetricsInt().descent : 0;
        int i2 = -textView2.getPaint().getFontMetricsInt().ascent;
        LinearLayout.LayoutParams r = f2i.r(-2, -2, 1);
        r.topMargin = (Math.round(pm.O(f)) - i) - i2;
        linearLayout.addView(textView2, r);
    }

    public static e i0(e eVar) {
        if (!(eVar instanceof ku1)) {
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
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 15) ? eVar : new sv0((Bundle) null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 11));
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                a aVar = this.actionBar;
                a27 a27Var = (a27) this.b;
                aVar.setTitle(md6.M0(a27Var.a ? 2131743787 : 2131748241, null));
                t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
                a.O();
                a.L = new m30(this, (byte) 16);
                a.setSearchFieldHint(md6.M0(2131745365, null));
                a.setVisibility(8);
                e eVar = a27Var.g;
                if (a27Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    a27Var.m = frameLayout;
                    fwe.h(eve.U6, eVar.getResourceProvider(), frameLayout);
                    fl4 b = a27Var.b();
                    a27Var.q = b;
                    a27Var.m.addView(b, -1, -1);
                    r0b c = a27Var.c();
                    a27Var.o = c;
                    a27Var.m.addView(c, -1, -1);
                    r0b a2 = a27Var.a();
                    a27Var.n = a2;
                    a27Var.m.addView(a2, f2i.c(-1.0f, -1));
                    eVar.getParentActivity();
                    h66 h66Var = new h66();
                    a89 a89Var = new a89(eVar.getParentActivity(), null);
                    a27Var.p = a89Var;
                    a89Var.setAdapter(a27Var.f);
                    a27Var.p.z1();
                    a27Var.p.setLayoutManager(h66Var);
                    a27Var.p.setOnItemClickListener(new ah4(a27Var, (byte) 13));
                    a27Var.p.setOnScrollListener(a27Var.D);
                    fwe.J(a27Var.p, eve.c6, eVar.getResourceProvider());
                    a27Var.m.addView(a27Var.p, -1, -1);
                    wb3 wb3Var = new wb3();
                    wb3Var.n(350L);
                    wb3Var.o(q33.h);
                    wb3Var.C = false;
                    wb3Var.m = false;
                    a27Var.p.setItemAnimator(wb3Var);
                }
                FrameLayout frameLayout2 = a27Var.m;
                a aVar2 = this.actionBar;
                a89 a89Var2 = a27Var.p;
                aVar2.getClass();
                aVar2.J(a89Var2, eve.U6, eve.m8);
                a27Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new s24(getParentActivity().getWindow(), new bl9((byte) 29));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                ey9 ey9Var = new ey9(context, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new fy9(context), f2i.r(72, 80, 1));
                TextView h0 = h0(20, context, true);
                h0.setText(md6.M0(2131745207, null));
                g0(linearLayout, null, h0, 41.8f);
                TextView h02 = h0(14, context, false);
                h02.setText(md6.M0(2131745208, null));
                g0(linearLayout, h0, h02, 36.0f);
                TextView h03 = h0(14, context, false);
                h03.setText(md6.M0(2131745210, null));
                g0(linearLayout, h02, h03, 35.0f);
                TextView h04 = h0(14, context, false);
                h04.setText(md6.M0(2131745206, null));
                g0(linearLayout, h03, h04, 35.0f);
                TextView h05 = h0(14, context, true);
                h05.setText(md6.M0(2131745209, null));
                g0(linearLayout, h04, h05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, f2i.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                ey9Var.addView(frameLayout3, f2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                e61 e61Var = new e61(getResourceProvider(), context, true);
                e61Var.f();
                e61Var.i(md6.M0(2131745211, null), false, true);
                e61Var.setOnClickListener(new cl8(this, (byte) 26));
                ey9Var.addView(e61Var, f2i.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                mr9 mr9Var = new mr9(ey9Var, (byte) 3);
                WeakHashMap weakHashMap = eqf.a;
                wpf.i(ey9Var, mr9Var);
                this.fragmentView = ey9Var;
                return ey9Var;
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
                return ((zu3) ((ya3) this.b).b).getContext();
            case 8:
                return ((q08) this.b).getContext();
            case 12:
                return ((i3a) ((lq8) this.b).c).getContext();
            case 14:
                return ((bta) this.b).getContext();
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
                return ((b14) this.b).K.g1;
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
    public final zt3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return zt3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                wy3 wy3Var = ((sy3) this.b).y;
                Pattern pattern = wy3.O1;
                return wy3Var.b;
            case 5:
                return ((b14) this.b).K.r;
            case 10:
                return ((sn8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                wy3 wy3Var = ((sy3) this.b).y;
                Pattern pattern = wy3.O1;
                return (FrameLayout) wy3Var.b;
            case 5:
                return ((b14) this.b).K.r;
            case 10:
                return ((sn8) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, qs5
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((sw0) this.b).d0;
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
                return pm.X(((q08) this.b).getContext());
            case 9:
                Activity X = pm.X(((f98) this.b).getContext());
                return X == null ? LaunchActivity.N1 : X;
            case 10:
                e eVar = ((sn8) this.b).n2;
                if (eVar != null) {
                    return eVar.getParentActivity();
                }
                return null;
            case 13:
                h4a h4aVar = (h4a) this.b;
                Activity ownerActivity = h4aVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.N1;
                }
                return ownerActivity == null ? pm.X(h4aVar.getContext()) : ownerActivity;
            case 14:
                for (Context context2 = ((bta) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        switch (this.a) {
            case 0:
                return new rv0(((sw0) this.b).e, (byte) 0);
            case 1:
                return new fm5((ave) new e53());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new rv0(((h08) this.b).K0, (byte) 1);
            case 4:
                wy3 wy3Var = ((sy3) this.b).y;
                Pattern pattern = wy3.O1;
                return wy3Var.K0;
            case 5:
                return ((b14) this.b).K.d2;
            case 8:
                return ((q08) this.b).m1;
            case 9:
                return new rv0(((f98) this.b).f0, (byte) 3);
            case 12:
                return ((i3a) ((lq8) this.b).c).s;
            case 13:
                return ((h4a) this.b).K0;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new wu3(this, ((zu3) ((ya3) this.b).b).getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    public final TextView h0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(eve.A6));
        if (z) {
            textView.setTypeface(pm.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(pm.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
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
                return !eve.I.o();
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
                j27 j27Var = ((a27) this.b).s;
                if (j27Var == null) {
                    return true;
                }
                if (!z) {
                    return false;
                }
                j27Var.e(false);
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
                s24 s24Var = (s24) this.b;
                if (s24Var != null) {
                    s24Var.g();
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
                s24 s24Var = (s24) this.b;
                if (s24Var != null) {
                    s24Var.g();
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
                s24 s24Var = (s24) this.b;
                if (s24Var != null) {
                    s24Var.a();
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
                    ((xx7) this.b).dismiss();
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
                th0 th0Var = new th0();
                th0Var.a = true;
                R.showAsSheet(eVar, th0Var);
                return true;
            case 9:
                v9b v9bVar = ((f98) this.b).n0;
                if (v9bVar != null) {
                    v9bVar.L(eVar);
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
                v9b v9bVar = ((f98) this.b).n0;
                if (v9bVar != null) {
                    v9bVar.t(dialog);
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
    public /* synthetic */ sv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sv0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv0(h08 h08Var) {
        super(null);
        this.a = (byte) 3;
        this.b = h08Var;
        this.currentAccount = h08Var.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv0(sw0 sw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = sw0Var;
        this.currentAccount = sw0Var.Q;
    }
}
