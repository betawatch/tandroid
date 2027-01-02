// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class awc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public byte[] option;
    public String text;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "sponsoredMessageReportOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        this.option = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1124938064);
        outputSerializedData.writeString(this.text);
        outputSerializedData.writeByteArray(this.option);
    }
}
