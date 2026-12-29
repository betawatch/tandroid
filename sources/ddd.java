// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ddd extends TLObject {
    public boolean alert;
    public int cache_time;
    private int flags;
    public boolean has_url;
    public String message;
    public boolean native_ui;
    public String url;

    public static ddd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ddd) TLObject.TLdeserialize("messages.botCallbackAnswer", 911761060 != i ? null : new ddd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.botCallbackAnswer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.alert = TLObject.hasFlag(readInt32, 2);
        this.has_url = TLObject.hasFlag(this.flags, 8);
        this.native_ui = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.message = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.url = inputSerializedData.readString(z);
        }
        this.cache_time = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(911761060);
        int flag = TLObject.setFlag(this.flags, 2, this.alert);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.has_url);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.native_ui);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.message);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.url);
        }
        outputSerializedData.writeInt32(this.cache_time);
    }
}
