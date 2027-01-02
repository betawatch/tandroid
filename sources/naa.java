// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class naa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xaa b;

    public /* synthetic */ naa(xaa xaaVar, byte b) {
        this.a = b;
        this.b = xaaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xaa xaaVar = this.b;
        switch (b) {
            case 0:
                i4h.u(xaaVar.getParentActivity(), (String) xaaVar.getMessagesController().r4.G2.g);
                xaaVar.getMessagesController().A4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                xaaVar.getClass();
                xaaVar.presentFragment(new x8(3));
                break;
            case 2:
                xaaVar.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                xaaVar.getClass();
                xaaVar.presentFragment(new mef(8, null));
                break;
            case 4:
                xaaVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                xaaVar.j0();
                break;
            default:
                int i = xaaVar.U + 1;
                xaaVar.U = i;
                if (i >= 2) {
                    xaaVar.presentFragment(new r83());
                    break;
                } else {
                    boolean z = i21.a;
                    try {
                        Toast.makeText(xaaVar.getParentActivity(), md6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
        }
    }
}
