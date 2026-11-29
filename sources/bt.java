// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bt extends la {
    public final /* synthetic */ ct d;

    public bt(ct ctVar) {
        this.d = ctVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // aa9
    public final int b() {
        return this.d.h.size();
    }

    @Override // aa9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((at) arrayList.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        at atVar = (at) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((at) this.d.h.get(i2)).a == atVar.a;
        int i4 = xa9Var.f;
        if (i4 == 0) {
            ((fh5) xa9Var.a).setText(atVar.c);
            return;
        }
        if (i4 == 2) {
            job jobVar = (job) xa9Var.a;
            if (TextUtils.isEmpty(atVar.c)) {
                jobVar.setFixedSize(12);
                jobVar.setText(null);
                return;
            } else {
                jobVar.setFixedSize(0);
                jobVar.setText(atVar.c);
                return;
            }
        }
        if (i4 == 1) {
            xnb xnbVar = (xnb) xa9Var.a;
            byte b = atVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                xnbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                xnbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                ct ctVar = this.d;
                boolean z3 = ctVar.d.archive_and_mute_new_noncontact_peers;
                if (!ctVar.getUserConfig().p() && !this.d.getMessagesController().m4.T0.f) {
                    i3 = R.drawable.permission_locked;
                }
                xnbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            xnbVar.f(atVar.c, z, z2);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        ct ctVar = this.d;
        return new e99(i == 0 ? new fh5(ctVar.getParentActivity()) : i == 1 ? new xnb(ctVar.getParentActivity()) : new job(ctVar.getParentActivity()));
    }
}
