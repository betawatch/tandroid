// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j3c extends TLObject {
    public long access_hash;
    public String description;
    public TLRPC.Document document;
    public int flags;
    public long id;
    public TLRPC.Photo photo;
    public String short_name;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "game";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.short_name = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1107729093);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeString(this.short_name);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        this.photo.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.document.serializeToStream(outputSerializedData);
        }
    }
}
