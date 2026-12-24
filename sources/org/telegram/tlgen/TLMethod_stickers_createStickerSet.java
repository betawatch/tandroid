package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_stickers_createStickerSet extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public boolean emojis;
    private int flags;
    public boolean masks;
    public String short_name;
    public String software;
    public ArrayList<TLRPC.TL_inputStickerSetItem> stickers = new ArrayList<>();
    public boolean text_color;
    public TLRPC.InputDocument thumb;
    public String title;
    public TLRPC.InputUser user_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1876841625);
        int flag = TLObject.setFlag(this.flags, 1, this.masks);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.emojis);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.text_color);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.thumb != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.software != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.short_name);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.thumb.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.stickers);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.software);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSet.TLdeserialize(inputSerializedData, i, z);
    }
}
