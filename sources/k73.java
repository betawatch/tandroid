// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k73 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                trb trbVar = (trb) obj;
                trbVar.a = true;
                trbVar.notifyDataSetChanged();
                break;
            case 1:
                xe6 xe6Var = (xe6) obj;
                if (xe6Var.P.isShowing()) {
                    xe6Var.f();
                    break;
                }
                break;
            case 2:
                q29 q29Var = (q29) obj;
                ProfileActivity profileActivity = q29Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                q29Var.a(false);
                q29Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        q29Var.c();
                        break;
                    } else {
                        bm.h3(new zm8(q29Var, (byte) 23), 500L);
                        break;
                    }
                }
                break;
            default:
                ((yvc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                trb trbVar = (trb) obj;
                trbVar.a = false;
                trbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((xe6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((yvc) obj).f();
                break;
        }
    }
}
