// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn4 b;

    public /* synthetic */ fn4(kn4 kn4Var, byte b) {
        this.a = b;
        this.b = kn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kn4 kn4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                jl0 jl0Var = new jl0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof vra) {
                    jl0Var.h1 = (vra) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = of4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (jl0.i1 * 5.0f));
                int i = ctb.n5;
                aub.X(textView, i, null);
                yo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((ve6.a0 ? 3 : 5) | 48);
                l.addView(textView, uxe.d(-2, -1.0f, (ve6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                o3a o3aVar = new o3a(parentActivity);
                o3aVar.setDelegate(new u07(jl0Var, textView, (byte) 8));
                o3aVar.setReportChanges(true);
                l.addView(o3aVar, uxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + jl0.k1);
                aub.X(textView2, i, null);
                yo8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((ve6.a0 ? 3 : 5) | 48);
                l.addView(textView2, uxe.d(-2, -1.0f, (ve6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                o3a o3aVar2 = new o3a(parentActivity);
                byte b2 = 10;
                o3aVar2.setDelegate(new ni2(jl0Var, textView2, z, b2));
                o3aVar2.setReportChanges(true);
                l.addView(o3aVar2, uxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                aub.X(textView3, i, null);
                yo8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((ve6.a0 ? 3 : 5) | 48);
                l.addView(textView3, uxe.d(-2, -1.0f, (ve6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                o3a o3aVar3 = new o3a(parentActivity);
                o3aVar3.setDelegate(new yl6(jl0Var, b2));
                o3aVar3.setReportChanges(true);
                l.addView(o3aVar3, uxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new il0(o3aVar, o3aVar3, o3aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                jl0Var.N = scrollView;
                jl0Var.show();
                kn4Var.c(false);
                break;
            case 1:
                vja.J();
                Toast.makeText(kn4Var.getContext(), ve6.M0(vja.F0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.l3((Activity) kn4Var.getContext(), false);
                break;
            default:
                kn4Var.n = true;
                try {
                    kn4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
