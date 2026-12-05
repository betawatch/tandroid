// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class os extends la {
    public final /* synthetic */ ps d;

    public os(ps psVar) {
        this.d = psVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // yd9
    public final int b() {
        return this.d.h.size();
    }

    @Override // yd9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((ns) arrayList.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        ns nsVar = (ns) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((ns) this.d.h.get(i2)).a == nsVar.a;
        int i4 = ue9Var.f;
        if (i4 == 0) {
            ((pj5) ue9Var.a).setText(nsVar.c);
            return;
        }
        if (i4 == 2) {
            tsb tsbVar = (tsb) ue9Var.a;
            if (TextUtils.isEmpty(nsVar.c)) {
                tsbVar.setFixedSize(12);
                tsbVar.setText(null);
                return;
            } else {
                tsbVar.setFixedSize(0);
                tsbVar.setText(nsVar.c);
                return;
            }
        }
        if (i4 == 1) {
            hsb hsbVar = (hsb) ue9Var.a;
            byte b = nsVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                hsbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                hsbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                ps psVar = this.d;
                boolean z3 = psVar.d.archive_and_mute_new_noncontact_peers;
                if (!psVar.getUserConfig().p() && !this.d.getMessagesController().n4.W0.f) {
                    i3 = R.drawable.permission_locked;
                }
                hsbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            hsbVar.f(nsVar.c, z, z2);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        ps psVar = this.d;
        return new dd9(i == 0 ? new pj5(psVar.getParentActivity()) : i == 1 ? new hsb(psVar.getParentActivity()) : new tsb(psVar.getParentActivity()));
    }
}
