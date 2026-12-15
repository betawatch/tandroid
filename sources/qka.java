// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ala b;

    public /* synthetic */ qka(ala alaVar, byte b) {
        this.a = b;
        this.b = alaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ala alaVar = this.b;
        switch (b) {
            case 0:
                v11.u(alaVar.getParentActivity(), alaVar.getMessagesController().n4.x2.f);
                alaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                alaVar.getClass();
                alaVar.presentFragment(new x8(3));
                break;
            case 2:
                alaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                alaVar.getClass();
                alaVar.presentFragment(new vhc(8, null));
                break;
            case 4:
                alaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                alaVar.e0();
                break;
            default:
                int i = alaVar.R + 1;
                alaVar.R = i;
                if (i >= 2) {
                    alaVar.presentFragment(new fc3());
                    break;
                } else {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(alaVar.getParentActivity(), ii6.M0(2131751584, null), 0).show();
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
        }
    }
}
