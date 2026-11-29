// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fma {
    public static final lr2 b;
    public final Context a;

    static {
        kr2 b2 = lr2.b(fma.class);
        b2.a(zf3.b(ni7.class));
        b2.a(zf3.b(Context.class));
        b2.f = new hed((byte) 4);
        b = b2.b();
    }

    public fma(Context context) {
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
