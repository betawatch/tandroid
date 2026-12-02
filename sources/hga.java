// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;

    public /* synthetic */ hga(rga rgaVar, byte b) {
        this.a = b;
        this.b = rgaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                y01.u(rgaVar.getParentActivity(), rgaVar.getMessagesController().l4.x2.f);
                rgaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                rgaVar.getClass();
                rgaVar.presentFragment(new u8(3));
                break;
            case 2:
                rgaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                rgaVar.getClass();
                rgaVar.presentFragment(new ucc(8, null));
                break;
            case 4:
                rgaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                rgaVar.d0();
                break;
            default:
                int i = rgaVar.R + 1;
                rgaVar.R = i;
                if (i >= 2) {
                    rgaVar.presentFragment(new qa3());
                    break;
                } else {
                    boolean z = r11.a;
                    try {
                        Toast.makeText(rgaVar.getParentActivity(), ue6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
        }
    }
}
