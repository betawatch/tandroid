// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k68 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r78 b;

    public /* synthetic */ k68(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                if (r78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        m03 m03Var = new m03(null, false);
                        m03Var.r = new ir6(r78Var, view, (byte) 14);
                        r78Var.presentFragment(m03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (r78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
                        String M0 = fg6.M0(2131747141, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{fg6.M0(2131747183, null), fg6.M0(2131747244, null)}, new u30(r78Var, b3));
                        alertDialog$Builder.j(fg6.M0(2131752563, null), null);
                        r78Var.showDialog(wdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (r78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        m03 m03Var2 = new m03(null, false);
                        m03Var2.r = new l68(r78Var, b2);
                        r78Var.presentFragment(m03Var2);
                    }
                    break;
                }
                break;
            default:
                if (r78Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        m03 m03Var3 = new m03(null, false);
                        m03Var3.r = new l68(r78Var, b3);
                        r78Var.presentFragment(m03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
