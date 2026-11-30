// default package

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class pb3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb3 b;

    public /* synthetic */ pb3(qb3 qb3Var, byte b) {
        this.a = b;
        this.b = qb3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        qb3 qb3Var = this.b;
        synchronized (qb3Var) {
            sg5 sg5Var = (sg5) qb3Var.a.get();
            ArrayList b = sg5Var.b();
            sg5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                w90 w90Var = (w90) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", w90Var.a);
                jSONObject.put("dates", new JSONArray((Collection) w90Var.b));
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
                qb3 qb3Var = this.b;
                synchronized (qb3Var) {
                    ((sg5) qb3Var.a.get()).i(System.currentTimeMillis(), ((vd3) qb3Var.c.get()).a());
                }
                return null;
        }
    }
}
