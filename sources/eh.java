// default package

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ eh(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                try {
                    context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                q11.u(context, j21.g);
                break;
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
