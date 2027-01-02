// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class mcd extends hcd {
    public dcd action;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletTransactionPeerStaking";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        dcd dcdVar = readInt32 != 253279603 ? readInt32 != 887385256 ? readInt32 != 1438248251 ? null : dcd.a : dcd.c : dcd.b;
        if (dcdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "WalletStakingAction", readInt32, z);
        }
        this.action = dcdVar;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1619557385);
        outputSerializedData.writeInt32(this.action.constructor);
    }
}
