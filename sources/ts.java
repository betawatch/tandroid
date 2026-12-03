// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ts extends lc9 {
    public final Context c;
    public final /* synthetic */ us d;

    public ts(us usVar, Context context) {
        this.d = usVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
    }

    @Override // sc9
    public final int b() {
        return this.d.H;
    }

    @Override // sc9
    public final int d(int i) {
        us usVar = this.d;
        if (i >= usVar.y && i < usVar.E) {
            return 0;
        }
        if (i == usVar.F) {
            return 1;
        }
        return (i == usVar.G || i == usVar.x) ? 2 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        View view = pd9Var.a;
        us usVar = this.d;
        ArrayList arrayList = usVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                grb grbVar = (grb) view;
                if (i == usVar.x) {
                    grbVar.setTopPadding(17);
                    grbVar.setBottomPadding(10);
                    grbVar.setText(qf6.M0(usVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    grbVar.setTopPadding(10);
                    grbVar.setBottomPadding(17);
                    grbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - usVar.y;
        rs rsVar = (rs) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        rsVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        e19 e19Var = rsVar.f;
        i2 = ((e) usVar).currentAccount;
        boolean D0 = iw6.d0(i2).D0(stickerSetCovered.set.id, true);
        rsVar.a(D0, false, false);
        bm6 bm6Var = usVar.a;
        if (D0) {
            bm6Var.l(stickerSetCovered.set.id);
            if (e19Var != null) {
                e19Var.a(false, false);
            }
        } else {
            boolean z = bm6Var.h(stickerSetCovered.set.id) >= 0;
            if (e19Var != null) {
                e19Var.a(z, false);
            }
        }
        rsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            rs rsVar = new rs(context, true);
            uub.h(wtb.d6, null, rsVar);
            view = rsVar;
        } else if (i == 1) {
            view = new ve6(context);
        } else if (i == 2) {
            view = new grb(context);
        }
        view.setLayoutParams(new bd9(-1, -2));
        return new wb9(view);
    }
}
