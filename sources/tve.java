// default package

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tve implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tve(Object obj, byte b) {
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
                ((uve) obj).b.getImageReceiver().u0(false);
                break;
            case 1:
                ((h2f) obj).dismiss();
                break;
            case 2:
                yv1 yv1Var = ((et1) obj).H;
                if (yv1Var.getMessagesController().o4.s(yv1Var.a())) {
                    yv1Var.getMessagesController().o4.U(yv1Var.a(), !r6.F(r2));
                } else {
                    i = ((e) yv1Var).currentAccount;
                    mk7.w1(i).c4.edit().putInt("dialog_show_translate_count" + yv1Var.a(), 14).commit();
                    yv1Var.showDialog(new dv8((e) yv1Var, 13, false));
                }
                yv1Var.Ud(true);
                break;
            case 3:
                ((r8f) obj).dismiss();
                break;
            case 4:
                ((fk8) ((odf) obj).g).a(null);
                break;
            case 5:
                f21.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 6:
                ((tqf) obj).dismiss();
                break;
            case 7:
                btf btfVar = (btf) obj;
                if (!btfVar.y && btfVar.r && !btfVar.h.b()) {
                    btfVar.h.setProgress(0.0f);
                    btfVar.h.d();
                    break;
                }
                break;
            case 8:
                ((quf) obj).b(!r5.H);
                break;
            case 9:
                bvf bvfVar = ((fvf) obj).c;
                bvfVar.requestFocus();
                nm.J3(bvfVar);
                break;
            case 10:
                ((eqf) obj).run();
                break;
            default:
                cc7 cc7Var = (cc7) obj;
                ((oi2) cc7Var.b).c(!r6.b(), true);
                ((TextView) cc7Var.d).setEnabled(((oi2) cc7Var.b).b());
                ((TextView) cc7Var.d).animate().alpha(((oi2) cc7Var.b).b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
