// default package

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ oi(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                j4h.u(context, n21.g);
                break;
            case 1:
                try {
                    context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            case 2:
                try {
                    context.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    context.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
