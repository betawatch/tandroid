// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ss extends lc9 {
    public final Context c;
    public final /* synthetic */ ts d;

    public ss(ts tsVar, Context context) {
        this.d = tsVar;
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
        ts tsVar = this.d;
        if (i >= tsVar.y && i < tsVar.E) {
            return 0;
        }
        if (i == tsVar.F) {
            return 1;
        }
        return (i == tsVar.G || i == tsVar.x) ? 2 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        View view = pd9Var.a;
        ts tsVar = this.d;
        ArrayList arrayList = tsVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                grb grbVar = (grb) view;
                if (i == tsVar.x) {
                    grbVar.setTopPadding(17);
                    grbVar.setBottomPadding(10);
                    grbVar.setText(pf6.M0(tsVar.I == 5 ? 2131754120 : 2131754109, null));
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
        int i3 = i - tsVar.y;
        qs qsVar = (qs) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        qsVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        e19 e19Var = qsVar.f;
        i2 = ((e) tsVar).currentAccount;
        boolean D0 = hw6.d0(i2).D0(stickerSetCovered.set.id, true);
        qsVar.a(D0, false, false);
        am6 am6Var = tsVar.a;
        if (D0) {
            am6Var.l(stickerSetCovered.set.id);
            if (e19Var != null) {
                e19Var.a(false, false);
            }
        } else {
            boolean z = am6Var.h(stickerSetCovered.set.id) >= 0;
            if (e19Var != null) {
                e19Var.a(z, false);
            }
        }
        qsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            qs qsVar = new qs(context, true);
            vub.h(xtb.d6, null, qsVar);
            view = qsVar;
        } else if (i == 1) {
            view = new ue6(context);
        } else if (i == 2) {
            view = new grb(context);
        }
        view.setLayoutParams(new bd9(-1, -2));
        return new wb9(view);
    }
}
