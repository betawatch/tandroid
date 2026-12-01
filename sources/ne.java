// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ ne(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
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
                    zd4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    zd4.g(e4, true);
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
