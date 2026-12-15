package org.telegram.messenger;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ApplicationLoaderImpl extends a {
    @Override // org.telegram.messenger.a
    public final boolean u(Activity activity, TLRPC.Document document) {
        boolean z = false;
        try {
            xf4.s(null, document);
            xf4.H(glc.t0);
            File L = xf4.L(document, null, true, true);
            z = L.exists();
            if (z) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    a.d();
                    intent.setDataAndType(FileProvider.c(activity, "org.telegram.messenger.beta.provider", L), "application/vnd.android.package-archive");
                } else {
                    intent.setDataAndType(Uri.fromFile(L), "application/vnd.android.package-archive");
                }
                try {
                    activity.startActivityForResult(intent, 500);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        return z;
    }
}
