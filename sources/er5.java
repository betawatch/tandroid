// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class er5 extends ei8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ hr5 b;

    public er5(hr5 hr5Var, ArrayList arrayList) {
        this.b = hr5Var;
        this.a = arrayList;
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ds6) this.a.get(0));
    }

    @Override // ei8, ki8
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gr5 gr5Var = this.b.b;
        if (gr5Var == null) {
            return null;
        }
        return gr5Var.getCloseIntoObject();
    }

    @Override // ei8, ki8
    public final boolean T() {
        return false;
    }

    @Override // ei8, ki8
    public final boolean y() {
        return false;
    }
}
