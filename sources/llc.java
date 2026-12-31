// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class llc extends wjc {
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
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.language = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1066346178);
        this.text.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.language);
    }
}
