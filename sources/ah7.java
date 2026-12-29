// default package

import android.content.SharedPreferences;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;

    public /* synthetic */ ah7(TLObject tLObject, byte b) {
        this.a = b;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof i8d) {
                    i8d i8dVar = (i8d) tLObject;
                    if (i8dVar.future_auth_token != null) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                        int i = sharedPreferences.getInt("count", 0);
                        SerializedData serializedData = new SerializedData(i8dVar.getObjectSize());
                        i8dVar.serializeToStream(serializedData);
                        sharedPreferences.edit().putString(mob.j(i, "log_out_token_"), Utilities.f(serializedData.toByteArray())).putInt("count", i + 1).apply();
                        BackupAgent.a();
                        break;
                    }
                }
                break;
            default:
                if (!(tLObject instanceof ubd)) {
                    apa.n();
                    break;
                } else {
                    ubd ubdVar = (ubd) tLObject;
                    String str = ubdVar.countries_langs.data;
                    int i2 = ubdVar.hash;
                    apa.e0 = null;
                    apa.d0 = str;
                    apa.f0 = i2;
                    apa.z();
                    apa.n();
                    break;
                }
        }
    }
}
