// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dfb extends afb {
    public String tone;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "aiComposeToneDefault";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tone = inputSerializedData.readString(z);
        this.emoji_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1683135468);
        outputSerializedData.writeString(this.tone);
        outputSerializedData.writeInt64(this.emoji_id);
        outputSerializedData.writeString(this.title);
    }
}
