package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_photos_uploadProfilePhoto extends TLMethod<TLRPC.TL_photos_photo> {
    public TLRPC.InputUser bot;
    public boolean fallback;
    public TLRPC.InputFile file;
    public int flags;
    public TLRPC.InputFile video;
    public TLRPC.VideoSize video_emoji_markup;
    public double video_start_ts;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(59286453);
        int flag = TLObject.setFlag(this.flags, 8, this.fallback);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.bot != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.file != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.video != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.video_emoji_markup != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.file.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.video_emoji_markup.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_photos_photo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_photos_photo.TLdeserialize(inputSerializedData, i, z);
    }
}
