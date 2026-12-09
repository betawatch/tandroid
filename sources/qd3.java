// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd3 b;

    public /* synthetic */ qd3(rd3 rd3Var, byte b) {
        this.a = b;
        this.b = rd3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        rd3 rd3Var = this.b;
        synchronized (rd3Var) {
            hl5 hl5Var = (hl5) rd3Var.a.get();
            ArrayList b = hl5Var.b();
            hl5Var.a();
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
                rd3 rd3Var = this.b;
                synchronized (rd3Var) {
                    ((hl5) rd3Var.a.get()).i(System.currentTimeMillis(), ((wf3) rd3Var.c.get()).a());
                }
                return null;
        }
    }
}
