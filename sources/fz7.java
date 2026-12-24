// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fz7 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ez7 f;
    public final m6a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public fz7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        m6a m6aVar = new m6a(true);
        this.h = m6aVar;
        m6aVar.a = new rq6(this, (byte) 21);
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int i2 = xu2.i(1, i, this.d);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i2);
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        byte b = 0;
        if (str != null) {
            wr3 wr3Var = Utilities.g;
            ez7 ez7Var = new ez7(this, str, b);
            this.f = ez7Var;
            wr3Var.c(ez7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        m6a m6aVar = this.h;
        int i = this.n.s;
        m6aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // gi9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // gi9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((ec5) view).setText(wi6.M0(2131754369, "AddToExceptions"));
            return;
        }
        wnc wncVar = (wnc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            wncVar.f((iz7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            wncVar.setAddButtonVisible(false);
        } else {
            int i3 = xu2.i(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            wncVar.d((TLObject) arrayList2.get(i3), null, wi6.M0(2131747485, "NotificationsOn"), i3 != arrayList2.size() - 1);
            wncVar.setAddButtonVisible(true);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wncVar;
        if (i != 0) {
            wncVar = new ec5(this.c, null);
            wncVar.setBackgroundColor(0);
            wncVar.setTag(-33024);
        } else {
            wncVar = new wnc(4, 0, null, this.c, false, true);
        }
        return new lh9(wncVar);
    }
}
