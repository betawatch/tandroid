// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm4 b;

    public /* synthetic */ cm4(hm4 hm4Var, byte b) {
        this.a = b;
        this.b = hm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hm4 hm4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                yk0 yk0Var = new yk0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof jpa) {
                    yk0Var.l1 = (jpa) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout m = ks2.m(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (yk0.m1 * 5.0f));
                int i = pqb.n5;
                nrb.X(textView, i, null);
                km8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((sc6.a0 ? 3 : 5) | 48);
                m.addView(textView, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f1a f1aVar = new f1a(parentActivity);
                f1aVar.setDelegate(new uy6((Object) yk0Var, (Object) textView, (byte) 8));
                f1aVar.setReportChanges(true);
                m.addView(f1aVar, que.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + yk0.o1);
                nrb.X(textView2, i, null);
                km8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((sc6.a0 ? 3 : 5) | 48);
                m.addView(textView2, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f1a f1aVar2 = new f1a(parentActivity);
                byte b2 = 10;
                f1aVar2.setDelegate(new th2(yk0Var, textView2, z, b2));
                f1aVar2.setReportChanges(true);
                m.addView(f1aVar2, que.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                nrb.X(textView3, i, null);
                km8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((sc6.a0 ? 3 : 5) | 48);
                m.addView(textView3, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                f1a f1aVar3 = new f1a(parentActivity);
                f1aVar3.setDelegate(new wj6(yk0Var, b2));
                f1aVar3.setReportChanges(true);
                m.addView(f1aVar3, que.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                m.addOnLayoutChangeListener(new xk0(f1aVar, f1aVar3, f1aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(m);
                yk0Var.O = scrollView;
                yk0Var.show();
                hm4Var.c(false);
                break;
            case 1:
                kha.J();
                Toast.makeText(hm4Var.getContext(), sc6.M0(kha.F0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.l3((Activity) hm4Var.getContext(), false);
                break;
            default:
                hm4Var.n = true;
                try {
                    hm4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
