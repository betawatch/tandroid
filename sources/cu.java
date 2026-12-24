// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cu extends oa {
    public final /* synthetic */ du d;

    public cu(du duVar) {
        this.d = duVar;
    }

    @Override // zo9
    public final int b() {
        return this.d.h.size();
    }

    @Override // zo9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((bu) arrayList.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        bu buVar = (bu) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((bu) this.d.h.get(i2)).a == buVar.a;
        int i4 = vp9Var.f;
        if (i4 == 0) {
            ((xr5) vp9Var.a).setText(buVar.c);
            return;
        }
        if (i4 == 2) {
            s5c s5cVar = (s5c) vp9Var.a;
            if (TextUtils.isEmpty(buVar.c)) {
                s5cVar.setFixedSize(12);
                s5cVar.setText(null);
                return;
            } else {
                s5cVar.setFixedSize(0);
                s5cVar.setText(buVar.c);
                return;
            }
        }
        if (i4 == 1) {
            g5c g5cVar = (g5c) vp9Var.a;
            byte b = buVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                g5cVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                g5cVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                du duVar = this.d;
                boolean z3 = duVar.d.archive_and_mute_new_noncontact_peers;
                if (!duVar.getUserConfig().p() && !this.d.getMessagesController().r4.a1.f) {
                    i3 = R.drawable.permission_locked;
                }
                g5cVar.setCheckBoxIcon(i3);
                z = z3;
            }
            g5cVar.f(buVar.c, z, z2);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        du duVar = this.d;
        return new eo9(i == 0 ? new xr5(duVar.getParentActivity()) : i == 1 ? new g5c(duVar.getParentActivity()) : new s5c(duVar.getParentActivity()));
    }
}
