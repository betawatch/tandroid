// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tja b;

    public /* synthetic */ jja(tja tjaVar, byte b) {
        this.a = b;
        this.b = tjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tja tjaVar = this.b;
        switch (b) {
            case 0:
                v11.u(tjaVar.getParentActivity(), tjaVar.getMessagesController().n4.z2.f);
                tjaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                tjaVar.getClass();
                tjaVar.presentFragment(new w8(3));
                break;
            case 2:
                tjaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                tjaVar.getClass();
                tjaVar.presentFragment(new fgc(8, null));
                break;
            case 4:
                tjaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                tjaVar.d0();
                break;
            default:
                int i = tjaVar.R + 1;
                tjaVar.R = i;
                if (i >= 2) {
                    tjaVar.presentFragment(new tb3());
                    break;
                } else {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(tjaVar.getParentActivity(), kh6.M0(2131751583, null), 0).show();
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
        }
    }
}
