// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ss7 extends z79 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public rs7 f;
    public final jv9 h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public ss7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        jv9 jv9Var = new jv9(true);
        this.h = jv9Var;
        jv9Var.a = new l36(this, (byte) 28);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = sr2.l(1, i, this.d);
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
            kp3 kp3Var = Utilities.g;
            rs7 rs7Var = new rs7(this, str, b);
            this.f = rs7Var;
            kp3Var.c(rs7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        jv9 jv9Var = this.h;
        int i = this.n.s;
        jv9Var.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // d89
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // d89
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((u85) view).setText(md6.M0(2131754369, "AddToExceptions"));
            return;
        }
        vhf vhfVar = (vhf) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            vhfVar.f((vs7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            vhfVar.setAddButtonVisible(false);
        } else {
            int l = sr2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            vhfVar.e((TLObject) arrayList2.get(l), null, md6.M0(2131747424, "NotificationsOn"), l != arrayList2.size() - 1);
            vhfVar.setAddButtonVisible(true);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View vhfVar;
        if (i != 0) {
            vhfVar = new u85(this.c, null);
            vhfVar.setBackgroundColor(0);
            vhfVar.setTag(-33024);
        } else {
            vhfVar = new vhf(4, 0, null, this.c, false, true);
        }
        return new k79(vhfVar);
    }
}
