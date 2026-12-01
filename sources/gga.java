// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;

    public /* synthetic */ gga(qga qgaVar, byte b) {
        this.a = b;
        this.b = qgaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                y01.u(qgaVar.getParentActivity(), qgaVar.getMessagesController().l4.x2.f);
                qgaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                qgaVar.getClass();
                qgaVar.presentFragment(new u8(3));
                break;
            case 2:
                qgaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                qgaVar.getClass();
                qgaVar.presentFragment(new scc(8, null));
                break;
            case 4:
                qgaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                qgaVar.c0();
                break;
            default:
                int i = qgaVar.R + 1;
                qgaVar.R = i;
                if (i >= 2) {
                    qgaVar.presentFragment(new qa3());
                    break;
                } else {
                    boolean z = r11.a;
                    try {
                        Toast.makeText(qgaVar.getParentActivity(), ve6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
        }
    }
}
