// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s0d extends k0d {
    @Override // k0d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-6291457);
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
    }
}
