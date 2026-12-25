// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gta implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rta b;

    public /* synthetic */ gta(rta rtaVar, byte b) {
        this.a = b;
        this.b = rtaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rta rtaVar = this.b;
        switch (b) {
            case 0:
                k31.u(rtaVar.getParentActivity(), rtaVar.getMessagesController().r4.D2.f);
                rtaVar.getMessagesController().B4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                rtaVar.getClass();
                rtaVar.presentFragment(new x8(3));
                break;
            case 2:
                rtaVar.getMessagesController().B4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                rtaVar.getClass();
                rtaVar.presentFragment(new lrc(8, null));
                break;
            case 4:
                rtaVar.getMessagesController().B4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                rtaVar.k0();
                break;
            default:
                int i = rtaVar.U + 1;
                rtaVar.U = i;
                if (i >= 2) {
                    rtaVar.presentFragment(new ne3());
                    break;
                } else {
                    boolean z = e41.a;
                    try {
                        Toast.makeText(rtaVar.getParentActivity(), uo6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
        }
    }
}
