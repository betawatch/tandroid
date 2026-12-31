// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bef implements fb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bef(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fb9
    public final void f(int i, View view) {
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
                i5g i5gVar = (i5g) obj;
                String M0 = rf6.M0(2131753692, null);
                StringBuilder l = c50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(rf6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(ave.v0(null, ave.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = i5gVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.Q("", true);
                i5gVar.n = strArr[i];
                i5gVar.E("", true);
                break;
        }
    }
}
