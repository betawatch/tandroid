// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class psa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ata b;

    public /* synthetic */ psa(ata ataVar, byte b) {
        this.a = b;
        this.b = ataVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ata ataVar = this.b;
        switch (b) {
            case 0:
                l21.u(ataVar.getParentActivity(), ataVar.getMessagesController().q4.y2.f);
                ataVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                ataVar.getClass();
                ataVar.presentFragment(new x8(3));
                break;
            case 2:
                ataVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                ataVar.getClass();
                ataVar.presentFragment(new mqc(8, null));
                break;
            case 4:
                ataVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                ataVar.k0();
                break;
            default:
                int i = ataVar.U + 1;
                ataVar.U = i;
                if (i >= 2) {
                    ataVar.presentFragment(new ld3());
                    break;
                } else {
                    boolean z = g31.a;
                    try {
                        Toast.makeText(ataVar.getParentActivity(), on6.M0(2131751584, null), 0).show();
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
        }
    }
}
