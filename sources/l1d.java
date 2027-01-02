// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l1d extends k1d {
    @Override // k1d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-9);
        this.flags = readInt32;
        this.message_colors_animated = TLObject.hasFlag(readInt32, 4);
        this.base_theme = vfb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.accent_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.message_colors = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallpaper = mbd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
