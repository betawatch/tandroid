// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ov2 extends tv2 {
    public final /* synthetic */ ContactsActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov2(ContactsActivity contactsActivity, Context context, int i, boolean z, zj6 zj6Var, int i2) {
        super(context, i, z, zj6Var, i2);
        this.P = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // p99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        moa moaVar;
        boolean z3 = false;
        this.J = false;
        byte b = this.G;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? rw2.r(i).k0 : rw2.r(i).i0).size();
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
            boolean isEmpty = rw2.r(i).b0.isEmpty();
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
            moaVar = contactsActivity.n;
            if (moaVar != null) {
                ov2 ov2Var = contactsActivity.b;
                if (ov2Var != null && !ov2Var.J) {
                    z3 = true;
                }
                moaVar.Y(z3, true);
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
        boolean isEmpty2 = rw2.r(i).b0.isEmpty();
        this.K = !isEmpty2;
        if (this.J) {
        }
        this.L = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.P;
        contactsActivity2.f0();
        moaVar = contactsActivity2.n;
        if (moaVar != null) {
        }
        contactsActivity2.g0();
        return i3;
    }

    @Override // p99, aa9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.P;
        u99 u99Var = contactsActivity.d;
        if (u99Var == null || u99Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.G;
        u99 u99Var2 = contactsActivity.d;
        if (z) {
            u99Var2.setFastScrollVisible(b != 2);
        } else {
            u99Var2.setFastScrollVisible(b != 0);
        }
    }
}
