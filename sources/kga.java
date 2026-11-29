// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kga implements ym3 {
    public final /* synthetic */ dha a;

    public kga(dha dhaVar) {
        this.a = dhaVar;
    }

    @Override // ym3
    public final void a(zj6 zj6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((zm3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !de2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        dha dhaVar = this.a;
        dhaVar.z2 = arrayList;
        for (int i2 = 0; i2 < dhaVar.z2.size(); i2++) {
            zm3 zm3Var = (zm3) dhaVar.z2.get(i2);
            TLObject tLObject2 = zm3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                ye7.t1(dhaVar.a).j4((TLRPC.User) zm3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                ye7.t1(dhaVar.a).b4((TLRPC.Chat) zm3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                ye7.t1(dhaVar.a).g4((TLRPC.EncryptedChat) zm3Var.a, true);
            }
        }
        dhaVar.H1.f();
    }
}
