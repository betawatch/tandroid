// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cfa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mfa b;

    public /* synthetic */ cfa(mfa mfaVar, byte b) {
        this.a = b;
        this.b = mfaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mfa mfaVar = this.b;
        switch (b) {
            case 0:
                n01.u(mfaVar.getParentActivity(), mfaVar.getMessagesController().l4.x2.f);
                mfaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                mfaVar.getClass();
                mfaVar.presentFragment(new u8(3));
                break;
            case 2:
                mfaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                mfaVar.getClass();
                mfaVar.presentFragment(new nbc(8, null));
                break;
            case 4:
                mfaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                mfaVar.c0();
                break;
            default:
                int i = mfaVar.R + 1;
                mfaVar.R = i;
                if (i >= 2) {
                    mfaVar.presentFragment(new w93());
                    break;
                } else {
                    boolean z = g11.a;
                    try {
                        Toast.makeText(mfaVar.getParentActivity(), xd6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
        }
    }
}
