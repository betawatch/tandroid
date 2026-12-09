// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class et extends gf9 {
    public final Context c;
    public final /* synthetic */ ft d;

    public et(ft ftVar, Context context) {
        this.d = ftVar;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 0;
    }

    @Override // mf9
    public final int b() {
        return this.d.H;
    }

    @Override // mf9
    public final int d(int i) {
        ft ftVar = this.d;
        if (i >= ftVar.y && i < ftVar.E) {
            return 0;
        }
        if (i == ftVar.F) {
            return 1;
        }
        return (i == ftVar.G || i == ftVar.x) ? 2 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        View view = ig9Var.a;
        ft ftVar = this.d;
        ArrayList arrayList = ftVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                wtb wtbVar = (wtb) view;
                if (i == ftVar.x) {
                    wtbVar.setTopPadding(17);
                    wtbVar.setBottomPadding(10);
                    wtbVar.setText(kh6.M0(ftVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    wtbVar.setTopPadding(10);
                    wtbVar.setBottomPadding(17);
                    wtbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - ftVar.y;
        ct ctVar = (ct) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        ctVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        f49 f49Var = ctVar.f;
        i2 = ((e) ftVar).currentAccount;
        boolean D0 = dy6.d0(i2).D0(stickerSetCovered.set.id, true);
        ctVar.a(D0, false, false);
        wn6 wn6Var = ftVar.a;
        if (D0) {
            wn6Var.l(stickerSetCovered.set.id);
            if (f49Var != null) {
                f49Var.a(false, false);
            }
        } else {
            boolean z = wn6Var.h(stickerSetCovered.set.id) >= 0;
            if (f49Var != null) {
                f49Var.a(z, false);
            }
        }
        ctVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            ct ctVar = new ct(context, true);
            lxb.h(nwb.d6, null, ctVar);
            view = ctVar;
        } else if (i == 1) {
            view = new pg6(context);
        } else if (i == 2) {
            view = new wtb(context);
        }
        view.setLayoutParams(new uf9(-1, -2));
        return new re9(view);
    }
}
