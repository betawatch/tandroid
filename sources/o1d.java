// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o1d extends m1d {
    public final /* synthetic */ byte a;

    public /* synthetic */ o1d(byte b) {
        this.a = b;
    }

    @Override // m1d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = (inputSerializedData.readInt32(z) & (-105)) | 16;
                this.flags = readInt32;
                this.creator = TLObject.hasFlag(readInt32, 1);
                this.isDefault = TLObject.hasFlag(this.flags, 2);
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.slug = inputSerializedData.readString(z);
                this.title = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.installs_count = inputSerializedData.readInt32(z);
                break;
            case 1:
                int readInt322 = (inputSerializedData.readInt32(z) & (-97)) | 16;
                this.flags = readInt322;
                this.creator = TLObject.hasFlag(readInt322, 1);
                this.isDefault = TLObject.hasFlag(this.flags, 2);
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.slug = inputSerializedData.readString(z);
                this.title = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.settings = VectorLegacy.ofSingle(j1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
                }
                this.installs_count = inputSerializedData.readInt32(z);
                break;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-65);
                this.flags = readInt323;
                this.creator = TLObject.hasFlag(readInt323, 1);
                this.isDefault = TLObject.hasFlag(this.flags, 2);
                this.for_chat = TLObject.hasFlag(this.flags, 32);
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.slug = inputSerializedData.readString(z);
                this.title = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.settings = VectorLegacy.ofSingle(j1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.installs_count = inputSerializedData.readInt32(z);
                    break;
                }
                break;
        }
    }
}
