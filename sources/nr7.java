// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nr7 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public mr7 f;
    public final cy9 h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public nr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        cy9 cy9Var = new cy9(true);
        this.h = cy9Var;
        cy9Var.a = new gn6(this, (byte) 20);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = ks2.k(1, i, this.d);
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
            dp3 dp3Var = Utilities.g;
            mr7 mr7Var = new mr7(this, str, b);
            this.f = mr7Var;
            dp3Var.d(mr7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        cy9 cy9Var = this.h;
        int i = this.n.s;
        cy9Var.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // r99
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // r99
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((m65) view).setText(sc6.M0(2131754369, "AddToExceptions"));
            return;
        }
        mdc mdcVar = (mdc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            mdcVar.f((qr7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            mdcVar.setAddButtonVisible(false);
        } else {
            int k = ks2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            mdcVar.d((TLObject) arrayList2.get(k), null, sc6.M0(2131747611, "NotificationsOn"), k != arrayList2.size() - 1);
            mdcVar.setAddButtonVisible(true);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View mdcVar;
        if (i != 0) {
            mdcVar = new m65(this.c, null);
            mdcVar.setBackgroundColor(0);
            mdcVar.setTag(-33024);
        } else {
            mdcVar = new mdc(4, 0, null, this.c, false, true);
        }
        return new v89(mdcVar);
    }
}
