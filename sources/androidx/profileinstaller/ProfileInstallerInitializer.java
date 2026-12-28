package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements iw5 {
    @Override // iw5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // iw5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new g8h();
        }
        d39.a(new qh1(this, context.getApplicationContext()));
        return new g8h();
    }
}
