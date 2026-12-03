package org.telegram.messenger;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class ApplicationLoaderImpl extends a {
    @Override // org.telegram.messenger.a
    public final boolean u(Activity activity, TLRPC.Document document) {
        boolean z = false;
        try {
            qe4.s(null, document);
            qe4.H(ygc.t0);
            File L = qe4.L(document, null, true, true);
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
                    ve4.g(e, true);
                }
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        return z;
    }
}
