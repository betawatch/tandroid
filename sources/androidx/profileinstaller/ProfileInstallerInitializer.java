package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements ow5 {
    @Override // ow5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // ow5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new nm5((byte) 24);
        }
        m59.a(new gh1(this, context.getApplicationContext()));
        return new nm5((byte) 24);
    }
}
