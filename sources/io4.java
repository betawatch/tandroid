// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no4 b;

    public /* synthetic */ io4(no4 no4Var, byte b) {
        this.a = b;
        this.b = no4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        no4 no4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                wl0 wl0Var = new wl0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof bua) {
                    wl0Var.h1 = (bua) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = tg4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (wl0.i1 * 5.0f));
                int i = lvb.n5;
                jwb.X(textView, i, null);
                xq8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((ag6.a0 ? 3 : 5) | 48);
                l.addView(textView, j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n5a n5aVar = new n5a(parentActivity);
                n5aVar.setDelegate(new y17(wl0Var, textView, (byte) 8));
                n5aVar.setReportChanges(true);
                l.addView(n5aVar, j0f.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + wl0.k1);
                jwb.X(textView2, i, null);
                xq8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((ag6.a0 ? 3 : 5) | 48);
                l.addView(textView2, j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n5a n5aVar2 = new n5a(parentActivity);
                n5aVar2.setDelegate(new aj2(wl0Var, textView2, z, (byte) 10));
                n5aVar2.setReportChanges(true);
                l.addView(n5aVar2, j0f.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                jwb.X(textView3, i, null);
                xq8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((ag6.a0 ? 3 : 5) | 48);
                l.addView(textView3, j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n5a n5aVar3 = new n5a(parentActivity);
                n5aVar3.setDelegate(new ng9(wl0Var, (byte) 11));
                n5aVar3.setReportChanges(true);
                l.addView(n5aVar3, j0f.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new vl0(n5aVar, n5aVar3, n5aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                wl0Var.N = scrollView;
                wl0Var.show();
                no4Var.c(false);
                break;
            case 1:
                tla.J();
                Toast.makeText(no4Var.getContext(), ag6.M0(tla.E0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.m3((Activity) no4Var.getContext(), false);
                break;
            default:
                no4Var.n = true;
                try {
                    no4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
