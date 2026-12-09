// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pw2 extends uw2 {
    public final /* synthetic */ ContactsActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw2(ContactsActivity contactsActivity, Context context, int i, boolean z, wn6 wn6Var, int i2) {
        super(context, i, z, wn6Var, i2);
        this.P = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // cf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        eua euaVar;
        boolean z3 = false;
        this.J = false;
        byte b = this.G;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? sx2.r(i).k0 : sx2.r(i).i0).size();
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
            boolean isEmpty = sx2.r(i).b0.isEmpty();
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
            euaVar = contactsActivity.n;
            if (euaVar != null) {
                pw2 pw2Var = contactsActivity.b;
                if (pw2Var != null && !pw2Var.J) {
                    z3 = true;
                }
                euaVar.Y(z3, true);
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
        boolean isEmpty2 = sx2.r(i).b0.isEmpty();
        this.K = !isEmpty2;
        if (this.J) {
        }
        this.L = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.P;
        contactsActivity2.e0();
        euaVar = contactsActivity2.n;
        if (euaVar != null) {
        }
        contactsActivity2.f0();
        return i3;
    }

    @Override // cf9, mf9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.P;
        hf9 hf9Var = contactsActivity.d;
        if (hf9Var == null || hf9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.G;
        hf9 hf9Var2 = contactsActivity.d;
        if (z) {
            hf9Var2.setFastScrollVisible(b != 2);
        } else {
            hf9Var2.setFastScrollVisible(b != 0);
        }
    }
}
