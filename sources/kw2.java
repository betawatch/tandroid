// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kw2 extends pw2 {
    public final /* synthetic */ ContactsActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw2(ContactsActivity contactsActivity, Context context, int i, boolean z, qm6 qm6Var, int i2) {
        super(context, i, z, qm6Var, i2);
        this.P = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // xd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        hta htaVar;
        boolean z3 = false;
        this.J = false;
        byte b = this.G;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? nx2.r(i).k0 : nx2.r(i).i0).size();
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
            boolean isEmpty = nx2.r(i).b0.isEmpty();
            this.K = !isEmpty;
            z2 = !this.J && this.x && !z && i2 == 0;
            this.L = z2;
            if (z2) {
                i3 = size;
            } else if (isEmpty) {
                i3 = 1;
            }
            ContactsActivity contactsActivity = this.P;
            contactsActivity.e0();
            htaVar = contactsActivity.n;
            if (htaVar != null) {
                kw2 kw2Var = contactsActivity.b;
                if (kw2Var != null && !kw2Var.J) {
                    z3 = true;
                }
                htaVar.Y(z3, true);
            }
            contactsActivity.f0();
            return i3;
        }
        this.J = this.E.isEmpty();
        size = 1;
        if (i2 == 0) {
        }
        z = this.F;
        if (z) {
        }
        boolean isEmpty2 = nx2.r(i).b0.isEmpty();
        this.K = !isEmpty2;
        if (this.J) {
        }
        this.L = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.P;
        contactsActivity2.e0();
        htaVar = contactsActivity2.n;
        if (htaVar != null) {
        }
        contactsActivity2.f0();
        return i3;
    }

    @Override // xd9, ie9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.P;
        ce9 ce9Var = contactsActivity.d;
        if (ce9Var == null || ce9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.G;
        ce9 ce9Var2 = contactsActivity.d;
        if (z) {
            ce9Var2.setFastScrollVisible(b != 2);
        } else {
            ce9Var2.setFastScrollVisible(b != 0);
        }
    }
}
