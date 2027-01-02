package org.telegram.messenger;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ApplicationLoaderImpl extends a {
    @Override // org.telegram.messenger.a
    public final boolean u(Activity activity, dsb dsbVar) {
        boolean z = false;
        try {
            sc4.t(null, dsbVar);
            sc4.I(yhf.w0);
            File M = sc4.M(dsbVar, null, true, true);
            z = M.exists();
            if (z) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    a.d();
                    intent.setDataAndType(FileProvider.c(activity, "org.telegram.messenger.beta.provider", M), "application/vnd.android.package-archive");
                } else {
                    intent.setDataAndType(Uri.fromFile(M), "application/vnd.android.package-archive");
                }
                try {
                    activity.startActivityForResult(intent, 500);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        return z;
    }
}
