// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class at extends oa {
    public final /* synthetic */ bt d;

    public at(bt btVar) {
        this.d = btVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // jg9
    public final int b() {
        return this.d.h.size();
    }

    @Override // jg9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((zs) arrayList.get(i)).a;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        zs zsVar = (zs) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((zs) this.d.h.get(i2)).a == zsVar.a;
        int i4 = fh9Var.f;
        if (i4 == 0) {
            ((wl5) fh9Var.a).setText(zsVar.c);
            return;
        }
        if (i4 == 2) {
            ovb ovbVar = (ovb) fh9Var.a;
            if (TextUtils.isEmpty(zsVar.c)) {
                ovbVar.setFixedSize(12);
                ovbVar.setText(null);
                return;
            } else {
                ovbVar.setFixedSize(0);
                ovbVar.setText(zsVar.c);
                return;
            }
        }
        if (i4 == 1) {
            cvb cvbVar = (cvb) fh9Var.a;
            byte b = zsVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                cvbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                cvbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                bt btVar = this.d;
                boolean z3 = btVar.d.archive_and_mute_new_noncontact_peers;
                if (!btVar.getUserConfig().p() && !this.d.getMessagesController().n4.U0.f) {
                    i3 = R.drawable.permission_locked;
                }
                cvbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            cvbVar.f(zsVar.c, z, z2);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        bt btVar = this.d;
        return new of9(i == 0 ? new wl5(btVar.getParentActivity()) : i == 1 ? new cvb(btVar.getParentActivity()) : new ovb(btVar.getParentActivity()));
    }
}
