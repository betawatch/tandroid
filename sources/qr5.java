// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qr5 extends bi8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ tr5 b;

    public qr5(tr5 tr5Var, ArrayList arrayList) {
        this.b = tr5Var;
        this.a = arrayList;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ls6) this.a.get(0));
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sr5 sr5Var = this.b.b;
        if (sr5Var == null) {
            return null;
        }
        return sr5Var.getCloseIntoObject();
    }

    @Override // bi8, hi8
    public final boolean T() {
        return false;
    }

    @Override // bi8, hi8
    public final boolean y() {
        return false;
    }
}
