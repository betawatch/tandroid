// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s58 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x68 b;

    public /* synthetic */ s58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                if (x68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        sy2 sy2Var = new sy2(null, false);
                        sy2Var.r = new jk6(x68Var, view, (byte) 19);
                        x68Var.presentFragment(sy2Var);
                    }
                    break;
                }
                break;
            case 1:
                if (x68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                        String M0 = rf6.M0(2131746998, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{rf6.M0(2131747040, null), rf6.M0(2131747101, null)}, new n40(x68Var, b3));
                        alertDialog$Builder.j(rf6.M0(2131752532, null), null);
                        x68Var.showDialog(bfVar);
                    }
                    break;
                }
                break;
            case 2:
                if (x68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        sy2 sy2Var2 = new sy2(null, false);
                        sy2Var2.r = new u58(x68Var, b2);
                        x68Var.presentFragment(sy2Var2);
                    }
                    break;
                }
                break;
            default:
                if (x68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        sy2 sy2Var3 = new sy2(null, false);
                        sy2Var3.r = new u58(x68Var, b3);
                        x68Var.presentFragment(sy2Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
