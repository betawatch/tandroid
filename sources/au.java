// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class au extends oa {
    public final /* synthetic */ bu d;

    public au(bu buVar) {
        this.d = buVar;
    }

    @Override // to9
    public final int b() {
        return this.d.h.size();
    }

    @Override // to9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zt) arrayList.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zt ztVar = (zt) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zt) this.d.h.get(i2)).a == ztVar.a;
        int i4 = pp9Var.f;
        if (i4 == 0) {
            ((or5) pp9Var.a).setText(ztVar.c);
            return;
        }
        if (i4 == 2) {
            xod xodVar = (xod) pp9Var.a;
            if (TextUtils.isEmpty(ztVar.c)) {
                xodVar.setFixedSize(12);
                xodVar.setText(null);
                return;
            } else {
                xodVar.setFixedSize(0);
                xodVar.setText(ztVar.c);
                return;
            }
        }
        if (i4 == 1) {
            lod lodVar = (lod) pp9Var.a;
            byte b = ztVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                lodVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                lodVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bu buVar = this.d;
                boolean z3 = buVar.d.archive_and_mute_new_noncontact_peers;
                if (!buVar.getUserConfig().p() && !this.d.getMessagesController().r4.c1.f) {
                    i3 = R.drawable.permission_locked;
                }
                lodVar.setCheckBoxIcon(i3);
                z = z3;
            }
            lodVar.f(ztVar.c, z, z2);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        bu buVar = this.d;
        return new yn9(i == 0 ? new or5(buVar.getParentActivity()) : i == 1 ? new lod(buVar.getParentActivity()) : new xod(buVar.getParentActivity()));
    }
}
