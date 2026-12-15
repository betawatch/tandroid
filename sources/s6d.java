// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6d implements rf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rf9
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).E0(i);
                break;
            default:
                c7d c7dVar = (c7d) obj;
                String M0 = hi6.M0(2131753724, null);
                StringBuilder m = o40.m(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                m.append(hi6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(m.toString());
                spannableString.setSpan(new ForegroundColorSpan(cyb.v0(null, cyb.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = c7dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                c7dVar.n = strArr[i];
                c7dVar.E("", true);
                break;
        }
    }
}
