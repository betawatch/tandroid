// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o4d extends e2d {
    private int flags;
    public vpb params;
    public boolean presentation;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallConnection";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.presentation = TLObject.hasFlag(readInt32, 1);
        this.params = vpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(192428418);
        int flag = TLObject.setFlag(this.flags, 1, this.presentation);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.params.serializeToStream(outputSerializedData);
    }
}
