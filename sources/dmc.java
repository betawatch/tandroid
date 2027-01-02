// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dmc extends amc {
    public int accent_color;
    public ArrayList<Integer> colors;
    public int dark_accent_color;
    public ArrayList<Integer> dark_colors;
    public long gift_emoji_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "peerColorCollectible";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.collectible_id = inputSerializedData.readInt64(z);
        this.gift_emoji_id = inputSerializedData.readInt64(z);
        this.background_emoji_id = inputSerializedData.readInt64(z);
        this.accent_color = inputSerializedData.readInt32(z);
        this.colors = Vector.deserializeInt(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.dark_accent_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.dark_colors = Vector.deserializeInt(inputSerializedData, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1178573926);
        int flag = TLObject.setFlag(this.flags, 2, this.dark_colors != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.collectible_id);
        outputSerializedData.writeInt64(this.gift_emoji_id);
        outputSerializedData.writeInt64(this.background_emoji_id);
        outputSerializedData.writeInt32(this.accent_color);
        Vector.serializeInt(outputSerializedData, this.colors);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.dark_accent_color);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeInt(outputSerializedData, this.dark_colors);
        }
    }
}
