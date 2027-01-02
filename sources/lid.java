// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lid extends TLObject {
    public rpb foreign_link;
    public rpb my_link;
    public w8d user;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.link";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.my_link = rpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.foreign_link = rpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user = w8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(986597452);
        this.my_link.serializeToStream(outputSerializedData);
        this.foreign_link.serializeToStream(outputSerializedData);
        this.user.serializeToStream(outputSerializedData);
    }
}
