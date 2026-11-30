// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o0d implements fa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o0d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fa9
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p0d p0dVar = (p0d) obj;
                String M0 = xd6.M0(2131753723, null);
                StringBuilder l = b00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(xd6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(xrb.w0(null, xrb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = p0dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                p0dVar.n = strArr[i];
                p0dVar.E("", true);
                break;
            default:
                ci4 ci4Var = (ci4) obj;
                if (!(view instanceof sia)) {
                    if (!(view instanceof via)) {
                        if (!(view instanceof oia)) {
                            if (!(view instanceof gx2)) {
                                if (view instanceof ag3) {
                                    ci4Var.e(i, view, ((ag3) view).getMessage(), 0);
                                    break;
                                }
                            } else {
                                ci4Var.e(i, view, ((gx2) view).getMessageObject(), 0);
                                break;
                            }
                        } else {
                            ci4Var.e(i, view, ((oia) view).getMessage(), 0);
                            break;
                        }
                    } else {
                        ci4Var.e(i, view, ((via) view).getMessage(), 0);
                        break;
                    }
                } else {
                    ci4Var.e(i, view, ((sia) view).getMessage(), 0);
                    break;
                }
                break;
        }
    }
}
