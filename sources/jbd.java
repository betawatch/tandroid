// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jbd extends hbd {
    public long emoji_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoSizeEmojiMarkup";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoji_id = inputSerializedData.readInt64(z);
        this.background_colors = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-128171716);
        outputSerializedData.writeInt64(this.emoji_id);
        Vector.serializeInt(outputSerializedData, this.background_colors);
    }
}
