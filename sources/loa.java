// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class loa {
    public static final ir2 b;
    public final Context a;

    static {
        hr2 b2 = ir2.b(loa.class);
        b2.a(wf3.b(vj7.class));
        b2.a(wf3.b(Context.class));
        b2.f = new rgd((byte) 4);
        b = b2.b();
    }

    public loa(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
