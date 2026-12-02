// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class q72 implements f42 {
    public final /* synthetic */ vhc a;
    public final /* synthetic */ r41 b;
    public final /* synthetic */ e c;

    public q72(r41 r41Var, vhc vhcVar, e eVar) {
        this.a = vhcVar;
        this.b = r41Var;
        this.c = eVar;
    }

    @Override // f42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new sl8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // f42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new tl8((nca) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // f42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // f42
    public final void T() {
    }
}
