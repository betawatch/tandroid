// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cu extends oa {
    public final /* synthetic */ du d;

    public cu(du duVar) {
        this.d = duVar;
    }

    @Override // zn9
    public final int b() {
        return this.d.h.size();
    }

    @Override // zn9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((bu) arrayList.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        bu buVar = (bu) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((bu) this.d.h.get(i2)).a == buVar.a;
        int i4 = vo9Var.f;
        if (i4 == 0) {
            ((tr5) vo9Var.a).setText(buVar.c);
            return;
        }
        if (i4 == 2) {
            m4c m4cVar = (m4c) vo9Var.a;
            if (TextUtils.isEmpty(buVar.c)) {
                m4cVar.setFixedSize(12);
                m4cVar.setText(null);
                return;
            } else {
                m4cVar.setFixedSize(0);
                m4cVar.setText(buVar.c);
                return;
            }
        }
        if (i4 == 1) {
            a4c a4cVar = (a4c) vo9Var.a;
            byte b = buVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                a4cVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                a4cVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                du duVar = this.d;
                boolean z3 = duVar.d.archive_and_mute_new_noncontact_peers;
                if (!duVar.getUserConfig().p() && !this.d.getMessagesController().r4.a1.f) {
                    i3 = R.drawable.permission_locked;
                }
                a4cVar.setCheckBoxIcon(i3);
                z = z3;
            }
            a4cVar.f(buVar.c, z, z2);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        du duVar = this.d;
        return new en9(i == 0 ? new tr5(duVar.getParentActivity()) : i == 1 ? new a4c(duVar.getParentActivity()) : new m4c(duVar.getParentActivity()));
    }
}
