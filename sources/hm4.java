// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm4 b;

    public /* synthetic */ hm4(mm4 mm4Var, byte b) {
        this.a = b;
        this.b = mm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm4 mm4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                yk0 yk0Var = new yk0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof rqa) {
                    yk0Var.l1 = (rqa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = se4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (yk0.m1 * 5.0f));
                int i = xrb.n5;
                vsb.X(textView, i, null);
                tn8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((xd6.a0 ? 3 : 5) | 48);
                l.addView(textView, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                m2a m2aVar = new m2a(parentActivity);
                m2aVar.setDelegate(new vz6((Object) yk0Var, (Object) textView, (byte) 8));
                m2aVar.setReportChanges(true);
                l.addView(m2aVar, rwe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + yk0.o1);
                vsb.X(textView2, i, null);
                tn8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((xd6.a0 ? 3 : 5) | 48);
                l.addView(textView2, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                m2a m2aVar2 = new m2a(parentActivity);
                m2aVar2.setDelegate(new uh2(yk0Var, textView2, z, (byte) 10));
                m2aVar2.setReportChanges(true);
                l.addView(m2aVar2, rwe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                vsb.X(textView3, i, null);
                tn8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((xd6.a0 ? 3 : 5) | 48);
                l.addView(textView3, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                m2a m2aVar3 = new m2a(parentActivity);
                m2aVar3.setDelegate(new al6(yk0Var, (byte) 9));
                m2aVar3.setReportChanges(true);
                l.addView(m2aVar3, rwe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new xk0(m2aVar, m2aVar3, m2aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                yk0Var.O = scrollView;
                yk0Var.show();
                mm4Var.c(false);
                break;
            case 1:
                qia.J();
                Toast.makeText(mm4Var.getContext(), xd6.M0(qia.F0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.l3((Activity) mm4Var.getContext(), false);
                break;
            default:
                mm4Var.n = true;
                try {
                    mm4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
