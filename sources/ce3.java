// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de3 b;

    public /* synthetic */ ce3(de3 de3Var, byte b) {
        this.a = b;
        this.b = de3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        de3 de3Var = this.b;
        synchronized (de3Var) {
            em5 em5Var = (em5) de3Var.a.get();
            ArrayList b = em5Var.b();
            em5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                fb0 fb0Var = (fb0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", fb0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) fb0Var.b));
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
                de3 de3Var = this.b;
                synchronized (de3Var) {
                    ((em5) de3Var.a.get()).i(System.currentTimeMillis(), ((ig3) de3Var.c.get()).a());
                }
                return null;
        }
    }
}
