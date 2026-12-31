// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q2c extends g2c {
    public String hash;
    public h4c peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInvoiceStarGiftPrepaidUpgrade";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1710536520);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.hash);
    }
}
