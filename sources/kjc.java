// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kjc extends hjc {
    public final /* synthetic */ byte a;

    public /* synthetic */ kjc(byte b) {
        this.a = b;
    }

    @Override // hjc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = (inputSerializedData.readInt32(z) & (-17)) | 32;
                this.flags = readInt32;
                this.full_width = TLObject.hasFlag(readInt32, 1);
                this.allow_scrolling = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.url = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.html = inputSerializedData.readString(z);
                }
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                this.caption = voe.a(qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
                break;
            default:
                int readInt322 = inputSerializedData.readInt32(z) | 32;
                this.flags = readInt322;
                this.full_width = TLObject.hasFlag(readInt322, 1);
                this.allow_scrolling = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.url = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.html = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.poster_photo_id = inputSerializedData.readInt64(z);
                }
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                this.caption = voe.a(qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
                break;
        }
    }
}
