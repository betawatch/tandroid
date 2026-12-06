// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hw7 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public gw7 f;
    public final u2a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public hw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        u2a u2aVar = new u2a(true);
        this.h = u2aVar;
        u2aVar.a = new sq6(this, (byte) 19);
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int j = gu2.j(1, i, this.d);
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
            ar3 ar3Var = Utilities.g;
            gw7 gw7Var = new gw7(this, str, b);
            this.f = gw7Var;
            ar3Var.c(gw7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        u2a u2aVar = this.h;
        int i = this.n.s;
        u2aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // ie9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // ie9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((w95) view).setText(fg6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ric ricVar = (ric) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            ricVar.f((kw7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            ricVar.setAddButtonVisible(false);
        } else {
            int j = gu2.j(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            ricVar.d((TLObject) arrayList2.get(j), null, fg6.M0(2131747567, "NotificationsOn"), j != arrayList2.size() - 1);
            ricVar.setAddButtonVisible(true);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View ricVar;
        if (i != 0) {
            ricVar = new w95(this.c, null);
            ricVar.setBackgroundColor(0);
            ricVar.setTag(-33024);
        } else {
            ricVar = new ric(4, 0, null, this.c, false, true);
        }
        return new md9(ricVar);
    }
}
