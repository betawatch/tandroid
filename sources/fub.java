// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fub extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int date;
    private int flags;
    public bnc peer;
    public long requested_by;
    public boolean visible;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "communityPeerRequest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.visible = TLObject.hasFlag(readInt32, 1);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requested_by = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2078997125);
        int flag = TLObject.setFlag(this.flags, 1, this.visible);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.requested_by);
        outputSerializedData.writeInt32(this.date);
    }
}
