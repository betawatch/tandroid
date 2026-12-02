// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6 implements lw7, md, b25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // b25
    public final int g() {
        return this.b.getThemedColor(xtb.a7);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // md
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(pd pdVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 2:
                zg7.s1(eVar.getCurrentAccount()).G3("spambot", eVar, 1, null);
                break;
            case 3:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = zg7.s1(currentAccount).Y3;
                long b1 = ol.b1(sharedPreferences, "support_id2", 0L);
                if (b1 != 0) {
                    user = zg7.s1(currentAccount).X1(Long.valueOf(b1));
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
                            ve4.g(e, true);
                        }
                    }
                    if (user == null) {
                        zg7.s1(currentAccount).h4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new bw1(bundle));
                        break;
                    } else {
                        pd pdVar2 = new pd(3, null, eVar2.getParentActivity());
                        pdVar2.j0 = false;
                        pdVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLRPC.TL_help_getSupport(), new sh((Object) sharedPreferences, (Object) pdVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            default:
                eVar.presentFragment(new pdc(6, null));
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, e9dVar);
    }
}
