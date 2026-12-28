// default package

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kye implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kye(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yye) obj).dismiss();
                break;
            case 1:
                yv1 yv1Var = ((ct1) obj).H;
                if (yv1Var.getMessagesController().o4.p(yv1Var.a())) {
                    yv1Var.getMessagesController().o4.M(yv1Var.a(), !r6.C(r2));
                } else {
                    i = ((e) yv1Var).currentAccount;
                    gj7.w1(i).c4.edit().putInt("dialog_show_translate_count" + yv1Var.a(), 14).commit();
                    yv1Var.showDialog(new lt8((e) yv1Var, 13, false));
                }
                yv1Var.Sd(true);
                break;
            case 2:
                ((a5f) obj).dismiss();
                break;
            case 3:
                e21.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 4:
                ((zmf) obj).dismiss();
                break;
            case 5:
                hpf hpfVar = (hpf) obj;
                if (!hpfVar.y && hpfVar.r && !hpfVar.h.b()) {
                    hpfVar.h.setProgress(0.0f);
                    hpfVar.h.d();
                    break;
                }
                break;
            case 6:
                ((xqf) obj).b(!r5.H);
                break;
            case 7:
                irf irfVar = ((mrf) obj).c;
                irfVar.requestFocus();
                nm.J3(irfVar);
                break;
            case 8:
                ((kmf) obj).run();
                break;
            default:
                wa7 wa7Var = (wa7) obj;
                ((ni2) wa7Var.b).c(!r6.b(), true);
                ((TextView) wa7Var.d).setEnabled(((ni2) wa7Var.b).b());
                ((TextView) wa7Var.d).animate().alpha(((ni2) wa7Var.b).b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
