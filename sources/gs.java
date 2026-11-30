// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gs extends k99 {
    public final Context c;
    public final /* synthetic */ hs d;

    public gs(hs hsVar, Context context) {
        this.d = hsVar;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
    }

    @Override // r99
    public final int b() {
        return this.d.H;
    }

    @Override // r99
    public final int d(int i) {
        hs hsVar = this.d;
        if (i >= hsVar.y && i < hsVar.E) {
            return 0;
        }
        if (i == hsVar.F) {
            return 1;
        }
        return (i == hsVar.G || i == hsVar.x) ? 2 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        View view = na9Var.a;
        hs hsVar = this.d;
        ArrayList arrayList = hsVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                xnb xnbVar = (xnb) view;
                if (i == hsVar.x) {
                    xnbVar.setTopPadding(17);
                    xnbVar.setBottomPadding(10);
                    xnbVar.setText(sc6.M0(hsVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    xnbVar.setTopPadding(10);
                    xnbVar.setBottomPadding(17);
                    xnbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - hsVar.y;
        es esVar = (es) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        esVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        ay8 ay8Var = esVar.f;
        i2 = ((e) hsVar).currentAccount;
        boolean D0 = ot6.d0(i2).D0(stickerSetCovered.set.id, true);
        esVar.a(D0, false, false);
        ej6 ej6Var = hsVar.a;
        if (D0) {
            ej6Var.l(stickerSetCovered.set.id);
            if (ay8Var != null) {
                ay8Var.a(false, false);
            }
        } else {
            boolean z = ej6Var.h(stickerSetCovered.set.id) >= 0;
            if (ay8Var != null) {
                ay8Var.a(z, false);
            }
        }
        esVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            es esVar = new es(context, true);
            nrb.h(pqb.d6, null, esVar);
            view = esVar;
        } else if (i == 1) {
            view = new yb6(context);
        } else if (i == 2) {
            view = new xnb(context);
        }
        view.setLayoutParams(new z99(-1, -2));
        return new v89(view);
    }
}
