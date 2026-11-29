// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nv2 extends dy9 {
    public final /* synthetic */ ContactsActivity L;

    public nv2(ContactsActivity contactsActivity, Context context, zj6 zj6Var, boolean z, boolean z2, boolean z3) {
        this.L = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.I = new ArrayList();
        this.c = context;
        this.h = zj6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        ky9 ky9Var = new ky9(true);
        this.f = ky9Var;
        ky9Var.a = new by9(this);
    }

    @Override // dy9
    public final void F() {
        if (this.E || this.f.e() || b() != 0) {
            return;
        }
        this.L.c.e(false, true);
    }
}
