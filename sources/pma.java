// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pma implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bna b;

    public /* synthetic */ pma(bna bnaVar, byte b) {
        this.a = b;
        this.b = bnaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bna bnaVar = this.b;
        switch (b) {
            case 0:
                s11.u(bnaVar.getParentActivity(), bnaVar.getMessagesController().n4.D2.f);
                bnaVar.getMessagesController().y4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                bnaVar.getClass();
                bnaVar.presentFragment(new x8(3));
                break;
            case 2:
                bnaVar.getMessagesController().y4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                bnaVar.getClass();
                bnaVar.presentFragment(new lkc(8, null));
                break;
            case 4:
                bnaVar.getMessagesController().y4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                bnaVar.d0();
                break;
            default:
                int i = bnaVar.R + 1;
                bnaVar.R = i;
                if (i >= 2) {
                    bnaVar.presentFragment(new ac3());
                    break;
                } else {
                    boolean z = l21.a;
                    try {
                        Toast.makeText(bnaVar.getParentActivity(), wi6.M0(2131751581, null), 0).show();
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
        }
    }
}
