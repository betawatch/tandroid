// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class et extends xe9 {
    public final Context c;
    public final /* synthetic */ ft d;

    public et(ft ftVar, Context context) {
        this.d = ftVar;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 0;
    }

    @Override // df9
    public final int b() {
        return this.d.H;
    }

    @Override // df9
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

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        View view = zf9Var.a;
        ft ftVar = this.d;
        ArrayList arrayList = ftVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                rtb rtbVar = (rtb) view;
                if (i == ftVar.x) {
                    rtbVar.setTopPadding(17);
                    rtbVar.setBottomPadding(10);
                    rtbVar.setText(jh6.M0(ftVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    rtbVar.setTopPadding(10);
                    rtbVar.setBottomPadding(17);
                    rtbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - ftVar.y;
        ct ctVar = (ct) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        ctVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        u39 u39Var = ctVar.f;
        i2 = ((e) ftVar).currentAccount;
        boolean D0 = rx6.d0(i2).D0(stickerSetCovered.set.id, true);
        ctVar.a(D0, false, false);
        vn6 vn6Var = ftVar.a;
        if (D0) {
            vn6Var.l(stickerSetCovered.set.id);
            if (u39Var != null) {
                u39Var.a(false, false);
            }
        } else {
            boolean z = vn6Var.h(stickerSetCovered.set.id) >= 0;
            if (u39Var != null) {
                u39Var.a(z, false);
            }
        }
        ctVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            ct ctVar = new ct(context, true);
            hxb.h(jwb.d6, null, ctVar);
            view = ctVar;
        } else if (i == 1) {
            view = new og6(context);
        } else if (i == 2) {
            view = new rtb(context);
        }
        view.setLayoutParams(new lf9(-1, -2));
        return new ie9(view);
    }
}
