// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ns extends la {
    public final /* synthetic */ os d;

    public ns(os osVar) {
        this.d = osVar;
    }

    @Override // sc9
    public final int b() {
        return this.d.h.size();
    }

    @Override // sc9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((ms) arrayList.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        ms msVar = (ms) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((ms) this.d.h.get(i2)).a == msVar.a;
        int i4 = pd9Var.f;
        if (i4 == 0) {
            ((gj5) pd9Var.a).setText(msVar.c);
            return;
        }
        if (i4 == 2) {
            grb grbVar = (grb) pd9Var.a;
            if (TextUtils.isEmpty(msVar.c)) {
                grbVar.setFixedSize(12);
                grbVar.setText(null);
                return;
            } else {
                grbVar.setFixedSize(0);
                grbVar.setText(msVar.c);
                return;
            }
        }
        if (i4 == 1) {
            uqb uqbVar = (uqb) pd9Var.a;
            byte b = msVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                uqbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                uqbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                os osVar = this.d;
                boolean z3 = osVar.d.archive_and_mute_new_noncontact_peers;
                if (!osVar.getUserConfig().p() && !this.d.getMessagesController().l4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                uqbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            uqbVar.f(msVar.c, z, z2);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        os osVar = this.d;
        return new wb9(i == 0 ? new gj5(osVar.getParentActivity()) : i == 1 ? new uqb(osVar.getParentActivity()) : new grb(osVar.getParentActivity()));
    }
}
