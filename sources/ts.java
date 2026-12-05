// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ts extends sd9 {
    public final Context c;
    public final /* synthetic */ us d;

    public ts(us usVar, Context context) {
        this.d = usVar;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
    }

    @Override // yd9
    public final int b() {
        return this.d.H;
    }

    @Override // yd9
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

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        View view = ue9Var.a;
        us usVar = this.d;
        ArrayList arrayList = usVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                tsb tsbVar = (tsb) view;
                if (i == usVar.x) {
                    tsbVar.setTopPadding(17);
                    tsbVar.setBottomPadding(10);
                    tsbVar.setText(ag6.M0(usVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    tsbVar.setTopPadding(10);
                    tsbVar.setBottomPadding(17);
                    tsbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - usVar.y;
        rs rsVar = (rs) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        rsVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        l29 l29Var = rsVar.f;
        i2 = ((e) usVar).currentAccount;
        boolean D0 = sw6.d0(i2).D0(stickerSetCovered.set.id, true);
        rsVar.a(D0, false, false);
        lm6 lm6Var = usVar.a;
        if (D0) {
            lm6Var.l(stickerSetCovered.set.id);
            if (l29Var != null) {
                l29Var.a(false, false);
            }
        } else {
            boolean z = lm6Var.h(stickerSetCovered.set.id) >= 0;
            if (l29Var != null) {
                l29Var.a(z, false);
            }
        }
        rsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            rs rsVar = new rs(context, true);
            jwb.h(lvb.d6, null, rsVar);
            view = rsVar;
        } else if (i == 1) {
            view = new ff6(context);
        } else if (i == 2) {
            view = new tsb(context);
        }
        view.setLayoutParams(new ge9(-1, -2));
        return new dd9(view);
    }
}
