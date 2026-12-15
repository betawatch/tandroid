// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ft extends zf9 {
    public final Context c;
    public final /* synthetic */ gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 0;
    }

    @Override // fg9
    public final int b() {
        return this.d.H;
    }

    @Override // fg9
    public final int d(int i) {
        gt gtVar = this.d;
        if (i >= gtVar.y && i < gtVar.E) {
            return 0;
        }
        if (i == gtVar.F) {
            return 1;
        }
        return (i == gtVar.G || i == gtVar.x) ? 2 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        View view = bh9Var.a;
        gt gtVar = this.d;
        ArrayList arrayList = gtVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                fvb fvbVar = (fvb) view;
                if (i == gtVar.x) {
                    fvbVar.setTopPadding(17);
                    fvbVar.setBottomPadding(10);
                    fvbVar.setText(fi6.M0(gtVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    fvbVar.setTopPadding(10);
                    fvbVar.setBottomPadding(17);
                    fvbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - gtVar.y;
        dt dtVar = (dt) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        dtVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        w49 w49Var = dtVar.f;
        i2 = ((e) gtVar).currentAccount;
        boolean D0 = my6.d0(i2).D0(stickerSetCovered.set.id, true);
        dtVar.a(D0, false, false);
        ro6 ro6Var = gtVar.a;
        if (D0) {
            ro6Var.l(stickerSetCovered.set.id);
            if (w49Var != null) {
                w49Var.a(false, false);
            }
        } else {
            boolean z = ro6Var.h(stickerSetCovered.set.id) >= 0;
            if (w49Var != null) {
                w49Var.a(z, false);
            }
        }
        dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            dt dtVar = new dt(context, true);
            xyb.h(vxb.X5, null, dtVar);
            view = dtVar;
        } else if (i == 1) {
            view = new kh6(context);
        } else if (i == 2) {
            view = new fvb(context);
        }
        view.setLayoutParams(new ng9(-1, -2));
        return new kf9(view);
    }
}
