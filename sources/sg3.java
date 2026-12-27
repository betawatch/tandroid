// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sg3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg3 b;

    public /* synthetic */ sg3(tg3 tg3Var, byte b) {
        this.a = b;
        this.b = tg3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        tg3 tg3Var = this.b;
        synchronized (tg3Var) {
            ur5 ur5Var = (ur5) tg3Var.a.get();
            ArrayList b = ur5Var.b();
            ur5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                oc0 oc0Var = (oc0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", oc0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) oc0Var.b));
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
                tg3 tg3Var = this.b;
                synchronized (tg3Var) {
                    ((ur5) tg3Var.a.get()).i(System.currentTimeMillis(), ((bj3) tg3Var.c.get()).a());
                }
                return null;
        }
    }
}
