// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cea implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mea b;

    public /* synthetic */ cea(mea meaVar, byte b) {
        this.a = b;
        this.b = meaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mea meaVar = this.b;
        switch (b) {
            case 0:
                m11.u(meaVar.getParentActivity(), meaVar.getMessagesController().m4.w2.f);
                meaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                meaVar.getClass();
                meaVar.presentFragment(new u8(3));
                break;
            case 2:
                meaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                meaVar.getClass();
                meaVar.presentFragment(new rac(8, null));
                break;
            case 4:
                meaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                meaVar.d0();
                break;
            default:
                int i = meaVar.R + 1;
                meaVar.R = i;
                if (i >= 2) {
                    meaVar.presentFragment(new sa3());
                    break;
                } else {
                    boolean z = f21.a;
                    try {
                        Toast.makeText(meaVar.getParentActivity(), nd6.M0(2131751558, null), 0).show();
                        break;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
        }
    }
}
