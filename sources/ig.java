// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import java.util.Arrays;
import java.util.LinkedHashSet;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ ig(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Activity activity = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    activity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                    break;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 3:
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", v4.l())).toArray(new String[0]), 241);
                break;
            case 4:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent3);
                    break;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
            case 5:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent4);
                    break;
                } catch (Exception e5) {
                    qe4.g(e5, true);
                    return;
                }
            default:
                Intent intent5 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent5.setData(Uri.fromParts("package", activity.getPackageName(), null));
                activity.startActivity(intent5);
                break;
        }
    }
}
