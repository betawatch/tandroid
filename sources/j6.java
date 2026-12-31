// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6 implements lx7, te, g35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ j6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        return this.b.onInsetsInternal(view, qbgVar);
    }

    @Override // g35
    public final int h() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    @Override // te
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(bf bfVar, int i) {
        s8d s8dVar;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                gg7.w1(eVar.getCurrentAccount()).M3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = gg7.w1(currentAccount).d4;
                long e1 = pm.e1(sharedPreferences, "support_id2", 0L);
                if (e1 != 0) {
                    s8dVar = gg7.w1(currentAccount).b2(Long.valueOf(e1));
                    if (s8dVar == null && (string = sharedPreferences.getString("support_user", null)) != null) {
                        try {
                            byte[] decode = Base64.decode(string, 0);
                            if (decode != null) {
                                SerializedData serializedData = new SerializedData(decode);
                                s8d TLdeserialize = s8d.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (TLdeserialize != null && TLdeserialize.id == 333000) {
                                    TLdeserialize = null;
                                }
                                serializedData.cleanup();
                                s8dVar = TLdeserialize;
                            }
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    if (s8dVar == null) {
                        gg7.w1(currentAccount).n4(s8dVar, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", s8dVar.id);
                        eVar2.presentFragment(new wu1(bundle));
                        break;
                    } else {
                        bf bfVar2 = new bf(3, null, eVar2.getParentActivity());
                        bfVar2.m0 = false;
                        bfVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new ewd((byte) 28), new xi((Object) sharedPreferences, (Object) bfVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                s8dVar = null;
                if (s8dVar == null) {
                }
                break;
            case 3:
            default:
                aoa.o0(eVar);
                break;
            case 4:
                String str = LaunchActivity.I1;
                aoa.o0(eVar);
                break;
            case 5:
                eVar.presentFragment(new nef(6, null));
                break;
        }
    }
}
