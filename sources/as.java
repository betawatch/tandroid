// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class as extends ka {
    public final /* synthetic */ bs d;

    public as(bs bsVar) {
        this.d = bsVar;
    }

    @Override // cc9
    public final int b() {
        return this.d.h.size();
    }

    @Override // cc9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zr) arrayList.get(i)).a;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zr zrVar = (zr) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zr) this.d.h.get(i2)).a == zrVar.a;
        int i4 = zc9Var.f;
        if (i4 == 0) {
            ((li5) zc9Var.a).setText(zrVar.c);
            return;
        }
        if (i4 == 2) {
            nqb nqbVar = (nqb) zc9Var.a;
            if (TextUtils.isEmpty(zrVar.c)) {
                nqbVar.setFixedSize(12);
                nqbVar.setText(null);
                return;
            } else {
                nqbVar.setFixedSize(0);
                nqbVar.setText(zrVar.c);
                return;
            }
        }
        if (i4 == 1) {
            bqb bqbVar = (bqb) zc9Var.a;
            byte b = zrVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                bqbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                bqbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bs bsVar = this.d;
                boolean z3 = bsVar.d.archive_and_mute_new_noncontact_peers;
                if (!bsVar.getUserConfig().p() && !this.d.getMessagesController().l4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                bqbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            bqbVar.f(zrVar.c, z, z2);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        bs bsVar = this.d;
        return new eb9(i == 0 ? new li5(bsVar.getParentActivity()) : i == 1 ? new bqb(bsVar.getParentActivity()) : new nqb(bsVar.getParentActivity()));
    }
}
