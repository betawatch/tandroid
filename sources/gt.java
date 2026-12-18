// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gt extends an9 {
    public final Context c;
    public final /* synthetic */ ht d;

    public gt(ht htVar, Context context) {
        this.d = htVar;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
    }

    @Override // gn9
    public final int b() {
        return this.d.K;
    }

    @Override // gn9
    public final int d(int i) {
        ht htVar = this.d;
        if (i >= htVar.y && i < htVar.H) {
            return 0;
        }
        if (i == htVar.I) {
            return 1;
        }
        return (i == htVar.J || i == htVar.x) ? 2 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        View view = co9Var.a;
        ht htVar = this.d;
        ArrayList arrayList = htVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                r3c r3cVar = (r3c) view;
                if (i == htVar.x) {
                    r3cVar.setTopPadding(17);
                    r3cVar.setBottomPadding(10);
                    r3cVar.setText(on6.M0(htVar.L == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    r3cVar.setTopPadding(10);
                    r3cVar.setBottomPadding(17);
                    r3cVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - htVar.y;
        et etVar = (et) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        etVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        ub9 ub9Var = etVar.f;
        i2 = ((e) htVar).currentAccount;
        boolean D0 = l47.d0(i2).D0(stickerSetCovered.set.id, true);
        etVar.a(D0, false, false);
        cu6 cu6Var = htVar.a;
        if (D0) {
            cu6Var.l(stickerSetCovered.set.id);
            if (ub9Var != null) {
                ub9Var.a(false, false);
            }
        } else {
            boolean z = cu6Var.h(stickerSetCovered.set.id) >= 0;
            if (ub9Var != null) {
                ub9Var.a(z, false);
            }
        }
        etVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            et etVar = new et(context, true);
            m7c.h(j6c.X5, null, etVar);
            view = etVar;
        } else if (i == 1) {
            view = new tm6(context);
        } else if (i == 2) {
            view = new r3c(context);
        }
        view.setLayoutParams(new on9(-1, -2));
        return new lm9(view);
    }
}
