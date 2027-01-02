// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rkc extends TLObject {
    public qrc credit;
    public qrc text;

    public static rkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rkc) TLObject.TLdeserialize("pageCaption", 1869903447 != i ? null : new rkc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageCaption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.credit = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1869903447);
        this.text.serializeToStream(outputSerializedData);
        this.credit.serializeToStream(outputSerializedData);
    }
}
