package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements vr5 {
    @Override // vr5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // vr5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new sh5((byte) 24);
        }
        cy8.a(new zf1(this, context.getApplicationContext()));
        return new sh5((byte) 24);
    }
}
