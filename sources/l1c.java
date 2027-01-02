// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l1c extends c1c {
    public String description;
    public c1c extend_media;
    public z6c invoice;
    public byte[] payload;
    public v6c photo;
    public vpb provider_data;
    public String start_param;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaInvoice";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        v6c v6cVar;
        this.flags = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (-1678949555 != readInt32) {
                v6cVar = null;
            } else {
                v6cVar = new v6c();
                v6cVar.attributes = new ArrayList<>();
            }
            this.photo = (v6c) TLObject.TLdeserialize("inputWebDocument", v6cVar, inputSerializedData, readInt32, z);
        }
        this.invoice = z6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.provider = inputSerializedData.readString(z);
        }
        this.provider_data = vpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.start_param = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.extend_media = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1080028941);
        int flag = TLObject.setFlag(this.flags, 1, this.photo != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.provider != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.start_param != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.extend_media != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        this.invoice.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.provider);
        }
        this.provider_data.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.extend_media.serializeToStream(outputSerializedData);
        }
    }
}
