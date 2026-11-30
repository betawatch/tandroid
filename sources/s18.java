// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z28 b;

    public /* synthetic */ s18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                if (z28Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        ty2 ty2Var = new ty2(null, false);
                        ty2Var.r = new wn6(z28Var, view, (byte) 14);
                        z28Var.presentFragment(ty2Var);
                    }
                    break;
                }
                break;
            case 1:
                if (z28Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z28Var.getParentActivity());
                        String M0 = sc6.M0(2131747185, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{sc6.M0(2131747227, null), sc6.M0(2131747288, null)}, new r20(z28Var, b3));
                        alertDialog$Builder.j(sc6.M0(2131752562, null), null);
                        z28Var.showDialog(hdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (z28Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        ty2 ty2Var2 = new ty2(null, false);
                        ty2Var2.r = new t18(z28Var, b2);
                        z28Var.presentFragment(ty2Var2);
                    }
                    break;
                }
                break;
            default:
                if (z28Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        ty2 ty2Var3 = new ty2(null, false);
                        ty2Var3.r = new t18(z28Var, b3);
                        z28Var.presentFragment(ty2Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
