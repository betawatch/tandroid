// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6 implements gz7, vd, v35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, sbdVar);
    }

    @Override // v35
    public final int g() {
        return this.b.getThemedColor(nwb.a7);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // vd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(de deVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 2:
                xi7.s1(eVar.getCurrentAccount()).I3("spambot", eVar, 1, null);
                break;
            case 3:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = xi7.s1(currentAccount).a4;
                long d1 = bm.d1(sharedPreferences, "support_id2", 0L);
                if (d1 != 0) {
                    user = xi7.s1(currentAccount).X1(Long.valueOf(d1));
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
                            mf4.g(e, true);
                        }
                    }
                    if (user == null) {
                        xi7.s1(currentAccount).j4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new kw1(bundle));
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
                eVar.presentFragment(new fgc(6, null));
                break;
        }
    }
}
