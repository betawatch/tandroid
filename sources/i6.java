// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6 implements s78, ve, ba5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        return this.b.onInsetsInternal(view, w9fVar);
    }

    @Override // ba5
    public final int c() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    @Override // ve
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(df dfVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                kq7.w1(eVar.getCurrentAccount()).O3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = kq7.w1(currentAccount).d4;
                long e1 = an.e1(sharedPreferences, "support_id2", 0L);
                if (e1 != 0) {
                    user = kq7.w1(currentAccount).b2(Long.valueOf(e1));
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
                            mk4.g(e, true);
                        }
                    }
                    if (user == null) {
                        kq7.w1(currentAccount).p4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new rx1(bundle));
                        break;
                    } else {
                        df dfVar2 = new df(3, null, eVar2.getParentActivity());
                        dfVar2.m0 = false;
                        dfVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new asc((byte) 19), new fj((Object) sharedPreferences, (Object) dfVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            case 3:
            default:
                w3b.p0(eVar);
                break;
            case 4:
                String str = LaunchActivity.I1;
                w3b.p0(eVar);
                break;
            case 5:
                eVar.presentFragment(new ybe(6, null));
                break;
        }
    }
}
