// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm4 b;

    public /* synthetic */ km4(pm4 pm4Var, byte b) {
        this.a = b;
        this.b = pm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pm4 pm4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                yl0 yl0Var = new yl0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof rpa) {
                    yl0Var.l1 = (rpa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = ht2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (yl0.m1 * 5.0f));
                int i = brb.n5;
                asb.X(textView, i, null);
                um8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((nd6.a0 ? 3 : 5) | 48);
                m.addView(textView, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n1a n1aVar = new n1a(parentActivity);
                n1aVar.setDelegate(new si2(yl0Var, textView, z, (byte) 10));
                n1aVar.setReportChanges(true);
                m.addView(n1aVar, dve.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + yl0.o1);
                asb.X(textView2, i, null);
                um8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((nd6.a0 ? 3 : 5) | 48);
                m.addView(textView2, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n1a n1aVar2 = new n1a(parentActivity);
                byte b2 = 9;
                n1aVar2.setDelegate(new nz6(yl0Var, textView2, z, b2));
                n1aVar2.setReportChanges(true);
                m.addView(n1aVar2, dve.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                asb.X(textView3, i, null);
                um8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((nd6.a0 ? 3 : 5) | 48);
                m.addView(textView3, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                n1a n1aVar3 = new n1a(parentActivity);
                n1aVar3.setDelegate(new rk6(yl0Var, b2));
                n1aVar3.setReportChanges(true);
                m.addView(n1aVar3, dve.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new xl0(n1aVar, n1aVar3, n1aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                yl0Var.O = scrollView;
                yl0Var.show();
                pm4Var.c(false);
                break;
            case 1:
                rha.J();
                Toast.makeText(pm4Var.getContext(), nd6.M0(rha.F0 ? 2131751551 : 2131751552, null), 0).show();
                break;
            case 2:
                ProfileActivity.p3((Activity) pm4Var.getContext(), false);
                break;
            default:
                pm4Var.n = true;
                try {
                    pm4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
