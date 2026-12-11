// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class od3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd3 b;

    public /* synthetic */ od3(pd3 pd3Var, byte b) {
        this.a = b;
        this.b = pd3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        pd3 pd3Var = this.b;
        synchronized (pd3Var) {
            gl5 gl5Var = (gl5) pd3Var.a.get();
            ArrayList b = gl5Var.b();
            gl5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                eb0 eb0Var = (eb0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", eb0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) eb0Var.b));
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
                pd3 pd3Var = this.b;
                synchronized (pd3Var) {
                    ((gl5) pd3Var.a.get()).i(System.currentTimeMillis(), ((vf3) pd3Var.c.get()).a());
                }
                return null;
        }
    }
}
