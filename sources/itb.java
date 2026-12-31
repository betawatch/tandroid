// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class itb extends htb {
    public final /* synthetic */ byte a;

    public /* synthetic */ itb(byte b) {
        this.a = b;
    }

    @Override // htb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-1025);
                this.flags = readInt32;
                this.broadcast = TLObject.hasFlag(readInt32, 32);
                this.megagroup = TLObject.hasFlag(this.flags, 256);
                this.id = inputSerializedData.readInt32(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 65536)) {
                    this.until_date = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            case 1:
                this.id = inputSerializedData.readInt32(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                break;
            default:
                int readInt322 = inputSerializedData.readInt32(z) & (-66561);
                this.flags = readInt322;
                this.broadcast = TLObject.hasFlag(readInt322, 32);
                this.megagroup = TLObject.hasFlag(this.flags, 256);
                this.id = inputSerializedData.readInt32(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                break;
        }
    }
}
