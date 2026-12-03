// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pu7 extends kc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ou7 f;
    public final b1a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public pu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        b1a b1aVar = new b1a(true);
        this.h = b1aVar;
        b1aVar.a = new zp6(this, (byte) 19);
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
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
            ou7 ou7Var = new ou7(this, str, b);
            this.f = ou7Var;
            uq3Var.d(ou7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        b1a b1aVar = this.h;
        int i = this.n.s;
        b1aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // rc9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // rc9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((g95) view).setText(of6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ugc ugcVar = (ugc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            ugcVar.f((su7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            ugcVar.setAddButtonVisible(false);
        } else {
            int k = wt2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            ugcVar.d((TLObject) arrayList2.get(k), null, of6.M0(2131747606, "NotificationsOn"), k != arrayList2.size() - 1);
            ugcVar.setAddButtonVisible(true);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View ugcVar;
        if (i != 0) {
            ugcVar = new g95(this.c, null);
            ugcVar.setBackgroundColor(0);
            ugcVar.setTag(-33024);
        } else {
            ugcVar = new ugc(4, 0, null, this.c, false, true);
        }
        return new vb9(ugcVar);
    }
}
