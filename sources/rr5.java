// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class rr5 extends bi8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ur5 b;

    public rr5(ur5 ur5Var, ArrayList arrayList) {
        this.b = ur5Var;
        this.a = arrayList;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ms6) this.a.get(0));
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        tr5 tr5Var = this.b.b;
        if (tr5Var == null) {
            return null;
        }
        return tr5Var.getCloseIntoObject();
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
