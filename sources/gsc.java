// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gsc implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gsc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // io9
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((TwoStepVerificationActivity) obj).r0(i);
                break;
            case 1:
                ((WallpapersListActivity) obj).L0(i);
                break;
            default:
                ckd ckdVar = (ckd) obj;
                String M0 = xo6.M0(2131753692, null);
                StringBuilder l = y50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(xo6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(l8c.v0(null, l8c.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = ckdVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.P("", true);
                ckdVar.n = strArr[i];
                ckdVar.E("", true);
                break;
        }
    }
}
