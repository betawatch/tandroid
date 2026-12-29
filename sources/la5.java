// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class la5 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ la5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.telegram.tgnet.TLRPC$TL_error] */
    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str = (String) obj2;
                c cVar = aVar.d;
                if (importedWalletProof != null) {
                    pee peeVar = new pee();
                    peeVar.new_public_key = aVar.c;
                    s4d s4dVar = new s4d();
                    peeVar.proof = s4dVar;
                    s4dVar.signature = importedWalletProof.signature;
                    s4dVar.timestamp = importedWalletProof.timestamp;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(peeVar, new lc((byte) 0), new la5(aVar, (byte) 1));
                    break;
                } else {
                    c.o("disable backup: failed to prove challenge: ".concat(str != null ? str : "NULL_ERROR"));
                    break;
                }
            default:
                u4d u4dVar = (u4d) obj;
                ?? r5 = (TLRPC.TL_error) obj2;
                c cVar2 = aVar.d;
                if (u4dVar != null) {
                    cVar2.G0(u4dVar);
                    cVar2.f0();
                    nm.i3(new xq3((byte) 8), 1000L);
                    break;
                } else {
                    StringBuilder sb = new StringBuilder("disable backup: failed to disable backup on server: ");
                    sb.append((Object) (r5 != 0 ? r5 : "NULL_ERROR"));
                    c.o(sb.toString());
                    break;
                }
        }
    }
}
