// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fw2 extends kw2 {
    public final /* synthetic */ ContactsActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw2(ContactsActivity contactsActivity, Context context, int i, boolean z, lm6 lm6Var, int i2) {
        super(context, i, z, lm6Var, i2);
        this.P = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // od9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        usa usaVar;
        boolean z3 = false;
        this.J = false;
        byte b = this.G;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? ix2.r(i).k0 : ix2.r(i).i0).size();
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
            boolean isEmpty = ix2.r(i).b0.isEmpty();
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
            usaVar = contactsActivity.n;
            if (usaVar != null) {
                fw2 fw2Var = contactsActivity.b;
                if (fw2Var != null && !fw2Var.J) {
                    z3 = true;
                }
                usaVar.Y(z3, true);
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
        boolean isEmpty2 = ix2.r(i).b0.isEmpty();
        this.K = !isEmpty2;
        if (this.J) {
        }
        this.L = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.P;
        contactsActivity2.e0();
        usaVar = contactsActivity2.n;
        if (usaVar != null) {
        }
        contactsActivity2.f0();
        return i3;
    }

    @Override // od9, yd9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.P;
        td9 td9Var = contactsActivity.d;
        if (td9Var == null || td9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.G;
        td9 td9Var2 = contactsActivity.d;
        if (z) {
            td9Var2.setFastScrollVisible(b != 2);
        } else {
            td9Var2.setFastScrollVisible(b != 0);
        }
    }
}
