// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fz2 extends kz2 {
    public final /* synthetic */ ContactsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz2(ContactsActivity contactsActivity, Context context, int i, boolean z, jv6 jv6Var, int i2) {
        super(context, i, z, jv6Var, i2);
        this.S = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // pn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        c4b c4bVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? h03.r(i).n0 : h03.r(i).l0).size();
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
            boolean isEmpty = h03.r(i).e0.isEmpty();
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
            c4bVar = contactsActivity.n;
            if (c4bVar != null) {
                fz2 fz2Var = contactsActivity.b;
                if (fz2Var != null && !fz2Var.M) {
                    z3 = true;
                }
                c4bVar.Y(z3, true);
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
        boolean isEmpty2 = h03.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.l0();
        c4bVar = contactsActivity2.n;
        if (c4bVar != null) {
        }
        contactsActivity2.m0();
        return i3;
    }

    @Override // pn9, zn9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        un9 un9Var = contactsActivity.d;
        if (un9Var == null || un9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        un9 un9Var2 = contactsActivity.d;
        if (z) {
            un9Var2.setFastScrollVisible(b != 2);
        } else {
            un9Var2.setFastScrollVisible(b != 0);
        }
    }
}
