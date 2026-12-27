// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fu extends on9 {
    public final Context c;
    public final /* synthetic */ gu d;

    public fu(gu guVar, Context context) {
        this.d = guVar;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    @Override // un9
    public final int b() {
        return this.d.K;
    }

    @Override // un9
    public final int d(int i) {
        gu guVar = this.d;
        if (i >= guVar.y && i < guVar.H) {
            return 0;
        }
        if (i == guVar.I) {
            return 1;
        }
        return (i == guVar.J || i == guVar.x) ? 2 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        View view = qo9Var.a;
        gu guVar = this.d;
        ArrayList arrayList = guVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                ond ondVar = (ond) view;
                if (i == guVar.x) {
                    ondVar.setTopPadding(17);
                    ondVar.setBottomPadding(10);
                    ondVar.setText(oo6.M0(guVar.L == 5 ? 2131754088 : 2131754077, null));
                    return;
                } else {
                    ondVar.setTopPadding(10);
                    ondVar.setBottomPadding(17);
                    ondVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - guVar.y;
        du duVar = (du) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        duVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        ic9 ic9Var = duVar.f;
        i2 = ((e) guVar).currentAccount;
        boolean E0 = c57.e0(i2).E0(stickerSetCovered.set.id, true);
        duVar.a(E0, false, false);
        dv6 dv6Var = guVar.a;
        if (E0) {
            dv6Var.l(stickerSetCovered.set.id);
            if (ic9Var != null) {
                ic9Var.a(false, false);
            }
        } else {
            boolean z = dv6Var.h(stickerSetCovered.set.id) >= 0;
            if (ic9Var != null) {
                ic9Var.a(z, false);
            }
        }
        duVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            du duVar = new du(context, true);
            hrd.h(fqd.X5, null, duVar);
            view = duVar;
        } else if (i == 1) {
            view = new tn6(context);
        } else if (i == 2) {
            view = new ond(context);
        }
        view.setLayoutParams(new co9(-1, -2));
        return new zm9(view);
    }
}
