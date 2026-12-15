// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ax2 extends fx2 {
    public final /* synthetic */ ContactsActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax2(ContactsActivity contactsActivity, Context context, int i, boolean z, wo6 wo6Var, int i2) {
        super(context, i, z, wo6Var, i2);
        this.P = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // bg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        lva lvaVar;
        boolean z3 = false;
        this.J = false;
        byte b = this.G;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? by2.r(i).k0 : by2.r(i).i0).size();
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
            boolean isEmpty = by2.r(i).b0.isEmpty();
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
            lvaVar = contactsActivity.n;
            if (lvaVar != null) {
                ax2 ax2Var = contactsActivity.b;
                if (ax2Var != null && !ax2Var.J) {
                    z3 = true;
                }
                lvaVar.Y(z3, true);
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
        boolean isEmpty2 = by2.r(i).b0.isEmpty();
        this.K = !isEmpty2;
        if (this.J) {
        }
        this.L = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.P;
        contactsActivity2.f0();
        lvaVar = contactsActivity2.n;
        if (lvaVar != null) {
        }
        contactsActivity2.g0();
        return i3;
    }

    @Override // bg9, lg9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.P;
        gg9 gg9Var = contactsActivity.d;
        if (gg9Var == null || gg9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.G;
        gg9 gg9Var2 = contactsActivity.d;
        if (z) {
            gg9Var2.setFastScrollVisible(b != 2);
        } else {
            gg9Var2.setFastScrollVisible(b != 0);
        }
    }
}
