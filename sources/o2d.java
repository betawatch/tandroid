// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o2d extends e2d {
    public byte[] data;
    private int flags;
    public long query_id;
    public sdd query_type;
    public long user_id;
    public tud wallet_card;
    public long widget_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateBotWidgetCopyQuery";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.query_id = inputSerializedData.readInt64(z);
        this.query_type = sdd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_id = inputSerializedData.readInt64(z);
        this.data = inputSerializedData.readByteArray(z);
        this.widget_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallet_card = tud.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-91635977);
        int flag = TLObject.setFlag(this.flags, 2, this.wallet_card != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.query_id);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeByteArray(this.data);
        outputSerializedData.writeInt64(this.widget_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallet_card.serializeToStream(outputSerializedData);
        }
    }
}
