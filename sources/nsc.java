// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class nsc extends xrc {
    public int date;
    public int flags;
    public TLRPC.TL_textWithEntities message;
    public ukc recipient_id;
    public ukc sender_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributeOriginalDetails";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.sender_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.recipient_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-524291476);
        int flag = TLObject.setFlag(this.flags, 1, this.sender_id != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.message != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sender_id.serializeToStream(outputSerializedData);
        }
        this.recipient_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
