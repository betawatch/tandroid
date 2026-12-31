// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class snb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public tnb action;
    public int date;
    public long id;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.user_id = inputSerializedData.readInt64(z);
        this.action = tnb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(531458253);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.user_id);
        this.action.serializeToStream(outputSerializedData);
    }
}
