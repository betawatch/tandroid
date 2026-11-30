// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s22 implements ha9, x22 {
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

    @Override // ha9
    public final boolean d(int i, View view) {
        Object O;
        g32 g32Var = this.a;
        xa9 adapter = g32Var.s.getAdapter();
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
