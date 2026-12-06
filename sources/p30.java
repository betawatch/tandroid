// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class p30 implements srf {
    public long a;
    public Object b;
    public Object c;

    public p30(File file, long j, byte[] bArr) {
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

    public static p30 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new p30(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new p30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final q30 a() {
        Object obj;
        if (!((uzb) this.b).p() && (obj = this.c) != null) {
            u4f.f(((uzb) this.b).b(obj) != -1);
        }
        return new q30(this);
    }

    @Override // srf
    public final jy zza() {
        xze xzeVar = (xze) this.b;
        pif pifVar = (pif) this.c;
        long j = this.a;
        ng4 ng4Var = new ng4();
        ng4Var.c = yhf.b;
        g0e g0eVar = new g0e((byte) 11);
        g0eVar.d = xzeVar.e.a();
        g0eVar.b = pifVar;
        g0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        ng4Var.e = new oof(g0eVar);
        return new jy(ng4Var, 0);
    }

    public p30() {
        this.a = 0L;
        this.b = uzb.a;
        this.c = null;
    }

    public /* synthetic */ p30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
