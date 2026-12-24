// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hpc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hpc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = ((xu1) obj).H;
                if (yx1Var.getUserConfig().p() || ((chat = yx1Var.e) != null && chat.autotranslation)) {
                    yx1Var.getMessagesController().o4.L(yx1Var.a(), !r6.B(r2));
                } else {
                    i = ((e) yx1Var).currentAccount;
                    pq7.v1(i).c4.edit().putInt("dialog_show_translate_count" + yx1Var.a(), 14).commit();
                    yx1Var.showDialog(new z19((e) yx1Var, 13, false));
                }
                yx1Var.Nd(true);
                break;
            case 1:
                ((evc) obj).dismiss();
                break;
            case 2:
                m31.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 3:
                ((gdd) obj).dismiss();
                break;
            case 4:
                ofd ofdVar = (ofd) obj;
                if (!ofdVar.y && ofdVar.r && !ofdVar.h.b()) {
                    ofdVar.h.setProgress(0.0f);
                    ofdVar.h.d();
                    break;
                }
                break;
            case 5:
                ((chd) obj).b(!r5.H);
                break;
            case 6:
                ohd ohdVar = ((shd) obj).c;
                ohdVar.requestFocus();
                cn.I3(ohdVar);
                break;
            case 7:
                ((pcd) obj).run();
                break;
            default:
                fld fldVar = (fld) obj;
                fldVar.a.c(!r6.b(), true);
                fldVar.c.setEnabled(fldVar.a.b());
                fldVar.c.animate().alpha(fldVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
