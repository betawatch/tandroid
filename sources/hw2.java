// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hw2 extends j5a {
    public final /* synthetic */ ContactsActivity O;

    public hw2(ContactsActivity contactsActivity, Context context, sp6 sp6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = sp6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        q5a q5aVar = new q5a(true);
        this.f = q5aVar;
        q5aVar.a = new h39(this, (byte) 11);
    }

    @Override // j5a
    public final void F() {
        if (this.H || this.f.e() || b() != 0) {
            return;
        }
        this.O.c.e(false, true);
    }
}
