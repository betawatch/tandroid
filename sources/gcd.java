// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class gcd extends dcd {
    public pbd action;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletTransactionPeerOnchainGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject sbdVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1710739570:
                sbdVar = new sbd();
                break;
            case -978823956:
                sbdVar = new wbd();
                break;
            case -628781360:
                sbdVar = new xbd();
                break;
            case -451948018:
                sbdVar = new vbd();
                break;
            case -187298232:
                sbdVar = new tbd();
                break;
            case -114117331:
                sbdVar = new qbd();
                break;
            case 1208637885:
                sbdVar = new rbd();
                break;
            case 1707653005:
                sbdVar = new ubd();
                break;
            default:
                sbdVar = null;
                break;
        }
        pbd pbdVar = (pbd) TLObject.TLdeserialize("WalletOnchainGiftAction", sbdVar, inputSerializedData, readInt32, z);
        this.action = pbdVar;
        this.address = nz7.a(pbdVar);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1257549816);
        this.action.serializeToStream(outputSerializedData);
    }
}
