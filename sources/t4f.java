// default package

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t4f implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t4f(Object obj, byte b) {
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
                ((u4f) obj).b.getImageReceiver().u0(false);
                break;
            case 1:
                ((qaf) obj).dismiss();
                break;
            case 2:
                ku1 ku1Var = ((zr1) obj).H;
                if (ku1Var.getMessagesController().o4.s(ku1Var.a())) {
                    ku1Var.getMessagesController().o4.U(ku1Var.a(), !r6.F(r2));
                } else {
                    i = ((e) ku1Var).currentAccount;
                    rd7.w1(i).c4.edit().putInt("dialog_show_translate_count" + ku1Var.a(), 14).commit();
                    ku1Var.showDialog(new gn8((e) ku1Var, 13, false));
                }
                ku1Var.Ud(true);
                break;
            case 3:
                ((tgf) obj).dismiss();
                break;
            case 4:
                ((rc8) ((rlf) obj).g).a(null);
                break;
            case 5:
                i4h.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 6:
                ((r71) obj).dismiss();
                break;
            case 7:
                x0g x0gVar = (x0g) obj;
                if (!x0gVar.y && x0gVar.r && !x0gVar.h.b()) {
                    x0gVar.h.setProgress(0.0f);
                    x0gVar.h.d();
                    break;
                }
                break;
            case 8:
                ((l2g) obj).b(!r5.H);
                break;
            case 9:
                w2g w2gVar = ((a3g) obj).c;
                w2gVar.requestFocus();
                pm.J3(w2gVar);
                break;
            case 10:
                ((eyf) obj).run();
                break;
            default:
                mlf mlfVar = (mlf) obj;
                ((gg2) mlfVar.b).c(!r6.b(), true);
                ((TextView) mlfVar.d).setEnabled(((gg2) mlfVar.b).b());
                ((TextView) mlfVar.d).animate().alpha(((gg2) mlfVar.b).b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
