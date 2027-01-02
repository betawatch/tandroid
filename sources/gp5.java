// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gp5 extends kf8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ jp5 b;

    public gp5(jp5 jp5Var, ArrayList arrayList) {
        this.b = jp5Var;
        this.a = arrayList;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((vp6) this.a.get(0));
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ip5 ip5Var = this.b.b;
        if (ip5Var == null) {
            return null;
        }
        return ip5Var.getCloseIntoObject();
    }

    @Override // kf8, qf8
    public final boolean T() {
        return false;
    }

    @Override // kf8, qf8
    public final boolean y() {
        return false;
    }
}
