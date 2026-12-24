// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rua b;

    public /* synthetic */ gua(rua ruaVar, byte b) {
        this.a = b;
        this.b = ruaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                m31.u(ruaVar.getParentActivity(), ruaVar.getMessagesController().r4.D2.f);
                ruaVar.getMessagesController().A4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                ruaVar.getClass();
                ruaVar.presentFragment(new x8(3));
                break;
            case 2:
                ruaVar.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                ruaVar.getClass();
                ruaVar.presentFragment(new usc(8, null));
                break;
            case 4:
                ruaVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                ruaVar.k0();
                break;
            default:
                int i = ruaVar.U + 1;
                ruaVar.U = i;
                if (i >= 2) {
                    ruaVar.presentFragment(new pe3());
                    break;
                } else {
                    boolean z = g41.a;
                    try {
                        Toast.makeText(ruaVar.getParentActivity(), xo6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
        }
    }
}
