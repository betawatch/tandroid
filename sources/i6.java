// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6 implements yz7, vd, l45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // l45
    public final int h() {
        return this.b.getThemedColor(gyb.U6);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // vd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(de deVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                oj7.s1(eVar.getCurrentAccount()).I3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = oj7.s1(currentAccount).a4;
                long d1 = bm.d1(sharedPreferences, "support_id2", 0L);
                if (d1 != 0) {
                    user = oj7.s1(currentAccount).X1(Long.valueOf(d1));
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
                            cg4.g(e, true);
                        }
                    }
                    if (user == null) {
                        oj7.s1(currentAccount).j4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new gw1(bundle));
                        break;
                    } else {
                        de deVar2 = new de(3, null, eVar2.getParentActivity());
                        deVar2.j0 = false;
                        deVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLRPC.TL_help_getSupport(), new fi((Object) sharedPreferences, (Object) deVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            default:
                eVar.presentFragment(new xhc(6, null));
                break;
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        return this.b.onInsetsInternal(view, rddVar);
    }
}
