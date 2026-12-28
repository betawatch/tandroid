// default package

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ mi(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                e21.u(context, y21.g);
                break;
            case 1:
                try {
                    context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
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
