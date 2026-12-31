// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class icd extends dcd {
    public zbd action;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletTransactionPeerStaking";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        zbd zbdVar = readInt32 != 253279603 ? readInt32 != 887385256 ? readInt32 != 1438248251 ? null : zbd.a : zbd.c : zbd.b;
        if (zbdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "WalletStakingAction", readInt32, z);
        }
        this.action = zbdVar;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1619557385);
        this.action.serializeToStream(outputSerializedData);
    }
}
