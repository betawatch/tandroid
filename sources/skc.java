// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class skc extends pkc {
    public final /* synthetic */ byte a;

    public /* synthetic */ skc(byte b) {
        this.a = b;
    }

    @Override // pkc, org.telegram.tgnet.TLObject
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
                this.caption = qbi.a(urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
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
                this.caption = qbi.a(urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
                break;
        }
    }
}
