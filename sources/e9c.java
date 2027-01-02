// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class e9c extends b9c {
    public bgb app;
    public boolean attach_menu;
    public String domain;
    public boolean from_request;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionBotAllowed";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.attach_menu = TLObject.hasFlag(readInt32, 2);
        this.from_request = TLObject.hasFlag(this.flags, 8);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.domain = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.app = bgb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-988359047);
        int flag = TLObject.setFlag(this.flags, 2, this.attach_menu);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.from_request);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.domain != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.app != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.domain);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.app.serializeToStream(outputSerializedData);
        }
    }
}
