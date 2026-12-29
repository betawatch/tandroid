// default package

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                f21.u(context, z21.g);
                break;
            case 1:
                try {
                    context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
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
