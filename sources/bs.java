// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bs extends ka {
    public final /* synthetic */ cs d;

    public bs(cs csVar) {
        this.d = csVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // r99
    public final int b() {
        return this.d.h.size();
    }

    @Override // r99
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((as) arrayList.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        as asVar = (as) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((as) this.d.h.get(i2)).a == asVar.a;
        int i4 = na9Var.f;
        if (i4 == 0) {
            ((kg5) na9Var.a).setText(asVar.c);
            return;
        }
        if (i4 == 2) {
            xnb xnbVar = (xnb) na9Var.a;
            if (TextUtils.isEmpty(asVar.c)) {
                xnbVar.setFixedSize(12);
                xnbVar.setText(null);
                return;
            } else {
                xnbVar.setFixedSize(0);
                xnbVar.setText(asVar.c);
                return;
            }
        }
        if (i4 == 1) {
            lnb lnbVar = (lnb) na9Var.a;
            byte b = asVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                lnbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                lnbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                cs csVar = this.d;
                boolean z3 = csVar.d.archive_and_mute_new_noncontact_peers;
                if (!csVar.getUserConfig().p() && !this.d.getMessagesController().l4.T0.f) {
                    i3 = R.drawable.permission_locked;
                }
                lnbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            lnbVar.f(asVar.c, z, z2);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        cs csVar = this.d;
        return new v89(i == 0 ? new kg5(csVar.getParentActivity()) : i == 1 ? new lnb(csVar.getParentActivity()) : new xnb(csVar.getParentActivity()));
    }
}
