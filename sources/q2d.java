// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q2d implements zb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zb9
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r2d r2dVar = (r2d) obj;
                String M0 = of6.M0(2131753723, null);
                StringBuilder l = z00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(of6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(wtb.w0(null, wtb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = r2dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                r2dVar.n = strArr[i];
                r2dVar.E("", true);
                break;
            default:
                tj4 tj4Var = (tj4) obj;
                if (!(view instanceof nka)) {
                    if (!(view instanceof qka)) {
                        if (!(view instanceof jka)) {
                            if (!(view instanceof sy2)) {
                                if (view instanceof mh3) {
                                    tj4Var.e(i, view, ((mh3) view).getMessage(), 0);
                                    break;
                                }
                            } else {
                                tj4Var.e(i, view, ((sy2) view).getMessageObject(), 0);
                                break;
                            }
                        } else {
                            tj4Var.e(i, view, ((jka) view).getMessage(), 0);
                            break;
                        }
                    } else {
                        tj4Var.e(i, view, ((qka) view).getMessage(), 0);
                        break;
                    }
                } else {
                    tj4Var.e(i, view, ((nka) view).getMessage(), 0);
                    break;
                }
                break;
        }
    }
}
