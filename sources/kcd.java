// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class kcd extends hcd {
    public tbd action;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletTransactionPeerOnchainGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject wbdVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1710739570:
                wbdVar = new wbd();
                break;
            case -978823956:
                wbdVar = new acd();
                break;
            case -628781360:
                wbdVar = new bcd();
                break;
            case -451948018:
                wbdVar = new zbd();
                break;
            case -187298232:
                wbdVar = new xbd();
                break;
            case -114117331:
                wbdVar = new ubd();
                break;
            case 1208637885:
                wbdVar = new vbd();
                break;
            case 1707653005:
                wbdVar = new ybd();
                break;
            default:
                wbdVar = null;
                break;
        }
        tbd tbdVar = (tbd) TLObject.TLdeserialize("WalletOnchainGiftAction", wbdVar, inputSerializedData, readInt32, z);
        this.action = tbdVar;
        this.address = xw7.a(tbdVar);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1257549816);
        this.action.serializeToStream(outputSerializedData);
    }
}
