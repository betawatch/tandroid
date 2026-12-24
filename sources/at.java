// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class at extends oa {
    public final /* synthetic */ bt d;

    public at(bt btVar) {
        this.d = btVar;
    }

    @Override // gi9
    public final int b() {
        return this.d.h.size();
    }

    @Override // gi9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zs) arrayList.get(i)).a;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zs zsVar = (zs) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zs) this.d.h.get(i2)).a == zsVar.a;
        int i4 = cj9Var.f;
        if (i4 == 0) {
            ((jm5) cj9Var.a).setText(zsVar.c);
            return;
        }
        if (i4 == 2) {
            wxb wxbVar = (wxb) cj9Var.a;
            if (TextUtils.isEmpty(zsVar.c)) {
                wxbVar.setFixedSize(12);
                wxbVar.setText(null);
                return;
            } else {
                wxbVar.setFixedSize(0);
                wxbVar.setText(zsVar.c);
                return;
            }
        }
        if (i4 == 1) {
            kxb kxbVar = (kxb) cj9Var.a;
            byte b = zsVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                kxbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                kxbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bt btVar = this.d;
                boolean z3 = btVar.d.archive_and_mute_new_noncontact_peers;
                if (!btVar.getUserConfig().p() && !this.d.getMessagesController().n4.a1.f) {
                    i3 = R.drawable.permission_locked;
                }
                kxbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            kxbVar.f(zsVar.c, z, z2);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        bt btVar = this.d;
        return new lh9(i == 0 ? new jm5(btVar.getParentActivity()) : i == 1 ? new kxb(btVar.getParentActivity()) : new wxb(btVar.getParentActivity()));
    }
}
