// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fv7 extends qb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ev7 f;
    public final sz9 h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public fv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        sz9 sz9Var = new sz9(true);
        this.h = sz9Var;
        sz9Var.a = new q56(this, (byte) 28);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = os2.l(1, i, this.d);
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
            tq3 tq3Var = Utilities.g;
            ev7 ev7Var = new ev7(this, str, b);
            this.f = ev7Var;
            tq3Var.c(ev7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        sz9 sz9Var = this.h;
        int i = this.n.s;
        sz9Var.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // vb9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // vb9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((qa5) view).setText(rf6.M0(2131754369, "AddToExceptions"));
            return;
        }
        whf whfVar = (whf) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            whfVar.f((iv7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            whfVar.setAddButtonVisible(false);
        } else {
            int l = os2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            whfVar.e((TLObject) arrayList2.get(l), null, rf6.M0(2131747424, "NotificationsOn"), l != arrayList2.size() - 1);
            whfVar.setAddButtonVisible(true);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View whfVar;
        if (i != 0) {
            whfVar = new qa5(this.c, null);
            whfVar.setBackgroundColor(0);
            whfVar.setTag(-33024);
        } else {
            whfVar = new whf(4, 0, null, this.c, false, true);
        }
        return new bb9(whfVar);
    }
}
