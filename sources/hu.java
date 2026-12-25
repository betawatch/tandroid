// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hu extends tn9 {
    public final Context c;
    public final /* synthetic */ iu d;

    public hu(iu iuVar, Context context) {
        this.d = iuVar;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 0;
    }

    @Override // zn9
    public final int b() {
        return this.d.K;
    }

    @Override // zn9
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        View view = vo9Var.a;
        iu iuVar = this.d;
        ArrayList arrayList = iuVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                m4c m4cVar = (m4c) view;
                if (i == iuVar.x) {
                    m4cVar.setTopPadding(17);
                    m4cVar.setBottomPadding(10);
                    m4cVar.setText(uo6.M0(iuVar.L == 5 ? 2131754088 : 2131754077, null));
                    return;
                } else {
                    m4cVar.setTopPadding(10);
                    m4cVar.setBottomPadding(17);
                    m4cVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - iuVar.y;
        fu fuVar = (fu) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        fuVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        mc9 mc9Var = fuVar.f;
        i2 = ((e) iuVar).currentAccount;
        boolean E0 = i57.e0(i2).E0(stickerSetCovered.set.id, true);
        fuVar.a(E0, false, false);
        jv6 jv6Var = iuVar.a;
        if (E0) {
            jv6Var.l(stickerSetCovered.set.id);
            if (mc9Var != null) {
                mc9Var.a(false, false);
            }
        } else {
            boolean z = jv6Var.h(stickerSetCovered.set.id) >= 0;
            if (mc9Var != null) {
                mc9Var.a(z, false);
            }
        }
        fuVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            fu fuVar = new fu(context, true);
            f8c.h(d7c.X5, null, fuVar);
            view = fuVar;
        } else if (i == 1) {
            view = new zn6(context);
        } else if (i == 2) {
            view = new m4c(context);
        }
        view.setLayoutParams(new ho9(-1, -2));
        return new en9(view);
    }
}
