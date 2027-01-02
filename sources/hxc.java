// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hxc extends TLObject {
    public int collection_id;
    public int flags;
    public int gifts_count;
    public long hash;
    public dsb icon;
    public String title;

    public static hxc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hxc) TLObject.TLdeserialize("starGiftCollection", -1653926992 != i ? null : new hxc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftCollection";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.collection_id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.gifts_count = inputSerializedData.readInt32(z);
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1653926992);
        int flag = TLObject.setFlag(this.flags, 1, this.icon != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.collection_id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.gifts_count);
        outputSerializedData.writeInt64(this.hash);
    }
}
