// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jyb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public bnc peer;
    public e0d storyItem;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "foundStory";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-394605632);
        this.peer.serializeToStream(outputSerializedData);
        this.storyItem.serializeToStream(outputSerializedData);
    }
}
