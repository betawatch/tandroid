// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nz7 extends bh9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public mz7 f;
    public final q5a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public nz7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        q5a q5aVar = new q5a(true);
        this.h = q5aVar;
        q5aVar.a = new b96(this, (byte) 26);
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = eu2.l(1, i, this.d);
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
            js3 js3Var = Utilities.g;
            mz7 mz7Var = new mz7(this, str, b);
            this.f = mz7Var;
            js3Var.c(mz7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        q5a q5aVar = this.h;
        int i = this.n.s;
        q5aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // gh9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // gh9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((kd5) view).setText(fj6.M0(2131754369, "AddToExceptions"));
            return;
        }
        q9f q9fVar = (q9f) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            q9fVar.f((qz7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            q9fVar.setAddButtonVisible(false);
        } else {
            int l = eu2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            q9fVar.e((TLObject) arrayList2.get(l), null, fj6.M0(2131747424, "NotificationsOn"), l != arrayList2.size() - 1);
            q9fVar.setAddButtonVisible(true);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View q9fVar;
        if (i != 0) {
            q9fVar = new kd5(this.c, null);
            q9fVar.setBackgroundColor(0);
            q9fVar.setTag(-33024);
        } else {
            q9fVar = new q9f(4, 0, null, this.c, false, true);
        }
        return new mg9(q9fVar);
    }
}
