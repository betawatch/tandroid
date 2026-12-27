// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iva implements vr3 {
    public final /* synthetic */ bwa a;

    public iva(bwa bwaVar) {
        this.a = bwaVar;
    }

    @Override // vr3
    public final void a(dv6 dv6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((wr3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !xg2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        bwa bwaVar = this.a;
        bwaVar.y2 = arrayList;
        for (int i2 = 0; i2 < bwaVar.y2.size(); i2++) {
            wr3 wr3Var = (wr3) bwaVar.y2.get(i2);
            TLObject tLObject2 = wr3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                wp7.w1(bwaVar.a).p4((TLRPC.User) wr3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                wp7.w1(bwaVar.a).h4((TLRPC.Chat) wr3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                wp7.w1(bwaVar.a).m4((TLRPC.EncryptedChat) wr3Var.a, true);
            }
        }
        bwaVar.G1.f();
    }
}
