// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class n7e {
    public static hg6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new hg6(new kg6(oi0.j(configuration))) : hg6.a(configuration.locale);
    }
}
