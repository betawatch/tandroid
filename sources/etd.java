// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class etd extends btd {
    private int flags;
    public String state;
    public b0d stealth_mode;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.allStoriesNotModified";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.state = inputSerializedData.readString(z);
        this.stealth_mode = b0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(291044926);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.state);
        this.stealth_mode.serializeToStream(outputSerializedData);
    }
}
