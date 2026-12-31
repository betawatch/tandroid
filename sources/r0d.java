// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r0d extends o0d {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "storyReactionPublicRepost";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        e0d a = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story = a;
        if (a != null) {
            a.dialogId = nth.n(this.peer_id);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-808644845);
        this.peer_id.serializeToStream(outputSerializedData);
        this.story.serializeToStream(outputSerializedData);
    }
}
