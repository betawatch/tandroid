package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements g26 {
    @Override // g26
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // g26
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new ho2((byte) 25);
        }
        cc9.a(new bj1(this, context.getApplicationContext()));
        return new ho2((byte) 25);
    }
}
