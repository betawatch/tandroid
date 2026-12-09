// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mx7 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public lx7 f;
    public final p3a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public mx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        p3a p3aVar = new p3a(true);
        this.h = p3aVar;
        p3aVar.a = new dp6(this, (byte) 20);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int j = lu2.j(1, i, this.d);
        if (j < 0 || j >= arrayList.size()) {
            return null;
        }
        return arrayList.get(j);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            dr3 dr3Var = Utilities.g;
            lx7 lx7Var = new lx7(this, str, b);
            this.f = lx7Var;
            dr3Var.c(lx7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        p3a p3aVar = this.h;
        int i = this.n.s;
        p3aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // mf9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // mf9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((bb5) view).setText(kh6.M0(2131754369, "AddToExceptions"));
            return;
        }
        kjc kjcVar = (kjc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            kjcVar.f((px7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            kjcVar.setAddButtonVisible(false);
        } else {
            int j = lu2.j(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            kjcVar.d((TLObject) arrayList2.get(j), null, kh6.M0(2131747558, "NotificationsOn"), j != arrayList2.size() - 1);
            kjcVar.setAddButtonVisible(true);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View kjcVar;
        if (i != 0) {
            kjcVar = new bb5(this.c, null);
            kjcVar.setBackgroundColor(0);
            kjcVar.setTag(-33024);
        } else {
            kjcVar = new kjc(4, 0, null, this.c, false, true);
        }
        return new re9(kjcVar);
    }
}
