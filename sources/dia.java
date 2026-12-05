// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dia implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nia b;

    public /* synthetic */ dia(nia niaVar, byte b) {
        this.a = b;
        this.b = niaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nia niaVar = this.b;
        switch (b) {
            case 0:
                l11.u(niaVar.getParentActivity(), niaVar.getMessagesController().n4.z2.f);
                niaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                niaVar.getClass();
                niaVar.presentFragment(new v8(3));
                break;
            case 2:
                niaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                niaVar.getClass();
                niaVar.presentFragment(new efc(8, null));
                break;
            case 4:
                niaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                niaVar.d0();
                break;
            default:
                int i = niaVar.R + 1;
                niaVar.R = i;
                if (i >= 2) {
                    niaVar.presentFragment(new jb3());
                    break;
                } else {
                    boolean z = e21.a;
                    try {
                        Toast.makeText(niaVar.getParentActivity(), ag6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
        }
    }
}
