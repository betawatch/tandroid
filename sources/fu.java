// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fu extends no9 {
    public final Context c;
    public final /* synthetic */ gu d;

    public fu(gu guVar, Context context) {
        this.d = guVar;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    @Override // to9
    public final int b() {
        return this.d.K;
    }

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        View view = pp9Var.a;
        gu guVar = this.d;
        ArrayList arrayList = guVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                xod xodVar = (xod) view;
                if (i == guVar.x) {
                    xodVar.setTopPadding(17);
                    xodVar.setBottomPadding(10);
                    xodVar.setText(qo6.M0(guVar.L == 5 ? 2131754088 : 2131754077, null));
                    return;
                } else {
                    xodVar.setTopPadding(10);
                    xodVar.setBottomPadding(17);
                    xodVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - guVar.y;
        du duVar = (du) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        duVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        id9 id9Var = duVar.f;
        i2 = ((e) guVar).currentAccount;
        boolean E0 = q57.e0(i2).E0(stickerSetCovered.set.id, true);
        duVar.a(E0, false, false);
        fv6 fv6Var = guVar.a;
        if (E0) {
            fv6Var.l(stickerSetCovered.set.id);
            if (id9Var != null) {
                id9Var.a(false, false);
            }
        } else {
            boolean z = fv6Var.h(stickerSetCovered.set.id) >= 0;
            if (id9Var != null) {
                id9Var.a(z, false);
            }
        }
        duVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            du duVar = new du(context, true);
            qsd.h(ord.X5, null, duVar);
            view = duVar;
        } else if (i == 1) {
            view = new vn6(context);
        } else if (i == 2) {
            view = new xod(context);
        }
        view.setLayoutParams(new bp9(-1, -2));
        return new yn9(view);
    }
}
