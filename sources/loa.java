// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
