// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6 implements it7, ed, pz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        byte b = this.a;
        return this.b.onInsetsInternal(view, i5dVar);
    }

    @Override // pz4
    public final int h() {
        return this.b.getThemedColor(pqb.a7);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // ed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(hd hdVar, int i) {
        TLRPC.User user;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 2:
                ce7.s1(eVar.getCurrentAccount()).H3("spambot", eVar, 1, null);
                break;
            case 3:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = ce7.s1(currentAccount).Y3;
                long b1 = gl.b1(sharedPreferences, "support_id2", 0L);
                if (b1 != 0) {
                    user = ce7.s1(currentAccount).X1(Long.valueOf(b1));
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
                            yc4.g(e, true);
                        }
                    }
                    if (user == null) {
                        ce7.s1(currentAccount).i4(user, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        eVar2.presentFragment(new cv1(bundle));
                        break;
                    } else {
                        hd hdVar2 = new hd(3, null, eVar2.getParentActivity());
                        hdVar2.j0 = false;
                        hdVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLRPC.TL_help_getSupport(), new kh((Object) sharedPreferences, (Object) hdVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                user = null;
                if (user == null) {
                }
                break;
            default:
                eVar.presentFragment(new gac(6, null));
                break;
        }
    }
}
