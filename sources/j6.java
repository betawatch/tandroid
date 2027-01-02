// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6 implements vu7, te, k15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ j6(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // k15
    public final int j() {
        e eVar = this.b;
        return eVar.getThemedColor(eVar.getSimpleGlassBackgroundColorKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    @Override // te
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(bf bfVar, int i) {
        w8d w8dVar;
        String string;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 1:
                rd7.w1(eVar.getCurrentAccount()).M3("spambot", eVar, 1, null);
                break;
            case 2:
                e eVar2 = this.b;
                int currentAccount = eVar2.getCurrentAccount();
                SharedPreferences sharedPreferences = rd7.w1(currentAccount).d4;
                long e1 = pm.e1(sharedPreferences, "support_id2", 0L);
                if (e1 != 0) {
                    w8dVar = rd7.w1(currentAccount).b2(Long.valueOf(e1));
                    if (w8dVar == null && (string = sharedPreferences.getString("support_user", null)) != null) {
                        try {
                            byte[] decode = Base64.decode(string, 0);
                            if (decode != null) {
                                SerializedData serializedData = new SerializedData(decode);
                                w8d TLdeserialize = w8d.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (TLdeserialize != null && TLdeserialize.id == 333000) {
                                    TLdeserialize = null;
                                }
                                serializedData.cleanup();
                                w8dVar = TLdeserialize;
                            }
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                    if (w8dVar == null) {
                        rd7.w1(currentAccount).n4(w8dVar, true, false);
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", w8dVar.id);
                        eVar2.presentFragment(new ku1(bundle));
                        break;
                    } else {
                        bf bfVar2 = new bf(3, null, eVar2.getParentActivity());
                        bfVar2.m0 = false;
                        bfVar2.show();
                        ConnectionsManager.getInstance(currentAccount).sendRequest(new jwd((byte) 28), new wi((Object) sharedPreferences, (Object) bfVar2, currentAccount, (Object) eVar2, (byte) 0));
                        break;
                    }
                }
                w8dVar = null;
                if (w8dVar == null) {
                }
                break;
            case 3:
            default:
                eja.n0(eVar);
                break;
            case 4:
                String str = LaunchActivity.I1;
                eja.n0(eVar);
                break;
            case 5:
                eVar.presentFragment(new mef(6, null));
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        return this.b.onInsetsInternal(view, mbgVar);
    }
}
