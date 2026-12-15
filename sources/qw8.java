// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw8 implements gz4, wf9, zi5 {
    public final /* synthetic */ tw8 a;

    public /* synthetic */ qw8(tw8 tw8Var) {
        this.a = tw8Var;
    }

    @Override // zi5
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.b0();
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        tw8 tw8Var = this.a;
        if (i < tw8Var.r || i >= tw8Var.s) {
            return false;
        }
        if (!tw8Var.E) {
            throw null;
        }
        tw8Var.a0(Long.valueOf(tw8Var.getMessagesController().z0.keyAt(i - tw8Var.r)), view);
        return true;
    }

    @Override // gz4
    public final Object n(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(gyb.p1(0.12f, gyb.v0(null, gyb.j7, false)));
        }
        return null;
    }
}
