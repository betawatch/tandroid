package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements mt5 {
    @Override // mt5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // mt5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new kj5((byte) 24);
        }
        xz8.a(new yg1(this, context.getApplicationContext()));
        return new kj5((byte) 24);
    }
}
