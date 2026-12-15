// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ay7 extends dg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public zx7 f;
    public final q4a h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public ay7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        q4a q4aVar = new q4a(true);
        this.h = q4aVar;
        q4aVar.a = new us6(this, (byte) 19);
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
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
            zx7 zx7Var = new zx7(this, str, b);
            this.f = zx7Var;
            tr3Var.c(zx7Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        q4a q4aVar = this.h;
        int i = this.n.s;
        q4aVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // jg9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // jg9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((vb5) view).setText(ii6.M0(2131754369, "AddToExceptions"));
            return;
        }
        clc clcVar = (clc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            clcVar.f((dy7) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            clcVar.setAddButtonVisible(false);
        } else {
            int i3 = zu2.i(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            clcVar.d((TLObject) arrayList2.get(i3), null, ii6.M0(2131747534, "NotificationsOn"), i3 != arrayList2.size() - 1);
            clcVar.setAddButtonVisible(true);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View clcVar;
        if (i != 0) {
            clcVar = new vb5(this.c, null);
            clcVar.setBackgroundColor(0);
            clcVar.setTag(-33024);
        } else {
            clcVar = new clc(4, 0, null, this.c, false, true);
        }
        return new of9(clcVar);
    }
}
