// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class at extends oa {
    public final /* synthetic */ bt d;

    public at(bt btVar) {
        this.d = btVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // fg9
    public final int b() {
        return this.d.h.size();
    }

    @Override // fg9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zs) arrayList.get(i)).a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zs zsVar = (zs) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zs) this.d.h.get(i2)).a == zsVar.a;
        int i4 = bh9Var.f;
        if (i4 == 0) {
            ((tl5) bh9Var.a).setText(zsVar.c);
            return;
        }
        if (i4 == 2) {
            fvb fvbVar = (fvb) bh9Var.a;
            if (TextUtils.isEmpty(zsVar.c)) {
                fvbVar.setFixedSize(12);
                fvbVar.setText(null);
                return;
            } else {
                fvbVar.setFixedSize(0);
                fvbVar.setText(zsVar.c);
                return;
            }
        }
        if (i4 == 1) {
            tub tubVar = (tub) bh9Var.a;
            byte b = zsVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                tubVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                tubVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bt btVar = this.d;
                boolean z3 = btVar.d.archive_and_mute_new_noncontact_peers;
                if (!btVar.getUserConfig().p() && !this.d.getMessagesController().n4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                tubVar.setCheckBoxIcon(i3);
                z = z3;
            }
            tubVar.f(zsVar.c, z, z2);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        bt btVar = this.d;
        return new kf9(i == 0 ? new tl5(btVar.getParentActivity()) : i == 1 ? new tub(btVar.getParentActivity()) : new fvb(btVar.getParentActivity()));
    }
}
