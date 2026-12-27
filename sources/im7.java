// default package

import android.content.SharedPreferences;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;

    public /* synthetic */ im7(TLObject tLObject, byte b) {
        this.a = b;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_auth_loggedOut) {
                    TLRPC.TL_auth_loggedOut tL_auth_loggedOut = (TLRPC.TL_auth_loggedOut) tLObject;
                    if (tL_auth_loggedOut.future_auth_token != null) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                        int i = sharedPreferences.getInt("count", 0);
                        SerializedData serializedData = new SerializedData(tL_auth_loggedOut.getObjectSize());
                        tL_auth_loggedOut.serializeToStream(serializedData);
                        sharedPreferences.edit().putString(uwb.i(i, "log_out_token_"), Utilities.f(serializedData.toByteArray())).putInt("count", i + 1).apply();
                        BackupAgent.a();
                        break;
                    }
                }
                break;
            default:
                if (!(tLObject instanceof yic)) {
                    pwa.n();
                    break;
                } else {
                    yic yicVar = (yic) tLObject;
                    String str = yicVar.countries_langs.data;
                    int i2 = yicVar.hash;
                    pwa.e0 = null;
                    pwa.d0 = str;
                    pwa.f0 = i2;
                    pwa.z();
                    pwa.n();
                    break;
                }
        }
    }
}
