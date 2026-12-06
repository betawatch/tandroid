package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements bu5 {
    @Override // bu5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // bu5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new zj5((byte) 24);
        }
        o19.a(new eh1(this, context.getApplicationContext()));
        return new zj5((byte) 24);
    }
}
