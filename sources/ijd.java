// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ijd extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ ijd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        tpc tpcVar;
        switch (this.a) {
            case 0:
                if (236939414 != i) {
                    tpcVar = null;
                } else {
                    tpcVar = new tpc();
                    tpcVar.sessions = new ArrayList<>();
                }
                return (tpc) TLObject.TLdeserialize("wallet.tonConnectSessions", tpcVar, inputSerializedData, i, z);
            default:
                return (opc) TLObject.TLdeserialize("wallet.proofChallenge", -1713105145 != i ? null : new opc(), inputSerializedData, i, z);
        }
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "wallet.tonConnectGetSessions";
            default:
                return "wallet.getProofChallenge";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1476414098);
                break;
            default:
                outputSerializedData.writeInt32(539354775);
                break;
        }
    }
}
