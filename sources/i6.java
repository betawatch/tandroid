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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6 implements l18, vd, u45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ i6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        return this.b.onInsetsInternal(view, bhdVar);
    }

    @Override // u45
    public final int i() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    @Override // vd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(de deVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                pk7.u1(eVar.getCurrentAccount()).K3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = pk7.u1(currentAccount).a4;
                long e1 = bm.e1(sharedPreferences, "support_id2", 0L);
                if (e1 != 0) {
                    user = pk7.u1(currentAccount).Z1(Long.valueOf(e1));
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
                            zf4.g(e, true);
                        }
                    }
                    if (user == null) {
                        pk7.u1(currentAccount).l4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new zv1(bundle));
                        break;
                    } else {
                        de deVar2 = new de(3, null, eVar2.getParentActivity());
                        deVar2.j0 = false;
                        deVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLMethod_help_getSupport(), new fi((Object) sharedPreferences, (Object) deVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            case 3:
            default:
                mwa.h0(eVar);
                break;
            case 4:
                String str = LaunchActivity.G1;
                mwa.h0(eVar);
                break;
            case 5:
                eVar.presentFragment(new lkc(6, null));
                break;
        }
    }
}
