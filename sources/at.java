// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class at extends oa {
    public final /* synthetic */ bt d;

    public at(bt btVar) {
        this.d = btVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // lg9
    public final int b() {
        return this.d.h.size();
    }

    @Override // lg9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zs) arrayList.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zs zsVar = (zs) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zs) this.d.h.get(i2)).a == zsVar.a;
        int i4 = hh9Var.f;
        if (i4 == 0) {
            ((yl5) hh9Var.a).setText(zsVar.c);
            return;
        }
        if (i4 == 2) {
            qvb qvbVar = (qvb) hh9Var.a;
            if (TextUtils.isEmpty(zsVar.c)) {
                qvbVar.setFixedSize(12);
                qvbVar.setText(null);
                return;
            } else {
                qvbVar.setFixedSize(0);
                qvbVar.setText(zsVar.c);
                return;
            }
        }
        if (i4 == 1) {
            evb evbVar = (evb) hh9Var.a;
            byte b = zsVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                evbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                evbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bt btVar = this.d;
                boolean z3 = btVar.d.archive_and_mute_new_noncontact_peers;
                if (!btVar.getUserConfig().p() && !this.d.getMessagesController().n4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                evbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            evbVar.f(zsVar.c, z, z2);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        bt btVar = this.d;
        return new qf9(i == 0 ? new yl5(btVar.getParentActivity()) : i == 1 ? new evb(btVar.getParentActivity()) : new qvb(btVar.getParentActivity()));
    }
}
