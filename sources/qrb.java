// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qrb extends orb {
    @Override // orb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-268435457);
        this.flags = readInt32;
        this.has_my_invites = TLObject.hasFlag(readInt32, 67108864);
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
    }
}
