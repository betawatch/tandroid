// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class aw7 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public zv7 f;
    public final j2a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public aw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        j2a j2aVar = new j2a(true);
        this.h = j2aVar;
        j2aVar.a = new mq6(this, (byte) 19);
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = zt2.k(1, i, this.d);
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
            vq3 vq3Var = Utilities.g;
            zv7 zv7Var = new zv7(this, str, b);
            this.f = zv7Var;
            vq3Var.c(zv7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        j2a j2aVar = this.h;
        int i = this.n.s;
        j2aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // yd9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // yd9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((q95) view).setText(ag6.M0(2131754369, "AddToExceptions"));
            return;
        }
        kic kicVar = (kic) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            kicVar.f((dw7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            kicVar.setAddButtonVisible(false);
        } else {
            int k = zt2.k(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            kicVar.d((TLObject) arrayList2.get(k), null, ag6.M0(2131747566, "NotificationsOn"), k != arrayList2.size() - 1);
            kicVar.setAddButtonVisible(true);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View kicVar;
        if (i != 0) {
            kicVar = new q95(this.c, null);
            kicVar.setBackgroundColor(0);
            kicVar.setTag(-33024);
        } else {
            kicVar = new kic(4, 0, null, this.c, false, true);
        }
        return new dd9(kicVar);
    }
}
