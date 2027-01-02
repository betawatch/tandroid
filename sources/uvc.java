// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uvc extends nvc {
    public int backdrop_id;
    public ArrayList<zpc> emojis = new ArrayList<>();
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "shareThemeEmojiBackdrop";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.backdrop_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.emojis = Vector.deserialize(inputSerializedData, new ffb((byte) 6), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1689466081);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.backdrop_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.emojis);
        }
    }
}
