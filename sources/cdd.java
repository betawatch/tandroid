// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cdd extends ycd {
    public boolean emojis;
    public ArrayList<dsb> stickers;
    public boolean text_color;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "webPageAttributeStickerSet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.emojis = TLObject.hasFlag(readInt32, 1);
        this.text_color = TLObject.hasFlag(this.flags, 2);
        this.stickers = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1355547603);
        int flag = TLObject.setFlag(this.flags, 1, this.emojis);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.text_color);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.stickers);
    }
}
