// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
            xj5 xj5Var = (xj5) gd3Var.a.get();
            ArrayList b = xj5Var.b();
            xj5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                ua0 ua0Var = (ua0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", ua0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) ua0Var.b));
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
                    ((xj5) gd3Var.a.get()).i(System.currentTimeMillis(), ((mf3) gd3Var.c.get()).a());
                }
                return null;
        }
    }
}
