// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class cec extends aec {
    public static final int constructor = -988359047;
    public qsb app;
    public boolean attach_menu;
    public String domain;
    public boolean from_request;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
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
            this.app = qsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 2, this.attach_menu);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.from_request);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.domain);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.app.serializeToStream(outputSerializedData);
        }
    }
}
