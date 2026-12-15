// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ft extends fg9 {
    public final Context c;
    public final /* synthetic */ gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 0;
    }

    @Override // lg9
    public final int b() {
        return this.d.H;
    }

    @Override // lg9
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

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        View view = hh9Var.a;
        gt gtVar = this.d;
        ArrayList arrayList = gtVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                qvb qvbVar = (qvb) view;
                if (i == gtVar.x) {
                    qvbVar.setTopPadding(17);
                    qvbVar.setBottomPadding(10);
                    qvbVar.setText(ki6.M0(gtVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    qvbVar.setTopPadding(10);
                    qvbVar.setBottomPadding(17);
                    qvbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - gtVar.y;
        dt dtVar = (dt) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        dtVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        c59 c59Var = dtVar.f;
        i2 = ((e) gtVar).currentAccount;
        boolean D0 = sy6.d0(i2).D0(stickerSetCovered.set.id, true);
        dtVar.a(D0, false, false);
        wo6 wo6Var = gtVar.a;
        if (D0) {
            wo6Var.l(stickerSetCovered.set.id);
            if (c59Var != null) {
                c59Var.a(false, false);
            }
        } else {
            boolean z = wo6Var.h(stickerSetCovered.set.id) >= 0;
            if (c59Var != null) {
                c59Var.a(z, false);
            }
        }
        dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            dt dtVar = new dt(context, true);
            izb.h(gyb.X5, null, dtVar);
            view = dtVar;
        } else if (i == 1) {
            view = new ph6(context);
        } else if (i == 2) {
            view = new qvb(context);
        }
        view.setLayoutParams(new tg9(-1, -2));
        return new qf9(view);
    }
}
