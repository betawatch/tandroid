// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class inc extends hnc {
    public int distance;
    public int expires;
    public bnc peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "peerLocated";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.expires = inputSerializedData.readInt32(z);
        this.distance = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-901375139);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.expires);
        outputSerializedData.writeInt32(this.distance);
    }
}
