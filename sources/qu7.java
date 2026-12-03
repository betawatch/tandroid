// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qu7 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public pu7 f;
    public final c1a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public qu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.h = c1aVar;
        c1aVar.a = new aq6(this, (byte) 19);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = wt2.k(1, i, this.d);
        if (k < 0 || k >= arrayList.size()) {
            return null;
        }
        return arrayList.get(k);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            uq3 uq3Var = Utilities.g;
            pu7 pu7Var = new pu7(this, str, b);
            this.f = pu7Var;
            uq3Var.d(pu7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        c1a c1aVar = this.h;
        int i = this.n.s;
        c1aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // sc9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // sc9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((h95) view).setText(pf6.M0(2131754369, "AddToExceptions"));
            return;
        }
        vgc vgcVar = (vgc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            vgcVar.f((tu7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            vgcVar.setAddButtonVisible(false);
        } else {
            int k = wt2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            vgcVar.d((TLObject) arrayList2.get(k), null, pf6.M0(2131747606, "NotificationsOn"), k != arrayList2.size() - 1);
            vgcVar.setAddButtonVisible(true);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View vgcVar;
        if (i != 0) {
            vgcVar = new h95(this.c, null);
            vgcVar.setBackgroundColor(0);
            vgcVar.setTag(-33024);
        } else {
            vgcVar = new vgc(4, 0, null, this.c, false, true);
        }
        return new wb9(vgcVar);
    }
}
