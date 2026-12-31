// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r75 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ r75(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [jxb] */
    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str = (String) obj2;
                c cVar = aVar.d;
                if (importedWalletProof != null) {
                    qne qneVar = new qne();
                    qneVar.new_public_key = aVar.c;
                    ybd ybdVar = new ybd();
                    qneVar.proof = ybdVar;
                    ybdVar.signature = importedWalletProof.signature;
                    ybdVar.timestamp = importedWalletProof.timestamp;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(qneVar, new mc((byte) 0), new r75(aVar, (byte) 1));
                    break;
                } else {
                    c.o("disable backup: failed to prove challenge: ".concat(str != null ? str : "NULL_ERROR"));
                    break;
                }
            default:
                acd acdVar = (acd) obj;
                ?? r5 = (jxb) obj2;
                c cVar2 = aVar.d;
                if (acdVar != null) {
                    cVar2.G0(acdVar);
                    cVar2.f0();
                    pm.i3(new hp3((byte) 8), 1000L);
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
