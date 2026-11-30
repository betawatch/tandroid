// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gs extends qa9 {
    public final Context c;
    public final /* synthetic */ hs d;

    public gs(hs hsVar, Context context) {
        this.d = hsVar;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
    }

    @Override // xa9
    public final int b() {
        return this.d.H;
    }

    @Override // xa9
    public final int d(int i) {
        hs hsVar = this.d;
        if (i >= hsVar.y && i < hsVar.E) {
            return 0;
        }
        if (i == hsVar.F) {
            return 1;
        }
        return (i == hsVar.G || i == hsVar.x) ? 2 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        View view = ub9Var.a;
        hs hsVar = this.d;
        ArrayList arrayList = hsVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                fpb fpbVar = (fpb) view;
                if (i == hsVar.x) {
                    fpbVar.setTopPadding(17);
                    fpbVar.setBottomPadding(10);
                    fpbVar.setText(xd6.M0(hsVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    fpbVar.setTopPadding(10);
                    fpbVar.setBottomPadding(17);
                    fpbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - hsVar.y;
        es esVar = (es) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        esVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        jz8 jz8Var = esVar.f;
        i2 = ((e) hsVar).currentAccount;
        boolean D0 = qu6.d0(i2).D0(stickerSetCovered.set.id, true);
        esVar.a(D0, false, false);
        ik6 ik6Var = hsVar.a;
        if (D0) {
            ik6Var.l(stickerSetCovered.set.id);
            if (jz8Var != null) {
                jz8Var.a(false, false);
            }
        } else {
            boolean z = ik6Var.h(stickerSetCovered.set.id) >= 0;
            if (jz8Var != null) {
                jz8Var.a(z, false);
            }
        }
        esVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            es esVar = new es(context, true);
            vsb.h(xrb.d6, null, esVar);
            view = esVar;
        } else if (i == 1) {
            view = new cd6(context);
        } else if (i == 2) {
            view = new fpb(context);
        }
        view.setLayoutParams(new gb9(-1, -2));
        return new ba9(view);
    }
}
