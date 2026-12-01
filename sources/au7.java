// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class au7 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public zt7 f;
    public final m0a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public au7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        m0a m0aVar = new m0a(true);
        this.h = m0aVar;
        m0aVar.a = new gp6(this, (byte) 19);
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = et2.k(1, i, this.d);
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
            zp3 zp3Var = Utilities.g;
            zt7 zt7Var = new zt7(this, str, b);
            this.f = zt7Var;
            zp3Var.d(zt7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        m0a m0aVar = this.h;
        int i = this.n.s;
        m0aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // cc9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // cc9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((m85) view).setText(ue6.M0(2131754369, "AddToExceptions"));
            return;
        }
        agc agcVar = (agc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            agcVar.f((du7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            agcVar.setAddButtonVisible(false);
        } else {
            int k = et2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            agcVar.d((TLObject) arrayList2.get(k), null, ue6.M0(2131747609, "NotificationsOn"), k != arrayList2.size() - 1);
            agcVar.setAddButtonVisible(true);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View agcVar;
        if (i != 0) {
            agcVar = new m85(this.c, null);
            agcVar.setBackgroundColor(0);
            agcVar.setTag(-33024);
        } else {
            agcVar = new agc(4, 0, null, this.c, false, true);
        }
        return new eb9(agcVar);
    }
}
