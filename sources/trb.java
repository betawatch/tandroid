// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class trb extends nrb {
    @Override // nrb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-268435457);
        this.flags = readInt32;
        this.contacts = TLObject.hasFlag(readInt32, 1);
        this.non_contacts = TLObject.hasFlag(this.flags, 2);
        this.groups = TLObject.hasFlag(this.flags, 4);
        this.broadcasts = TLObject.hasFlag(this.flags, 8);
        this.bots = TLObject.hasFlag(this.flags, 16);
        this.exclude_muted = TLObject.hasFlag(this.flags, 2048);
        this.exclude_read = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.exclude_archived = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.id = inputSerializedData.readInt32(z);
        this.title = ndi.a(inputSerializedData.readString(z));
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_27)) {
            this.color = inputSerializedData.readInt32(z);
        }
        byte b = 9;
        this.pinned_peers = Vector.deserialize(inputSerializedData, new ffb(b), z);
        this.include_peers = Vector.deserialize(inputSerializedData, new ffb(b), z);
        this.exclude_peers = Vector.deserialize(inputSerializedData, new ffb(b), z);
    }
}
