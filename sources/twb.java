// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class twb extends swb {
    @Override // swb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-65537);
        this.flags = readInt32;
        this.muted = TLObject.hasFlag(readInt32, 1);
        this.left = TLObject.hasFlag(this.flags, 2);
        this.can_self_unmute = TLObject.hasFlag(this.flags, 4);
        this.just_joined = TLObject.hasFlag(this.flags, 16);
        this.versioned = TLObject.hasFlag(this.flags, 32);
        this.min = TLObject.hasFlag(this.flags, 256);
        this.muted_by_you = TLObject.hasFlag(this.flags, 512);
        this.volume_by_admin = TLObject.hasFlag(this.flags, 1024);
        this.self = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.video_joined = TLObject.hasFlag(this.flags, 32768);
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.active_date = inputSerializedData.readInt32(z);
        }
        this.source = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.volume = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.about = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.raise_hand_rating = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.video = qwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.presentation = qwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
