// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n58 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public m58 f;
    public final oda h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public n58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        oda odaVar = new oda(true);
        this.h = odaVar;
        odaVar.a = new cs6(this, (byte) 24);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = sw2.l(1, i, this.d);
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
            jv3 jv3Var = Utilities.g;
            m58 m58Var = new m58(this, str, b);
            this.f = m58Var;
            jv3Var.c(m58Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        oda odaVar = this.h;
        int i = this.n.s;
        odaVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // to9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // to9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((mh5) view).setText(qo6.M0(2131754369, "AddToExceptions"));
            return;
        }
        jfe jfeVar = (jfe) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            jfeVar.f((q58) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            jfeVar.setAddButtonVisible(false);
        } else {
            int l = sw2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            jfeVar.d((TLObject) arrayList2.get(l), null, qo6.M0(2131747457, "NotificationsOn"), l != arrayList2.size() - 1);
            jfeVar.setAddButtonVisible(true);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View jfeVar;
        if (i != 0) {
            jfeVar = new mh5(this.c, null);
            jfeVar.setBackgroundColor(0);
            jfeVar.setTag(-33024);
        } else {
            jfeVar = new jfe(4, 0, null, this.c, false, true);
        }
        return new yn9(jfeVar);
    }
}
