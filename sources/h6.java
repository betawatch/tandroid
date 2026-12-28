// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6 implements c08, re, z55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ h6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // z55
    public final int k() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        return this.b.onInsetsInternal(view, g0gVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    @Override // re
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(ze zeVar, int i) {
        qzc qzcVar;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                gj7.w1(eVar.getCurrentAccount()).O3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = gj7.w1(currentAccount).d4;
                long e1 = nm.e1(sharedPreferences, "support_id2", 0L);
                if (e1 != 0) {
                    qzcVar = gj7.w1(currentAccount).b2(Long.valueOf(e1));
                    if (qzcVar == null && (string = sharedPreferences.getString("support_user", null)) != null) {
                        try {
                            byte[] decode = Base64.decode(string, 0);
                            if (decode != null) {
                                SerializedData serializedData = new SerializedData(decode);
                                qzc TLdeserialize = qzc.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (TLdeserialize != null && TLdeserialize.id == 333000) {
                                    TLdeserialize = null;
                                }
                                serializedData.cleanup();
                                qzcVar = TLdeserialize;
                            }
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                    if (qzcVar == null) {
                        gj7.w1(currentAccount).p4(qzcVar, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", qzcVar.id);
                        eVar2.presentFragment(new yv1(bundle));
                        break;
                    } else {
                        ze zeVar2 = new ze(3, null, eVar2.getParentActivity());
                        zeVar2.m0 = false;
                        zeVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new hkd((byte) 27), new vi((Object) sharedPreferences, (Object) zeVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                qzcVar = null;
                if (qzcVar == null) {
                }
                break;
            case 3:
            default:
                ysa.p0(eVar);
                break;
            case 4:
                String str = LaunchActivity.I1;
                ysa.p0(eVar);
                break;
            case 5:
                eVar.presentFragment(new q2f(6, null));
                break;
        }
    }
}
