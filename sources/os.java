// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class os extends la {
    public final /* synthetic */ ps d;

    public os(ps psVar) {
        this.d = psVar;
    }

    @Override // sc9
    public final int b() {
        return this.d.h.size();
    }

    @Override // sc9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((ns) arrayList.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        ns nsVar = (ns) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((ns) this.d.h.get(i2)).a == nsVar.a;
        int i4 = pd9Var.f;
        if (i4 == 0) {
            ((hj5) pd9Var.a).setText(nsVar.c);
            return;
        }
        if (i4 == 2) {
            grb grbVar = (grb) pd9Var.a;
            if (TextUtils.isEmpty(nsVar.c)) {
                grbVar.setFixedSize(12);
                grbVar.setText(null);
                return;
            } else {
                grbVar.setFixedSize(0);
                grbVar.setText(nsVar.c);
                return;
            }
        }
        if (i4 == 1) {
            uqb uqbVar = (uqb) pd9Var.a;
            byte b = nsVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                uqbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                uqbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                ps psVar = this.d;
                boolean z3 = psVar.d.archive_and_mute_new_noncontact_peers;
                if (!psVar.getUserConfig().p() && !this.d.getMessagesController().n4.V0.f) {
                    i3 = R.drawable.permission_locked;
                }
                uqbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            uqbVar.f(nsVar.c, z, z2);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ps psVar = this.d;
        return new wb9(i == 0 ? new hj5(psVar.getParentActivity()) : i == 1 ? new uqb(psVar.getParentActivity()) : new grb(psVar.getParentActivity()));
    }
}
