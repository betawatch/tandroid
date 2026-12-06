// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uqa {
    public static final as2 b;
    public final Context a;

    static {
        zr2 b2 = as2.b(uqa.class);
        b2.a(vg3.b(gl7.class));
        b2.a(vg3.b(Context.class));
        b2.f = new kjd((byte) 4);
        b = b2.b();
    }

    public uqa(Context context) {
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
