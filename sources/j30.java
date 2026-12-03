// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class j30 implements ypf {
    public long a;
    public Object b;
    public Object c;

    public j30(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }

    public static String b(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static j30 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new j30(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new j30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final k30 a() {
        Object obj;
        if (!((xxb) this.b).p() && (obj = this.c) != null) {
            w2f.f(((xxb) this.b).b(obj) != -1);
        }
        return new k30(this);
    }

    @Override // ypf
    public final dy zza() {
        dye dyeVar = (dye) this.b;
        vgf vgfVar = (vgf) this.c;
        long j = this.a;
        zf4 zf4Var = new zf4();
        zf4Var.c = egf.b;
        nyd nydVar = new nyd((byte) 11);
        nydVar.d = dyeVar.e.a();
        nydVar.b = vgfVar;
        nydVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        zf4Var.e = new umf(nydVar);
        return new dy(zf4Var, 0);
    }

    public j30() {
        this.a = 0L;
        this.b = xxb.a;
        this.c = null;
    }

    public /* synthetic */ j30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
