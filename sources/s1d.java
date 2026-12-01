// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s1d implements ib9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s1d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ib9
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t1d t1dVar = (t1d) obj;
                String M0 = ue6.M0(2131753723, null);
                StringBuilder l = m00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(ue6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(etb.w0(null, etb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = t1dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                t1dVar.n = strArr[i];
                t1dVar.E("", true);
                break;
            default:
                zi4 zi4Var = (zi4) obj;
                if (!(view instanceof yja)) {
                    if (!(view instanceof bka)) {
                        if (!(view instanceof uja)) {
                            if (!(view instanceof zx2)) {
                                if (view instanceof tg3) {
                                    zi4Var.e(i, view, ((tg3) view).getMessage(), 0);
                                    break;
                                }
                            } else {
                                zi4Var.e(i, view, ((zx2) view).getMessageObject(), 0);
                                break;
                            }
                        } else {
                            zi4Var.e(i, view, ((uja) view).getMessage(), 0);
                            break;
                        }
                    } else {
                        zi4Var.e(i, view, ((bka) view).getMessage(), 0);
                        break;
                    }
                } else {
                    zi4Var.e(i, view, ((yja) view).getMessage(), 0);
                    break;
                }
                break;
        }
    }
}
