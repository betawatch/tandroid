// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e58 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public d58 f;
    public final wca h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public e58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        wca wcaVar = new wca(true);
        this.h = wcaVar;
        wcaVar.a = new gs6(this, (byte) 23);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = yw2.l(1, i, this.d);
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
            nv3 nv3Var = Utilities.g;
            d58 d58Var = new d58(this, str, b);
            this.f = d58Var;
            nv3Var.c(d58Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        wca wcaVar = this.h;
        int i = this.n.s;
        wcaVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // zn9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // zn9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((rh5) view).setText(uo6.M0(2131754369, "AddToExceptions"));
            return;
        }
        vuc vucVar = (vuc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            vucVar.f((h58) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            vucVar.setAddButtonVisible(false);
        } else {
            int l = yw2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            vucVar.d((TLObject) arrayList2.get(l), null, uo6.M0(2131747457, "NotificationsOn"), l != arrayList2.size() - 1);
            vucVar.setAddButtonVisible(true);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View vucVar;
        if (i != 0) {
            vucVar = new rh5(this.c, null);
            vucVar.setBackgroundColor(0);
            vucVar.setTag(-33024);
        } else {
            vucVar = new vuc(4, 0, null, this.c, false, true);
        }
        return new en9(vucVar);
    }
}
