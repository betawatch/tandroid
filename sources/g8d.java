// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g8d extends e2d {
    public boolean delete;
    public wcd exception;
    public int flags;
    public boolean open_external_browser;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateWebBrowserException";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.delete = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.open_external_browser = inputSerializedData.readBool(z);
        }
        this.exception = wcd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(335872721);
        int flag = TLObject.setFlag(this.flags, 2, this.delete);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.open_external_browser);
        }
        this.exception.serializeToStream(outputSerializedData);
    }
}
