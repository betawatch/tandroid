// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6d implements sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sf9
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).E0(i);
                break;
            default:
                e7d e7dVar = (e7d) obj;
                String M0 = ii6.M0(2131753724, null);
                StringBuilder m = o40.m(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                m.append(ii6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(m.toString());
                spannableString.setSpan(new ForegroundColorSpan(eyb.v0(null, eyb.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = e7dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                e7dVar.n = strArr[i];
                e7dVar.E("", true);
                break;
        }
    }
}
