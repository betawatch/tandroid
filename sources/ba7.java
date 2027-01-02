// default package

import android.content.SharedPreferences;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;

    public /* synthetic */ ba7(TLObject tLObject, byte b) {
        this.a = b;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof ngd) {
                    ngd ngdVar = (ngd) tLObject;
                    if (ngdVar.future_auth_token != null) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                        int i = sharedPreferences.getInt("count", 0);
                        SerializedData serializedData = new SerializedData(ngdVar.getObjectSize());
                        ngdVar.serializeToStream(serializedData);
                        sharedPreferences.edit().putString(dja.j(i, "log_out_token_"), Utilities.f(serializedData.toByteArray())).putInt("count", i + 1).apply();
                        BackupAgent.a();
                        break;
                    }
                }
                break;
            default:
                if (!(tLObject instanceof bkd)) {
                    yda.n();
                    break;
                } else {
                    bkd bkdVar = (bkd) tLObject;
                    String str = bkdVar.countries_langs.data;
                    int i2 = bkdVar.hash;
                    yda.e0 = null;
                    yda.d0 = str;
                    yda.f0 = i2;
                    yda.z();
                    yda.n();
                    break;
                }
        }
    }
}
