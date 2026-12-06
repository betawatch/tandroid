// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ts extends na {
    public final /* synthetic */ us d;

    public ts(us usVar) {
        this.d = usVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // ie9
    public final int b() {
        return this.d.h.size();
    }

    @Override // ie9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((ss) arrayList.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        ss ssVar = (ss) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((ss) this.d.h.get(i2)).a == ssVar.a;
        int i4 = ef9Var.f;
        if (i4 == 0) {
            ((vj5) ef9Var.a).setText(ssVar.c);
            return;
        }
        if (i4 == 2) {
            atb atbVar = (atb) ef9Var.a;
            if (TextUtils.isEmpty(ssVar.c)) {
                atbVar.setFixedSize(12);
                atbVar.setText(null);
                return;
            } else {
                atbVar.setFixedSize(0);
                atbVar.setText(ssVar.c);
                return;
            }
        }
        if (i4 == 1) {
            osb osbVar = (osb) ef9Var.a;
            byte b = ssVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                osbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                osbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                us usVar = this.d;
                boolean z3 = usVar.d.archive_and_mute_new_noncontact_peers;
                if (!usVar.getUserConfig().p() && !this.d.getMessagesController().n4.W0.f) {
                    i3 = R.drawable.permission_locked;
                }
                osbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            osbVar.f(ssVar.c, z, z2);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        us usVar = this.d;
        return new md9(i == 0 ? new vj5(usVar.getParentActivity()) : i == 1 ? new osb(usVar.getParentActivity()) : new atb(usVar.getParentActivity()));
    }
}
