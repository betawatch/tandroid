// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hu extends to9 {
    public final Context c;
    public final /* synthetic */ iu d;

    public hu(iu iuVar, Context context) {
        this.d = iuVar;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
    }

    @Override // zo9
    public final int b() {
        return this.d.K;
    }

    @Override // zo9
    public final int d(int i) {
        iu iuVar = this.d;
        if (i >= iuVar.y && i < iuVar.H) {
            return 0;
        }
        if (i == iuVar.I) {
            return 1;
        }
        return (i == iuVar.J || i == iuVar.x) ? 2 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        View view = vp9Var.a;
        iu iuVar = this.d;
        ArrayList arrayList = iuVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                s5c s5cVar = (s5c) view;
                if (i == iuVar.x) {
                    s5cVar.setTopPadding(17);
                    s5cVar.setBottomPadding(10);
                    s5cVar.setText(xo6.M0(iuVar.L == 5 ? 2131754088 : 2131754077, null));
                    return;
                } else {
                    s5cVar.setTopPadding(10);
                    s5cVar.setBottomPadding(17);
                    s5cVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - iuVar.y;
        fu fuVar = (fu) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        fuVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        md9 md9Var = fuVar.f;
        i2 = ((e) iuVar).currentAccount;
        boolean E0 = x57.e0(i2).E0(stickerSetCovered.set.id, true);
        fuVar.a(E0, false, false);
        mv6 mv6Var = iuVar.a;
        if (E0) {
            mv6Var.l(stickerSetCovered.set.id);
            if (md9Var != null) {
                md9Var.a(false, false);
            }
        } else {
            boolean z = mv6Var.h(stickerSetCovered.set.id) >= 0;
            if (md9Var != null) {
                md9Var.a(z, false);
            }
        }
        fuVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            fu fuVar = new fu(context, true);
            n9c.h(l8c.X5, null, fuVar);
            view = fuVar;
        } else if (i == 1) {
            view = new co6(context);
        } else if (i == 2) {
            view = new s5c(context);
        }
        view.setLayoutParams(new hp9(-1, -2));
        return new eo9(view);
    }
}
