// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hy7 extends jf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public gy7 f;
    public final v3a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public hy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        v3a v3aVar = new v3a(true);
        this.h = v3aVar;
        v3aVar.a = new vl6(this, (byte) 23);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = du2.l(1, i, this.d);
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
            is3 is3Var = Utilities.g;
            gy7 gy7Var = new gy7(this, str, b);
            this.f = gy7Var;
            is3Var.c(gy7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        v3a v3aVar = this.h;
        int i = this.n.s;
        v3aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // of9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // of9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((id5) view).setText(ki6.M0(2131754369, "AddToExceptions"));
            return;
        }
        y5f y5fVar = (y5f) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            y5fVar.f((ky7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            y5fVar.setAddButtonVisible(false);
        } else {
            int l = du2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            y5fVar.e((TLObject) arrayList2.get(l), null, ki6.M0(2131747457, "NotificationsOn"), l != arrayList2.size() - 1);
            y5fVar.setAddButtonVisible(true);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View y5fVar;
        if (i != 0) {
            y5fVar = new id5(this.c, null);
            y5fVar.setBackgroundColor(0);
            y5fVar.setTag(-33024);
        } else {
            y5fVar = new y5f(4, 0, null, this.c, false, true);
        }
        return new ue9(y5fVar);
    }
}
