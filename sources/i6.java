// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6 implements ty7, ud, v35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        return this.b.onInsetsInternal(view, kbdVar);
    }

    @Override // v35
    public final int f() {
        return this.b.getThemedColor(jwb.a7);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // ud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(ce ceVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                li7.s1(eVar.getCurrentAccount()).I3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = li7.s1(currentAccount).a4;
                long d1 = am.d1(sharedPreferences, "support_id2", 0L);
                if (d1 != 0) {
                    user = li7.s1(currentAccount).X1(Long.valueOf(d1));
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
                            lf4.g(e, true);
                        }
                    }
                    if (user == null) {
                        li7.s1(currentAccount).j4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new hw1(bundle));
                        break;
                    } else {
                        ce ceVar2 = new ce(3, null, eVar2.getParentActivity());
                        ceVar2.j0 = false;
                        ceVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLRPC.TL_help_getSupport(), new ei((Object) sharedPreferences, (Object) ceVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            default:
                eVar.presentFragment(new tfc(6, null));
                break;
        }
    }
}
