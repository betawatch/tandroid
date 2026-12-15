// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bi7 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;

    public /* synthetic */ bi7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (mj7Var.b5 != messages_availableeffects) {
                    mj7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(mj7Var.currentAccount).f(mj7Var.b5.documents);
                    }
                    mj7Var.getNotificationCenter().k(sv7.x3, new Object[0]);
                }
                mj7Var.a5 = false;
                break;
            case 1:
                bm.f3(new bf7(mj7Var, (TLRPC.TL_help_appConfig) obj, (byte) 4));
                break;
            default:
                bm.f3(new df7(mj7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
