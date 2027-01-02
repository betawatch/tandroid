// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class eb3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fb3 b;

    public /* synthetic */ eb3(fb3 fb3Var, byte b) {
        this.a = b;
        this.b = fb3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        fb3 fb3Var = this.b;
        synchronized (fb3Var) {
            jh5 jh5Var = (jh5) fb3Var.a.get();
            ArrayList b = jh5Var.b();
            jh5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                sb0 sb0Var = (sb0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", sb0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) sb0Var.b));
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
                fb3 fb3Var = this.b;
                synchronized (fb3Var) {
                    ((jh5) fb3Var.a.get()).i(System.currentTimeMillis(), ((nd3) fb3Var.c.get()).a());
                }
                return null;
        }
    }
}
