// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bs extends la {
    public final /* synthetic */ cs d;

    public bs(cs csVar) {
        this.d = csVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // xa9
    public final int b() {
        return this.d.h.size();
    }

    @Override // xa9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((as) arrayList.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        as asVar = (as) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((as) this.d.h.get(i2)).a == asVar.a;
        int i4 = ub9Var.f;
        if (i4 == 0) {
            ((oh5) ub9Var.a).setText(asVar.c);
            return;
        }
        if (i4 == 2) {
            fpb fpbVar = (fpb) ub9Var.a;
            if (TextUtils.isEmpty(asVar.c)) {
                fpbVar.setFixedSize(12);
                fpbVar.setText(null);
                return;
            } else {
                fpbVar.setFixedSize(0);
                fpbVar.setText(asVar.c);
                return;
            }
        }
        if (i4 == 1) {
            tob tobVar = (tob) ub9Var.a;
            byte b = asVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                tobVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                tobVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                cs csVar = this.d;
                boolean z3 = csVar.d.archive_and_mute_new_noncontact_peers;
                if (!csVar.getUserConfig().p() && !this.d.getMessagesController().l4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                tobVar.setCheckBoxIcon(i3);
                z = z3;
            }
            tobVar.f(asVar.c, z, z2);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        cs csVar = this.d;
        return new ba9(i == 0 ? new oh5(csVar.getParentActivity()) : i == 1 ? new tob(csVar.getParentActivity()) : new fpb(csVar.getParentActivity()));
    }
}
