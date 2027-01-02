// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dha {
    public static final qp2 b;
    public final Context a;

    static {
        pp2 b2 = qp2.b(dha.class);
        b2.a(hf3.b(ih7.class));
        b2.a(hf3.b(Context.class));
        b2.f = new qhf((byte) 6);
        b = b2.b();
    }

    public dha(Context context) {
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
