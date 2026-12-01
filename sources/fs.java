// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fs extends tb9 {
    public final Context c;
    public final /* synthetic */ gs d;

    public fs(gs gsVar, Context context) {
        this.d = gsVar;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    @Override // cc9
    public final int b() {
        return this.d.H;
    }

    @Override // cc9
    public final int d(int i) {
        gs gsVar = this.d;
        if (i >= gsVar.y && i < gsVar.E) {
            return 0;
        }
        if (i == gsVar.F) {
            return 1;
        }
        return (i == gsVar.G || i == gsVar.x) ? 2 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        View view = zc9Var.a;
        gs gsVar = this.d;
        ArrayList arrayList = gsVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                nqb nqbVar = (nqb) view;
                if (i == gsVar.x) {
                    nqbVar.setTopPadding(17);
                    nqbVar.setBottomPadding(10);
                    nqbVar.setText(ue6.M0(gsVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    nqbVar.setTopPadding(10);
                    nqbVar.setBottomPadding(17);
                    nqbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - gsVar.y;
        ds dsVar = (ds) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        dsVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        n09 n09Var = dsVar.f;
        i2 = ((e) gsVar).currentAccount;
        boolean D0 = nv6.d0(i2).D0(stickerSetCovered.set.id, true);
        dsVar.a(D0, false, false);
        fl6 fl6Var = gsVar.a;
        if (D0) {
            fl6Var.l(stickerSetCovered.set.id);
            if (n09Var != null) {
                n09Var.a(false, false);
            }
        } else {
            boolean z = fl6Var.h(stickerSetCovered.set.id) >= 0;
            if (n09Var != null) {
                n09Var.a(z, false);
            }
        }
        dsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            ds dsVar = new ds(context, true);
            cub.h(etb.d6, null, dsVar);
            view = dsVar;
        } else if (i == 1) {
            view = new zd6(context);
        } else if (i == 2) {
            view = new nqb(context);
        }
        view.setLayoutParams(new lc9(-1, -2));
        return new eb9(view);
    }
}
