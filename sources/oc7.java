// default package

import android.content.SharedPreferences;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;

    public /* synthetic */ oc7(TLObject tLObject, byte b) {
        this.a = b;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof kgd) {
                    kgd kgdVar = (kgd) tLObject;
                    if (kgdVar.future_auth_token != null) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                        int i = sharedPreferences.getInt("count", 0);
                        SerializedData serializedData = new SerializedData(kgdVar.getObjectSize());
                        kgdVar.serializeToStream(serializedData);
                        sharedPreferences.edit().putString(loa.k(i, "log_out_token_"), Utilities.f(serializedData.toByteArray())).putInt("count", i + 1).apply();
                        BackupAgent.a();
                        break;
                    }
                }
                break;
            default:
                if (!(tLObject instanceof xjd)) {
                    oia.n();
                    break;
                } else {
                    xjd xjdVar = (xjd) tLObject;
                    String str = xjdVar.countries_langs.data;
                    int i2 = xjdVar.hash;
                    oia.e0 = null;
                    oia.d0 = str;
                    oia.f0 = i2;
                    oia.z();
                    oia.n();
                    break;
                }
        }
    }
}
