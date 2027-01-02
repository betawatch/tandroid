// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i1c extends c1c {
    public d0c id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaGame";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.id = (d0c) TLObject.TLdeserialize("InputGame", readInt32 != -1020139510 ? readInt32 != 53231223 ? null : new e0c() : new f0c(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-750828557);
        this.id.serializeToStream(outputSerializedData);
    }
}
