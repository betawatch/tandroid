// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i7e implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i7e(Object obj, byte b) {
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
                ((a8e) obj).dismiss();
                break;
            case 1:
                rx1 rx1Var = ((qu1) obj).H;
                if (rx1Var.getMessagesController().o4.p(rx1Var.a())) {
                    rx1Var.getMessagesController().o4.M(rx1Var.a(), !r6.C(r2));
                } else {
                    i = ((e) rx1Var).currentAccount;
                    kq7.w1(i).c4.edit().putInt("dialog_show_translate_count" + rx1Var.a(), 14).commit();
                    rx1Var.showDialog(new w19((e) rx1Var, 13, false));
                }
                rx1Var.Sd(true);
                break;
            case 2:
                ((iee) obj).dismiss();
                break;
            case 3:
                g31.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 4:
                ((mwe) obj).dismiss();
                break;
            case 5:
                vye vyeVar = (vye) obj;
                if (!vyeVar.y && vyeVar.r && !vyeVar.h.b()) {
                    vyeVar.h.setProgress(0.0f);
                    vyeVar.h.d();
                    break;
                }
                break;
            case 6:
                ((k0f) obj).b(!r5.H);
                break;
            case 7:
                x0f x0fVar = ((b1f) obj).c;
                x0fVar.requestFocus();
                an.J3(x0fVar);
                break;
            case 8:
                ((xve) obj).run();
                break;
            default:
                m4f m4fVar = (m4f) obj;
                m4fVar.a.c(!r6.b(), true);
                m4fVar.c.setEnabled(m4fVar.a.b());
                m4fVar.c.animate().alpha(m4fVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
