// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb8 b;

    public /* synthetic */ ba8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                if (jb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        y03 y03Var = new y03(null, false);
                        y03Var.r = new yo6(jb8Var, view, (byte) 17);
                        jb8Var.presentFragment(y03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (jb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb8Var.getParentActivity());
                        String M0 = wi6.M0(2131747059, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{wi6.M0(2131747101, null), wi6.M0(2131747162, null)}, new y30(jb8Var, b3));
                        alertDialog$Builder.j(wi6.M0(2131752564, null), null);
                        jb8Var.showDialog(deVar);
                    }
                    break;
                }
                break;
            case 2:
                if (jb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        y03 y03Var2 = new y03(null, false);
                        y03Var2.r = new ca8(jb8Var, b2);
                        jb8Var.presentFragment(y03Var2);
                    }
                    break;
                }
                break;
            default:
                if (jb8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        y03 y03Var3 = new y03(null, false);
                        y03Var3.r = new ca8(jb8Var, b3);
                        jb8Var.presentFragment(y03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
