package org.telegram.messenger;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ApplicationLoaderImpl extends a {
    @Override // org.telegram.messenger.a
    public final boolean u(Activity activity, TLRPC.Document document) {
        boolean z = false;
        try {
            pg4.t(null, document);
            pg4.I(t9f.w0);
            File M = pg4.M(document, null, true, true);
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
                    ug4.g(e, true);
                }
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        return z;
    }
}
