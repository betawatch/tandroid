// default package

import android.content.SharedPreferences;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;

    public /* synthetic */ tf7(TLObject tLObject, byte b) {
        this.a = b;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof o5d) {
                    o5d o5dVar = (o5d) tLObject;
                    if (o5dVar.future_auth_token != null) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                        int i = sharedPreferences.getInt("count", 0);
                        SerializedData serializedData = new SerializedData(o5dVar.getObjectSize());
                        o5dVar.serializeToStream(serializedData);
                        sharedPreferences.edit().putString(emb.j(i, "log_out_token_"), Utilities.f(serializedData.toByteArray())).putInt("count", i + 1).apply();
                        BackupAgent.a();
                        break;
                    }
                }
                break;
            default:
                if (!(tLObject instanceof a9d)) {
                    fna.n();
                    break;
                } else {
                    a9d a9dVar = (a9d) tLObject;
                    String str = a9dVar.countries_langs.data;
                    int i2 = a9dVar.hash;
                    fna.e0 = null;
                    fna.d0 = str;
                    fna.f0 = i2;
                    fna.z();
                    fna.n();
                    break;
                }
        }
    }
}
