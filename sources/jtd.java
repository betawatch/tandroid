// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jtd extends htd {
    private int flags;
    public String state;
    public f0d stealth_mode;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.allStoriesNotModified";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.state = inputSerializedData.readString(z);
        this.stealth_mode = f0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(291044926);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.state);
        this.stealth_mode.serializeToStream(outputSerializedData);
    }
}
