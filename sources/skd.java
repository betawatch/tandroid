// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class skd extends TLMethod {
    public final /* synthetic */ byte a;

    public /* synthetic */ skd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        brc brcVar;
        switch (this.a) {
            case 0:
                if (236939414 != i) {
                    brcVar = null;
                } else {
                    brcVar = new brc();
                    brcVar.sessions = new ArrayList<>();
                }
                return (brc) TLObject.TLdeserialize("wallet.tonConnectSessions", brcVar, inputSerializedData, i, z);
            default:
                return (wqc) TLObject.TLdeserialize("wallet.proofChallenge", -1713105145 != i ? null : new wqc(), inputSerializedData, i, z);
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
