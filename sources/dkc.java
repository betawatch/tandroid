// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dkc extends oic {
    public int codeLength = -1;
    public boolean continuesNext;
    public boolean continuesPrev;
    public boolean diff;
    public int diffColumns;
    public String language;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockPreformatted";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.language = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1066346178);
        this.text.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.language);
    }
}
