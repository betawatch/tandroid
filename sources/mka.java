// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wka b;

    public /* synthetic */ mka(wka wkaVar, byte b) {
        this.a = b;
        this.b = wkaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wka wkaVar = this.b;
        switch (b) {
            case 0:
                v11.u(wkaVar.getParentActivity(), wkaVar.getMessagesController().n4.x2.f);
                wkaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                wkaVar.getClass();
                wkaVar.presentFragment(new x8(3));
                break;
            case 2:
                wkaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                wkaVar.getClass();
                wkaVar.presentFragment(new mhc(8, null));
                break;
            case 4:
                wkaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                wkaVar.e0();
                break;
            default:
                int i = wkaVar.R + 1;
                wkaVar.R = i;
                if (i >= 2) {
                    wkaVar.presentFragment(new fc3());
                    break;
                } else {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(wkaVar.getParentActivity(), fi6.M0(2131751584, null), 0).show();
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
        }
    }
}
