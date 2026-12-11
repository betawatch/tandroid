// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e78 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ e78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                if (m88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        o03 o03Var = new o03(null, false);
                        o03Var.r = new ms6(m88Var, view, (byte) 15);
                        m88Var.presentFragment(o03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (m88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m88Var.getParentActivity());
                        String M0 = jh6.M0(2131747124, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{jh6.M0(2131747166, null), jh6.M0(2131747227, null)}, new y30(m88Var, b3));
                        alertDialog$Builder.j(jh6.M0(2131752564, null), null);
                        m88Var.showDialog(ceVar);
                    }
                    break;
                }
                break;
            case 2:
                if (m88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        o03 o03Var2 = new o03(null, false);
                        o03Var2.r = new f78(m88Var, b2);
                        m88Var.presentFragment(o03Var2);
                    }
                    break;
                }
                break;
            default:
                if (m88Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        o03 o03Var3 = new o03(null, false);
                        o03Var3.r = new f78(m88Var, b3);
                        m88Var.presentFragment(o03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
