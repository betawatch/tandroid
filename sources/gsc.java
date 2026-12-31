// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gsc extends urc {
    public urc new_text;
    public urc old_text;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "textDiff";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.new_text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.old_text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1769551024);
        this.new_text.serializeToStream(outputSerializedData);
        this.old_text.serializeToStream(outputSerializedData);
    }
}
