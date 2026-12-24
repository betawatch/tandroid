// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dad implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dad(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ph9
    public final void e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).E0(i);
                break;
            default:
                nad nadVar = (nad) obj;
                String M0 = wi6.M0(2131753724, null);
                StringBuilder m = o40.m(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                m.append(wi6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(m.toString());
                spannableString.setSpan(new ForegroundColorSpan(p0c.v0(null, p0c.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = nadVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                nadVar.n = strArr[i];
                nadVar.E("", true);
                break;
        }
    }
}
