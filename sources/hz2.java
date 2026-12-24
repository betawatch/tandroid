// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hz2 extends mz2 {
    public final /* synthetic */ ContactsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz2(ContactsActivity contactsActivity, Context context, int i, boolean z, mv6 mv6Var, int i2) {
        super(context, i, z, mv6Var, i2);
        this.S = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // po9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        c5b c5bVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? j03.r(i).n0 : j03.r(i).l0).size();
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
            boolean isEmpty = j03.r(i).e0.isEmpty();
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
            c5bVar = contactsActivity.n;
            if (c5bVar != null) {
                hz2 hz2Var = contactsActivity.b;
                if (hz2Var != null && !hz2Var.M) {
                    z3 = true;
                }
                c5bVar.Y(z3, true);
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
        boolean isEmpty2 = j03.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.l0();
        c5bVar = contactsActivity2.n;
        if (c5bVar != null) {
        }
        contactsActivity2.m0();
        return i3;
    }

    @Override // po9, zo9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        uo9 uo9Var = contactsActivity.d;
        if (uo9Var == null || uo9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        uo9 uo9Var2 = contactsActivity.d;
        if (z) {
            uo9Var2.setFastScrollVisible(b != 2);
        } else {
            uo9Var2.setFastScrollVisible(b != 0);
        }
    }
}
