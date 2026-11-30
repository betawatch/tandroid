// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s22 implements b99, x22 {
    public final /* synthetic */ g32 a;

    public /* synthetic */ s22(g32 g32Var) {
        this.a = g32Var;
    }

    @Override // x22
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        g32 g32Var = this.a;
        g32Var.b.a(true);
        g32Var.K.b(tL_userContact_old2, z, i, j);
    }

    @Override // b99
    public final boolean e(int i, View view) {
        Object O;
        g32 g32Var = this.a;
        r99 adapter = g32Var.s.getAdapter();
        c32 c32Var = g32Var.G;
        if (adapter == c32Var) {
            O = c32Var.E(i);
        } else {
            a32 a32Var = g32Var.F;
            O = a32Var.O(a32Var.S(i), a32Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        g32Var.P((f32) view, O);
        return true;
    }

    @Override // x22
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
