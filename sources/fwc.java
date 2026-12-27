// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fwc extends TLMethod {
    public TLRPC.InputUser bot;
    public byte[] data;
    public ifc query_type;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rjc) TLObject.TLdeserialize("messages.botWidgetQueryAnswer", -1783156701 != i ? null : new rjc(), inputSerializedData, i, z);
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
