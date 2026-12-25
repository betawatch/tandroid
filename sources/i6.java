// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_getSupport;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6 implements a78, we, fa5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // fa5
    public final int i() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    @Override // we
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ef efVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                cq7.w1(eVar.getCurrentAccount()).N3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = cq7.w1(currentAccount).d4;
                long e1 = cn.e1(sharedPreferences, "support_id2", 0L);
                if (e1 != 0) {
                    user = cq7.w1(currentAccount).b2(Long.valueOf(e1));
                    if (user == null && (string = sharedPreferences.getString("support_user", null)) != null) {
                        try {
                            byte[] decode = Base64.decode(string, 0);
                            if (decode != null) {
                                SerializedData serializedData = new SerializedData(decode);
                                TLRPC.User TLdeserialize = TLRPC.User.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (TLdeserialize != null && TLdeserialize.id == 333000) {
                                    TLdeserialize = null;
                                }
                                serializedData.cleanup();
                                user = TLdeserialize;
                            }
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                    if (user == null) {
                        cq7.w1(currentAccount).o4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new wx1(bundle));
                        break;
                    } else {
                        ef efVar2 = new ef(3, null, eVar2.getParentActivity());
                        efVar2.m0 = false;
                        efVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLMethod_help_getSupport(), new gj((Object) sharedPreferences, (Object) efVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            case 3:
            default:
                e3b.o0(eVar);
                break;
            case 4:
                String str = LaunchActivity.I1;
                e3b.o0(eVar);
                break;
            case 5:
                eVar.presentFragment(new lrc(6, null));
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        return this.b.onInsetsInternal(view, ipdVar);
    }
}
