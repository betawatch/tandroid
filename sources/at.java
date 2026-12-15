// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class at extends oa {
    public final /* synthetic */ bt d;

    public at(bt btVar) {
        this.d = btVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // ig9
    public final int b() {
        return this.d.h.size();
    }

    @Override // ig9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zs) arrayList.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zs zsVar = (zs) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zs) this.d.h.get(i2)).a == zsVar.a;
        int i4 = eh9Var.f;
        if (i4 == 0) {
            ((vl5) eh9Var.a).setText(zsVar.c);
            return;
        }
        if (i4 == 2) {
            mvb mvbVar = (mvb) eh9Var.a;
            if (TextUtils.isEmpty(zsVar.c)) {
                mvbVar.setFixedSize(12);
                mvbVar.setText(null);
                return;
            } else {
                mvbVar.setFixedSize(0);
                mvbVar.setText(zsVar.c);
                return;
            }
        }
        if (i4 == 1) {
            avb avbVar = (avb) eh9Var.a;
            byte b = zsVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                avbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                avbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bt btVar = this.d;
                boolean z3 = btVar.d.archive_and_mute_new_noncontact_peers;
                if (!btVar.getUserConfig().p() && !this.d.getMessagesController().n4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                avbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            avbVar.f(zsVar.c, z, z2);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        bt btVar = this.d;
        return new nf9(i == 0 ? new vl5(btVar.getParentActivity()) : i == 1 ? new avb(btVar.getParentActivity()) : new mvb(btVar.getParentActivity()));
    }
}
