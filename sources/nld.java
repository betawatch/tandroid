// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nld extends TLObject {
    public boolean alert;
    public int cache_time;
    private int flags;
    public boolean has_url;
    public String message;
    public boolean native_ui;
    public String url;

    public static nld a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nld) TLObject.TLdeserialize("messages.botCallbackAnswer", 911761060 != i ? null : new nld(), inputSerializedData, i, z);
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
        int flag4 = TLObject.setFlag(flag3, 1, this.message != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.url != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.message);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.url);
        }
        outputSerializedData.writeInt32(this.cache_time);
    }
}
