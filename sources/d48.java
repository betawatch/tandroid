// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d48 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public c48 f;
    public final ica h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public d48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        ica icaVar = new ica(true);
        this.h = icaVar;
        icaVar.a = new vw6(this, (byte) 20);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = xv2.l(1, i, this.d);
        if (l < 0 || l >= arrayList.size()) {
            return null;
        }
        return arrayList.get(l);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            iu3 iu3Var = Utilities.g;
            c48 c48Var = new c48(this, str, b);
            this.f = c48Var;
            iu3Var.c(c48Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        ica icaVar = this.h;
        int i = this.n.s;
        icaVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // gn9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // gn9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((og5) view).setText(on6.M0(2131754369, "AddToExceptions"));
            return;
        }
        wtc wtcVar = (wtc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            wtcVar.f((g48) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            wtcVar.setAddButtonVisible(false);
        } else {
            int l = xv2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            wtcVar.d((TLObject) arrayList2.get(l), null, on6.M0(2131747498, "NotificationsOn"), l != arrayList2.size() - 1);
            wtcVar.setAddButtonVisible(true);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View wtcVar;
        if (i != 0) {
            wtcVar = new og5(this.c, null);
            wtcVar.setBackgroundColor(0);
            wtcVar.setTag(-33024);
        } else {
            wtcVar = new wtc(4, 0, null, this.c, false, true);
        }
        return new lm9(wtcVar);
    }
}
