// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ska implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cla b;

    public /* synthetic */ ska(cla claVar, byte b) {
        this.a = b;
        this.b = claVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cla claVar = this.b;
        switch (b) {
            case 0:
                v11.u(claVar.getParentActivity(), claVar.getMessagesController().n4.x2.f);
                claVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                claVar.getClass();
                claVar.presentFragment(new x8(3));
                break;
            case 2:
                claVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                claVar.getClass();
                claVar.presentFragment(new xhc(8, null));
                break;
            case 4:
                claVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                claVar.e0();
                break;
            default:
                int i = claVar.R + 1;
                claVar.R = i;
                if (i >= 2) {
                    claVar.presentFragment(new fc3());
                    break;
                } else {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(claVar.getParentActivity(), ki6.M0(2131751584, null), 0).show();
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
        }
    }
}
