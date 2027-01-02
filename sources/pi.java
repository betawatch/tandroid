// default package

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ pi(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                i4h.u(context, i21.g);
                break;
            case 1:
                try {
                    context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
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
