// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ns extends la {
    public final /* synthetic */ os d;

    public ns(os osVar) {
        this.d = osVar;
    }

    @Override // rc9
    public final int b() {
        return this.d.h.size();
    }

    @Override // rc9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((ms) arrayList.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        ms msVar = (ms) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((ms) this.d.h.get(i2)).a == msVar.a;
        int i4 = od9Var.f;
        if (i4 == 0) {
            ((fj5) od9Var.a).setText(msVar.c);
            return;
        }
        if (i4 == 2) {
            frb frbVar = (frb) od9Var.a;
            if (TextUtils.isEmpty(msVar.c)) {
                frbVar.setFixedSize(12);
                frbVar.setText(null);
                return;
            } else {
                frbVar.setFixedSize(0);
                frbVar.setText(msVar.c);
                return;
            }
        }
        if (i4 == 1) {
            tqb tqbVar = (tqb) od9Var.a;
            byte b = msVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                tqbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                tqbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                os osVar = this.d;
                boolean z3 = osVar.d.archive_and_mute_new_noncontact_peers;
                if (!osVar.getUserConfig().p() && !this.d.getMessagesController().l4.V0.f) {
                    i3 = R.drawable.permission_locked;
                }
                tqbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            tqbVar.f(msVar.c, z, z2);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        os osVar = this.d;
        return new vb9(i == 0 ? new fj5(osVar.getParentActivity()) : i == 1 ? new tqb(osVar.getParentActivity()) : new frb(osVar.getParentActivity()));
    }
}
