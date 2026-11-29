// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gt extends t99 {
    public final Context c;
    public final /* synthetic */ ht d;

    public gt(ht htVar, Context context) {
        this.d = htVar;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
    }

    @Override // aa9
    public final int b() {
        return this.d.H;
    }

    @Override // aa9
    public final int d(int i) {
        ht htVar = this.d;
        if (i >= htVar.y && i < htVar.E) {
            return 0;
        }
        if (i == htVar.F) {
            return 1;
        }
        return (i == htVar.G || i == htVar.x) ? 2 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        View view = xa9Var.a;
        ht htVar = this.d;
        ArrayList arrayList = htVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                job jobVar = (job) view;
                if (i == htVar.x) {
                    jobVar.setTopPadding(17);
                    jobVar.setBottomPadding(10);
                    jobVar.setText(nd6.M0(htVar.I == 5 ? 2131754096 : 2131754085, null));
                    return;
                } else {
                    jobVar.setTopPadding(10);
                    jobVar.setBottomPadding(17);
                    jobVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - htVar.y;
        et etVar = (et) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        etVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        jy8 jy8Var = etVar.f;
        i2 = ((e) htVar).currentAccount;
        boolean D0 = iu6.d0(i2).D0(stickerSetCovered.set.id, true);
        etVar.a(D0, false, false);
        zj6 zj6Var = htVar.a;
        if (D0) {
            zj6Var.l(stickerSetCovered.set.id);
            if (jy8Var != null) {
                jy8Var.a(false, false);
            }
        } else {
            boolean z = zj6Var.h(stickerSetCovered.set.id) >= 0;
            if (jy8Var != null) {
                jy8Var.a(z, false);
            }
        }
        etVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            et etVar = new et(context, true);
            asb.h(brb.d6, null, etVar);
            view = etVar;
        } else if (i == 1) {
            view = new tc6(context);
        } else if (i == 2) {
            view = new job(context);
        }
        view.setLayoutParams(new ja9(-1, -2));
        return new e99(view);
    }
}
