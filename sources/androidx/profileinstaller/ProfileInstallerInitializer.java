package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements cr5 {
    @Override // cr5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // cr5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new kci((byte) 25);
        }
        hw8.a(new wg1(this, context.getApplicationContext()));
        return new kci((byte) 25);
    }
}
