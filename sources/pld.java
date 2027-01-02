// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class pld extends old {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.botResults";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.gallery = TLObject.hasFlag(readInt32, 1);
        this.query_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.switch_pm = zwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.switch_webview = (axb) TLObject.TLdeserialize("inlineBotWebView", -1250781739 != readInt322 ? null : new axb(), inputSerializedData, readInt322, z);
        }
        this.results = Vector.deserialize(inputSerializedData, new lhd((byte) 25), z);
        this.cache_time = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-534646026);
        int flag = TLObject.setFlag(this.flags, 1, this.gallery);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.next_offset != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.switch_pm != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.switch_webview != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt64(this.query_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.next_offset);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.switch_pm.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.switch_webview.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.results);
        outputSerializedData.writeInt32(this.cache_time);
        Vector.serialize(outputSerializedData, this.users);
    }
}
