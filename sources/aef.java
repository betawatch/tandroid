// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aef implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aef(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o79
    public final void f(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((TwoStepVerificationActivity) obj).s0(i);
                break;
            case 1:
                ((WallpapersListActivity) obj).L0(i);
                break;
            default:
                d5g d5gVar = (d5g) obj;
                String M0 = md6.M0(2131753692, null);
                StringBuilder l = b50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(md6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(eve.v0(null, eve.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = d5gVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.Q("", true);
                d5gVar.n = strArr[i];
                d5gVar.E("", true);
                break;
        }
    }
}
