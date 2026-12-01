// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class as extends ka {
    public final /* synthetic */ bs d;

    public as(bs bsVar) {
        this.d = bsVar;
    }

    @Override // bc9
    public final int b() {
        return this.d.h.size();
    }

    @Override // bc9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zr) arrayList.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zr zrVar = (zr) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zr) this.d.h.get(i2)).a == zrVar.a;
        int i4 = yc9Var.f;
        if (i4 == 0) {
            ((mi5) yc9Var.a).setText(zrVar.c);
            return;
        }
        if (i4 == 2) {
            lqb lqbVar = (lqb) yc9Var.a;
            if (TextUtils.isEmpty(zrVar.c)) {
                lqbVar.setFixedSize(12);
                lqbVar.setText(null);
                return;
            } else {
                lqbVar.setFixedSize(0);
                lqbVar.setText(zrVar.c);
                return;
            }
        }
        if (i4 == 1) {
            zpb zpbVar = (zpb) yc9Var.a;
            byte b = zrVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                zpbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                zpbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bs bsVar = this.d;
                boolean z3 = bsVar.d.archive_and_mute_new_noncontact_peers;
                if (!bsVar.getUserConfig().p() && !this.d.getMessagesController().l4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                zpbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            zpbVar.f(zrVar.c, z, z2);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        bs bsVar = this.d;
        return new db9(i == 0 ? new mi5(bsVar.getParentActivity()) : i == 1 ? new zpb(bsVar.getParentActivity()) : new lqb(bsVar.getParentActivity()));
    }
}
