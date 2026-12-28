// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ pja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                e21.u(zjaVar.getParentActivity(), (String) zjaVar.getMessagesController().r4.E2.g);
                zjaVar.getMessagesController().C4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                zjaVar.getClass();
                zjaVar.presentFragment(new v8(3));
                break;
            case 2:
                zjaVar.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                zjaVar.getClass();
                zjaVar.presentFragment(new q2f(8, null));
                break;
            case 4:
                zjaVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                zjaVar.l0();
                break;
            default:
                int i = zjaVar.U + 1;
                zjaVar.U = i;
                if (i >= 2) {
                    zjaVar.presentFragment(new kb3());
                    break;
                } else {
                    boolean z = y21.a;
                    try {
                        Toast.makeText(zjaVar.getParentActivity(), ki6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
        }
    }
}
