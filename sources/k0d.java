// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class k0d extends i0d {
    public int sent_paid_reaction_count;
    public mlc sent_paid_reaction_privacy;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "storyItem";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pinned = TLObject.hasFlag(readInt32, 32);
        this.isPublic = TLObject.hasFlag(this.flags, 128);
        this.close_friends = TLObject.hasFlag(this.flags, 256);
        this.min = TLObject.hasFlag(this.flags, 512);
        this.noforwards = TLObject.hasFlag(this.flags, 1024);
        this.edited = TLObject.hasFlag(this.flags, 2048);
        this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.out = TLObject.hasFlag(this.flags, 65536);
        this.id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.fwd_from = h0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.expire_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.caption = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        this.media = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.media_areas = Vector.deserialize(inputSerializedData, new tbc((byte) 29), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.privacy = Vector.deserialize(inputSerializedData, new j0d((byte) 0), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.views = c1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.sent_reaction = zpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            this.albums = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.music = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.sent_paid_reaction_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.sent_paid_reaction_privacy = mlc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-487799091);
        int flag = TLObject.setFlag(this.flags, 32, this.pinned);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 512, this.min);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 65536, this.out);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 262144, this.from_id != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 131072, this.fwd_from != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 1, this.caption != null);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 8, this.views != null);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 32768, this.sent_reaction != null);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, TLObject.FLAG_19, this.albums != null);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, TLObject.FLAG_20, this.music != null);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, TLObject.FLAG_22, this.sent_paid_reaction_privacy != null);
        this.flags = flag17;
        outputSerializedData.writeInt32(flag17);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.fwd_from.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.expire_date);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.caption);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        this.media.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            Vector.serialize(outputSerializedData, this.media_areas);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.privacy);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.views.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.sent_reaction.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            Vector.serializeInt(outputSerializedData, this.albums);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.music.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            outputSerializedData.writeInt32(this.sent_paid_reaction_count);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.sent_paid_reaction_privacy.serializeToStream(outputSerializedData);
        }
    }
}
