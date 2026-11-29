// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6 implements st7, fe, l05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, t5dVar);
    }

    @Override // l05
    public final int i() {
        return this.b.getThemedColor(brb.a7);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // fe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(ie ieVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 2:
                ye7.t1(eVar.getCurrentAccount()).I3("spambot", eVar, 1, null);
                break;
            case 3:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = ye7.t1(currentAccount).Y3;
                long a1 = hm.a1(sharedPreferences, "support_id2", 0L);
                if (a1 != 0) {
                    user = ye7.t1(currentAccount).Y1(Long.valueOf(a1));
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
                            fd4.g(e, true);
                        }
                    }
                    if (user == null) {
                        ye7.t1(currentAccount).j4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new zv1(bundle));
                        break;
                    } else {
                        ie ieVar2 = new ie(3, null, eVar2.getParentActivity());
                        ieVar2.j0 = false;
                        ieVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLRPC.TL_help_getSupport(), new li((Object) sharedPreferences, (Object) ieVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            default:
                eVar.presentFragment(new rac(6, null));
                break;
        }
    }
}
