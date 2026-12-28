// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mcb extends l16 {
    public int f;
    public final /* synthetic */ tcb g;

    public mcb(tcb tcbVar) {
        this.g = tcbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2) {
        int i = kg9Var.f;
        if (i == 3 || i != kg9Var2.f) {
            return false;
        }
        tcb tcbVar = this.g;
        if (tcbVar.L1 == null) {
            return false;
        }
        int b = kg9Var.b();
        int b2 = kg9Var2.b();
        tcbVar.L1.documents.add(b2, tcbVar.L1.documents.remove(b));
        tcbVar.m1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // j16
    public final void q(kg9 kg9Var, int i) {
        tcb tcbVar = this.g;
        if (i != 0 || tcbVar.o1 == null || this.f <= 0) {
            if (i == 2) {
                tcbVar.o1 = ((xab) kg9Var.a).getSticker();
            }
        } else {
            r9e r9eVar = new r9e();
            r9eVar.position = this.f;
            r9eVar.sticker = sy6.d0(tcbVar.o1, "").document;
            this.f = -1;
            tcbVar.o1 = null;
        }
    }

    @Override // j16
    public final void r(kg9 kg9Var) {
    }

    @Override // j16
    public final void p(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2, int i, int i2, int i3) {
    }
}
