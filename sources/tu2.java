// default package

import android.content.Context;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tu2 extends yu2 {
    public final /* synthetic */ ContactsActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu2(ContactsActivity contactsActivity, Context context, int i, boolean z, ik6 ik6Var, int i2) {
        super(context, i, z, ik6Var, i2);
        this.P = contactsActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // ma9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        kpa kpaVar;
        boolean z3 = false;
        this.J = false;
        byte b = this.G;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? wv2.r(i).k0 : wv2.r(i).i0).size();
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
            boolean isEmpty = wv2.r(i).b0.isEmpty();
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
            kpaVar = contactsActivity.n;
            if (kpaVar != null) {
                tu2 tu2Var = contactsActivity.b;
                if (tu2Var != null && !tu2Var.J) {
                    z3 = true;
                }
                kpaVar.Y(z3, true);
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
        boolean isEmpty2 = wv2.r(i).b0.isEmpty();
        this.K = !isEmpty2;
        if (this.J) {
        }
        this.L = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.P;
        contactsActivity2.e0();
        kpaVar = contactsActivity2.n;
        if (kpaVar != null) {
        }
        contactsActivity2.f0();
        return i3;
    }

    @Override // ma9, xa9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.P;
        ra9 ra9Var = contactsActivity.d;
        if (ra9Var == null || ra9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.G;
        ra9 ra9Var2 = contactsActivity.d;
        if (z) {
            ra9Var2.setFastScrollVisible(b != 2);
        } else {
            ra9Var2.setFastScrollVisible(b != 0);
        }
    }
}
