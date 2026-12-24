// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s58 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public r58 f;
    public final wda h;
    public final /* synthetic */ NotificationsCustomSettingsActivity n;

    public s58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        wda wdaVar = new wda(true);
        this.h = wdaVar;
        wdaVar.a = new xs6(this, (byte) 23);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int l = ax2.l(1, i, this.d);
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
            pv3 pv3Var = Utilities.g;
            r58 r58Var = new r58(this, str, b);
            this.f = r58Var;
            pv3Var.c(r58Var, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.h.f(null, null);
        wda wdaVar = this.h;
        int i = this.n.s;
        wdaVar.g(null, true, (i == 1 || i == 3) ? false : true, true, false, 0L, false, 0, 0);
        f();
    }

    @Override // zo9
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        return !arrayList.isEmpty() ? arrayList.size() + 1 + size : size;
    }

    @Override // zo9
    public final int d(int i) {
        return i == this.d.size() ? 1 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((vh5) view).setText(xo6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ewc ewcVar = (ewc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i < size) {
            ewcVar.f((v58) arrayList.get(i), (CharSequence) this.e.get(i), i != this.d.size() - 1);
            ewcVar.setAddButtonVisible(false);
        } else {
            int l = ax2.l(1, i, arrayList);
            ArrayList arrayList2 = this.h.e;
            ewcVar.d((TLObject) arrayList2.get(l), null, xo6.M0(2131747454, "NotificationsOn"), l != arrayList2.size() - 1);
            ewcVar.setAddButtonVisible(true);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View ewcVar;
        if (i != 0) {
            ewcVar = new vh5(this.c, null);
            ewcVar.setBackgroundColor(0);
            ewcVar.setTag(-33024);
        } else {
            ewcVar = new ewc(4, 0, null, this.c, false, true);
        }
        return new eo9(ewcVar);
    }
}
