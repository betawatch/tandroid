// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cy7 extends fg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public by7 f;
    public final s4a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public cy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        s4a s4aVar = new s4a(true);
        this.h = s4aVar;
        s4aVar.a = new ws6(this, (byte) 19);
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int i2 = zu2.i(1, i, this.d);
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
            tr3 tr3Var = Utilities.g;
            by7 by7Var = new by7(this, str, b);
            this.f = by7Var;
            tr3Var.c(by7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        s4a s4aVar = this.h;
        int i = this.n.s;
        s4aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // lg9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // lg9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((yb5) view).setText(ki6.M0(2131754369, "AddToExceptions"));
            return;
        }
        elc elcVar = (elc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            elcVar.f((fy7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            elcVar.setAddButtonVisible(false);
        } else {
            int i3 = zu2.i(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            elcVar.d((TLObject) arrayList2.get(i3), null, ki6.M0(2131747534, "NotificationsOn"), i3 != arrayList2.size() - 1);
            elcVar.setAddButtonVisible(true);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View elcVar;
        if (i != 0) {
            elcVar = new yb5(this.c, null);
            elcVar.setBackgroundColor(0);
            elcVar.setTag(-33024);
        } else {
            elcVar = new elc(4, 0, null, this.c, false, true);
        }
        return new qf9(elcVar);
    }
}
