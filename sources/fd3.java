// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fd3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd3 b;

    public /* synthetic */ fd3(gd3 gd3Var, byte b) {
        this.a = b;
        this.b = gd3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        gd3 gd3Var = this.b;
        synchronized (gd3Var) {
            nj5 nj5Var = (nj5) gd3Var.a.get();
            ArrayList b = nj5Var.b();
            nj5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                ta0 ta0Var = (ta0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", ta0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) ta0Var.b));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                try {
                    gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                    gZIPOutputStream.close();
                    base64OutputStream.close();
                    byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                } finally {
                }
            } finally {
            }
        }
        return byteArrayOutputStream;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return a();
            default:
                gd3 gd3Var = this.b;
                synchronized (gd3Var) {
                    ((nj5) gd3Var.a.get()).i(System.currentTimeMillis(), ((mf3) gd3Var.c.get()).a());
                }
                return null;
        }
    }
}
