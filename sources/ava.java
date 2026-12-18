// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ava implements yq3 {
    public final /* synthetic */ tva a;

    public ava(tva tvaVar) {
        this.a = tvaVar;
    }

    @Override // yq3
    public final void a(cu6 cu6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((zq3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !dg2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        tva tvaVar = this.a;
        tvaVar.y2 = arrayList;
        for (int i2 = 0; i2 < tvaVar.y2.size(); i2++) {
            zq3 zq3Var = (zq3) tvaVar.y2.get(i2);
            TLObject tLObject2 = zq3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                ep7.s1(tvaVar.a).j4((TLRPC.User) zq3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                ep7.s1(tvaVar.a).b4((TLRPC.Chat) zq3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                ep7.s1(tvaVar.a).g4((TLRPC.EncryptedChat) zq3Var.a, true);
            }
        }
        tvaVar.G1.f();
    }
}
