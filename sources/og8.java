// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og8 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh8 b;

    public /* synthetic */ og8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                if (wh8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        i33 i33Var = new i33(null, false);
                        i33Var.r = new wu6(wh8Var, view, (byte) 18);
                        wh8Var.presentFragment(i33Var);
                    }
                    break;
                }
                break;
            case 1:
                if (wh8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh8Var.getParentActivity());
                        String M0 = xo6.M0(2131747028, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        alertDialog$Builder.e(new CharSequence[]{xo6.M0(2131747070, null), xo6.M0(2131747131, null)}, new j50(wh8Var, b3));
                        alertDialog$Builder.j(xo6.M0(2131752532, null), null);
                        wh8Var.showDialog(efVar);
                    }
                    break;
                }
                break;
            case 2:
                if (wh8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        i33 i33Var2 = new i33(null, false);
                        i33Var2.r = new pg8(wh8Var, b2);
                        wh8Var.presentFragment(i33Var2);
                    }
                    break;
                }
                break;
            default:
                if (wh8Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        i33 i33Var3 = new i33(null, false);
                        i33Var3.r = new pg8(wh8Var, b3);
                        wh8Var.presentFragment(i33Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
