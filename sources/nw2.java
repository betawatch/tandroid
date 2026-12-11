// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nw2 extends sw2 {
    public final /* synthetic */ ContactsActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw2(ContactsActivity contactsActivity, Context context, int i, boolean z, vn6 vn6Var, int i2) {
        super(context, i, z, vn6Var, i2);
        this.P = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // te9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        xta xtaVar;
        boolean z3 = false;
        this.J = false;
        byte b = this.G;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? px2.r(i).k0 : px2.r(i).i0).size();
            if (size == 0) {
                this.J = true;
            }
            if (i2 == 0) {
                size++;
            }
            z = this.F;
            if (z) {
                size++;
            }
            boolean isEmpty = px2.r(i).b0.isEmpty();
            this.K = !isEmpty;
            z2 = !this.J && this.x && !z && i2 == 0;
            this.L = z2;
            if (z2) {
                i3 = size;
            } else if (isEmpty) {
                i3 = 1;
            }
            ContactsActivity contactsActivity = this.P;
            contactsActivity.f0();
            xtaVar = contactsActivity.n;
            if (xtaVar != null) {
                nw2 nw2Var = contactsActivity.b;
                if (nw2Var != null && !nw2Var.J) {
                    z3 = true;
                }
                xtaVar.Y(z3, true);
            }
            contactsActivity.g0();
            return i3;
        }
        this.J = this.E.isEmpty();
        size = 1;
        if (i2 == 0) {
        }
        z = this.F;
        if (z) {
        }
        boolean isEmpty2 = px2.r(i).b0.isEmpty();
        this.K = !isEmpty2;
        if (this.J) {
        }
        this.L = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.P;
        contactsActivity2.f0();
        xtaVar = contactsActivity2.n;
        if (xtaVar != null) {
        }
        contactsActivity2.g0();
        return i3;
    }

    @Override // te9, df9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.P;
        ye9 ye9Var = contactsActivity.d;
        if (ye9Var == null || ye9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.G;
        ye9 ye9Var2 = contactsActivity.d;
        if (z) {
            ye9Var2.setFastScrollVisible(b != 2);
        } else {
            ye9Var2.setFastScrollVisible(b != 0);
        }
    }
}
