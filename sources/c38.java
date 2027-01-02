// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c38 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i48 b;

    public /* synthetic */ c38(i48 i48Var, byte b) {
        this.a = b;
        this.b = i48Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        i48 i48Var = this.b;
        switch (b) {
            case 0:
                if (i48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        sx2 sx2Var = new sx2(null, false);
                        sx2Var.r = new fi6(i48Var, view, (byte) 19);
                        i48Var.presentFragment(sx2Var);
                    }
                    break;
                }
                break;
            case 1:
                if (i48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i48Var.getParentActivity());
                        String M0 = md6.M0(2131746998, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{md6.M0(2131747040, null), md6.M0(2131747101, null)}, new m40(i48Var, b3));
                        alertDialog$Builder.j(md6.M0(2131752532, null), null);
                        i48Var.showDialog(bfVar);
                    }
                    break;
                }
                break;
            case 2:
                if (i48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        sx2 sx2Var2 = new sx2(null, false);
                        sx2Var2.r = new e38(i48Var, b2);
                        i48Var.presentFragment(sx2Var2);
                    }
                    break;
                }
                break;
            default:
                if (i48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        sx2 sx2Var3 = new sx2(null, false);
                        sx2Var3.r = new e38(i48Var, b3);
                        i48Var.presentFragment(sx2Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
