// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6 implements t18, re, a65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // a65
    public final int k() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    @Override // re
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(ze zeVar, int i) {
        k2d k2dVar;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                mk7.w1(eVar.getCurrentAccount()).M3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = mk7.w1(currentAccount).d4;
                long e1 = nm.e1(sharedPreferences, "support_id2", 0L);
                if (e1 != 0) {
                    k2dVar = mk7.w1(currentAccount).b2(Long.valueOf(e1));
                    if (k2dVar == null && (string = sharedPreferences.getString("support_user", null)) != null) {
                        try {
                            byte[] decode = Base64.decode(string, 0);
                            if (decode != null) {
                                SerializedData serializedData = new SerializedData(decode);
                                k2d TLdeserialize = k2d.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (TLdeserialize != null && TLdeserialize.id == 333000) {
                                    TLdeserialize = null;
                                }
                                serializedData.cleanup();
                                k2dVar = TLdeserialize;
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                    if (k2dVar == null) {
                        mk7.w1(currentAccount).n4(k2dVar, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", k2dVar.id);
                        eVar2.presentFragment(new yv1(bundle));
                        break;
                    } else {
                        ze zeVar2 = new ze(3, null, eVar2.getParentActivity());
                        zeVar2.m0 = false;
                        zeVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new cnd((byte) 27), new vi((Object) sharedPreferences, (Object) zeVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                k2dVar = null;
                if (k2dVar == null) {
                }
                break;
            case 3:
            default:
                rua.p0(eVar);
                break;
            case 4:
                String str = LaunchActivity.I1;
                rua.p0(eVar);
                break;
            case 5:
                eVar.presentFragment(new i6f(6, null));
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        return this.b.onInsetsInternal(view, b4gVar);
    }
}
