// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bt extends oa {
    public final /* synthetic */ ct d;

    public bt(ct ctVar) {
        this.d = ctVar;
    }

    @Override // gn9
    public final int b() {
        return this.d.h.size();
    }

    @Override // gn9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((at) arrayList.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        at atVar = (at) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((at) this.d.h.get(i2)).a == atVar.a;
        int i4 = co9Var.f;
        if (i4 == 0) {
            ((qq5) co9Var.a).setText(atVar.c);
            return;
        }
        if (i4 == 2) {
            r3c r3cVar = (r3c) co9Var.a;
            if (TextUtils.isEmpty(atVar.c)) {
                r3cVar.setFixedSize(12);
                r3cVar.setText(null);
                return;
            } else {
                r3cVar.setFixedSize(0);
                r3cVar.setText(atVar.c);
                return;
            }
        }
        if (i4 == 1) {
            f3c f3cVar = (f3c) co9Var.a;
            byte b = atVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                f3cVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                f3cVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                ct ctVar = this.d;
                boolean z3 = ctVar.d.archive_and_mute_new_noncontact_peers;
                if (!ctVar.getUserConfig().p() && !this.d.getMessagesController().q4.V0.f) {
                    i3 = R.drawable.permission_locked;
                }
                f3cVar.setCheckBoxIcon(i3);
                z = z3;
            }
            f3cVar.f(atVar.c, z, z2);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ct ctVar = this.d;
        return new lm9(i == 0 ? new qq5(ctVar.getParentActivity()) : i == 1 ? new f3c(ctVar.getParentActivity()) : new r3c(ctVar.getParentActivity()));
    }
}
