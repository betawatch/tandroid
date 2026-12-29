// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kla implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ula b;

    public /* synthetic */ kla(ula ulaVar, byte b) {
        this.a = b;
        this.b = ulaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ula ulaVar = this.b;
        switch (b) {
            case 0:
                f21.u(ulaVar.getParentActivity(), (String) ulaVar.getMessagesController().r4.G2.g);
                ulaVar.getMessagesController().A4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                ulaVar.getClass();
                ulaVar.presentFragment(new v8(3));
                break;
            case 2:
                ulaVar.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                ulaVar.getClass();
                ulaVar.presentFragment(new i6f(8, null));
                break;
            case 4:
                ulaVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                ulaVar.l0();
                break;
            default:
                int i = ulaVar.U + 1;
                ulaVar.U = i;
                if (i >= 2) {
                    ulaVar.presentFragment(new lb3());
                    break;
                } else {
                    boolean z = z21.a;
                    try {
                        Toast.makeText(ulaVar.getParentActivity(), fj6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
        }
    }
}
