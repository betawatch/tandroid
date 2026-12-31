// default package

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p4f implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p4f(Object obj, byte b) {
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
                ((q4f) obj).b.getImageReceiver().u0(false);
                break;
            case 1:
                ((paf) obj).dismiss();
                break;
            case 2:
                wu1 wu1Var = ((hs1) obj).H;
                if (wu1Var.getMessagesController().o4.s(wu1Var.a())) {
                    wu1Var.getMessagesController().o4.U(wu1Var.a(), !r6.F(r2));
                } else {
                    i = ((e) wu1Var).currentAccount;
                    gg7.w1(i).c4.edit().putInt("dialog_show_translate_count" + wu1Var.a(), 14).commit();
                    wu1Var.showDialog(new gq8((e) wu1Var, 13, false));
                }
                wu1Var.Ud(true);
                break;
            case 3:
                ((ugf) obj).dismiss();
                break;
            case 4:
                ((kf8) ((rlf) obj).g).a(null);
                break;
            case 5:
                j4h.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 6:
                ((x71) obj).dismiss();
                break;
            case 7:
                b1g b1gVar = (b1g) obj;
                if (!b1gVar.y && b1gVar.r && !b1gVar.h.b()) {
                    b1gVar.h.setProgress(0.0f);
                    b1gVar.h.d();
                    break;
                }
                break;
            case 8:
                ((o2g) obj).b(!r5.H);
                break;
            case 9:
                z2g z2gVar = ((d3g) obj).c;
                z2gVar.requestFocus();
                pm.J3(z2gVar);
                break;
            case 10:
                ((hyf) obj).run();
                break;
            default:
                qqf qqfVar = (qqf) obj;
                ((bh2) qqfVar.b).c(!r6.b(), true);
                ((TextView) qqfVar.d).setEnabled(((bh2) qqfVar.b).b());
                ((TextView) qqfVar.d).animate().alpha(((bh2) qqfVar.b).b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
