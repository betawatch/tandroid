// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ft extends dg9 {
    public final Context c;
    public final /* synthetic */ gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 0;
    }

    @Override // jg9
    public final int b() {
        return this.d.H;
    }

    @Override // jg9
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

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        View view = fh9Var.a;
        gt gtVar = this.d;
        ArrayList arrayList = gtVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                ovb ovbVar = (ovb) view;
                if (i == gtVar.x) {
                    ovbVar.setTopPadding(17);
                    ovbVar.setBottomPadding(10);
                    ovbVar.setText(ii6.M0(gtVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    ovbVar.setTopPadding(10);
                    ovbVar.setBottomPadding(17);
                    ovbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - gtVar.y;
        dt dtVar = (dt) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        dtVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        a59 a59Var = dtVar.f;
        i2 = ((e) gtVar).currentAccount;
        boolean D0 = qy6.d0(i2).D0(stickerSetCovered.set.id, true);
        dtVar.a(D0, false, false);
        uo6 uo6Var = gtVar.a;
        if (D0) {
            uo6Var.l(stickerSetCovered.set.id);
            if (a59Var != null) {
                a59Var.a(false, false);
            }
        } else {
            boolean z = uo6Var.h(stickerSetCovered.set.id) >= 0;
            if (a59Var != null) {
                a59Var.a(z, false);
            }
        }
        dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            dt dtVar = new dt(context, true);
            gzb.h(eyb.X5, null, dtVar);
            view = dtVar;
        } else if (i == 1) {
            view = new nh6(context);
        } else if (i == 2) {
            view = new ovb(context);
        }
        view.setLayoutParams(new rg9(-1, -2));
        return new of9(view);
    }
}
