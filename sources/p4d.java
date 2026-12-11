// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p4d implements me9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // me9
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).E0(i);
                break;
            default:
                z4d z4dVar = (z4d) obj;
                String M0 = jh6.M0(2131753724, null);
                StringBuilder l = j10.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(jh6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(jwb.x0(null, jwb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = z4dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                z4dVar.n = strArr[i];
                z4dVar.E("", true);
                break;
        }
    }
}
