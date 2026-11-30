// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f53 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                djb djbVar = (djb) obj;
                djbVar.a = true;
                djbVar.notifyDataSetChanged();
                break;
            case 1:
                y96 y96Var = (y96) obj;
                if (y96Var.P.isShowing()) {
                    y96Var.g();
                    break;
                }
                break;
            case 2:
                nv8 nv8Var = (nv8) obj;
                ProfileActivity profileActivity = nv8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                nv8Var.a(false);
                nv8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        nv8Var.c();
                        break;
                    } else {
                        hl.e3(new hk8(nv8Var, (byte) 11), 500L);
                        break;
                    }
                }
                break;
            default:
                ((emc) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                djb djbVar = (djb) obj;
                djbVar.a = false;
                djbVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((y96) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((emc) obj).f();
                break;
        }
    }
}
