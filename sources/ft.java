// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ft extends ai9 {
    public final Context c;
    public final /* synthetic */ gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 0;
    }

    @Override // gi9
    public final int b() {
        return this.d.H;
    }

    @Override // gi9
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

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        View view = cj9Var.a;
        gt gtVar = this.d;
        ArrayList arrayList = gtVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                wxb wxbVar = (wxb) view;
                if (i == gtVar.x) {
                    wxbVar.setTopPadding(17);
                    wxbVar.setBottomPadding(10);
                    wxbVar.setText(wi6.M0(gtVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    wxbVar.setTopPadding(10);
                    wxbVar.setBottomPadding(17);
                    wxbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - gtVar.y;
        dt dtVar = (dt) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        dtVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        w69 w69Var = dtVar.f;
        i2 = ((e) gtVar).currentAccount;
        boolean E0 = uz6.e0(i2).E0(stickerSetCovered.set.id, true);
        dtVar.a(E0, false, false);
        kp6 kp6Var = gtVar.a;
        if (E0) {
            kp6Var.l(stickerSetCovered.set.id);
            if (w69Var != null) {
                w69Var.a(false, false);
            }
        } else {
            boolean z = kp6Var.h(stickerSetCovered.set.id) >= 0;
            if (w69Var != null) {
                w69Var.a(z, false);
            }
        }
        dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            dt dtVar = new dt(context, true);
            r1c.h(p0c.X5, null, dtVar);
            view = dtVar;
        } else if (i == 1) {
            view = new bi6(context);
        } else if (i == 2) {
            view = new wxb(context);
        }
        view.setLayoutParams(new oi9(-1, -2));
        return new lh9(view);
    }
}
