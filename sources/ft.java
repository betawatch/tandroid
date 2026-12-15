// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ft extends cg9 {
    public final Context c;
    public final /* synthetic */ gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 0;
    }

    @Override // ig9
    public final int b() {
        return this.d.H;
    }

    @Override // ig9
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

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        View view = eh9Var.a;
        gt gtVar = this.d;
        ArrayList arrayList = gtVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                mvb mvbVar = (mvb) view;
                if (i == gtVar.x) {
                    mvbVar.setTopPadding(17);
                    mvbVar.setBottomPadding(10);
                    mvbVar.setText(hi6.M0(gtVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    mvbVar.setTopPadding(10);
                    mvbVar.setBottomPadding(17);
                    mvbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - gtVar.y;
        dt dtVar = (dt) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        dtVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        z49 z49Var = dtVar.f;
        i2 = ((e) gtVar).currentAccount;
        boolean D0 = py6.d0(i2).D0(stickerSetCovered.set.id, true);
        dtVar.a(D0, false, false);
        to6 to6Var = gtVar.a;
        if (D0) {
            to6Var.l(stickerSetCovered.set.id);
            if (z49Var != null) {
                z49Var.a(false, false);
            }
        } else {
            boolean z = to6Var.h(stickerSetCovered.set.id) >= 0;
            if (z49Var != null) {
                z49Var.a(z, false);
            }
        }
        dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            dt dtVar = new dt(context, true);
            ezb.h(cyb.X5, null, dtVar);
            view = dtVar;
        } else if (i == 1) {
            view = new mh6(context);
        } else if (i == 2) {
            view = new mvb(context);
        }
        view.setLayoutParams(new qg9(-1, -2));
        return new nf9(view);
    }
}
