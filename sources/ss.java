// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ss extends kc9 {
    public final Context c;
    public final /* synthetic */ ts d;

    public ss(ts tsVar, Context context) {
        this.d = tsVar;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 0;
    }

    @Override // rc9
    public final int b() {
        return this.d.H;
    }

    @Override // rc9
    public final int d(int i) {
        ts tsVar = this.d;
        if (i >= tsVar.y && i < tsVar.E) {
            return 0;
        }
        if (i == tsVar.F) {
            return 1;
        }
        return (i == tsVar.G || i == tsVar.x) ? 2 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        View view = od9Var.a;
        ts tsVar = this.d;
        ArrayList arrayList = tsVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                frb frbVar = (frb) view;
                if (i == tsVar.x) {
                    frbVar.setTopPadding(17);
                    frbVar.setBottomPadding(10);
                    frbVar.setText(of6.M0(tsVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    frbVar.setTopPadding(10);
                    frbVar.setBottomPadding(17);
                    frbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - tsVar.y;
        qs qsVar = (qs) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        qsVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        d19 d19Var = qsVar.f;
        i2 = ((e) tsVar).currentAccount;
        boolean D0 = gw6.d0(i2).D0(stickerSetCovered.set.id, true);
        qsVar.a(D0, false, false);
        zl6 zl6Var = tsVar.a;
        if (D0) {
            zl6Var.l(stickerSetCovered.set.id);
            if (d19Var != null) {
                d19Var.a(false, false);
            }
        } else {
            boolean z = zl6Var.h(stickerSetCovered.set.id) >= 0;
            if (d19Var != null) {
                d19Var.a(z, false);
            }
        }
        qsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            qs qsVar = new qs(context, true);
            uub.h(wtb.d6, null, qsVar);
            view = qsVar;
        } else if (i == 1) {
            view = new te6(context);
        } else if (i == 2) {
            view = new frb(context);
        }
        view.setLayoutParams(new ad9(-1, -2));
        return new vb9(view);
    }
}
