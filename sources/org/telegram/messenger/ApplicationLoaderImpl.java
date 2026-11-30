package org.telegram.messenger;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ApplicationLoaderImpl extends a {
    @Override // org.telegram.messenger.a
    public final boolean u(Activity activity, TLRPC.Document document) {
        boolean z = false;
        try {
            zc4.s(null, document);
            zc4.H(wec.t0);
            File K = zc4.K(document, null, true, true);
            z = K.exists();
            if (z) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    a.d();
                    intent.setDataAndType(FileProvider.c(activity, "org.telegram.messenger.beta.provider", K), "application/vnd.android.package-archive");
                } else {
                    intent.setDataAndType(Uri.fromFile(K), "application/vnd.android.package-archive");
                }
                try {
                    activity.startActivityForResult(intent, 500);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        return z;
    }
}
