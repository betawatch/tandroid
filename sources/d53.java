// default package

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d53 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hib hibVar = (hib) obj;
                hibVar.a = true;
                hibVar.notifyDataSetChanged();
                break;
            case 1:
                db6 db6Var = (db6) obj;
                if (db6Var.S.isShowing()) {
                    db6Var.e();
                    break;
                }
                break;
            case 2:
                yw8 yw8Var = (yw8) obj;
                ProfileActivity profileActivity = yw8Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                yw8Var.a(false);
                yw8Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.z()) {
                        yw8Var.c();
                        break;
                    } else {
                        pm.i3(new nv8(yw8Var, (byte) 2), 500L);
                        break;
                    }
                }
                break;
            default:
                ((erf) obj).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hib hibVar = (hib) obj;
                hibVar.a = false;
                hibVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((db6) obj).dismiss();
                break;
            case 2:
            default:
                super.onInvalidated();
                break;
            case 3:
                ((erf) obj).f();
                break;
        }
    }
}
