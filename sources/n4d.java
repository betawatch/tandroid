// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n4d implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qd9
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o4d o4dVar = (o4d) obj;
                String M0 = fg6.M0(2131753723, null);
                StringBuilder l = f10.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(fg6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(svb.x0(null, svb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = o4dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                o4dVar.n = strArr[i];
                o4dVar.E("", true);
                break;
            default:
                gk4 gk4Var = (gk4) obj;
                if (!(view instanceof hma)) {
                    if (!(view instanceof kma)) {
                        if (!(view instanceof cma)) {
                            if (!(view instanceof xy2)) {
                                if (view instanceof sh3) {
                                    gk4Var.e(i, view, ((sh3) view).getMessage(), 0);
                                    break;
                                }
                            } else {
                                gk4Var.e(i, view, ((xy2) view).getMessageObject(), 0);
                                break;
                            }
                        } else {
                            gk4Var.e(i, view, ((cma) view).getMessage(), 0);
                            break;
                        }
                    } else {
                        gk4Var.e(i, view, ((kma) view).getMessage(), 0);
                        break;
                    }
                } else {
                    gk4Var.e(i, view, ((hma) view).getMessage(), 0);
                    break;
                }
                break;
        }
    }
}
