// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class au extends oa {
    public final /* synthetic */ bu d;

    public au(bu buVar) {
        this.d = buVar;
    }

    @Override // un9
    public final int b() {
        return this.d.h.size();
    }

    @Override // un9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zt) arrayList.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zt ztVar = (zt) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zt) this.d.h.get(i2)).a == ztVar.a;
        int i4 = qo9Var.f;
        if (i4 == 0) {
            ((mr5) qo9Var.a).setText(ztVar.c);
            return;
        }
        if (i4 == 2) {
            ond ondVar = (ond) qo9Var.a;
            if (TextUtils.isEmpty(ztVar.c)) {
                ondVar.setFixedSize(12);
                ondVar.setText(null);
                return;
            } else {
                ondVar.setFixedSize(0);
                ondVar.setText(ztVar.c);
                return;
            }
        }
        if (i4 == 1) {
            cnd cndVar = (cnd) qo9Var.a;
            byte b = ztVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                cndVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                cndVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bu buVar = this.d;
                boolean z3 = buVar.d.archive_and_mute_new_noncontact_peers;
                if (!buVar.getUserConfig().p() && !this.d.getMessagesController().r4.b1.f) {
                    i3 = R.drawable.permission_locked;
                }
                cndVar.setCheckBoxIcon(i3);
                z = z3;
            }
            cndVar.f(ztVar.c, z, z2);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bu buVar = this.d;
        return new zm9(i == 0 ? new mr5(buVar.getParentActivity()) : i == 1 ? new cnd(buVar.getParentActivity()) : new ond(buVar.getParentActivity()));
    }
}
