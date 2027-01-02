// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e22 implements q79, j22 {
    public final /* synthetic */ s22 a;

    public /* synthetic */ e22(s22 s22Var) {
        this.a = s22Var;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        Object O;
        s22 s22Var = this.a;
        d89 adapter = s22Var.O.getAdapter();
        o22 o22Var = s22Var.U;
        if (adapter == o22Var) {
            O = o22Var.E(i);
        } else {
            m22 m22Var = s22Var.T;
            O = m22Var.O(m22Var.S(i), m22Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        s22Var.d0((r22) view, O);
        return true;
    }

    @Override // j22
    public final void o(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        s22 s22Var = this.a;
        s22Var.d.V(true);
        s22Var.b0.o(tL_userContact_old2, z, i, j);
    }

    @Override // j22
    public final void k(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
