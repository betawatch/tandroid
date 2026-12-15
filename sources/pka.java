// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zka b;

    public /* synthetic */ pka(zka zkaVar, byte b) {
        this.a = b;
        this.b = zkaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zka zkaVar = this.b;
        switch (b) {
            case 0:
                v11.u(zkaVar.getParentActivity(), zkaVar.getMessagesController().n4.x2.f);
                zkaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                zkaVar.getClass();
                zkaVar.presentFragment(new x8(3));
                break;
            case 2:
                zkaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                zkaVar.getClass();
                zkaVar.presentFragment(new thc(8, null));
                break;
            case 4:
                zkaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                zkaVar.e0();
                break;
            default:
                int i = zkaVar.R + 1;
                zkaVar.R = i;
                if (i >= 2) {
                    zkaVar.presentFragment(new fc3());
                    break;
                } else {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(zkaVar.getParentActivity(), hi6.M0(2131751584, null), 0).show();
                        break;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
        }
    }
}
