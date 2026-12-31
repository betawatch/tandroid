// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s7c extends TLObject {
    public int accent_color;
    public dlb base_theme;
    public int flags;
    public ArrayList<Integer> message_colors;
    public boolean message_colors_animated;
    public int outbox_accent_color;
    public d8c wallpaper;
    public jbd wallpaper_settings;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputThemeSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.message_colors_animated = TLObject.hasFlag(readInt32, 4);
        this.base_theme = dlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.accent_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.outbox_accent_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.message_colors = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.wallpaper = (d8c) TLObject.TLdeserialize("InputWallPaper", readInt322 != -1770371538 ? readInt322 != -433014407 ? readInt322 != 1913199744 ? null : new g8c() : new e8c() : new f8c(), inputSerializedData, readInt322, z);
            this.wallpaper_settings = jbd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1881255857);
        int flag = TLObject.setFlag(this.flags, 4, this.message_colors_animated);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.base_theme.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.accent_color);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.outbox_accent_color);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.message_colors);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallpaper.serializeToStream(outputSerializedData);
            this.wallpaper_settings.serializeToStream(outputSerializedData);
        }
    }
}
