// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class swb extends pwb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "groupCallParticipant";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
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
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.paid_stars_total = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(708691884);
        int flag = TLObject.setFlag(this.flags, 1, this.muted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.left);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.can_self_unmute);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.just_joined);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.versioned);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 256, this.min);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 512, this.muted_by_you);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 1024, this.volume_by_admin);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_12, this.self);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 32768, this.video_joined);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 2048, this.about != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 64, this.video != null);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_14, this.presentation != null);
        this.flags = flag13;
        outputSerializedData.writeInt32(flag13);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.active_date);
        }
        outputSerializedData.writeInt32(this.source);
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt32(this.volume);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.about);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt64(this.raise_hand_rating);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.video.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.presentation.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeInt64(this.paid_stars_total);
        }
    }
}
