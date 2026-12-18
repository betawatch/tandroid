// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ey2 extends jy2 {
    public final /* synthetic */ ContactsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey2(ContactsActivity contactsActivity, Context context, int i, boolean z, cu6 cu6Var, int i2) {
        super(context, i, z, cu6Var, i2);
        this.S = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // wm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        g3b g3bVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? gz2.r(i).n0 : gz2.r(i).l0).size();
            if (size == 0) {
                this.M = true;
            }
            if (i2 == 0) {
                size++;
            }
            z = this.I;
            if (z) {
                size++;
            }
            boolean isEmpty = gz2.r(i).e0.isEmpty();
            this.N = !isEmpty;
            z2 = !this.M && this.x && !z && i2 == 0;
            this.O = z2;
            if (z2) {
                i3 = size;
            } else if (isEmpty) {
                i3 = 1;
            }
            ContactsActivity contactsActivity = this.S;
            contactsActivity.l0();
            g3bVar = contactsActivity.n;
            if (g3bVar != null) {
                ey2 ey2Var = contactsActivity.b;
                if (ey2Var != null && !ey2Var.M) {
                    z3 = true;
                }
                g3bVar.Y(z3, true);
            }
            contactsActivity.m0();
            return i3;
        }
        this.M = this.H.isEmpty();
        size = 1;
        if (i2 == 0) {
        }
        z = this.I;
        if (z) {
        }
        boolean isEmpty2 = gz2.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.l0();
        g3bVar = contactsActivity2.n;
        if (g3bVar != null) {
        }
        contactsActivity2.m0();
        return i3;
    }

    @Override // wm9, gn9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        bn9 bn9Var = contactsActivity.d;
        if (bn9Var == null || bn9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        bn9 bn9Var2 = contactsActivity.d;
        if (z) {
            bn9Var2.setFastScrollVisible(b != 2);
        } else {
            bn9Var2.setFastScrollVisible(b != 0);
        }
    }
}
