// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn4 b;

    public /* synthetic */ en4(jn4 jn4Var, byte b) {
        this.a = b;
        this.b = jn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn4 jn4Var = this.b;
        boolean z = false;
        switch (b) {
            case 0:
                e Q = LaunchActivity.Q();
                jl0 jl0Var = new jl0(Q.getParentActivity(), false);
                if (Q.getFragmentView() instanceof wra) {
                    jl0Var.h1 = (wra) Q.getFragmentView();
                }
                Activity parentActivity = Q.getParentActivity();
                LinearLayout l = nf4.l(parentActivity, 1);
                TextView textView = new TextView(parentActivity);
                textView.setText("Saturation " + (jl0.i1 * 5.0f));
                int i = etb.n5;
                cub.X(textView, i, null);
                zo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((ue6.a0 ? 3 : 5) | 48);
                l.addView(textView, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                p3a p3aVar = new p3a(parentActivity);
                p3aVar.setDelegate(new t07(jl0Var, textView, (byte) 8));
                p3aVar.setReportChanges(true);
                l.addView(p3aVar, vxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView2 = new TextView(parentActivity);
                textView2.setText("Alpha " + jl0.k1);
                cub.X(textView2, i, null);
                zo8.w(textView2, 1, 16.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setGravity((ue6.a0 ? 3 : 5) | 48);
                l.addView(textView2, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                p3a p3aVar2 = new p3a(parentActivity);
                byte b2 = 10;
                p3aVar2.setDelegate(new ni2(jl0Var, textView2, z, b2));
                p3aVar2.setReportChanges(true);
                l.addView(p3aVar2, vxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText("Blur Radius");
                cub.X(textView3, i, null);
                zo8.w(textView3, 1, 16.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setGravity((ue6.a0 ? 3 : 5) | 48);
                l.addView(textView3, vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
                p3a p3aVar3 = new p3a(parentActivity);
                p3aVar3.setDelegate(new xl6(jl0Var, b2));
                p3aVar3.setReportChanges(true);
                l.addView(p3aVar3, vxe.d(-1, 38.0f, 0, 5.0f, 4.0f, 5.0f, 0.0f));
                l.addOnLayoutChangeListener(new il0(p3aVar, p3aVar3, p3aVar2));
                ScrollView scrollView = new ScrollView(parentActivity);
                scrollView.addView(l);
                jl0Var.N = scrollView;
                jl0Var.show();
                jn4Var.c(false);
                break;
            case 1:
                wja.J();
                Toast.makeText(jn4Var.getContext(), ue6.M0(wja.F0 ? 2131751575 : 2131751576, null), 0).show();
                break;
            case 2:
                ProfileActivity.m3((Activity) jn4Var.getContext(), false);
                break;
            default:
                jn4Var.n = true;
                try {
                    jn4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
