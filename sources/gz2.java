// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gz2 extends pda {
    public final /* synthetic */ ContactsActivity O;

    public gz2(ContactsActivity contactsActivity, Context context, mv6 mv6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = mv6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        wda wdaVar = new wda(true);
        this.f = wdaVar;
        wdaVar.a = new nda(this);
    }

    @Override // pda
    public final void F() {
        if (this.H || this.f.e() || b() != 0) {
            return;
        }
        this.O.c.e(false, true);
    }
}
