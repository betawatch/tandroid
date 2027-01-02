// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class s1e extends TLMethod {
    public g6c bot;
    public byte[] data;
    public sdd query_type;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (sld) TLObject.TLdeserialize("messages.botWidgetQueryAnswer", -1783156701 != i ? null : new sld(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "bots.getProfileWidgetQueryAnswer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2055962508);
        this.bot.serializeToStream(outputSerializedData);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.data);
    }
}
