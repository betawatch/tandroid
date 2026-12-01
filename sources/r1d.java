// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r1d implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r1d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hb9
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s1d s1dVar = (s1d) obj;
                String M0 = ve6.M0(2131753723, null);
                StringBuilder l = m00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(ve6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(ctb.w0(null, ctb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = s1dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                s1dVar.n = strArr[i];
                s1dVar.E("", true);
                break;
            default:
                aj4 aj4Var = (aj4) obj;
                if (!(view instanceof xja)) {
                    if (!(view instanceof aka)) {
                        if (!(view instanceof tja)) {
                            if (!(view instanceof zx2)) {
                                if (view instanceof tg3) {
                                    aj4Var.e(i, view, ((tg3) view).getMessage(), 0);
                                    break;
                                }
                            } else {
                                aj4Var.e(i, view, ((zx2) view).getMessageObject(), 0);
                                break;
                            }
                        } else {
                            aj4Var.e(i, view, ((tja) view).getMessage(), 0);
                            break;
                        }
                    } else {
                        aj4Var.e(i, view, ((aka) view).getMessage(), 0);
                        break;
                    }
                } else {
                    aj4Var.e(i, view, ((xja) view).getMessage(), 0);
                    break;
                }
                break;
        }
    }
}
